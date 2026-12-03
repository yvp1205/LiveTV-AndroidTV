package R;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f2086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f2087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f2088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Surface f2090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f2091f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f2092g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2093h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f2094i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2095j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f2096k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f2097l;
    public long m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f2098n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f2099o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f2100p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f2101q;

    public u(Context context) {
        DisplayManager displayManager;
        b bVar = new b();
        bVar.f1974a = new C0072a();
        bVar.f1975b = new C0072a();
        bVar.f1977d = -9223372036854775807L;
        this.f2086a = bVar;
        s sVar = (context == null || (displayManager = (DisplayManager) context.getSystemService("display")) == null) ? null : new s(this, displayManager, 0);
        this.f2087b = sVar;
        this.f2088c = sVar != null ? t.f2082n : null;
        this.f2096k = -9223372036854775807L;
        this.f2097l = -9223372036854775807L;
        this.f2091f = -1.0f;
        this.f2094i = 1.0f;
        this.f2095j = 0;
    }

    public static void a(u uVar, Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            uVar.f2096k = refreshRate;
            uVar.f2097l = (refreshRate * 80) / 100;
        } else {
            p044r.k.w("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            uVar.f2096k = -9223372036854775807L;
            uVar.f2097l = -9223372036854775807L;
        }
    }

    public final void b() {
        Surface surface;
        if (p044r.w.f4543a < 30 || (surface = this.f2090e) == null || this.f2095j == Integer.MIN_VALUE || this.f2093h == 0.0f) {
            return;
        }
        this.f2093h = 0.0f;
        try {
            surface.setFrameRate(0.0f, 0);
        } catch (IllegalStateException e2) {
            p044r.k.l("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0071  */
    public final void c() {
        float f2;
        float f3;
        if (p044r.w.f4543a < 30 || this.f2090e == null) {
            return;
        }
        b bVar = this.f2086a;
        if (!bVar.f1974a.a()) {
            f2 = this.f2091f;
        } else if (bVar.f1974a.a()) {
            C0072a c0072a = bVar.f1974a;
            long j2 = c0072a.f1970e;
            f2 = (float) (1.0E9d / (j2 != 0 ? c0072a.f1971f / j2 : 0L));
        } else {
            f2 = -1.0f;
        }
        float f4 = this.f2092g;
        if (f2 == f4) {
            return;
        }
        if (f2 != -1.0f && f4 != -1.0f) {
            if (bVar.f1974a.a()) {
                if ((bVar.f1974a.a() ? bVar.f1974a.f1971f : -9223372036854775807L) >= 5000000000L) {
                    f3 = 0.02f;
                } else {
                    f3 = 1.0f;
                }
            } else {
                f3 = 1.0f;
            }
            if (Math.abs(f2 - this.f2092g) < f3) {
                return;
            }
        } else if (f2 == -1.0f && bVar.f1978e < 30) {
            return;
        }
        this.f2092g = f2;
        d(false);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    public final void d(boolean z2) {
        Surface surface;
        float f2;
        if (p044r.w.f4543a < 30 || (surface = this.f2090e) == null || this.f2095j == Integer.MIN_VALUE) {
            return;
        }
        if (this.f2089d) {
            float f3 = this.f2092g;
            if (f3 != -1.0f) {
                f2 = f3 * this.f2094i;
            } else {
                f2 = 0.0f;
            }
        } else {
            f2 = 0.0f;
        }
        if (z2 || this.f2093h != f2) {
            this.f2093h = f2;
            try {
                surface.setFrameRate(f2, f2 == 0.0f ? 0 : 1);
            } catch (IllegalStateException e2) {
                p044r.k.l("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e2);
            }
        }
    }
}
