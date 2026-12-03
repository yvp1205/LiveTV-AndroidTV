package io.flutter.plugin.platform;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class x implements io.flutter.view.y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f3228a;

    public x(y yVar) {
        this.f3228a = yVar;
    }

    @Override // io.flutter.view.y
    public final void onTrimMemory(int i2) {
        if (i2 != 80 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        this.f3228a.f3233o = true;
    }
}
