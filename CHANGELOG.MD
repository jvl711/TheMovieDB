**v1.1.0 (2026-12-30)**
- jvl711: Added TV content ratings: `TVAPI.getShowContentRatings`, `ShowContentRatings` and `ShowContentRating` (the US rating, for example TV-MA, from `tv/{id}/content_ratings`)
- jvl711: Fixed movie `budget` and `revenue` overflowing: they are now `long` (`Movie.getBudget()` and `getRevenue()` return `long`, a source change for callers that store them in an `int`)
- jvl711: Fixed `TMDBRequest` leaking connections: the reader and connection are always closed, and a rate limit retry closes the connection before it waits
- jvl711: Removed the JVM wide `https.protocols` system property that the `TMDBRequest` constructor set
- jvl711: Added Javadoc to the API and model classes

**v1.0.5 (2019-12-21)**
- jvl711: Fixed an issue where search results do not always have a release date

**v1.0.4 (2019-12-21)**
- jvl711: Fixed the encoding when reading from Http Connection

**v1.0.3 (2019-12-21)**
- jvl711: Added movie releases so that I can get parental ratings.
- jvl711: Added AbstractTMDBModel for all base models to extend

