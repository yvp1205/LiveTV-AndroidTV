package M1;

import B.z;
import K1.C0024e;
import K1.InterfaceC0023d;
import K1.d0;
import P1.AbstractC0070a;
import P1.v;
import P1.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class c implements g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f1552k = AtomicLongFieldUpdater.newUpdater(c.class, "sendersAndCloseStatus");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f1553l = AtomicLongFieldUpdater.newUpdater(c.class, "receivers");
    public static final AtomicLongFieldUpdater m = AtomicLongFieldUpdater.newUpdater(c.class, "bufferEnd");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f1554n = AtomicLongFieldUpdater.newUpdater(c.class, "completedExpandBuffersAndPauseFlag");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1555o = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "sendSegment");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1556p = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "receiveSegment");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1557q = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "bufferEndSegment");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1558r = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_closeCause");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1559s = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "closeHandler");
    private volatile Object _closeCause;
    private volatile long bufferEnd;
    private volatile Object bufferEndSegment;
    private volatile Object closeHandler;
    private volatile long completedExpandBuffersAndPauseFlag;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1560j;
    private volatile Object receiveSegment;
    private volatile long receivers;
    private volatile Object sendSegment;
    private volatile long sendersAndCloseStatus;

    public c(int i2) {
        this.f1560j = i2;
        if (i2 < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i2 + ", should be >=0").toString());
        }
        k kVar = e.f1562a;
        this.bufferEnd = i2 != 0 ? i2 != Integer.MAX_VALUE ? i2 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag = m.get(this);
        k kVar2 = new k(0L, null, this, 3);
        this.sendSegment = kVar2;
        this.receiveSegment = kVar2;
        if (r()) {
            kVar2 = e.f1562a;
            E1.h.c(kVar2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment = kVar2;
        this._closeCause = e.f1579s;
    }

    public static final k a(c cVar, long j2, k kVar) {
        Object objA;
        c cVar2;
        k kVar2 = e.f1562a;
        d dVar = d.f1561r;
        loop0: while (true) {
            objA = AbstractC0070a.a(j2, kVar);
            if (!AbstractC0070a.d(objA)) {
                v vVarB = AbstractC0070a.b(objA);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1555o;
                    v vVar = (v) atomicReferenceFieldUpdater.get(cVar);
                    if (vVar.f1911c >= vVarB.f1911c) {
                        break loop0;
                    }
                    if (!vVarB.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(cVar, vVar, vVarB)) {
                            if (!vVar.e()) {
                                break loop0;
                            }
                            vVar.d();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(cVar) == vVar);
                    if (vVarB.e()) {
                        vVarB.d();
                    }
                }
            } else {
                break;
            }
        }
        boolean zD = AbstractC0070a.d(objA);
        AtomicLongFieldUpdater atomicLongFieldUpdater = f1553l;
        if (zD) {
            cVar.p();
            if (kVar.f1911c * ((long) e.f1563b) < atomicLongFieldUpdater.get(cVar)) {
                kVar.a();
                return null;
            }
        } else {
            k kVar3 = (k) AbstractC0070a.b(objA);
            long j3 = kVar3.f1911c;
            if (j3 <= j2) {
                return kVar3;
            }
            long j4 = ((long) e.f1563b) * j3;
            while (true) {
                long j5 = f1552k.get(cVar);
                long j6 = 1152921504606846975L & j5;
                if (j6 >= j4) {
                    cVar2 = cVar;
                    break;
                }
                cVar2 = cVar;
                if (f1552k.compareAndSet(cVar2, j5, (((long) ((int) (j5 >> 60))) << 60) + j6)) {
                    break;
                }
                cVar = cVar2;
            }
            if (j3 * ((long) e.f1563b) < atomicLongFieldUpdater.get(cVar2)) {
                kVar3.a();
            }
        }
        return null;
    }

    public static final int c(c cVar, k kVar, int i2, Object obj, long j2, Object obj2, boolean z2) {
        kVar.m(i2, obj);
        if (z2) {
            return cVar.x(kVar, i2, obj, j2, obj2, z2);
        }
        Object objK = kVar.k(i2);
        if (objK == null) {
            if (cVar.d(j2)) {
                if (kVar.j(i2, null, e.f1565d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (kVar.j(i2, null, obj2)) {
                    return 2;
                }
            }
        } else if (objK instanceof d0) {
            kVar.m(i2, null);
            if (cVar.u(objK, obj)) {
                kVar.n(i2, e.f1570i);
                return 0;
            }
            x xVar = e.f1572k;
            if (kVar.f1586f.getAndSet((i2 * 2) + 1, xVar) == xVar) {
                return 5;
            }
            kVar.l(i2, true);
            return 5;
        }
        return cVar.x(kVar, i2, obj, j2, obj2, z2);
    }

    public static void n(c cVar) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f1554n;
        if ((atomicLongFieldUpdater.addAndGet(cVar, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(cVar) & 4611686018427387904L) != 0) {
            }
        }
    }

    public static boolean v(Object obj) {
        if (obj instanceof InterfaceC0023d) {
            E1.h.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return e.a((InterfaceC0023d) obj, u1.g.f4924a, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    @Override // M1.s
    public final void b(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        e(cancellationException, true);
    }

    public final boolean d(long j2) {
        return j2 < m.get(this) || j2 < f1553l.get(this) + ((long) this.f1560j);
    }

    public final boolean e(Throwable th, boolean z2) {
        c cVar;
        boolean z3;
        long j2;
        long j3;
        long j4;
        Object obj;
        long j5;
        long j6;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f1552k;
        if (!z2) {
            cVar = this;
            break;
        }
        do {
            j6 = atomicLongFieldUpdater.get(this);
            if (((int) (j6 >> 60)) != 0) {
                cVar = this;
                break;
            }
            k kVar = e.f1562a;
            cVar = this;
        } while (!atomicLongFieldUpdater.compareAndSet(cVar, j6, (j6 & 1152921504606846975L) + (((long) 1) << 60)));
        x xVar = e.f1579s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1558r;
            if (atomicReferenceFieldUpdater.compareAndSet(this, xVar, th)) {
                z3 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != xVar) {
                z3 = false;
                break;
            }
        }
        if (z2) {
            do {
                j5 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(cVar, j5, (((long) 3) << 60) + (j5 & 1152921504606846975L)));
        } else {
            do {
                j2 = atomicLongFieldUpdater.get(this);
                int i2 = (int) (j2 >> 60);
                if (i2 == 0) {
                    j3 = j2 & 1152921504606846975L;
                    j4 = 2;
                } else {
                    if (i2 != 1) {
                        break;
                    }
                    j3 = j2 & 1152921504606846975L;
                    j4 = 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(cVar, j2, (j4 << 60) + j3));
        }
        p();
        if (z3) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f1559s;
                obj = atomicReferenceFieldUpdater2.get(this);
                x xVar2 = obj == null ? e.f1577q : e.f1578r;
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, xVar2)) {
                        break loop3;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj);
            }
            if (obj != null) {
                E1.n.a(1, obj);
                ((D1.l) obj).b(k());
                return z3;
            }
        }
        return z3;
    }

    public final k f(long j2) {
        Object objE;
        long j3;
        Object obj = f1557q.get(this);
        k kVar = (k) f1555o.get(this);
        if (kVar.f1911c > ((k) obj).f1911c) {
            obj = kVar;
        }
        k kVar2 = (k) f1556p.get(this);
        if (kVar2.f1911c > ((k) obj).f1911c) {
            obj = kVar2;
        }
        P1.d dVar = (P1.d) obj;
        loop0: while (true) {
            dVar.getClass();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = P1.d.f1880a;
            Object obj2 = atomicReferenceFieldUpdater.get(dVar);
            x xVar = AbstractC0070a.f1873b;
            objE = null;
            if (obj2 == xVar) {
                break;
            }
            P1.d dVar2 = (P1.d) obj2;
            if (dVar2 == null) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(dVar, null, xVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(dVar) == null);
            } else {
                dVar = dVar2;
            }
        }
        k kVar3 = (k) dVar;
        if (q()) {
            k kVar4 = kVar3;
            loop2: while (true) {
                int i2 = e.f1563b - 1;
                while (true) {
                    if (-1 < i2) {
                        j3 = (kVar4.f1911c * ((long) e.f1563b)) + ((long) i2);
                        if (j3 >= f1553l.get(this)) {
                            while (true) {
                                Object objK = kVar4.k(i2);
                                if (objK != null && objK != e.f1566e) {
                                    if (objK != e.f1565d) {
                                        break;
                                    }
                                    break loop2;
                                }
                                if (kVar4.j(i2, objK, e.f1573l)) {
                                    kVar4.h();
                                    break;
                                }
                            }
                            i2--;
                        }
                    } else {
                        kVar4 = (k) ((P1.d) P1.d.f1881b.get(kVar4));
                        if (kVar4 == null) {
                        }
                    }
                    j3 = -1;
                    break;
                }
            }
            if (j3 != -1) {
                g(j3);
            }
        }
        loop5: for (k kVar5 = kVar3; kVar5 != null; kVar5 = (k) ((P1.d) P1.d.f1881b.get(kVar5))) {
            for (int i3 = e.f1563b - 1; -1 < i3; i3--) {
                if ((kVar5.f1911c * ((long) e.f1563b)) + ((long) i3) < j2) {
                    break loop5;
                }
                while (true) {
                    Object objK2 = kVar5.k(i3);
                    if (objK2 != null && objK2 != e.f1566e) {
                        if (!(objK2 instanceof u)) {
                            if (!(objK2 instanceof d0)) {
                                break;
                            }
                            if (kVar5.j(i3, objK2, e.f1573l)) {
                                objE = AbstractC0070a.e(objE, objK2);
                                kVar5.l(i3, true);
                                break;
                            }
                        } else {
                            if (kVar5.j(i3, objK2, e.f1573l)) {
                                objE = AbstractC0070a.e(objE, ((u) objK2).f1591a);
                                kVar5.l(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (kVar5.j(i3, objK2, e.f1573l)) {
                            kVar5.h();
                            break;
                        }
                    }
                }
            }
        }
        if (objE != null) {
            if (!(objE instanceof ArrayList)) {
                t((d0) objE, true);
                return kVar3;
            }
            ArrayList arrayList = (ArrayList) objE;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                t((d0) arrayList.get(size), true);
            }
        }
        return kVar3;
    }

    public final void g(long j2) {
        k kVar = (k) f1556p.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f1553l;
            long j3 = atomicLongFieldUpdater.get(this);
            if (j2 < Math.max(((long) this.f1560j) + j3, m.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j3, 1 + j3)) {
                long j4 = e.f1563b;
                long j5 = j3 / j4;
                int i2 = (int) (j3 % j4);
                if (kVar.f1911c != j5) {
                    k kVarJ = j(j5, kVar);
                    if (kVarJ != null) {
                        kVar = kVarJ;
                    }
                }
                k kVar2 = kVar;
                if (w(kVar2, i2, j3, null) != e.f1575o || j3 < m()) {
                    kVar2.a();
                }
                kVar = kVar2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:26:0x006e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:33:0x0078  */
    /* JADX WARN: Code duplicated, block: B:37:0x0087  */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:47:0x00af  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x007d A[SYNTHETIC] */
    @Override // M1.t
    public Object h(Object obj) {
        int iC;
        u1.g gVar;
        d0 d0Var;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f1552k;
        long j2 = atomicLongFieldUpdater.get(this);
        boolean z2 = false;
        long j3 = 1152921504606846975L;
        boolean z3 = o(j2, false) ? false : !d(j2 & 1152921504606846975L);
        i iVar = j.f1584a;
        if (z3) {
            return iVar;
        }
        Object obj2 = e.f1571j;
        k kVar = (k) f1555o.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j4 = andIncrement & j3;
            boolean zO = o(andIncrement, z2);
            int i2 = e.f1563b;
            long j5 = i2;
            long j6 = j4 / j5;
            int i3 = (int) (j4 % j5);
            if (kVar.f1911c == j6) {
                iC = c(this, kVar, i3, obj, j4, obj2, zO);
                gVar = u1.g.f4924a;
                if (iC != 0) {
                    kVar.a();
                    return gVar;
                }
                if (iC != 1) {
                    return gVar;
                }
                if (iC != 2) {
                    if (zO) {
                        kVar.h();
                        return new h(l());
                    }
                    if (obj2 instanceof d0) {
                        d0Var = (d0) obj2;
                    } else {
                        d0Var = null;
                    }
                    if (d0Var != null) {
                        d0Var.a(kVar, i3 + i2);
                    }
                    kVar.h();
                    return iVar;
                }
                if (iC != 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (iC != 4) {
                    if (j4 < f1553l.get(this)) {
                        kVar.a();
                    }
                    return new h(l());
                }
                if (iC == 5) {
                    kVar.a();
                }
                z2 = false;
            } else {
                k kVarA = a(this, j6, kVar);
                if (kVarA != null) {
                    kVar = kVarA;
                    iC = c(this, kVar, i3, obj, j4, obj2, zO);
                    gVar = u1.g.f4924a;
                    if (iC != 0) {
                        kVar.a();
                        return gVar;
                    }
                    if (iC != 1) {
                        return gVar;
                    }
                    if (iC != 2) {
                        if (zO) {
                            kVar.h();
                            return new h(l());
                        }
                        if (obj2 instanceof d0) {
                            d0Var = (d0) obj2;
                        } else {
                            d0Var = null;
                        }
                        if (d0Var != null) {
                            d0Var.a(kVar, i3 + i2);
                        }
                        kVar.h();
                        return iVar;
                    }
                    if (iC != 3) {
                        throw new IllegalStateException("unexpected");
                    }
                    if (iC != 4) {
                        if (j4 < f1553l.get(this)) {
                            kVar.a();
                        }
                        return new h(l());
                    }
                    if (iC == 5) {
                        kVar.a();
                    }
                    z2 = false;
                } else {
                    if (zO) {
                        return new h(l());
                    }
                    z2 = false;
                }
            }
            j3 = 1152921504606846975L;
        }
    }

    public final void i() {
        Object objA;
        if (r()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1557q;
        k kVar = (k) atomicReferenceFieldUpdater.get(this);
        while (true) {
            long andIncrement = m.getAndIncrement(this);
            long j2 = andIncrement / ((long) e.f1563b);
            if (m() <= andIncrement) {
                if (kVar.f1911c < j2 && kVar.b() != null) {
                    s(j2, kVar);
                }
                n(this);
                return;
            }
            if (kVar.f1911c != j2) {
                d dVar = d.f1561r;
                while (true) {
                    objA = AbstractC0070a.a(j2, kVar);
                    if (!AbstractC0070a.d(objA)) {
                        v vVarB = AbstractC0070a.b(objA);
                        while (true) {
                            v vVar = (v) atomicReferenceFieldUpdater.get(this);
                            if (vVar.f1911c >= vVarB.f1911c) {
                                break;
                            }
                            if (!vVarB.i()) {
                                break;
                            }
                            do {
                                if (atomicReferenceFieldUpdater.compareAndSet(this, vVar, vVarB)) {
                                    if (!vVar.e()) {
                                        break;
                                    }
                                    vVar.d();
                                    break;
                                }
                            } while (atomicReferenceFieldUpdater.get(this) == vVar);
                            if (vVarB.e()) {
                                vVarB.d();
                            }
                        }
                    } else {
                        break;
                    }
                }
                k kVar2 = null;
                if (AbstractC0070a.d(objA)) {
                    p();
                    s(j2, kVar);
                    n(this);
                } else {
                    k kVar3 = (k) AbstractC0070a.b(objA);
                    long j3 = kVar3.f1911c;
                    if (j3 > j2) {
                        long j4 = j3 * ((long) e.f1563b);
                        if (m.compareAndSet(this, 1 + andIncrement, j4)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = f1554n;
                            if ((atomicLongFieldUpdater.addAndGet(this, j4 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            n(this);
                        }
                    } else {
                        kVar2 = kVar3;
                    }
                }
                if (kVar2 == null) {
                    continue;
                } else {
                    kVar = kVar2;
                }
            }
            int i2 = (int) (andIncrement % ((long) e.f1563b));
            Object objK = kVar.k(i2);
            boolean z2 = objK instanceof d0;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f1553l;
            if (!z2 || andIncrement < atomicLongFieldUpdater2.get(this) || !kVar.j(i2, objK, e.f1568g)) {
                while (true) {
                    Object objK2 = kVar.k(i2);
                    if (objK2 instanceof d0) {
                        if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                            if (kVar.j(i2, objK2, new u((d0) objK2))) {
                                n(this);
                                return;
                            }
                        } else if (kVar.j(i2, objK2, e.f1568g)) {
                            if (!v(objK2)) {
                                kVar.n(i2, e.f1571j);
                                kVar.h();
                                break;
                            } else {
                                kVar.n(i2, e.f1565d);
                                n(this);
                                return;
                            }
                        }
                    } else {
                        if (objK2 == e.f1571j) {
                            break;
                        }
                        if (objK2 == null) {
                            if (kVar.j(i2, objK2, e.f1566e)) {
                                n(this);
                                return;
                            }
                        } else if (objK2 == e.f1565d || objK2 == e.f1569h || objK2 == e.f1570i || objK2 == e.f1572k || objK2 == e.f1573l) {
                            n(this);
                            return;
                        } else if (objK2 != e.f1567f) {
                            throw new IllegalStateException(("Unexpected cell state: " + objK2).toString());
                        }
                    }
                }
                n(this);
            } else if (v(objK)) {
                kVar.n(i2, e.f1565d);
                n(this);
                return;
            } else {
                kVar.n(i2, e.f1571j);
                kVar.h();
                n(this);
            }
        }
    }

    public final k j(long j2, k kVar) {
        Object objA;
        long j3;
        k kVar2 = e.f1562a;
        d dVar = d.f1561r;
        loop0: while (true) {
            objA = AbstractC0070a.a(j2, kVar);
            if (!AbstractC0070a.d(objA)) {
                v vVarB = AbstractC0070a.b(objA);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1556p;
                    v vVar = (v) atomicReferenceFieldUpdater.get(this);
                    if (vVar.f1911c >= vVarB.f1911c) {
                        break loop0;
                    }
                    if (!vVarB.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, vVar, vVarB)) {
                            if (!vVar.e()) {
                                break loop0;
                            }
                            vVar.d();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == vVar);
                    if (vVarB.e()) {
                        vVarB.d();
                    }
                }
            } else {
                break;
            }
        }
        if (AbstractC0070a.d(objA)) {
            p();
            if (kVar.f1911c * ((long) e.f1563b) < m()) {
                kVar.a();
                return null;
            }
        } else {
            k kVar3 = (k) AbstractC0070a.b(objA);
            long j4 = kVar3.f1911c;
            if (!r() && j2 <= m.get(this) / ((long) e.f1563b)) {
                loop3: while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f1557q;
                    v vVar2 = (v) atomicReferenceFieldUpdater2.get(this);
                    if (vVar2.f1911c >= j4 || !kVar3.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater2.compareAndSet(this, vVar2, kVar3)) {
                            if (!vVar2.e()) {
                                break loop3;
                            }
                            vVar2.d();
                            break loop3;
                        }
                    } while (atomicReferenceFieldUpdater2.get(this) == vVar2);
                    if (kVar3.e()) {
                        kVar3.d();
                    }
                }
            }
            if (j4 <= j2) {
                return kVar3;
            }
            long j5 = j4 * ((long) e.f1563b);
            do {
                j3 = f1553l.get(this);
                if (j3 >= j5) {
                    break;
                }
            } while (!f1553l.compareAndSet(this, j3, j5));
            if (j4 * ((long) e.f1563b) < m()) {
                kVar3.a();
            }
        }
        return null;
    }

    public final Throwable k() {
        return (Throwable) f1558r.get(this);
    }

    public final Throwable l() {
        Throwable thK = k();
        return thK == null ? new m("Channel was closed") : thK;
    }

    public final long m() {
        return f1552k.get(this) & 1152921504606846975L;
    }

    public final boolean o(long j2, boolean z2) {
        int i2 = (int) (j2 >> 60);
        if (i2 != 0 && i2 != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f1553l;
            if (i2 == 2) {
                f(1152921504606846975L & j2);
                if (z2) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1556p;
                        k kVarJ = (k) atomicReferenceFieldUpdater.get(this);
                        long j3 = atomicLongFieldUpdater.get(this);
                        if (m() <= j3) {
                            break;
                        }
                        long j4 = e.f1563b;
                        long j5 = j3 / j4;
                        if (kVarJ.f1911c != j5 && (kVarJ = j(j5, kVarJ)) == null) {
                            if (((k) atomicReferenceFieldUpdater.get(this)).f1911c < j5) {
                                break;
                            }
                        } else {
                            kVarJ.a();
                            int i3 = (int) (j3 % j4);
                            while (true) {
                                Object objK = kVarJ.k(i3);
                                if (objK != null && objK != e.f1566e) {
                                    if (objK != e.f1565d && (objK == e.f1571j || objK == e.f1573l || objK == e.f1570i || objK == e.f1569h || (objK != e.f1568g && (objK == e.f1567f || j3 != atomicLongFieldUpdater.get(this))))) {
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                    }
                                } else if (kVarJ.j(i3, objK, e.f1569h)) {
                                    i();
                                    break;
                                }
                            }
                            f1553l.compareAndSet(this, j3, j3 + 1);
                        }
                    }
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException(z.h("unexpected close status: ", i2).toString());
                }
                k kVarF = f(1152921504606846975L & j2);
                Object objE = null;
                loop0: do {
                    for (int i4 = e.f1563b - 1; -1 < i4; i4--) {
                        long j6 = (kVarF.f1911c * ((long) e.f1563b)) + ((long) i4);
                        while (true) {
                            Object objK2 = kVarF.k(i4);
                            if (objK2 == e.f1570i) {
                                break loop0;
                            }
                            if (objK2 != e.f1565d) {
                                if (objK2 != e.f1566e && objK2 != null) {
                                    if (!(objK2 instanceof d0) && !(objK2 instanceof u)) {
                                        x xVar = e.f1568g;
                                        if (objK2 == xVar || objK2 == e.f1567f) {
                                            break loop0;
                                        }
                                        if (objK2 != xVar) {
                                            break;
                                        }
                                    } else {
                                        if (j6 < atomicLongFieldUpdater.get(this)) {
                                            break loop0;
                                        }
                                        d0 d0Var = objK2 instanceof u ? ((u) objK2).f1591a : (d0) objK2;
                                        if (kVarF.j(i4, objK2, e.f1573l)) {
                                            objE = AbstractC0070a.e(objE, d0Var);
                                            kVarF.m(i4, null);
                                            kVarF.h();
                                            break;
                                        }
                                    }
                                } else {
                                    if (kVarF.j(i4, objK2, e.f1573l)) {
                                        kVarF.h();
                                        break;
                                    }
                                }
                            } else {
                                if (j6 < atomicLongFieldUpdater.get(this)) {
                                    break loop0;
                                }
                                if (kVarF.j(i4, objK2, e.f1573l)) {
                                    kVarF.m(i4, null);
                                    kVarF.h();
                                    break;
                                }
                            }
                        }
                    }
                    kVarF = (k) ((P1.d) P1.d.f1881b.get(kVarF));
                } while (kVarF != null);
                if (objE != null) {
                    if (objE instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) objE;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            t((d0) arrayList.get(size), false);
                        }
                    } else {
                        t((d0) objE, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean p() {
        return o(f1552k.get(this), false);
    }

    public boolean q() {
        return false;
    }

    public final boolean r() {
        long j2 = m.get(this);
        return j2 == 0 || j2 == Long.MAX_VALUE;
    }

    public final void s(long j2, k kVar) {
        k kVar2;
        k kVar3;
        while (kVar.f1911c < j2 && (kVar3 = (k) kVar.b()) != null) {
            kVar = kVar3;
        }
        while (true) {
            if (!kVar.c() || (kVar2 = (k) kVar.b()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1557q;
                    v vVar = (v) atomicReferenceFieldUpdater.get(this);
                    if (vVar.f1911c >= kVar.f1911c) {
                        return;
                    }
                    if (!kVar.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, vVar, kVar)) {
                            if (vVar.e()) {
                                vVar.d();
                                return;
                            }
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == vVar);
                    if (kVar.e()) {
                        kVar.d();
                    }
                }
            } else {
                kVar = kVar2;
            }
        }
    }

    public final void t(d0 d0Var, boolean z2) {
        Throwable thL;
        if (d0Var instanceof InterfaceC0023d) {
            w1.d dVar = (w1.d) d0Var;
            if (z2) {
                thL = k();
                if (thL == null) {
                    thL = new l("Channel was closed");
                }
            } else {
                thL = l();
            }
            dVar.resumeWith(p012e1.d.k(thL));
            return;
        }
        if (!(d0Var instanceof a)) {
            throw new IllegalStateException(("Unexpected waiter: " + d0Var).toString());
        }
        a aVar = (a) d0Var;
        C0024e c0024e = aVar.f1550k;
        E1.h.b(c0024e);
        aVar.f1550k = null;
        aVar.f1549j = e.f1573l;
        Throwable thK = aVar.f1551l.k();
        if (thK == null) {
            c0024e.resumeWith(Boolean.FALSE);
        } else {
            c0024e.resumeWith(p012e1.d.k(thK));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        int i2 = (int) (f1552k.get(this) >> 60);
        if (i2 == 2) {
            sb.append("closed,");
        } else if (i2 == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.f1560j + ',');
        sb.append("data=[");
        int i3 = 0;
        boolean z2 = true;
        List listP = v1.f.P(f1556p.get(this), f1555o.get(this), f1557q.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listP) {
            if (((k) obj) != e.f1562a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j2 = ((k) next).f1911c;
            do {
                Object next2 = it.next();
                long j3 = ((k) next2).f1911c;
                if (j2 > j3) {
                    next = next2;
                    j2 = j3;
                }
            } while (it.hasNext());
        }
        k kVar = (k) next;
        long j4 = f1553l.get(this);
        long jM = m();
        loop2: while (true) {
            int i4 = e.f1563b;
            int i5 = i3;
            while (i5 < i4) {
                long j5 = (kVar.f1911c * ((long) e.f1563b)) + ((long) i5);
                if (j5 >= jM && j5 >= j4) {
                    break loop2;
                }
                Object objK = kVar.k(i5);
                boolean z3 = z2;
                Object obj2 = kVar.f1586f.get(i5 * 2);
                if (objK instanceof InterfaceC0023d) {
                    string = (j5 >= j4 || j5 < jM) ? (j5 >= jM || j5 < j4) ? "cont" : "send" : "receive";
                } else if (objK instanceof u) {
                    string = "EB(" + objK + ')';
                } else if (E1.h.a(objK, e.f1567f) ? z3 : E1.h.a(objK, e.f1568g)) {
                    string = "resuming_sender";
                } else {
                    if (!(objK == null ? z3 : objK.equals(e.f1566e) ? z3 : E1.h.a(objK, e.f1570i) ? z3 : E1.h.a(objK, e.f1569h) ? z3 : E1.h.a(objK, e.f1572k) ? z3 : E1.h.a(objK, e.f1571j) ? z3 : E1.h.a(objK, e.f1573l))) {
                        string = objK.toString();
                    }
                    i5++;
                    z2 = z3;
                }
                if (obj2 != null) {
                    sb.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb.append(string + ',');
                }
                i5++;
                z2 = z3;
            }
            boolean z4 = z2;
            kVar = (k) kVar.b();
            if (kVar == null) {
                break;
            }
            z2 = z4;
            i3 = 0;
        }
        if (sb.length() == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (sb.charAt(sb.length() - 1) == ',') {
            E1.h.d(sb.deleteCharAt(sb.length() - 1), "this.deleteCharAt(index)");
        }
        sb.append("]");
        return sb.toString();
    }

    public final boolean u(Object obj, Object obj2) {
        if (!(obj instanceof a)) {
            if (obj instanceof InterfaceC0023d) {
                E1.h.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
                return e.a((InterfaceC0023d) obj, obj2, null);
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        E1.h.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
        a aVar = (a) obj;
        C0024e c0024e = aVar.f1550k;
        E1.h.b(c0024e);
        aVar.f1550k = null;
        aVar.f1549j = obj2;
        return e.a(c0024e, Boolean.TRUE, null);
    }

    public final Object w(k kVar, int i2, long j2, a aVar) {
        AtomicReferenceArray atomicReferenceArray = kVar.f1586f;
        Object objK = kVar.k(i2);
        AtomicLongFieldUpdater atomicLongFieldUpdater = f1552k;
        if (objK == null) {
            if (j2 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (aVar == null) {
                    return e.f1574n;
                }
                if (kVar.j(i2, objK, aVar)) {
                    i();
                    return e.m;
                }
            }
        } else if (objK == e.f1565d && kVar.j(i2, objK, e.f1570i)) {
            i();
            Object obj = atomicReferenceArray.get(i2 * 2);
            kVar.m(i2, null);
            return obj;
        }
        while (true) {
            Object objK2 = kVar.k(i2);
            if (objK2 == null || objK2 == e.f1566e) {
                if (j2 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (kVar.j(i2, objK2, e.f1569h)) {
                        i();
                        return e.f1575o;
                    }
                } else {
                    if (aVar == null) {
                        return e.f1574n;
                    }
                    if (kVar.j(i2, objK2, aVar)) {
                        i();
                        return e.m;
                    }
                }
            } else if (objK2 != e.f1565d) {
                x xVar = e.f1571j;
                if (objK2 == xVar) {
                    return e.f1575o;
                }
                if (objK2 == e.f1569h) {
                    return e.f1575o;
                }
                if (objK2 == e.f1573l) {
                    i();
                    return e.f1575o;
                }
                if (objK2 != e.f1568g && kVar.j(i2, objK2, e.f1567f)) {
                    boolean z2 = objK2 instanceof u;
                    if (z2) {
                        objK2 = ((u) objK2).f1591a;
                    }
                    if (v(objK2)) {
                        kVar.n(i2, e.f1570i);
                        i();
                        Object obj2 = atomicReferenceArray.get(i2 * 2);
                        kVar.m(i2, null);
                        return obj2;
                    }
                    kVar.n(i2, xVar);
                    kVar.h();
                    if (z2) {
                        i();
                    }
                    return e.f1575o;
                }
            } else if (kVar.j(i2, objK2, e.f1570i)) {
                i();
                Object obj3 = atomicReferenceArray.get(i2 * 2);
                kVar.m(i2, null);
                return obj3;
            }
        }
    }

    public final int x(k kVar, int i2, Object obj, long j2, Object obj2, boolean z2) {
        while (true) {
            Object objK = kVar.k(i2);
            if (objK == null) {
                if (!d(j2) || z2) {
                    if (z2) {
                        if (kVar.j(i2, null, e.f1571j)) {
                            kVar.h();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (kVar.j(i2, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (kVar.j(i2, null, e.f1565d)) {
                    break;
                }
            } else {
                if (objK != e.f1566e) {
                    x xVar = e.f1572k;
                    if (objK == xVar) {
                        kVar.m(i2, null);
                        return 5;
                    }
                    if (objK == e.f1569h) {
                        kVar.m(i2, null);
                        return 5;
                    }
                    if (objK == e.f1573l) {
                        kVar.m(i2, null);
                        p();
                        return 4;
                    }
                    kVar.m(i2, null);
                    if (objK instanceof u) {
                        objK = ((u) objK).f1591a;
                    }
                    if (u(objK, obj)) {
                        kVar.n(i2, e.f1570i);
                        return 0;
                    }
                    if (kVar.f1586f.getAndSet((i2 * 2) + 1, xVar) != xVar) {
                        kVar.l(i2, true);
                    }
                    return 5;
                }
                if (kVar.j(i2, objK, e.f1565d)) {
                    break;
                }
            }
        }
        return 1;
    }
}
