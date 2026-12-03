package T;

import p037o.C0135m;

/* JADX INFO: loaded from: classes.dex */
public final class E implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public q f2275f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public I f2276g;

    public E(int i2, int i3, String str) {
        this.f2270a = i2;
        this.f2271b = i3;
        this.f2272c = str;
    }

    @Override // T.o
    public final void a(long j2, long j3) {
        if (j2 == 0 || this.f2274e == 1) {
            this.f2274e = 1;
            this.f2273d = 0;
        }
    }

    @Override // T.o
    public final void c(q qVar) {
        this.f2275f = qVar;
        I iE = qVar.E(1024, 4);
        this.f2276g = iE;
        C0135m c0135m = new C0135m();
        c0135m.m = p037o.C.m(this.f2272c);
        B.z.p(c0135m, iE);
        this.f2275f.k();
        this.f2275f.s(new F());
        this.f2274e = 1;
    }

    @Override // T.o
    public final boolean g(p pVar) {
        int i2 = this.f2271b;
        int i3 = this.f2270a;
        p044r.k.g((i3 == -1 || i2 == -1) ? false : true);
        p044r.o oVar = new p044r.o(i2);
        ((C0109l) pVar).x(oVar.f4528a, 0, i2, false);
        return oVar.A() == i3;
    }

    @Override // T.o
    public final int i(p pVar, s sVar) {
        int i2 = this.f2274e;
        if (i2 != 1) {
            if (i2 == 2) {
                return -1;
            }
            throw new IllegalStateException();
        }
        I i3 = this.f2276g;
        i3.getClass();
        int iB = i3.b(pVar, 1024, true);
        if (iB != -1) {
            this.f2273d += iB;
            return 0;
        }
        this.f2274e = 2;
        this.f2276g.d(0L, 1, this.f2273d, 0, null);
        this.f2273d = 0;
        return 0;
    }

    @Override // T.o
    public final void release() {
    }
}
