package p037o;

import android.util.SparseBooleanArray;
import p044r.k;
import p044r.w;

/* JADX INFO: renamed from: o.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0134l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseBooleanArray f4077a;

    public C0134l(SparseBooleanArray sparseBooleanArray) {
        this.f4077a = sparseBooleanArray;
    }

    public final int a(int i2) {
        SparseBooleanArray sparseBooleanArray = this.f4077a;
        k.e(i2, sparseBooleanArray.size());
        return sparseBooleanArray.keyAt(i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0134l)) {
            return false;
        }
        C0134l c0134l = (C0134l) obj;
        int i2 = w.f4543a;
        SparseBooleanArray sparseBooleanArray = this.f4077a;
        if (i2 >= 24) {
            return sparseBooleanArray.equals(c0134l.f4077a);
        }
        if (sparseBooleanArray.size() != c0134l.f4077a.size()) {
            return false;
        }
        for (int i3 = 0; i3 < sparseBooleanArray.size(); i3++) {
            if (a(i3) != c0134l.a(i3)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int i2 = w.f4543a;
        SparseBooleanArray sparseBooleanArray = this.f4077a;
        if (i2 >= 24) {
            return sparseBooleanArray.hashCode();
        }
        int size = sparseBooleanArray.size();
        for (int i3 = 0; i3 < sparseBooleanArray.size(); i3++) {
            size = (size * 31) + a(i3);
        }
        return size;
    }
}
