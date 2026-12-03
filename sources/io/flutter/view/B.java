package io.flutter.view;

import android.hardware.display.DisplayManager;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static B f3236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static R.s f3237f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FlutterJNI f3239b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f3238a = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public A f3240c = new A(this, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f3241d = new c(this);

    public B(FlutterJNI flutterJNI) {
        this.f3239b = flutterJNI;
    }

    public static B a(DisplayManager displayManager, FlutterJNI flutterJNI) {
        if (f3236e == null) {
            f3236e = new B(flutterJNI);
        }
        if (f3237f == null) {
            B b2 = f3236e;
            Objects.requireNonNull(b2);
            R.s sVar = new R.s(b2, displayManager, 1);
            f3237f = sVar;
            displayManager.registerDisplayListener(sVar, null);
        }
        if (f3236e.f3238a == -1) {
            float refreshRate = displayManager.getDisplay(0).getRefreshRate();
            f3236e.f3238a = (long) (1.0E9d / ((double) refreshRate));
            flutterJNI.setRefreshRateFPS(refreshRate);
        }
        return f3236e;
    }
}
