package H;

import S0.Z;
import java.io.Closeable;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class C implements Closeable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Charset f661p = StandardCharsets.UTF_8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C.d f662j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final P.p f663k = new P.p("ExoPlayer:RtspMessageChannel:ReceiverLoader");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Map f664l = Collections.synchronizedMap(new HashMap());
    public B m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Socket f665n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile boolean f666o;

    public C(C.d dVar) {
        this.f662j = dVar;
    }

    public final void a(Socket socket) {
        this.f665n = socket;
        this.m = new B(this, socket.getOutputStream());
        this.f663k.f(new A(this, socket.getInputStream()), new B.k(this, 8), 0);
    }

    public final void b(Z z2) {
        p044r.k.h(this.m);
        B b2 = this.m;
        b2.getClass();
        b2.f660l.post(new B.p(b2, new P1.x(F.f679h).b(z2).getBytes(f661p), z2, 3));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f666o) {
            return;
        }
        try {
            B b2 = this.m;
            if (b2 != null) {
                b2.close();
            }
            this.f663k.e(null);
            Socket socket = this.f665n;
            if (socket != null) {
                socket.close();
            }
        } finally {
            this.f666o = true;
        }
    }
}
