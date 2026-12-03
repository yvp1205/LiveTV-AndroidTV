package R;

import android.util.Base64;
import p037o.X;
import p052v.C0159k;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements R0.h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2050j;

    @Override // R0.h
    public final Object get() {
        switch (this.f2050j) {
            case 0:
                try {
                    Class<?> cls = Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
                    Object objInvoke = cls.getMethod("build", null).invoke(cls.getConstructor(null).newInstance(null), null);
                    objInvoke.getClass();
                    return (X) objInvoke;
                } catch (Exception e2) {
                    throw new IllegalStateException(e2);
                }
            case 1:
                throw new IllegalStateException();
            case 2:
                return new C0159k();
            default:
                byte[] bArr = new byte[12];
                w.e.f5336i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
        }
    }
}
