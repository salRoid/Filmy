![Filmy Banner](/img/banner_github.png)

---

# 🎬 Filmy

<img src="img/logo.png" alt="Filmy app icon" height="128" width="128" align="right">

**Your movie and TV show companion, made for cinephiles.**

Filmy is an open-source Android app for everything you watch. Find your next movie or show, see where it's streaming in your country, compare ratings from IMDb, Rotten Tomatoes and Metacritic, and keep track of what you've watched, all synced with your TMDB account.

It's written entirely in Kotlin with Jetpack Compose and Material 3, has no ads, and is free on Google Play.

<a href="https://play.google.com/store/apps/details?id=tech.salroid.filmy"><img width="180" alt="Get it on Google Play" src="https://play.google.com/intl/en_us/badges/static/images/badges/en_badge_web_generic.png"></a>

---

## 📱 Screenshots

<table>
  <tr>
    <td><img src="img/screenshots/01-trending-movies.png" alt="Home screen showing trending movies in a poster grid" width="180"></td>
    <td><img src="img/screenshots/02-where-to-watch.png" alt="Movie details for Wildwood with where-to-watch services" width="180"></td>
    <td><img src="img/screenshots/03-search.png" alt="Search results for Spider-Man across movies and shows" width="180"></td>
    <td><img src="img/screenshots/04-discover-filters.png" alt="Discover Movies with genre, year, sort and rating filters" width="180"></td>
    <td><img src="img/screenshots/05-trailers-and-ratings.png" alt="Show details for Garfield with trailer and watch providers" width="180"></td>
  </tr>
  <tr>
    <td><img src="img/screenshots/06-trending-shows.png" alt="Trending TV shows in a poster grid" width="180"></td>
    <td><img src="img/screenshots/07-person-details.png" alt="Actor profile with biography and best-known roles" width="180"></td>
    <td><img src="img/screenshots/08-watchlist.png" alt="Watchlist with movies and shows" width="180"></td>
    <td><img src="img/screenshots/09-my-lists.png" alt="Custom lists in a two-column grid" width="180"></td>
    <td><img src="img/screenshots/10-watched.png" alt="Watched titles in dark theme" width="180"></td>
  </tr>
</table>

---

## ✨ Features

### 🍿 Find something to watch
- **Movies**: Trending, Popular, Now Playing, Upcoming and Top Rated
- **TV shows**: Trending, Popular, Airing Today, On TV and Top Rated
- **Discover** with filters for genre, year and minimum rating, sorted by popularity, rating or release date
- **Recommendations and similar titles** on every movie and show
- **One search bar** for movies, shows and people, with your recent searches a tap away

### 🎞️ Everything about a title
- **Ratings side by side**: TMDB, IMDb, Rotten Tomatoes and Metacritic
- **Trailers**, cast and crew, reviews, awards, budget and box office
- **Franchises and collections** in release order
- **Seasons and episodes** for every show
- **Galleries** of posters and backdrops

### 📺 Where to watch
Set your country once, and Filmy shows which services stream, rent or sell a title where you live, along with local release dates and age ratings.

### 🎭 The people behind the films
Actor and crew profiles with biographies, birthplace and age, best-known roles and full filmographies across movies and TV.

