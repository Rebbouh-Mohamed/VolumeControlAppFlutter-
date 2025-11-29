// lib/main.dart
import 'package:flutter/material.dart';
import 'package:flutter/services.dart';

void main() {
  runApp(const MyApp());
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'Volume Overlay Control',
      theme: ThemeData(
        primarySwatch: Colors.blue,
      ),
      home: const MyHomePage(),
    );
  }
}

class MyHomePage extends StatefulWidget {
  const MyHomePage({super.key});

  @override
  State<MyHomePage> createState() => _MyHomePageState();
}

class _MyHomePageState extends State<MyHomePage> {
  static const platform = MethodChannel('overlay_channel');
  bool hasPermission = false;
  bool isOverlayShown = false;

  @override
  void initState() {
    super.initState();
    _updatePermission();
  }

  Future<void> _updatePermission() async {
    final bool perm = await _checkOverlayPermission();
    setState(() {
      hasPermission = perm;
    });
  }

  Future<bool> _checkOverlayPermission() async {
    try {
      final bool result = await platform.invokeMethod('checkOverlayPermission');
      return result;
    } on PlatformException {
      return false;
    }
  }

  Future<void> _requestOverlayPermission() async {
    try {
      await platform.invokeMethod('requestOverlayPermission');
    } on PlatformException {
      // Handle error if needed
    }
  }

  Future<void> _showOverlay() async {
    try {
      await platform.invokeMethod('showOverlay');
    } on PlatformException {
      // Handle error if needed
    }
  }

  Future<void> _hideOverlay() async {
    try {
      await platform.invokeMethod('hideOverlay');
    } on PlatformException {
      // Handle error if needed
    }
  }

  Future<void> _toggleOverlay(bool value) async {
    setState(() {
      isOverlayShown = value;
    });
    if (value) {
      await _showOverlay();
    } else {
      await _hideOverlay();
    }
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('Volume Overlay Control'),
      ),
      body: Center(
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: <Widget>[
            if (!hasPermission) ...[
              const Text('This app requires permission to draw over other apps.'),
              const SizedBox(height: 16),
              ElevatedButton(
                onPressed: () async {
                  await _requestOverlayPermission();
                  // After granting in settings, user should press refresh
                },
                child: const Text('Grant Overlay Permission'),
              ),
              const SizedBox(height: 16),
              ElevatedButton(
                onPressed: _updatePermission,
                child: const Text('Refresh Permission Status'),
              ),
            ] else ...[
              const Text('Overlay Permission Granted'),
              SwitchListTile(
                title: const Text('Show Volume Controls Overlay'),
                value: isOverlayShown,
                onChanged: _toggleOverlay,
              ),
            ],
          ],
        ),
      ),
    );
  }
}