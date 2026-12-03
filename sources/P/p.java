package P;

import B.z;
import android.os.Looper;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class p implements q {
    public static final A0.g m = new A0.g(0, -9223372036854775807L, false);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final A0.g f1847n = new A0.g(2, -9223372036854775807L, false);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final A0.g f1848o = new A0.g(3, -9223372036854775807L, false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Q.a f1849j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public k f1850k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public IOException f1851l;

    /* JADX WARN: Illegal instructions before constructor call */
    public p(String str) {
        final String strI = z.i("ExoPlayer:Loader:", str);
        int i2 = w.f4543a;
        this(new Q.a(Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: r.v
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new Thread(runnable, strI);
            }
        }), new A0.a(11)));
    }

    @Override // P.q
    public final void a() throws IOException {
        IOException iOException = this.f1851l;
        if (iOException != null) {
            throw iOException;
        }
        k kVar = this.f1850k;
        if (kVar != null) {
            int i2 = kVar.f1837j;
            IOException iOException2 = kVar.f1840n;
            if (iOException2 != null && kVar.f1841o > i2) {
                throw iOException2;
            }
        }
    }

    public final void b() {
        k kVar = this.f1850k;
        p044r.k.h(kVar);
        kVar.a(false);
    }

    public final boolean c() {
        return this.f1851l != null;
    }

    public final boolean d() {
        return this.f1850k != null;
    }

    public final void e(m mVar) {
        k kVar = this.f1850k;
        if (kVar != null) {
            kVar.a(true);
        }
        Q.a aVar = this.f1849j;
        if (mVar != null) {
            aVar.execute(new n(mVar));
        }
        aVar.f1920k.accept(aVar.f1919j);
    }

    public final long f(l lVar, j jVar, int i2) {
        Looper looperMyLooper = Looper.myLooper();
        p044r.k.h(looperMyLooper);
        this.f1851l = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        k kVar = new k(this, looperMyLooper, lVar, jVar, i2, jElapsedRealtime);
        p044r.k.g(this.f1850k == null);
        this.f1850k = kVar;
        SystemClock.elapsedRealtime();
        kVar.m.getClass();
        kVar.f1840n = null;
        k kVar2 = this.f1850k;
        kVar2.getClass();
        this.f1849j.execute(kVar2);
        return jElapsedRealtime;
    }

    public p(Q.a aVar) {
        this.f1849j = aVar;
    }
}
