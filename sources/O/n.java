package O;

import S0.AbstractC0097z;
import S0.I;
import S0.X;
import S0.Y;
import p037o.P;
import p052v.AbstractC0154f;

/* JADX INFO: loaded from: classes.dex */
public final class n extends p implements Comparable {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f1733n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f1734o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f1735p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f1736q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f1737r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f1738s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f1739t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f1740u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f1741v;

    public n(int i2, P p2, int i3, j jVar, int i4, String str) {
        int iB;
        super(i2, p2, i3);
        int i5 = 0;
        this.f1734o = AbstractC0154f.m(i4, false);
        int i6 = this.m.f4131e;
        jVar.getClass();
        I i7 = jVar.f4027n;
        this.f1735p = (i6 & 1) != 0;
        this.f1736q = (i6 & 2) != 0;
        I iN = i7.isEmpty() ? I.n("") : i7;
        int i8 = 0;
        while (true) {
            if (i8 >= iN.size()) {
                iB = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                iB = r.b(this.m, (String) iN.get(i8), false);
                if (iB > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.f1737r = i8;
        this.f1738s = iB;
        int i9 = this.m.f4132f;
        int i10 = jVar.f4028o;
        Y y2 = r.f1760i;
        int iBitCount = (i9 == 0 || i9 != i10) ? Integer.bitCount(i9 & i10) : Integer.MAX_VALUE;
        this.f1739t = iBitCount;
        this.f1741v = (this.m.f4132f & 1088) != 0;
        int iB2 = r.b(this.m, str, r.d(str) == null);
        this.f1740u = iB2;
        boolean z2 = iB > 0 || (i7.isEmpty() && iBitCount > 0) || this.f1735p || (this.f1736q && iB2 > 0);
        if (AbstractC0154f.m(i4, jVar.f1724w) && z2) {
            i5 = 1;
        }
        this.f1733n = i5;
    }

    @Override // O.p
    public final int a() {
        return this.f1733n;
    }

    @Override // O.p
    public final /* bridge */ /* synthetic */ boolean b(p pVar) {
        return false;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(n nVar) {
        AbstractC0097z abstractC0097zC = AbstractC0097z.f2255a.c(this.f1734o, nVar.f1734o);
        Integer numValueOf = Integer.valueOf(this.f1737r);
        Integer numValueOf2 = Integer.valueOf(nVar.f1737r);
        X x2 = X.f2175k;
        X x3 = X.f2176l;
        AbstractC0097z abstractC0097zB = abstractC0097zC.b(numValueOf, numValueOf2, x3);
        int i2 = nVar.f1738s;
        int i3 = this.f1738s;
        AbstractC0097z abstractC0097zA = abstractC0097zB.a(i3, i2);
        int i4 = nVar.f1739t;
        int i5 = this.f1739t;
        AbstractC0097z abstractC0097zC2 = abstractC0097zA.a(i5, i4).c(this.f1735p, nVar.f1735p);
        Boolean boolValueOf = Boolean.valueOf(this.f1736q);
        Boolean boolValueOf2 = Boolean.valueOf(nVar.f1736q);
        if (i3 != 0) {
            x2 = x3;
        }
        AbstractC0097z abstractC0097zA2 = abstractC0097zC2.b(boolValueOf, boolValueOf2, x2).a(this.f1740u, nVar.f1740u);
        if (i5 == 0) {
            abstractC0097zA2 = abstractC0097zA2.d(this.f1741v, nVar.f1741v);
        }
        return abstractC0097zA2.e();
    }
}
