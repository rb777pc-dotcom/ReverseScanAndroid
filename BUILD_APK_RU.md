# Скачать и установить ReverseScan 3D

## Скачать готовое приложение

1. Откройте [страницу последнего релиза](https://github.com/rb777pc-dotcom/ReverseScanAndroid/releases/tag/latest).
2. Раскройте блок **Assets** и нажмите `ReverseScan3D.apk`.

Архивы **Source code** — это исходники, а не установочные файлы. Релиз `latest` обновляется при каждой успешной сборке. Если сборка ещё не завершилась, APK можно взять в артефакте **ReverseScan-3D** на странице запуска в [Actions](https://github.com/rb777pc-dotcom/ReverseScanAndroid/actions) (внутри ZIP).

## Установка на Android

1. Перенесите `ReverseScan3D.apk` на телефон или скачайте его непосредственно на телефон.
2. Откройте APK через файловый менеджер.
3. Если Android запросит разрешение, разрешите установку приложений из этого источника.
4. Запустите ReverseScan 3D и предоставьте доступ к камере.
5. Дождитесь инициализации Google Play Services for AR.

Для работы требуется Android-устройство с поддержкой ARCore Depth API. Эмулятор не позволяет полноценно проверить камеру и захват глубины.

## Если возникла проблема

Создайте обращение в [Issues](https://github.com/rb777pc-dotcom/ReverseScanAndroid/issues/new/choose). Укажите модель телефона, версию Android, номер сборки и последовательность действий, после которой возникла ошибка.

## Для разработчиков

Сборку выполняет workflow [Build ReverseScan 3D](.github/workflows/build-apk.yml): JVM-тесты, `assembleDebug`, публикация APK. Локально: `gradle testDebugUnitTest assembleDebug` (Gradle 8.9, JDK 17, Android SDK 35).
