package L;

/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f1236b;

    public S(int i2, boolean z2) {
        this.f1235a = i2;
        this.f1236b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || S.class != obj.getClass()) {
            return false;
        }
        S s2 = (S) obj;
        return this.f1235a == s2.f1235a && this.f1236b == s2.f1236b;
    }

    public final int hashCode() {
        return (this.f1235a * 31) + (this.f1236b ? 1 : 0);
    }
}
