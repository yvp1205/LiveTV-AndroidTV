package p034n;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3736b;

    public e(long j2, long j3) {
        if (j3 == 0) {
            this.f3735a = 0L;
            this.f3736b = 1L;
        } else {
            this.f3735a = j2;
            this.f3736b = j3;
        }
    }

    public final String toString() {
        return this.f3735a + "/" + this.f3736b;
    }
}
