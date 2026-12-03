package p055x;

import java.nio.ByteBuffer;
import p040p.b;
import p040p.c;
import p040p.e;
import p044r.k;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class A extends e {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5444n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f5445o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5446p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f5447q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public byte[] f5449s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public byte[] f5452v;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f5448r = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f5450t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f5451u = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f5443l = 100000;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f5440i = 0.2f;
    public final long m = 2000000;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f5442k = 10;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final short f5441j = 1024;

    public A() {
        byte[] bArr = w.f4548f;
        this.f5449s = bArr;
        this.f5452v = bArr;
    }

    @Override // p040p.e, p040p.d
    public final boolean a() {
        return super.a() && this.f5445o;
    }

    @Override // p040p.d
    public final void f(ByteBuffer byteBuffer) {
        int iLimit;
        int iPosition;
        while (byteBuffer.hasRemaining() && !this.f4301g.hasRemaining()) {
            int i2 = this.f5446p;
            short s2 = this.f5441j;
            if (i2 == 0) {
                int iLimit2 = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit2, byteBuffer.position() + this.f5449s.length));
                int iLimit3 = byteBuffer.limit() - 1;
                while (true) {
                    if (iLimit3 < byteBuffer.position()) {
                        iPosition = byteBuffer.position();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(iLimit3) << 8) | (byteBuffer.get(iLimit3 - 1) & 255)) > s2) {
                        int i3 = this.f5444n;
                        iPosition = ((iLimit3 / i3) * i3) + i3;
                        break;
                    }
                    iLimit3 -= 2;
                }
                if (iPosition == byteBuffer.position()) {
                    this.f5446p = 1;
                } else {
                    byteBuffer.limit(Math.min(iPosition, byteBuffer.capacity()));
                    k(byteBuffer.remaining()).put(byteBuffer).flip();
                }
                byteBuffer.limit(iLimit2);
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException();
                }
                k.g(this.f5450t < this.f5449s.length);
                int iLimit4 = byteBuffer.limit();
                int iPosition2 = byteBuffer.position() + 1;
                while (true) {
                    if (iPosition2 >= byteBuffer.limit()) {
                        iLimit = byteBuffer.limit();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(iPosition2) << 8) | (byteBuffer.get(iPosition2 - 1) & 255)) > s2) {
                        int i4 = this.f5444n;
                        iLimit = (iPosition2 / i4) * i4;
                        break;
                    }
                    iPosition2 += 2;
                }
                int iPosition3 = iLimit - byteBuffer.position();
                int length = this.f5450t;
                int i5 = this.f5451u;
                int length2 = length + i5;
                byte[] bArr = this.f5449s;
                if (length2 < bArr.length) {
                    length = bArr.length;
                } else {
                    length2 = i5 - (bArr.length - length);
                }
                int i6 = length - length2;
                boolean z2 = iLimit < iLimit4;
                int iMin = Math.min(iPosition3, i6);
                byteBuffer.limit(byteBuffer.position() + iMin);
                byteBuffer.get(this.f5449s, length2, iMin);
                int i7 = this.f5451u + iMin;
                this.f5451u = i7;
                k.g(i7 <= this.f5449s.length);
                boolean z3 = z2 && iPosition3 < i6;
                m(z3);
                if (z3) {
                    this.f5446p = 0;
                    this.f5448r = 0;
                }
                byteBuffer.limit(iLimit4);
            }
        }
    }

    @Override // p040p.e
    public final b g(b bVar) throws c {
        if (bVar.f4293c == 2) {
            return bVar.f4291a == -1 ? b.f4290e : bVar;
        }
        throw new c(bVar);
    }

    @Override // p040p.e
    public final void h() {
        if (a()) {
            b bVar = this.f4296b;
            int i2 = bVar.f4292b * 2;
            this.f5444n = i2;
            int i3 = ((((int) ((this.f5443l * ((long) bVar.f4291a)) / 1000000)) / 2) / i2) * i2 * 2;
            if (this.f5449s.length != i3) {
                this.f5449s = new byte[i3];
                this.f5452v = new byte[i3];
            }
        }
        this.f5446p = 0;
        this.f5447q = 0L;
        this.f5448r = 0;
        this.f5450t = 0;
        this.f5451u = 0;
    }

    @Override // p040p.e
    public final void i() {
        if (this.f5451u > 0) {
            m(true);
            this.f5448r = 0;
        }
    }

    @Override // p040p.e
    public final void j() {
        this.f5445o = false;
        byte[] bArr = w.f4548f;
        this.f5449s = bArr;
        this.f5452v = bArr;
    }

    public final int l(int i2) {
        int length = ((((int) ((this.m * ((long) this.f4296b.f4291a)) / 1000000)) - this.f5448r) * this.f5444n) - (this.f5449s.length / 2);
        k.g(length >= 0);
        int iMin = (int) Math.min((i2 * this.f5440i) + 0.5f, length);
        int i3 = this.f5444n;
        return (iMin / i3) * i3;
    }

    public final void m(boolean z2) {
        int length;
        int iL;
        int i2 = this.f5451u;
        byte[] bArr = this.f5449s;
        if (i2 == bArr.length || z2) {
            if (this.f5448r == 0) {
                if (z2) {
                    n(i2, 3);
                    length = i2;
                } else {
                    k.g(i2 >= bArr.length / 2);
                    length = this.f5449s.length / 2;
                    n(length, 0);
                }
                iL = length;
            } else if (z2) {
                int length2 = i2 - (bArr.length / 2);
                int length3 = (bArr.length / 2) + length2;
                int iL2 = l(length2) + (this.f5449s.length / 2);
                n(iL2, 2);
                iL = iL2;
                length = length3;
            } else {
                length = i2 - (bArr.length / 2);
                iL = l(length);
                n(iL, 1);
            }
            k.f("bytesConsumed is not aligned to frame size: %s" + length, length % this.f5444n == 0);
            k.g(i2 >= iL);
            this.f5451u -= length;
            int i3 = this.f5450t + length;
            this.f5450t = i3;
            this.f5450t = i3 % this.f5449s.length;
            int i4 = this.f5448r;
            int i5 = this.f5444n;
            this.f5448r = (iL / i5) + i4;
            this.f5447q += (long) ((length - iL) / i5);
        }
    }

    public final void n(int i2, int i3) {
        if (i2 == 0) {
            return;
        }
        k.c(this.f5451u >= i2);
        if (i3 == 2) {
            int i4 = this.f5450t;
            int i5 = this.f5451u;
            int i6 = i4 + i5;
            byte[] bArr = this.f5449s;
            if (i6 <= bArr.length) {
                System.arraycopy(bArr, i6 - i2, this.f5452v, 0, i2);
            } else {
                int length = i5 - (bArr.length - i4);
                if (length >= i2) {
                    System.arraycopy(bArr, length - i2, this.f5452v, 0, i2);
                } else {
                    int i7 = i2 - length;
                    System.arraycopy(bArr, bArr.length - i7, this.f5452v, 0, i7);
                    System.arraycopy(this.f5449s, 0, this.f5452v, i7, length);
                }
            }
        } else {
            int i8 = this.f5450t;
            int i9 = i8 + i2;
            byte[] bArr2 = this.f5449s;
            if (i9 <= bArr2.length) {
                System.arraycopy(bArr2, i8, this.f5452v, 0, i2);
            } else {
                int length2 = bArr2.length - i8;
                System.arraycopy(bArr2, i8, this.f5452v, 0, length2);
                System.arraycopy(this.f5449s, 0, this.f5452v, length2, i2 - length2);
            }
        }
        k.b("sizeToOutput is not aligned to frame size: " + i2, i2 % this.f5444n == 0);
        k.g(this.f5450t < this.f5449s.length);
        byte[] bArr3 = this.f5452v;
        k.b("byteOutput size is not aligned to frame size " + i2, i2 % this.f5444n == 0);
        if (i3 != 3) {
            for (int i10 = 0; i10 < i2; i10 += 2) {
                int i11 = i10 + 1;
                int i12 = (bArr3[i11] << 8) | (bArr3[i10] & 255);
                int i13 = this.f5442k;
                if (i3 == 0) {
                    i13 = ((((i10 * 1000) / (i2 - 1)) * (i13 - 100)) / 1000) + 100;
                } else if (i3 == 2) {
                    i13 += (((i10 * 1000) * (100 - i13)) / (i2 - 1)) / 1000;
                }
                int i14 = (i12 * i13) / 100;
                if (i14 >= 32767) {
                    bArr3[i10] = -1;
                    bArr3[i11] = 127;
                } else if (i14 <= -32768) {
                    bArr3[i10] = 0;
                    bArr3[i11] = -128;
                } else {
                    bArr3[i10] = (byte) (i14 & 255);
                    bArr3[i11] = (byte) (i14 >> 8);
                }
            }
        }
        k(i2).put(bArr3, 0, i2).flip();
    }
}
