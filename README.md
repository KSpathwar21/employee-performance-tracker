# employee-performance-tracker

## System Design

### 1. Scaling for 500 Concurrent Managers

To support around 500 concurrent users, may be we can support multiple instance using Load Balancer so that request can be distributed to different different instances and not at a single load.

On the database side, I would use connection pooling (e.g., HikariCP) and add indexes on frequently queried fields like `employee_id` and `review_cycle_id`. If the read load increases significantly, I would consider using read replicas so reporting queries don’t impact write operations.

---

### 2. Optimizing Slow Summary Query (100k+ Reviews)

If the `/cycles/{id}/summary` API becomes slow with large data, I would first optimize the query by ensuring proper indexing and avoiding unnecessary joins.

I would also reduce multiple database calls by using projections instead of fetching full entities.

If performance is still an issue, I would consider maintaining precomputed summary data (such as average rating and goal stats) and updating it when new reviews or goals are added, instead of calculating it on every request.

---

### 3. Caching Strategy

Caching can be applied at the service layer.

The `/cycles/{id}/summary` API is a good candidate for caching since it is frequently accessed but does not change very often.

The cache should be invalidated whenever a new review is submitted or a goal is updated to ensure data consistency.

---

Overall, I would start with simple optimizations like indexing and query tuning, and then introduce caching or precomputed data if needed.
