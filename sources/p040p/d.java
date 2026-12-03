package p040p;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public interface d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ByteBuffer f4295a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    boolean a();

    b b(b bVar);

    ByteBuffer c();

    void d();

    boolean e();

    void f(ByteBuffer byteBuffer);

    void flush();

    void reset();
}
