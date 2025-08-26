# bau-tools

## Get dependency PRs  - `getInfo`
### Requirements

- Kotlin & Gradle
- GH CLI tool installed & authenticated

### Usage

1. Copy `gradle.properties.example` to `gradle.properties`
2. In `gradle.properties`, set `repos` to comma separated github repos in the format `org/repo-name`
3. Run `./gradlew getInfo`
