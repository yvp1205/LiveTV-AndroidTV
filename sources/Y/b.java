package Y;

import T.C0103f;
import T.C0104g;
import T.C0106i;
import T.InterfaceC0105h;
import T.InterfaceC0107j;
import T.p;
import T.s;
import p044r.k;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0103f f2498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0107j f2499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0104g f2500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2501d;

    public b(InterfaceC0105h interfaceC0105h, InterfaceC0107j interfaceC0107j, long j2, long j3, long j4, long j5, long j6, int i2) {
        this.f2499b = interfaceC0107j;
        this.f2501d = i2;
        this.f2498a = new C0103f(interfaceC0105h, j2, j3, j4, j5, j6);
    }

    public static int a(byte[] bArr, int i2) {
        return (bArr[i2 + 3] & 255) | ((bArr[i2] & 255) << 24) | ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2 + 2] & 255) << 8);
    }

    public static int c(p pVar, long j2, s sVar) {
        if (j2 == pVar.getPosition()) {
            return 0;
        }
        sVar.f2383a = j2;
        return 1;
    }

    public final int b(p pVar, s sVar) {
        while (true) {
            C0104g c0104g = this.f2500c;
            k.h(c0104g);
            long j2 = c0104g.f2356f;
            long j3 = c0104g.f2357g;
            long j4 = c0104g.f2358h;
            long j5 = j3 - j2;
            long j6 = this.f2501d;
            InterfaceC0107j interfaceC0107j = this.f2499b;
            if (j5 <= j6) {
                this.f2500c = null;
                interfaceC0107j.i();
                return c(pVar, j2, sVar);
            }
            long position = j4 - pVar.getPosition();
            if (position < 0 || position > 262144) {
                return c(pVar, j4, sVar);
            }
            pVar.q((int) position);
            pVar.o();
            C0106i c0106iA = interfaceC0107j.a(pVar, c0104g.f2352b);
            int i2 = c0106iA.f2360a;
            long j7 = c0106iA.f2361b;
            long j8 = c0106iA.f2362c;
            if (i2 == -3) {
                this.f2500c = null;
                interfaceC0107j.i();
                return c(pVar, j4, sVar);
            }
            if (i2 == -2) {
                c0104g.f2354d = j7;
                c0104g.f2356f = j8;
                c0104g.f2358h = C0104g.a(c0104g.f2352b, j7, c0104g.f2355e, j8, c0104g.f2357g, c0104g.f2353c);
            } else {
                if (i2 != -1) {
                    if (i2 != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    long position2 = j8 - pVar.getPosition();
                    if (position2 >= 0 && position2 <= 262144) {
                        pVar.q((int) position2);
                    }
                    this.f2500c = null;
                    interfaceC0107j.i();
                    return c(pVar, j8, sVar);
                }
                c0104g.f2355e = j7;
                c0104g.f2357g = j8;
                c0104g.f2358h = C0104g.a(c0104g.f2352b, c0104g.f2354d, j7, c0104g.f2356f, j8, c0104g.f2353c);
            }
        }
    }

    public final void d(long j2) {
        C0104g c0104g = this.f2500c;
        if (c0104g == null || c0104g.f2351a != j2) {
            C0103f c0103f = this.f2498a;
            this.f2500c = new C0104g(j2, c0103f.f2345a.p(j2), c0103f.f2347c, c0103f.f2348d, c0103f.f2349e, c0103f.f2350f);
        }
    }
}
