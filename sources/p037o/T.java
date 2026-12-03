package p037o;

import B.z;
import S0.I;
import S0.M;
import S0.e0;
import S0.r;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4019e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4020f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f4021g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final I f4022h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final I f4023i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4024j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f4025k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final I f4026l;
    public final Q m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final I f4027n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f4028o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final e0 f4029p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final M f4030q;

    static {
        new T(new S());
        w.E(1);
        w.E(2);
        w.E(3);
        w.E(4);
        z.j(5, 6, 7, 8, 9);
        z.j(10, 11, 12, 13, 14);
        z.j(15, 16, 17, 18, 19);
        z.j(20, 21, 22, 23, 24);
        z.j(25, 26, 27, 28, 29);
        w.E(30);
        w.E(31);
    }

    public T(S s2) {
        this.f4015a = s2.f3999a;
        this.f4016b = s2.f4000b;
        this.f4017c = s2.f4001c;
        this.f4018d = s2.f4002d;
        this.f4019e = s2.f4003e;
        this.f4020f = s2.f4004f;
        this.f4021g = s2.f4005g;
        this.f4022h = s2.f4006h;
        this.f4023i = s2.f4007i;
        this.f4024j = s2.f4008j;
        this.f4025k = s2.f4009k;
        this.f4026l = s2.f4010l;
        this.m = s2.m;
        this.f4027n = s2.f4011n;
        this.f4028o = s2.f4012o;
        this.f4029p = e0.a(s2.f4013p);
        this.f4030q = M.j(s2.f4014q);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        T t2 = (T) obj;
        if (this.f4015a != t2.f4015a || this.f4016b != t2.f4016b || this.f4017c != t2.f4017c || this.f4018d != t2.f4018d || this.f4021g != t2.f4021g || this.f4019e != t2.f4019e || this.f4020f != t2.f4020f || !this.f4022h.equals(t2.f4022h) || !this.f4023i.equals(t2.f4023i) || this.f4024j != t2.f4024j || this.f4025k != t2.f4025k || !this.f4026l.equals(t2.f4026l) || !this.m.equals(t2.m) || !this.f4027n.equals(t2.f4027n) || this.f4028o != t2.f4028o) {
            return false;
        }
        e0 e0Var = t2.f4029p;
        e0 e0Var2 = this.f4029p;
        e0Var2.getClass();
        return r.f(e0Var2, e0Var) && this.f4030q.equals(t2.f4030q);
    }

    public int hashCode() {
        int iHashCode = (this.f4026l.hashCode() + ((((((this.f4023i.hashCode() + ((this.f4022h.hashCode() + ((((((((((((((this.f4015a + 31) * 31) + this.f4016b) * 31) + this.f4017c) * 31) + this.f4018d) * 28629151) + (this.f4021g ? 1 : 0)) * 31) + this.f4019e) * 31) + this.f4020f) * 31)) * 961)) * 961) + this.f4024j) * 31) + this.f4025k) * 31)) * 31;
        this.m.getClass();
        return this.f4030q.hashCode() + ((this.f4029p.hashCode() + ((((this.f4027n.hashCode() + ((iHashCode + 29791) * 31)) * 31) + this.f4028o) * 887503681)) * 31);
    }
}
