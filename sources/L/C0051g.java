package L;

import java.util.ArrayList;

/* JADX INFO: renamed from: L.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0051g extends l0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f1364A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f1365B;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f1366u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f1367v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ArrayList f1368w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final p037o.N f1369x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public C0049e f1370y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public C0050f f1371z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0051g(AbstractC0045a abstractC0045a, long j2, boolean z2) {
        super(abstractC0045a);
        abstractC0045a.getClass();
        this.f1366u = j2;
        this.f1367v = z2;
        this.f1368w = new ArrayList();
        this.f1369x = new p037o.N();
    }

    @Override // L.l0
    public final void C(p037o.O o2) {
        if (this.f1371z != null) {
            return;
        }
        F(o2);
    }

    public final void F(p037o.O o2) {
        long j2;
        p037o.N n2 = this.f1369x;
        o2.n(0, n2);
        long j3 = n2.f3991p;
        C0049e c0049e = this.f1370y;
        long j4 = this.f1366u;
        ArrayList arrayList = this.f1368w;
        if (c0049e == null || arrayList.isEmpty()) {
            this.f1364A = j3;
            this.f1365B = j4 != Long.MIN_VALUE ? j3 + j4 : Long.MIN_VALUE;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                C0048d c0048d = (C0048d) arrayList.get(i2);
                long j5 = this.f1364A;
                long j6 = this.f1365B;
                c0048d.f1354n = j5;
                c0048d.f1355o = j6;
            }
            j2 = 0;
        } else {
            j2 = this.f1364A - j3;
            j4 = j4 == Long.MIN_VALUE ? Long.MIN_VALUE : this.f1365B - j3;
        }
        try {
            C0049e c0049e2 = new C0049e(o2, j2, j4);
            this.f1370y = c0049e2;
            p(c0049e2);
        } catch (C0050f e2) {
            this.f1371z = e2;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                ((C0048d) arrayList.get(i3)).f1356p = this.f1371z;
            }
        }
    }

    @Override // L.AbstractC0045a
    public final A b(C c2, P.e eVar, long j2) {
        C0048d c0048d = new C0048d(this.f1409t.b(c2, eVar, j2), this.f1367v, this.f1364A, this.f1365B);
        this.f1368w.add(c0048d);
        return c0048d;
    }

    @Override // L.AbstractC0055k, L.AbstractC0045a
    public final void k() throws C0050f {
        C0050f c0050f = this.f1371z;
        if (c0050f != null) {
            throw c0050f;
        }
        super.k();
    }

    @Override // L.AbstractC0045a
    public final void q(A a2) {
        ArrayList arrayList = this.f1368w;
        p044r.k.g(arrayList.remove(a2));
        this.f1409t.q(((C0048d) a2).f1351j);
        if (arrayList.isEmpty()) {
            C0049e c0049e = this.f1370y;
            c0049e.getClass();
            F(c0049e.f1431b);
        }
    }

    @Override // L.AbstractC0055k, L.AbstractC0045a
    public final void s() {
        super.s();
        this.f1371z = null;
        this.f1370y = null;
    }
}
