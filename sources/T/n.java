package T;

import java.io.EOFException;
import p037o.C0136n;
import p037o.InterfaceC0129g;

/* JADX INFO: loaded from: classes.dex */
public final class n implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f2381a = new byte[4096];

    @Override // T.I
    public final int b(InterfaceC0129g interfaceC0129g, int i2, boolean z2) throws EOFException {
        byte[] bArr = this.f2381a;
        int i3 = interfaceC0129g.read(bArr, 0, Math.min(bArr.length, i2));
        if (i3 != -1) {
            return i3;
        }
        if (z2) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // T.I
    public final void c(p044r.o oVar, int i2, int i3) {
        oVar.H(i2);
    }

    @Override // T.I
    public final void a(C0136n c0136n) {
    }

    @Override // T.I
    public final void d(long j2, int i2, int i3, int i4, H h2) {
    }
}
