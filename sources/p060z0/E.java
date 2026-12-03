package p060z0;

/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f5943e;

    public E(int i2, int i3) {
        this(Integer.MIN_VALUE, i2, i3);
    }

    public final void a() {
        int i2 = this.f5942d;
        this.f5942d = i2 == Integer.MIN_VALUE ? this.f5940b : i2 + this.f5941c;
        this.f5943e = this.f5939a + this.f5942d;
    }

    public final void b() {
        if (this.f5942d == Integer.MIN_VALUE) {
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
    }

    public E(int i2, int i3, int i4) {
        String str;
        if (i2 != Integer.MIN_VALUE) {
            str = i2 + "/";
        } else {
            str = "";
        }
        this.f5939a = str;
        this.f5940b = i3;
        this.f5941c = i4;
        this.f5942d = Integer.MIN_VALUE;
        this.f5943e = "";
    }
}
