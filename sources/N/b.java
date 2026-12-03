package N;

import S0.A;
import S0.C0089q;
import S0.F;
import S0.G;
import S0.I;
import S0.X;
import S0.Z;
import java.util.ArrayList;
import p044r.k;

/* JADX INFO: loaded from: classes.dex */
public final class b implements a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final A f1592k = new A(new C0089q(new A0.a(9), X.f2175k), new C0089q(new A0.a(10), X.f2176l));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f1593j = new ArrayList();

    @Override // N.a
    public final I b(long j2) {
        ArrayList arrayList = this.f1593j;
        if (!arrayList.isEmpty()) {
            if (j2 >= ((p042q0.a) arrayList.get(0)).f4410b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    p042q0.a aVar = (p042q0.a) arrayList.get(i2);
                    if (j2 >= aVar.f4410b && j2 < aVar.f4412d) {
                        arrayList2.add(aVar);
                    }
                    if (j2 < aVar.f4410b) {
                        break;
                    }
                }
                Z zP = I.p(f1592k, arrayList2);
                F fI = I.i();
                for (int i3 = 0; i3 < zP.m; i3++) {
                    fI.c(((p042q0.a) zP.get(i3)).f4409a);
                }
                return fI.f();
            }
        }
        G g2 = I.f2152k;
        return Z.f2178n;
    }

    @Override // N.a
    public final void clear() {
        this.f1593j.clear();
    }

    @Override // N.a
    public final boolean d(p042q0.a aVar, long j2) {
        long j3 = aVar.f4410b;
        k.c(j3 != -9223372036854775807L);
        k.c(aVar.f4411c != -9223372036854775807L);
        boolean z2 = j3 <= j2 && j2 < aVar.f4412d;
        ArrayList arrayList = this.f1593j;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j3 >= ((p042q0.a) arrayList.get(size)).f4410b) {
                arrayList.add(size + 1, aVar);
                return z2;
            }
        }
        arrayList.add(0, aVar);
        return z2;
    }

    @Override // N.a
    public final long i(long j2) {
        int i2 = 0;
        long jMin = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.f1593j;
            if (i2 >= arrayList.size()) {
                break;
            }
            long j3 = ((p042q0.a) arrayList.get(i2)).f4410b;
            long j4 = ((p042q0.a) arrayList.get(i2)).f4412d;
            if (j2 < j3) {
                if (jMin != -9223372036854775807L) {
                    jMin = Math.min(jMin, j3);
                    break;
                }
                jMin = j3;
                break;
            }
            if (j2 < j4) {
                jMin = jMin == -9223372036854775807L ? j4 : Math.min(jMin, j4);
            }
            i2++;
        }
        if (jMin != -9223372036854775807L) {
            return jMin;
        }
        return Long.MIN_VALUE;
    }

    @Override // N.a
    public final long k(long j2) {
        ArrayList arrayList = this.f1593j;
        if (arrayList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j2 < ((p042q0.a) arrayList.get(0)).f4410b) {
            return -9223372036854775807L;
        }
        long jMax = ((p042q0.a) arrayList.get(0)).f4410b;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            long j3 = ((p042q0.a) arrayList.get(i2)).f4410b;
            long j4 = ((p042q0.a) arrayList.get(i2)).f4412d;
            if (j4 > j2) {
                if (j3 > j2) {
                    break;
                }
                jMax = Math.max(jMax, j3);
            } else {
                jMax = Math.max(jMax, j4);
            }
        }
        return jMax;
    }

    @Override // N.a
    public final void o(long j2) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f1593j;
            if (i2 >= arrayList.size()) {
                return;
            }
            long j3 = ((p042q0.a) arrayList.get(i2)).f4410b;
            if (j2 > j3 && j2 > ((p042q0.a) arrayList.get(i2)).f4412d) {
                arrayList.remove(i2);
                i2--;
            } else if (j2 < j3) {
                return;
            }
            i2++;
        }
    }
}
