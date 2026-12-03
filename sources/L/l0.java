package L;

import p037o.C0144w;

/* JADX INFO: loaded from: classes.dex */
public abstract class l0 extends AbstractC0055k {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final AbstractC0045a f1409t;

    public l0(AbstractC0045a abstractC0045a) {
        this.f1409t = abstractC0045a;
    }

    public abstract void C(p037o.O o2);

    public final void D() {
        A(null, this.f1409t);
    }

    public void E() {
        D();
    }

    @Override // L.AbstractC0045a
    public final p037o.O h() {
        return this.f1409t.h();
    }

    @Override // L.AbstractC0045a
    public final C0144w i() {
        return this.f1409t.i();
    }

    @Override // L.AbstractC0045a
    public final boolean j() {
        return this.f1409t.j();
    }

    @Override // L.AbstractC0045a
    public final void o(p048t.z zVar) {
        this.f1402s = zVar;
        this.f1401r = p044r.w.m(null);
        E();
    }

    @Override // L.AbstractC0045a
    public void v(C0144w c0144w) {
        this.f1409t.v(c0144w);
    }

    @Override // L.AbstractC0055k
    public final C w(Object obj, C c2) {
        return B(c2);
    }

    @Override // L.AbstractC0055k
    public final long x(long j2, Object obj) {
        return j2;
    }

    @Override // L.AbstractC0055k
    public final int y(int i2, Object obj) {
        return i2;
    }

    @Override // L.AbstractC0055k
    public final void z(Object obj, AbstractC0045a abstractC0045a, p037o.O o2) {
        C(o2);
    }

    public C B(C c2) {
        return c2;
    }
}
