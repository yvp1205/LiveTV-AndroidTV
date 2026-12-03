package p052v;

import L.C;
import L.c0;
import O.r;
import p031l1.n;
import p037o.C0135m;
import p037o.C0136n;
import p037o.O;
import p044r.k;
import p044r.q;
import p050u.f;
import w.j;

/* JADX INFO: renamed from: v.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0154f implements d0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f5175k;
    public g0 m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5177n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public j f5178o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public q f5179p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5180q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public c0 f5181r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public C0136n[] f5182s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f5183t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f5184u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f5186w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f5187x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public r f5189z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f5174j = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final n f5176l = new n();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f5185v = Long.MIN_VALUE;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public O f5188y = O.f3992a;

    public AbstractC0154f(int i2) {
        this.f5175k = i2;
    }

    public static int f(int i2, int i3, int i4, int i5) {
        return i2 | i3 | i4 | 128 | i5;
    }

    public static boolean m(int i2, boolean z2) {
        int i3 = i2 & 7;
        if (i3 != 4) {
            return z2 && i3 == 3;
        }
        return true;
    }

    public abstract int B(C0136n c0136n);

    public int C() {
        return 0;
    }

    public final C0161m g(Exception exc, C0136n c0136n, boolean z2, int i2) {
        int iB;
        if (c0136n == null || this.f5187x) {
            iB = 4;
        } else {
            this.f5187x = true;
            try {
                iB = B(c0136n) & 7;
                this.f5187x = false;
            } catch (C0161m unused) {
                this.f5187x = false;
                iB = 4;
            } catch (Throwable th) {
                this.f5187x = false;
                throw th;
            }
        }
        return new C0161m(1, exc, i2, j(), this.f5177n, c0136n, c0136n == null ? 4 : iB, z2);
    }

    public N i() {
        return null;
    }

    public abstract String j();

    public final boolean k() {
        return this.f5185v == Long.MIN_VALUE;
    }

    public abstract boolean l();

    public abstract boolean n();

    public abstract void o();

    public abstract void q(long j2, boolean z2);

    public final int w(n nVar, f fVar, int i2) {
        c0 c0Var = this.f5181r;
        c0Var.getClass();
        int iK = c0Var.k(nVar, fVar, i2);
        if (iK == -4) {
            if (fVar.g(4)) {
                this.f5185v = Long.MIN_VALUE;
                return this.f5186w ? -4 : -3;
            }
            long j2 = fVar.f4876p + this.f5183t;
            fVar.f4876p = j2;
            this.f5185v = Math.max(this.f5185v, j2);
            return iK;
        }
        if (iK == -5) {
            C0136n c0136n = (C0136n) nVar.f3666k;
            c0136n.getClass();
            long j3 = c0136n.f4144s;
            if (j3 != Long.MAX_VALUE) {
                C0135m c0135mA = c0136n.a();
                c0135mA.f4105r = j3 + this.f5183t;
                nVar.f3666k = new C0136n(c0135mA);
            }
        }
        return iK;
    }

    public abstract void x(long j2, long j3);

    public final void y(C0136n[] c0136nArr, c0 c0Var, long j2, long j3, C c2) {
        k.g(!this.f5186w);
        this.f5181r = c0Var;
        if (this.f5185v == Long.MIN_VALUE) {
            this.f5185v = j2;
        }
        this.f5182s = c0136nArr;
        this.f5183t = j3;
        v(c0136nArr, j2, j3, c2);
    }

    public final void z() {
        k.g(this.f5180q == 0);
        this.f5176l.j();
        s();
    }

    public void h() {
    }

    public void r() {
    }

    public void s() {
    }

    public void t() {
    }

    public void u() {
    }

    public void A(float f2, float f3) {
    }

    @Override // p052v.d0
    public void b(int i2, Object obj) {
    }

    public void p(boolean z2, boolean z3) {
    }

    public void v(C0136n[] c0136nArr, long j2, long j3, C c2) {
    }
}
