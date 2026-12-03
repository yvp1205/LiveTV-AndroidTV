package c1;

import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class f implements p031l1.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FlutterJNI f2840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f2842c = new AtomicBoolean(false);

    public f(FlutterJNI flutterJNI, int i2) {
        this.f2840a = flutterJNI;
        this.f2841b = i2;
    }

    @Override // p031l1.e
    public final void a(ByteBuffer byteBuffer) {
        if (this.f2842c.getAndSet(true)) {
            throw new IllegalStateException("Reply already submitted");
        }
        int i2 = this.f2841b;
        FlutterJNI flutterJNI = this.f2840a;
        if (byteBuffer == null) {
            flutterJNI.invokePlatformMessageEmptyResponseCallback(i2);
        } else {
            flutterJNI.invokePlatformMessageResponseCallback(i2, byteBuffer, byteBuffer.position());
        }
    }
}
