package P1;

/* JADX INFO: loaded from: classes.dex */
public final class z extends E1.i implements D1.p {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final z f1916l;
    public static final z m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final z f1917n;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1918k;

    static {
        int i2 = 2;
        f1916l = new z(i2, 0);
        m = new z(i2, 1);
        f1917n = new z(i2, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z(int i2, int i3) {
        super(i2);
        this.f1918k = i3;
    }

    @Override // D1.p
    public final Object g(Object obj, Object obj2) {
        switch (this.f1918k) {
            case 0:
                return obj;
            case 1:
                B.z.m(obj);
                return null;
            default:
                return (B) obj;
        }
    }
}
