package H;

import L.AbstractC0045a;
import L.g0;
import android.net.Uri;
import java.util.ArrayList;
import javax.net.SocketFactory;
import p037o.AbstractC0145x;
import p037o.C0141t;
import p037o.C0144w;

/* JADX INFO: loaded from: classes.dex */
public final class y extends AbstractC0045a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final B.k f858q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f859r = "AndroidXMedia3/1.5.1";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Uri f860s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final SocketFactory f861t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f862u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f863v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f864w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f865x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public C0144w f866y;

    static {
        AbstractC0145x.a("media3.exoplayer.rtsp");
    }

    public y(C0144w c0144w, B.k kVar, SocketFactory socketFactory) {
        this.f866y = c0144w;
        this.f858q = kVar;
        C0141t c0141t = c0144w.f4172b;
        c0141t.getClass();
        this.f860s = c0141t.f4165a;
        this.f861t = socketFactory;
        this.f862u = -9223372036854775807L;
        this.f865x = true;
    }

    @Override // L.AbstractC0045a
    public final L.A b(L.C c2, P.e eVar, long j2) {
        return new v(eVar, this.f858q, this.f860s, new A.c(this, 12), this.f859r, this.f861t);
    }

    @Override // L.AbstractC0045a
    public final synchronized C0144w i() {
        return this.f866y;
    }

    @Override // L.AbstractC0045a
    public final void o(p048t.z zVar) {
        w();
    }

    @Override // L.AbstractC0045a
    public final void q(L.A a2) {
        v vVar = (v) a2;
        ArrayList arrayList = vVar.f844n;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            u uVar = (u) arrayList.get(i2);
            if (!uVar.f834e) {
                uVar.f831b.e(null);
                uVar.f832c.x();
                uVar.f834e = true;
            }
        }
        p044r.w.g(vVar.m);
        vVar.f836A = true;
    }

    @Override // L.AbstractC0045a
    public final synchronized void v(C0144w c0144w) {
        this.f866y = c0144w;
    }

    public final void w() {
        p037o.O g0Var = new g0(this.f862u, this.f863v, this.f864w, i());
        if (this.f865x) {
            g0Var = new w(g0Var, 0);
        }
        p(g0Var);
    }

    @Override // L.AbstractC0045a
    public final void k() {
    }

    @Override // L.AbstractC0045a
    public final void s() {
    }
}
