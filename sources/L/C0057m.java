package L;

import java.util.List;

/* JADX INFO: renamed from: L.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0057m implements e0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final S0.Z f1410j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f1411k;

    public C0057m(List list, List list2) {
        S0.F fI = S0.I.i();
        p044r.k.c(list.size() == list2.size());
        for (int i2 = 0; i2 < list.size(); i2++) {
            fI.a(new C0056l((e0) list.get(i2), (List) list2.get(i2)));
        }
        this.f1410j = fI.f();
        this.f1411k = -9223372036854775807L;
    }

    @Override // L.e0
    public final boolean d() {
        int i2 = 0;
        while (true) {
            S0.Z z2 = this.f1410j;
            if (i2 >= z2.m) {
                return false;
            }
            if (((C0056l) z2.get(i2)).f1407j.d()) {
                return true;
            }
            i2++;
        }
    }

    @Override // L.e0
    public final long g() {
        int i2 = 0;
        long jMin = Long.MAX_VALUE;
        while (true) {
            S0.Z z2 = this.f1410j;
            if (i2 >= z2.m) {
                break;
            }
            long jG = ((C0056l) z2.get(i2)).f1407j.g();
            if (jG != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jG);
            }
            i2++;
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // L.e0
    public final boolean o(p052v.M m) {
        boolean zO;
        boolean z2 = false;
        do {
            long jG = g();
            if (jG == Long.MIN_VALUE) {
                return z2;
            }
            int i2 = 0;
            zO = false;
            while (true) {
                S0.Z z3 = this.f1410j;
                if (i2 >= z3.m) {
                    break;
                }
                long jG2 = ((C0056l) z3.get(i2)).f1407j.g();
                boolean z4 = jG2 != Long.MIN_VALUE && jG2 <= m.f5053a;
                if (jG2 == jG || z4) {
                    zO |= ((C0056l) z3.get(i2)).f1407j.o(m);
                }
                i2++;
            }
            z2 |= zO;
        } while (zO);
        return z2;
    }

    @Override // L.e0
    public final long p() {
        int i2 = 0;
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        while (true) {
            S0.Z z2 = this.f1410j;
            if (i2 >= z2.m) {
                break;
            }
            C0056l c0056l = (C0056l) z2.get(i2);
            long jP = c0056l.f1407j.p();
            S0.I i3 = c0056l.f1408k;
            if ((i3.contains(1) || i3.contains(2) || i3.contains(4)) && jP != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jP);
            }
            if (jP != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, jP);
            }
            i2++;
        }
        if (jMin != Long.MAX_VALUE) {
            this.f1411k = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j2 = this.f1411k;
        return j2 != -9223372036854775807L ? j2 : jMin2;
    }

    @Override // L.e0
    public final void v(long j2) {
        int i2 = 0;
        while (true) {
            S0.Z z2 = this.f1410j;
            if (i2 >= z2.m) {
                return;
            }
            ((C0056l) z2.get(i2)).v(j2);
            i2++;
        }
    }
}
