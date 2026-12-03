package K0;

import M1.q;
import M1.r;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements p026k.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1099b;

    public /* synthetic */ i(Object obj, int i2) {
        this.f1098a = i2;
        this.f1099b = obj;
    }

    @Override // p026k.a
    public final void accept(Object obj) {
        switch (this.f1098a) {
            case 0:
                ((q) ((r) this.f1099b)).h((l) obj);
                break;
            default:
                ((p001a1.r) this.f1099b).setWindowInfoListenerDisplayFeatures((l) obj);
                break;
        }
    }
}
