package T;

/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2293a;

    public synchronized boolean a() {
        if (this.f2293a) {
            return false;
        }
        this.f2293a = true;
        notifyAll();
        return true;
    }
}
