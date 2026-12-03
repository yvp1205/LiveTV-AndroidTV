package io.flutter.embedding.engine.renderer;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.TextureRegistry$SurfaceTextureEntry;
import io.flutter.view.x;
import io.flutter.view.y;

/* JADX INFO: loaded from: classes.dex */
public final class g implements TextureRegistry$SurfaceTextureEntry, y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SurfaceTextureWrapper f3024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public y f3026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f3027e;

    public g(j jVar, long j2, SurfaceTexture surfaceTexture) {
        this.f3027e = jVar;
        this.f3023a = j2;
        SurfaceTextureWrapper surfaceTextureWrapper = new SurfaceTextureWrapper(surfaceTexture, new b(this, 1));
        this.f3024b = surfaceTextureWrapper;
        surfaceTextureWrapper.surfaceTexture().setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: io.flutter.embedding.engine.renderer.f
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                g gVar = this.f3022j;
                FlutterJNI flutterJNI = gVar.f3027e.f3055a;
                if (gVar.f3025c || !flutterJNI.isAttached()) {
                    return;
                }
                gVar.f3024b.markDirty();
                flutterJNI.scheduleFrame();
            }
        }, new Handler());
    }

    public final void finalize() throws Throwable {
        try {
            if (this.f3025c) {
                return;
            }
            j jVar = this.f3027e;
            jVar.f3059e.post(new h(this.f3023a, jVar.f3055a));
        } finally {
            super.finalize();
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final long id() {
        return this.f3023a;
    }

    @Override // io.flutter.view.y
    public final void onTrimMemory(int i2) {
        y yVar = this.f3026d;
        if (yVar != null) {
            yVar.onTrimMemory(i2);
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final void release() {
        if (this.f3025c) {
            return;
        }
        this.f3024b.release();
        long j2 = this.f3023a;
        j jVar = this.f3027e;
        jVar.f3055a.unregisterTexture(j2);
        jVar.h(this);
        this.f3025c = true;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final void setOnFrameConsumedListener(x xVar) {
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final void setOnTrimMemoryListener(y yVar) {
        this.f3026d = yVar;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final SurfaceTexture surfaceTexture() {
        return this.f3024b.surfaceTexture();
    }
}
