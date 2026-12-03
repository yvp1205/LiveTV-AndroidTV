package p010e;

import S0.C0091t;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Map {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static Object[] f2864p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f2865q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static Object[] f2866r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f2867s;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f2868j = g.f2877a;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object[] f2869k = g.f2878b;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2870l = 0;
    public C0091t m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public b f2871n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public d f2872o;

    public static int b(int[] iArr, int i2, int i3) {
        int i4 = i2 - 1;
        int i5 = 0;
        while (i5 <= i4) {
            int i6 = (i5 + i4) >>> 1;
            try {
                int i7 = iArr[i6];
                if (i7 < i3) {
                    i5 = i6 + 1;
                } else {
                    if (i7 <= i3) {
                        return i6;
                    }
                    i4 = i6 - 1;
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ConcurrentModificationException();
            }
        }
        return ~i5;
    }

    public static void c(int[] iArr, Object[] objArr, int i2) {
        if (iArr.length == 8) {
            synchronized (e.class) {
                try {
                    if (f2867s < 10) {
                        objArr[0] = f2866r;
                        objArr[1] = iArr;
                        for (int i3 = (i2 << 1) - 1; i3 >= 2; i3--) {
                            objArr[i3] = null;
                        }
                        f2866r = objArr;
                        f2867s++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (e.class) {
                try {
                    if (f2865q < 10) {
                        objArr[0] = f2864p;
                        objArr[1] = iArr;
                        for (int i4 = (i2 << 1) - 1; i4 >= 2; i4--) {
                            objArr[i4] = null;
                        }
                        f2864p = objArr;
                        f2865q++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void a(int i2) {
        if (i2 == 8) {
            synchronized (e.class) {
                try {
                    Object[] objArr = f2866r;
                    if (objArr != null) {
                        this.f2869k = objArr;
                        f2866r = (Object[]) objArr[0];
                        this.f2868j = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f2867s--;
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (i2 == 4) {
            synchronized (e.class) {
                try {
                    Object[] objArr2 = f2864p;
                    if (objArr2 != null) {
                        this.f2869k = objArr2;
                        f2864p = (Object[]) objArr2[0];
                        this.f2868j = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f2865q--;
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f2868j = new int[i2];
        this.f2869k = new Object[i2 << 1];
    }

    @Override // java.util.Map
    public final void clear() {
        int i2 = this.f2870l;
        if (i2 > 0) {
            int[] iArr = this.f2868j;
            Object[] objArr = this.f2869k;
            this.f2868j = g.f2877a;
            this.f2869k = g.f2878b;
            this.f2870l = 0;
            c(iArr, objArr, i2);
        }
        if (this.f2870l > 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return e(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return g(obj) >= 0;
    }

    public final int d(int i2, Object obj) {
        int i3 = this.f2870l;
        if (i3 == 0) {
            return -1;
        }
        int iB = b(this.f2868j, i3, i2);
        if (iB < 0 || obj.equals(this.f2869k[iB << 1])) {
            return iB;
        }
        int i4 = iB + 1;
        while (i4 < i3 && this.f2868j[i4] == i2) {
            if (obj.equals(this.f2869k[i4 << 1])) {
                return i4;
            }
            i4++;
        }
        for (int i5 = iB - 1; i5 >= 0 && this.f2868j[i5] == i2; i5--) {
            if (obj.equals(this.f2869k[i5 << 1])) {
                return i5;
            }
        }
        return ~i4;
    }

    public final int e(Object obj) {
        return obj == null ? f() : d(obj.hashCode(), obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        C0091t c0091t = this.m;
        if (c0091t != null) {
            return c0091t;
        }
        C0091t c0091t2 = new C0091t(this, 2);
        this.m = c0091t2;
        return c0091t2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof e) {
                e eVar = (e) obj;
                if (this.f2870l != eVar.f2870l) {
                    return false;
                }
                for (int i2 = 0; i2 < this.f2870l; i2++) {
                    Object objH = h(i2);
                    Object objK = k(i2);
                    Object orDefault = eVar.getOrDefault(objH, null);
                    if (objK == null) {
                        if (orDefault != null || !eVar.containsKey(objH)) {
                            return false;
                        }
                    } else if (!objK.equals(orDefault)) {
                        return false;
                    }
                }
                return true;
            }
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (this.f2870l != map.size()) {
                    return false;
                }
                for (int i3 = 0; i3 < this.f2870l; i3++) {
                    Object objH2 = h(i3);
                    Object objK2 = k(i3);
                    Object obj2 = map.get(objH2);
                    if (objK2 == null) {
                        if (obj2 != null || !map.containsKey(objH2)) {
                            return false;
                        }
                    } else if (!objK2.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        } catch (ClassCastException | NullPointerException unused) {
        }
    }

    public final int f() {
        int i2 = this.f2870l;
        if (i2 == 0) {
            return -1;
        }
        int iB = b(this.f2868j, i2, 0);
        if (iB < 0 || this.f2869k[iB << 1] == null) {
            return iB;
        }
        int i3 = iB + 1;
        while (i3 < i2 && this.f2868j[i3] == 0) {
            if (this.f2869k[i3 << 1] == null) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iB - 1; i4 >= 0 && this.f2868j[i4] == 0; i4--) {
            if (this.f2869k[i4 << 1] == null) {
                return i4;
            }
        }
        return ~i3;
    }

    public final int g(Object obj) {
        int i2 = this.f2870l * 2;
        Object[] objArr = this.f2869k;
        if (obj == null) {
            for (int i3 = 1; i3 < i2; i3 += 2) {
                if (objArr[i3] == null) {
                    return i3 >> 1;
                }
            }
            return -1;
        }
        for (int i4 = 1; i4 < i2; i4 += 2) {
            if (obj.equals(objArr[i4])) {
                return i4 >> 1;
            }
        }
        return -1;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return getOrDefault(obj, null);
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        int iE = e(obj);
        return iE >= 0 ? this.f2869k[(iE << 1) + 1] : obj2;
    }

    public final Object h(int i2) {
        return this.f2869k[i2 << 1];
    }

    @Override // java.util.Map
    public final int hashCode() {
        int[] iArr = this.f2868j;
        Object[] objArr = this.f2869k;
        int i2 = this.f2870l;
        int i3 = 1;
        int i4 = 0;
        int iHashCode = 0;
        while (i4 < i2) {
            Object obj = objArr[i3];
            iHashCode += (obj == null ? 0 : obj.hashCode()) ^ iArr[i4];
            i4++;
            i3 += 2;
        }
        return iHashCode;
    }

    public final Object i(int i2) {
        Object[] objArr = this.f2869k;
        int i3 = i2 << 1;
        Object obj = objArr[i3 + 1];
        int i4 = this.f2870l;
        if (i4 <= 1) {
            clear();
            return obj;
        }
        int i5 = i4 - 1;
        int[] iArr = this.f2868j;
        if (iArr.length <= 8 || i4 >= iArr.length / 3) {
            if (i2 < i5) {
                int i6 = i2 + 1;
                int i7 = i5 - i2;
                System.arraycopy(iArr, i6, iArr, i2, i7);
                Object[] objArr2 = this.f2869k;
                System.arraycopy(objArr2, i6 << 1, objArr2, i3, i7 << 1);
            }
            Object[] objArr3 = this.f2869k;
            int i8 = i5 << 1;
            objArr3[i8] = null;
            objArr3[i8 + 1] = null;
        } else {
            a(i4 > 8 ? i4 + (i4 >> 1) : 8);
            if (i4 != this.f2870l) {
                throw new ConcurrentModificationException();
            }
            if (i2 > 0) {
                System.arraycopy(iArr, 0, this.f2868j, 0, i2);
                System.arraycopy(objArr, 0, this.f2869k, 0, i3);
            }
            if (i2 < i5) {
                int i9 = i2 + 1;
                int i10 = i5 - i2;
                System.arraycopy(iArr, i9, this.f2868j, i2, i10);
                System.arraycopy(objArr, i9 << 1, this.f2869k, i3, i10 << 1);
            }
        }
        if (i4 != this.f2870l) {
            throw new ConcurrentModificationException();
        }
        this.f2870l = i5;
        return obj;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f2870l <= 0;
    }

    public final Object[] j(int i2, Object[] objArr) {
        int i3 = this.f2870l;
        if (objArr.length < i3) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i3);
        }
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = this.f2869k[(i4 << 1) + i2];
        }
        if (objArr.length > i3) {
            objArr[i3] = null;
        }
        return objArr;
    }

    public final Object k(int i2) {
        return this.f2869k[(i2 << 1) + 1];
    }

    @Override // java.util.Map
    public final Set keySet() {
        b bVar = this.f2871n;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(this);
        this.f2871n = bVar2;
        return bVar2;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        int i2;
        int iD;
        int i3 = this.f2870l;
        if (obj == null) {
            iD = f();
            i2 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i2 = iHashCode;
            iD = d(iHashCode, obj);
        }
        if (iD >= 0) {
            int i4 = (iD << 1) + 1;
            Object[] objArr = this.f2869k;
            Object obj3 = objArr[i4];
            objArr[i4] = obj2;
            return obj3;
        }
        int i5 = ~iD;
        int[] iArr = this.f2868j;
        if (i3 >= iArr.length) {
            int i6 = 8;
            if (i3 >= 8) {
                i6 = (i3 >> 1) + i3;
            } else if (i3 < 4) {
                i6 = 4;
            }
            Object[] objArr2 = this.f2869k;
            a(i6);
            if (i3 != this.f2870l) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f2868j;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.f2869k, 0, objArr2.length);
            }
            c(iArr, objArr2, i3);
        }
        if (i5 < i3) {
            int[] iArr3 = this.f2868j;
            int i7 = i5 + 1;
            System.arraycopy(iArr3, i5, iArr3, i7, i3 - i5);
            Object[] objArr3 = this.f2869k;
            System.arraycopy(objArr3, i5 << 1, objArr3, i7 << 1, (this.f2870l - i5) << 1);
        }
        int i8 = this.f2870l;
        if (i3 == i8) {
            int[] iArr4 = this.f2868j;
            if (i5 < iArr4.length) {
                iArr4[i5] = i2;
                Object[] objArr4 = this.f2869k;
                int i9 = i5 << 1;
                objArr4[i9] = obj;
                objArr4[i9 + 1] = obj2;
                this.f2870l = i8 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        int size = map.size() + this.f2870l;
        int i2 = this.f2870l;
        int[] iArr = this.f2868j;
        if (iArr.length < size) {
            Object[] objArr = this.f2869k;
            a(size);
            if (this.f2870l > 0) {
                System.arraycopy(iArr, 0, this.f2868j, 0, i2);
                System.arraycopy(objArr, 0, this.f2869k, 0, i2 << 1);
            }
            c(iArr, objArr, i2);
        }
        if (this.f2870l != i2) {
            throw new ConcurrentModificationException();
        }
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Object putIfAbsent(Object obj, Object obj2) {
        Object orDefault = getOrDefault(obj, null);
        return orDefault == null ? put(obj, obj2) : orDefault;
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        int iE = e(obj);
        if (iE >= 0) {
            return i(iE);
        }
        return null;
    }

    @Override // java.util.Map
    public final Object replace(Object obj, Object obj2) {
        int iE = e(obj);
        if (iE < 0) {
            return null;
        }
        int i2 = (iE << 1) + 1;
        Object[] objArr = this.f2869k;
        Object obj3 = objArr[i2];
        objArr[i2] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f2870l;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f2870l * 28);
        sb.append('{');
        for (int i2 = 0; i2 < this.f2870l; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object objH = h(i2);
            if (objH != this) {
                sb.append(objH);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objK = k(i2);
            if (objK != this) {
                sb.append(objK);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        d dVar = this.f2872o;
        if (dVar != null) {
            return dVar;
        }
        d dVar2 = new d(this);
        this.f2872o = dVar2;
        return dVar2;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int iE = e(obj);
        if (iE < 0) {
            return false;
        }
        Object objK = k(iE);
        if (obj2 != objK && (obj2 == null || !obj2.equals(objK))) {
            return false;
        }
        i(iE);
        return true;
    }

    @Override // java.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iE = e(obj);
        if (iE < 0) {
            return false;
        }
        Object objK = k(iE);
        if (objK != obj2 && (obj2 == null || !obj2.equals(objK))) {
            return false;
        }
        int i2 = (iE << 1) + 1;
        Object[] objArr = this.f2869k;
        Object obj4 = objArr[i2];
        objArr[i2] = obj3;
        return true;
    }
}
