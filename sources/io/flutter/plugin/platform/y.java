package io.flutter.plugin.platform;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public final class y implements h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final io.flutter.embedding.engine.renderer.g f3229j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public SurfaceTexture f3230k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Surface f3231l;
    public int m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3232n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f3233o = false;

    public y(io.flutter.embedding.engine.renderer.g gVar) {
        x xVar = new x(this);
        this.f3229j = gVar;
        this.f3230k = gVar.f3024b.surfaceTexture();
        gVar.f3026d = xVar;
    }

    @Override // io.flutter.plugin.platform.h
    public final void a(int i2, int i3) {
        this.m = i2;
        this.f3232n = i3;
        SurfaceTexture surfaceTexture = this.f3230k;
        if (surfaceTexture != null) {
            surfaceTexture.setDefaultBufferSize(i2, i3);
        }
    }

    @Override // io.flutter.plugin.platform.h
    public final int getHeight() {
        return this.f3232n;
    }

    @Override // io.flutter.plugin.platform.h
    public final long getId() {
        return this.f3229j.f3023a;
    }

    @Override // io.flutter.plugin.platform.h
    public final Surface getSurface() {
        Surface surface = this.f3231l;
        if (surface == null || this.f3233o) {
            if (surface != null) {
                surface.release();
                this.f3231l = null;
            }
            this.f3231l = new Surface(this.f3230k);
            this.f3233o = false;
        }
        SurfaceTexture surfaceTexture = this.f3230k;
        if (surfaceTexture == null || surfaceTexture.isReleased()) {
            return null;
        }
        return this.f3231l;
    }

    @Override // io.flutter.plugin.platform.h
    public final int getWidth() {
        return this.m;
    }

    @Override // io.flutter.plugin.platform.h
    public final void release() {
        this.f3230k = null;
        Surface surface = this.f3231l;
        if (surface != null) {
            surface.release();
            this.f3231l = null;
        }
    }
}
