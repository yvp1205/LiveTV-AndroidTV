package p042q0;

import E.w;
import S0.F;
import S0.I;
import p044r.c;

/* JADX INFO: loaded from: classes.dex */
public interface l {
    default d d(byte[] bArr, int i2, int i3) {
        F fI = I.i();
        f(bArr, 0, i3, k.f4434c, new w(fI, 9));
        return new b(fI.f());
    }

    void f(byte[] bArr, int i2, int i3, k kVar, c cVar);

    int h();

    default void reset() {
    }
}
