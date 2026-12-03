package B;

import L.b0;
import java.util.Map;
import p037o.B;
import p037o.C0133k;
import p037o.C0135m;
import p037o.C0136n;

/* JADX INFO: loaded from: classes.dex */
public final class t extends b0 {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Map f184H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public C0133k f185I;

    public t(P.e eVar, A.j jVar, A.f fVar, Map map) {
        super(eVar, jVar, fVar);
        this.f184H = map;
    }

    @Override // L.b0
    public final C0136n k(C0136n c0136n) {
        C0133k c0133k;
        C0133k c0133k2 = this.f185I;
        if (c0133k2 == null) {
            c0133k2 = c0136n.f4143r;
        }
        if (c0133k2 != null && (c0133k = (C0133k) this.f184H.get(c0133k2.f4076l)) != null) {
            c0133k2 = c0133k;
        }
        B b2 = c0136n.f4138l;
        B b3 = null;
        if (b2 == null) {
            b2 = b3;
        } else {
            p037o.A[] aArr = b2.f3943j;
            int length = aArr.length;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                }
                p037o.A a2 = aArr[i3];
                if ((a2 instanceof p020h0.m) && "com.apple.streaming.transportStreamTimestamp".equals(((p020h0.m) a2).f2989k)) {
                    break;
                }
                i3++;
            }
            if (i3 != -1) {
                if (length != 1) {
                    p037o.A[] aArr2 = new p037o.A[length - 1];
                    while (i2 < length) {
                        if (i2 != i3) {
                            aArr2[i2 < i3 ? i2 : i2 - 1] = aArr[i2];
                        }
                        i2++;
                    }
                    b3 = new B(aArr2);
                }
                b2 = b3;
            }
        }
        if (c0133k2 != c0136n.f4143r || b2 != c0136n.f4138l) {
            C0135m c0135mA = c0136n.a();
            c0135mA.f4104q = c0133k2;
            c0135mA.f4099k = b2;
            c0136n = new C0136n(c0135mA);
        }
        return super.k(c0136n);
    }
}
