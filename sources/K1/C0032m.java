package K1;

/* JADX INFO: renamed from: K1.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0032m extends E1.i implements D1.p {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0032m f1157l;
    public static final C0032m m;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1158k;

    static {
        int i2 = 2;
        f1157l = new C0032m(i2, 0);
        m = new C0032m(i2, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0032m(int i2, int i3) {
        super(i2);
        this.f1158k = i3;
    }

    @Override // D1.p
    public final Object g(Object obj, Object obj2) {
        switch (this.f1158k) {
            case 0:
                return ((w1.i) obj).i((w1.g) obj2);
            case 1:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                return bool;
            default:
                return ((w1.i) obj).i((w1.g) obj2);
        }
    }
}
