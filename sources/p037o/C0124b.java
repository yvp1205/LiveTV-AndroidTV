package p037o;

import java.util.Arrays;
import p044r.w;

/* JADX INFO: renamed from: o.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0124b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0124b f4049c = new C0124b(new C0123a[0]);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0123a f4050d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0123a[] f4052b;

    static {
        C0123a c0123a = new C0123a(-1, -1, new int[0], new C0144w[0], new long[0]);
        int[] iArr = c0123a.f4047e;
        int length = iArr.length;
        int iMax = Math.max(0, length);
        int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
        Arrays.fill(iArrCopyOf, length, iMax, 0);
        long[] jArr = c0123a.f4048f;
        int length2 = jArr.length;
        int iMax2 = Math.max(0, length2);
        long[] jArrCopyOf = Arrays.copyOf(jArr, iMax2);
        Arrays.fill(jArrCopyOf, length2, iMax2, -9223372036854775807L);
        f4050d = new C0123a(0, c0123a.f4044b, iArrCopyOf, (C0144w[]) Arrays.copyOf(c0123a.f4046d, 0), jArrCopyOf);
        w.E(1);
        w.E(2);
        w.E(3);
        w.E(4);
    }

    public C0124b(C0123a[] c0123aArr) {
        this.f4051a = c0123aArr.length;
        this.f4052b = c0123aArr;
    }

    public final C0123a a(int i2) {
        return i2 < 0 ? f4050d : this.f4052b[i2];
    }

    public final boolean b(int i2) {
        if (i2 != this.f4051a - 1) {
            return false;
        }
        a(i2).getClass();
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0124b.class != obj.getClass()) {
            return false;
        }
        C0124b c0124b = (C0124b) obj;
        int i2 = w.f4543a;
        return this.f4051a == c0124b.f4051a && Arrays.equals(this.f4052b, c0124b.f4052b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f4052b) + (((((this.f4051a * 961) + ((int) 0)) * 31) + ((int) (-9223372036854775807L))) * 961);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdPlaybackState(adsId=null, adResumePositionUs=0, adGroups=[");
        int i2 = 0;
        while (true) {
            C0123a[] c0123aArr = this.f4052b;
            if (i2 >= c0123aArr.length) {
                sb.append("])");
                return sb.toString();
            }
            sb.append("adGroup(timeUs=0, ads=[");
            c0123aArr[i2].getClass();
            for (int i3 = 0; i3 < c0123aArr[i2].f4047e.length; i3++) {
                sb.append("ad(state=");
                int i4 = c0123aArr[i2].f4047e[i3];
                if (i4 == 0) {
                    sb.append('_');
                } else if (i4 == 1) {
                    sb.append('R');
                } else if (i4 == 2) {
                    sb.append('S');
                } else if (i4 == 3) {
                    sb.append('P');
                } else if (i4 != 4) {
                    sb.append('?');
                } else {
                    sb.append('!');
                }
                sb.append(", durationUs=");
                sb.append(c0123aArr[i2].f4048f[i3]);
                sb.append(')');
                if (i3 < c0123aArr[i2].f4047e.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i2 < c0123aArr.length - 1) {
                sb.append(", ");
            }
            i2++;
        }
    }
}
