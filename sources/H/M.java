package H;

import android.net.Uri;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class M extends p048t.c implements InterfaceC0009e {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final LinkedBlockingQueue f719n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f720o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public byte[] f721p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f722q;

    public M() {
        super(true);
        this.f720o = 8000L;
        this.f719n = new LinkedBlockingQueue();
        this.f721p = new byte[0];
        this.f722q = -1;
    }

    @Override // p048t.h
    public final long c(p048t.k kVar) {
        this.f722q = kVar.f4805a.getPort();
        return -1L;
    }

    @Override // H.InterfaceC0009e
    public final String d() {
        p044r.k.g(this.f722q != -1);
        int i2 = this.f722q;
        int i3 = this.f722q + 1;
        int i4 = p044r.w.f4543a;
        Locale locale = Locale.US;
        return "RTP/AVP/TCP;unicast;interleaved=" + i2 + "-" + i3;
    }

    @Override // H.InterfaceC0009e
    public final int h() {
        return this.f722q;
    }

    @Override // p037o.InterfaceC0129g
    public final int read(byte[] bArr, int i2, int i3) {
        if (i3 == 0) {
            return 0;
        }
        int iMin = Math.min(i3, this.f721p.length);
        System.arraycopy(this.f721p, 0, bArr, i2, iMin);
        byte[] bArr2 = this.f721p;
        this.f721p = Arrays.copyOfRange(bArr2, iMin, bArr2.length);
        if (iMin == i3) {
            return iMin;
        }
        try {
            byte[] bArr3 = (byte[]) this.f719n.poll(this.f720o, TimeUnit.MILLISECONDS);
            if (bArr3 == null) {
                return -1;
            }
            int iMin2 = Math.min(i3 - iMin, bArr3.length);
            System.arraycopy(bArr3, 0, bArr, i2 + iMin, iMin2);
            if (iMin2 < bArr3.length) {
                this.f721p = Arrays.copyOfRange(bArr3, iMin2, bArr3.length);
            }
            return iMin + iMin2;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return -1;
        }
    }

    @Override // H.InterfaceC0009e
    public final boolean t() {
        return false;
    }

    @Override // p048t.h
    public final Uri v() {
        return null;
    }

    @Override // H.InterfaceC0009e
    public final M A() {
        return this;
    }

    @Override // p048t.h
    public final void close() {
    }
}
