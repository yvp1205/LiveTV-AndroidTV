package P;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class k extends Handler implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1837j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final l f1838k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f1839l;
    public j m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public IOException f1840n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1841o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Thread f1842p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1843q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile boolean f1844r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ p f1845s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(p pVar, Looper looper, l lVar, j jVar, int i2, long j2) {
        super(looper);
        this.f1845s = pVar;
        this.f1838k = lVar;
        this.m = jVar;
        this.f1837j = i2;
        this.f1839l = j2;
    }

    public final void a(boolean z2) {
        this.f1844r = z2;
        this.f1840n = null;
        if (hasMessages(1)) {
            this.f1843q = true;
            removeMessages(1);
            if (!z2) {
                sendEmptyMessage(2);
            }
        } else {
            synchronized (this) {
                try {
                    this.f1843q = true;
                    this.f1838k.w();
                    Thread thread = this.f1842p;
                    if (thread != null) {
                        thread.interrupt();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z2) {
            this.f1845s.f1850k = null;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            j jVar = this.m;
            jVar.getClass();
            jVar.m(this.f1838k, jElapsedRealtime, jElapsedRealtime - this.f1839l, true);
            this.m = null;
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.f1844r) {
            return;
        }
        int i2 = message.what;
        if (i2 == 1) {
            SystemClock.elapsedRealtime();
            this.m.getClass();
            this.f1840n = null;
            p pVar = this.f1845s;
            Q.a aVar = pVar.f1849j;
            k kVar = pVar.f1850k;
            kVar.getClass();
            aVar.execute(kVar);
            return;
        }
        if (i2 == 4) {
            throw ((Error) message.obj);
        }
        this.f1845s.f1850k = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = jElapsedRealtime - this.f1839l;
        j jVar = this.m;
        jVar.getClass();
        if (this.f1843q) {
            jVar.m(this.f1838k, jElapsedRealtime, j2, false);
            return;
        }
        int i3 = message.what;
        if (i3 == 2) {
            try {
                jVar.l(this.f1838k, jElapsedRealtime, j2);
                return;
            } catch (RuntimeException e2) {
                p044r.k.l("LoadTask", "Unexpected exception handling load completed", e2);
                this.f1845s.f1851l = new o(e2);
                return;
            }
        }
        if (i3 != 3) {
            return;
        }
        IOException iOException = (IOException) message.obj;
        this.f1840n = iOException;
        int i4 = this.f1841o + 1;
        this.f1841o = i4;
        A0.g gVarC = jVar.c(this.f1838k, jElapsedRealtime, j2, iOException, i4);
        int i5 = gVarC.f44a;
        if (i5 == 3) {
            this.f1845s.f1851l = this.f1840n;
            return;
        }
        if (i5 != 2) {
            if (i5 == 1) {
                this.f1841o = 1;
            }
            long jMin = gVarC.f45b;
            if (jMin == -9223372036854775807L) {
                jMin = Math.min((this.f1841o - 1) * 1000, 5000);
            }
            p pVar2 = this.f1845s;
            p044r.k.g(pVar2.f1850k == null);
            pVar2.f1850k = this;
            if (jMin > 0) {
                sendEmptyMessageDelayed(1, jMin);
                return;
            }
            SystemClock.elapsedRealtime();
            this.m.getClass();
            this.f1840n = null;
            Q.a aVar2 = pVar2.f1849j;
            k kVar2 = pVar2.f1850k;
            kVar2.getClass();
            aVar2.execute(kVar2);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z2;
        try {
            synchronized (this) {
                z2 = this.f1843q;
                this.f1842p = Thread.currentThread();
            }
            if (!z2) {
                Trace.beginSection("load:".concat(this.f1838k.getClass().getSimpleName()));
                try {
                    this.f1838k.d();
                    Trace.endSection();
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
            synchronized (this) {
                this.f1842p = null;
                Thread.interrupted();
            }
            if (this.f1844r) {
                return;
            }
            sendEmptyMessage(2);
        } catch (IOException e2) {
            if (this.f1844r) {
                return;
            }
            obtainMessage(3, e2).sendToTarget();
        } catch (Exception e3) {
            if (this.f1844r) {
                return;
            }
            p044r.k.l("LoadTask", "Unexpected exception loading stream", e3);
            obtainMessage(3, new o(e3)).sendToTarget();
        } catch (OutOfMemoryError e4) {
            if (this.f1844r) {
                return;
            }
            p044r.k.l("LoadTask", "OutOfMemory error loading stream", e4);
            obtainMessage(3, new o(e4)).sendToTarget();
        } catch (Error e5) {
            if (!this.f1844r) {
                p044r.k.l("LoadTask", "Unexpected error loading stream", e5);
                obtainMessage(4, e5).sendToTarget();
            }
            throw e5;
        }
    }
}
