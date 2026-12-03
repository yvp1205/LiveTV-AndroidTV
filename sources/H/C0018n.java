package H;

import S0.e0;
import p037o.C0136n;

/* JADX INFO: renamed from: H.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0018n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0136n f796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e0 f797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f798e;

    public C0018n(C0136n c0136n, int i2, int i3, e0 e0Var, String str) {
        this.f794a = i2;
        this.f795b = i3;
        this.f796c = c0136n;
        this.f797d = e0.a(e0Var);
        this.f798e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0018n.class == obj.getClass()) {
            C0018n c0018n = (C0018n) obj;
            if (this.f794a == c0018n.f794a && this.f795b == c0018n.f795b && this.f796c.equals(c0018n.f796c)) {
                e0 e0Var = c0018n.f797d;
                e0 e0Var2 = this.f797d;
                e0Var2.getClass();
                if (S0.r.f(e0Var2, e0Var) && this.f798e.equals(c0018n.f798e)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f798e.hashCode() + ((this.f797d.hashCode() + ((this.f796c.hashCode() + ((((217 + this.f794a) * 31) + this.f795b) * 31)) * 31)) * 31);
    }
}
