package P1;

import K1.AbstractC0038t;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1896j = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_next");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1897k = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_prev");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1898l = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_removedRef");
    private volatile Object _next = this;
    private volatile Object _prev = this;
    private volatile Object _removedRef;

    public final l i() {
        l lVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f1897k;
            l lVar2 = (l) atomicReferenceFieldUpdater2.get(this);
            lVar = lVar2;
            while (true) {
                l lVar3 = null;
                while (true) {
                    atomicReferenceFieldUpdater = f1896j;
                    obj = atomicReferenceFieldUpdater.get(lVar);
                    if (obj == this) {
                        if (lVar2 != lVar) {
                            while (!atomicReferenceFieldUpdater2.compareAndSet(this, lVar2, lVar)) {
                                if (atomicReferenceFieldUpdater2.get(this) != lVar2) {
                                    break;
                                }
                            }
                            break loop0;
                        }
                        break;
                    }
                    if (m()) {
                        return null;
                    }
                    if (obj == null) {
                        break loop0;
                    }
                    if (obj instanceof r) {
                        ((r) obj).a(lVar);
                        break;
                    }
                    if (!(obj instanceof s)) {
                        E1.h.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                        lVar3 = lVar;
                        lVar = (l) obj;
                    } else {
                        if (lVar3 != null) {
                            break;
                        }
                        lVar = (l) atomicReferenceFieldUpdater2.get(lVar);
                    }
                }
                l lVar4 = ((s) obj).f1909a;
                while (!atomicReferenceFieldUpdater.compareAndSet(lVar3, lVar, lVar4)) {
                    if (atomicReferenceFieldUpdater.get(lVar3) != lVar) {
                        break;
                    }
                }
                lVar = lVar3;
            }
        }
        return lVar;
    }

    public final void j(l lVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1897k;
            l lVar2 = (l) atomicReferenceFieldUpdater.get(lVar);
            if (k() != lVar) {
                return;
            }
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(lVar, lVar2, this)) {
                    if (m()) {
                        lVar.i();
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(lVar) == lVar2);
        }
    }

    public final Object k() {
        while (true) {
            Object obj = f1896j.get(this);
            if (!(obj instanceof r)) {
                return obj;
            }
            ((r) obj).a(this);
        }
    }

    public final l l() {
        l lVar;
        Object objK = k();
        s sVar = objK instanceof s ? (s) objK : null;
        if (sVar != null && (lVar = sVar.f1909a) != null) {
            return lVar;
        }
        E1.h.c(objK, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        return (l) objK;
    }

    public boolean m() {
        return k() instanceof s;
    }

    public String toString() {
        return new k(this) + '@' + AbstractC0038t.a(this);
    }
}
