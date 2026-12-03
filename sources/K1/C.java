package K1;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public abstract class C extends D implements InterfaceC0041w {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1112o = AtomicReferenceFieldUpdater.newUpdater(C.class, Object.class, "_queue");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1113p = AtomicReferenceFieldUpdater.newUpdater(C.class, Object.class, "_delayed");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f1114q = AtomicIntegerFieldUpdater.newUpdater(C.class, "_isCompleted");
    private volatile Object _delayed;
    private volatile int _isCompleted = 0;
    private volatile Object _queue;

    @Override // K1.AbstractC0035p
    public final void f(w1.i iVar, Runnable runnable) {
        m(runnable);
    }

    public void m(Runnable runnable) {
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1112o;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (f1114q.get(this) == 0) {
                if (obj == null) {
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == null);
                } else if (obj instanceof P1.o) {
                    P1.o oVar = (P1.o) obj;
                    int iA = oVar.a(runnable);
                    if (iA == 0) {
                        break;
                    }
                    if (iA == 1) {
                        P1.o oVarC = oVar.c();
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, oVarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                        }
                    } else if (iA != 2) {
                    }
                } else if (obj != AbstractC0038t.f1166b) {
                    P1.o oVar2 = new P1.o(8, true);
                    oVar2.a((Runnable) obj);
                    oVar2.a(runnable);
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj, oVar2)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj);
                }
            }
            RunnableC0039u.f1174r.m(runnable);
            return;
        }
        Thread threadJ = j();
        if (Thread.currentThread() != threadJ) {
            LockSupport.unpark(threadJ);
        }
    }

    public final boolean n() {
        v1.c cVar = this.f1116n;
        if (cVar != null ? cVar.isEmpty() : true) {
            Object obj = f1112o.get(this);
            if (obj != null) {
                if (obj instanceof P1.o) {
                    long j2 = P1.o.f1902f.get((P1.o) obj);
                    return ((int) (1073741823 & j2)) == ((int) ((j2 & 1152921503533105152L) >> 30));
                }
                if (obj == AbstractC0038t.f1166b) {
                }
            }
            return true;
        }
        return false;
    }

    public final long o() {
        Runnable runnable;
        if (!l()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1112o;
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                runnable = null;
                if (obj == null) {
                    break;
                }
                if (obj instanceof P1.o) {
                    P1.o oVar = (P1.o) obj;
                    Object objD = oVar.d();
                    if (objD != P1.o.f1903g) {
                        runnable = (Runnable) objD;
                        break;
                    }
                    P1.o oVarC = oVar.c();
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, oVarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                    }
                } else {
                    if (obj == AbstractC0038t.f1166b) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                            runnable = (Runnable) obj;
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj);
                }
            }
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            v1.c cVar = this.f1116n;
            if (((cVar == null || cVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object obj2 = f1112o.get(this);
                if (obj2 == null) {
                } else if (obj2 instanceof P1.o) {
                    long j2 = P1.o.f1902f.get((P1.o) obj2);
                    if (((int) (1073741823 & j2)) != ((int) ((j2 & 1152921503533105152L) >> 30))) {
                        return 0L;
                    }
                } else if (obj2 == AbstractC0038t.f1166b) {
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }

    @Override // K1.D
    public void shutdown() {
        a0.f1139a.set(null);
        f1114q.set(this, 1);
        P1.x xVar = AbstractC0038t.f1166b;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1112o;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, xVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == null);
            } else if (obj instanceof P1.o) {
                ((P1.o) obj).b();
                break;
            } else {
                if (obj == xVar) {
                    break;
                }
                P1.o oVar = new P1.o(8, true);
                oVar.a((Runnable) obj);
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, oVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj);
            }
        }
        while (o() <= 0) {
        }
        System.nanoTime();
    }
}
