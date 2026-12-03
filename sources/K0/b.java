package K0;

/* JADX INFO: loaded from: classes.dex */
public final class b implements h {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b f1078l;
    public static final b m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final b f1079n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final b f1080o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final b f1081p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final b f1082q;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1083j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f1084k;

    static {
        int i2 = 0;
        f1078l = new b("NONE", i2);
        m = new b("FULL", i2);
        int i3 = 1;
        f1079n = new b("FLAT", i3);
        f1080o = new b("HALF_OPENED", i3);
        int i4 = 2;
        f1081p = new b("FOLD", i4);
        f1082q = new b("HINGE", i4);
    }

    public /* synthetic */ b(String str, int i2) {
        this.f1083j = i2;
        this.f1084k = str;
    }

    public String toString() {
        switch (this.f1083j) {
            case 0:
                return (String) this.f1084k;
            case 1:
                return (String) this.f1084k;
            case 2:
                return (String) this.f1084k;
            default:
                return super.toString();
        }
    }

    public b(L0.a aVar) {
        this.f1083j = 3;
        int i2 = p.f1110b;
        this.f1084k = aVar;
    }
}
