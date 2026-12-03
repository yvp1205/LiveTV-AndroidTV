package io.flutter.view;

import android.graphics.SurfaceTexture;

/* JADX INFO: loaded from: classes.dex */
public interface TextureRegistry$SurfaceTextureEntry {
    /* synthetic */ long id();

    /* synthetic */ void release();

    default void setOnFrameConsumedListener(x xVar) {
    }

    default void setOnTrimMemoryListener(y yVar) {
    }

    SurfaceTexture surfaceTexture();
}
