package S0;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class A extends Y implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Comparator[] f2139j;

    public A(C0089q c0089q, C0089q c0089q2) {
        this.f2139j = new Comparator[]{c0089q, c0089q2};
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i2 = 0;
        while (true) {
            Comparator[] comparatorArr = this.f2139j;
            if (i2 >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i2].compare(obj, obj2);
            if (iCompare != 0) {
                return iCompare;
            }
            i2++;
        }
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof A) {
            return Arrays.equals(this.f2139j, ((A) obj).f2139j);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f2139j);
    }

    public final String toString() {
        return "Ordering.compound(" + Arrays.toString(this.f2139j) + ")";
    }
}
