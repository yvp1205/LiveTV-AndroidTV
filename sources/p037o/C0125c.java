package p037o;

import B.z;
import p012e1.b;

/* JADX INFO: renamed from: o.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0125c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0125c f4053c = new C0125c(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f4055b;

    static {
        z.j(0, 1, 2, 3, 4);
    }

    public C0125c(int i2) {
        this.f4054a = i2;
    }

    public final b a() {
        if (this.f4055b == null) {
            this.f4055b = new b(this);
        }
        return this.f4055b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C0125c.class == obj.getClass() && this.f4054a == ((C0125c) obj).f4054a;
    }

    public final int hashCode() {
        return (((((527 + this.f4054a) * 961) + 1) * 31) + 1) * 31;
    }
}
