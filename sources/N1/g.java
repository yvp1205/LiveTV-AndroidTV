package N1;

import K1.C0024e;
import P1.x;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class g extends O1.a implements c, d {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1655n = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "_state");
    private volatile Object _state;
    public int m;

    public g(Object obj) {
        this._state = obj;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00d6 A[Catch: all -> 0x0041, TryCatch #0 {all -> 0x0041, blocks: (B:14:0x003b, B:50:0x00ce, B:52:0x00d6, B:55:0x00dd, B:56:0x00e3, B:58:0x00e6, B:68:0x0107, B:71:0x011b, B:72:0x0135, B:78:0x0145, B:75:0x013c, B:77:0x0142, B:60:0x00ec, B:64:0x00f3, B:21:0x0056, B:24:0x0061, B:49:0x00be), top: B:97:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00e6 A[Catch: all -> 0x0041, TryCatch #0 {all -> 0x0041, blocks: (B:14:0x003b, B:50:0x00ce, B:52:0x00d6, B:55:0x00dd, B:56:0x00e3, B:58:0x00e6, B:68:0x0107, B:71:0x011b, B:72:0x0135, B:78:0x0145, B:75:0x013c, B:77:0x0142, B:60:0x00ec, B:64:0x00f3, B:21:0x0056, B:24:0x0061, B:49:0x00be), top: B:97:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:66:0x0105  */
    /* JADX WARN: Code duplicated, block: B:67:0x0106 A[PHI: r4 r5 r10 r11 r12 r13
  0x0106: PHI (r4v14 java.lang.Object) = (r4v18 java.lang.Object), (r4v20 java.lang.Object) binds: [B:65:0x0103, B:21:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x0106: PHI (r5v1 int) = (r5v7 int), (r5v0 int) binds: [B:65:0x0103, B:21:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x0106: PHI (r10v7 K1.K) = (r10v9 K1.K), (r10v13 K1.K) binds: [B:65:0x0103, B:21:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x0106: PHI (r11v6 N1.i) = (r11v8 N1.i), (r11v12 N1.i) binds: [B:65:0x0103, B:21:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x0106: PHI (r12v2 N1.d) = (r12v4 N1.d), (r12v7 N1.d) binds: [B:65:0x0103, B:21:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x0106: PHI (r13v4 N1.g) = (r13v6 N1.g), (r13v10 N1.g) binds: [B:65:0x0103, B:21:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:70:0x0119 A[PHI: r0 r5 r10 r11 r12 r13
  0x0119: PHI (r0v27 java.lang.Object) = (r0v19 java.lang.Object), (r0v28 java.lang.Object) binds: [B:69:0x0117, B:83:0x0151] A[DONT_GENERATE, DONT_INLINE]
  0x0119: PHI (r5v8 int) = (r5v2 int), (r5v9 int) binds: [B:69:0x0117, B:83:0x0151] A[DONT_GENERATE, DONT_INLINE]
  0x0119: PHI (r10v11 K1.K) = (r10v8 K1.K), (r10v12 K1.K) binds: [B:69:0x0117, B:83:0x0151] A[DONT_GENERATE, DONT_INLINE]
  0x0119: PHI (r11v9 N1.i) = (r11v7 N1.i), (r11v10 N1.i) binds: [B:69:0x0117, B:83:0x0151] A[DONT_GENERATE, DONT_INLINE]
  0x0119: PHI (r12v5 N1.d) = (r12v3 N1.d), (r12v6 N1.d) binds: [B:69:0x0117, B:83:0x0151] A[DONT_GENERATE, DONT_INLINE]
  0x0119: PHI (r13v7 N1.g) = (r13v5 N1.g), (r13v8 N1.g) binds: [B:69:0x0117, B:83:0x0151] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x0117 -> B:70:0x0119). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    @Override // N1.c
    public final java.lang.Object a(N1.d r17, w1.d r18) {
        /*
            Method dump skipped, instruction units count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: N1.g.a(N1.d, w1.d):java.lang.Object");
    }

    public final void b(Object obj) {
        int i2;
        O1.b[] bVarArr;
        x xVar;
        if (obj == null) {
            obj = O1.e.f1793a;
        }
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1655n;
            if (E1.h.a(atomicReferenceFieldUpdater.get(this), obj)) {
                return;
            }
            atomicReferenceFieldUpdater.set(this, obj);
            int i3 = this.m;
            if ((i3 & 1) != 0) {
                this.m = i3 + 2;
                return;
            }
            int i4 = i3 + 1;
            this.m = i4;
            O1.b[] bVarArr2 = this.f1783j;
            while (true) {
                i[] iVarArr = (i[]) bVarArr2;
                if (iVarArr != null) {
                    for (i iVar : iVarArr) {
                        if (iVar != null) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = i.f1658a;
                            while (true) {
                                Object obj2 = atomicReferenceFieldUpdater2.get(iVar);
                                if (obj2 == null || obj2 == (xVar = h.f1657b)) {
                                    break;
                                }
                                x xVar2 = h.f1656a;
                                if (obj2 != xVar2) {
                                    do {
                                        if (atomicReferenceFieldUpdater2.compareAndSet(iVar, obj2, xVar2)) {
                                            ((C0024e) obj2).resumeWith(u1.g.f4924a);
                                            break;
                                        }
                                    } while (atomicReferenceFieldUpdater2.get(iVar) == obj2);
                                } else {
                                    do {
                                        if (atomicReferenceFieldUpdater2.compareAndSet(iVar, obj2, xVar)) {
                                            break;
                                        }
                                    } while (atomicReferenceFieldUpdater2.get(iVar) == obj2);
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i2 = this.m;
                    if (i2 == i4) {
                        this.m = i4 + 1;
                        return;
                    }
                    bVarArr = this.f1783j;
                }
                bVarArr2 = bVarArr;
                i4 = i2;
            }
        }
    }

    @Override // N1.d
    public final Object n(Object obj, y1.b bVar) {
        b(obj);
        return u1.g.f4924a;
    }
}
