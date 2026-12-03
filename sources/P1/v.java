package P1;

import K1.W;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class v extends d implements W {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f1910d = AtomicIntegerFieldUpdater.newUpdater(v.class, "cleanedAndPointers");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1911c;
    private volatile int cleanedAndPointers;

    public v(long j2, M1.k kVar, int i2) {
        super(kVar);
        this.f1911c = j2;
        this.cleanedAndPointers = i2 << 16;
    }

    @Override // P1.d
    public final boolean c() {
        return f1910d.get(this) == f() && b() != null;
    }

    public final boolean e() {
        return f1910d.addAndGet(this, -65536) == f() && b() != null;
    }

    public abstract int f();

    public abstract void g(int i2, w1.i iVar);

    public final void h() {
        if (f1910d.incrementAndGet(this) == M1.e.f1563b) {
            d();
        }
    }

    public final boolean i() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = f1910d;
            i2 = atomicIntegerFieldUpdater.get(this);
            if (i2 == f() && b() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 65536 + i2));
        return true;
    }
}
