package L;

import java.util.Objects;

/* JADX INFO: renamed from: L.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0066w extends AbstractC0062s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f1444e = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f1446d;

    public C0066w(p037o.O o2, Object obj, Object obj2) {
        super(o2);
        this.f1445c = obj;
        this.f1446d = obj2;
    }

    @Override // L.AbstractC0062s, p037o.O
    public final int b(Object obj) {
        Object obj2;
        if (f1444e.equals(obj) && (obj2 = this.f1446d) != null) {
            obj = obj2;
        }
        return this.f1431b.b(obj);
    }

    @Override // L.AbstractC0062s, p037o.O
    public final p037o.M f(int i2, p037o.M m, boolean z2) {
        this.f1431b.f(i2, m, z2);
        if (Objects.equals(m.f3969b, this.f1446d) && z2) {
            m.f3969b = f1444e;
        }
        return m;
    }

    @Override // L.AbstractC0062s, p037o.O
    public final Object l(int i2) {
        Object objL = this.f1431b.l(i2);
        int i3 = p044r.w.f4543a;
        return Objects.equals(objL, this.f1446d) ? f1444e : objL;
    }

    @Override // L.AbstractC0062s, p037o.O
    public final p037o.N m(int i2, p037o.N n2, long j2) {
        this.f1431b.m(i2, n2, j2);
        if (Objects.equals(n2.f3977a, this.f1445c)) {
            n2.f3977a = p037o.N.f3975q;
        }
        return n2;
    }
}
