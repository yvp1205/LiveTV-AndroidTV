package p037o;

import android.util.Pair;
import p044r.k;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final L f3992a = new L();

    static {
        w.E(0);
        w.E(1);
        w.E(2);
    }

    public int a(boolean z2) {
        return p() ? -1 : 0;
    }

    public abstract int b(Object obj);

    public int c(boolean z2) {
        if (p()) {
            return -1;
        }
        return o() - 1;
    }

    public final int d(int i2, M m, N n2, int i3, boolean z2) {
        int i4 = f(i2, m, false).f3970c;
        if (m(i4, n2, 0L).f3990o != i2) {
            return i2 + 1;
        }
        int iE = e(i4, i3, z2);
        if (iE == -1) {
            return -1;
        }
        return m(iE, n2, 0L).f3989n;
    }

    public int e(int i2, int i3, boolean z2) {
        if (i3 == 0) {
            if (i2 == c(z2)) {
                return -1;
            }
            return i2 + 1;
        }
        if (i3 == 1) {
            return i2;
        }
        if (i3 == 2) {
            return i2 == c(z2) ? a(z2) : i2 + 1;
        }
        throw new IllegalStateException();
    }

    public final boolean equals(Object obj) {
        int iC;
        if (this != obj) {
            if (obj instanceof O) {
                O o2 = (O) obj;
                if (o2.o() == o() && o2.h() == h()) {
                    N n2 = new N();
                    M m = new M();
                    N n3 = new N();
                    M m2 = new M();
                    for (int i2 = 0; i2 < o(); i2++) {
                        if (m(i2, n2, 0L).equals(o2.m(i2, n3, 0L))) {
                        }
                    }
                    for (int i3 = 0; i3 < h(); i3++) {
                        if (f(i3, m, true).equals(o2.f(i3, m2, true))) {
                        }
                    }
                    int iA = a(true);
                    if (iA == o2.a(true) && (iC = c(true)) == o2.c(true)) {
                        while (iA != iC) {
                            int iE = e(iA, 0, true);
                            if (iE == o2.e(iA, 0, true)) {
                                iA = iE;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public abstract M f(int i2, M m, boolean z2);

    public M g(Object obj, M m) {
        return f(b(obj), m, true);
    }

    public abstract int h();

    public final int hashCode() {
        N n2 = new N();
        M m = new M();
        int iO = o() + 217;
        for (int i2 = 0; i2 < o(); i2++) {
            iO = (iO * 31) + m(i2, n2, 0L).hashCode();
        }
        int iH = h() + (iO * 31);
        for (int i3 = 0; i3 < h(); i3++) {
            iH = (iH * 31) + f(i3, m, true).hashCode();
        }
        int iA = a(true);
        while (iA != -1) {
            iH = (iH * 31) + iA;
            iA = e(iA, 0, true);
        }
        return iH;
    }

    public final Pair i(N n2, M m, int i2, long j2) {
        Pair pairJ = j(n2, m, i2, j2, 0L);
        pairJ.getClass();
        return pairJ;
    }

    public final Pair j(N n2, M m, int i2, long j2, long j3) {
        k.e(i2, o());
        m(i2, n2, j3);
        if (j2 == -9223372036854775807L) {
            j2 = n2.f3988l;
            if (j2 == -9223372036854775807L) {
                return null;
            }
        }
        int i3 = n2.f3989n;
        f(i3, m, false);
        while (i3 < n2.f3990o && m.f3972e != j2) {
            int i4 = i3 + 1;
            if (f(i4, m, false).f3972e > j2) {
                break;
            }
            i3 = i4;
        }
        f(i3, m, true);
        long jMin = j2 - m.f3972e;
        long j4 = m.f3971d;
        if (j4 != -9223372036854775807L) {
            jMin = Math.min(jMin, j4 - 1);
        }
        long jMax = Math.max(0L, jMin);
        Object obj = m.f3969b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(jMax));
    }

    public int k(int i2, int i3) {
        if (i3 == 0) {
            if (i2 == a(false)) {
                return -1;
            }
            return i2 - 1;
        }
        if (i3 == 1) {
            return i2;
        }
        if (i3 == 2) {
            return i2 == a(false) ? c(false) : i2 - 1;
        }
        throw new IllegalStateException();
    }

    public abstract Object l(int i2);

    public abstract N m(int i2, N n2, long j2);

    public final void n(int i2, N n2) {
        m(i2, n2, 0L);
    }

    public abstract int o();

    public final boolean p() {
        return o() == 0;
    }
}
