package v1;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class c extends AbstractList implements List {
    public static final Object[] m = new Object[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5301j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object[] f5302k = m;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5303l;

    public final void a(int i2, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f5302k.length;
        while (i2 < length && it.hasNext()) {
            this.f5302k[i2] = it.next();
            i2++;
        }
        int i3 = this.f5301j;
        for (int i4 = 0; i4 < i3 && it.hasNext(); i4++) {
            this.f5302k[i4] = it.next();
        }
        this.f5303l = collection.size() + this.f5303l;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        int length;
        int i3 = this.f5303l;
        if (i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException("index: " + i2 + ", size: " + i3);
        }
        if (i2 == i3) {
            addLast(obj);
            return;
        }
        if (i2 == 0) {
            addFirst(obj);
            return;
        }
        g();
        b(this.f5303l + 1);
        int iF = f(this.f5301j + i2);
        int i4 = this.f5303l;
        if (i2 < ((i4 + 1) >> 1)) {
            if (iF == 0) {
                Object[] objArr = this.f5302k;
                E1.h.e(objArr, "<this>");
                iF = objArr.length;
            }
            int i5 = iF - 1;
            int i6 = this.f5301j;
            if (i6 == 0) {
                Object[] objArr2 = this.f5302k;
                E1.h.e(objArr2, "<this>");
                length = objArr2.length - 1;
            } else {
                length = i6 - 1;
            }
            int i7 = this.f5301j;
            if (i5 >= i7) {
                Object[] objArr3 = this.f5302k;
                objArr3[length] = objArr3[i7];
                d.P(i7, i7 + 1, i5 + 1, objArr3, objArr3);
            } else {
                Object[] objArr4 = this.f5302k;
                d.P(i7 - 1, i7, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = this.f5302k;
                objArr5[objArr5.length - 1] = objArr5[0];
                d.P(0, 1, i5 + 1, objArr5, objArr5);
            }
            this.f5302k[i5] = obj;
            this.f5301j = length;
        } else {
            int iF2 = f(this.f5301j + i4);
            if (iF < iF2) {
                Object[] objArr6 = this.f5302k;
                d.P(iF + 1, iF, iF2, objArr6, objArr6);
            } else {
                Object[] objArr7 = this.f5302k;
                d.P(1, 0, iF2, objArr7, objArr7);
                Object[] objArr8 = this.f5302k;
                objArr8[0] = objArr8[objArr8.length - 1];
                d.P(iF + 1, iF, objArr8.length - 1, objArr8, objArr8);
            }
            this.f5302k[iF] = obj;
        }
        this.f5303l++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        E1.h.e(collection, "elements");
        int i3 = this.f5303l;
        if (i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException("index: " + i2 + ", size: " + i3);
        }
        if (collection.isEmpty()) {
            return false;
        }
        if (i2 == this.f5303l) {
            return addAll(collection);
        }
        g();
        b(collection.size() + this.f5303l);
        int iF = f(this.f5301j + this.f5303l);
        int iF2 = f(this.f5301j + i2);
        int size = collection.size();
        if (i2 >= ((this.f5303l + 1) >> 1)) {
            int i4 = iF2 + size;
            if (iF2 < iF) {
                int i5 = size + iF;
                Object[] objArr = this.f5302k;
                if (i5 <= objArr.length) {
                    d.P(i4, iF2, iF, objArr, objArr);
                } else if (i4 >= objArr.length) {
                    d.P(i4 - objArr.length, iF2, iF, objArr, objArr);
                } else {
                    int length = iF - (i5 - objArr.length);
                    d.P(0, length, iF, objArr, objArr);
                    Object[] objArr2 = this.f5302k;
                    d.P(i4, iF2, length, objArr2, objArr2);
                }
            } else {
                Object[] objArr3 = this.f5302k;
                d.P(size, 0, iF, objArr3, objArr3);
                Object[] objArr4 = this.f5302k;
                if (i4 >= objArr4.length) {
                    d.P(i4 - objArr4.length, iF2, objArr4.length, objArr4, objArr4);
                } else {
                    d.P(0, objArr4.length - size, objArr4.length, objArr4, objArr4);
                    Object[] objArr5 = this.f5302k;
                    d.P(i4, iF2, objArr5.length - size, objArr5, objArr5);
                }
            }
            a(iF2, collection);
            return true;
        }
        int i6 = this.f5301j;
        int length2 = i6 - size;
        if (iF2 < i6) {
            Object[] objArr6 = this.f5302k;
            d.P(length2, i6, objArr6.length, objArr6, objArr6);
            if (size >= iF2) {
                Object[] objArr7 = this.f5302k;
                d.P(objArr7.length - size, 0, iF2, objArr7, objArr7);
            } else {
                Object[] objArr8 = this.f5302k;
                d.P(objArr8.length - size, 0, size, objArr8, objArr8);
                Object[] objArr9 = this.f5302k;
                d.P(0, size, iF2, objArr9, objArr9);
            }
        } else if (length2 >= 0) {
            Object[] objArr10 = this.f5302k;
            d.P(length2, i6, iF2, objArr10, objArr10);
        } else {
            Object[] objArr11 = this.f5302k;
            length2 += objArr11.length;
            int i7 = iF2 - i6;
            int length3 = objArr11.length - length2;
            if (length3 >= i7) {
                d.P(length2, i6, iF2, objArr11, objArr11);
            } else {
                d.P(length2, i6, i6 + length3, objArr11, objArr11);
                Object[] objArr12 = this.f5302k;
                d.P(0, this.f5301j + length3, iF2, objArr12, objArr12);
            }
        }
        this.f5301j = length2;
        a(d(iF2 - size), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        g();
        b(this.f5303l + 1);
        int length = this.f5301j;
        if (length == 0) {
            Object[] objArr = this.f5302k;
            E1.h.e(objArr, "<this>");
            length = objArr.length;
        }
        int i2 = length - 1;
        this.f5301j = i2;
        this.f5302k[i2] = obj;
        this.f5303l++;
    }

    public final void addLast(Object obj) {
        g();
        b(this.f5303l + 1);
        this.f5302k[f(this.f5301j + this.f5303l)] = obj;
        this.f5303l++;
    }

    public final void b(int i2) {
        if (i2 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f5302k;
        if (i2 <= objArr.length) {
            return;
        }
        if (objArr == m) {
            if (i2 < 10) {
                i2 = 10;
            }
            this.f5302k = new Object[i2];
            return;
        }
        int length = objArr.length;
        int i3 = length + (length >> 1);
        if (i3 - i2 < 0) {
            i3 = i2;
        }
        if (i3 - 2147483639 > 0) {
            i3 = i2 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i3];
        d.P(0, this.f5301j, objArr.length, objArr, objArr2);
        Object[] objArr3 = this.f5302k;
        int length2 = objArr3.length;
        int i4 = this.f5301j;
        d.P(length2 - i4, 0, i4, objArr3, objArr2);
        this.f5301j = 0;
        this.f5302k = objArr2;
    }

    public final int c(int i2) {
        Object[] objArr = this.f5302k;
        E1.h.e(objArr, "<this>");
        if (i2 == objArr.length - 1) {
            return 0;
        }
        return i2 + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            g();
            e(this.f5301j, f(this.f5301j + this.f5303l));
        }
        this.f5301j = 0;
        this.f5303l = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final int d(int i2) {
        return i2 < 0 ? i2 + this.f5302k.length : i2;
    }

    public final void e(int i2, int i3) {
        if (i2 < i3) {
            Object[] objArr = this.f5302k;
            E1.h.e(objArr, "<this>");
            Arrays.fill(objArr, i2, i3, (Object) null);
        } else {
            Object[] objArr2 = this.f5302k;
            Arrays.fill(objArr2, i2, objArr2.length, (Object) null);
            Object[] objArr3 = this.f5302k;
            E1.h.e(objArr3, "<this>");
            Arrays.fill(objArr3, 0, i3, (Object) null);
        }
    }

    public final int f(int i2) {
        Object[] objArr = this.f5302k;
        return i2 >= objArr.length ? i2 - objArr.length : i2;
    }

    public final void g() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        int i3 = this.f5303l;
        if (i2 >= 0 && i2 < i3) {
            return this.f5302k[f(this.f5301j + i2)];
        }
        throw new IndexOutOfBoundsException("index: " + i2 + ", size: " + i3);
    }

    public final Object h(int i2) {
        int i3 = this.f5303l;
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException("index: " + i2 + ", size: " + i3);
        }
        if (i2 == i3 - 1) {
            return removeLast();
        }
        if (i2 == 0) {
            return removeFirst();
        }
        g();
        int iF = f(this.f5301j + i2);
        Object[] objArr = this.f5302k;
        Object obj = objArr[iF];
        int i4 = this.f5303l;
        if (i2 < (i4 >> 1)) {
            int i5 = this.f5301j;
            if (iF >= i5) {
                d.P(i5 + 1, i5, iF, objArr, objArr);
            } else {
                d.P(1, 0, iF, objArr, objArr);
                Object[] objArr2 = this.f5302k;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i6 = this.f5301j;
                d.P(i6 + 1, i6, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.f5302k;
            int i7 = this.f5301j;
            objArr3[i7] = null;
            this.f5301j = c(i7);
        } else {
            int iF2 = f((i4 - 1) + this.f5301j);
            if (iF <= iF2) {
                Object[] objArr4 = this.f5302k;
                d.P(iF, iF + 1, iF2 + 1, objArr4, objArr4);
            } else {
                Object[] objArr5 = this.f5302k;
                d.P(iF, iF + 1, objArr5.length, objArr5, objArr5);
                Object[] objArr6 = this.f5302k;
                objArr6[objArr6.length - 1] = objArr6[0];
                d.P(0, 1, iF2 + 1, objArr6, objArr6);
            }
            this.f5302k[iF2] = null;
        }
        this.f5303l--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i2;
        int iF = f(this.f5301j + this.f5303l);
        int length = this.f5301j;
        if (length < iF) {
            while (length < iF) {
                if (E1.h.a(obj, this.f5302k[length])) {
                    i2 = this.f5301j;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iF) {
            return -1;
        }
        int length2 = this.f5302k.length;
        while (length < length2) {
            if (E1.h.a(obj, this.f5302k[length])) {
                i2 = this.f5301j;
            } else {
                length++;
            }
        }
        for (int i3 = 0; i3 < iF; i3++) {
            if (E1.h.a(obj, this.f5302k[i3])) {
                length = i3 + this.f5302k.length;
                i2 = this.f5301j;
            }
        }
        return -1;
        return length - i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f5303l == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i2;
        int iF = f(this.f5301j + this.f5303l);
        int i3 = this.f5301j;
        if (i3 < iF) {
            length = iF - 1;
            if (i3 <= length) {
                while (!E1.h.a(obj, this.f5302k[length])) {
                    if (length != i3) {
                        length--;
                    }
                }
                i2 = this.f5301j;
                return length - i2;
            }
            return -1;
        }
        if (i3 > iF) {
            for (int i4 = iF - 1; -1 < i4; i4--) {
                if (E1.h.a(obj, this.f5302k[i4])) {
                    length = i4 + this.f5302k.length;
                    i2 = this.f5301j;
                    return length - i2;
                }
            }
            Object[] objArr = this.f5302k;
            E1.h.e(objArr, "<this>");
            length = objArr.length - 1;
            int i5 = this.f5301j;
            if (i5 <= length) {
                while (!E1.h.a(obj, this.f5302k[length])) {
                    if (length != i5) {
                        length--;
                    }
                }
                i2 = this.f5301j;
                return length - i2;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ Object remove(int i2) {
        return h(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iF;
        E1.h.e(collection, "elements");
        boolean z2 = false;
        z2 = false;
        z2 = false;
        if (!isEmpty() && this.f5302k.length != 0) {
            int iF2 = f(this.f5301j + this.f5303l);
            int i2 = this.f5301j;
            if (i2 < iF2) {
                iF = i2;
                while (i2 < iF2) {
                    Object obj = this.f5302k[i2];
                    if (collection.contains(obj)) {
                        z2 = true;
                    } else {
                        this.f5302k[iF] = obj;
                        iF++;
                    }
                    i2++;
                }
                Object[] objArr = this.f5302k;
                E1.h.e(objArr, "<this>");
                Arrays.fill(objArr, iF, iF2, (Object) null);
            } else {
                int length = this.f5302k.length;
                boolean z3 = false;
                int i3 = i2;
                while (i2 < length) {
                    Object[] objArr2 = this.f5302k;
                    Object obj2 = objArr2[i2];
                    objArr2[i2] = null;
                    if (collection.contains(obj2)) {
                        z3 = true;
                    } else {
                        this.f5302k[i3] = obj2;
                        i3++;
                    }
                    i2++;
                }
                iF = f(i3);
                for (int i4 = 0; i4 < iF2; i4++) {
                    Object[] objArr3 = this.f5302k;
                    Object obj3 = objArr3[i4];
                    objArr3[i4] = null;
                    if (collection.contains(obj3)) {
                        z3 = true;
                    } else {
                        this.f5302k[iF] = obj3;
                        iF = c(iF);
                    }
                }
                z2 = z3;
            }
            if (z2) {
                g();
                this.f5303l = d(iF - this.f5301j);
            }
        }
        return z2;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        g();
        Object[] objArr = this.f5302k;
        int i2 = this.f5301j;
        Object obj = objArr[i2];
        objArr[i2] = null;
        this.f5301j = c(i2);
        this.f5303l--;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        g();
        int iF = f((this.f5303l - 1) + this.f5301j);
        Object[] objArr = this.f5302k;
        Object obj = objArr[iF];
        objArr[iF] = null;
        this.f5303l--;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i2, int i3) {
        int i4 = this.f5303l;
        if (i2 < 0 || i3 > i4) {
            throw new IndexOutOfBoundsException("fromIndex: " + i2 + ", toIndex: " + i3 + ", size: " + i4);
        }
        if (i2 > i3) {
            throw new IllegalArgumentException("fromIndex: " + i2 + " > toIndex: " + i3);
        }
        int i5 = i3 - i2;
        if (i5 == 0) {
            return;
        }
        if (i5 == this.f5303l) {
            clear();
            return;
        }
        if (i5 == 1) {
            h(i2);
            return;
        }
        g();
        if (i2 < this.f5303l - i3) {
            int iF = f(this.f5301j + (i2 - 1));
            int iF2 = f(this.f5301j + (i3 - 1));
            while (i2 > 0) {
                int i6 = iF + 1;
                int iMin = Math.min(i2, Math.min(i6, iF2 + 1));
                Object[] objArr = this.f5302k;
                int i7 = iF2 - iMin;
                int i8 = iF - iMin;
                d.P(i7 + 1, i8 + 1, i6, objArr, objArr);
                iF = d(i8);
                iF2 = d(i7);
                i2 -= iMin;
            }
            int iF3 = f(this.f5301j + i5);
            e(this.f5301j, iF3);
            this.f5301j = iF3;
        } else {
            int iF4 = f(this.f5301j + i3);
            int iF5 = f(this.f5301j + i2);
            int i9 = this.f5303l;
            while (true) {
                i9 -= i3;
                if (i9 <= 0) {
                    break;
                }
                Object[] objArr2 = this.f5302k;
                i3 = Math.min(i9, Math.min(objArr2.length - iF4, objArr2.length - iF5));
                Object[] objArr3 = this.f5302k;
                int i10 = iF4 + i3;
                d.P(iF5, iF4, i10, objArr3, objArr3);
                iF4 = f(i10);
                iF5 = f(iF5 + i3);
            }
            int iF6 = f(this.f5301j + this.f5303l);
            e(d(iF6 - i5), iF6);
        }
        this.f5303l -= i5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iF;
        E1.h.e(collection, "elements");
        boolean z2 = false;
        z2 = false;
        z2 = false;
        if (!isEmpty() && this.f5302k.length != 0) {
            int iF2 = f(this.f5301j + this.f5303l);
            int i2 = this.f5301j;
            if (i2 < iF2) {
                iF = i2;
                while (i2 < iF2) {
                    Object obj = this.f5302k[i2];
                    if (collection.contains(obj)) {
                        this.f5302k[iF] = obj;
                        iF++;
                    } else {
                        z2 = true;
                    }
                    i2++;
                }
                Object[] objArr = this.f5302k;
                E1.h.e(objArr, "<this>");
                Arrays.fill(objArr, iF, iF2, (Object) null);
            } else {
                int length = this.f5302k.length;
                boolean z3 = false;
                int i3 = i2;
                while (i2 < length) {
                    Object[] objArr2 = this.f5302k;
                    Object obj2 = objArr2[i2];
                    objArr2[i2] = null;
                    if (collection.contains(obj2)) {
                        this.f5302k[i3] = obj2;
                        i3++;
                    } else {
                        z3 = true;
                    }
                    i2++;
                }
                iF = f(i3);
                for (int i4 = 0; i4 < iF2; i4++) {
                    Object[] objArr3 = this.f5302k;
                    Object obj3 = objArr3[i4];
                    objArr3[i4] = null;
                    if (collection.contains(obj3)) {
                        this.f5302k[iF] = obj3;
                        iF = c(iF);
                    } else {
                        z3 = true;
                    }
                }
                z2 = z3;
            }
            if (z2) {
                g();
                this.f5303l = d(iF - this.f5301j);
            }
        }
        return z2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        int i3 = this.f5303l;
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException("index: " + i2 + ", size: " + i3);
        }
        int iF = f(this.f5301j + i2);
        Object[] objArr = this.f5302k;
        Object obj2 = objArr[iF];
        objArr[iF] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5303l;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[this.f5303l]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        h(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        E1.h.e(objArr, "array");
        int length = objArr.length;
        int i2 = this.f5303l;
        if (length < i2) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i2);
            E1.h.c(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            objArr = (Object[]) objNewInstance;
        }
        int iF = f(this.f5301j + this.f5303l);
        int i3 = this.f5301j;
        if (i3 < iF) {
            d.P(0, i3, iF, this.f5302k, objArr);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f5302k;
            d.P(0, this.f5301j, objArr2.length, objArr2, objArr);
            Object[] objArr3 = this.f5302k;
            d.P(objArr3.length - this.f5301j, 0, iF, objArr3, objArr);
        }
        int i4 = this.f5303l;
        if (i4 < objArr.length) {
            objArr[i4] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        E1.h.e(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        g();
        b(collection.size() + this.f5303l);
        a(f(this.f5301j + this.f5303l), collection);
        return true;
    }
}
