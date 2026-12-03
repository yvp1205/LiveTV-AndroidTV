package K1;

import P1.AbstractC0070a;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: K1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0024e extends AbstractC0042x implements InterfaceC0023d, y1.c, d0 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f1144o = AtomicIntegerFieldUpdater.newUpdater(C0024e.class, "_decisionAndIndex");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1145p = AtomicReferenceFieldUpdater.newUpdater(C0024e.class, Object.class, "_state");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1146q = AtomicReferenceFieldUpdater.newUpdater(C0024e.class, Object.class, "_parentHandle");
    private volatile int _decisionAndIndex;
    private volatile Object _parentHandle;
    private volatile Object _state;
    public final w1.d m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final w1.i f1147n;

    public C0024e(w1.d dVar, int i2) {
        super(i2);
        this.m = dVar;
        this.f1147n = dVar.getContext();
        this._decisionAndIndex = 536870911;
        this._state = C0021b.f1140a;
    }

    public static void r(M1.k kVar, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + kVar + ", already has " + obj).toString());
    }

    @Override // K1.d0
    public final void a(M1.k kVar, int i2) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = f1144o;
            i3 = atomicIntegerFieldUpdater.get(this);
            if ((i3 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, ((i3 >> 29) << 29) + i2));
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1145p;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C0021b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, kVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            if (obj instanceof P1.v) {
                r(kVar, obj);
                throw null;
            }
            if (!(obj instanceof C0030k)) {
                if (obj instanceof C0029j) {
                    ((C0029j) obj).getClass();
                    return;
                }
                return;
            }
            C0030k c0030k = (C0030k) obj;
            c0030k.getClass();
            if (!C0030k.f1155b.compareAndSet(c0030k, 0, 1)) {
                r(kVar, obj);
                throw null;
            }
            if (obj instanceof C0025f) {
                if (obj == null) {
                    c0030k = null;
                }
                j(kVar, c0030k != null ? c0030k.f1156a : null);
                return;
            }
            return;
        }
    }

    @Override // K1.AbstractC0042x
    public final void b(Object obj, CancellationException cancellationException) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1145p;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof W) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof C0030k) {
                return;
            }
            if (!(obj2 instanceof C0029j)) {
                C0029j c0029j = new C0029j(obj2, (D1.l) null, cancellationException, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c0029j)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    }
                }
                return;
            }
            C0029j c0029j2 = (C0029j) obj2;
            if (c0029j2.f1154d != null) {
                throw new IllegalStateException("Must be called at most once");
            }
            Object obj3 = c0029j2.f1151a;
            if ((15 & 2) != 0) {
                c0029j2.getClass();
            }
            D1.l lVar = c0029j2.f1152b;
            Object obj4 = c0029j2.f1153c;
            Throwable th = (15 & 16) != 0 ? c0029j2.f1154d : cancellationException;
            c0029j2.getClass();
            C0029j c0029j3 = new C0029j(obj3, lVar, obj4, th);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, c0029j3)) {
                    D1.l lVar2 = c0029j2.f1152b;
                    if (lVar2 != null) {
                        i(lVar2, cancellationException);
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // K1.AbstractC0042x
    public final w1.d c() {
        return this.m;
    }

    @Override // K1.AbstractC0042x
    public final Throwable d(Object obj) {
        Throwable thD = super.d(obj);
        if (thD != null) {
            return thD;
        }
        return null;
    }

    @Override // K1.AbstractC0042x
    public final Object e(Object obj) {
        return obj instanceof C0029j ? ((C0029j) obj).f1151a : obj;
    }

    @Override // y1.c
    public final y1.c f() {
        w1.d dVar = this.m;
        if (dVar instanceof y1.c) {
            return (y1.c) dVar;
        }
        return null;
    }

    @Override // w1.d
    public final w1.i getContext() {
        return this.f1147n;
    }

    @Override // K1.AbstractC0042x
    public final Object h() {
        return f1145p.get(this);
    }

    public final void i(D1.l lVar, Throwable th) {
        try {
            lVar.b(th);
        } catch (Throwable th2) {
            AbstractC0038t.c(this.f1147n, new D0.c("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void j(P1.v vVar, Throwable th) {
        w1.i iVar = this.f1147n;
        int i2 = f1144o.get(this) & 536870911;
        if (i2 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            vVar.g(i2, iVar);
        } catch (Throwable th2) {
            AbstractC0038t.c(iVar, new D0.c("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1145p;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof W)) {
                return;
            }
            C0025f c0025f = new C0025f(this, th, obj instanceof P1.v);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, c0025f)) {
                    if (((W) obj) instanceof P1.v) {
                        j((P1.v) obj, th);
                    }
                    if (!q()) {
                        l();
                    }
                    m(this.f1177l);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    public final void l() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1146q;
        InterfaceC0044z interfaceC0044z = (InterfaceC0044z) atomicReferenceFieldUpdater.get(this);
        if (interfaceC0044z == null) {
            return;
        }
        interfaceC0044z.d();
        atomicReferenceFieldUpdater.set(this, V.f1137j);
    }

    public final void m(int i2) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = f1144o;
            i3 = atomicIntegerFieldUpdater.get(this);
            int i4 = i3 >> 29;
            if (i4 != 0) {
                if (i4 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                boolean z2 = i2 == 4;
                w1.d dVar = this.m;
                if (!z2 && (dVar instanceof P1.h)) {
                    boolean z3 = i2 == 1 || i2 == 2;
                    int i5 = this.f1177l;
                    if (z3 == (i5 == 1 || i5 == 2)) {
                        AbstractC0035p abstractC0035p = ((P1.h) dVar).m;
                        w1.i iVar = ((P1.h) dVar).f1886n.f5832k;
                        E1.h.b(iVar);
                        if (abstractC0035p.g()) {
                            abstractC0035p.f(iVar, this);
                            return;
                        }
                        D dA = a0.a();
                        if (dA.f1115l >= 4294967296L) {
                            v1.c cVar = dA.f1116n;
                            if (cVar == null) {
                                cVar = new v1.c();
                                dA.f1116n = cVar;
                            }
                            cVar.addLast(this);
                            return;
                        }
                        dA.k(true);
                        try {
                            AbstractC0038t.f(this, dVar, true);
                            do {
                            } while (dA.l());
                        } catch (Throwable th) {
                            try {
                                g(th, null);
                            } finally {
                                dA.h();
                            }
                        }
                        return;
                    }
                }
                AbstractC0038t.f(this, dVar, z2);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, 1073741824 + (536870911 & i3)));
    }

    public final Object n() throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        K k2;
        boolean zQ = q();
        do {
            atomicIntegerFieldUpdater = f1144o;
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (zQ) {
                    s();
                }
                Object obj = f1145p.get(this);
                if (obj instanceof C0030k) {
                    throw ((C0030k) obj).f1156a;
                }
                int i4 = this.f1177l;
                if ((i4 != 1 && i4 != 2) || (k2 = (K) this.f1147n.d(C0036q.f1164k)) == null || k2.a()) {
                    return e(obj);
                }
                CancellationException cancellationExceptionT = ((T) k2).t();
                b(obj, cancellationExceptionT);
                throw cancellationExceptionT;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 536870912 + (536870911 & i2)));
        if (((InterfaceC0044z) f1146q.get(this)) == null) {
            p();
        }
        if (zQ) {
            s();
        }
        return x1.a.f5656j;
    }

    public final void o() {
        InterfaceC0044z interfaceC0044zP = p();
        if (interfaceC0044zP == null || (f1145p.get(this) instanceof W)) {
            return;
        }
        interfaceC0044zP.d();
        f1146q.set(this, V.f1137j);
    }

    public final InterfaceC0044z p() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        K k2 = (K) this.f1147n.d(C0036q.f1164k);
        if (k2 == null) {
            return null;
        }
        InterfaceC0044z interfaceC0044zD = AbstractC0038t.d(k2, new C0026g(this), 2);
        do {
            atomicReferenceFieldUpdater = f1146q;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, interfaceC0044zD)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return interfaceC0044zD;
    }

    public final boolean q() {
        if (this.f1177l != 2) {
            return false;
        }
        w1.d dVar = this.m;
        E1.h.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return P1.h.f1885q.get((P1.h) dVar) != null;
    }

    @Override // w1.d
    public final void resumeWith(Object obj) {
        Throwable thA = u1.d.a(obj);
        if (thA != null) {
            obj = new C0030k(thA, false);
        }
        t(obj, this.f1177l, null);
    }

    public final void s() {
        w1.d dVar = this.m;
        Throwable th = null;
        P1.h hVar = dVar instanceof P1.h ? (P1.h) dVar : null;
        if (hVar != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = P1.h.f1885q;
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(hVar);
                P1.x xVar = AbstractC0070a.f1875d;
                if (obj != xVar) {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(hVar, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(hVar) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th = (Throwable) obj;
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(hVar, xVar, this)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(hVar) == xVar);
            }
            if (th == null) {
                return;
            }
            l();
            k(th);
        }
    }

    public final void t(Object obj, int i2, D1.l lVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1145p;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof W)) {
                if (obj2 instanceof C0025f) {
                    C0025f c0025f = (C0025f) obj2;
                    c0025f.getClass();
                    if (C0025f.f1148c.compareAndSet(c0025f, 0, 1)) {
                        if (lVar != null) {
                            i(lVar, c0025f.f1156a);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
            Object c0029j = (!(obj instanceof C0030k) && (i2 == 1 || i2 == 2) && lVar != null) ? new C0029j(obj, lVar, (CancellationException) null, 16) : obj;
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, c0029j)) {
                    if (!q()) {
                        l();
                    }
                    m(i2);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("CancellableContinuation(");
        sb.append(AbstractC0038t.g(this.m));
        sb.append("){");
        Object obj = f1145p.get(this);
        if (obj instanceof W) {
            str = "Active";
        } else {
            str = obj instanceof C0025f ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(AbstractC0038t.a(this));
        return sb.toString();
    }
}
