package p048t;

import P.h;
import S0.Z;
import android.os.SystemClock;
import java.util.ArrayList;
import p044r.k;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f4785j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f4786k = new ArrayList(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4787l;
    public k m;

    public c(boolean z2) {
        this.f4785j = z2;
    }

    public final void a(int i2) {
        k kVar = this.m;
        int i3 = w.f4543a;
        for (int i4 = 0; i4 < this.f4787l; i4++) {
            z zVar = (z) this.f4786k.get(i4);
            boolean z2 = this.f4785j;
            h hVar = (h) zVar;
            synchronized (hVar) {
                Z z3 = h.f1814n;
                if (z2 && (kVar.f4812h & 8) != 8) {
                    hVar.f1828h += (long) i2;
                }
            }
        }
    }

    public final void b() {
        k kVar = this.m;
        int i2 = w.f4543a;
        for (int i3 = 0; i3 < this.f4787l; i3++) {
            z zVar = (z) this.f4786k.get(i3);
            boolean z2 = this.f4785j;
            h hVar = (h) zVar;
            synchronized (hVar) {
                try {
                    Z z3 = h.f1814n;
                    if (z2 && (kVar.f4812h & 8) != 8) {
                        k.g(hVar.f1826f > 0);
                        hVar.f1823c.getClass();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        int i4 = (int) (jElapsedRealtime - hVar.f1827g);
                        hVar.f1829i += (long) i4;
                        long j2 = hVar.f1830j;
                        long j3 = hVar.f1828h;
                        hVar.f1830j = j2 + j3;
                        if (i4 > 0) {
                            hVar.f1825e.a((j3 * 8000.0f) / i4, (int) Math.sqrt(j3));
                            if (hVar.f1829i >= 2000 || hVar.f1830j >= 524288) {
                                hVar.f1831k = (long) hVar.f1825e.b();
                            }
                            hVar.b(i4, hVar.f1828h, hVar.f1831k);
                            hVar.f1827g = jElapsedRealtime;
                            hVar.f1828h = 0L;
                        }
                        hVar.f1826f--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.m = null;
    }

    public final void f() {
        for (int i2 = 0; i2 < this.f4787l; i2++) {
            ((z) this.f4786k.get(i2)).getClass();
        }
    }

    public final void i(k kVar) {
        this.m = kVar;
        for (int i2 = 0; i2 < this.f4787l; i2++) {
            z zVar = (z) this.f4786k.get(i2);
            boolean z2 = this.f4785j;
            h hVar = (h) zVar;
            synchronized (hVar) {
                try {
                    Z z3 = h.f1814n;
                    if (z2 && (kVar.f4812h & 8) != 8) {
                        if (hVar.f1826f == 0) {
                            hVar.f1823c.getClass();
                            hVar.f1827g = SystemClock.elapsedRealtime();
                        }
                        hVar.f1826f++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // p048t.h
    public final void p(z zVar) {
        zVar.getClass();
        ArrayList arrayList = this.f4786k;
        if (arrayList.contains(zVar)) {
            return;
        }
        arrayList.add(zVar);
        this.f4787l++;
    }
}
