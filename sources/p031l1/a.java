package p031l1;

import C.p;
import android.util.Log;
import java.nio.ByteBuffer;
import p028k1.k;

/* JADX INFO: loaded from: classes.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3654c;

    public /* synthetic */ a(int i2, Object obj, Object obj2) {
        this.f3652a = i2;
        this.f3654c = obj;
        this.f3653b = obj2;
    }

    @Override // p031l1.e
    public final void a(ByteBuffer byteBuffer) {
        switch (this.f3652a) {
            case 0:
                p pVar = (p) this.f3654c;
                try {
                    ((c) this.f3653b).J(((m) pVar.f339k).b(byteBuffer));
                } catch (RuntimeException e2) {
                    Log.e("BasicMessageChannel#" + ((String) pVar.f340l), "Failed to handle message reply", e2);
                    return;
                }
                break;
            default:
                i iVar = (i) this.f3654c;
                k kVar = (k) this.f3653b;
                try {
                    if (byteBuffer == null) {
                        kVar.b();
                    } else {
                        try {
                            kVar.d(iVar.f3659c.f(byteBuffer));
                        } catch (j e3) {
                            kVar.a(e3.f3660j, e3.getMessage(), e3.f3661k);
                        }
                    }
                } catch (RuntimeException e4) {
                    Log.e("MethodChannel#".concat(iVar.f3658b), "Failed to handle method call result", e4);
                    return;
                }
                break;
        }
    }
}
