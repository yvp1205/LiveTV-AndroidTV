package E;

import android.os.HandlerThread;

/* JADX INFO: renamed from: E.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0003c implements R0.h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f481j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f482k;

    public /* synthetic */ C0003c(int i2, int i3) {
        this.f481j = i3;
        this.f482k = i2;
    }

    @Override // R0.h
    public final Object get() {
        switch (this.f481j) {
            case 0:
                return new HandlerThread(C0004d.h("ExoPlayer:MediaCodecAsyncAdapter:", this.f482k));
            default:
                return new HandlerThread(C0004d.h("ExoPlayer:MediaCodecQueueingThread:", this.f482k));
        }
    }
}
