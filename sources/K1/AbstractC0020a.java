package K1;

import P1.AbstractC0070a;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: K1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0020a extends T implements w1.d, r {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final w1.i f1138l;

    public AbstractC0020a(w1.i iVar, boolean z2) {
        super(z2);
        z((K) iVar.d(C0036q.f1164k));
        this.f1138l = iVar.i(this);
    }

    @Override // K1.T
    public final void D(Object obj) {
        if (!(obj instanceof C0030k)) {
            J(obj);
        } else {
            C0030k c0030k = (C0030k) obj;
            I(c0030k.f1156a, C0030k.f1155b.get(c0030k) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void K(int i2, AbstractC0020a abstractC0020a, D1.p pVar) {
        int iA = C0.c.a(i2);
        u1.g gVar = u1.g.f4924a;
        if (iA == 0) {
            try {
                AbstractC0070a.g(gVar, p012e1.d.p(((y1.b) pVar).a(abstractC0020a, this)));
                return;
            } catch (Throwable th) {
                resumeWith(p012e1.d.k(th));
                throw th;
            }
        }
        if (iA != 1) {
            if (iA == 2) {
                p012e1.d.p(((y1.b) pVar).a(abstractC0020a, this)).resumeWith(gVar);
                return;
            }
            if (iA != 3) {
                throw new D0.c();
            }
            try {
                w1.i iVar = this.f1138l;
                Object objK = AbstractC0070a.k(iVar, null);
                try {
                    E1.n.a(2, pVar);
                    Object objG = pVar.g(abstractC0020a, this);
                    AbstractC0070a.f(iVar, objK);
                    if (objG != x1.a.f5656j) {
                        resumeWith(objG);
                    }
                } catch (Throwable th2) {
                    AbstractC0070a.f(iVar, objK);
                    throw th2;
                }
            } catch (Throwable th3) {
                resumeWith(p012e1.d.k(th3));
            }
        }
    }

    @Override // K1.r
    public final w1.i g() {
        return this.f1138l;
    }

    @Override // w1.d
    public final w1.i getContext() {
        return this.f1138l;
    }

    @Override // K1.T
    public final String p() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // w1.d
    public final void resumeWith(Object obj) throws IllegalAccessException, InvocationTargetException {
        Throwable thA = u1.d.a(obj);
        if (thA != null) {
            obj = new C0030k(thA, false);
        }
        Object objA = A(obj);
        if (objA == AbstractC0038t.f1168d) {
            return;
        }
        l(objA);
    }

    @Override // K1.T
    public final void y(D0.c cVar) {
        AbstractC0038t.c(this.f1138l, cVar);
    }

    public void J(Object obj) {
    }

    public void I(Throwable th, boolean z2) {
    }
}
