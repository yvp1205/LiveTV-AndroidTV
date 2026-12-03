package io.flutter.plugins;

import X0.a;
import Y0.h;
import android.util.Log;
import com.github.dart_lang.jni.JniPlugin;
import com.github.dart_lang.jni_flutter.JniFlutterPlugin;
import p004b1.c;
import p043q1.s;

/* JADX INFO: loaded from: classes.dex */
public final class GeneratedPluginRegistrant {
    private static final String TAG = "GeneratedPluginRegistrant";

    public static void registerWith(c cVar) {
        try {
            cVar.f2770d.a(new JniPlugin());
        } catch (Exception e2) {
            Log.e(TAG, "Error registering plugin jni, com.github.dart_lang.jni.JniPlugin", e2);
        }
        try {
            cVar.f2770d.a(new JniFlutterPlugin());
        } catch (Exception e3) {
            Log.e(TAG, "Error registering plugin jni_flutter, com.github.dart_lang.jni_flutter.JniFlutterPlugin", e3);
        }
        try {
            cVar.f2770d.a(new a());
        } catch (Exception e4) {
            Log.e(TAG, "Error registering plugin package_info_plus, dev.fluttercommunity.plus.packageinfo.PackageInfoPlugin", e4);
        }
        try {
            cVar.f2770d.a(new s());
        } catch (Exception e5) {
            Log.e(TAG, "Error registering plugin video_player_android, io.flutter.plugins.videoplayer.VideoPlayerPlugin", e5);
        }
        try {
            cVar.f2770d.a(new h());
        } catch (Exception e6) {
            Log.e(TAG, "Error registering plugin wakelock_plus, dev.fluttercommunity.plus.wakelock.WakelockPlusPlugin", e6);
        }
    }
}
