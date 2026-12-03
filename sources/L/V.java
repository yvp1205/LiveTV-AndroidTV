package L;

import p037o.C0144w;

/* JADX INFO: loaded from: classes.dex */
public final class V implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p048t.g f1281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E.w f1282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A.c f1283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final B.k f1284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1285e;

    public V(p048t.g gVar, T.m mVar) {
        E.w wVar = new E.w(mVar, 2);
        A.c cVar = new A.c(0);
        B.k kVar = new B.k(13);
        this.f1281a = gVar;
        this.f1282b = wVar;
        this.f1283c = cVar;
        this.f1284d = kVar;
        this.f1285e = 1048576;
    }

    @Override // L.B
    public final AbstractC0045a c(C0144w c0144w) {
        c0144w.f4172b.getClass();
        return new W(c0144w, this.f1281a, this.f1282b, this.f1283c.y(c0144w), this.f1284d, this.f1285e, false);
    }
}
