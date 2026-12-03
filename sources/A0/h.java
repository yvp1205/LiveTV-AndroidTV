package A0;

import T.B;
import T.C;
import T.D;
import java.math.RoundingMode;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class h implements C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f46a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f47b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f48c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f49d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f50e;

    public h(f fVar, int i2, long j2, long j3) {
        this.f46a = fVar;
        this.f47b = i2;
        this.f48c = j2;
        long j4 = (j3 - j2) / ((long) fVar.f41c);
        this.f49d = j4;
        this.f50e = a(j4);
    }

    public final long a(long j2) {
        long j3 = j2 * ((long) this.f47b);
        long j4 = this.f46a.f40b;
        int i2 = w.f4543a;
        return w.R(j3, 1000000L, j4, RoundingMode.DOWN);
    }

    @Override // T.C
    public final boolean f() {
        return true;
    }

    @Override // T.C
    public final B h(long j2) {
        f fVar = this.f46a;
        long j3 = (((long) fVar.f40b) * j2) / (((long) this.f47b) * 1000000);
        long j4 = this.f49d;
        long j5 = w.j(j3, 0L, j4 - 1);
        long j6 = ((long) fVar.f41c) * j5;
        long j7 = this.f48c;
        long jA = a(j5);
        D d2 = new D(jA, j6 + j7);
        if (jA >= j2 || j5 == j4 - 1) {
            return new B(d2, d2);
        }
        long j8 = j5 + 1;
        return new B(d2, new D(a(j8), (((long) fVar.f41c) * j8) + j7));
    }

    @Override // T.C
    public final long k() {
        return this.f50e;
    }
}
