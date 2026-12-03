package io.flutter.view;

import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public final class A implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f3234j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ B f3235k;

    public A(B b2, long j2) {
        this.f3235k = b2;
        this.f3234j = j2;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j2) {
        long jNanoTime = System.nanoTime() - j2;
        long j3 = jNanoTime < 0 ? 0L : jNanoTime;
        B b2 = this.f3235k;
        b2.f3239b.onVsync(j3, b2.f3238a, this.f3234j);
        b2.f3240c = this;
    }
}
