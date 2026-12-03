package L;

import p037o.C0124b;
import p037o.C0141t;
import p037o.C0144w;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends AbstractC0062s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1398c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f1399d;

    public j0(p037o.O o2, C0144w c0144w) {
        super(o2);
        this.f1399d = c0144w;
    }

    @Override // L.AbstractC0062s, p037o.O
    public p037o.M f(int i2, p037o.M m, boolean z2) {
        switch (this.f1398c) {
            case 1:
                p037o.O o2 = this.f1431b;
                p037o.M mF = o2.f(i2, m, z2);
                if (o2.m(mF.f3970c, (p037o.N) this.f1399d, 0L).a()) {
                    mF.h(m.f3968a, m.f3969b, m.f3970c, m.f3971d, m.f3972e, C0124b.f4049c, true);
                } else {
                    mF.f3973f = true;
                }
                return mF;
            default:
                return super.f(i2, m, z2);
        }
    }

    @Override // L.AbstractC0062s, p037o.O
    public p037o.N m(int i2, p037o.N n2, long j2) {
        switch (this.f1398c) {
            case 0:
                super.m(i2, n2, j2);
                C0144w c0144w = (C0144w) this.f1399d;
                n2.f3979c = c0144w;
                C0141t c0141t = c0144w.f4172b;
                n2.getClass();
                return n2;
            default:
                return super.m(i2, n2, j2);
        }
    }

    public j0(p037o.O o2) {
        super(o2);
        this.f1399d = new p037o.N();
    }
}
