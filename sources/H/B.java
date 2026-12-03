package H;

import android.os.Handler;
import android.os.HandlerThread;
import java.io.Closeable;
import java.io.OutputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class B implements Closeable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final OutputStream f658j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HandlerThread f659k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Handler f660l;

    public B(C c2, OutputStream outputStream) {
        this.f658j = outputStream;
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:RtspMessageChannel:Sender");
        this.f659k = handlerThread;
        handlerThread.start();
        this.f660l = new Handler(handlerThread.getLooper());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        HandlerThread handlerThread = this.f659k;
        Objects.requireNonNull(handlerThread);
        this.f660l.post(new B.r(handlerThread, 2));
        try {
            handlerThread.join();
        } catch (InterruptedException unused) {
            handlerThread.interrupt();
        }
    }
}
