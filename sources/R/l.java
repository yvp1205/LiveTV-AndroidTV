package R;

import S0.Z;
import android.content.Context;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import p037o.C0128f;
import p037o.C0135m;
import p037o.C0136n;
import p037o.W;
import p037o.Y;
import p052v.C0161m;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f2038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0136n f2039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f2040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f2041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f2042f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f2043g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f2044h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2045i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2046j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f2047k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public z f2048l;
    public Executor m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ p f2049n;

    public l(p pVar, Context context) {
        this.f2049n = pVar;
        p044r.w.G(context);
        this.f2037a = new ArrayList();
        this.f2038b = new q();
        this.f2044h = -9223372036854775807L;
        this.f2048l = z.f2119f;
        this.m = p.f2052o;
    }

    public final void a(boolean z2) {
        this.f2045i = false;
        this.f2044h = -9223372036854775807L;
        p pVar = this.f2049n;
        if (pVar.f2065n == 1) {
            pVar.m++;
            C.d dVar = pVar.f2058f;
            if (z2) {
                r rVar = (r) dVar.f275k;
                u uVar = rVar.f2069b;
                uVar.m = 0L;
                uVar.f2100p = -1L;
                uVar.f2098n = -1L;
                rVar.f2074g = -9223372036854775807L;
                rVar.f2072e = -9223372036854775807L;
                rVar.d(1);
                rVar.f2075h = -9223372036854775807L;
            }
            v vVar = (v) dVar.f276l;
            p035n0.d dVar2 = vVar.f2105d;
            p010e.f fVar = vVar.f2107f;
            fVar.f2873a = 0;
            fVar.f2874b = 0;
            vVar.f2111j = -9223372036854775807L;
            p035n0.d dVar3 = vVar.f2106e;
            if (dVar3.g() > 0) {
                p044r.k.c(dVar3.g() > 0);
                while (dVar3.g() > 1) {
                    dVar3.d();
                }
                Object objD = dVar3.d();
                objD.getClass();
                dVar3.a(0L, (Long) objD);
            }
            if (vVar.f2108g != null) {
                dVar2.b();
            } else if (dVar2.g() > 0) {
                p044r.k.c(dVar2.g() > 0);
                while (dVar2.g() > 1) {
                    dVar2.d();
                }
                Object objD2 = dVar2.d();
                objD2.getClass();
                vVar.f2108g = (Y) objD2;
            }
            p044r.s sVar = pVar.f2063k;
            p044r.k.h(sVar);
            sVar.c(new B.r(pVar, 4));
        }
        this.f2047k = -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005f, code lost:
    
        if (r8 >= r4) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(long j2, boolean z2, long j3, long j4, H.p pVar) throws A {
        p pVar2 = this.f2049n;
        p044r.k.g(false);
        long j5 = j2 - this.f2042f;
        try {
            if (pVar2.f2054b.a(j5, j3, j4, this.f2040d, z2, this.f2038b) == 4) {
                return false;
            }
            if (j5 < this.f2043g && !z2) {
                ((g) pVar.f804l).G0((E.n) pVar.f803k, pVar.f802j);
                return true;
            }
            f(j3, j4);
            if (this.f2046j) {
                long j6 = this.f2047k;
                if (j6 != -9223372036854775807L) {
                    if (pVar2.m == 0) {
                        long j7 = pVar2.f2055c.f2111j;
                        if (j7 != -9223372036854775807L) {
                        }
                    }
                    return false;
                }
                e();
                this.f2046j = false;
                this.f2047k = -9223372036854775807L;
            }
            p044r.k.h(null);
            throw null;
        } catch (C0161m e2) {
            C0136n c0136n = this.f2039c;
            p044r.k.h(c0136n);
            throw new A(e2, c0136n);
        }
    }

    public final void c(C0136n c0136n) {
        p pVar = this.f2049n;
        p044r.k.g(pVar.f2065n == 0);
        C0128f c0128f = c0136n.f4115B;
        if (c0128f == null || !c0128f.d()) {
            c0128f = C0128f.f4061h;
        }
        if (c0128f.f4064c != 7 || p044r.w.f4543a < 34) {
        }
        p044r.q qVar = pVar.f2059g;
        Looper looperMyLooper = Looper.myLooper();
        p044r.k.h(looperMyLooper);
        pVar.f2063k = qVar.a(looperMyLooper, null);
        try {
            o oVar = pVar.f2056d;
            Z z2 = Z.f2178n;
            oVar.a();
            Pair pair = pVar.f2064l;
            if (pair == null) {
                throw null;
            }
            int i2 = ((p044r.p) pair.second).f4532a;
            throw null;
        } catch (W e2) {
            throw new A(e2, c0136n);
        }
    }

    public final void d(boolean z2) {
        ((r) this.f2049n.f2058f.f275k).c(z2);
    }

    public final void e() {
        if (this.f2039c == null) {
            return;
        }
        new ArrayList(this.f2037a);
        C0136n c0136n = this.f2039c;
        c0136n.getClass();
        p044r.k.h(null);
        C0128f c0128f = c0136n.f4115B;
        if (c0128f == null || !c0128f.d()) {
            C0128f c0128f2 = C0128f.f4061h;
        }
        int i2 = c0136n.f4146u;
        int i3 = c0136n.f4147v;
        p044r.k.b("width must be positive, but is: " + i2, i2 > 0);
        p044r.k.b("height must be positive, but is: " + i3, i3 > 0);
        throw null;
    }

    public final void f(long j2, long j3) {
        try {
            p.a(this.f2049n, j2, j3);
        } catch (C0161m e2) {
            C0136n c0136n = this.f2039c;
            if (c0136n == null) {
                c0136n = new C0136n(new C0135m());
            }
            throw new A(e2, c0136n);
        }
    }

    public final void g(int i2) {
        u uVar = ((r) this.f2049n.f2058f.f275k).f2069b;
        if (uVar.f2095j == i2) {
            return;
        }
        uVar.f2095j = i2;
        uVar.d(true);
    }

    public final void h(Surface surface, p044r.p pVar) {
        p pVar2 = this.f2049n;
        Pair pair = pVar2.f2064l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((p044r.p) pVar2.f2064l.second).equals(pVar)) {
            return;
        }
        pVar2.f2064l = Pair.create(surface, pVar);
        int i2 = pVar.f4532a;
    }

    public final void i(float f2) {
        ((r) this.f2049n.f2058f.f275k).h(f2);
    }

    public final void j(long j2, long j3, long j4, long j5) {
        if (this.f2041e == j3) {
            int i2 = (this.f2042f > j4 ? 1 : (this.f2042f == j4 ? 0 : -1));
        }
        this.f2040d = j2;
        this.f2041e = j3;
        this.f2042f = j4;
        this.f2043g = j5;
    }

    public final void k(List list) {
        ArrayList arrayList = this.f2037a;
        if (arrayList.equals(list)) {
            return;
        }
        arrayList.clear();
        arrayList.addAll(list);
        arrayList.addAll(this.f2049n.f2057e);
        e();
    }
}
