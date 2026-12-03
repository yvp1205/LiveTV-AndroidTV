package L;

/* JADX INFO: renamed from: L.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0059o implements R0.h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1415j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f1416k;

    public /* synthetic */ C0059o(Object obj, int i2) {
        this.f1415j = i2;
        this.f1416k = obj;
    }

    @Override // R0.h
    public final Object get() {
        switch (this.f1415j) {
            case 0:
                try {
                    return (B) ((Class) this.f1416k).getConstructor(null).newInstance(null);
                } catch (Exception e2) {
                    throw new IllegalStateException(e2);
                }
            case 1:
                return (B) this.f1416k;
            default:
                return Boolean.valueOf(((p052v.J) this.f1416k).f5013L);
        }
    }
}
