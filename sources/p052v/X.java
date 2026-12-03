package p052v;

import A.g;
import L.C;
import L.C0064u;
import L.I;
import android.util.Pair;
import java.io.IOException;
import w.c;

/* JADX INFO: loaded from: classes.dex */
public final class X implements I, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z f5108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0 f5109b;

    public X(a0 a0Var, Z z2) {
        this.f5109b = a0Var;
        this.f5108a = z2;
    }

    @Override // L.I
    public final void A(int i2, C c2, I.g gVar) {
        Pair pairA = a(i2, c2);
        if (pairA != null) {
            this.f5109b.f5129i.c(new U(this, pairA, gVar, 0));
        }
    }

    @Override // L.I
    public final void B(int i2, C c2, I.g gVar) {
        Pair pairA = a(i2, c2);
        if (pairA != null) {
            this.f5109b.f5129i.c(new U(this, pairA, gVar, 1));
        }
    }

    public final Pair a(int i2, C c2) {
        C cA;
        Z z2 = this.f5108a;
        C c3 = null;
        if (c2 != null) {
            int i3 = 0;
            while (true) {
                if (i3 >= z2.f5115c.size()) {
                    cA = null;
                    break;
                }
                if (((C) z2.f5115c.get(i3)).f1183d == c2.f1183d) {
                    Object obj = c2.f1180a;
                    Object obj2 = z2.f5114b;
                    int i4 = f0.f5190k;
                    cA = c2.a(Pair.create(obj2, obj));
                    break;
                }
                i3++;
            }
            if (cA == null) {
                return null;
            }
            c3 = cA;
        }
        return Pair.create(Integer.valueOf(i2 + z2.f5116d), c3);
    }

    @Override // L.I
    public final void g(int i2, C c2, final C0064u c0064u, final I.g gVar, final IOException iOException, final boolean z2) {
        final Pair pairA = a(i2, c2);
        if (pairA != null) {
            this.f5109b.f5129i.c(new Runnable() { // from class: v.W
                @Override // java.lang.Runnable
                public final void run() {
                    c cVar = this.f5103j.f5109b.f5128h;
                    Pair pair = pairA;
                    cVar.g(((Integer) pair.first).intValue(), (C) pair.second, c0064u, gVar, iOException, z2);
                }
            });
        }
    }

    @Override // L.I
    public final void r(int i2, C c2, C0064u c0064u, I.g gVar) {
        Pair pairA = a(i2, c2);
        if (pairA != null) {
            this.f5109b.f5129i.c(new V(this, pairA, c0064u, gVar, 1));
        }
    }

    @Override // L.I
    public final void s(int i2, C c2, C0064u c0064u, I.g gVar) {
        Pair pairA = a(i2, c2);
        if (pairA != null) {
            this.f5109b.f5129i.c(new V(this, pairA, c0064u, gVar, 2));
        }
    }

    @Override // L.I
    public final void u(int i2, C c2, C0064u c0064u, I.g gVar) {
        Pair pairA = a(i2, c2);
        if (pairA != null) {
            this.f5109b.f5129i.c(new V(this, pairA, c0064u, gVar, 0));
        }
    }
}
