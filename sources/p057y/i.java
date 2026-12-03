package p057y;

import L.C0046b;
import M.g;
import p044r.k;
import p059z.b;
import p059z.m;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f5741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f5742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f5743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f5744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f5745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f5746f;

    public i(long j2, m mVar, b bVar, g gVar, long j3, h hVar) {
        this.f5745e = j2;
        this.f5742b = mVar;
        this.f5743c = bVar;
        this.f5746f = j3;
        this.f5741a = gVar;
        this.f5744d = hVar;
    }

    public final i a(long j2, m mVar) throws C0046b {
        long jA;
        long jA2;
        h hVarD = this.f5742b.d();
        h hVarD2 = mVar.d();
        if (hVarD == null) {
            return new i(j2, mVar, this.f5743c, this.f5741a, this.f5746f, hVarD);
        }
        if (!hVarD.r()) {
            return new i(j2, mVar, this.f5743c, this.f5741a, this.f5746f, hVarD2);
        }
        long jW = hVarD.w(j2);
        if (jW == 0) {
            return new i(j2, mVar, this.f5743c, this.f5741a, this.f5746f, hVarD2);
        }
        k.h(hVarD2);
        long jU = hVarD.u();
        long jB = hVarD.b(jU);
        long j3 = jW + jU;
        long j4 = j3 - 1;
        long jF = hVarD.f(j4, j2) + hVarD.b(j4);
        long jU2 = hVarD2.u();
        long jB2 = hVarD2.b(jU2);
        long j5 = this.f5746f;
        if (jF != jB2) {
            if (jF < jB2) {
                throw new C0046b();
            }
            if (jB2 < jB) {
                jA2 = j5 - (hVarD2.a(jB, j2) - jU);
            } else {
                jA = hVarD.a(jB2, j2) - jU2;
            }
            return new i(j2, mVar, this.f5743c, this.f5741a, jA2, hVarD2);
        }
        jA = j3 - jU2;
        jA2 = jA + j5;
        return new i(j2, mVar, this.f5743c, this.f5741a, jA2, hVarD2);
    }

    public final long b(long j2) {
        h hVar = this.f5744d;
        k.h(hVar);
        return hVar.i(this.f5745e, j2) + this.f5746f;
    }

    public final long c(long j2) {
        long jB = b(j2);
        h hVar = this.f5744d;
        k.h(hVar);
        return (hVar.y(this.f5745e, j2) + jB) - 1;
    }

    public final long d() {
        h hVar = this.f5744d;
        k.h(hVar);
        return hVar.w(this.f5745e);
    }

    public final long e(long j2) {
        long jF = f(j2);
        h hVar = this.f5744d;
        k.h(hVar);
        return hVar.f(j2 - this.f5746f, this.f5745e) + jF;
    }

    public final long f(long j2) {
        h hVar = this.f5744d;
        k.h(hVar);
        return hVar.b(j2 - this.f5746f);
    }

    public final boolean g(long j2, long j3) {
        h hVar = this.f5744d;
        k.h(hVar);
        return hVar.r() || j3 == -9223372036854775807L || e(j2) <= j3;
    }
}
