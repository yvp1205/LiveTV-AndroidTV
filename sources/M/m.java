package M;

import T.C;
import T.C0109l;
import p037o.C0136n;
import p048t.y;

/* JADX INFO: loaded from: classes.dex */
public final class m extends f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final g f1525s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C.d f1526t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f1527u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public volatile boolean f1528v;

    public m(p048t.h hVar, p048t.k kVar, C0136n c0136n, int i2, Object obj, g gVar) {
        super(hVar, kVar, 2, c0136n, i2, obj, -9223372036854775807L, -9223372036854775807L);
        this.f1525s = gVar;
    }

    @Override // P.l
    public final void d() {
        if (this.f1527u == 0) {
            ((e) this.f1525s).a(this.f1526t, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            p048t.k kVarA = this.f1484k.a(this.f1527u);
            y yVar = this.f1490r;
            C0109l c0109l = new C0109l(yVar, kVarA.f4809e, yVar.c(kVarA));
            while (!this.f1528v) {
                try {
                    int i2 = ((e) this.f1525s).f1475j.i(c0109l, e.f1474t);
                    boolean z2 = false;
                    p044r.k.g(i2 != 1);
                    if (i2 == 0) {
                        z2 = true;
                    }
                    if (!z2) {
                        break;
                    }
                } catch (Throwable th) {
                    this.f1527u = c0109l.m - this.f1484k.f4809e;
                    C c2 = ((e) this.f1525s).f1481q;
                    throw th;
                }
            }
            this.f1527u = c0109l.m - this.f1484k.f4809e;
            C c3 = ((e) this.f1525s).f1481q;
            p012e1.d.i(this.f1490r);
        } catch (Throwable th2) {
            p012e1.d.i(this.f1490r);
            throw th2;
        }
    }

    @Override // P.l
    public final void w() {
        this.f1528v = true;
    }
}
