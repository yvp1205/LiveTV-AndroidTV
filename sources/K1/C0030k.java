package K1;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: K1.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0030k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f1155b = AtomicIntegerFieldUpdater.newUpdater(C0030k.class, "_handled");
    private volatile int _handled;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f1156a;

    public C0030k(Throwable th, boolean z2) {
        this.f1156a = th;
        this._handled = z2 ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f1156a + ']';
    }
}
