package r1;

import B.z;
import java.util.Objects;
import p037o.C0136n;
import p052v.D;

/* JADX INFO: loaded from: classes.dex */
public final class c extends p043q1.a {
    @Override // p043q1.a
    public final void g() {
        int i2;
        int i3;
        D d2 = (D) this.f4450c;
        d2.D();
        C0136n c0136n = d2.f4941L;
        Objects.requireNonNull(c0136n);
        int iA = z.a(c0136n.f4149x);
        int i4 = c0136n.f4146u;
        int i5 = c0136n.f4147v;
        if (iA == 2 || iA == 4) {
            iA = z.a(0);
            i2 = i5;
            i3 = i4;
        } else {
            i3 = i5;
            i2 = i4;
        }
        this.f4451d.a(i2, i3, d2.n(), z.e(iA));
    }
}
