package R;

import p037o.W;
import p037o.X;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X f2051a;

    public o(X x2) {
        this.f2051a = x2;
    }

    public final void a() throws W {
        try {
            ((o) Class.forName("androidx.media3.effect.PreviewingSingleInputVideoGraph$Factory").getConstructor(X.class).newInstance(this.f2051a)).a();
        } catch (Exception e2) {
            if (!(e2 instanceof W)) {
                throw new W(e2);
            }
            int i2 = W.f4038j;
        }
    }
}
