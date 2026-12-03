package O;

import S0.AbstractC0097z;
import S0.I;
import S0.X;
import S0.Y;
import java.util.Objects;
import p037o.C0136n;
import p037o.P;
import p052v.AbstractC0154f;

/* JADX INFO: loaded from: classes.dex */
public final class q extends p {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final boolean f1745A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final int f1746B;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f1747n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final j f1748o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f1749p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f1750q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f1751r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f1752s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f1753t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f1754u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f1755v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f1756w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f1757x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f1758y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final boolean f1759z;

    /* JADX WARN: Code duplicated, block: B:112:0x0138  */
    /* JADX WARN: Code duplicated, block: B:25:0x0042  */
    /* JADX WARN: Code duplicated, block: B:42:0x0068  */
    public q(int i2, P p2, int i3, j jVar, int i4, int i5, boolean z2) {
        boolean z3;
        boolean z4;
        int i6;
        int i7;
        C0136n c0136n;
        int i8;
        int i9;
        int i10;
        C0136n c0136n2;
        int i11;
        int i12;
        int i13;
        super(i2, p2, i3);
        this.f1748o = jVar;
        boolean z5 = jVar.f1720s;
        I i14 = jVar.f4022h;
        int i15 = z5 ? 24 : 16;
        int i16 = 0;
        this.f1757x = false;
        if (!z2 || (((i11 = (c0136n2 = this.m).f4146u) != -1 && i11 > jVar.f4015a) || ((i12 = c0136n2.f4147v) != -1 && i12 > jVar.f4016b))) {
            z3 = false;
        } else {
            float f2 = c0136n2.f4148w;
            if ((f2 == -1.0f || f2 <= jVar.f4017c) && ((i13 = c0136n2.f4136j) == -1 || i13 <= jVar.f4018d)) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        this.f1747n = z3;
        if (!z2 || (((i8 = (c0136n = this.m).f4146u) != -1 && i8 < 0) || ((i9 = c0136n.f4147v) != -1 && i9 < 0))) {
            z4 = false;
        } else {
            float f3 = c0136n.f4148w;
            if ((f3 == -1.0f || f3 >= 0) && ((i10 = c0136n.f4136j) == -1 || i10 >= 0)) {
                z4 = true;
            } else {
                z4 = false;
            }
        }
        this.f1749p = z4;
        this.f1750q = AbstractC0154f.m(i4, false);
        C0136n c0136n3 = this.m;
        float f4 = c0136n3.f4148w;
        this.f1751r = f4 != -1.0f && f4 >= 10.0f;
        this.f1752s = c0136n3.f4136j;
        int i17 = c0136n3.f4146u;
        this.f1753t = (i17 == -1 || (i7 = c0136n3.f4147v) == -1) ? -1 : i17 * i7;
        int i18 = c0136n3.f4132f;
        Y y2 = r.f1760i;
        int i19 = Integer.MAX_VALUE;
        this.f1755v = (i18 == 0 || i18 != 0) ? Integer.bitCount(0) : Integer.MAX_VALUE;
        int i20 = this.m.f4132f;
        this.f1756w = i20 == 0 || (i20 & 1) != 0;
        for (int i21 = 0; i21 < i14.size(); i21++) {
            String str = this.m.f4139n;
            if (str != null && str.equals(i14.get(i21))) {
                i19 = i21;
                break;
            }
        }
        this.f1754u = i19;
        this.f1759z = (i4 & 384) == 128;
        this.f1745A = (i4 & 64) == 64;
        C0136n c0136n4 = this.m;
        String str2 = c0136n4.f4139n;
        if (str2 != null) {
            i6 = 4;
            switch (str2) {
                case "video/dolby-vision":
                    i6 = 5;
                    break;
                case "video/av01":
                    break;
                case "video/hevc":
                    i6 = 3;
                    break;
                case "video/avc":
                    i6 = 1;
                    break;
                case "video/x-vnd.on2.vp9":
                    i6 = 2;
                    break;
                default:
                    i6 = 0;
                    break;
            }
        } else {
            i6 = 0;
        }
        this.f1746B = i6;
        boolean z6 = this.f1747n;
        j jVar2 = this.f1748o;
        if ((c0136n4.f4132f & 16384) == 0 && AbstractC0154f.m(i4, jVar2.f1724w) && (z6 || jVar2.f1719r)) {
            i16 = (AbstractC0154f.m(i4, false) && this.f1749p && z6 && c0136n4.f4136j != -1 && (i15 & i4) != 0) ? 2 : 1;
        }
        this.f1758y = i16;
    }

    public static int c(q qVar, q qVar2) {
        AbstractC0097z abstractC0097zB = AbstractC0097z.f2255a.c(qVar.f1750q, qVar2.f1750q).a(qVar.f1755v, qVar2.f1755v).c(qVar.f1756w, qVar2.f1756w).c(qVar.f1751r, qVar2.f1751r).c(qVar.f1747n, qVar2.f1747n).c(qVar.f1749p, qVar2.f1749p).b(Integer.valueOf(qVar.f1754u), Integer.valueOf(qVar2.f1754u), X.f2176l);
        boolean z2 = qVar.f1759z;
        AbstractC0097z abstractC0097zC = abstractC0097zB.c(z2, qVar2.f1759z);
        boolean z3 = qVar.f1745A;
        AbstractC0097z abstractC0097zC2 = abstractC0097zC.c(z3, qVar2.f1745A);
        if (z2 && z3) {
            abstractC0097zC2 = abstractC0097zC2.a(qVar.f1746B, qVar2.f1746B);
        }
        return abstractC0097zC2.e();
    }

    @Override // O.p
    public final int a() {
        return this.f1758y;
    }

    @Override // O.p
    public final boolean b(p pVar) {
        q qVar = (q) pVar;
        if (!this.f1757x && !Objects.equals(this.m.f4139n, qVar.m.f4139n)) {
            return false;
        }
        this.f1748o.getClass();
        return this.f1759z == qVar.f1759z && this.f1745A == qVar.f1745A;
    }
}
