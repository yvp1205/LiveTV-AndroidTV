package Q1;

import K1.E;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends E {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f1946l;

    @Override // K1.AbstractC0035p
    public final void f(w1.i iVar, Runnable runnable) {
        b bVar = this.f1946l;
        AtomicLongFieldUpdater atomicLongFieldUpdater = b.f1934q;
        bVar.b(runnable, k.f1957g);
    }
}
