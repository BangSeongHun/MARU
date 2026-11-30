# 실행 환경 설정

Firebase Android 앱 설정인 `app/google-services.json`은 저장소에 포함되어 있습니다. 별도로 내려받을 필요는 없습니다. 서버 관리자 권한을 가진 서비스 계정 키는 포함하지 않습니다.

1. Android Studio에서 프로젝트를 열고 로컬 Android SDK 경로를 설정합니다.
2. 프로젝트 최상위 `local.properties`에 별도로 전달받은 서울시 API 키와 Google Maps API 키를 입력합니다.

```properties
SEOUL_API_KEY=전달받은_서울시_API_키
GOOGLE_MAPS_API_KEY=전달받은_Google_Maps_API_키
```

3. Gradle Sync 후 앱을 실행합니다. Firebase 기능은 로그인 후 이용할 수 있습니다.
4. Google Maps 키는 실행할 Android 앱의 패키지명과 서명 인증서에 맞게 설정해야 합니다. 다른 PC에서 만든 디버그 서명은 기존 PC와 다를 수 있습니다.

`google-services.json`에 포함된 Firebase 연결용 API 키와 위의 외부 API 키는 별개입니다. 실제 데이터 접근 권한은 Firebase Authentication과 Firestore 보안 규칙으로 관리합니다.

`local.properties`, 서명 키, `app/src/test/`, `app/src/androidTest/`는 계속 Git 추적에서 제외합니다.
