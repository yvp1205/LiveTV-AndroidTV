package T;

/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final D f2267c = new D(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2269b;

    public D(long j2, long j3) {
        this.f2268a = j2;
        this.f2269b = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && D.class == obj.getClass()) {
            D d2 = (D) obj;
            if (this.f2268a == d2.f2268a && this.f2269b == d2.f2269b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f2268a) * 31) + ((int) this.f2269b);
    }

    public final String toString() {
        return "[timeUs=" + this.f2268a + ", position=" + this.f2269b + "]";
    }
}
