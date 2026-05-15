insert into storage.buckets (id, name, public, file_size_limit, allowed_mime_types)
values (
    'need-images',
    'need-images',
    true,
    10485760,
    array['image/png', 'image/jpeg', 'image/webp']
)
on conflict (id) do update
set
    public = excluded.public,
    file_size_limit = excluded.file_size_limit,
    allowed_mime_types = excluded.allowed_mime_types;

drop policy if exists "Need images are publicly readable" on storage.objects;
create policy "Need images are publicly readable"
on storage.objects for select
to anon, authenticated
using (bucket_id = 'need-images');

drop policy if exists "Admins can upload need images" on storage.objects;
create policy "Admins can upload need images"
on storage.objects for insert
to authenticated
with check (
    bucket_id = 'need-images'
    and exists (
        select 1 from public.users
        where users.id = auth.uid()
        and users.role = 'admin'
    )
);

drop policy if exists "Admins can update need images" on storage.objects;
create policy "Admins can update need images"
on storage.objects for update
to authenticated
using (
    bucket_id = 'need-images'
    and exists (
        select 1 from public.users
        where users.id = auth.uid()
        and users.role = 'admin'
    )
)
with check (bucket_id = 'need-images');

drop policy if exists "Admins can delete need images" on storage.objects;
create policy "Admins can delete need images"
on storage.objects for delete
to authenticated
using (
    bucket_id = 'need-images'
    and exists (
        select 1 from public.users
        where users.id = auth.uid()
        and users.role = 'admin'
    )
);
