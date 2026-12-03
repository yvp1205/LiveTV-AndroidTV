package P1;

import K1.AbstractC0035p;
import K1.AbstractC0038t;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f1889j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ j f1890k;

    public i(j jVar, Runnable runnable) {
        this.f1890k = jVar;
        this.f1889j = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = this.f1890k;
        AbstractC0035p abstractC0035p = jVar.f1892l;
        int i2 = 0;
        while (true) {
            try {
                this.f1889j.run();
            } catch (Throwable th) {
                AbstractC0038t.c(w1.j.f5439j, th);
            }
            Runnable runnableH = jVar.h();
            if (runnableH == null) {
                return;
            }
            this.f1889j = runnableH;
            i2++;
            if (i2 >= 16 && abstractC0035p.g()) {
                abstractC0035p.f(jVar, this);
                return;
            }
        }
    }
}
