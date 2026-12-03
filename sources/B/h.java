package B;

import android.os.SystemClock;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h extends O.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f81g;

    @Override // O.t
    public final void h(long j2, long j3, long j4, List list, M.o[] oVarArr) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (s(jElapsedRealtime, this.f81g)) {
            for (int i2 = this.f1676b - 1; i2 >= 0; i2--) {
                if (!s(jElapsedRealtime, i2)) {
                    this.f81g = i2;
                    return;
                }
            }
            throw new IllegalStateException();
        }
    }

    @Override // O.t
    public final int n() {
        return 0;
    }

    @Override // O.t
    public final int o() {
        return this.f81g;
    }

    @Override // O.t
    public final Object q() {
        return null;
    }
}
