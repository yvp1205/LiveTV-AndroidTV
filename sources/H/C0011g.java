package H;

import T.C0109l;
import android.os.Handler;

/* JADX INFO: renamed from: H.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0011g implements P.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f751j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final z f752k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final E.w f753l;
    public final C.d m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final InterfaceC0008d f755o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public InterfaceC0009e f756p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public C0012h f757q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C0109l f758r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile boolean f759s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile long f761u;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Handler f754n = p044r.w.m(null);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile long f760t = -9223372036854775807L;

    public C0011g(int i2, z zVar, E.w wVar, C.d dVar, InterfaceC0008d interfaceC0008d) {
        this.f751j = i2;
        this.f752k = zVar;
        this.f753l = wVar;
        this.m = dVar;
        this.f755o = interfaceC0008d;
    }

    @Override // P.l
    public final void d() {
        if (this.f759s) {
            this.f759s = false;
        }
        try {
            if (this.f756p == null) {
                InterfaceC0009e interfaceC0009eI = this.f755o.i(this.f751j);
                this.f756p = interfaceC0009eI;
                this.f754n.post(new RunnableC0010f(this, interfaceC0009eI.d(), this.f756p, 0));
                InterfaceC0009e interfaceC0009e = this.f756p;
                interfaceC0009e.getClass();
                this.f758r = new C0109l(interfaceC0009e, 0L, -1L);
                C0012h c0012h = new C0012h(this.f752k.f867a, this.f751j);
                this.f757q = c0012h;
                c0012h.c(this.m);
            }
            while (!this.f759s) {
                if (this.f760t != -9223372036854775807L) {
                    C0012h c0012h2 = this.f757q;
                    c0012h2.getClass();
                    c0012h2.a(this.f761u, this.f760t);
                    this.f760t = -9223372036854775807L;
                }
                C0012h c0012h3 = this.f757q;
                c0012h3.getClass();
                C0109l c0109l = this.f758r;
                c0109l.getClass();
                if (c0012h3.i(c0109l, new T.s()) == -1) {
                    break;
                }
            }
            this.f759s = false;
        } finally {
            InterfaceC0009e interfaceC0009e2 = this.f756p;
            interfaceC0009e2.getClass();
            if (interfaceC0009e2.t()) {
                p012e1.d.i(this.f756p);
                this.f756p = null;
            }
        }
    }

    @Override // P.l
    public final void w() {
        this.f759s = true;
    }
}
