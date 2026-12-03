package p050u;

import java.nio.ByteBuffer;
import p037o.AbstractC0145x;
import p037o.C0136n;
import p046s.d;

/* JADX INFO: loaded from: classes.dex */
public class f extends d {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C0136n f4873l;
    public final b m = new b();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ByteBuffer f4874n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4875o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f4876p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ByteBuffer f4877q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f4878r;

    static {
        AbstractC0145x.a("media3.decoder");
    }

    public f(int i2) {
        this.f4878r = i2;
    }

    public void h() {
        this.f4657k = 0;
        ByteBuffer byteBuffer = this.f4874n;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f4877q;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f4875o = false;
    }

    public final ByteBuffer i(int i2) {
        int i3 = this.f4878r;
        if (i3 == 1) {
            return ByteBuffer.allocate(i2);
        }
        if (i3 == 2) {
            return ByteBuffer.allocateDirect(i2);
        }
        ByteBuffer byteBuffer = this.f4874n;
        throw new e("Buffer too small (" + (byteBuffer == null ? 0 : byteBuffer.capacity()) + " < " + i2 + ")");
    }

    public final void j(int i2) {
        ByteBuffer byteBuffer = this.f4874n;
        if (byteBuffer == null) {
            this.f4874n = i(i2);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i3 = i2 + iPosition;
        if (iCapacity >= i3) {
            this.f4874n = byteBuffer;
            return;
        }
        ByteBuffer byteBufferI = i(i3);
        byteBufferI.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferI.put(byteBuffer);
        }
        this.f4874n = byteBufferI;
    }

    public final void k() {
        ByteBuffer byteBuffer = this.f4874n;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f4877q;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }
}
