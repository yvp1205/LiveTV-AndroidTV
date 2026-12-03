package io.flutter.embedding.engine.renderer;

import io.flutter.embedding.engine.FlutterJNI;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f3028j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final FlutterJNI f3029k;

    public h(long j2, FlutterJNI flutterJNI) {
        this.f3028j = j2;
        this.f3029k = flutterJNI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FlutterJNI flutterJNI = this.f3029k;
        if (flutterJNI.isAttached()) {
            flutterJNI.unregisterTexture(this.f3028j);
        }
    }
}
