package K1;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class T implements K, X {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1135j = AtomicReferenceFieldUpdater.newUpdater(T.class, Object.class, "_state");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1136k = AtomicReferenceFieldUpdater.newUpdater(T.class, Object.class, "_parentHandle");
    private volatile Object _parentHandle;
    private volatile Object _state;

    public T(boolean z2) {
        this._state = z2 ? AbstractC0038t.f1173i : AbstractC0038t.f1172h;
    }

    public static C0028i B(P1.l lVar) {
        while (lVar.m()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = P1.l.f1897k;
            P1.l lVarI = lVar.i();
            if (lVarI == null) {
                Object obj = atomicReferenceFieldUpdater.get(lVar);
                while (true) {
                    lVar = (P1.l) obj;
                    if (!lVar.m()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(lVar);
                }
            } else {
                lVar = lVarI;
            }
        }
        while (true) {
            lVar = lVar.l();
            if (!lVar.m()) {
                if (lVar instanceof C0028i) {
                    return (C0028i) lVar;
                }
                if (lVar instanceof U) {
                    return null;
                }
            }
        }
    }

    public static String G(Object obj) {
        if (!(obj instanceof Q)) {
            if (obj instanceof H) {
                return ((H) obj).a() ? "Active" : "New";
            }
            return obj instanceof C0030k ? "Cancelled" : "Completed";
        }
        Q q2 = (Q) obj;
        if (q2.d()) {
            return "Cancelling";
        }
        return q2.e() ? "Completing" : "Active";
    }

    public final Object A(Object obj) throws IllegalAccessException, InvocationTargetException {
        Object objH;
        do {
            objH = H(w(), obj);
            if (objH == AbstractC0038t.f1167c) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                C0030k c0030k = obj instanceof C0030k ? (C0030k) obj : null;
                throw new IllegalStateException(str, c0030k != null ? c0030k.f1156a : null);
            }
        } while (objH == AbstractC0038t.f1169e);
        return objH;
    }

    public final void C(U u2, Throwable th) throws IllegalAccessException, InvocationTargetException {
        Object objK = u2.k();
        E1.h.c(objK, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        D0.c cVar = null;
        for (P1.l lVarL = (P1.l) objK; !lVarL.equals(u2); lVarL = lVarL.l()) {
            if (lVarL instanceof M) {
                O o2 = (O) lVarL;
                try {
                    o2.o(th);
                } catch (Throwable th2) {
                    if (cVar != null) {
                        p012e1.d.b(cVar, th2);
                    } else {
                        cVar = new D0.c("Exception in completion handler " + o2 + " for " + this, th2);
                    }
                }
            }
        }
        if (cVar != null) {
            y(cVar);
        }
        o(th);
    }

    public final void F(O o2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        U u2 = new U();
        o2.getClass();
        P1.l.f1897k.lazySet(u2, o2);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = P1.l.f1896j;
        atomicReferenceFieldUpdater2.lazySet(u2, o2);
        loop0: while (o2.k() == o2) {
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(o2, o2, u2)) {
                    u2.j(o2);
                    break loop0;
                }
            } while (atomicReferenceFieldUpdater2.get(o2) == o2);
        }
        P1.l lVarL = o2.l();
        do {
            atomicReferenceFieldUpdater = f1135j;
            if (atomicReferenceFieldUpdater.compareAndSet(this, o2, lVarL)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == o2);
    }

    public final Object H(Object obj, Object obj2) throws IllegalAccessException, InvocationTargetException {
        if (!(obj instanceof H)) {
            return AbstractC0038t.f1167c;
        }
        if (((obj instanceof A) || (obj instanceof O)) && !(obj instanceof C0028i) && !(obj2 instanceof C0030k)) {
            H h2 = (H) obj;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1135j;
            Object i2 = obj2 instanceof H ? new I((H) obj2) : obj2;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, h2, i2)) {
                if (atomicReferenceFieldUpdater.get(this) != h2) {
                    return AbstractC0038t.f1169e;
                }
            }
            D(obj2);
            q(h2, obj2);
            return obj2;
        }
        H h3 = (H) obj;
        U uV = v(h3);
        if (uV == null) {
            return AbstractC0038t.f1169e;
        }
        C0028i c0028iB = null;
        Q q2 = h3 instanceof Q ? (Q) h3 : null;
        if (q2 == null) {
            q2 = new Q(uV, null);
        }
        synchronized (q2) {
            if (q2.e()) {
                return AbstractC0038t.f1167c;
            }
            Q.f1128k.set(q2, 1);
            if (q2 != h3) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f1135j;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, h3, q2)) {
                    if (atomicReferenceFieldUpdater2.get(this) != h3) {
                        return AbstractC0038t.f1169e;
                    }
                }
            }
            boolean zD = q2.d();
            C0030k c0030k = obj2 instanceof C0030k ? (C0030k) obj2 : null;
            if (c0030k != null) {
                q2.b(c0030k.f1156a);
            }
            Throwable thC = q2.c();
            if (zD) {
                thC = null;
            }
            if (thC != null) {
                C(uV, thC);
            }
            C0028i c0028i = h3 instanceof C0028i ? (C0028i) h3 : null;
            if (c0028i == null) {
                U uH = h3.h();
                if (uH != null) {
                    c0028iB = B(uH);
                }
            } else {
                c0028iB = c0028i;
            }
            if (c0028iB != null) {
                while (AbstractC0038t.d(c0028iB.f1150n, new P(this, q2, c0028iB, obj2), 1) == V.f1137j) {
                    c0028iB = B(c0028iB);
                    if (c0028iB == null) {
                    }
                }
                return AbstractC0038t.f1168d;
            }
            return s(q2, obj2);
        }
    }

    @Override // K1.K
    public boolean a() {
        Object objW = w();
        return (objW instanceof H) && ((H) objW).a();
    }

    @Override // K1.K
    public void b(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new L(p(), null, this);
        }
        n(cancellationException);
    }

    @Override // w1.i
    public final Object c(Object obj, D1.p pVar) {
        return pVar.g(obj, this);
    }

    @Override // w1.i
    public final w1.g d(w1.h hVar) {
        E1.h.e(hVar, "key");
        if (E1.h.a(C0036q.f1164k, hVar)) {
            return this;
        }
        return null;
    }

    @Override // w1.i
    public final w1.i e(w1.h hVar) {
        return p012e1.d.s(this, hVar);
    }

    @Override // w1.g
    public final w1.h getKey() {
        return C0036q.f1164k;
    }

    @Override // w1.i
    public final w1.i i(w1.i iVar) {
        return p012e1.d.u(this, iVar);
    }

    public final boolean j(H h2, U u2, O o2) {
        char c2;
        S s2 = new S(o2, this, h2);
        do {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = P1.l.f1897k;
            P1.l lVarI = u2.i();
            if (lVarI == null) {
                Object obj = atomicReferenceFieldUpdater.get(u2);
                while (true) {
                    lVarI = (P1.l) obj;
                    if (!lVarI.m()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(lVarI);
                }
            }
            P1.l.f1897k.lazySet(o2, lVarI);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = P1.l.f1896j;
            atomicReferenceFieldUpdater2.lazySet(o2, u2);
            s2.f1132c = u2;
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(lVarI, u2, s2)) {
                    if (s2.a(lVarI) != null) {
                        c2 = 2;
                        break;
                    }
                    c2 = 1;
                    break;
                }
                if (atomicReferenceFieldUpdater2.get(lVarI) != u2) {
                    c2 = 0;
                    break;
                }
            }
            if (c2 == 1) {
                return true;
            }
        } while (c2 != 2);
        return false;
    }

    public void l(Object obj) {
        k(obj);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0038 A[PHI: r0
  0x0038: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v12 java.lang.Object) binds: [B:3:0x0006, B:16:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x005c A[Catch: all -> 0x0062, TRY_LEAVE, TryCatch #0 {, blocks: (B:24:0x0047, B:29:0x005c, B:34:0x0064, B:36:0x006d, B:37:0x0071), top: B:81:0x0047 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0064 A[Catch: all -> 0x0062, TRY_ENTER, TryCatch #0 {, blocks: (B:24:0x0047, B:29:0x005c, B:34:0x0064, B:36:0x006d, B:37:0x0071), top: B:81:0x0047 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x006d A[Catch: all -> 0x0062, TryCatch #0 {, blocks: (B:24:0x0047, B:29:0x005c, B:34:0x0064, B:36:0x006d, B:37:0x0071), top: B:81:0x0047 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0080  */
    /* JADX WARN: Code duplicated, block: B:42:0x0084  */
    /* JADX WARN: Code duplicated, block: B:46:0x0090  */
    /* JADX WARN: Code duplicated, block: B:48:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0096  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:78:0x0102 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x0103  */
    /* JADX WARN: Code duplicated, block: B:81:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x003e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x003e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x003e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:? A[LOOP:2: B:56:0x00b1->B:98:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x003c, please report this as an issue */
    public final boolean m(Object obj) {
        Throwable thR;
        Object objW;
        Q q2;
        boolean z2;
        Throwable thC;
        P1.x xVar;
        H h2;
        U uV;
        Q q3;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object objH;
        Object objH2 = AbstractC0038t.f1167c;
        if (this instanceof N) {
            do {
                Object objW2 = w();
                if (!(objW2 instanceof H) || ((objW2 instanceof Q) && ((Q) objW2).e())) {
                    objH2 = AbstractC0038t.f1167c;
                    break;
                }
                objH2 = H(objW2, new C0030k(r(obj), false));
            } while (objH2 == AbstractC0038t.f1169e);
            if (objH2 != AbstractC0038t.f1168d) {
                if (objH2 == AbstractC0038t.f1167c) {
                    thR = null;
                    loop1: while (true) {
                        objW = w();
                        if (objW instanceof Q) {
                            synchronized (objW) {
                                q2 = (Q) objW;
                                q2.getClass();
                                if (Q.m.get(q2) == AbstractC0038t.f1171g) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    xVar = AbstractC0038t.f1170f;
                                } else {
                                    boolean zD = ((Q) objW).d();
                                    if (thR == null) {
                                        thR = r(obj);
                                    }
                                    ((Q) objW).b(thR);
                                    thC = zD ? null : ((Q) objW).c();
                                    if (thC != null) {
                                        C(((Q) objW).f1130j, thC);
                                    }
                                    xVar = AbstractC0038t.f1167c;
                                }
                            }
                        } else if (objW instanceof H) {
                            if (thR == null) {
                                thR = r(obj);
                            }
                            h2 = (H) objW;
                            if (h2.a()) {
                                uV = v(h2);
                                if (uV == null) {
                                    continue;
                                } else {
                                    q3 = new Q(uV, thR);
                                    atomicReferenceFieldUpdater = f1135j;
                                    while (true) {
                                        if (atomicReferenceFieldUpdater.compareAndSet(this, h2, q3)) {
                                            C(uV, thR);
                                            xVar = AbstractC0038t.f1167c;
                                        } else if (atomicReferenceFieldUpdater.get(this) != h2) {
                                        }
                                    }
                                }
                            } else {
                                objH = H(objW, new C0030k(thR, false));
                                if (objH != AbstractC0038t.f1167c) {
                                    throw new IllegalStateException(("Cannot happen in " + objW).toString());
                                }
                                if (objH != AbstractC0038t.f1169e) {
                                    objH2 = objH;
                                    break;
                                }
                            }
                        } else {
                            xVar = AbstractC0038t.f1170f;
                        }
                        objH2 = xVar;
                        break;
                    }
                }
                if (objH2 != AbstractC0038t.f1167c && objH2 != AbstractC0038t.f1168d) {
                    if (objH2 == AbstractC0038t.f1170f) {
                        return false;
                    }
                    k(objH2);
                    return true;
                }
            }
        } else {
            if (objH2 == AbstractC0038t.f1167c) {
                thR = null;
                loop1: while (true) {
                    objW = w();
                    if (objW instanceof Q) {
                        synchronized (objW) {
                            q2 = (Q) objW;
                            q2.getClass();
                            if (Q.m.get(q2) == AbstractC0038t.f1171g) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                xVar = AbstractC0038t.f1170f;
                            } else {
                                boolean zD2 = ((Q) objW).d();
                                if (thR == null) {
                                    thR = r(obj);
                                }
                                ((Q) objW).b(thR);
                                if (zD2) {
                                }
                                if (thC != null) {
                                    C(((Q) objW).f1130j, thC);
                                }
                                xVar = AbstractC0038t.f1167c;
                            }
                        }
                    } else if (objW instanceof H) {
                        if (thR == null) {
                            thR = r(obj);
                        }
                        h2 = (H) objW;
                        if (h2.a()) {
                            uV = v(h2);
                            if (uV == null) {
                                continue;
                            } else {
                                q3 = new Q(uV, thR);
                                atomicReferenceFieldUpdater = f1135j;
                                while (true) {
                                    if (atomicReferenceFieldUpdater.compareAndSet(this, h2, q3)) {
                                        C(uV, thR);
                                        xVar = AbstractC0038t.f1167c;
                                    } else if (atomicReferenceFieldUpdater.get(this) != h2) {
                                    }
                                }
                            }
                        } else {
                            objH = H(objW, new C0030k(thR, false));
                            if (objH != AbstractC0038t.f1167c) {
                                throw new IllegalStateException(("Cannot happen in " + objW).toString());
                            }
                            if (objH != AbstractC0038t.f1169e) {
                                objH2 = objH;
                                break;
                            }
                        }
                    } else {
                        xVar = AbstractC0038t.f1170f;
                    }
                    objH2 = xVar;
                    break;
                }
            }
            if (objH2 != AbstractC0038t.f1167c) {
                if (objH2 == AbstractC0038t.f1170f) {
                    return false;
                }
                k(objH2);
                return true;
            }
        }
        return true;
    }

    public void n(CancellationException cancellationException) {
        m(cancellationException);
    }

    public final boolean o(Throwable th) {
        if (this instanceof P1.u) {
            return true;
        }
        boolean z2 = th instanceof CancellationException;
        InterfaceC0027h interfaceC0027h = (InterfaceC0027h) f1136k.get(this);
        if (interfaceC0027h == null || interfaceC0027h == V.f1137j) {
            return z2;
        }
        return interfaceC0027h.f(th) || z2;
    }

    public String p() {
        return "Job was cancelled";
    }

    public final void q(H h2, Object obj) throws IllegalAccessException, InvocationTargetException {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1136k;
        InterfaceC0027h interfaceC0027h = (InterfaceC0027h) atomicReferenceFieldUpdater.get(this);
        if (interfaceC0027h != null) {
            interfaceC0027h.d();
            atomicReferenceFieldUpdater.set(this, V.f1137j);
        }
        D0.c cVar = null;
        C0030k c0030k = obj instanceof C0030k ? (C0030k) obj : null;
        Throwable th = c0030k != null ? c0030k.f1156a : null;
        if (h2 instanceof O) {
            try {
                ((O) h2).o(th);
                return;
            } catch (Throwable th2) {
                y(new D0.c("Exception in completion handler " + h2 + " for " + this, th2));
                return;
            }
        }
        U uH = h2.h();
        if (uH != null) {
            Object objK = uH.k();
            E1.h.c(objK, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            for (P1.l lVarL = (P1.l) objK; !lVarL.equals(uH); lVarL = lVarL.l()) {
                if (lVarL instanceof O) {
                    O o2 = (O) lVarL;
                    try {
                        o2.o(th);
                    } catch (Throwable th3) {
                        if (cVar != null) {
                            p012e1.d.b(cVar, th3);
                        } else {
                            cVar = new D0.c("Exception in completion handler " + o2 + " for " + this, th3);
                        }
                    }
                }
            }
            if (cVar != null) {
                y(cVar);
            }
        }
    }

    public final Throwable r(Object obj) {
        Throwable thC;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        T t2 = (T) ((X) obj);
        Object objW = t2.w();
        if (objW instanceof Q) {
            thC = ((Q) objW).c();
        } else if (objW instanceof C0030k) {
            thC = ((C0030k) objW).f1156a;
        } else {
            if (objW instanceof H) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objW).toString());
            }
            thC = null;
        }
        CancellationException cancellationException = thC instanceof CancellationException ? (CancellationException) thC : null;
        return cancellationException == null ? new L("Parent job is ".concat(G(objW)), thC, t2) : cancellationException;
    }

    public final Object s(Q q2, Object obj) throws IllegalAccessException, InvocationTargetException {
        Object obj2 = null;
        Throwable l2 = null;
        C0030k c0030k = obj instanceof C0030k ? (C0030k) obj : null;
        Throwable th = c0030k != null ? c0030k.f1156a : null;
        synchronized (q2) {
            q2.d();
            ArrayList arrayListF = q2.f(th);
            if (!arrayListF.isEmpty()) {
                int size = arrayListF.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj3 = arrayListF.get(i2);
                    i2++;
                    if (!(((Throwable) obj3) instanceof CancellationException)) {
                        obj2 = obj3;
                        break;
                    }
                }
                l2 = (Throwable) obj2;
                if (l2 == null) {
                    l2 = (Throwable) arrayListF.get(0);
                }
            } else if (q2.d()) {
                l2 = new L(p(), null, this);
            }
            if (l2 != null && arrayListF.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListF.size()));
                int size2 = arrayListF.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj4 = arrayListF.get(i3);
                    i3++;
                    Throwable th2 = (Throwable) obj4;
                    if (th2 != l2 && th2 != l2 && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        p012e1.d.b(l2, th2);
                    }
                }
            }
        }
        if (l2 != null && l2 != th) {
            obj = new C0030k(l2, false);
        }
        if (l2 != null && (o(l2) || x(l2))) {
            E1.h.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            C0030k.f1155b.compareAndSet((C0030k) obj, 0, 1);
        }
        D(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1135j;
        Object i4 = obj instanceof H ? new I((H) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, q2, i4) && atomicReferenceFieldUpdater.get(this) == q2) {
        }
        q(q2, obj);
        return obj;
    }

    public final CancellationException t() {
        CancellationException cancellationException;
        Object objW = w();
        if (!(objW instanceof Q)) {
            if (objW instanceof H) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(objW instanceof C0030k)) {
                return new L(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((C0030k) objW).f1156a;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new L(p(), th, this) : cancellationException;
        }
        Throwable thC = ((Q) objW).c();
        if (thC == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = thC instanceof CancellationException ? (CancellationException) thC : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (strConcat == null) {
            strConcat = p();
        }
        return new L(strConcat, thC, this);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName() + '{' + G(w()) + '}');
        sb.append('@');
        sb.append(AbstractC0038t.a(this));
        return sb.toString();
    }

    public boolean u() {
        return true;
    }

    public final U v(H h2) {
        U uH = h2.h();
        if (uH != null) {
            return uH;
        }
        if (h2 instanceof A) {
            return new U();
        }
        if (h2 instanceof O) {
            F((O) h2);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + h2).toString());
    }

    public final Object w() {
        while (true) {
            Object obj = f1135j.get(this);
            if (!(obj instanceof P1.r)) {
                return obj;
            }
            ((P1.r) obj).a(this);
        }
    }

    public boolean x(Throwable th) {
        return false;
    }

    public final void z(K k2) {
        byte b2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1136k;
        V v2 = V.f1137j;
        if (k2 == null) {
            atomicReferenceFieldUpdater.set(this, v2);
            return;
        }
        T t2 = (T) k2;
        do {
            Object objW = t2.w();
            boolean z2 = objW instanceof A;
            b2 = 0;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f1135j;
            if (z2) {
                if (!((A) objW).f1111j) {
                    A a2 = AbstractC0038t.f1173i;
                    while (true) {
                        if (atomicReferenceFieldUpdater2.compareAndSet(t2, objW, a2)) {
                            t2.getClass();
                            b2 = 1;
                        } else if (atomicReferenceFieldUpdater2.get(t2) != objW) {
                            b2 = -1;
                        }
                    }
                }
            } else if (objW instanceof G) {
                U u2 = ((G) objW).f1118j;
                while (true) {
                    if (atomicReferenceFieldUpdater2.compareAndSet(t2, objW, u2)) {
                        t2.getClass();
                        b2 = 1;
                    } else if (atomicReferenceFieldUpdater2.get(t2) != objW) {
                        b2 = -1;
                    }
                }
            }
            if (b2 == 0) {
                break;
            }
        } while (b2 != 1);
        InterfaceC0027h interfaceC0027h = (InterfaceC0027h) AbstractC0038t.d(t2, new C0028i(this), 2);
        atomicReferenceFieldUpdater.set(this, interfaceC0027h);
        if (w() instanceof H) {
            return;
        }
        interfaceC0027h.d();
        atomicReferenceFieldUpdater.set(this, v2);
    }

    public void E() {
    }

    public void D(Object obj) {
    }

    public void k(Object obj) {
    }

    public void y(D0.c cVar) {
        throw cVar;
    }
}
