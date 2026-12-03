package K1;

import P1.AbstractC0070a;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: K1.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0038t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final P1.x f1165a = new P1.x("RESUME_TOKEN", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final P1.x f1166b = new P1.x("CLOSED_EMPTY", 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final P1.x f1167c = new P1.x("COMPLETING_ALREADY", 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final P1.x f1168d = new P1.x("COMPLETING_WAITING_CHILDREN", 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final P1.x f1169e = new P1.x("COMPLETING_RETRY", 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final P1.x f1170f = new P1.x("TOO_LATE_TO_CANCEL", 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final P1.x f1171g = new P1.x("SEALED", 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final A f1172h = new A(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final A f1173i = new A(true);

    public static final String a(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final C0024e b(w1.d dVar) {
        C0024e c0024e;
        C0024e c0024e2;
        if (!(dVar instanceof P1.h)) {
            return new C0024e(dVar, 1);
        }
        P1.h hVar = (P1.h) dVar;
        hVar.getClass();
        P1.x xVar = AbstractC0070a.f1875d;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = P1.h.f1885q;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(hVar);
            c0024e = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(hVar, xVar);
                c0024e2 = null;
                break;
            }
            if (obj instanceof C0024e) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(hVar, obj, xVar)) {
                        c0024e2 = (C0024e) obj;
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(hVar) == obj);
            } else if (obj != xVar && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (c0024e2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C0024e.f1145p;
            Object obj2 = atomicReferenceFieldUpdater2.get(c0024e2);
            if (!(obj2 instanceof C0029j) || ((C0029j) obj2).f1153c == null) {
                C0024e.f1144o.set(c0024e2, 536870911);
                atomicReferenceFieldUpdater2.set(c0024e2, C0021b.f1140a);
                c0024e = c0024e2;
            } else {
                c0024e2.l();
            }
            if (c0024e != null) {
                return c0024e;
            }
        }
        return new C0024e(dVar, 2);
    }

    public static final void c(w1.i iVar, Throwable th) {
        try {
            L1.b bVar = (L1.b) iVar.d(C0036q.f1163j);
            if (bVar != null) {
                bVar.f(th);
            } else {
                AbstractC0070a.c(iVar, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                p012e1.d.b(runtimeException, th);
                th = runtimeException;
            }
            AbstractC0070a.c(iVar, th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x00cb A[EDGE_INSN: B:102:0x00cb->B:80:0x00cb BREAK  A[LOOP:0: B:20:0x002b->B:110:0x002b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x002b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:78:0x00c3  */
    public static InterfaceC0044z d(K k2, O o2, int i2) {
        O j2;
        Throwable thC;
        boolean z2 = (i2 & 1) == 0;
        boolean z3 = (i2 & 2) != 0;
        T t2 = (T) k2;
        t2.getClass();
        if (z2) {
            j2 = o2 instanceof M ? (M) o2 : null;
            if (j2 == null) {
                j2 = new J(o2);
            }
        } else {
            j2 = o2;
        }
        j2.m = t2;
        loop0: while (true) {
            Object objW = t2.w();
            if (objW instanceof A) {
                A a2 = (A) objW;
                if (a2.f1111j) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = T.f1135j;
                    while (!atomicReferenceFieldUpdater.compareAndSet(t2, objW, j2)) {
                        if (atomicReferenceFieldUpdater.get(t2) != objW) {
                        }
                    }
                    break loop0;
                }
                U u2 = new U();
                H g2 = a2.f1111j ? u2 : new G(u2);
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = T.f1135j;
                while (!atomicReferenceFieldUpdater2.compareAndSet(t2, a2, g2) && atomicReferenceFieldUpdater2.get(t2) == a2) {
                }
            } else {
                if (!(objW instanceof H)) {
                    if (z3) {
                        C0030k c0030k = objW instanceof C0030k ? (C0030k) objW : null;
                        o2.b(c0030k != null ? c0030k.f1156a : null);
                    }
                    return V.f1137j;
                }
                U uH = ((H) objW).h();
                if (uH == null) {
                    E1.h.c(objW, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    t2.F((O) objW);
                } else {
                    InterfaceC0044z interfaceC0044z = V.f1137j;
                    if (z2 && (objW instanceof Q)) {
                        synchronized (objW) {
                            try {
                                thC = ((Q) objW).c();
                                if (thC == null || ((o2 instanceof C0028i) && !((Q) objW).e())) {
                                    if (t2.j((H) objW, uH, j2)) {
                                        if (thC == null) {
                                            return j2;
                                        }
                                        interfaceC0044z = j2;
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (thC != null) {
                            if (z3) {
                                o2.b(thC);
                            }
                            return interfaceC0044z;
                        }
                        if (t2.j((H) objW, uH, j2)) {
                            break;
                            break;
                        }
                    } else {
                        thC = null;
                        if (thC != null) {
                            if (z3) {
                                o2.b(thC);
                            }
                            return interfaceC0044z;
                        }
                        if (t2.j((H) objW, uH, j2)) {
                            break;
                        }
                    }
                }
            }
        }
        return j2;
    }

    public static final w1.i e(r rVar, w1.i iVar) {
        w1.i iVarI;
        w1.i iVarG = rVar.g();
        Boolean bool = Boolean.FALSE;
        C0032m c0032m = C0032m.m;
        boolean zBooleanValue = ((Boolean) iVarG.c(bool, c0032m)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) iVar.c(bool, c0032m)).booleanValue();
        if (zBooleanValue || zBooleanValue2) {
            C0032m c0032m2 = new C0032m(2, 2);
            w1.j jVar = w1.j.f5439j;
            w1.i iVar2 = (w1.i) iVarG.c(jVar, c0032m2);
            Object objC = iVar;
            if (zBooleanValue2) {
                objC = iVar.c(jVar, C0032m.f1157l);
            }
            iVarI = iVar2.i((w1.i) objC);
        } else {
            iVarI = iVarG.i(iVar);
        }
        Q1.d dVar = AbstractC0043y.f1178a;
        return (iVarI == dVar || iVarI.d(w1.e.f5438j) != null) ? iVarI : iVarI.i(dVar);
    }

    public static final void f(C0024e c0024e, w1.d dVar, boolean z2) {
        Object obj = C0024e.f1145p.get(c0024e);
        Throwable thD = c0024e.d(obj);
        Object objK = thD != null ? p012e1.d.k(thD) : c0024e.e(obj);
        if (!z2) {
            dVar.resumeWith(objK);
            return;
        }
        E1.h.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        P1.h hVar = (P1.h) dVar;
        y1.b bVar = hVar.f1886n;
        Object obj2 = hVar.f1888p;
        w1.i iVar = bVar.f5832k;
        E1.h.b(iVar);
        Object objK2 = AbstractC0070a.k(iVar, obj2);
        if (objK2 != AbstractC0070a.f1877f) {
            h(bVar, iVar);
        }
        try {
            bVar.resumeWith(objK);
        } finally {
            AbstractC0070a.f(iVar, objK2);
        }
    }

    public static final String g(w1.d dVar) {
        Object objK;
        if (dVar instanceof P1.h) {
            return dVar.toString();
        }
        try {
            objK = dVar + '@' + a(dVar);
        } catch (Throwable th) {
            objK = p012e1.d.k(th);
        }
        if (u1.d.a(objK) != null) {
            objK = dVar.getClass().getName() + '@' + a(dVar);
        }
        return (String) objK;
    }

    public static final void h(w1.d dVar, w1.i iVar) {
        if ((dVar instanceof y1.c) && iVar.d(c0.f1143j) != null) {
            y1.c cVarF = (y1.c) dVar;
            do {
                cVarF = cVarF.f();
            } while (cVarF != null);
        }
    }
}
