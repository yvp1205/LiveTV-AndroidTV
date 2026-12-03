package T;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import p037o.AbstractC0145x;
import p037o.InterfaceC0129g;

/* JADX INFO: renamed from: T.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0109l implements p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final InterfaceC0129g f2370k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f2371l;
    public long m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2373o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2374p;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public byte[] f2372n = new byte[65536];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final byte[] f2369j = new byte[4096];

    static {
        AbstractC0145x.a("media3.extractor");
    }

    public C0109l(InterfaceC0129g interfaceC0129g, long j2, long j3) {
        this.f2370k = interfaceC0129g;
        this.m = j2;
        this.f2371l = j3;
    }

    @Override // T.p
    public final void B(byte[] bArr, int i2, int i3) {
        x(bArr, i2, i3, false);
    }

    @Override // T.p
    public final void C(int i2) throws EOFException, InterruptedIOException {
        a(i2, false);
    }

    public final boolean a(int i2, boolean z2) throws EOFException, InterruptedIOException {
        b(i2);
        int iF = this.f2374p - this.f2373o;
        while (iF < i2) {
            int i3 = i2;
            boolean z3 = z2;
            iF = f(this.f2372n, this.f2373o, i3, iF, z3);
            if (iF == -1) {
                return false;
            }
            this.f2374p = this.f2373o + iF;
            i2 = i3;
            z2 = z3;
        }
        this.f2373o += i2;
        return true;
    }

    public final void b(int i2) {
        int i3 = this.f2373o + i2;
        byte[] bArr = this.f2372n;
        if (i3 > bArr.length) {
            this.f2372n = Arrays.copyOf(this.f2372n, p044r.w.i(bArr.length * 2, 65536 + i3, i3 + 524288));
        }
    }

    @Override // T.p
    public final int e(int i2) throws EOFException, InterruptedIOException {
        C0109l c0109l;
        int iMin = Math.min(this.f2374p, i2);
        i(iMin);
        if (iMin == 0) {
            byte[] bArr = this.f2369j;
            c0109l = this;
            iMin = c0109l.f(bArr, 0, Math.min(i2, bArr.length), 0, true);
        } else {
            c0109l = this;
        }
        if (iMin != -1) {
            c0109l.m += (long) iMin;
        }
        return iMin;
    }

    public final int f(byte[] bArr, int i2, int i3, int i4, boolean z2) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i5 = this.f2370k.read(bArr, i2 + i4, i3 - i4);
        if (i5 != -1) {
            return i4 + i5;
        }
        if (i4 == 0 && z2) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // T.p
    public final boolean g(byte[] bArr, int i2, int i3, boolean z2) throws EOFException, InterruptedIOException {
        int iMin;
        int i4 = this.f2374p;
        if (i4 == 0) {
            iMin = 0;
        } else {
            iMin = Math.min(i4, i3);
            System.arraycopy(this.f2372n, 0, bArr, i2, iMin);
            i(iMin);
        }
        int iF = iMin;
        while (iF < i3 && iF != -1) {
            iF = f(bArr, i2, i3, iF, z2);
        }
        if (iF != -1) {
            this.m += (long) iF;
        }
        return iF != -1;
    }

    @Override // T.p
    public final long getLength() {
        return this.f2371l;
    }

    @Override // T.p
    public final long getPosition() {
        return this.m;
    }

    public final void i(int i2) {
        int i3 = this.f2374p - i2;
        this.f2374p = i3;
        this.f2373o = 0;
        byte[] bArr = this.f2372n;
        byte[] bArr2 = i3 < bArr.length - 524288 ? new byte[65536 + i3] : bArr;
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        this.f2372n = bArr2;
    }

    @Override // T.p
    public final int j(byte[] bArr, int i2, int i3) throws EOFException, InterruptedIOException {
        C0109l c0109l;
        int iMin;
        b(i3);
        int i4 = this.f2374p;
        int i5 = this.f2373o;
        int i6 = i4 - i5;
        if (i6 == 0) {
            c0109l = this;
            iMin = c0109l.f(this.f2372n, i5, i3, 0, true);
            if (iMin == -1) {
                return -1;
            }
            c0109l.f2374p += iMin;
        } else {
            c0109l = this;
            iMin = Math.min(i3, i6);
        }
        System.arraycopy(c0109l.f2372n, c0109l.f2373o, bArr, i2, iMin);
        c0109l.f2373o += iMin;
        return iMin;
    }

    @Override // T.p
    public final void o() {
        this.f2373o = 0;
    }

    @Override // T.p
    public final void q(int i2) throws EOFException, InterruptedIOException {
        int iMin = Math.min(this.f2374p, i2);
        i(iMin);
        int iF = iMin;
        while (iF < i2 && iF != -1) {
            byte[] bArr = this.f2369j;
            iF = f(bArr, -iF, Math.min(i2, bArr.length + iF), iF, false);
        }
        if (iF != -1) {
            this.m += (long) iF;
        }
    }

    @Override // p037o.InterfaceC0129g
    public final int read(byte[] bArr, int i2, int i3) throws EOFException, InterruptedIOException {
        C0109l c0109l;
        int i4 = this.f2374p;
        int iF = 0;
        if (i4 != 0) {
            int iMin = Math.min(i4, i3);
            System.arraycopy(this.f2372n, 0, bArr, i2, iMin);
            i(iMin);
            iF = iMin;
        }
        if (iF == 0) {
            c0109l = this;
            iF = c0109l.f(bArr, i2, i3, 0, true);
        } else {
            c0109l = this;
        }
        if (iF != -1) {
            c0109l.m += (long) iF;
        }
        return iF;
    }

    @Override // T.p
    public final void readFully(byte[] bArr, int i2, int i3) throws EOFException, InterruptedIOException {
        g(bArr, i2, i3, false);
    }

    @Override // T.p
    public final boolean x(byte[] bArr, int i2, int i3, boolean z2) {
        if (!a(i3, z2)) {
            return false;
        }
        System.arraycopy(this.f2372n, this.f2373o - i3, bArr, i2, i3);
        return true;
    }

    @Override // T.p
    public final long z() {
        return this.m + ((long) this.f2373o);
    }
}
