package p037o;

import java.util.Arrays;
import p044r.k;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P f4032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f4034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean[] f4035e;

    static {
        w.E(0);
        w.E(1);
        w.E(3);
        w.E(4);
    }

    public U(P p2, boolean z2, int[] iArr, boolean[] zArr) {
        int i2 = p2.f3993a;
        this.f4031a = i2;
        boolean z3 = false;
        k.c(i2 == iArr.length && i2 == zArr.length);
        this.f4032b = p2;
        if (z2 && i2 > 1) {
            z3 = true;
        }
        this.f4033c = z3;
        this.f4034d = (int[]) iArr.clone();
        this.f4035e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && U.class == obj.getClass()) {
            U u2 = (U) obj;
            if (this.f4033c == u2.f4033c && this.f4032b.equals(u2.f4032b) && Arrays.equals(this.f4034d, u2.f4034d) && Arrays.equals(this.f4035e, u2.f4035e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f4035e) + ((Arrays.hashCode(this.f4034d) + (((this.f4032b.hashCode() * 31) + (this.f4033c ? 1 : 0)) * 31)) * 31);
    }
}
