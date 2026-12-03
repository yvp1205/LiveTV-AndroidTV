package p042q0;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Comparable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f4420j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final byte[] f4421k;

    public g(long j2, byte[] bArr) {
        this.f4420j = j2;
        this.f4421k = bArr;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f4420j, ((g) obj).f4420j);
    }
}
