package H;

import S0.e0;
import android.net.Uri;
import android.util.SparseArray;
import java.io.Closeable;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.Locale;
import javax.net.SocketFactory;

/* JADX INFO: loaded from: classes.dex */
public final class q implements Closeable {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f805A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f806B;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final A.c f807j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final A.c f808k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f809l;
    public final SocketFactory m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayDeque f810n = new ArrayDeque();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final SparseArray f811o = new SparseArray();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p f812p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Uri f813q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C f814r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public D f815s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f816t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f817u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public RunnableC0019o f818v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public p044r.n f819w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f820x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f821y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f822z;

    public q(A.c cVar, A.c cVar2, String str, Uri uri, SocketFactory socketFactory) {
        this.f807j = cVar;
        this.f808k = cVar2;
        this.f809l = str;
        this.m = socketFactory;
        p pVar = new p();
        pVar.f804l = this;
        this.f812p = pVar;
        this.f813q = F.f(uri);
        this.f814r = new C(new C.d(this));
        this.f817u = 60000L;
        this.f815s = F.d(uri);
        this.f806B = -9223372036854775807L;
        this.f820x = -1;
    }

    public static void a(q qVar, B.y yVar) {
        qVar.getClass();
        if (qVar.f821y) {
            qVar.f808k.F(yVar);
            return;
        }
        A.c cVar = qVar.f807j;
        String message = yVar.getMessage();
        if (message == null) {
            message = "";
        }
        cVar.I(message, yVar);
    }

    public final void b() {
        long jV;
        t tVar = (t) this.f810n.pollFirst();
        if (tVar == null) {
            v vVar = (v) this.f808k.f1k;
            long j2 = vVar.f853w;
            if (j2 != -9223372036854775807L) {
                jV = p044r.w.V(j2);
            } else {
                long j3 = vVar.f854x;
                jV = j3 != -9223372036854775807L ? p044r.w.V(j3) : 0L;
            }
            vVar.m.e(jV);
            return;
        }
        Uri uri = tVar.f827b.f752k.f868b;
        p044r.k.h(tVar.f828c);
        String str = tVar.f828c;
        String str2 = this.f816t;
        p pVar = this.f812p;
        ((q) pVar.f804l).f820x = 0;
        S0.r.c("Transport", str);
        pVar.h(pVar.e(10, str2, e0.b(1, new Object[]{"Transport", str}, null), uri));
    }

    public final Socket c(Uri uri) {
        p044r.k.c(uri.getHost() != null);
        int port = uri.getPort() > 0 ? uri.getPort() : 554;
        String host = uri.getHost();
        host.getClass();
        return this.m.createSocket(host, port);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        RunnableC0019o runnableC0019o = this.f818v;
        if (runnableC0019o != null) {
            runnableC0019o.close();
            this.f818v = null;
            Uri uri = this.f813q;
            String str = this.f816t;
            str.getClass();
            p pVar = this.f812p;
            q qVar = (q) pVar.f804l;
            int i2 = qVar.f820x;
            if (i2 != -1 && i2 != 0) {
                qVar.f820x = 0;
                pVar.h(pVar.e(12, str, e0.f2199p, uri));
            }
        }
        this.f814r.close();
    }

    public final void d(long j2) {
        if (this.f820x == 2 && !this.f805A) {
            Uri uri = this.f813q;
            String str = this.f816t;
            str.getClass();
            p pVar = this.f812p;
            q qVar = (q) pVar.f804l;
            p044r.k.g(qVar.f820x == 2);
            pVar.h(pVar.e(5, str, e0.f2199p, uri));
            qVar.f805A = true;
        }
        this.f806B = j2;
    }

    public final void e(long j2) {
        Uri uri = this.f813q;
        String str = this.f816t;
        str.getClass();
        p pVar = this.f812p;
        int i2 = ((q) pVar.f804l).f820x;
        p044r.k.g(i2 == 1 || i2 == 2);
        H h2 = H.f684c;
        Object[] objArr = {Double.valueOf(j2 / 1000.0d)};
        int i3 = p044r.w.f4543a;
        pVar.h(pVar.e(6, str, e0.b(1, new Object[]{"Range", String.format(Locale.US, "npt=%.3f-", objArr)}, null), uri));
    }
}
