package p048t;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class B extends c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f4771n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final byte[] f4772o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final DatagramPacket f4773p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Uri f4774q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public DatagramSocket f4775r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public MulticastSocket f4776s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public InetAddress f4777t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4778u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4779v;

    public B(int i2) {
        super(true);
        this.f4771n = i2;
        byte[] bArr = new byte[2000];
        this.f4772o = bArr;
        this.f4773p = new DatagramPacket(bArr, 0, 2000);
    }

    @Override // p048t.h
    public final long c(k kVar) {
        Uri uri = kVar.f4805a;
        this.f4774q = uri;
        String host = uri.getHost();
        host.getClass();
        int port = this.f4774q.getPort();
        f();
        try {
            this.f4777t = InetAddress.getByName(host);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f4777t, port);
            if (this.f4777t.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f4776s = multicastSocket;
                multicastSocket.joinGroup(this.f4777t);
                this.f4775r = this.f4776s;
            } else {
                this.f4775r = new DatagramSocket(inetSocketAddress);
            }
            this.f4775r.setSoTimeout(this.f4771n);
            this.f4778u = true;
            i(kVar);
            return -1L;
        } catch (IOException e2) {
            throw new A(e2, 2001);
        } catch (SecurityException e3) {
            throw new A(e3, 2006);
        }
    }

    @Override // p048t.h
    public final void close() {
        this.f4774q = null;
        MulticastSocket multicastSocket = this.f4776s;
        if (multicastSocket != null) {
            try {
                InetAddress inetAddress = this.f4777t;
                inetAddress.getClass();
                multicastSocket.leaveGroup(inetAddress);
            } catch (IOException unused) {
            }
            this.f4776s = null;
        }
        DatagramSocket datagramSocket = this.f4775r;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f4775r = null;
        }
        this.f4777t = null;
        this.f4779v = 0;
        if (this.f4778u) {
            this.f4778u = false;
            b();
        }
    }

    @Override // p037o.InterfaceC0129g
    public final int read(byte[] bArr, int i2, int i3) throws A {
        if (i3 == 0) {
            return 0;
        }
        int i4 = this.f4779v;
        DatagramPacket datagramPacket = this.f4773p;
        if (i4 == 0) {
            try {
                DatagramSocket datagramSocket = this.f4775r;
                datagramSocket.getClass();
                datagramSocket.receive(datagramPacket);
                int length = datagramPacket.getLength();
                this.f4779v = length;
                a(length);
            } catch (SocketTimeoutException e2) {
                throw new A(e2, 2002);
            } catch (IOException e3) {
                throw new A(e3, 2001);
            }
        }
        int length2 = datagramPacket.getLength();
        int i5 = this.f4779v;
        int iMin = Math.min(i5, i3);
        System.arraycopy(this.f4772o, length2 - i5, bArr, i2, iMin);
        this.f4779v -= iMin;
        return iMin;
    }

    @Override // p048t.h
    public final Uri v() {
        return this.f4774q;
    }
}
