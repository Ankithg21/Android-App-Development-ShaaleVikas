insert into public.users (id, name, email, role)
values
    ('11111111-1111-1111-1111-111111111111', 'Headmaster Kavitha S', 'headmaster@shaalevikas.test', 'admin'),
    ('22222222-2222-2222-2222-222222222222', 'Anitha R', 'anitha@shaalevikas.test', 'alumni'),
    ('33333333-3333-3333-3333-333333333333', 'Prakash Gowda', 'prakash@shaalevikas.test', 'alumni'),
    ('44444444-4444-4444-4444-444444444444', 'Dr. Meera N', 'meera@shaalevikas.test', 'alumni')
on conflict (id) do update
set name = excluded.name, email = excluded.email, role = excluded.role;

insert into public.needs (
    id,
    title,
    description,
    category,
    cost_estimate,
    amount_collected,
    progress_percentage,
    status,
    image_url,
    before_image_url,
    after_image_url,
    created_by
)
values
    (
        'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaa1',
        'Rebuild the village library corner',
        'Durable shelves, Kannada and English storybooks, reading mats, and a weekly reading log kit for upper-primary students.',
        'Library',
        85000,
        0,
        0,
        'Open',
        'https://images.unsplash.com/photo-1503676260728-1c00da094a0b?auto=format&fit=crop&w=1200&q=80',
        'https://images.unsplash.com/photo-1481627834876-b7833e8f5570?auto=format&fit=crop&w=1200&q=80',
        null,
        '11111111-1111-1111-1111-111111111111'
    ),
    (
        'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaa2',
        'Smart classroom for science lessons',
        'A projector, speaker, UPS, and teacher tablet to support science diagrams, experiments, and recorded lessons.',
        'Digital Learning',
        145000,
        0,
        0,
        'Open',
        'https://images.unsplash.com/photo-1588075592446-265fd1e6e76f?auto=format&fit=crop&w=1200&q=80',
        'https://images.unsplash.com/photo-1580582932707-520aed937b7b?auto=format&fit=crop&w=1200&q=80',
        'https://images.unsplash.com/photo-1509062522246-3755977927d7?auto=format&fit=crop&w=1200&q=80',
        '11111111-1111-1111-1111-111111111111'
    ),
    (
        'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaa3',
        'Safe drinking water station',
        'A stainless water station with filtration and annual service for the classroom block.',
        'Drinking Water',
        62000,
        0,
        0,
        'Open',
        'https://images.unsplash.com/photo-1548839140-29a749e1cf4d?auto=format&fit=crop&w=1200&q=80',
        'https://images.unsplash.com/photo-1564419320461-6870880221ad?auto=format&fit=crop&w=1200&q=80',
        null,
        '11111111-1111-1111-1111-111111111111'
    )
on conflict (id) do update
set
    title = excluded.title,
    description = excluded.description,
    category = excluded.category,
    cost_estimate = excluded.cost_estimate,
    image_url = excluded.image_url,
    before_image_url = excluded.before_image_url,
    after_image_url = excluded.after_image_url;

insert into public.pledges (need_id, user_id, pledged_amount, message)
values
    ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaa1', '22222222-2222-2222-2222-222222222222', 25000, 'For the children who read after lunch.'),
    ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaa1', '33333333-3333-3333-3333-333333333333', 15000, 'Happy to support books in Kannada and English.'),
    ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaa2', '44444444-4444-4444-4444-444444444444', 55000, 'This school made me love science.')
on conflict do nothing;
