package H;

import T.C0108k;

/* JADX INFO: loaded from: classes.dex */
public final class E implements T.p, T.q, p057y.h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f670j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f671k;

    public /* synthetic */ E(long j2, Object obj) {
        this.f670j = j2;
        this.f671k = obj;
    }

    @Override // T.p
    public void B(byte[] bArr, int i2, int i3) {
        ((T.p) this.f671k).B(bArr, i2, i3);
    }

    @Override // T.p
    public void C(int i2) {
        ((T.p) this.f671k).C(i2);
    }

    @Override // T.q
    public T.I E(int i2, int i3) {
        return ((T.q) this.f671k).E(i2, i3);
    }

    @Override // p057y.h
    public long a(long j2, long j3) {
        return p044r.w.e(((C0108k) this.f671k).f2367e, j2 + this.f670j, true);
    }

    @Override // p057y.h
    public long b(long j2) {
        return ((C0108k) this.f671k).f2367e[(int) j2] - this.f670j;
    }

    @Override // T.p
    public int e(int i2) {
        return ((T.p) this.f671k).e(i2);
    }

    @Override // p057y.h
    public long f(long j2, long j3) {
        return ((C0108k) this.f671k).f2366d[(int) j2];
    }

    @Override // T.p
    public boolean g(byte[] bArr, int i2, int i3, boolean z2) {
        return ((T.p) this.f671k).g(bArr, 0, i3, z2);
    }

    @Override // T.p
    public long getLength() {
        return ((T.p) this.f671k).getLength() - this.f670j;
    }

    @Override // T.p
    public long getPosition() {
        return ((T.p) this.f671k).getPosition() - this.f670j;
    }

    @Override // p057y.h
    public long i(long j2, long j3) {
        return 0L;
    }

    @Override // T.p
    public int j(byte[] bArr, int i2, int i3) {
        return ((T.p) this.f671k).j(bArr, i2, i3);
    }

    @Override // T.q
    public void k() {
        ((T.q) this.f671k).k();
    }

    @Override // p057y.h
    public long m(long j2, long j3) {
        return -9223372036854775807L;
    }

    @Override // p057y.h
    public p059z.j n(long j2) {
        C0108k c0108k = (C0108k) this.f671k;
        int i2 = (int) j2;
        return new p059z.j(c0108k.f2365c[i2], c0108k.f2364b[i2], null);
    }

    @Override // T.p
    public void o() {
        ((T.p) this.f671k).o();
    }

    @Override // T.p
    public void q(int i2) {
        ((T.p) this.f671k).q(i2);
    }

    @Override // p057y.h
    public boolean r() {
        return true;
    }

    @Override // p037o.InterfaceC0129g
    public int read(byte[] bArr, int i2, int i3) {
        return ((T.p) this.f671k).read(bArr, i2, i3);
    }

    @Override // T.p
    public void readFully(byte[] bArr, int i2, int i3) {
        ((T.p) this.f671k).readFully(bArr, i2, i3);
    }

    @Override // T.q
    public void s(T.C c2) {
        ((T.q) this.f671k).s(new p003b0.c(this, c2, c2));
    }

    @Override // p057y.h
    public long u() {
        return 0L;
    }

    @Override // p057y.h
    public long w(long j2) {
        return ((C0108k) this.f671k).f2363a;
    }

    @Override // T.p
    public boolean x(byte[] bArr, int i2, int i3, boolean z2) {
        return ((T.p) this.f671k).x(bArr, i2, i3, z2);
    }

    @Override // p057y.h
    public long y(long j2, long j3) {
        return ((C0108k) this.f671k).f2363a;
    }

    @Override // T.p
    public long z() {
        return ((T.p) this.f671k).z() - this.f670j;
    }

    public /* synthetic */ E(Object obj, long j2) {
        this.f671k = obj;
        this.f670j = j2;
    }

    public E(T.p pVar, long j2) {
        this.f671k = pVar;
        p044r.k.c(pVar.getPosition() >= j2);
        this.f670j = j2;
    }
}
