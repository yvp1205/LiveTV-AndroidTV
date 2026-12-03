package R;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public final class i extends Surface {
    public static int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static boolean f2024n;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f2025j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h f2026k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2027l;

    public i(h hVar, SurfaceTexture surfaceTexture, boolean z2) {
        super(surfaceTexture);
        this.f2026k = hVar;
        this.f2025j = z2;
    }

    public static synchronized boolean d(Context context) {
        String strEglQueryString;
        int i2;
        try {
            if (!f2024n) {
                int i3 = p044r.w.f4543a;
                if (i3 >= 24 && ((i3 >= 26 || !("samsung".equals(p044r.w.f4545c) || "XT1650".equals(p044r.w.f4546d))) && ((i3 >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains("EGL_EXT_protected_content")))) {
                    String strEglQueryString2 = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
                    i2 = strEglQueryString2 != null && strEglQueryString2.contains("EGL_KHR_surfaceless_context") ? 1 : 2;
                } else {
                    i2 = 0;
                }
                m = i2;
                f2024n = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return m != 0;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.f2026k) {
            try {
                if (!this.f2027l) {
                    h hVar = this.f2026k;
                    hVar.f2021k.getClass();
                    hVar.f2021k.sendEmptyMessage(2);
                    this.f2027l = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
