package p059z;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5906b;

    public q(long j2, long j3) {
        this.f5905a = j2;
        this.f5906b = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && q.class == obj.getClass()) {
            q qVar = (q) obj;
            if (this.f5905a == qVar.f5905a && this.f5906b == qVar.f5906b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f5905a) * 31) + ((int) this.f5906b);
    }
}
