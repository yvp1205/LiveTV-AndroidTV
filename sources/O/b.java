package O;

import S0.F;
import S0.I;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;
import p037o.C0136n;
import p037o.P;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final P.d f1661g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f1662h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f1663i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f1664j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f1665k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f1666l;
    public final float m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f1667n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final I f1668o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p044r.q f1669p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f1670q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1671r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1672s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f1673t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public M.n f1674u;

    public b(P p2, int[] iArr, P.d dVar, long j2, long j3, long j4, I i2) {
        super(p2, iArr);
        if (j4 < j2) {
            p044r.k.w("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j4 = j2;
        }
        this.f1661g = dVar;
        this.f1662h = j2 * 1000;
        this.f1663i = j3 * 1000;
        this.f1664j = j4 * 1000;
        this.f1665k = 1279;
        this.f1666l = 719;
        this.m = 0.7f;
        this.f1667n = 0.75f;
        this.f1668o = I.j(i2);
        this.f1669p = p044r.q.f4534a;
        this.f1670q = 1.0f;
        this.f1672s = 0;
        this.f1673t = -9223372036854775807L;
    }

    public static void v(ArrayList arrayList, long[] jArr) {
        long j2 = 0;
        for (long j3 : jArr) {
            j2 += j3;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            F f2 = (F) arrayList.get(i2);
            if (f2 != null) {
                f2.a(new a(j2, jArr[i2]));
            }
        }
    }

    public static long x(List list) {
        if (!list.isEmpty()) {
            M.n nVar = (M.n) S0.r.j(list);
            long j2 = nVar.f1488p;
            if (j2 != -9223372036854775807L) {
                long j3 = nVar.f1489q;
                if (j3 != -9223372036854775807L) {
                    return j3 - j2;
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override // O.c, O.t
    public final void d() {
        this.f1673t = -9223372036854775807L;
        this.f1674u = null;
    }

    @Override // O.c, O.t
    public final int f(long j2, List list) {
        int i2;
        int i3;
        this.f1669p.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = this.f1673t;
        if (j3 != -9223372036854775807L && jElapsedRealtime - j3 < 1000 && (list.isEmpty() || ((M.n) S0.r.j(list)).equals(this.f1674u))) {
            return list.size();
        }
        this.f1673t = jElapsedRealtime;
        this.f1674u = list.isEmpty() ? null : (M.n) S0.r.j(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long jA = p044r.w.A(((M.n) list.get(size - 1)).f1488p - j2, this.f1670q);
        long j4 = this.f1664j;
        if (jA >= j4) {
            x(list);
            C0136n c0136n = this.f1678d[w(jElapsedRealtime)];
            for (int i4 = 0; i4 < size; i4++) {
                M.n nVar = (M.n) list.get(i4);
                C0136n c0136n2 = nVar.m;
                if (p044r.w.A(nVar.f1488p - j2, this.f1670q) >= j4 && c0136n2.f4136j < c0136n.f4136j && (i2 = c0136n2.f4147v) != -1 && i2 <= this.f1666l && (i3 = c0136n2.f4146u) != -1 && i3 <= this.f1665k && i2 < c0136n.f4147v) {
                    return i4;
                }
            }
        }
        return size;
    }

    @Override // O.t
    public final void h(long j2, long j3, long j4, List list, M.o[] oVarArr) {
        long jX;
        this.f1669p.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i2 = this.f1671r;
        if (i2 >= oVarArr.length || !oVarArr[i2].next()) {
            int length = oVarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    jX = x(list);
                    break;
                }
                M.o oVar = oVarArr[i3];
                if (oVar.next()) {
                    jX = oVar.b() - oVar.u();
                    break;
                }
                i3++;
            }
        } else {
            M.o oVar2 = oVarArr[this.f1671r];
            jX = oVar2.b() - oVar2.u();
        }
        int i4 = this.f1672s;
        if (i4 == 0) {
            this.f1672s = 1;
            this.f1671r = w(jElapsedRealtime);
            return;
        }
        int i5 = this.f1671r;
        int iA = list.isEmpty() ? -1 : a(((M.n) S0.r.j(list)).m);
        if (iA != -1) {
            i4 = ((M.n) S0.r.j(list)).f1486n;
            i5 = iA;
        }
        int iW = w(jElapsedRealtime);
        if (iW != i5 && !s(jElapsedRealtime, i5)) {
            C0136n[] c0136nArr = this.f1678d;
            C0136n c0136n = c0136nArr[i5];
            C0136n c0136n2 = c0136nArr[iW];
            long jMin = this.f1662h;
            if (j4 != -9223372036854775807L) {
                jMin = Math.min((long) ((jX != -9223372036854775807L ? j4 - jX : j4) * this.f1667n), jMin);
            }
            int i6 = c0136n2.f4136j;
            int i7 = c0136n.f4136j;
            if ((i6 > i7 && j3 < jMin) || (i6 < i7 && j3 >= this.f1663i)) {
                iW = i5;
            }
        }
        if (iW != i5) {
            i4 = 3;
        }
        this.f1672s = i4;
        this.f1671r = iW;
    }

    @Override // O.c, O.t
    public final void j() {
        this.f1674u = null;
    }

    @Override // O.t
    public final int n() {
        return this.f1672s;
    }

    @Override // O.t
    public final int o() {
        return this.f1671r;
    }

    @Override // O.c, O.t
    public final void p(float f2) {
        this.f1670q = f2;
    }

    @Override // O.t
    public final Object q() {
        return null;
    }

    public final int w(long j2) {
        long j3;
        P.h hVar = (P.h) this.f1661g;
        synchronized (hVar) {
            j3 = hVar.f1831k;
        }
        long j4 = (long) (j3 * this.m);
        this.f1661g.getClass();
        long j5 = (long) (j4 / this.f1670q);
        if (!this.f1668o.isEmpty()) {
            int i2 = 1;
            while (i2 < this.f1668o.size() - 1 && ((a) this.f1668o.get(i2)).f1659a < j5) {
                i2++;
            }
            a aVar = (a) this.f1668o.get(i2 - 1);
            a aVar2 = (a) this.f1668o.get(i2);
            long j6 = aVar.f1659a;
            float f2 = (j5 - j6) / (aVar2.f1659a - j6);
            long j7 = aVar.f1660b;
            j5 = j7 + ((long) (f2 * (aVar2.f1660b - j7)));
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.f1676b; i4++) {
            if (j2 == Long.MIN_VALUE || !s(j2, i4)) {
                if (this.f1678d[i4].f4136j <= j5) {
                    return i4;
                }
                i3 = i4;
            }
        }
        return i3;
    }
}
