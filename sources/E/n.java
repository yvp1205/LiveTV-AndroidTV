package E;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public interface n {
    ByteBuffer A(int i2);

    void B(Surface surface);

    ByteBuffer D(int i2);

    int H();

    void a(Bundle bundle);

    void b(int i2, p050u.b bVar, long j2, int i3);

    void c(int i2, int i3, long j2, int i4);

    int d(MediaCodec.BufferInfo bufferInfo);

    void e(long j2, int i2);

    void f(int i2);

    void flush();

    void p(int i2);

    void release();

    default boolean u(A.c cVar) {
        return false;
    }

    void w(R.f fVar, Handler handler);

    MediaFormat x();

    void z();
}
