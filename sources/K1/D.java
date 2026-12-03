package K1;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public abstract class D extends AbstractC0035p {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f1115l;
    public boolean m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public v1.c f1116n;

    public final void h() {
        long j2 = this.f1115l - 4294967296L;
        this.f1115l = j2;
        if (j2 <= 0 && this.m) {
            shutdown();
        }
    }

    public abstract Thread j();

    public final void k(boolean z2) {
        this.f1115l = (z2 ? 4294967296L : 1L) + this.f1115l;
        if (z2) {
            return;
        }
        this.m = true;
    }

    public final boolean l() throws IllegalAccessException, InvocationTargetException {
        v1.c cVar = this.f1116n;
        if (cVar == null) {
            return false;
        }
        AbstractC0042x abstractC0042x = (AbstractC0042x) (cVar.isEmpty() ? null : cVar.removeFirst());
        if (abstractC0042x == null) {
            return false;
        }
        abstractC0042x.run();
        return true;
    }

    public abstract void shutdown();
}
