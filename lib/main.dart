import 'package:flutter/material.dart';

// الواجهة الفعلية للتطبيق هي صفحة HTML داخل WebView يشغّلها كود Kotlin الأصلي
// (android/app/src/main/kotlin/.../MainActivity.kt). هذا الملف يلزم فقط ليتعرّف
// Flutter على المشروع ويبنيه.
void main() => runApp(const MaterialApp(home: SizedBox.shrink()));