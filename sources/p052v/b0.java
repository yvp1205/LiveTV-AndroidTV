package p052v;

import L.C;
import L.k0;
import O.x;
import S0.Z;
import android.os.SystemClock;
import java.util.List;
import p037o.F;
import p037o.L;
import p037o.O;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final C f5133u = new C(new Object());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O f5134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f5135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0161m f5139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f5140g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k0 f5141h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final x f5142i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f5143j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C f5144k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f5145l;
    public final int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f5146n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final F f5147o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f5148p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile long f5149q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile long f5150r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile long f5151s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile long f5152t;

    public b0(O o2, C c2, long j2, long j3, int i2, C0161m c0161m, boolean z2, k0 k0Var, x xVar, List list, C c3, boolean z3, int i3, int i4, F f2, long j4, long j5, long j6, long j7, boolean z4) {
        this.f5134a = o2;
        this.f5135b = c2;
        this.f5136c = j2;
        this.f5137d = j3;
        this.f5138e = i2;
        this.f5139f = c0161m;
        this.f5140g = z2;
        this.f5141h = k0Var;
        this.f5142i = xVar;
        this.f5143j = list;
        this.f5144k = c3;
        this.f5145l = z3;
        this.m = i3;
        this.f5146n = i4;
        this.f5147o = f2;
        this.f5149q = j4;
        this.f5150r = j5;
        this.f5151s = j6;
        this.f5152t = j7;
        this.f5148p = z4;
    }

    public static b0 i(x xVar) {
        L l2 = O.f3992a;
        k0 k0Var = k0.f1403d;
        Z z2 = Z.f2178n;
        F f2 = F.f3951d;
        C c2 = f5133u;
        return new b0(l2, c2, -9223372036854775807L, 0L, 1, null, false, k0Var, xVar, z2, c2, false, 1, 0, f2, 0L, 0L, 0L, 0L, false);
    }

    public final b0 a() {
        return new b0(this.f5134a, this.f5135b, this.f5136c, this.f5137d, this.f5138e, this.f5139f, this.f5140g, this.f5141h, this.f5142i, this.f5143j, this.f5144k, this.f5145l, this.m, this.f5146n, this.f5147o, this.f5149q, this.f5150r, j(), SystemClock.elapsedRealtime(), this.f5148p);
    }

    public final b0 b(C c2) {
        return new b0(this.f5134a, this.f5135b, this.f5136c, this.f5137d, this.f5138e, this.f5139f, this.f5140g, this.f5141h, this.f5142i, this.f5143j, c2, this.f5145l, this.m, this.f5146n, this.f5147o, this.f5149q, this.f5150r, this.f5151s, this.f5152t, this.f5148p);
    }

    public final b0 c(C c2, long j2, long j3, long j4, long j5, k0 k0Var, x xVar, List list) {
        return new b0(this.f5134a, c2, j3, j4, this.f5138e, this.f5139f, this.f5140g, k0Var, xVar, list, this.f5144k, this.f5145l, this.m, this.f5146n, this.f5147o, this.f5149q, j5, j2, SystemClock.elapsedRealtime(), this.f5148p);
    }

    public final b0 d(int i2, int i3, boolean z2) {
        return new b0(this.f5134a, this.f5135b, this.f5136c, this.f5137d, this.f5138e, this.f5139f, this.f5140g, this.f5141h, this.f5142i, this.f5143j, this.f5144k, z2, i2, i3, this.f5147o, this.f5149q, this.f5150r, this.f5151s, this.f5152t, this.f5148p);
    }

    public final b0 e(C0161m c0161m) {
        return new b0(this.f5134a, this.f5135b, this.f5136c, this.f5137d, this.f5138e, c0161m, this.f5140g, this.f5141h, this.f5142i, this.f5143j, this.f5144k, this.f5145l, this.m, this.f5146n, this.f5147o, this.f5149q, this.f5150r, this.f5151s, this.f5152t, this.f5148p);
    }

    public final b0 f(F f2) {
        return new b0(this.f5134a, this.f5135b, this.f5136c, this.f5137d, this.f5138e, this.f5139f, this.f5140g, this.f5141h, this.f5142i, this.f5143j, this.f5144k, this.f5145l, this.m, this.f5146n, f2, this.f5149q, this.f5150r, this.f5151s, this.f5152t, this.f5148p);
    }

    public final b0 g(int i2) {
        return new b0(this.f5134a, this.f5135b, this.f5136c, this.f5137d, i2, this.f5139f, this.f5140g, this.f5141h, this.f5142i, this.f5143j, this.f5144k, this.f5145l, this.m, this.f5146n, this.f5147o, this.f5149q, this.f5150r, this.f5151s, this.f5152t, this.f5148p);
    }

    public final b0 h(O o2) {
        return new b0(o2, this.f5135b, this.f5136c, this.f5137d, this.f5138e, this.f5139f, this.f5140g, this.f5141h, this.f5142i, this.f5143j, this.f5144k, this.f5145l, this.m, this.f5146n, this.f5147o, this.f5149q, this.f5150r, this.f5151s, this.f5152t, this.f5148p);
    }

    public final long j() {
        long j2;
        long j3;
        if (!k()) {
            return this.f5151s;
        }
        do {
            j2 = this.f5152t;
            j3 = this.f5151s;
        } while (j2 != this.f5152t);
        return w.J(w.V(j3) + ((long) ((SystemClock.elapsedRealtime() - j2) * this.f5147o.f3952a)));
    }

    public final boolean k() {
        return this.f5138e == 3 && this.f5145l && this.f5146n == 0;
    }
}
