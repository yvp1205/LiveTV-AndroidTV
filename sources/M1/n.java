package M1;

import K1.d0;

/* JADX INFO: loaded from: classes.dex */
public final class n extends c {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f1587t;

    public n(int i2, int i3) {
        super(i2);
        this.f1587t = i3;
        if (i3 == 1) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + E1.l.a(c.class).b() + " instead").toString());
        }
        if (i2 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i2 + " was specified").toString());
    }

    @Override // M1.c, M1.t
    public final Object h(Object obj) {
        u1.g gVar = u1.g.f4924a;
        if (this.f1587t == 3) {
            Object objH = super.h(obj);
            return (!(objH instanceof i) || (objH instanceof h)) ? objH : gVar;
        }
        Object obj2 = e.f1565d;
        k kVar = (k) c.f1555o.get(this);
        while (true) {
            long andIncrement = c.f1552k.getAndIncrement(this);
            long j2 = 1152921504606846975L & andIncrement;
            boolean zO = o(andIncrement, false);
            int i2 = e.f1563b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            if (kVar.f1911c != j4) {
                k kVarA = c.a(this, j4, kVar);
                if (kVarA != null) {
                    kVar = kVarA;
                } else if (zO) {
                    return new h(l());
                }
            }
            int iC = c.c(this, kVar, i3, obj, j2, obj2, zO);
            if (iC == 0) {
                kVar.a();
                return gVar;
            }
            if (iC == 1) {
                return gVar;
            }
            if (iC == 2) {
                if (zO) {
                    kVar.h();
                    return new h(l());
                }
                d0 d0Var = obj2 instanceof d0 ? (d0) obj2 : null;
                if (d0Var != null) {
                    d0Var.a(kVar, i3 + i2);
                }
                g((kVar.f1911c * j3) + ((long) i3));
                return gVar;
            }
            if (iC == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iC == 4) {
                if (j2 < c.f1553l.get(this)) {
                    kVar.a();
                }
                return new h(l());
            }
            if (iC == 5) {
                kVar.a();
            }
        }
    }

    @Override // M1.c
    public final boolean q() {
        return this.f1587t == 2;
    }
}
