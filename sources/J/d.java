package J;

import B.f;
import B.k;
import L.A;
import L.AbstractC0045a;
import L.C;
import L.C0064u;
import L.InterfaceC0069z;
import L.g0;
import P.e;
import P.j;
import P.l;
import P.o;
import P.p;
import P.q;
import P.r;
import P.s;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.regex.Matcher;
import p037o.AbstractC0145x;
import p037o.C0141t;
import p037o.C0144w;
import p037o.D;
import p044r.w;
import p048t.g;
import p048t.h;
import p048t.i;
import p048t.z;

/* JADX INFO: loaded from: classes.dex */
public final class d extends AbstractC0045a implements j {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final ArrayList f1002A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public h f1003B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public p f1004C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public q f1005D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public z f1006E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public long f1007F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public K.c f1008G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Handler f1009H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public C0144w f1010I;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f1011q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Uri f1012r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final g f1013s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final f f1014t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final k f1015u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final A.j f1016v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final k f1017w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final long f1018x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final A.f f1019y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final r f1020z;

    static {
        AbstractC0145x.a("media3.exoplayer.smoothstreaming");
    }

    public d(C0144w c0144w, g gVar, r rVar, f fVar, k kVar, A.j jVar, k kVar2, long j2) {
        this.f1010I = c0144w;
        C0141t c0141t = c0144w.f4172b;
        c0141t.getClass();
        Uri uriWithAppendedPath = c0141t.f4165a;
        this.f1008G = null;
        if (uriWithAppendedPath.equals(Uri.EMPTY)) {
            uriWithAppendedPath = null;
        } else {
            String path = uriWithAppendedPath.getPath();
            if (path != null) {
                Matcher matcher = w.f4552j.matcher(path);
                if (matcher.matches() && matcher.group(1) == null) {
                    uriWithAppendedPath = Uri.withAppendedPath(uriWithAppendedPath, "Manifest");
                }
            }
        }
        this.f1012r = uriWithAppendedPath;
        this.f1013s = gVar;
        this.f1020z = rVar;
        this.f1014t = fVar;
        this.f1015u = kVar;
        this.f1016v = jVar;
        this.f1017w = kVar2;
        this.f1018x = j2;
        this.f1019y = a(null);
        this.f1011q = false;
        this.f1002A = new ArrayList();
    }

    @Override // L.AbstractC0045a
    public final A b(C c2, e eVar, long j2) {
        A.f fVarA = a(c2);
        A.f fVar = new A.f(this.m.f6c, 0, c2);
        c cVar = new c(this.f1008G, this.f1014t, this.f1006E, this.f1015u, this.f1016v, fVar, this.f1017w, fVarA, this.f1005D, eVar);
        this.f1002A.add(cVar);
        return cVar;
    }

