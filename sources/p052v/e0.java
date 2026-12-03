package p052v;

import android.os.Looper;
import android.os.SystemClock;
import java.util.concurrent.TimeoutException;
import p037o.O;
import p044r.k;
import p044r.q;

/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f5165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c0 f5166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f5167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f5169e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Looper f5170f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5171g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5172h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5173i;

    public e0(c0 c0Var, d0 d0Var, O o2, int i2, q qVar, Looper looper) {
        this.f5166b = c0Var;
        this.f5165a = d0Var;
        this.f5170f = looper;
        this.f5167c = qVar;
    }

    public final synchronized void a(long j2) {
        boolean z2;
        k.g(this.f5171g);
        k.g(this.f5170f.getThread() != Thread.currentThread());
        this.f5167c.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j2;
        while (true) {
            z2 = this.f5173i;
            if (z2 || j2 <= 0) {
                break;
            }
            this.f5167c.getClass();
            wait(j2);
            this.f5167c.getClass();
            j2 = jElapsedRealtime - SystemClock.elapsedRealtime();
        }
        if (!z2) {
            throw new TimeoutException("Message delivery timed out.");
        }
    }

    public final synchronized void b(boolean z2) {
        this.f5172h = z2 | this.f5172h;
        this.f5173i = true;
        notifyAll();
    }

    public final void c() {
        k.g(!this.f5171g);
        this.f5171g = true;
        J j2 = (J) this.f5166b;
        synchronized (j2) {
            if (!j2.f5013L && j2.f5040t.getThread().isAlive()) {
                j2.f5038r.a(14, this).b();
                return;
            }
            k.w("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            b(false);
        }
    }
}
