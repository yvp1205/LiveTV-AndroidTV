package L;

import java.util.List;
import p037o.C0136n;

/* JADX INFO: loaded from: classes.dex */
public final class J implements O.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O.t f1197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p037o.P f1198b;

    public J(O.t tVar, p037o.P p2) {
        this.f1197a = tVar;
        this.f1198b = p2;
    }

    @Override // O.t
    public final int a(C0136n c0136n) {
        return this.f1197a.u(this.f1198b.a(c0136n));
    }

    @Override // O.t
    public final void b(boolean z2) {
        this.f1197a.b(z2);
    }

    @Override // O.t
    public final C0136n c(int i2) {
        return this.f1198b.f3996d[this.f1197a.e(i2)];
    }

    @Override // O.t
    public final void d() {
        this.f1197a.d();
    }

    @Override // O.t
    public final int e(int i2) {
        return this.f1197a.e(i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J)) {
            return false;
        }
        J j2 = (J) obj;
        return this.f1197a.equals(j2.f1197a) && this.f1198b.equals(j2.f1198b);
    }

    @Override // O.t
    public final int f(long j2, List list) {
        return this.f1197a.f(j2, list);
    }

    @Override // O.t
    public final boolean g(long j2, M.f fVar, List list) {
        return this.f1197a.g(j2, fVar, list);
    }

    @Override // O.t
    public final void h(long j2, long j3, long j4, List list, M.o[] oVarArr) {
        this.f1197a.h(j2, j3, j4, list, oVarArr);
    }

    public final int hashCode() {
        return this.f1197a.hashCode() + ((this.f1198b.hashCode() + 527) * 31);
    }

    @Override // O.t
    public final boolean i(long j2, int i2) {
        return this.f1197a.i(j2, i2);
    }

    @Override // O.t
    public final void j() {
        this.f1197a.j();
    }

    @Override // O.t
    public final int k() {
        return this.f1197a.k();
    }

    @Override // O.t
    public final p037o.P l() {
        return this.f1198b;
    }

    @Override // O.t
    public final int length() {
        return this.f1197a.length();
    }

    @Override // O.t
    public final C0136n m() {
        return this.f1198b.f3996d[this.f1197a.k()];
    }

    @Override // O.t
    public final int n() {
        return this.f1197a.n();
    }

    @Override // O.t
    public final int o() {
        return this.f1197a.o();
    }

    @Override // O.t
    public final void p(float f2) {
        this.f1197a.p(f2);
    }

    @Override // O.t
    public final Object q() {
        return this.f1197a.q();
    }

    @Override // O.t
    public final void r() {
        this.f1197a.r();
    }

    @Override // O.t
    public final boolean s(long j2, int i2) {
        return this.f1197a.s(j2, i2);
    }

    @Override // O.t
    public final void t() {
        this.f1197a.t();
    }

    @Override // O.t
    public final int u(int i2) {
        return this.f1197a.u(i2);
    }
}
