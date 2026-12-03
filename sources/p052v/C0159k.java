package p052v;

import P.e;
import java.util.HashMap;
import java.util.Iterator;
import p044r.k;
import p044r.w;

/* JADX INFO: renamed from: v.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0159k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f5242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f5246e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5247f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f5248g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f5249h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f5250i;

    public C0159k() {
        e eVar = new e();
        a(2500, 0, "bufferForPlaybackMs", "0");
        a(5000, 0, "bufferForPlaybackAfterRebufferMs", "0");
        a(50000, 2500, "minBufferMs", "bufferForPlaybackMs");
        a(50000, 5000, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        a(50000, 50000, "maxBufferMs", "minBufferMs");
        a(0, 0, "backBufferDurationMs", "0");
        this.f5242a = eVar;
        long j2 = 50000;
        this.f5243b = w.J(j2);
        this.f5244c = w.J(j2);
        this.f5245d = w.J(2500);
        this.f5246e = w.J(5000);
        this.f5247f = -1;
        this.f5248g = w.J(0);
        this.f5249h = new HashMap();
        this.f5250i = -1L;
    }

    public static void a(int i2, int i3, String str, String str2) {
        k.b(str + " cannot be less than " + str2, i2 >= i3);
    }

    public final int b() {
        Iterator it = this.f5249h.values().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            i2 += ((C0158j) it.next()).f5241b;
        }
        return i2;
    }

    public final boolean c(K k2) {
        int i2;
        long j2 = this.f5244c;
        C0158j c0158j = (C0158j) this.f5249h.get(k2.f5047a);
        c0158j.getClass();
        e eVar = this.f5242a;
        synchronized (eVar) {
            i2 = eVar.f1805d * eVar.f1803b;
        }
        boolean z2 = i2 >= b();
        long jMin = this.f5243b;
        float f2 = k2.f5049c;
        if (f2 > 1.0f) {
            jMin = Math.min(w.w(jMin, f2), j2);
        }
        long jMax = Math.max(jMin, 500000L);
        long j3 = k2.f5048b;
        if (j3 < jMax) {
            c0158j.f5240a = !z2;
            if (z2 && j3 < 500000) {
                k.w("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j3 >= j2 || z2) {
            c0158j.f5240a = false;
        }
        return c0158j.f5240a;
    }

    public final void d() {
        if (!this.f5249h.isEmpty()) {
            this.f5242a.a(b());
            return;
        }
        e eVar = this.f5242a;
        synchronized (eVar) {
            if (eVar.f1802a) {
                eVar.a(0);
            }
        }
    }
}
