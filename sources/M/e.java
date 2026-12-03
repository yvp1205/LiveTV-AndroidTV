package M;

import T.C;
import T.I;
import T.q;
import T.s;
import android.util.SparseArray;
import p037o.C0136n;

/* JADX INFO: loaded from: classes.dex */
public final class e implements q, g {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final d f1473s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final s f1474t;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final T.o f1475j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f1476k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0136n f1477l;
    public final SparseArray m = new SparseArray();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1478n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public C.d f1479o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f1480p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public C f1481q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C0136n[] f1482r;

    static {
        d dVar = new d();
        dVar.f1472b = new p028k1.c(5);
        f1473s = dVar;
        f1474t = new s();
    }

    public e(T.o oVar, int i2, C0136n c0136n) {
        this.f1475j = oVar;
        this.f1476k = i2;
        this.f1477l = c0136n;
    }

    @Override // T.q
    public final I E(int i2, int i3) {
        SparseArray sparseArray = this.m;
        c cVar = (c) sparseArray.get(i2);
        if (cVar == null) {
            p044r.k.g(this.f1482r == null);
            cVar = new c(i2, i3, i3 == this.f1476k ? this.f1477l : null);
            C.d dVar = this.f1479o;
            long j2 = this.f1480p;
            if (dVar == null) {
                cVar.f1469e = cVar.f1467c;
            } else {
                cVar.f1470f = j2;
                I iB0 = dVar.b0(i3);
                cVar.f1469e = iB0;
                C0136n c0136n = cVar.f1468d;
                if (c0136n != null) {
                    iB0.a(c0136n);
                }
            }
            sparseArray.put(i2, cVar);
        }
        return cVar;
    }

    public final void a(C.d dVar, long j2, long j3) {
        this.f1479o = dVar;
        this.f1480p = j3;
        boolean z2 = this.f1478n;
        T.o oVar = this.f1475j;
        if (!z2) {
            oVar.c(this);
            if (j2 != -9223372036854775807L) {
                oVar.a(0L, j2);
            }
            this.f1478n = true;
            return;
        }
        if (j2 == -9223372036854775807L) {
            j2 = 0;
        }
        oVar.a(0L, j2);
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.m;
            if (i2 >= sparseArray.size()) {
                return;
            }
            c cVar = (c) sparseArray.valueAt(i2);
            if (dVar == null) {
                cVar.f1469e = cVar.f1467c;
            } else {
                cVar.f1470f = j3;
                I iB0 = dVar.b0(cVar.f1465a);
                cVar.f1469e = iB0;
                C0136n c0136n = cVar.f1468d;
                if (c0136n != null) {
                    iB0.a(c0136n);
                }
            }
            i2++;
        }
    }

    @Override // T.q
    public final void k() {
        SparseArray sparseArray = this.m;
        C0136n[] c0136nArr = new C0136n[sparseArray.size()];
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            C0136n c0136n = ((c) sparseArray.valueAt(i2)).f1468d;
            p044r.k.h(c0136n);
            c0136nArr[i2] = c0136n;
        }
        this.f1482r = c0136nArr;
    }

    @Override // T.q
    public final void s(C c2) {
        this.f1481q = c2;
    }
}
