package P1;

import K1.AbstractC0020a;
import K1.C0030k;

/* JADX INFO: loaded from: classes.dex */
public class u extends AbstractC0020a implements y1.c {
    public final y1.f m;

    public u(w1.i iVar, y1.f fVar) {
        super(iVar, true);
        this.m = fVar;
    }

    @Override // y1.c
    public final y1.c f() {
        y1.f fVar = this.m;
        if (fVar != null) {
            return fVar;
        }
        return null;
    }

    @Override // K1.T
    public final void k(Object obj) {
        w1.d dVarP = p012e1.d.p(this.m);
        if (obj instanceof C0030k) {
            obj = p012e1.d.k(((C0030k) obj).f1156a);
        }
        AbstractC0070a.g(obj, dVarP);
    }

    @Override // K1.T
    public final void l(Object obj) {
        if (obj instanceof C0030k) {
            obj = p012e1.d.k(((C0030k) obj).f1156a);
        }
        this.m.resumeWith(obj);
    }
}
