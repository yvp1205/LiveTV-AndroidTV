package O;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f1660b;

    public a(long j2, long j3) {
        this.f1659a = j2;
        this.f1660b = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f1659a == aVar.f1659a && this.f1660b == aVar.f1660b;
    }

    public final int hashCode() {
        return (((int) this.f1659a) * 31) + ((int) this.f1660b);
    }
}
