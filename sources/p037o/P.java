package p037o;

import java.util.Arrays;
import p044r.k;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0136n[] f3996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3997e;

    static {
        w.E(0);
        w.E(1);
    }

    public P(String str, C0136n... c0136nArr) {
        k.c(c0136nArr.length > 0);
        this.f3994b = str;
        this.f3996d = c0136nArr;
        this.f3993a = c0136nArr.length;
        int iH = C.h(c0136nArr[0].f4139n);
        this.f3995c = iH == -1 ? C.h(c0136nArr[0].m) : iH;
        String str2 = c0136nArr[0].f4130d;
        str2 = (str2 == null || str2.equals("und")) ? "" : str2;
        int i2 = c0136nArr[0].f4132f | 16384;
        for (int i3 = 1; i3 < c0136nArr.length; i3++) {
            String str3 = c0136nArr[i3].f4130d;
            if (!str2.equals((str3 == null || str3.equals("und")) ? "" : str3)) {
                b(i3, "languages", c0136nArr[0].f4130d, c0136nArr[i3].f4130d);
                return;
            } else {
                if (i2 != (c0136nArr[i3].f4132f | 16384)) {
                    b(i3, "role flags", Integer.toBinaryString(c0136nArr[0].f4132f), Integer.toBinaryString(c0136nArr[i3].f4132f));
                    return;
                }
            }
        }
    }

    public static void b(int i2, String str, String str2, String str3) {
        k.l("TrackGroup", "", new IllegalStateException("Different " + str + " combined in one TrackGroup: '" + str2 + "' (track 0) and '" + str3 + "' (track " + i2 + ")"));
    }

    public final int a(C0136n c0136n) {
        int i2 = 0;
        while (true) {
            C0136n[] c0136nArr = this.f3996d;
            if (i2 >= c0136nArr.length) {
                return -1;
            }
            if (c0136n == c0136nArr[i2]) {
                return i2;
            }
            i2++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && P.class == obj.getClass()) {
            P p2 = (P) obj;
            if (this.f3994b.equals(p2.f3994b) && Arrays.equals(this.f3996d, p2.f3996d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f3997e == 0) {
            this.f3997e = Arrays.hashCode(this.f3996d) + ((this.f3994b.hashCode() + 527) * 31);
        }
        return this.f3997e;
    }
}
