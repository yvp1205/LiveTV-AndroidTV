package V0;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class b extends AbstractList implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f2485j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f2486k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f2487l;

    public b(int[] iArr, int i2, int i3) {
        this.f2485j = iArr;
        this.f2486k = i2;
        this.f2487l = i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj instanceof Integer) {
            return p000a.a.H(this.f2485j, ((Integer) obj).intValue(), this.f2486k, this.f2487l) != -1;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return super.equals(obj);
        }
        b bVar = (b) obj;
        int size = size();
        if (bVar.size() != size) {
            return false;
        }
        for (int i2 = 0; i2 < size; i2++) {
            if (this.f2485j[this.f2486k + i2] != bVar.f2485j[bVar.f2486k + i2]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        p000a.a.d(i2, size());
        return Integer.valueOf(this.f2485j[this.f2486k + i2]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i2 = 1;
        for (int i3 = this.f2486k; i3 < this.f2487l; i3++) {
            i2 = (i2 * 31) + this.f2485j[i3];
        }
        return i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i2 = this.f2487l;
        int[] iArr = this.f2485j;
        int i3 = this.f2486k;
        int iH = p000a.a.H(iArr, iIntValue, i3, i2);
        if (iH >= 0) {
            return iH - i3;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int i2;
        if (obj instanceof Integer) {
            int iIntValue = ((Integer) obj).intValue();
            int i3 = this.f2487l;
            do {
                i3--;
                i2 = this.f2486k;
                if (i3 < i2) {
                    i3 = -1;
                    break;
                }
            } while (this.f2485j[i3] != iIntValue);
            if (i3 >= 0) {
                return i3 - i2;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        Integer num = (Integer) obj;
        p000a.a.d(i2, size());
        int i3 = this.f2486k + i2;
        int[] iArr = this.f2485j;
        int i4 = iArr[i3];
        num.getClass();
        iArr[i3] = num.intValue();
        return Integer.valueOf(i4);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2487l - this.f2486k;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i2, int i3) {
        p000a.a.h(i2, i3, size());
        if (i2 == i3) {
            return Collections.EMPTY_LIST;
        }
        int i4 = this.f2486k;
        return new b(this.f2485j, i2 + i4, i4 + i3);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb = new StringBuilder(size() * 5);
        sb.append('[');
        int[] iArr = this.f2485j;
        int i2 = this.f2486k;
        sb.append(iArr[i2]);
        while (true) {
            i2++;
            if (i2 >= this.f2487l) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            sb.append(iArr[i2]);
        }
    }
}
