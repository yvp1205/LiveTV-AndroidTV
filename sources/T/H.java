package T;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f2278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2280d;

    public H(int i2, int i3, int i4, byte[] bArr) {
        this.f2277a = i2;
        this.f2278b = bArr;
        this.f2279c = i3;
        this.f2280d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && H.class == obj.getClass()) {
            H h2 = (H) obj;
            if (this.f2277a == h2.f2277a && this.f2279c == h2.f2279c && this.f2280d == h2.f2280d && Arrays.equals(this.f2278b, h2.f2278b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.f2278b) + (this.f2277a * 31)) * 31) + this.f2279c) * 31) + this.f2280d;
    }
}
