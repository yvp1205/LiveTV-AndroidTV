package p059z;

import S0.I;
import java.util.ArrayList;
import p037o.C0136n;
import p057y.h;

/* JADX INFO: loaded from: classes.dex */
public final class k extends m implements h {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final n f5888o;

    public k(C0136n c0136n, I i2, n nVar, ArrayList arrayList) {
        super(c0136n, i2, nVar, arrayList);
        this.f5888o = nVar;
    }

    @Override // p057y.h
    public final long a(long j2, long j3) {
        return this.f5888o.f(j2, j3);
    }

    @Override // p057y.h
    public final long b(long j2) {
        return this.f5888o.g(j2);
    }

    @Override // p059z.m
    public final String c() {
        return null;
    }

    @Override // p059z.m
    public final j e() {
        return null;
    }

    @Override // p057y.h
    public final long f(long j2, long j3) {
        return this.f5888o.e(j2, j3);
    }

    @Override // p057y.h
    public final long i(long j2, long j3) {
        return this.f5888o.c(j2, j3);
    }

    @Override // p057y.h
    public final long m(long j2, long j3) {
        n nVar = this.f5888o;
        if (nVar.f5897f != null) {
            return -9223372036854775807L;
        }
        long jB = nVar.b(j2, j3) + nVar.c(j2, j3);
        return (nVar.e(jB, j2) + nVar.g(jB)) - nVar.f5900i;
    }

    @Override // p057y.h
    public final j n(long j2) {
        return this.f5888o.h(this, j2);
    }

    @Override // p057y.h
    public final boolean r() {
        return this.f5888o.i();
    }

    @Override // p057y.h
    public final long u() {
        return this.f5888o.f5895d;
    }

    @Override // p057y.h
    public final long w(long j2) {
        return this.f5888o.d(j2);
    }

    @Override // p057y.h
    public final long y(long j2, long j3) {
        return this.f5888o.b(j2, j3);
    }

    @Override // p059z.m
    public final h d() {
        return this;
    }
}
