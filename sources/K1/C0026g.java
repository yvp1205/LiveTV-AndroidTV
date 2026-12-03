package K1;

import P1.AbstractC0070a;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: K1.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0026g extends M {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0024e f1149n;

    public C0026g(C0024e c0024e) {
        this.f1149n = c0024e;
    }

    @Override // D1.l
    public final /* bridge */ /* synthetic */ Object b(Object obj) {
        o((Throwable) obj);
        return u1.g.f4924a;
    }

    @Override // K1.O
    public final void o(Throwable th) {
        CancellationException cancellationExceptionT = n().t();
        C0024e c0024e = this.f1149n;
        if (c0024e.q()) {
            w1.d dVar = c0024e.m;
            E1.h.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            P1.h hVar = (P1.h) dVar;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = P1.h.f1885q;
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(hVar);
                P1.x xVar = AbstractC0070a.f1875d;
                if (E1.h.a(obj, xVar)) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(hVar, xVar, cancellationExceptionT)) {
                        if (atomicReferenceFieldUpdater.get(hVar) != xVar) {
                        }
                    }
                    return;
                } else {
                    if (obj instanceof Throwable) {
                        return;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(hVar, obj, null)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(hVar) == obj);
                }
            }
        }
        c0024e.k(cancellationExceptionT);
        if (c0024e.q()) {
            return;
        }
        c0024e.l();
    }
}
