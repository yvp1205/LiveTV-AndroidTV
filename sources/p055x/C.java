package p055x;

import java.nio.ByteBuffer;
import p040p.b;
import p040p.c;
import p040p.e;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class C extends e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5454i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5455j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5456k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5457l;
    public byte[] m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5458n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f5459o;

    @Override // p040p.e, p040p.d
    public final ByteBuffer c() {
        int i2;
        if (super.e() && (i2 = this.f5458n) > 0) {
            k(i2).put(this.m, 0, this.f5458n).flip();
            this.f5458n = 0;
        }
        return super.c();
    }

    @Override // p040p.e, p040p.d
    public final boolean e() {
        return super.e() && this.f5458n == 0;
    }

    @Override // p040p.d
    public final void f(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i2 = iLimit - iPosition;
        if (i2 == 0) {
            return;
        }
        int iMin = Math.min(i2, this.f5457l);
        this.f5459o += (long) (iMin / this.f4296b.f4294d);
        this.f5457l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f5457l > 0) {
            return;
        }
        int i3 = i2 - iMin;
        int length = (this.f5458n + i3) - this.m.length;
        ByteBuffer byteBufferK = k(length);
        int i4 = w.i(length, 0, this.f5458n);
        byteBufferK.put(this.m, 0, i4);
        int i5 = w.i(length - i4, 0, i3);
        byteBuffer.limit(byteBuffer.position() + i5);
        byteBufferK.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i6 = i3 - i5;
        int i7 = this.f5458n - i4;
        this.f5458n = i7;
        byte[] bArr = this.m;
        System.arraycopy(bArr, i4, bArr, 0, i7);
        byteBuffer.get(this.m, this.f5458n, i6);
        this.f5458n += i6;
        byteBufferK.flip();
    }

    @Override // p040p.e
    public final b g(b bVar) throws c {
        if (bVar.f4293c != 2) {
            throw new c(bVar);
        }
        this.f5456k = true;
        return (this.f5454i == 0 && this.f5455j == 0) ? b.f4290e : bVar;
    }

    @Override // p040p.e
    public final void h() {
        if (this.f5456k) {
            this.f5456k = false;
            int i2 = this.f5455j;
            int i3 = this.f4296b.f4294d;
            this.m = new byte[i2 * i3];
            this.f5457l = this.f5454i * i3;
        }
        this.f5458n = 0;
    }

    @Override // p040p.e
    public final void i() {
        if (this.f5456k) {
            int i2 = this.f5458n;
            if (i2 > 0) {
                this.f5459o += (long) (i2 / this.f4296b.f4294d);
            }
            this.f5458n = 0;
        }
    }

    @Override // p040p.e
    public final void j() {
        this.m = w.f4548f;
    }
}
