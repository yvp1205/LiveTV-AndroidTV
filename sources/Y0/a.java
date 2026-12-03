package Y0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f2515a;

    public a(Boolean bool) {
        this.f2515a = bool;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(a.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return p000a.a.q(this.f2515a, ((a) obj).f2515a);
    }

    public final int hashCode() {
        return p000a.a.r(this.f2515a) + (a.class.hashCode() * 31);
    }

    public final String toString() {
        return "IsEnabledMessage(enabled=" + this.f2515a + ")";
    }
}
