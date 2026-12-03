package S0;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes.dex */
public final class e0 implements Map, Serializable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final e0 f2199p = new e0(null, new Object[0], 0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient b0 f2200j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public transient c0 f2201k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public transient d0 f2202l;
    public final transient Object m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final transient Object[] f2203n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final transient int f2204o;

    public e0(Object obj, Object[] objArr, int i2) {
        this.m = obj;
        this.f2203n = objArr;
        this.f2204o = i2;
    }

    public static e0 a(Map map) {
        if ((map instanceof e0) && !(map instanceof SortedMap)) {
            e0 e0Var = (e0) map;
            e0Var.getClass();
            return e0Var;
        }
        Set<Map.Entry> setEntrySet = map.entrySet();
        H.p pVar = new H.p(setEntrySet != null ? setEntrySet.size() : 4);
        if (setEntrySet != null) {
            int size = setEntrySet.size() * 2;
            Object[] objArr = (Object[]) pVar.f803k;
            if (size > objArr.length) {
                pVar.f803k = Arrays.copyOf(objArr, C.e(objArr.length, size));
            }
        }
        for (Map.Entry entry : setEntrySet) {
            pVar.f(entry.getKey(), entry.getValue());
        }
        return pVar.b();
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0199  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object[]] */
    public static e0 b(int i2, Object[] objArr, H.p pVar) {
        boolean z2;
        int i3;
        char c2;
        ?? r3;
        char c3;
        short[] sArr;
        boolean z3;
        int i4;
        ?? r16;
        boolean z4;
        ?? r4;
        Object[] objArr2;
        K k2;
        boolean z5;
        int i5 = i2;
        Object[] objArrCopyOf = objArr;
        if (i5 == 0) {
            return f2199p;
        }
        K k3 = null;
        ?? r5 = 0;
        K k4 = null;
        K k5 = null;
        boolean z6 = false;
        int i6 = 1;
        if (i5 == 1) {
            Objects.requireNonNull(objArrCopyOf[0]);
            Objects.requireNonNull(objArrCopyOf[1]);
            return new e0(null, objArrCopyOf, 1);
        }
        p000a.a.g(i5, objArrCopyOf.length >> 1);
        int iH = M.h(i5);
        char c4 = 2;
        if (i5 != 1) {
            int i7 = iH - 1;
            if (iH <= 128) {
                byte[] bArr = new byte[iH];
                Arrays.fill(bArr, (byte) -1);
                int i8 = 0;
                int i9 = 0;
                while (i8 < i5) {
                    int i10 = i8 * 2;
                    int i11 = i9 * 2;
                    Object obj = objArrCopyOf[i10];
                    Objects.requireNonNull(obj);
                    Object obj2 = objArrCopyOf[i10 ^ i6];
                    Objects.requireNonNull(obj2);
                    int iQ = r.q(obj.hashCode());
                    while (true) {
                        int i12 = iQ & i7;
                        z3 = z6;
                        i4 = i6;
                        int i13 = bArr[i12] & 255;
                        if (i13 == 255) {
                            bArr[i12] = (byte) i11;
                            if (i9 < i8) {
                                objArrCopyOf[i11] = obj;
                                objArrCopyOf[i11 ^ 1] = obj2;
                            }
                            i9++;
                            break;
                        }
                        if (obj.equals(objArrCopyOf[i13 == true ? 1 : 0])) {
                            int i14 = ~i13;
                            Object obj3 = objArrCopyOf[i14 == true ? 1 : 0];
                            Objects.requireNonNull(obj3);
                            k4 = new K(obj, obj2, obj3);
                            objArrCopyOf[i14 == true ? 1 : 0] = obj2;
                            break;
                        }
                        iQ = i12 + 1;
                        z6 = z3;
                        i6 = i4;
                    }
                    i8++;
                    z6 = z3;
                    i6 = i4;
                }
                z2 = z6;
                i3 = i6;
                if (i9 == i5) {
                    r5 = bArr;
                    z5 = z2;
                } else {
                    sArr = new Object[3];
                    sArr[z2 ? 1 : 0] = bArr;
                    sArr[i3] = Integer.valueOf(i9);
                    sArr[2] = k4;
                    r5 = sArr;
                    z5 = z2;
                }
            } else {
                z2 = false;
                i3 = 1;
                if (iH <= 32768) {
                    sArr = new short[iH];
                    Arrays.fill(sArr, (short) -1);
                    int i15 = 0;
                    for (int i16 = 0; i16 < i5; i16++) {
                        int i17 = i16 * 2;
                        int i18 = i15 * 2;
                        Object obj4 = objArrCopyOf[i17];
                        Objects.requireNonNull(obj4);
                        Object obj5 = objArrCopyOf[i17 ^ 1];
                        Objects.requireNonNull(obj5);
                        int iQ2 = r.q(obj4.hashCode());
                        while (true) {
                            int i19 = iQ2 & i7;
                            int i20 = sArr[i19] & 65535;
                            if (i20 == 65535) {
                                sArr[i19] = (short) i18;
                                if (i15 < i16) {
                                    objArrCopyOf[i18] = obj4;
                                    objArrCopyOf[i18 ^ 1] = obj5;
                                }
                                i15++;
                                break;
                            }
                            if (obj4.equals(objArrCopyOf[i20 == true ? 1 : 0])) {
                                int i21 = ~i20;
                                Object obj6 = objArrCopyOf[i21 == true ? 1 : 0];
                                Objects.requireNonNull(obj6);
                                k5 = new K(obj4, obj5, obj6);
                                objArrCopyOf[i21 == true ? 1 : 0] = obj5;
                                break;
                            }
                            iQ2 = i19 + 1;
                        }
                    }
                    if (i15 == i5) {
                        r5 = sArr;
                        z5 = z2;
                    } else {
                        r5 = new Object[]{sArr, Integer.valueOf(i15), k5};
                        z5 = z2;
                    }
                } else {
                    int[] iArr = new int[iH];
                    Arrays.fill(iArr, -1);
                    int i22 = 0;
                    int i23 = 0;
                    while (i22 < i5) {
                        int i24 = i22 * 2;
                        int i25 = i23 * 2;
                        Object obj7 = objArrCopyOf[i24];
                        Objects.requireNonNull(obj7);
                        Object obj8 = objArrCopyOf[i24 ^ 1];
                        Objects.requireNonNull(obj8);
                        int iQ3 = r.q(obj7.hashCode());
                        while (true) {
                            int i26 = iQ3 & i7;
                            int i27 = iArr[i26];
                            if (i27 == -1) {
                                iArr[i26] = i25;
                                if (i23 < i22) {
                                    objArrCopyOf[i25] = obj7;
                                    objArrCopyOf[i25 ^ 1] = obj8;
                                }
                                i23++;
                                c3 = c4;
                                break;
                            }
                            c3 = c4;
                            if (obj7.equals(objArrCopyOf[i27])) {
                                int i28 = i27 ^ 1;
                                Object obj9 = objArrCopyOf[i28];
                                Objects.requireNonNull(obj9);
                                k3 = new K(obj7, obj8, obj9);
                                objArrCopyOf[i28] = obj8;
                                break;
                            }
                            iQ3 = i26 + 1;
                            c4 = c3;
                        }
                        i22++;
                        c4 = c3;
                    }
                    c2 = c4;
                    if (i23 == i5) {
                        r3 = iArr;
                        r16 = z2;
                    } else {
                        Object[] objArr3 = new Object[3];
                        objArr3[0] = iArr;
                        objArr3[1] = Integer.valueOf(i23);
                        objArr3[c2] = k3;
                        r3 = objArr3;
                        r16 = z2;
                    }
                }
            }
            z4 = r3 instanceof Object[];
            r4 = r3;
            if (z4) {
                objArr2 = (Object[]) r3;
                k2 = (K) objArr2[c2];
                if (pVar != null) {
                    throw k2.a();
                }
                pVar.f804l = k2;
                Object obj10 = objArr2[r16];
                int iIntValue = ((Integer) objArr2[i3]).intValue();
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue * 2);
                r4 = obj10;
                i5 = iIntValue;
            }
            return new e0(r4, objArrCopyOf, i5);
        }
        Objects.requireNonNull(objArrCopyOf[0]);
        Objects.requireNonNull(objArrCopyOf[1]);
        z5 = false;
        i3 = 1;
        c2 = 2;
        r3 = r5;
        r16 = z5;
        z4 = r3 instanceof Object[];
        r4 = r3;
        if (z4) {
            objArr2 = (Object[]) r3;
            k2 = (K) objArr2[c2];
            if (pVar != null) {
                throw k2.a();
            }
            pVar.f804l = k2;
            Object obj11 = objArr2[r16];
            int iIntValue2 = ((Integer) objArr2[i3]).intValue();
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue2 * 2);
            r4 = obj11;
            i5 = iIntValue2;
        }
        return new e0(r4, objArrCopyOf, i5);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final M entrySet() {
        b0 b0Var = this.f2200j;
        if (b0Var != null) {
            return b0Var;
        }
        b0 b0Var2 = new b0(this, this.f2203n, this.f2204o);
        this.f2200j = b0Var2;
        return b0Var2;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final M keySet() {
        c0 c0Var = this.f2201k;
        if (c0Var != null) {
            return c0Var;
        }
        c0 c0Var2 = new c0(this, new d0(this.f2203n, 0, this.f2204o));
        this.f2201k = c0Var2;
        return c0Var2;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final D values() {
        d0 d0Var = this.f2202l;
        if (d0Var != null) {
            return d0Var;
        }
        d0 d0Var2 = new d0(this.f2203n, 1, this.f2204o);
        this.f2202l = d0Var2;
        return d0Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return r.f(this, obj);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    @Override // java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        if (obj == null) {
            obj2 = null;
        } else {
            Object[] objArr = this.f2203n;
            if (this.f2204o == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                if (obj3.equals(obj)) {
                    obj2 = objArr[1];
                    Objects.requireNonNull(obj2);
                } else {
                    obj2 = null;
                }
            } else {
                Object obj4 = this.m;
                if (obj4 == null) {
                    obj2 = null;
                } else if (obj4 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj4;
                    int length = bArr.length - 1;
                    int iQ = r.q(obj.hashCode());
                    while (true) {
                        int i2 = iQ & length;
                        int i3 = bArr[i2] & 255;
                        if (i3 == 255) {
                            break;
                        }
                        if (obj.equals(objArr[i3])) {
                            obj2 = objArr[i3 ^ 1];
                        } else {
                            iQ = i2 + 1;
                        }
                    }
                    obj2 = null;
                } else if (obj4 instanceof short[]) {
                    short[] sArr = (short[]) obj4;
                    int length2 = sArr.length - 1;
                    int iQ2 = r.q(obj.hashCode());
                    while (true) {
                        int i4 = iQ2 & length2;
                        int i5 = sArr[i4] & 65535;
                        if (i5 == 65535) {
                            break;
                        }
                        if (obj.equals(objArr[i5])) {
                            obj2 = objArr[i5 ^ 1];
                        } else {
                            iQ2 = i4 + 1;
                        }
                    }
                    obj2 = null;
                } else {
                    int[] iArr = (int[]) obj4;
                    int length3 = iArr.length - 1;
                    int iQ3 = r.q(obj.hashCode());
                    while (true) {
                        int i6 = iQ3 & length3;
                        int i7 = iArr[i6];
                        if (i7 == -1) {
                            break;
                        }
                        if (obj.equals(objArr[i7])) {
                            obj2 = objArr[i7 ^ 1];
                        } else {
                            iQ3 = i6 + 1;
                        }
                    }
                    obj2 = null;
                }
            }
        }
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return r.k(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final int size() {
        return this.f2204o;
    }

    public final String toString() {
        int i2 = this.f2204o;
        r.d("size", i2);
        StringBuilder sb = new StringBuilder((int) Math.min(((long) i2) * 8, 1073741824L));
        sb.append('{');
        n0 it = ((b0) entrySet()).iterator();
        boolean z2 = true;
        while (true) {
            G g2 = (G) it;
            if (!g2.hasNext()) {
                sb.append('}');
                return sb.toString();
            }
            Map.Entry entry = (Map.Entry) g2.next();
            if (!z2) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z2 = false;
        }
    }
}
