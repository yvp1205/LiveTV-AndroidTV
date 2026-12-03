package E1;

/* JADX INFO: loaded from: classes.dex */
public final class j implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f625a;

    public j(Class cls) {
        this.f625a = cls;
    }

    @Override // E1.d
    public final Class a() {
        return this.f625a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            return h.a(this.f625a, ((j) obj).f625a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f625a.hashCode();
    }

    public final String toString() {
        return this.f625a.toString() + " (Kotlin reflection is not available)";
    }
}
