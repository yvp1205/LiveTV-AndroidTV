package io.flutter.embedding.engine.renderer;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.Surface;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.TextureRegistry$GLTextureConsumer;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import io.flutter.view.z;

/* JADX INFO: loaded from: classes.dex */
public final class n implements TextureRegistry$SurfaceProducer, TextureRegistry$GLTextureConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Surface f3067e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f3068f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler f3069g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final FlutterJNI f3070h;

    public n(long j2, Handler handler, FlutterJNI flutterJNI, g gVar) {
        this.f3063a = j2;
        this.f3069g = handler;
        this.f3070h = flutterJNI;
        this.f3068f = gVar;
    }

    public final void finalize() throws Throwable {
        try {
            if (this.f3066d) {
                return;
            }
            release();
            this.f3069g.post(new h(this.f3063a, this.f3070h));
        } finally {
            super.finalize();
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final Surface getForcedNewSurface() {
        this.f3067e = null;
        return getSurface();
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final int getHeight() {
        return this.f3065c;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final Surface getSurface() {
        Surface surface = this.f3067e;
        if (surface == null || !surface.isValid()) {
            this.f3067e = new Surface(this.f3068f.f3024b.surfaceTexture());
        }
        return this.f3067e;
    }

    @Override // io.flutter.view.TextureRegistry$GLTextureConsumer
    public final SurfaceTexture getSurfaceTexture() {
        return this.f3068f.f3024b.surfaceTexture();
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final int getWidth() {
        return this.f3064b;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final boolean handlesCropAndRotation() {
        return true;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final long id() {
        return this.f3063a;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void release() {
        this.f3068f.release();
        this.f3067e.release();
        this.f3067e = null;
        this.f3066d = true;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void scheduleFrame() {
        this.f3070h.markTextureFrameAvailable(this.f3063a);
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void setCallback(z zVar) {
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void setSize(int i2, int i3) {
        this.f3064b = i2;
        this.f3065c = i3;
        this.f3068f.f3024b.surfaceTexture().setDefaultBufferSize(i2, i3);
    }
}
