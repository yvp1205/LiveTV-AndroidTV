package V0;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Serializable {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f2482l = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f2483j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f2484k;

    static {
        new a(new int[0]);
    }

    public a(int[] iArr) {
        int length = iArr.length;
        this.f2483j = iArr;
        this.f2484k = length;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            int i2 = aVar.f2484k;
            int i3 = this.f2484k;
            if (i3 == i2) {
                for (int i4 = 0; i4 < i3; i4++) {
                    p000a.a.d(i4, i3);
                    int i5 = this.f2483j[i4];
                    p000a.a.d(i4, aVar.f2484k);
                    if (i5 == aVar.f2483j[i4]) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = 1;
        for (int i3 = 0; i3 < this.f2484k; i3++) {
            i2 = (i2 * 31) + this.f2483j[i3];
        }
        return i2;
    }

    public final String toString() {
        int i2 = this.f2484k;
        if (i2 == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(i2 * 5);
        sb.append('[');
        int[] iArr = this.f2483j;
        sb.append(iArr[0]);
        for (int i3 = 1; i3 < i2; i3++) {
            sb.append(", ");
            sb.append(iArr[i3]);
        }
        sb.append(']');
        return sb.toString();
    }
}
