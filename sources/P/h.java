package P;

import L.C;
import S0.I;
import S0.Z;
import S0.e0;
import android.content.Context;
import android.os.Handler;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import p048t.z;

/* JADX INFO: loaded from: classes.dex */
public final class h implements d, z {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Z f1814n = I.m(4300000L, 3200000L, 2400000L, 1700000L, 860000L);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Z f1815o = I.m(1500000L, 980000L, 750000L, 520000L, 290000L);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Z f1816p = I.m(2000000L, 1300000L, 1000000L, 860000L, 610000L);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Z f1817q = I.m(2500000L, 1700000L, 1200000L, 970000L, 680000L);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Z f1818r = I.m(4700000L, 2800000L, 2100000L, 1700000L, 980000L);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Z f1819s = I.m(2700000L, 2000000L, 1600000L, 1300000L, 1000000L);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static h f1820t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f1821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A.c f1822b = new A.c(18);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p044r.q f1823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u f1825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1826f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f1827g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f1828h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f1829i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f1830j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f1831k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f1832l;
    public int m;

    public h(Context context, Map map, int i2, p044r.q qVar, boolean z2) {
        this.f1821a = e0.a(map);
        this.f1825e = new u(i2);
        this.f1823c = qVar;
        this.f1824d = z2;
        if (context == null) {
            this.m = 0;
            this.f1831k = a(0);
            return;
        }
        p044r.n nVarC = p044r.n.c(context);
        int iD = nVarC.d();
        this.m = iD;
        this.f1831k = a(iD);
        f fVar = new f(this);
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = (CopyOnWriteArrayList) nVarC.f4523c;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            if (weakReference.get() == null) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        copyOnWriteArrayList.add(new WeakReference(fVar));
        ((Handler) nVarC.f4522b).post(new B.p(9, nVarC, fVar));
    }

    public final long a(int i2) {
        Integer numValueOf = Integer.valueOf(i2);
        e0 e0Var = this.f1821a;
        Long l2 = (Long) e0Var.get(numValueOf);
        if (l2 == null) {
            l2 = (Long) e0Var.get(0);
        }
        if (l2 == null) {
            l2 = 1000000L;
        }
        return l2.longValue();
    }

    public final void b(int i2, long j2, long j3) {
        final int i3;
        final long j4;
        final long j5;
        if (i2 == 0 && j2 == 0 && j3 == this.f1832l) {
            return;
        }
        this.f1832l = j3;
        for (final c cVar : (CopyOnWriteArrayList) this.f1822b.f1k) {
            if (cVar.f1801c) {
                i3 = i2;
                j4 = j2;
                j5 = j3;
            } else {
                i3 = i2;
                j4 = j2;
                j5 = j3;
                cVar.f1799a.post(new Runnable() { // from class: P.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        w.c cVar2 = cVar.f1800b;
                        E.l lVar = cVar2.f5322d;
                        w.a aVarF = cVar2.F(((I) lVar.f523b).isEmpty() ? null : (C) S0.r.j((I) lVar.f523b));
                        cVar2.J(aVarF, 1006, new p042q0.m(aVarF, i3, j4, j5));
                    }
                });
            }
            i2 = i3;
            j2 = j4;
            j3 = j5;
        }
    }
}
