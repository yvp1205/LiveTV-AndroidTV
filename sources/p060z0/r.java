package p060z0;

import C.p;
import T.I;
import T.q;
import java.util.Collections;
import p037o.C;
import p037o.C0128f;
import p037o.C0135m;
import p037o.C0136n;
import p044r.a;
import p044r.k;
import p044r.o;
import p044r.w;
import p046s.h;
import p052v.G;

/* JADX INFO: loaded from: classes.dex */
public final class r implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f6122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public I f6124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public q f6125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6126e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f6133l;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean[] f6127f = new boolean[3];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final G f6128g = new G(32);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final G f6129h = new G(33);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final G f6130i = new G(34);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final G f6131j = new G(39);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final G f6132k = new G(40);
    public long m = -9223372036854775807L;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final o f6134n = new o();

    public r(p pVar) {
        this.f6122a = pVar;
    }

    @Override // p060z0.h
    public final void a() {
        this.f6133l = 0L;
        this.m = -9223372036854775807L;
        p046s.o.a(this.f6127f);
        this.f6128g.d();
        this.f6129h.d();
        this.f6130i.d();
        this.f6131j.d();
        this.f6132k.d();
        ((p046s.r) this.f6122a.f340l).b(0);
        q qVar = this.f6125d;
        if (qVar != null) {
            qVar.f6115f = false;
            qVar.f6116g = false;
            qVar.f6117h = false;
            qVar.f6118i = false;
            qVar.f6119j = false;
        }
    }

    public final void b(byte[] bArr, int i2, int i3) {
        q qVar = this.f6125d;
        if (qVar.f6115f) {
            int i4 = qVar.f6113d;
            int i5 = (i2 + 2) - i4;
            if (i5 < i3) {
                qVar.f6116g = (bArr[i5] & 128) != 0;
                qVar.f6115f = false;
            } else {
                qVar.f6113d = (i3 - i2) + i4;
            }
        }
        if (!this.f6126e) {
            this.f6128g.a(bArr, i2, i3);
            this.f6129h.a(bArr, i2, i3);
            this.f6130i.a(bArr, i2, i3);
        }
        this.f6131j.a(bArr, i2, i3);
        this.f6132k.a(bArr, i2, i3);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x024a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:55:0x0195  */
    /* JADX WARN: Code duplicated, block: B:58:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:61:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:66:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:87:0x0230  */
    /* JADX WARN: Code duplicated, block: B:90:0x0235  */
    /* JADX WARN: Code duplicated, block: B:93:0x023a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0241  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p060z0.h
    public final void c(o oVar) {
        boolean z2;
        G g2;
        G g3;
        G g4;
        G g5;
        boolean zB;
        o oVar2;
        G g6;
        boolean z3;
        int i2;
        boolean z4;
        boolean z5;
        k.h(this.f6124c);
        int i3 = w.f4543a;
        while (oVar.a() > 0) {
            int i4 = oVar.f4529b;
            int i5 = oVar.f4530c;
            byte[] bArr = oVar.f4528a;
            this.f6133l += (long) oVar.a();
            int i6 = 0;
            this.f6124c.c(oVar, oVar.a(), 0);
            while (i4 < i5) {
                int iB = p046s.o.b(bArr, i4, i5, this.f6127f);
                if (iB == i5) {
                    b(bArr, i4, i5);
                    return;
                }
                int i7 = iB + 3;
                int i8 = (bArr[i7] & 126) >> 1;
                int i9 = iB - i4;
                if (i9 > 0) {
                    b(bArr, i4, iB);
                }
                int i10 = i5 - iB;
                long j2 = this.f6133l - ((long) i10);
                int i11 = i9 < 0 ? -i9 : i6;
                long j3 = this.m;
                p046s.r rVar = (p046s.r) this.f6122a.f340l;
                q qVar = this.f6125d;
                boolean z6 = this.f6126e;
                if (qVar.f6119j && qVar.f6116g) {
                    qVar.m = qVar.f6112c;
                    qVar.f6119j = false;
                } else {
                    if (qVar.f6117h || qVar.f6116g) {
                        if (z6 && qVar.f6118i) {
                            qVar.a(((int) (j2 - qVar.f6111b)) + i10);
                        }
                        qVar.f6120k = qVar.f6111b;
                        qVar.f6121l = qVar.f6114e;
                        qVar.m = qVar.f6112c;
                        qVar.f6118i = true;
                    }
                    z2 = this.f6126e;
                    g2 = this.f6128g;
                    g3 = this.f6129h;
                    g4 = this.f6130i;
                    if (!z2) {
                        g2.b(i11);
                        g3.b(i11);
                        g4.b(i11);
                        if (!g2.f4989c && g3.f4989c && g4.f4989c) {
                            String str = this.f6123b;
                            int i12 = g2.f4990d;
                            byte[] bArr2 = new byte[g3.f4990d + i12 + g4.f4990d];
                            System.arraycopy((byte[]) g2.f4991e, 0, bArr2, 0, i12);
                            System.arraycopy((byte[]) g3.f4991e, 0, bArr2, g2.f4990d, g3.f4990d);
                            System.arraycopy((byte[]) g4.f4991e, 0, bArr2, g2.f4990d + g3.f4990d, g4.f4990d);
                            String strB = null;
                            p046s.k kVarG = p046s.o.g((byte[]) g3.f4991e, 3, g3.f4990d, null);
                            h hVar = kVarG.f4678a;
                            if (hVar != null) {
                                strB = a.b(hVar.f4665a, hVar.f4666b, hVar.f4667c, hVar.f4668d, hVar.f4669e, hVar.f4670f);
                            }
                            C0135m c0135m = new C0135m();
                            c0135m.f4089a = str;
                            c0135m.m = C.m("video/hevc");
                            c0135m.f4098j = strB;
                            c0135m.f4107t = kVarG.f4681d;
                            c0135m.f4108u = kVarG.f4682e;
                            c0135m.f4078A = new C0128f(kVarG.f4685h, kVarG.f4686i, kVarG.f4687j, kVarG.f4679b + 8, kVarG.f4680c + 8, null);
                            c0135m.f4111x = kVarG.f4683f;
                            c0135m.f4102o = kVarG.f4684g;
                            c0135m.f4103p = Collections.singletonList(bArr2);
                            C0136n c0136n = new C0136n(c0135m);
                            this.f6124c.a(c0136n);
                            int i13 = c0136n.f4141p;
                            if (i13 == -1) {
                                throw new IllegalStateException();
                            }
                            rVar.getClass();
                            k.g(i13 >= 0);
                            rVar.f4721e = i13;
                            rVar.b(i13);
                            this.f6126e = true;
                        }
                    }
                    g5 = this.f6131j;
                    zB = g5.b(i11);
                    oVar2 = this.f6134n;
                    if (zB) {
                        oVar2.E((byte[]) g5.f4991e, p046s.o.k((byte[]) g5.f4991e, g5.f4990d));
                        oVar2.H(5);
                        rVar.a(j3, oVar2);
                    }
                    g6 = this.f6132k;
                    if (g6.b(i11)) {
                        oVar2.E((byte[]) g6.f4991e, p046s.o.k((byte[]) g6.f4991e, g6.f4990d));
                        oVar2.H(5);
                        rVar.a(j3, oVar2);
                    }
                    long j4 = this.m;
                    q qVar2 = this.f6125d;
                    boolean z7 = this.f6126e;
                    qVar2.f6116g = false;
                    qVar2.f6117h = false;
                    qVar2.f6114e = j4;
                    qVar2.f6113d = 0;
                    qVar2.f6111b = j2;
                    if (i8 >= 32 || i8 == 40) {
                        z3 = true;
                        i2 = 0;
                    } else {
                        if (!qVar2.f6118i || qVar2.f6119j) {
                            i2 = 0;
                        } else {
                            if (z7) {
                                qVar2.a(i10);
                            }
                            i2 = 0;
                            qVar2.f6118i = false;
                        }
                        if ((32 > i8 || i8 > 35) && i8 != 39) {
                            z3 = true;
                        } else {
                            z3 = true;
                            qVar2.f6117h = !qVar2.f6119j;
                            qVar2.f6119j = true;
                        }
                    }
                    if (i8 >= 16 || i8 > 21) {
                        z4 = i2;
                    } else {
                        z4 = z3 ? 1 : 0;
                    }
                    qVar2.f6112c = z4;
                    z5 = z3;
                    if (z4 == 0) {
                        z5 = z3;
                        if (i8 > 9) {
                            z5 = i2;
                        }
                    }
                    qVar2.f6115f = z5;
                    if (!this.f6126e) {
                        g2.e(i8);
                        g3.e(i8);
                        g4.e(i8);
                    }
                    g5.e(i8);
                    g6.e(i8);
                    i6 = i2;
                    i4 = i7;
                    i5 = i5;
                    bArr = bArr;
                }
                i5 = i5;
                bArr = bArr;
                z2 = this.f6126e;
                g2 = this.f6128g;
                g3 = this.f6129h;
                g4 = this.f6130i;
                if (!z2) {
                    g2.b(i11);
                    g3.b(i11);
                    g4.b(i11);
                    if (!g2.f4989c) {
                    }
                }
                g5 = this.f6131j;
                zB = g5.b(i11);
                oVar2 = this.f6134n;
                if (zB) {
                    oVar2.E((byte[]) g5.f4991e, p046s.o.k((byte[]) g5.f4991e, g5.f4990d));
                    oVar2.H(5);
                    rVar.a(j3, oVar2);
                }
                g6 = this.f6132k;
                if (g6.b(i11)) {
                    oVar2.E((byte[]) g6.f4991e, p046s.o.k((byte[]) g6.f4991e, g6.f4990d));
                    oVar2.H(5);
                    rVar.a(j3, oVar2);
                }
                long j5 = this.m;
                q qVar3 = this.f6125d;
                boolean z8 = this.f6126e;
                qVar3.f6116g = false;
                qVar3.f6117h = false;
                qVar3.f6114e = j5;
                qVar3.f6113d = 0;
                qVar3.f6111b = j2;
                if (i8 >= 32) {
                    z3 = true;
                    i2 = 0;
                } else {
                    z3 = true;
                    i2 = 0;
                }
                if (i8 >= 16) {
                    z4 = i2;
                } else {
                    z4 = i2;
                }
                qVar3.f6112c = z4;
                z5 = z3;
                if (z4 == 0) {
                    z5 = z3;
                    if (i8 > 9) {
                        z5 = i2;
                    }
                }
                qVar3.f6115f = z5;
                if (!this.f6126e) {
                    g2.e(i8);
                    g3.e(i8);
                    g4.e(i8);
                }
                g5.e(i8);
                g6.e(i8);
                i6 = i2;
                i4 = i7;
                i5 = i5;
                bArr = bArr;
            }
        }
    }

    @Override // p060z0.h
    public final void d(boolean z2) {
        k.h(this.f6124c);
        int i2 = w.f4543a;
        if (z2) {
            ((p046s.r) this.f6122a.f340l).b(0);
            q qVar = this.f6125d;
            long j2 = this.f6133l;
            qVar.m = qVar.f6112c;
            qVar.a((int) (j2 - qVar.f6111b));
            qVar.f6120k = qVar.f6111b;
            qVar.f6111b = j2;
            qVar.a(0);
            qVar.f6118i = false;
        }
    }

    @Override // p060z0.h
    public final void e(long j2, int i2) {
        this.m = j2;
    }

    @Override // p060z0.h
    public final void f(q qVar, E e2) {
        e2.a();
        e2.b();
        this.f6123b = e2.f5943e;
        e2.b();
        I iE = qVar.E(e2.f5942d, 2);
        this.f6124c = iE;
        this.f6125d = new q(iE);
        this.f6122a.i(qVar, e2);
    }
}
