package L;

import p037o.C0124b;

/* JADX INFO: renamed from: L.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0049e extends AbstractC0062s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f1358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f1359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f1360f;

    public C0049e(p037o.O o2, long j2, long j3) throws C0050f {
        super(o2);
        boolean z2 = false;
        if (o2.h() != 1) {
            throw new C0050f(0);
        }
        p037o.N nM = o2.m(0, new p037o.N(), 0L);
        long jMax = Math.max(0L, j2);
        if (!nM.f3987k && jMax != 0 && !nM.f3984h) {
            throw new C0050f(1);
        }
        long jMax2 = j3 == Long.MIN_VALUE ? nM.m : Math.max(0L, j3);
        long j4 = nM.m;
        if (j4 != -9223372036854775807L) {
            long j5 = jMax2 > j4 ? j4 : jMax2;
            if (jMax > j5) {
                throw new C0050f(2, jMax, j5);
            }
            jMax2 = j5;
        }
        this.f1357c = jMax;
        this.f1358d = jMax2;
        this.f1359e = jMax2 != -9223372036854775807L ? jMax2 - jMax : -9223372036854775807L;
        if (nM.f3985i && (jMax2 == -9223372036854775807L || (j4 != -9223372036854775807L && jMax2 == j4))) {
            z2 = true;
        }
        this.f1360f = z2;
    }

    @Override // L.AbstractC0062s, p037o.O
    public final p037o.M f(int i2, p037o.M m, boolean z2) {
        this.f1431b.f(0, m, z2);
        long j2 = m.f3972e - this.f1357c;
        long j3 = this.f1359e;
        m.h(m.f3968a, m.f3969b, 0, j3 != -9223372036854775807L ? j3 - j2 : -9223372036854775807L, j2, C0124b.f4049c, false);
        return m;
    }

    @Override // L.AbstractC0062s, p037o.O
    public final p037o.N m(int i2, p037o.N n2, long j2) {
        this.f1431b.m(0, n2, 0L);
        long j3 = n2.f3991p;
        long j4 = this.f1357c;
        n2.f3991p = j3 + j4;
        n2.m = this.f1359e;
        n2.f3985i = this.f1360f;
        long j5 = n2.f3988l;
        if (j5 != -9223372036854775807L) {
            long jMax = Math.max(j5, j4);
            n2.f3988l = jMax;
            long j6 = this.f1358d;
            if (j6 != -9223372036854775807L) {
                jMax = Math.min(jMax, j6);
            }
            n2.f3988l = jMax - j4;
        }
        long jV = p044r.w.V(j4);
        long j7 = n2.f3981e;
        if (j7 != -9223372036854775807L) {
            n2.f3981e = j7 + jV;
        }
        long j8 = n2.f3982f;
        if (j8 != -9223372036854775807L) {
            n2.f3982f = j8 + jV;
        }
        return n2;
    }
}
