package P;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f1808a;

    public final void a(int i2) {
        h hVar = this.f1808a;
        synchronized (hVar) {
            int i3 = hVar.m;
            if (i3 == 0 || hVar.f1824d) {
                if (i3 == i2) {
                    return;
                }
                hVar.m = i2;
                if (i2 != 1 && i2 != 0 && i2 != 8) {
                    hVar.f1831k = hVar.a(i2);
                    hVar.f1823c.getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    hVar.b(hVar.f1826f > 0 ? (int) (jElapsedRealtime - hVar.f1827g) : 0, hVar.f1828h, hVar.f1831k);
                    hVar.f1827g = jElapsedRealtime;
                    hVar.f1828h = 0L;
                    hVar.f1830j = 0L;
                    hVar.f1829i = 0L;
                    u uVar = hVar.f1825e;
                    uVar.f1863b.clear();
                    uVar.f1865d = -1;
                    uVar.f1866e = 0;
                    uVar.f1867f = 0;
                }
            }
        }
    }
}
