package io.flutter.plugin.platform;

import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import io.flutter.view.TextureRegistry$ImageTextureEntry;
import p001a1.AbstractC0111b;

/* JADX INFO: renamed from: io.flutter.plugin.platform.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0119c implements h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TextureRegistry$ImageTextureEntry f3144j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ImageReader f3145k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3146l = 0;
    public int m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Handler f3147n = new Handler();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0118b f3148o = new C0118b(this);

    public C0119c(TextureRegistry$ImageTextureEntry textureRegistry$ImageTextureEntry) {
        if (Build.VERSION.SDK_INT < 29) {
            throw new UnsupportedOperationException("ImageReaderPlatformViewRenderTarget requires API version 29+");
        }
        this.f3144j = textureRegistry$ImageTextureEntry;
    }

    @Override // io.flutter.plugin.platform.h
    public final void a(int i2, int i3) {
        ImageReader imageReaderNewInstance;
        ImageReader imageReader = this.f3145k;
        if (imageReader != null && this.f3146l == i2 && this.m == i3) {
            return;
        }
        if (imageReader != null) {
            this.f3144j.pushImage(null);
            this.f3145k.close();
            this.f3145k = null;
        }
        this.f3146l = i2;
        this.m = i3;
        int i4 = Build.VERSION.SDK_INT;
        Handler handler = this.f3147n;
        C0118b c0118b = this.f3148o;
        if (i4 >= 33) {
            AbstractC0111b.h();
            ImageReader.Builder builderC = AbstractC0111b.c(this.f3146l, this.m);
            builderC.setMaxImages(4);
            builderC.setImageFormat(34);
            builderC.setUsage(256L);
            imageReaderNewInstance = builderC.build();
            imageReaderNewInstance.setOnImageAvailableListener(c0118b, handler);
        } else {
            if (i4 < 29) {
                throw new UnsupportedOperationException("ImageReaderPlatformViewRenderTarget requires API version 29+");
            }
            imageReaderNewInstance = ImageReader.newInstance(i2, i3, 34, 4, 256L);
            imageReaderNewInstance.setOnImageAvailableListener(c0118b, handler);
        }
        this.f3145k = imageReaderNewInstance;
    }

    @Override // io.flutter.plugin.platform.h
    public final int getHeight() {
        return this.m;
    }

    @Override // io.flutter.plugin.platform.h
    public final long getId() {
        return this.f3144j.id();
    }

    @Override // io.flutter.plugin.platform.h
    public final Surface getSurface() {
        return this.f3145k.getSurface();
    }

    @Override // io.flutter.plugin.platform.h
    public final int getWidth() {
        return this.f3146l;
    }

    @Override // io.flutter.plugin.platform.h
    public final void release() {
        if (this.f3145k != null) {
            this.f3144j.pushImage(null);
            this.f3145k.close();
            this.f3145k = null;
        }
        this.f3144j = null;
    }
}
