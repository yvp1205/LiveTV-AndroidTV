package p037o;

import S0.G;
import S0.I;
import S0.Z;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class V {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final V f4036b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f4037a;

    static {
        G g2 = I.f2152k;
        f4036b = new V(Z.f2178n);
        w.E(0);
    }

    public V(Z z2) {
        this.f4037a = I.j(z2);
    }

    public final boolean a(int i2) {
        int i3 = 0;
        while (true) {
            I i4 = this.f4037a;
            if (i3 >= i4.size()) {
                return false;
            }
            U u2 = (U) i4.get(i3);
            for (boolean z2 : u2.f4035e) {
                if (z2) {
                    if (u2.f4032b.f3995c != i2) {
                        break;
                    }
                    return true;
                }
            }
            i3++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || V.class != obj.getClass()) {
            return false;
        }
        return this.f4037a.equals(((V) obj).f4037a);
    }

    public final int hashCode() {
        return this.f4037a.hashCode();
    }
}
