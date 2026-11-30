# 로컬 실행 설정

API 키와 테스트 소스는 저장소에 포함하지 않습니다.

1. Android Studio에서 프로젝트를 열고 로컬 Android SDK 경로를 설정합니다.
2. 프로젝트 최상위 `local.properties`에 아래 값을 개인 환경에 맞게 입력합니다.

```properties
SEOUL_API_KEY=발급받은_서울시_API_키
GOOGLE_MAPS_API_KEY=발급받은_Google_Maps_API_키
```

3. 팀 Firebase 프로젝트의 Android 앱 설정에서 `google-services.json`을 내려받아 `app/` 폴더에 넣습니다.
4. Gradle Sync 후 앱을 실행합니다. Google Maps 키는 Android 앱의 패키지명과 서명 인증서에 맞게 설정해야 합니다.

`local.properties`, `app/google-services.json`, 서명 키, `app/src/test/`, `app/src/androidTest/`는 Git 추적에서 제외합니다. 팀 설정 파일과 키는 별도로 공유하며 커밋하지 않습니다.
