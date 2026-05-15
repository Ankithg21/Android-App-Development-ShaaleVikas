alter table public.users enable row level security;
alter table public.needs enable row level security;
alter table public.pledges enable row level security;

drop policy if exists "Users can read community profiles" on public.users;
create policy "Users can read community profiles"
on public.users for select
to authenticated
using (true);

drop policy if exists "Users can insert own profile" on public.users;
create policy "Users can insert own profile"
on public.users for insert
to authenticated
with check (id = auth.uid());

drop policy if exists "Users can update own profile" on public.users;
create policy "Users can update own profile"
on public.users for update
to authenticated
using (id = auth.uid())
with check (id = auth.uid());

drop policy if exists "Needs are publicly readable" on public.needs;
create policy "Needs are publicly readable"
on public.needs for select
to anon, authenticated
using (true);

drop policy if exists "Admins can create needs" on public.needs;
create policy "Admins can create needs"
on public.needs for insert
to authenticated
with check (
    exists (
        select 1 from public.users
        where users.id = auth.uid()
        and users.role = 'admin'
    )
);

drop policy if exists "Admins can update needs" on public.needs;
create policy "Admins can update needs"
on public.needs for update
to authenticated
using (
    exists (
        select 1 from public.users
        where users.id = auth.uid()
        and users.role = 'admin'
    )
)
with check (
    exists (
        select 1 from public.users
        where users.id = auth.uid()
        and users.role = 'admin'
    )
);

drop policy if exists "Admins can delete needs" on public.needs;
create policy "Admins can delete needs"
on public.needs for delete
to authenticated
using (
    exists (
        select 1 from public.users
        where users.id = auth.uid()
        and users.role = 'admin'
    )
);

drop policy if exists "Pledges are publicly readable" on public.pledges;
create policy "Pledges are publicly readable"
on public.pledges for select
to anon, authenticated
using (true);

drop policy if exists "Authenticated users can pledge as themselves" on public.pledges;
create policy "Authenticated users can pledge as themselves"
on public.pledges for insert
to authenticated
with check (
    user_id = auth.uid()
    and pledged_amount > 0
);

drop policy if exists "Admins can delete pledges" on public.pledges;
create policy "Admins can delete pledges"
on public.pledges for delete
to authenticated
using (
    exists (
        select 1 from public.users
        where users.id = auth.uid()
        and users.role = 'admin'
    )
);

alter publication supabase_realtime add table public.needs;
alter publication supabase_realtime add table public.pledges;
