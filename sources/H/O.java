package H;

import android.net.Uri;
import java.net.DatagramSocket;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class O implements InterfaceC0009e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p048t.B f723j = new p048t.B(p000a.a.k(8000));

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public O f724k;

    @Override // H.InterfaceC0009e
    public final M A() {
        return null;
    }

    @Override // p048t.h
    public final long c(p048t.k kVar) {
        this.f723j.c(kVar);
        return -1L;
    }

    @Override // p048t.h
    public final void close() {
        this.f723j.close();
        O o2 = this.f724k;
        if (o2 != null) {
            o2.close();
        }
    }

    @Override // H.InterfaceC0009e
    public final String d() {
        int iH = h();
        p044r.k.g(iH != -1);
        int i2 = p044r.w.f4543a;
        Locale locale = Locale.US;
        return "RTP/AVP;unicast;client_port=" + iH + "-" + (iH + 1);
    }

    @Override // H.InterfaceC0009e
    public final int h() {
        DatagramSocket datagramSocket = this.f723j.f4775r;
        int localPort = datagramSocket == null ? -1 : datagramSocket.getLocalPort();
        if (localPort == -1) {
            return -1;
        }
        return localPort;
    }

    @Override // p048t.h
    public final void p(p048t.z zVar) {
        this.f723j.p(zVar);
    }

    @Override // p037o.InterfaceC0129g
    public final int read(byte[] bArr, int i2, int i3) throws p048t.A {
        try {
            return this.f723j.read(bArr, i2, i3);
        } catch (p048t.A e2) {
            if (e2.f4799j == 2002) {
                return -1;
            }
            throw e2;
        }
    }

    @Override // H.InterfaceC0009e
    public final boolean t() {
        return true;
    }

    @Override // p048t.h
    public final Uri v() {
        return this.f723j.f4774q;
    }
}
