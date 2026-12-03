package p044r;

import android.graphics.SurfaceTexture;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class d implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f4496p = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Handler f4497j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int[] f4498k = new int[1];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public EGLDisplay f4499l;
    public EGLContext m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public EGLSurface f4500n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public SurfaceTexture f4501o;

    public d(Handler handler) {
        this.f4497j = handler;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f4497j.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        SurfaceTexture surfaceTexture = this.f4501o;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }
}
