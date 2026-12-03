package K0;

import p029l.q;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H0.b f1107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f1108b;

    public m(H0.b bVar, q qVar) {
        E1.h.e(qVar, "_windowInsetsCompat");
        this.f1107a = bVar;
        this.f1108b = qVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!m.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        E1.h.c(obj, "null cannot be cast to non-null type androidx.window.layout.WindowMetrics");
        m mVar = (m) obj;
        return E1.h.a(this.f1107a, mVar.f1107a) && E1.h.a(this.f1108b, mVar.f1108b);
    }

    public final int hashCode() {
        return this.f1108b.hashCode() + (this.f1107a.hashCode() * 31);
    }

    public final String toString() {
        return "WindowMetrics( bounds=" + this.f1107a + ", windowInsetsCompat=" + this.f1108b + ')';
    }
}
