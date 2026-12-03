package L;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P.e f1301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p044r.o f1303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public X f1304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public X f1305e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public X f1306f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f1307g;

    public Y(P.e eVar) {
        this.f1301a = eVar;
        int i2 = eVar.f1803b;
        this.f1302b = i2;
        this.f1303c = new p044r.o(32);
        X x2 = new X(0L, i2);
        this.f1304d = x2;
        this.f1305e = x2;
        this.f1306f = x2;
    }

    public static X d(X x2, long j2, ByteBuffer byteBuffer, int i2) {
        while (j2 >= x2.f1299k) {
            x2 = (X) x2.m;
        }
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (x2.f1299k - j2));
            P.a aVar = (P.a) x2.f1300l;
            byteBuffer.put(aVar.f1794a, ((int) (j2 - x2.f1298j)) + aVar.f1795b, iMin);
            i2 -= iMin;
            j2 += (long) iMin;
            if (j2 == x2.f1299k) {
                x2 = (X) x2.m;
            }
        }
        return x2;
    }

    public static X e(X x2, long j2, byte[] bArr, int i2) {
        while (j2 >= x2.f1299k) {
            x2 = (X) x2.m;
        }
        int i3 = i2;
        while (i3 > 0) {
            int iMin = Math.min(i3, (int) (x2.f1299k - j2));
            P.a aVar = (P.a) x2.f1300l;
            System.arraycopy(aVar.f1794a, ((int) (j2 - x2.f1298j)) + aVar.f1795b, bArr, i2 - i3, iMin);
            i3 -= iMin;
            j2 += (long) iMin;
            if (j2 == x2.f1299k) {
                x2 = (X) x2.m;
            }
        }
        return x2;
    }

    public static X f(X x2, p050u.f fVar, D.g gVar, p044r.o oVar) {
        if (fVar.g(1073741824)) {
            long j2 = gVar.f450b;
            int iA = 1;
            oVar.D(1);
            X xE = e(x2, j2, oVar.f4528a, 1);
            long j3 = j2 + 1;
            byte b2 = oVar.f4528a[0];
            boolean z2 = (b2 & 128) != 0;
            int i2 = b2 & 127;
            p050u.b bVar = fVar.m;
            byte[] bArr = bVar.f4863a;
            if (bArr == null) {
                bVar.f4863a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            x2 = e(xE, j3, bVar.f4863a, i2);
            long j4 = j3 + ((long) i2);
            if (z2) {
                oVar.D(2);
                x2 = e(x2, j4, oVar.f4528a, 2);
                j4 += 2;
                iA = oVar.A();
            }
            int[] iArr = bVar.f4866d;
            if (iArr == null || iArr.length < iA) {
                iArr = new int[iA];
            }
            int[] iArr2 = bVar.f4867e;
            if (iArr2 == null || iArr2.length < iA) {
                iArr2 = new int[iA];
            }
            if (z2) {
                int i3 = iA * 6;
                oVar.D(i3);
                x2 = e(x2, j4, oVar.f4528a, i3);
                j4 += (long) i3;
                oVar.G(0);
                for (int i4 = 0; i4 < iA; i4++) {
                    iArr[i4] = oVar.A();
                    iArr2[i4] = oVar.y();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = gVar.f449a - ((int) (j4 - gVar.f450b));
            }
            T.H h2 = (T.H) gVar.f451c;
            int i5 = p044r.w.f4543a;
            byte[] bArr2 = h2.f2278b;
            byte[] bArr3 = bVar.f4863a;
            int i6 = h2.f2277a;
            int i7 = h2.f2279c;
            int i8 = h2.f2280d;
            bVar.f4868f = iA;
            bVar.f4866d = iArr;
            bVar.f4867e = iArr2;
            bVar.f4864b = bArr2;
            bVar.f4863a = bArr3;
            bVar.f4865c = i6;
            bVar.f4869g = i7;
            bVar.f4870h = i8;
            MediaCodec.CryptoInfo cryptoInfo = bVar.f4871i;
            cryptoInfo.numSubSamples = iA;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = i6;
            if (p044r.w.f4543a >= 24) {
                p031l1.n nVar = bVar.f4872j;
                nVar.getClass();
                MediaCodec.CryptoInfo.Pattern pattern = (MediaCodec.CryptoInfo.Pattern) nVar.f3666k;
                pattern.set(i7, i8);
                ((MediaCodec.CryptoInfo) nVar.f3665j).setPattern(pattern);
            }
            long j5 = gVar.f450b;
            int i9 = (int) (j4 - j5);
            gVar.f450b = j5 + ((long) i9);
            gVar.f449a -= i9;
        }
        if (!fVar.g(268435456)) {
            fVar.j(gVar.f449a);
            return d(x2, gVar.f450b, fVar.f4874n, gVar.f449a);
        }
        oVar.D(4);
        X xE2 = e(x2, gVar.f450b, oVar.f4528a, 4);
        int iY = oVar.y();
        gVar.f450b += 4;
        gVar.f449a -= 4;
        fVar.j(iY);
        X xD = d(xE2, gVar.f450b, fVar.f4874n, iY);
        gVar.f450b += (long) iY;
        int i10 = gVar.f449a - iY;
        gVar.f449a = i10;
        ByteBuffer byteBuffer = fVar.f4877q;
        if (byteBuffer == null || byteBuffer.capacity() < i10) {
            fVar.f4877q = ByteBuffer.allocate(i10);
        } else {
            fVar.f4877q.clear();
        }
        return d(xD, gVar.f450b, fVar.f4877q, gVar.f449a);
    }

    public final void a(X x2) {
        if (((P.a) x2.f1300l) == null) {
            return;
        }
        P.e eVar = this.f1301a;
        synchronized (eVar) {
            X x3 = x2;
            while (x3 != null) {
                try {
                    P.a[] aVarArr = eVar.f1807f;
                    int i2 = eVar.f1806e;
                    eVar.f1806e = i2 + 1;
                    P.a aVar = (P.a) x3.f1300l;
                    aVar.getClass();
                    aVarArr[i2] = aVar;
                    eVar.f1805d--;
                    x3 = (X) x3.m;
                    if (x3 == null || ((P.a) x3.f1300l) == null) {
                        x3 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            eVar.notifyAll();
        }
        x2.f1300l = null;
        x2.m = null;
    }

    public final void b(long j2) {
        X x2;
        if (j2 == -1) {
            return;
        }
        while (true) {
            x2 = this.f1304d;
            if (j2 < x2.f1299k) {
                break;
            }
            P.e eVar = this.f1301a;
            P.a aVar = (P.a) x2.f1300l;
            synchronized (eVar) {
                P.a[] aVarArr = eVar.f1807f;
                int i2 = eVar.f1806e;
                eVar.f1806e = i2 + 1;
                aVarArr[i2] = aVar;
                eVar.f1805d--;
                eVar.notifyAll();
            }
            X x3 = this.f1304d;
            x3.f1300l = null;
            X x4 = (X) x3.m;
            x3.m = null;
            this.f1304d = x4;
        }
        if (this.f1305e.f1298j < x2.f1298j) {
            this.f1305e = x2;
        }
    }

    public final int c(int i2) {
        P.a aVar;
        X x2 = this.f1306f;
        if (((P.a) x2.f1300l) == null) {
            P.e eVar = this.f1301a;
            synchronized (eVar) {
                try {
                    int i3 = eVar.f1805d + 1;
                    eVar.f1805d = i3;
                    int i4 = eVar.f1806e;
                    if (i4 > 0) {
                        P.a[] aVarArr = eVar.f1807f;
                        int i5 = i4 - 1;
                        eVar.f1806e = i5;
                        aVar = aVarArr[i5];
                        aVar.getClass();
                        eVar.f1807f[eVar.f1806e] = null;
                    } else {
                        P.a aVar2 = new P.a(new byte[eVar.f1803b], 0);
                        P.a[] aVarArr2 = eVar.f1807f;
                        if (i3 > aVarArr2.length) {
                            eVar.f1807f = (P.a[]) Arrays.copyOf(aVarArr2, aVarArr2.length * 2);
                        }
                        aVar = aVar2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            X x3 = new X(this.f1306f.f1299k, this.f1302b);
            x2.f1300l = aVar;
            x2.m = x3;
        }
        return Math.min(i2, (int) (this.f1306f.f1299k - this.f1307g));
    }
}
