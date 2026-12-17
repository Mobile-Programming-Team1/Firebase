# TripCast — Firebase連携の初期実装

> 本READMEは日本語版です。ご確認のほどよろしくお願いいたします。

旅行計画と天気通知の連携を検証するためのAndroidアプリのプロトタイプです。Firebase Cloud Firestoreへの旅行データ保存・取得と、天気情報の差分に応じたAndroidローカル通知を実装しています。

> ※ 本リポジトリは開発当時の成果物を紹介するものです。外部APIやクラウドサービスの稼働状況によっては、現在そのまま動作しない場合があります。

[プロジェクト全体の紹介](https://github.com/Mobile-Programming-Team1/TripCast)

## 使用技術

- Kotlin、Jetpack Compose、Material 3
- Firebase Cloud Firestore（Firestore KTX）
- Android NotificationManager、NotificationChannel、NotificationCompat
- Gradle、Android Studio

## 主な機能

- カレンダー画面で選択した日付を旅行予定として保存
- Firestoreの `plans` コレクションへの旅行計画登録
- UIDを条件とした旅行予定の取得
- 保存時の天気と比較値の差分検出
- 天気が異なる場合のAndroidローカル通知

## データと処理の流れ

```mermaid
flowchart TD
    A["カレンダー画面"] --> B["FirebaseTripSaver"]
    B --> D[("Firestore plans")]
    D --> C["FirebaseTripFetcher"]
    C --> E["保存された天気と検証用の天気を比較"]
    E --> F{"天気が異なるか"}
    F -->|Yes| G["WeatherAlert"]
    G --> H["Androidローカル通知"]
    F -->|No| I["通知なし"]
```

保存時の旅行データにはUID・開始日・天気情報などを含みます。初期実装では検証用の固定UID・天気情報、およびランダムな比較用天気を使用しています。実際のWeather APIへの接続やサーバーからのFCM通知は、後続のTripCast本体とWeather API Backendで実装しました。

## 主なソースファイル

| ファイル | 役割 |
| --- | --- |
| `app/src/main/java/com/example/tripcast/firebase/FirebaseTripSaver.kt` | 旅行計画のFirestore保存・ユーザー別取得 |
| `app/src/main/java/com/example/tripcast/firebase/FirebaseTripFetcher.kt` | 旅行情報の取得・天気比較処理 |
| `app/src/main/java/com/example/tripcast/firebase/WeatherAlert.kt` | 天気差分に応じた通知チャネル・ローカル通知 |
| `app/src/main/java/com/example/tripcast/ui/screens/CalendarScreen.kt` | カレンダー画面との連携 |

## 担当範囲 — イ・ジュンヒョク

- Firebase Firestore連携の初期実装
- 旅行計画の保存・取得処理
- 天気差分検出とAndroidローカル通知の検証
- カレンダー画面とFirebaseデータ管理の連携

## 工夫した点

本番の天気APIに接続する前に、旅行データの保存・取得と天気差分による通知を検証用データで確認できる構成を作りました。データ管理と通知の基本処理を分離し、後続のアプリ・Weather API Backendへの統合につなげました。

現在のデータは検証用であり、実ユーザー認証や本番の天気予報との連携を行う完成版ではありません。

## 関連リポジトリ

- [TripCast 本体](https://github.com/Mobile-Programming-Team1/TripCast)
- [Weather API Backend](https://github.com/Mobile-Programming-Team1/weather-api-backend/blob/main/README.md)
