# Shaale-Vikas

Shaale-Vikas is a production-ready Kotlin + Jetpack Compose Android app for a rural school-alumni bridge. Headmasters can publish school needs, alumni can pledge support, and everyone can see progress, supporters, messages, and before/after impact photos.

## Tech Stack

- Kotlin, Jetpack Compose, Material 3
- MVVM with repository pattern and StateFlow
- Hilt dependency injection
- Supabase Auth, Database, Realtime, Storage
- Navigation Compose, Coroutines + Flow, Coil
- Ktor HTTP client for stable Supabase REST/Auth/Storage calls
- Supabase Kotlin SDK modules included in Gradle dependencies

## Project Structure

- `app/src/main/java/com/shaalevikas/app/data`: Supabase, local session, repositories, sample data
- `app/src/main/java/com/shaalevikas/app/domain`: models and repository contracts
- `app/src/main/java/com/shaalevikas/app/presentation`: screens, components, ViewModels
- `app/src/main/java/com/shaalevikas/app/navigation`: route graph
- `app/src/main/java/com/shaalevikas/app/ui/theme`: Material 3 theme
- `supabase`: schema, RLS, storage, and seed SQL

## Supabase Credentials

The requested Supabase URL and anon key are in:

`app/src/main/java/com/shaalevikas/app/utils/AppConstants.kt`

For a public Android app, the anon key is expected to ship with the client, but all protection must come from Row Level Security policies. Rotate keys before production release if this project has been shared outside your team.

## Supabase Setup

1. Open the Supabase SQL Editor.
2. Run `supabase/schema.sql`.
3. Run `supabase/rls_policies.sql`.
4. Run `supabase/storage.sql`.
5. Optionally run `supabase/seed.sql` for sample live data.
6. In Supabase Auth settings, disable email confirmation for easiest local testing, or keep it enabled and confirm users before sign-in.
7. Create an admin account in the app, then confirm `public.users.role = 'admin'`.

## Realtime Setup

`supabase/rls_policies.sql` adds `public.needs` and `public.pledges` to the `supabase_realtime` publication. If Supabase reports that a table is already a member, that notice is safe to ignore.

## Storage Setup

`supabase/storage.sql` creates a public `need-images` bucket and policies that allow only admin users to upload, update, or delete images. The app uploads cover, before, and after images to this bucket.

## Run The Android App

1. Open the folder in Android Studio.
2. Let Gradle sync.
3. Select an emulator or Android device running API 26 or newer.
4. Run the `app` configuration.

The app shows polished sample data if Supabase is unreachable, so the UI remains explorable while the backend is being configured.

## Build Notes

- Package: `com.shaalevikas.app`
- Min SDK: 26
- Target SDK: 35
- Android Gradle Plugin: 8.4.2
- Kotlin: 1.9.24
- Compose compiler: 1.5.14

## Feature Coverage

- Animated splash screen with logo and "Building Schools Together"
- Login, signup, role selection, session persistence, logout
- Dashboard cards with category, status, cost, collected amount, progress, image, pledge and detail actions
- Need details with full description, before/after images, supporters, comments, total supporters, dates, status
- Admin panel for add/edit/delete, image upload, progress update, completion marking
- Simulated pledge support with realtime refresh
- Donor hall of fame
- Impact gallery with grid and image preview
- Search and filters by category, status, and completion level
- Profile with role, pledge history, supported projects, logout
