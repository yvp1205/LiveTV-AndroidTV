package p052v;

import android.os.SystemClock;
import p037o.F;
import p044r.q;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class i0 implements N {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final q f5236j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5237k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f5238l;
    public long m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public F f5239n = F.f3951d;

    public i0(q qVar) {
        this.f5236j = qVar;
    }

    public final void b(long j2) {
        this.f5238l = j2;
        if (this.f5237k) {
            this.f5236j.getClass();
            this.m = SystemClock.elapsedRealtime();
        }
    }

    @Override // p052v.N
    public final void c(F f2) {
        if (this.f5237k) {
            b(e());
        }
        this.f5239n = f2;
    }

    @Override // p052v.N
    public final F d() {
        return this.f5239n;
    }

    @Override // p052v.N
    public final long e() {
        long j2 = this.f5238l;
        if (!this.f5237k) {
            return j2;
        }
        this.f5236j.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.m;
        F f2 = this.f5239n;
        return (f2.f3952a == 1.0f ? w.J(jElapsedRealtime) : jElapsedRealtime * ((long) f2.f3954c)) + j2;
    }

    public final void f() {
        if (this.f5237k) {
            return;
        }
        this.f5236j.getClass();
        this.m = SystemClock.elapsedRealtime();
        this.f5237k = true;
    }
}
