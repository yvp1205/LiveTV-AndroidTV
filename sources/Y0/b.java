package Y0;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f2516a;

    public b(Boolean bool) {
        this.f2516a = bool;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(b.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return p000a.a.q(this.f2516a, ((b) obj).f2516a);
    }

    public final int hashCode() {
        return p000a.a.r(this.f2516a) + (b.class.hashCode() * 31);
    }

    public final String toString() {
        return "ToggleMessage(enable=" + this.f2516a + ")";
    }
}
