package K1;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class J extends M {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f1120o = AtomicIntegerFieldUpdater.newUpdater(J.class, "_invoked");
    private volatile int _invoked;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final D1.l f1121n;

    public J(D1.l lVar) {
        this.f1121n = lVar;
    }

    @Override // D1.l
    public final /* bridge */ /* synthetic */ Object b(Object obj) {
        o((Throwable) obj);
        return u1.g.f4924a;
    }

    @Override // K1.O
    public final void o(Throwable th) {
        if (f1120o.compareAndSet(this, 0, 1)) {
            this.f1121n.b(th);
        }
    }
}
