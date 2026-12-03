package K1;

/* JADX INFO: loaded from: classes.dex */
public abstract class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f1139a = new ThreadLocal();

    public static D a() {
        ThreadLocal threadLocal = f1139a;
        D d2 = (D) threadLocal.get();
        if (d2 != null) {
            return d2;
        }
        C0022c c0022c = new C0022c(Thread.currentThread());
        threadLocal.set(c0022c);
        return c0022c;
    }
}
