package S0;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: S0.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0093v extends AbstractMap implements Serializable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Object f2244s = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient Object f2245j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public transient int[] f2246k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public transient Object[] f2247l;
    public transient Object[] m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public transient int f2248n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public transient int f2249o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public transient C0091t f2250p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public transient C0091t f2251q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public transient C0086n f2252r;

    public static C0093v a() {
        C0093v c0093v = new C0093v();
        c0093v.f2248n = Math.min(Math.max(3, 1), 1073741823);
        return c0093v;
    }

    public static C0093v b(int i2) {
        C0093v c0093v = new C0093v();
        if (!(i2 >= 0)) {
            throw new IllegalArgumentException("Expected size must be >= 0");
        }
        c0093v.f2248n = Math.min(Math.max(i2, 1), 1073741823);
        return c0093v;
    }

    public final Map c() {
        Object obj = this.f2245j;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (g()) {
            return;
        }
        this.f2248n += 32;
        Map mapC = c();
        if (mapC != null) {
            this.f2248n = Math.min(Math.max(size(), 3), 1073741823);
            mapC.clear();
            this.f2245j = null;
            this.f2249o = 0;
            return;
        }
        Arrays.fill(j(), 0, this.f2249o, (Object) null);
        Arrays.fill(k(), 0, this.f2249o, (Object) null);
        Object obj = this.f2245j;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(i(), 0, this.f2249o, 0);
        this.f2249o = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapC = c();
        if (mapC != null) {
            return mapC.containsKey(obj);
        }
        return e(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapC = c();
        if (mapC != null) {
            return mapC.containsValue(obj);
        }
        for (int i2 = 0; i2 < this.f2249o; i2++) {
            if (p000a.a.w(obj, k()[i2])) {
                return true;
            }
        }
        return false;
    }

    public final int d() {
        return (1 << (this.f2248n & 31)) - 1;
    }

    public final int e(Object obj) {
        if (g()) {
            return -1;
        }
        int iR = r.r(obj);
        int iD = d();
        Object obj2 = this.f2245j;
        Objects.requireNonNull(obj2);
        int iS = r.s(iR & iD, obj2);
        if (iS == 0) {
            return -1;
        }
        int i2 = ~iD;
        int i3 = iR & i2;
        do {
            int i4 = iS - 1;
            int i5 = i()[i4];
            if ((i5 & i2) == i3 && p000a.a.w(obj, j()[i4])) {
                return i4;
            }
            iS = i5 & iD;
        } while (iS != 0);
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C0091t c0091t = this.f2251q;
        if (c0091t != null) {
            return c0091t;
        }
        C0091t c0091t2 = new C0091t(this, 0);
        this.f2251q = c0091t2;
        return c0091t2;
    }

    public final void f(int i2, int i3) {
        Object obj = this.f2245j;
        Objects.requireNonNull(obj);
        int[] iArrI = i();
        Object[] objArrJ = j();
        Object[] objArrK = k();
        int size = size();
        int i4 = size - 1;
        if (i2 >= i4) {
            objArrJ[i2] = null;
            objArrK[i2] = null;
            iArrI[i2] = 0;
            return;
        }
        Object obj2 = objArrJ[i4];
        objArrJ[i2] = obj2;
        objArrK[i2] = objArrK[i4];
        objArrJ[i4] = null;
        objArrK[i4] = null;
        iArrI[i2] = iArrI[i4];
        iArrI[i4] = 0;
        int iR = r.r(obj2) & i3;
        int iS = r.s(iR, obj);
        if (iS == size) {
            r.t(iR, i2 + 1, obj);
            return;
        }
        while (true) {
            int i5 = iS - 1;
            int i6 = iArrI[i5];
            int i7 = i6 & i3;
            if (i7 == size) {
                iArrI[i5] = r.m(i6, i2 + 1, i3);
                return;
            }
            iS = i7;
        }
    }

    public final boolean g() {
        return this.f2245j == null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapC = c();
        if (mapC != null) {
            return mapC.get(obj);
        }
        int iE = e(obj);
        if (iE == -1) {
            return null;
        }
        return k()[iE];
    }

    public final Object h(Object obj) {
        if (!g()) {
            int iD = d();
            Object obj2 = this.f2245j;
            Objects.requireNonNull(obj2);
            int iO = r.o(obj, null, iD, obj2, i(), j(), null);
            if (iO != -1) {
                Object obj3 = k()[iO];
                f(iO, iD);
                this.f2249o--;
                this.f2248n += 32;
                return obj3;
            }
        }
        return f2244s;
    }

    public final int[] i() {
        int[] iArr = this.f2246k;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final Object[] j() {
        Object[] objArr = this.f2247l;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final Object[] k() {
        Object[] objArr = this.m;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        C0091t c0091t = this.f2250p;
        if (c0091t != null) {
            return c0091t;
        }
        C0091t c0091t2 = new C0091t(this, 1);
        this.f2250p = c0091t2;
        return c0091t2;
    }

    public final int l(int i2, int i3, int i4, int i5) {
        Object objE = r.e(i3);
        int i6 = i3 - 1;
        if (i5 != 0) {
            r.t(i4 & i6, i5 + 1, objE);
        }
        Object obj = this.f2245j;
        Objects.requireNonNull(obj);
        int[] iArrI = i();
        for (int i7 = 0; i7 <= i2; i7++) {
            int iS = r.s(i7, obj);
            while (iS != 0) {
                int i8 = iS - 1;
                int i9 = iArrI[i8];
                int i10 = ((~i2) & i9) | i7;
                int i11 = i10 & i6;
                int iS2 = r.s(i11, objE);
                r.t(i11, iS, objE);
                iArrI[i8] = r.m(i10, iS2, i6);
                iS = i9 & i2;
            }
        }
        this.f2245j = objE;
        this.f2248n = r.m(this.f2248n, 32 - Integer.numberOfLeadingZeros(i6), 31);
        return i6;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:46:0x0106 A[LOOP:1: B:43:0x00ef->B:46:0x0106, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00ea A[EDGE_INSN: B:67:0x00ea->B:41:0x00ea BREAK  A[LOOP:1: B:43:0x00ef->B:46:0x0106], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0104 -> B:41:0x00ea). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    @Override // java.util.AbstractMap, java.util.Map
    public final java.lang.Object put(java.lang.Object r23, java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: S0.C0093v.put(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapC = c();
        if (mapC != null) {
            return mapC.remove(obj);
        }
        Object objH = h(obj);
        if (objH == f2244s) {
            return null;
        }
        return objH;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapC = c();
        return mapC != null ? mapC.size() : this.f2249o;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C0086n c0086n = this.f2252r;
        if (c0086n != null) {
            return c0086n;
        }
        C0086n c0086n2 = new C0086n(1, this);
        this.f2252r = c0086n2;
        return c0086n2;
    }
}
