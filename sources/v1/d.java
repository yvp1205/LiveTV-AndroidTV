package v1;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class d extends p012e1.d {
    public static final void P(int i2, int i3, int i4, Object[] objArr, Object[] objArr2) {
        E1.h.e(objArr, "<this>");
        E1.h.e(objArr2, "destination");
        System.arraycopy(objArr, i3, objArr2, i2, i4 - i3);
    }

    public static Object Q(Object[] objArr) {
        E1.h.e(objArr, "<this>");
        if (objArr.length != 0) {
            return objArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }
}
