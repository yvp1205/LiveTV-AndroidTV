package p055x;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Exception f5563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f5564b = -9223372036854775807L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f5565c = -9223372036854775807L;

    public final void a(Exception exc) {
        boolean z2;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f5563a == null) {
            this.f5563a = exc;
        }
        if (this.f5564b == -9223372036854775807L) {
            synchronized (v.f5568j0) {
                z2 = v.f5570l0 > 0;
            }
            if (!z2) {
                this.f5564b = 200 + jElapsedRealtime;
            }
        }
        long j2 = this.f5564b;
        if (j2 == -9223372036854775807L || jElapsedRealtime < j2) {
            this.f5565c = jElapsedRealtime + 50;
            return;
        }
        Exception exc2 = this.f5563a;
        if (exc2 != exc) {
            exc2.addSuppressed(exc);
        }
        Exception exc3 = this.f5563a;
        this.f5563a = null;
        this.f5564b = -9223372036854775807L;
        this.f5565c = -9223372036854775807L;
        throw exc3;
    }
}
