package M1;

import K1.AbstractC0020a;
import K1.AbstractC0038t;
import K1.C0030k;
import K1.L;
import K1.Q;
import P1.x;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class q extends AbstractC0020a implements r, g {
    public final c m;

    public q(w1.i iVar, c cVar) {
        super(iVar, true);
        this.m = cVar;
    }

    @Override // K1.AbstractC0020a
    public final void I(Throwable th, boolean z2) {
        if (this.m.e(th, false) || z2) {
            return;
        }
        AbstractC0038t.c(this.f1138l, th);
    }

    @Override // K1.AbstractC0020a
    public final void J(Object obj) {
        this.m.e(null, false);
    }

    public final void L(p pVar) {
        c cVar = this.m;
        cVar.getClass();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.f1559s;
        while (!atomicReferenceFieldUpdater.compareAndSet(cVar, null, pVar)) {
            if (atomicReferenceFieldUpdater.get(cVar) != null) {
                while (true) {
                    Object obj = atomicReferenceFieldUpdater.get(cVar);
                    x xVar = e.f1577q;
                    if (obj != xVar) {
                        if (obj == e.f1578r) {
                            throw new IllegalStateException("Another handler was already registered and successfully invoked");
                        }
                        throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
                    }
                    x xVar2 = e.f1578r;
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(cVar, xVar, xVar2)) {
                            pVar.b(cVar.k());
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(cVar) == xVar);
                }
            }
        }
    }

    @Override // K1.T, K1.K
    public final void b(CancellationException cancellationException) {
        Object objW = w();
        if (objW instanceof C0030k) {
            return;
        }
        if ((objW instanceof Q) && ((Q) objW).d()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new L(p(), null, this);
        }
        n(cancellationException);
    }

    @Override // M1.t
    public final Object h(Object obj) {
        return this.m.h(obj);
    }

    @Override // K1.T
    public final void n(CancellationException cancellationException) {
        this.m.e(cancellationException, true);
        m(cancellationException);
    }
}
