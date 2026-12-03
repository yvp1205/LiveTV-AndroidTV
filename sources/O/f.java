package O;

import S0.AbstractC0097z;
import S0.I;
import S0.X;
import S0.Y;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextUtils;
import java.util.Objects;
import p037o.C0136n;
import p037o.P;
import p037o.Q;
import p052v.AbstractC0154f;

/* JADX INFO: loaded from: classes.dex */
public final class f extends p implements Comparable {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final int f1685A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final int f1686B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int f1687C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final int f1688D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final boolean f1689E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final boolean f1690F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final boolean f1691G;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f1692n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f1693o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f1694p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final j f1695q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f1696r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f1697s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f1698t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f1699u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f1700v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f1701w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f1702x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f1703y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final boolean f1704z;

    /* JADX WARN: Code duplicated, block: B:113:0x0186  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:89:0x0144  */
    /* JADX WARN: Code duplicated, block: B:90:0x0146  */
    /* JADX WARN: Code duplicated, block: B:93:0x014f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0151  */
    public f(int i2, P p2, int i3, j jVar, int i4, boolean z2, e eVar, int i5) {
        int i6;
        int iB;
        boolean z3;
        int iB2;
        boolean z4;
        boolean z5;
        boolean z6;
        Q q2;
        super(i2, p2, i3);
        this.f1695q = jVar;
        boolean z7 = jVar.f1722u;
        I i7 = jVar.f4026l;
        I i8 = jVar.f4023i;
        int i9 = z7 ? 24 : 16;
        int i10 = 0;
        this.f1700v = false;
        this.f1694p = r.d(this.m.f4130d);
        this.f1696r = AbstractC0154f.m(i4, false);
        int i11 = 0;
        while (true) {
            i6 = Integer.MAX_VALUE;
            if (i11 >= i8.size()) {
                iB = 0;
                i11 = Integer.MAX_VALUE;
                break;
            } else {
                iB = r.b(this.m, (String) i8.get(i11), false);
                if (iB > 0) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        this.f1698t = i11;
        this.f1697s = iB;
        int i12 = this.m.f4132f;
        this.f1699u = (i12 == 0 || i12 != 0) ? Integer.bitCount(0) : Integer.MAX_VALUE;
        C0136n c0136n = this.m;
        int i13 = c0136n.f4132f;
        this.f1701w = i13 == 0 || (i13 & 1) != 0;
        this.f1704z = (c0136n.f4131e & 1) != 0;
        String str = c0136n.f4139n;
        if (str != null) {
            switch (str) {
                case "audio/eac3-joc":
                case "audio/ac4":
                case "audio/iamf":
                    z3 = true;
                    break;
                default:
                    z3 = false;
                    break;
            }
        } else {
            z3 = false;
        }
        this.f1691G = z3;
        int i14 = c0136n.f4116C;
        this.f1685A = i14;
        this.f1686B = c0136n.f4117D;
        int i15 = c0136n.f4136j;
        this.f1687C = i15;
        this.f1693o = (i15 == -1 || i15 <= jVar.f4025k) && (i14 == -1 || i14 <= jVar.f4024j) && eVar.apply(c0136n);
        Configuration configuration = Resources.getSystem().getConfiguration();
        String[] strArrSplit = p044r.w.f4543a >= 24 ? configuration.getLocales().toLanguageTags().split(",", -1) : new String[]{configuration.locale.toLanguageTag()};
        for (int i16 = 0; i16 < strArrSplit.length; i16++) {
            strArrSplit[i16] = p044r.w.K(strArrSplit[i16]);
        }
        int i17 = 0;
        while (true) {
            if (i17 < strArrSplit.length) {
                iB2 = r.b(this.m, strArrSplit[i17], false);
                if (iB2 <= 0) {
                    i17++;
                }
            } else {
                iB2 = 0;
                i17 = Integer.MAX_VALUE;
            }
        }
        this.f1702x = i17;
        this.f1703y = iB2;
        for (int i18 = 0; i18 < i7.size(); i18++) {
            String str2 = this.m.f4139n;
            if (str2 != null && str2.equals(i7.get(i18))) {
                i6 = i18;
                this.f1688D = i6;
                if ((i4 & 384) == 128) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                this.f1689E = z4;
                if ((i4 & 64) == 64) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                this.f1690F = z5;
                boolean z8 = this.f1693o;
                j jVar2 = this.f1695q;
                z6 = jVar2.f1724w;
                q2 = jVar2.m;
                if (AbstractC0154f.m(i4, z6) && (z8 || jVar2.f1721t)) {
                    q2.getClass();
                    if (AbstractC0154f.m(i4, false) || !z8 || this.m.f4136j == -1 || ((!jVar2.f1725x && z2) || (i9 & i4) == 0)) {
                        i10 = 1;
                    } else {
                        i10 = 2;
                    }
                }
                this.f1692n = i10;
            }
        }
        this.f1688D = i6;
        if ((i4 & 384) == 128) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.f1689E = z4;
        if ((i4 & 64) == 64) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f1690F = z5;
        boolean z9 = this.f1693o;
        j jVar3 = this.f1695q;
        z6 = jVar3.f1724w;
        q2 = jVar3.m;
        if (AbstractC0154f.m(i4, z6)) {
            q2.getClass();
            if (AbstractC0154f.m(i4, false)) {
                i10 = 1;
            } else {
                i10 = 1;
            }
        }
        this.f1692n = i10;
    }

    @Override // O.p
    public final int a() {
        return this.f1692n;
    }

    @Override // O.p
    public final boolean b(p pVar) {
        int i2;
        String str;
        f fVar = (f) pVar;
        C0136n c0136n = fVar.m;
        this.f1695q.getClass();
        C0136n c0136n2 = this.m;
        int i3 = c0136n2.f4116C;
        if (i3 == -1 || i3 != c0136n.f4116C) {
            return false;
        }
        return (this.f1700v || ((str = c0136n2.f4139n) != null && TextUtils.equals(str, c0136n.f4139n))) && (i2 = c0136n2.f4117D) != -1 && i2 == c0136n.f4117D && this.f1689E == fVar.f1689E && this.f1690F == fVar.f1690F;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(f fVar) {
        boolean z2 = this.f1696r;
        boolean z3 = this.f1693o;
        Y yA = (z3 && z2) ? r.f1760i : r.f1760i.a();
        boolean z4 = fVar.f1696r;
        int i2 = fVar.f1687C;
        AbstractC0097z abstractC0097zC = AbstractC0097z.f2255a.c(z2, z4);
        Integer numValueOf = Integer.valueOf(this.f1698t);
        Integer numValueOf2 = Integer.valueOf(fVar.f1698t);
        X x2 = X.f2176l;
        AbstractC0097z abstractC0097zB = abstractC0097zC.b(numValueOf, numValueOf2, x2).a(this.f1697s, fVar.f1697s).a(this.f1699u, fVar.f1699u).c(this.f1704z, fVar.f1704z).c(this.f1701w, fVar.f1701w).b(Integer.valueOf(this.f1702x), Integer.valueOf(fVar.f1702x), x2).a(this.f1703y, fVar.f1703y).c(z3, fVar.f1693o).b(Integer.valueOf(this.f1688D), Integer.valueOf(fVar.f1688D), x2);
        this.f1695q.getClass();
        AbstractC0097z abstractC0097zB2 = abstractC0097zB.c(this.f1689E, fVar.f1689E).c(this.f1690F, fVar.f1690F).c(this.f1691G, fVar.f1691G).b(Integer.valueOf(this.f1685A), Integer.valueOf(fVar.f1685A), yA).b(Integer.valueOf(this.f1686B), Integer.valueOf(fVar.f1686B), yA);
        if (Objects.equals(this.f1694p, fVar.f1694p)) {
            abstractC0097zB2 = abstractC0097zB2.b(Integer.valueOf(this.f1687C), Integer.valueOf(i2), yA);
        }
        return abstractC0097zB2.e();
    }
}
