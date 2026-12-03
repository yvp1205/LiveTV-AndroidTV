package R;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class h extends HandlerThread implements Handler.Callback {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p044r.d f2020j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Handler f2021k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Error f2022l;
    public RuntimeException m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public i f2023n;

    public final void a(int i2) throws p044r.e {
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        this.f2020j.getClass();
        p044r.d dVar = this.f2020j;
        int[] iArr = dVar.f4498k;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        p044r.k.d("eglGetDisplay failed", eGLDisplayEglGetDisplay != null);
        int[] iArr2 = new int[2];
        p044r.k.d("eglInitialize failed", EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr2, 0, iArr2, 1));
        dVar.f4499l = eGLDisplayEglGetDisplay;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr3 = new int[1];
        boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, p044r.d.f4496p, 0, eGLConfigArr, 0, 1, iArr3, 0);
        boolean z2 = zEglChooseConfig && iArr3[0] > 0 && eGLConfigArr[0] != null;
        Object[] objArr = {Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr3[0]), eGLConfigArr[0]};
        int i3 = p044r.w.f4543a;
        p044r.k.d(String.format(Locale.US, "eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", objArr), z2);
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(dVar.f4499l, eGLConfig, EGL14.EGL_NO_CONTEXT, i2 == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        p044r.k.d("eglCreateContext failed", eGLContextEglCreateContext != null);
        dVar.m = eGLContextEglCreateContext;
        EGLDisplay eGLDisplay = dVar.f4499l;
        if (i2 == 1) {
            eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i2 == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            p044r.k.d("eglCreatePbufferSurface failed", eGLSurfaceEglCreatePbufferSurface != null);
        }
        p044r.k.d("eglMakeCurrent failed", EGL14.eglMakeCurrent(eGLDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext));
        dVar.f4500n = eGLSurfaceEglCreatePbufferSurface;
        GLES20.glGenTextures(1, iArr, 0);
        StringBuilder sb = new StringBuilder();
        boolean z3 = false;
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                break;
            }
            if (z3) {
                sb.append('\n');
            }
            String strGluErrorString = GLU.gluErrorString(iGlGetError);
            if (strGluErrorString == null) {
                strGluErrorString = "error code: 0x" + Integer.toHexString(iGlGetError);
            }
            sb.append("glError: ");
            sb.append(strGluErrorString);
            z3 = true;
        }
        if (z3) {
            throw new p044r.e(sb.toString());
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(iArr[0]);
        dVar.f4501o = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(dVar);
        SurfaceTexture surfaceTexture2 = this.f2020j.f4501o;
        surfaceTexture2.getClass();
        this.f2023n = new i(this, surfaceTexture2, i2 != 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        this.f2020j.getClass();
        p044r.d dVar = this.f2020j;
        dVar.f4497j.removeCallbacks(dVar);
        try {
            SurfaceTexture surfaceTexture = dVar.f4501o;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, dVar.f4498k, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = dVar.f4499l;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = dVar.f4499l;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = dVar.f4500n;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(dVar.f4499l, dVar.f4500n);
            }
            EGLContext eGLContext = dVar.m;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(dVar.f4499l, eGLContext);
            }
            EGL14.eglReleaseThread();
            EGLDisplay eGLDisplay3 = dVar.f4499l;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(dVar.f4499l);
            }
            dVar.f4499l = null;
            dVar.m = null;
            dVar.f4500n = null;
            dVar.f4501o = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i2 = message.what;
        try {
            if (i2 == 1) {
                try {
                    a(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                    return true;
                } catch (Error e2) {
                    p044r.k.l("PlaceholderSurface", "Failed to initialize placeholder surface", e2);
                    this.f2022l = e2;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e3) {
                    p044r.k.l("PlaceholderSurface", "Failed to initialize placeholder surface", e3);
                    this.m = e3;
                    synchronized (this) {
                        notify();
                    }
                } catch (p044r.e e4) {
                    p044r.k.l("PlaceholderSurface", "Failed to initialize placeholder surface", e4);
                    this.m = new IllegalStateException(e4);
                    synchronized (this) {
                        notify();
                    }
                }
            } else if (i2 == 2) {
                try {
                    b();
                    quit();
                    return true;
                } catch (Throwable th) {
                    try {
                        p044r.k.l("PlaceholderSurface", "Failed to release placeholder surface", th);
                        return true;
                    } finally {
                        quit();
                    }
                }
            }
            return true;
        } catch (Throwable th2) {
            synchronized (this) {
                notify();
                throw th2;
            }
        }
    }
}
