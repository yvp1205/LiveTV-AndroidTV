package androidx.lifecycle;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class j extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p007d.a f2697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f2698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WeakReference f2699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2700e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final N1.g f2701f;

    public j(i iVar) {
        new AtomicReference();
        this.f2696a = true;
        this.f2697b = new p007d.a();
        e eVar = e.f2691k;
        this.f2698c = eVar;
        new ArrayList();
        this.f2699d = new WeakReference(iVar);
        this.f2701f = new N1.g(eVar);
    }

    public final void a(d dVar) {
        e eVar;
        p005c.a aVar;
        e eVar2 = e.f2690j;
        E1.h.e(dVar, "event");
        if (this.f2696a) {
            if (p005c.a.f2818p != null) {
                aVar = p005c.a.f2818p;
            } else {
                synchronized (p005c.a.class) {
                    try {
                        if (p005c.a.f2818p == null) {
                            p005c.a.f2818p = new p005c.a(0);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                aVar = p005c.a.f2818p;
            }
            ((p005c.a) aVar.f2819o).getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException("Method handleLifecycleEvent must be called on the main thread");
            }
        }
        switch (c.f2689a[dVar.ordinal()]) {
            case 1:
            case 2:
                eVar = e.f2692l;
                break;
            case 3:
            case 4:
                eVar = e.m;
                break;
            case 5:
                eVar = e.f2693n;
                break;
            case 6:
                eVar = eVar2;
                break;
            default:
                throw new IllegalArgumentException(dVar + " has no target state");
        }
        WeakReference weakReference = this.f2699d;
        e eVar3 = this.f2698c;
        if (eVar3 == eVar) {
            return;
        }
        if (eVar3 == e.f2691k && eVar == eVar2) {
            throw new IllegalStateException(("no event down from " + this.f2698c + " in component " + weakReference.get()).toString());
        }
        this.f2698c = eVar;
        if (this.f2700e) {
            return;
        }
        this.f2700e = true;
        if (((i) weakReference.get()) == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        this.f2697b.getClass();
        this.f2701f.b(this.f2698c);
        this.f2700e = false;
        if (this.f2698c == eVar2) {
            this.f2697b = new p007d.a();
        }
    }
}
