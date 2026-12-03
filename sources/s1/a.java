package s1;

import B.z;
import java.util.Objects;
import p037o.C0136n;
import p037o.Y;
import p052v.D;

/* JADX INFO: loaded from: classes.dex */
public final class a extends p043q1.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4769e;

    @Override // p043q1.a
    public final void g() {
        D d2 = (D) this.f4450c;
        d2.D();
        Y y2 = d2.f4954Z;
        int i2 = y2.f4040a;
        int i3 = y2.f4041b;
        int iA = 1;
        if (i2 != 0 && i3 != 0 && !this.f4769e) {
            d2.D();
            C0136n c0136n = d2.f4941L;
            Objects.requireNonNull(c0136n);
            try {
                iA = z.a(c0136n.f4149x);
            } catch (IllegalArgumentException unused) {
            }
        }
        this.f4451d.a(i2, i3, d2.n(), z.e(iA));
    }
}
