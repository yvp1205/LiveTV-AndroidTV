package R;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public final class t implements Choreographer.FrameCallback, Handler.Callback {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final t f2082n = new t();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile long f2083j = -9223372036854775807L;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Handler f2084k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Choreographer f2085l;
    public int m;

    public t() {
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        int i2 = p044r.w.f4543a;
        Handler handler = new Handler(looper, this);
        this.f2084k = handler;
        handler.sendEmptyMessage(1);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j2) {
        this.f2083j = j2;
        Choreographer choreographer = this.f2085l;
        choreographer.getClass();
        choreographer.postFrameCallbackDelayed(this, 500L);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i2 = message.what;
        if (i2 == 1) {
            try {
                this.f2085l = Choreographer.getInstance();
            } catch (RuntimeException e2) {
                p044r.k.x("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e2);
            }
            return true;
        }
        if (i2 == 2) {
            Choreographer choreographer = this.f2085l;
            if (choreographer != null) {
                int i3 = this.m + 1;
                this.m = i3;
                if (i3 == 1) {
                    choreographer.postFrameCallback(this);
                }
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        Choreographer choreographer2 = this.f2085l;
        if (choreographer2 != null) {
            int i4 = this.m - 1;
            this.m = i4;
            if (i4 == 0) {
                choreographer2.removeFrameCallback(this);
                this.f2083j = -9223372036854775807L;
            }
        }
        return true;
    }
}
