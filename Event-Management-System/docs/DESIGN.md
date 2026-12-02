# Design and manual test plan
JavaFX UI -> Java application logic -> JDBC -> MySQL.
Users have many bookings. Each booking references four service records (venue, catering, decor, studio).
Customer: register, sign in, select date and services, submit, view bookings, cancel pending booking.
Admin: sign in, review all bookings, change status.

## Manual tests (not executed)
- Register unique email and sign in; expect dashboard.
- Sign in with wrong password; expect rejection.
- Submit missing services or past date; expect validation.
- Select all services; expect sum of prices and stored pending booking.
- Sign in as another customer; expect only own bookings.
- Promote separate account via SQL; sign in and confirm a booking; expect status change.
- Stop MySQL; attempt login; expect operation failure message.
