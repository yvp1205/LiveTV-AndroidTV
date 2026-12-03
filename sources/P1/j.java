package P1;

import K1.AbstractC0035p;
import K1.AbstractC0040v;
import K1.InterfaceC0041w;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class j extends AbstractC0035p implements InterfaceC0041w {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f1891p = AtomicIntegerFieldUpdater.newUpdater(j.class, "runningWorkers");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AbstractC0035p f1892l;
    public final int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final m f1893n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f1894o;
    private volatile int runningWorkers;

    /* JADX WARN: Multi-variable type inference failed */
    public j(AbstractC0035p abstractC0035p, int i2) {
        this.f1892l = abstractC0035p;
        this.m = i2;
        if ((abstractC0035p instanceof InterfaceC0041w ? (InterfaceC0041w) abstractC0035p : null) == null) {
            int i3 = AbstractC0040v.f1176a;
        }
        this.f1893n = new m();
        this.f1894o = new Object();
    }

    @Override // K1.AbstractC0035p
    public final void f(w1.i iVar, Runnable runnable) {
        this.f1893n.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f1891p;
        if (atomicIntegerFieldUpdater.get(this) < this.m) {
            synchronized (this.f1894o) {
                if (atomicIntegerFieldUpdater.get(this) >= this.m) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable runnableH = h();
                if (runnableH == null) {
                    return;
                }
                this.f1892l.f(this, new i(this, runnableH));
            }
        }
    }

    public final Runnable h() {
        while (true) {
            Runnable runnable = (Runnable) this.f1893n.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f1894o) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f1891p;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f1893n.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }
}
