package H;

import S0.e0;
import android.os.Handler;
import java.io.Closeable;

/* JADX INFO: renamed from: H.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0019o implements Runnable, Closeable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Handler f799j = p044r.w.m(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f800k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f801l;
    public final /* synthetic */ q m;

    public RunnableC0019o(q qVar, long j2) {
        this.m = qVar;
        this.f800k = j2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f801l = false;
        this.f799j.removeCallbacks(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        q qVar = this.m;
        p pVar = qVar.f812p;
        pVar.h(pVar.e(4, qVar.f816t, e0.f2199p, qVar.f813q));
        this.f799j.postDelayed(this, this.f800k);
    }
}
