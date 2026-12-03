package R;

import S0.Z;
import android.os.SystemClock;
import android.util.Pair;
import java.util.NoSuchElementException;
import java.util.concurrent.CopyOnWriteArraySet;
import p037o.C;
import p037o.C0135m;
import p037o.C0136n;
import p037o.Y;
import p052v.B;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C0.d f2052o = new C0.d(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f2053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f2054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v f2055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f2056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Z f2057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C.d f2058f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p044r.q f2059g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CopyOnWriteArraySet f2060h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C0136n f2061i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public B f2062j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p044r.s f2063k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Pair f2064l;
    public int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2065n;

    public p(j jVar) {
        l lVar = new l(this, jVar.f2028a);
        this.f2053a = lVar;
        p044r.q qVar = (p044r.q) jVar.f2034g;
        this.f2059g = qVar;
        r rVar = (r) jVar.f2030c;
        this.f2054b = rVar;
        rVar.f2078k = qVar;
        v vVar = new v(new A.c(this, 21), rVar);
        this.f2055c = vVar;
        o oVar = (o) jVar.f2032e;
        p044r.k.h(oVar);
        this.f2056d = oVar;
        this.f2057e = (Z) jVar.f2033f;
        this.f2058f = new C.d(rVar, vVar);
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        this.f2060h = copyOnWriteArraySet;
        this.f2065n = 0;
        copyOnWriteArraySet.add(lVar);
    }

    public static void a(p pVar, long j2, long j3) {
        v vVar = pVar.f2055c;
        p pVar2 = (p) vVar.f2102a.f1k;
        r rVar = vVar.f2103b;
        p010e.f fVar = vVar.f2107f;
        int i2 = fVar.f2874b;
        if (i2 == 0) {
            return;
        }
        if (i2 == 0) {
            throw new NoSuchElementException();
        }
        long j4 = ((long[]) fVar.f2876d)[fVar.f2873a];
        Long l2 = (Long) vVar.f2106e.e(j4);
        if (l2 != null && l2.longValue() != vVar.f2110i) {
            vVar.f2110i = l2.longValue();
            rVar.d(2);
        }
        int iA = vVar.f2103b.a(j4, j2, j3, vVar.f2110i, false, vVar.f2104c);
        if (iA != 0 && iA != 1) {
            if (iA != 2 && iA != 3 && iA != 4) {
                if (iA != 5) {
                    throw new IllegalStateException(String.valueOf(iA));
                }
                return;
            }
            vVar.f2111j = j4;
            fVar.b();
            for (l lVar : pVar2.f2060h) {
                lVar.m.execute(new k(lVar, lVar.f2048l, 2));
            }
            p044r.k.h(null);
            throw null;
        }
        vVar.f2111j = j4;
        Y y2 = (Y) vVar.f2105d.e(fVar.b());
        if (y2 != null && !y2.equals(Y.f4039d) && !y2.equals(vVar.f2109h)) {
            vVar.f2109h = y2;
            C0135m c0135m = new C0135m();
            c0135m.f4107t = y2.f4040a;
            c0135m.f4108u = y2.f4041b;
            c0135m.m = C.m("video/raw");
            pVar2.f2061i = new C0136n(c0135m);
            for (l lVar2 : pVar2.f2060h) {
                lVar2.m.execute(new k(lVar2, lVar2.f2048l, y2));
            }
        }
        boolean z2 = rVar.f2071d != 3;
        rVar.f2071d = 3;
        rVar.f2078k.getClass();
        rVar.f2073f = p044r.w.J(SystemClock.elapsedRealtime());
        if (z2 && pVar2.f2064l != null) {
            for (l lVar3 : pVar2.f2060h) {
                lVar3.m.execute(new k(lVar3, lVar3.f2048l, 1));
            }
        }
        if (pVar2.f2062j != null) {
            if (pVar2.f2061i == null) {
                new C0135m().a();
            }
            B b2 = pVar2.f2062j;
            pVar2.f2059g.getClass();
            System.nanoTime();
            b2.d();
        }
        p044r.k.h(null);
        throw null;
    }
}
