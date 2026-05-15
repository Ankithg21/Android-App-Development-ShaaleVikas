create extension if not exists pgcrypto;

create table if not exists public.users (
    id uuid primary key,
    name text not null,
    email text not null unique,
    role text not null check (role in ('admin', 'alumni')),
    created_at timestamptz not null default now()
);

create table if not exists public.needs (
    id uuid primary key default gen_random_uuid(),
    title text not null,
    description text not null,
    category text not null,
    cost_estimate numeric(12, 2) not null check (cost_estimate > 0),
    amount_collected numeric(12, 2) not null default 0 check (amount_collected >= 0),
    progress_percentage numeric(5, 2) not null default 0 check (progress_percentage >= 0 and progress_percentage <= 100),
    status text not null default 'Open' check (status in ('Open', 'In Progress', 'Completed')),
    image_url text,
    before_image_url text,
    after_image_url text,
    created_by uuid references public.users(id) on delete set null,
    created_at timestamptz not null default now()
);

create table if not exists public.pledges (
    id uuid primary key default gen_random_uuid(),
    need_id uuid not null references public.needs(id) on delete cascade,
    user_id uuid not null references public.users(id) on delete cascade,
    pledged_amount numeric(12, 2) not null check (pledged_amount > 0),
    message text not null default '',
    created_at timestamptz not null default now()
);

create index if not exists idx_needs_category on public.needs(category);
create index if not exists idx_needs_status on public.needs(status);
create index if not exists idx_pledges_need_id on public.pledges(need_id);
create index if not exists idx_pledges_user_id on public.pledges(user_id);

create or replace function public.refresh_need_progress()
returns trigger
language plpgsql
security definer
set search_path = public
as $$
declare
    changed_need_id uuid;
begin
    changed_need_id := coalesce(new.need_id, old.need_id);

    with totals as (
        select coalesce(sum(pledged_amount), 0) as pledged
        from public.pledges
        where need_id = changed_need_id
    )
    update public.needs n
    set
        amount_collected = totals.pledged,
        progress_percentage = least(round((totals.pledged / n.cost_estimate) * 100, 2), 100),
        status = case
            when totals.pledged >= n.cost_estimate then 'Completed'
            when totals.pledged > 0 then 'In Progress'
            else 'Open'
        end
    from totals
    where n.id = changed_need_id;

    return coalesce(new, old);
end;
$$;

drop trigger if exists trg_refresh_need_progress_insert on public.pledges;
create trigger trg_refresh_need_progress_insert
after insert on public.pledges
for each row execute function public.refresh_need_progress();

drop trigger if exists trg_refresh_need_progress_update on public.pledges;
create trigger trg_refresh_need_progress_update
after update of pledged_amount, need_id on public.pledges
for each row execute function public.refresh_need_progress();

drop trigger if exists trg_refresh_need_progress_delete on public.pledges;
create trigger trg_refresh_need_progress_delete
after delete on public.pledges
for each row execute function public.refresh_need_progress();
