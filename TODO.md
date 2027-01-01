# TODO

- [ ] Vehicle photo
- [ ] User avatar
- [X] Thumbnails for photos
- [ ] hard-deleting an organization will now fail if it has any uploaded files, because stored_file.organization_id references it. Before the delete, you could expire those files and set their organization_id to null, so your cleanup job removes them. Hard-deleting a user who uploaded files would hit the same issue through uploaded_by
- [X] Prevent deleting the last org admin of an organization
- [ ] Notifications
- [ ] Driving hours: show each driver's hours and required rest, and warn when a planned route would break the limit.
- [ ] Monthly report: distance, fuel, delays and problems per vehicle, ready to export.
- [ ] Device status change - /tracking-devices/{id}/status
- [ ] Removing a device from a vehicle
- [ ] Cancelling a route