### ✅ Track it with your TMDB account
- A **watchlist** of what you want to see, and a **watched** list of what you've seen
- **Rate** movies and shows
- **Custom lists** that mix movies and shows, as many as you like
- Everything syncs with [TMDB](https://www.themoviedb.org/), so it's on the web too

### 🏠 Home screen widgets
- **Watchlist**: what's next, without opening the app
- **To Rate**: titles you've watched but haven't rated yet

### 🎨 Made to fit you
- Light, dark or system theme, with **Material You** dynamic colour on Android 12+
- Translated into **English, German, Spanish, Dutch and Hindi**
- Built with accessibility in mind: content descriptions and semantic roles for screen readers
- **No ads**, and open source

---

## 🛠️ Tech Stack

| Area | Built with |
| --- | --- |
| Language | [Kotlin](https://kotlinlang.org/) 2.3, [Coroutines and Flow](https://kotlinlang.org/docs/coroutines-overview.html) |
| UI | [Jetpack Compose](https://developer.android.com/compose), [Material 3](https://m3.material.io/), [Material 3 Adaptive](https://developer.android.com/develop/ui/compose/layouts/adaptive), [SplashScreen API](https://developer.android.com/develop/ui/views/launch/splash-screen) |
| Architecture | MVVM with unidirectional data flow, [Hilt](https://dagger.dev/hilt/) for dependency injection |
| Navigation | [Navigation Compose](https://developer.android.com/develop/ui/compose/navigation) |
| Networking | [Retrofit 3](https://square.github.io/retrofit/), [OkHttp 5](https://square.github.io/okhttp/), [kotlinx.serialization](https://github.com/Kotlin/kotlinx.serialization) |
| Local data | [Room](https://developer.android.com/training/data-storage/room), [Paging 3](https://developer.android.com/topic/libraries/architecture/paging/v3-overview) |
| Images | [Coil 3](https://coil-kt.github.io/coil/), [Palette](https://developer.android.com/develop/ui/views/graphics/palette-colors) |
| Widgets | [Jetpack Glance](https://developer.android.com/develop/ui/compose/glance) |
| Monitoring | [Firebase Crashlytics](https://firebase.google.com/products/crashlytics) and [Analytics](https://firebase.google.com/products/analytics) |
| Testing | JUnit unit tests for ViewModels, repositories and mappers, plus [Compose Preview Screenshot Testing](https://developer.android.com/studio/preview/compose-screenshot-testing) |
| CI | [GitHub Actions](https://github.com/salRoid/Filmy/actions): lint, unit and screenshot tests, and a release build on every pull request |
| Build | Gradle 9, Android Gradle Plugin 9, KSP, JDK 21, compileSdk 37, minSdk 24 |

---

## ⚙️ APIs

- [The Movie Database (TMDB)](https://developer.themoviedb.org/docs): movies, shows, people, images, watch providers and account sync
- [OMDb](https://www.omdbapi.com/): IMDb, Rotten Tomatoes and Metacritic ratings

This product uses the TMDB API but is not endorsed or certified by TMDB.

---

## 🧩 Building

Filmy needs **JDK 21** and runs on Android 7.0 (API 24) and up.

1. Get a [TMDB API key and API Read Access Token](https://www.themoviedb.org/settings/api) and an [OMDb API key](https://www.omdbapi.com/apikey.aspx).
2. Create `secrets.properties` in the project root:

   ```properties
   TMDB_API_KEY=your_tmdb_api_key
   TMDB_ACCESS_TOKEN=your_tmdb_read_access_token
   OMDB_API_KEY=your_omdb_api_key
   ```

3. Add a `google-services.json` from your own [Firebase](https://console.firebase.google.com/) project to `app/`, registered for the package `tech.salroid.filmy`.
4. Build and install:

   ```bash
   ./gradlew :app:installDebug
   ```

Both files are gitignored, so your keys stay out of the repository.

---

## 🧪 Testing

```bash
./gradlew :app:testDebugUnitTest
./gradlew :app:validateDebugScreenshotTest
```

Screenshot references are rendered on Linux to match CI, because macOS renders differ slightly. After an intended UI change, run the **Update screenshot references** workflow from the Actions tab and commit its artifact over `app/src/screenshotTestDebug/reference/`.

---

## 🤝 Contributing

Bug reports, ideas and pull requests are welcome. Open an [issue](https://github.com/salRoid/Filmy/issues) to discuss a change, then send a pull request against the `development` branch. New UI text needs translations for every supported language.

---

## 👨‍💻 Authors

- **Ramankit Singh**: [GitHub](https://github.com/webianks)
- **Sajal Gupta**: [GitHub](https://github.com/salRoid)

---

## 🔒 Privacy

Filmy has no ads and does not collect your advertising ID. It talks to TMDB and OMDb to show you content and sync your account, and uses Firebase Analytics and Crashlytics for usage stats and crash reports. Read the full [privacy policy](https://salroid.github.io/Filmy/privacy-policy/).

---

## 📄 License

```
Copyright 2016-2026 Ramankit Singh and Sajal Gupta

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

    http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.
```

See [LICENCE](LICENCE) and [NOTICE](NOTICE) for details.
