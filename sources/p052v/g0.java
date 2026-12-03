package p052v;

/* JADX INFO: loaded from: classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g0 f5212c = new g0(0, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5214b;

    public g0(int i2, boolean z2) {
        this.f5213a = i2;
        this.f5214b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g0.class != obj.getClass()) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return this.f5213a == g0Var.f5213a && this.f5214b == g0Var.f5214b;
    }

    public final int hashCode() {
        return (this.f5213a << 1) + (this.f5214b ? 1 : 0);
    }
}
