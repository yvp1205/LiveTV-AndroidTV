package p060z0;

import T.AbstractC0099b;
import T.C0098a;
import T.I;
import T.K;
import T.q;
import java.util.Collections;
import p037o.C;
import p037o.C0135m;
import p037o.C0136n;
import p037o.D;
import p044r.k;
import p044r.o;

/* JADX INFO: loaded from: classes.dex */
public final class s implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f6137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final K f6138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public I f6139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f6140f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0136n f6141g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6142h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6143i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6144j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6145k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f6146l;
    public boolean m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f6147n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f6148o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f6149p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f6150q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f6151r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f6152s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f6153t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f6154u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f6155v;

    public s(String str, int i2) {
        this.f6135a = str;
        this.f6136b = i2;
        o oVar = new o(1024);
        this.f6137c = oVar;
        byte[] bArr = oVar.f4528a;
        this.f6138d = new K(bArr, bArr.length);
        this.f6146l = -9223372036854775807L;
    }

    @Override // p060z0.h
    public final void a() {
        this.f6142h = 0;
        this.f6146l = -9223372036854775807L;
        this.m = false;
    }

    @Override // p060z0.h
    public final void c(o oVar) throws D {
        int i2;
        int i3;
        boolean zH;
        k.h(this.f6139e);
        while (oVar.a() > 0) {
            int i4 = this.f6142h;
            if (i4 != 0) {
                if (i4 != 1) {
                    o oVar2 = this.f6137c;
                    K k2 = this.f6138d;
                    if (i4 == 2) {
                        int iU = ((this.f6145k & (-225)) << 8) | oVar.u();
                        this.f6144j = iU;
                        if (iU > oVar2.f4528a.length) {
                            oVar2.D(iU);
                            byte[] bArr = oVar2.f4528a;
                            k2.getClass();
                            k2.p(bArr, bArr.length);
                        }
                        this.f6143i = 0;
                        this.f6142h = 3;
                    } else {
                        if (i4 != 3) {
                            throw new IllegalStateException();
                        }
                        int iMin = Math.min(oVar.a(), this.f6144j - this.f6143i);
                        oVar.f(k2.f2289b, this.f6143i, iMin);
                        int i5 = this.f6143i + iMin;
                        this.f6143i = i5;
                        if (i5 == this.f6144j) {
                            k2.q(0);
                            if (k2.h()) {
                                if (this.m) {
                                }
                                this.f6142h = 0;
                            } else {
                                this.m = true;
                                int i6 = k2.i(1);
                                int i7 = i6 == 1 ? k2.i(1) : 0;
                                this.f6147n = i7;
                                if (i7 != 0) {
                                    throw D.a(null, null);
                                }
                                if (i6 == 1) {
                                    k2.i((k2.i(2) + 1) * 8);
                                }
                                if (!k2.h()) {
                                    throw D.a(null, null);
                                }
                                this.f6148o = k2.i(6);
                                int i8 = k2.i(4);
                                int i9 = k2.i(3);
                                if (i8 != 0 || i9 != 0) {
                                    throw D.a(null, null);
                                }
                                if (i6 == 0) {
                                    int iG = k2.g();
                                    int iB = k2.b();
                                    C0098a c0098aP = AbstractC0099b.p(k2, true);
                                    this.f6155v = c0098aP.f2294a;
                                    this.f6152s = c0098aP.f2295b;
                                    this.f6154u = c0098aP.f2296c;
                                    int iB2 = iB - k2.b();
                                    k2.q(iG);
                                    byte[] bArr2 = new byte[(iB2 + 7) / 8];
                                    k2.j(bArr2, iB2);
                                    C0135m c0135m = new C0135m();
                                    c0135m.f4089a = this.f6140f;
                                    c0135m.m = C.m("audio/mp4a-latm");
                                    c0135m.f4098j = this.f6155v;
                                    c0135m.f4079B = this.f6154u;
                                    c0135m.f4080C = this.f6152s;
                                    c0135m.f4103p = Collections.singletonList(bArr2);
                                    c0135m.f4092d = this.f6135a;
                                    c0135m.f4094f = this.f6136b;
                                    C0136n c0136n = new C0136n(c0135m);
                                    if (!c0136n.equals(this.f6141g)) {
                                        this.f6141g = c0136n;
                                        this.f6153t = 1024000000 / ((long) c0136n.f4117D);
                                        this.f6139e.a(c0136n);
                                    }
                                } else {
                                    int i10 = k2.i((k2.i(2) + 1) * 8);
                                    int iB3 = k2.b();
                                    C0098a c0098aP2 = AbstractC0099b.p(k2, true);
                                    this.f6155v = c0098aP2.f2294a;
                                    this.f6152s = c0098aP2.f2295b;
                                    this.f6154u = c0098aP2.f2296c;
                                    k2.t(i10 - (iB3 - k2.b()));
                                }
                                int i11 = k2.i(3);
                                this.f6149p = i11;
                                if (i11 == 0) {
                                    k2.t(8);
                                } else if (i11 == 1) {
                                    k2.t(9);
                                } else if (i11 == 3 || i11 == 4 || i11 == 5) {
                                    k2.t(6);
                                } else {
                                    if (i11 != 6 && i11 != 7) {
                                        throw new IllegalStateException();
                                    }
                                    k2.t(1);
                                }
                                boolean zH2 = k2.h();
                                this.f6150q = zH2;
                                this.f6151r = 0L;
                                if (zH2) {
                                    if (i6 == 1) {
                                        this.f6151r = k2.i((k2.i(2) + 1) * 8);
                                    } else {
                                        do {
                                            zH = k2.h();
                                            this.f6151r = (this.f6151r << 8) + ((long) k2.i(8));
                                        } while (zH);
                                    }
                                }
                                if (k2.h()) {
                                    k2.t(8);
                                }
                            }
                            if (this.f6147n != 0) {
                                throw D.a(null, null);
                            }
                            if (this.f6148o != 0) {
                                throw D.a(null, null);
                            }
                            if (this.f6149p != 0) {
                                throw D.a(null, null);
                            }
                            int i12 = 0;
                            do {
                                i2 = k2.i(8);
                                i12 += i2;
                            } while (i2 == 255);
                            int iG2 = k2.g();
                            if ((iG2 & 7) == 0) {
                                oVar2.G(iG2 >> 3);
                                i3 = 0;
                            } else {
                                k2.j(oVar2.f4528a, i12 * 8);
                                i3 = 0;
                                oVar2.G(0);
                            }
                            this.f6139e.c(oVar2, i12, i3);
                            k.g(this.f6146l != -9223372036854775807L);
                            this.f6139e.d(this.f6146l, 1, i12, 0, null);
                            this.f6146l += this.f6153t;
                            if (this.f6150q) {
                                k2.t((int) this.f6151r);
                            }
                            this.f6142h = 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    int iU2 = oVar.u();
                    if ((iU2 & 224) == 224) {
                        this.f6145k = iU2;
                        this.f6142h = 2;
                    } else if (iU2 != 86) {
                        this.f6142h = 0;
                    }
                }
            } else if (oVar.u() == 86) {
                this.f6142h = 1;
            }
        }
    }

    @Override // p060z0.h
    public final void e(long j2, int i2) {
        this.f6146l = j2;
    }

    @Override // p060z0.h
    public final void f(q qVar, E e2) {
        e2.a();
        e2.b();
        this.f6139e = qVar.E(e2.f5942d, 1);
        e2.b();
        this.f6140f = e2.f5943e;
    }

    @Override // p060z0.h
    public final void d(boolean z2) {
    }
}
