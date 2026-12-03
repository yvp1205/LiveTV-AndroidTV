package p058y0;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Comparable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f5812j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f5813k;

    public f(int i2, b bVar) {
        this.f5812j = i2;
        this.f5813k = bVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f5812j, ((f) obj).f5812j);
    }
}
