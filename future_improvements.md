# Future improvements

## Retry failed route events

- **Problem:** `RouteEventsConsumer` acknowledges every message, even when processing fails. A temporary error (e.g. database down) loses the event.
- **Improvement:** retry temporary failures. Keep acknowledging invalid events.
