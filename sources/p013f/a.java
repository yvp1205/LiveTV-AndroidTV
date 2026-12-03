package p013f;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f2891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f2892c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f2893a;

    static {
        if (g.m) {
            f2892c = null;
            f2891b = null;
        } else {
            f2892c = new a(null, false);
            f2891b = new a(null, true);
        }
    }

    public a(Throwable th, boolean z2) {
        this.f2893a = th;
    }
}
