package O;

import H.C0015k;
import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;
import p037o.C0136n;
import p037o.P;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P f1675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f1677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0136n[] f1678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f1679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1680f;

    public c(P p2, int[] iArr) {
        int i2 = 0;
        p044r.k.g(iArr.length > 0);
        p2.getClass();
        this.f1675a = p2;
        int length = iArr.length;
        this.f1676b = length;
        this.f1678d = new C0136n[length];
        for (int i3 = 0; i3 < iArr.length; i3++) {
            this.f1678d[i3] = p2.f3996d[iArr[i3]];
        }
        Arrays.sort(this.f1678d, new C0015k(1));
        this.f1677c = new int[this.f1676b];
        while (true) {
            int i4 = this.f1676b;
            if (i2 >= i4) {
                this.f1679e = new long[i4];
                return;
            } else {
                this.f1677c[i2] = p2.a(this.f1678d[i2]);
                i2++;
            }
        }
    }

    @Override // O.t
    public final int a(C0136n c0136n) {
        for (int i2 = 0; i2 < this.f1676b; i2++) {
            if (this.f1678d[i2] == c0136n) {
                return i2;
            }
        }
        return -1;
    }

    @Override // O.t
    public final C0136n c(int i2) {
        return this.f1678d[i2];
    }

    @Override // O.t
    public final int e(int i2) {
        return this.f1677c[i2];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f1675a.equals(cVar.f1675a) && Arrays.equals(this.f1677c, cVar.f1677c)) {
                return true;
            }
        }
        return false;
    }

    @Override // O.t
    public int f(long j2, List list) {
        return list.size();
    }

    public final int hashCode() {
        if (this.f1680f == 0) {
            this.f1680f = Arrays.hashCode(this.f1677c) + (System.identityHashCode(this.f1675a) * 31);
        }
        return this.f1680f;
    }

    @Override // O.t
    public final boolean i(long j2, int i2) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zS = s(jElapsedRealtime, i2);
        int i3 = 0;
        while (i3 < this.f1676b && !zS) {
            zS = (i3 == i2 || s(jElapsedRealtime, i3)) ? false : true;
            i3++;
        }
        if (!zS) {
            return false;
        }
        long[] jArr = this.f1679e;
        long j3 = jArr[i2];
        int i4 = p044r.w.f4543a;
        long j4 = jElapsedRealtime + j2;
        if (((j2 ^ j4) & (jElapsedRealtime ^ j4)) < 0) {
            j4 = Long.MAX_VALUE;
        }
        jArr[i2] = Math.max(j3, j4);
        return true;
    }

    @Override // O.t
    public final int k() {
        return this.f1677c[o()];
    }

    @Override // O.t
    public final P l() {
        return this.f1675a;
    }

    @Override // O.t
    public final int length() {
        return this.f1677c.length;
    }

    @Override // O.t
    public final C0136n m() {
        return this.f1678d[o()];
    }

    @Override // O.t
    public final boolean s(long j2, int i2) {
        return this.f1679e[i2] > j2;
    }

    @Override // O.t
    public final int u(int i2) {
        for (int i3 = 0; i3 < this.f1676b; i3++) {
            if (this.f1677c[i3] == i2) {
                return i3;
            }
        }
        return -1;
    }

    @Override // O.t
    public void d() {
    }

    @Override // O.t
    public void j() {
    }

    @Override // O.t
    public final void b(boolean z2) {
    }

    @Override // O.t
    public void p(float f2) {
    }
}
