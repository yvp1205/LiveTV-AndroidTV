package K1;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class O extends P1.l implements InterfaceC0044z, H, D1.l {
    public T m;

    @Override // K1.H
    public final boolean a() {
        return true;
    }

    @Override // K1.InterfaceC0044z
    public final void d() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        T tN = n();
        while (true) {
            Object objW = tN.w();
            if (objW instanceof O) {
                if (objW != this) {
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = T.f1135j;
                A a2 = AbstractC0038t.f1173i;
                while (!atomicReferenceFieldUpdater2.compareAndSet(tN, objW, a2)) {
                    if (atomicReferenceFieldUpdater2.get(tN) != objW) {
                    }
                }
                return;
            }
            if (!(objW instanceof H) || ((H) objW).h() == null) {
                return;
            }
            while (true) {
                Object objK = k();
                if (objK instanceof P1.s) {
                    P1.l lVar = ((P1.s) objK).f1909a;
                    return;
                }
                if (objK == this) {
                    return;
                }
                E1.h.c(objK, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                P1.l lVar2 = (P1.l) objK;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = P1.l.f1898l;
                P1.s sVar = (P1.s) atomicReferenceFieldUpdater3.get(lVar2);
                if (sVar == null) {
                    sVar = new P1.s(lVar2);
                    atomicReferenceFieldUpdater3.lazySet(lVar2, sVar);
                }
                do {
                    atomicReferenceFieldUpdater = P1.l.f1896j;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, objK, sVar)) {
                        lVar2.i();
                        return;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == objK);
            }
        }
    }

    @Override // K1.H
    public final U h() {
        return null;
    }

    public final T n() {
        T t2 = this.m;
        if (t2 != null) {
            return t2;
        }
        D0.c cVar = new D0.c("lateinit property job has not been initialized");
        E1.h.f(cVar, E1.h.class.getName());
        throw cVar;
    }

    public abstract void o(Throwable th);

    @Override // P1.l
    public final String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0038t.a(this) + "[job@" + AbstractC0038t.a(n()) + ']';
    }
}
