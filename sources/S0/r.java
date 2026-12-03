package S0;

import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {
    public static int a(int i2) {
        if (i2 < 3) {
            d("expectedSize", i2);
            return i2 + 1;
        }
        if (i2 < 1073741824) {
            return (int) Math.ceil(((double) i2) / 0.75d);
        }
        return Integer.MAX_VALUE;
    }

    public static void b(int i2, Object[] objArr) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (objArr[i3] == null) {
                throw new NullPointerException(B.z.h("at index ", i3));
            }
        }
    }

    public static void c(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=" + obj2);
        }
        if (obj2 != null) {
            return;
        }
        throw new NullPointerException("null value in entry: " + obj + "=null");
    }

    public static void d(String str, int i2) {
        if (i2 >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i2);
    }

    public static Object e(int i2) {
        if (i2 < 2 || i2 > 1073741824 || Integer.highestOneBit(i2) != i2) {
            throw new IllegalArgumentException(B.z.h("must be power of 2 between 2^1 and 2^30: ", i2));
        }
        if (i2 <= 256) {
            return new byte[i2];
        }
        return i2 <= 65536 ? new short[i2] : new int[i2];
    }

    public static boolean f(Map map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    public static boolean g(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set2 = (Set) obj;
        try {
            return set.size() == set2.size() && set.containsAll(set2);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static i0 h(Set set, R0.e eVar) {
        if (!(set instanceof SortedSet)) {
            if (!(set instanceof i0)) {
                set.getClass();
                return new i0(set, eVar);
            }
            i0 i0Var = (i0) set;
            R0.e eVar2 = i0Var.f2218k;
            eVar2.getClass();
            return new i0(i0Var.f2217j, new R0.f(Arrays.asList(eVar2, eVar)));
        }
        Set set2 = (SortedSet) set;
        if (!(set2 instanceof i0)) {
            set2.getClass();
            return new j0(set2, eVar);
        }
        i0 i0Var2 = (i0) set2;
        R0.e eVar3 = i0Var2.f2218k;
        eVar3.getClass();
        return new j0((SortedSet) i0Var2.f2217j, new R0.f(Arrays.asList(eVar3, eVar)));
    }

    public static Object i(AbstractCollection abstractCollection, String str) {
        Iterator it = abstractCollection.iterator();
        return it.hasNext() ? it.next() : str;
    }

    public static Object j(Iterable iterable) {
        Object next;
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                throw new NoSuchElementException();
            }
            return list.get(list.size() - 1);
        }
        Iterator it = iterable.iterator();
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static int k(Set set) {
        Iterator it = set.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i2 = ~(~(i2 + (next != null ? next.hashCode() : 0)));
        }
        return i2;
    }

    public static h0 l(Set set, M m) {
        if (set == null) {
            throw new NullPointerException("set1");
        }
        if (m != null) {
            return new h0(set, m);
        }
        throw new NullPointerException("set2");
    }

    public static int m(int i2, int i3, int i4) {
        return (i2 & (~i4)) | (i3 & i4);
    }

    public static ArrayList n(Object... objArr) {
        int length = objArr.length;
        d("arraySize", length);
        ArrayList arrayList = new ArrayList(p000a.a.O(((long) length) + 5 + ((long) (length / 10))));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static int o(Object obj, Object obj2, int i2, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iR = r(obj);
        int i3 = iR & i2;
        int iS = s(i3, obj3);
        if (iS != 0) {
            int i4 = ~i2;
            int i5 = iR & i4;
            int i6 = -1;
            while (true) {
                int i7 = iS - 1;
                int i8 = iArr[i7];
                if ((i8 & i4) == i5 && p000a.a.w(obj, objArr[i7]) && (objArr2 == null || p000a.a.w(obj2, objArr2[i7]))) {
                    int i9 = i8 & i2;
                    if (i6 == -1) {
                        t(i3, i9, obj3);
                        return i7;
                    }
                    iArr[i6] = m(iArr[i6], i9, i2);
                    return i7;
                }
                int i10 = i8 & i2;
                if (i10 == 0) {
                    break;
                }
                i6 = i7;
                iS = i10;
            }
        }
        return -1;
    }

    public static void p(List list, R0.e eVar, int i2, int i3) {
        for (int size = list.size() - 1; size > i3; size--) {
            if (eVar.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            list.remove(i4);
        }
    }

    public static int q(int i2) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i2) * (-862048943)), 15)) * 461845907);
    }

    public static int r(Object obj) {
        return q(obj == null ? 0 : obj.hashCode());
    }

    public static int s(int i2, Object obj) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i2] & 255;
        }
        return obj instanceof short[] ? ((short[]) obj)[i2] & 65535 : ((int[]) obj)[i2];
    }

    public static void t(int i2, int i3, Object obj) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i2] = (byte) i3;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i2] = (short) i3;
        } else {
            ((int[]) obj)[i2] = i3;
        }
    }

    public static AbstractList u(List list, R0.d dVar) {
        return list != null ? new S(list, dVar) : new T(list, dVar);
    }
}
