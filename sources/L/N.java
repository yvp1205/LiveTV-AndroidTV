package L;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1218j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ U f1219k;

    public /* synthetic */ N(U u2, int i2) {
        this.f1218j = i2;
        this.f1219k = u2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1218j) {
            case 0:
                this.f1219k.f1259R = true;
                break;
            case 1:
                this.f1219k.y();
                break;
            default:
                U u2 = this.f1219k;
                if (!u2.f1264X) {
                    InterfaceC0069z interfaceC0069z = u2.f1242A;
                    interfaceC0069z.getClass();
                    interfaceC0069z.s(u2);
                }
                break;
        }
    }
}
