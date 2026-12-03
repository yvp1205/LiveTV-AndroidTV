package K1;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: K1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0025f extends C0030k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f1148c = AtomicIntegerFieldUpdater.newUpdater(C0025f.class, "_resumed");
    private volatile int _resumed;

    public C0025f(C0024e c0024e, Throwable th, boolean z2) {
        super(th, z2);
        this._resumed = 0;
    }
}
