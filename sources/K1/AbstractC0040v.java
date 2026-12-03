package K1;

/* JADX INFO: renamed from: K1.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0040v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f1176a = 0;

    static {
        String property;
        int i2 = P1.y.f1915a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (!(property != null ? Boolean.parseBoolean(property) : false)) {
            RunnableC0039u runnableC0039u = RunnableC0039u.f1174r;
            return;
        }
        Q1.d dVar = AbstractC0043y.f1178a;
        L1.c cVar = P1.p.f1908a;
        L1.c cVar2 = cVar.f1457n;
        if (cVar == null) {
            RunnableC0039u runnableC0039u2 = RunnableC0039u.f1174r;
        }
    }
}
