package M;

import L.b0;
import T.C0109l;
import T.I;
import p037o.C;
import p037o.C0136n;
import p048t.y;

/* JADX INFO: loaded from: classes.dex */
public final class l extends a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f1519A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public volatile boolean f1520B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f1521C;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f1522x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final long f1523y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final g f1524z;

    public l(p048t.h hVar, p048t.k kVar, C0136n c0136n, int i2, Object obj, long j2, long j3, long j4, long j5, long j6, int i3, long j7, g gVar) {
        super(hVar, kVar, c0136n, i2, obj, j2, j3, j4, j5, j6);
        this.f1522x = i3;
        this.f1523y = j7;
        this.f1524z = gVar;
    }

    @Override // M.n
    public final long a() {
        return this.f1529s + ((long) this.f1522x);
    }

    @Override // M.n
    public final boolean b() {
        return this.f1521C;
    }

    @Override // P.l
    public final void d() {
        C.d dVar = this.f1460v;
        p044r.k.h(dVar);
        if (this.f1519A == 0) {
            long j2 = this.f1523y;
            for (b0 b0Var : (b0[]) dVar.f276l) {
                if (b0Var.f1321F != j2) {
                    b0Var.f1321F = j2;
                    b0Var.f1347z = true;
                }
            }
            g gVar = this.f1524z;
            long j3 = this.f1458t;
            long j4 = j3 == -9223372036854775807L ? -9223372036854775807L : j3 - this.f1523y;
            long j5 = this.f1459u;
            ((e) gVar).a(dVar, j4, j5 != -9223372036854775807L ? j5 - this.f1523y : -9223372036854775807L);
        }
        try {
            p048t.k kVarA = this.f1484k.a(this.f1519A);
            y yVar = this.f1490r;
            C0109l c0109l = new C0109l(yVar, kVarA.f4809e, yVar.c(kVarA));
            while (!this.f1520B) {
                try {
                    int i2 = ((e) this.f1524z).f1475j.i(c0109l, e.f1474t);
                    p044r.k.g(i2 != 1);
                    if (!(i2 == 0)) {
                        break;
                    }
                } catch (Throwable th) {
                    this.f1519A = c0109l.m - this.f1484k.f4809e;
                    throw th;
                }
            }
            C0136n c0136n = this.m;
            String str = c0136n.m;
            int i3 = c0136n.f4123J;
            int i4 = c0136n.f4124K;
            if (C.j(str) && ((i3 > 1 || i4 > 1) && i3 != -1 && i4 != -1)) {
                I iB0 = dVar.b0(4);
                int i5 = i3 * i4;
                long j6 = (this.f1489q - this.f1488p) / ((long) i5);
                for (int i6 = 1; i6 < i5; i6++) {
                    iB0.c(new p044r.o(), 0, 0);
                    iB0.d(((long) i6) * j6, 0, 0, 0, null);
                }
            }
            this.f1519A = c0109l.m - this.f1484k.f4809e;
            p012e1.d.i(this.f1490r);
            this.f1521C = !this.f1520B;
        } catch (Throwable th2) {
            p012e1.d.i(this.f1490r);
            throw th2;
        }
    }

    @Override // P.l
    public final void w() {
        this.f1520B = true;
    }
}
