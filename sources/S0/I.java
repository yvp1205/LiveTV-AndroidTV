package S0;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public abstract class I extends D implements List, RandomAccess {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final G f2152k = new G(Z.f2178n, 0);

    public static Z h(int i2, Object[] objArr) {
        return i2 == 0 ? Z.f2178n : new Z(i2, objArr);
    }

    public static F i() {
        return new F(4);
    }

    public static I j(Collection collection) {
        if (!(collection instanceof D)) {
            Object[] array = collection.toArray();
            r.b(array.length, array);
            return h(array.length, array);
        }
        I iA = ((D) collection).a();
        if (!iA.f()) {
            return iA;
        }
        Object[] array2 = iA.toArray(D.f2144j);
        return h(array2.length, array2);
    }

    public static Z k(Object[] objArr) {
        if (objArr.length == 0) {
            return Z.f2178n;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        r.b(objArr2.length, objArr2);
        return h(objArr2.length, objArr2);
    }

    public static Z m(Long l2, Long l3, Long l4, Long l5, Long l6) {
        Object[] objArr = {l2, l3, l4, l5, l6};
        r.b(5, objArr);
        return h(5, objArr);
    }

    public static Z n(Object obj) {
        Object[] objArr = {obj};
        r.b(1, objArr);
        return h(1, objArr);
    }

    public static Z o(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        r.b(2, objArr);
        return h(2, objArr);
    }

    public static Z p(Y y2, AbstractCollection abstractCollection) {
        y2.getClass();
        if (abstractCollection == null) {
            Iterator it = abstractCollection.iterator();
            ArrayList arrayList = new ArrayList();
            it.getClass();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            abstractCollection = arrayList;
        }
        Object[] array = abstractCollection.toArray();
        r.b(array.length, array);
        Arrays.sort(array, y2);
        return h(array.length, array);
    }

    @Override // java.util.List
    public final void add(int i2, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // S0.D
    public int b(int i2, Object[] objArr) {
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            objArr[i2 + i3] = get(i3);
        }
        return i2 + size;
    }

    @Override // S0.D, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof List) {
                List list = (List) obj;
                int size = size();
                if (size == list.size()) {
                    if (!(list instanceof RandomAccess)) {
                        Iterator it = iterator();
                        Iterator it2 = list.iterator();
                        while (it.hasNext()) {
                            if (it2.hasNext() && p000a.a.w(it.next(), it2.next())) {
                            }
                        }
                        return !it2.hasNext();
                    }
                    for (int i2 = 0; i2 < size; i2++) {
                        if (p000a.a.w(get(i2), list.get(i2))) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // S0.D
    /* JADX INFO: renamed from: g */
    public final n0 iterator() {
        return listIterator(0);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i2 = 1;
        for (int i3 = 0; i3 < size; i3++) {
            i2 = ~(~(get(i3).hashCode() + (i2 * 31)));
        }
        return i2;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (obj.equals(get(i2))) {
                return i2;
            }
        }
        return -1;
    }

    @Override // S0.D, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final G listIterator(int i2) {
        p000a.a.g(i2, size());
        return isEmpty() ? f2152k : new G(this, i2);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public I subList(int i2, int i3) {
        p000a.a.h(i2, i3, size());
        int i4 = i3 - i2;
        if (i4 == size()) {
            return this;
        }
        return i4 == 0 ? Z.f2178n : new H(this, i2, i4);
    }

    @Override // java.util.List
    public final Object remove(int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i2, Object obj) {
        throw new UnsupportedOperationException();
    }

    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // S0.D
    public final I a() {
        return this;
    }
}