    @Override // P.j
    public final A0.g c(l lVar, long j2, long j3, IOException iOException, int i2) {
        long jMin;
        s sVar = (s) lVar;
        long j4 = sVar.f1852j;
        Uri uri = sVar.m.f4853l;
        C0064u c0064u = new C0064u(j3);
        int i3 = sVar.f1854l;
        this.f1017w.getClass();
        if (!(iOException instanceof D) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof p048t.r) && !(iOException instanceof o)) {
            int i4 = i.f4798k;
            Throwable cause = iOException;
            while (true) {
                if (cause == null) {
                    jMin = Math.min((i2 - 1) * 1000, 5000);
                    break;
                }
                if ((cause instanceof i) && ((i) cause).f4799j == 2008) {
                    jMin = -9223372036854775807L;
                    break;
                }
                cause = cause.getCause();
            }
        } else {
            jMin = -9223372036854775807L;
            break;
        }
        A0.g gVar = jMin == -9223372036854775807L ? p.f1848o : new A0.g(0, jMin, false);
        this.f1019y.g(c0064u, i3, iOException, !gVar.a());
        return gVar;
    }

    @Override // L.AbstractC0045a
    public final synchronized C0144w i() {
        return this.f1010I;
    }

    @Override // L.AbstractC0045a
    public final void k() {
        this.f1005D.a();
    }

    @Override // P.j
    public final void l(l lVar, long j2, long j3) {
        s sVar = (s) lVar;
        long j4 = sVar.f1852j;
        Uri uri = sVar.m.f4853l;
        C0064u c0064u = new C0064u(j3);
        this.f1017w.getClass();
        this.f1019y.d(c0064u, sVar.f1854l);
        this.f1008G = (K.c) sVar.f1856o;
        this.f1007F = j2 - j3;
        w();
        if (this.f1008G.f1042d) {
            this.f1009H.postDelayed(new B.r(this, 3), Math.max(0L, (this.f1007F + 5000) - SystemClock.elapsedRealtime()));
        }
    }

    @Override // P.j
    public final void m(l lVar, long j2, long j3, boolean z2) {
        s sVar = (s) lVar;
        long j4 = sVar.f1852j;
        Uri uri = sVar.m.f4853l;
        C0064u c0064u = new C0064u(j3);
        this.f1017w.getClass();
        this.f1019y.c(c0064u, sVar.f1854l, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // L.AbstractC0045a
    public final void o(z zVar) {
        this.f1006E = zVar;
        Looper looperMyLooper = Looper.myLooper();
        w.j jVar = this.f1315p;
        p044r.k.h(jVar);
        A.j jVar2 = this.f1016v;
        jVar2.c(looperMyLooper, jVar);
        jVar2.b();
        if (this.f1011q) {
            this.f1005D = new k(14);
            w();
            return;
        }
        this.f1003B = this.f1013s.e();
        p pVar = new p("SsMediaSource");
        this.f1004C = pVar;
        this.f1005D = pVar;
        this.f1009H = w.m(null);
        x();
    }

    @Override // L.AbstractC0045a
    public final void q(A a2) {
        c cVar = (c) a2;
        for (M.j jVar : cVar.f1000v) {
            jVar.B(null);
        }
        cVar.f998t = null;
        this.f1002A.remove(a2);
    }

    @Override // L.AbstractC0045a
    public final void s() {
        this.f1008G = this.f1011q ? this.f1008G : null;
        this.f1003B = null;
        this.f1007F = 0L;
        p pVar = this.f1004C;
        if (pVar != null) {
            pVar.e(null);
            this.f1004C = null;
        }
        Handler handler = this.f1009H;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f1009H = null;
        }
        this.f1016v.release();
    }

    @Override // L.AbstractC0045a
    public final synchronized void v(C0144w c0144w) {
        this.f1010I = c0144w;
    }

    public final void w() {
        g0 g0Var;
        char c2;
        char c3 = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f1002A;
            if (i2 >= arrayList.size()) {
                break;
            }
            c cVar = (c) arrayList.get(i2);
            K.c cVar2 = this.f1008G;
            cVar.f999u = cVar2;
            for (M.j jVar : cVar.f1000v) {
                b bVar = (b) jVar.f1506n;
                K.b[] bVarArr = bVar.f986f.f1044f;
                int i3 = bVar.f982b;
                K.b bVar2 = bVarArr[i3];
                int i4 = bVar2.f1034k;
                long[] jArr = bVar2.f1037o;
                K.b bVar3 = cVar2.f1044f[i3];
                if (i4 == 0 || bVar3.f1034k == 0) {
                    bVar.f987g += i4;
                } else {
                    int i5 = i4 - 1;
                    long jB = bVar2.b(i5) + jArr[i5];
                    long j2 = bVar3.f1037o[0];
                    if (jB <= j2) {
                        bVar.f987g += i4;
                    } else {
                        bVar.f987g = w.e(jArr, j2, true) + bVar.f987g;
                    }
                }
                bVar.f986f = cVar2;
            }
            InterfaceC0069z interfaceC0069z = cVar.f998t;
            interfaceC0069z.getClass();
            interfaceC0069z.s(cVar);
            i2++;
        }
        K.b[] bVarArr2 = this.f1008G.f1044f;
        int length = bVarArr2.length;
        long jMax = Long.MIN_VALUE;
        int i6 = 0;
        long jMax2 = Long.MAX_VALUE;
        while (i6 < length) {
            K.b bVar4 = bVarArr2[i6];
            int i7 = bVar4.f1034k;
            long[] jArr2 = bVar4.f1037o;
            if (i7 > 0) {
                c2 = c3;
                jMax2 = Math.min(jMax2, jArr2[c2]);
                int i8 = bVar4.f1034k - 1;
                jMax = Math.max(jMax, bVar4.b(i8) + jArr2[i8]);
            } else {
                c2 = c3;
            }
            i6++;
            c3 = c2;
            bVarArr2 = bVarArr2;
        }
        if (jMax2 == Long.MAX_VALUE) {
            long j3 = this.f1008G.f1042d ? -9223372036854775807L : 0L;
            K.c cVar3 = this.f1008G;
            boolean z2 = cVar3.f1042d;
            g0Var = new g0(j3, 0L, 0L, 0L, true, z2, z2, cVar3, i());
        } else {
            K.c cVar4 = this.f1008G;
            if (cVar4.f1042d) {
                long j4 = cVar4.f1046h;
                if (j4 != -9223372036854775807L && j4 > 0) {
                    jMax2 = Math.max(jMax2, jMax - j4);
                }
                long j5 = jMax2;
                long j6 = jMax - j5;
                long J2 = j6 - w.J(this.f1018x);
                if (J2 < 5000000) {
                    J2 = Math.min(5000000L, j6 / 2);
                }
                g0Var = new g0(-9223372036854775807L, j6, j5, J2, true, true, true, this.f1008G, i());
            } else {
                long j7 = cVar4.f1045g;
                if (j7 == -9223372036854775807L) {
                    j7 = jMax - jMax2;
                }
                long j8 = j7;
                long j9 = jMax2;
                g0Var = new g0(-9223372036854775807L, -9223372036854775807L, j9 + j8, j8, j9, 0L, true, false, false, this.f1008G, i(), null);
            }
        }
        p(g0Var);
    }

    public final void x() {
        if (this.f1004C.c()) {
            return;
        }
        s sVar = new s(this.f1003B, this.f1012r, 4, this.f1020z);
        p pVar = this.f1004C;
        k kVar = this.f1017w;
        int i2 = sVar.f1854l;
        pVar.f(sVar, this, kVar.H(i2));
        this.f1019y.h(new C0064u(sVar.f1853k), i2, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
