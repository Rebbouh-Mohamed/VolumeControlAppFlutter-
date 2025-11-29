# Volume Control App

A cross-platform Flutter application to control and monitor system volume levels with a beautiful and intuitive UI.

Supports **Android, iOS, Windows, macOS, Linux, and Web**.

<img src="https://via.placeholder.com/300x600.png?text=App+Screenshot+1" width="200"/> <img src="https://via.placeholder.com/300x600.png?text=App+Screenshot+2" width="200"/> <img src="https://via.placeholder.com/300x600.png?text=App+Screenshot+3" width="200"/>

*(Replace the placeholder links above with actual screenshots of your app)*

## Features

- Real-time system volume control
- Smooth slider with visual feedback
- Mute/Unmute toggle
- Volume level percentage display
- Beautiful Material Design / Cupertino (iOS) adaptive UI
- Works on mobile, desktop, and web
- Lightweight and performant

## Platforms Supported

| Platform  | Status      |
|---------|-------------|
| Android   | ✅ Supported |
| iOS       | ✅ Supported |
| Windows   | ✅ Supported |
| macOS     | ✅ Supported |
| Linux     | ✅ Supported |
| Web       | ✅ Supported |

## Packages Used

Key dependencies (check `pubspec.yaml` for full list):

- [`volume_controller`](https://pub.dev/packages/volume_controller) – Core package for controlling system volume (Android/iOS/desktop)
- [`flutter_svg`](https://pub.dev/packages/flutter_svg) – For icons
- [`provider`](https://pub.dev/packages/provider) or `Riverpod` – State management (optional)

## Installation

1. Clone the repository:
```bash
git clone https://github.com/yourusername/volume-control-app.git
cd volume-control-app
```

2. Get dependencies:
```bash
flutter pub get
```

3. Run the app:
```bash
flutter run
```

### For Web
```bash
flutter run -d chrome
```

### For Desktop
Make sure desktop support is enabled:
```bash
flutter config --enable-windows-desktop
flutter config --enable-macos-desktop
flutter config --enable-linux-desktop
```

## Permissions

### Android
Add to `android/app/src/main/AndroidManifest.xml`:
```xml
<uses-permission android:name="android.permission.MODIFY_AUDIO_SETTINGS" />
```

For Android 13+ (API 33), you may also need:
```xml
<uses-permission android:name="android.permission.POST_NOTIFICATIONS"/>
```

### iOS
No special permissions required (uses standard AVFoundation).

### Desktop & Web
Works out of the box (with limitations on web due to browser restrictions).

## Known Limitations

- On **Web**, volume control is limited or unavailable in most browsers due to security restrictions.
- Some Linux distributions may require additional audio backend setup.

## Contributing

Contributions are welcome! Feel free to open issues or submit pull requests.

1. Fork the repo
2. Create your feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## License

This project is licensed under the MIT License – see the [LICENSE](LICENSE) file for details.

## Author

Made with ❤️ using Flutter  
Mohamed Rebbouh

---

⭐ Star this repo if you found it useful!


### Next Steps for You:
1. Replace placeholder screenshot links with real ones (put them in a `screenshots/` folder and link relatively, e.g., `![Home](screenshots/home.png)`)
2. Add a `LICENSE` file (MIT is common for open-source Flutter apps)
3. Update the GitHub URL and your name
4. Optionally add badges at the top:


[![Flutter](https://img.shields.io/badge/Flutter-3.0+-blue.svg)](https://flutter.dev)
[![Platforms](https://img.shields.io/badge/Platforms-Android%20•%20iOS%20•%20Windows%20•%20macOS%20•%20Linux%20•%20Web-green)](#)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)
