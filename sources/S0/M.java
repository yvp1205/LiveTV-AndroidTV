package S0;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class M extends D implements Set {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f2156l = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public transient I f2157k;

    public static int h(int i2) {
        int iMax = Math.max(i2, 2);
        if (iMax >= 751619276) {
            if (iMax < 1073741824) {
                return 1073741824;
            }
            throw new IllegalArgumentException("collection too large");
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    public static M i(int i2, Object... objArr) {
        if (i2 == 0) {
            return f0.f2207s;
        }
        if (i2 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new l0(obj);
        }
        int iH = h(i2);
        Object[] objArr2 = new Object[iH];
        int i3 = iH - 1;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            Object obj2 = objArr[i6];
            if (obj2 == null) {
                throw new NullPointerException(B.z.h("at index ", i6));
            }
            int iHashCode = obj2.hashCode();
            int iQ = r.q(iHashCode);
            while (true) {
                int i7 = iQ & i3;
                Object obj3 = objArr2[i7];
                if (obj3 == null) {
                    objArr[i5] = obj2;
                    objArr2[i7] = obj2;
                    i4 += iHashCode;
                    i5++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iQ++;
            }
        }
        Arrays.fill(objArr, i5, i2, (Object) null);
        if (i5 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new l0(obj4);
        }
        if (h(i5) < iH / 2) {
            return i(i5, objArr);
        }
        int length = objArr.length;
        if (i5 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i5);
        }
        return new f0(i4, i3, i5, objArr, objArr2);
    }

    public static M j(Collection collection) {
        if ((collection instanceof M) && !(collection instanceof SortedSet)) {
            M m = (M) collection;
            if (!m.f()) {
                return m;
            }
        }
        Object[] array = collection.toArray();
        return i(array.length, array);
    }

    @Override // S0.D
    public I a() {
        I i2 = this.f2157k;
        if (i2 != null) {
            return i2;
        }
        I iK = k();
        this.f2157k = iK;
        return iK;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof M) && (this instanceof f0)) {
            M m = (M) obj;
            m.getClass();
            if ((m instanceof f0) && hashCode() != obj.hashCode()) {
                return false;
            }
        }
        return r.g(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return r.k(this);
    }

    public I k() {
        Object[] array = toArray(D.f2144j);
        G g2 = I.f2152k;
        return I.h(array.length, array);
    }
}
