package K1;

import P1.AbstractC0070a;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: K1.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0042x extends Q1.h {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1177l;

    public AbstractC0042x(int i2) {
        super(0L, Q1.k.f1957g);
        this.f1177l = i2;
    }

    public abstract void b(Object obj, CancellationException cancellationException);

    public abstract w1.d c();

    public Throwable d(Object obj) {
        C0030k c0030k = obj instanceof C0030k ? (C0030k) obj : null;
        if (c0030k != null) {
            return c0030k.f1156a;
        }
        return null;
    }

    public final void g(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            p012e1.d.b(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        E1.h.b(th);
        AbstractC0038t.c(c().getContext(), new C0037s("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object h();

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, InvocationTargetException {
        K k2;
        Object objK = u1.g.f4924a;
        Q1.i iVar = this.f1948k;
        try {
            w1.d dVarC = c();
            E1.h.c(dVarC, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            P1.h hVar = (P1.h) dVarC;
            y1.b bVar = hVar.f1886n;
            Object obj = hVar.f1888p;
            w1.i iVar2 = bVar.f5832k;
            E1.h.b(iVar2);
            Object objK2 = AbstractC0070a.k(iVar2, obj);
            if (objK2 != AbstractC0070a.f1877f) {
                AbstractC0038t.h(bVar, iVar2);
            }
            try {
                w1.i iVar3 = bVar.f5832k;
                E1.h.b(iVar3);
                Object objH = h();
                Throwable thD = d(objH);
                if (thD == null) {
                    int i2 = this.f1177l;
                    boolean z2 = true;
                    if (i2 != 1 && i2 != 2) {
                        z2 = false;
                    }
                    if (z2) {
                        k2 = (K) iVar3.d(C0036q.f1164k);
                    } else {
                        k2 = null;
                    }
                } else {
                    k2 = null;
                }
                if (k2 != null && !k2.a()) {
                    CancellationException cancellationExceptionT = ((T) k2).t();
                    b(objH, cancellationExceptionT);
                    bVar.resumeWith(p012e1.d.k(cancellationExceptionT));
                } else if (thD != null) {
                    bVar.resumeWith(p012e1.d.k(thD));
                } else {
                    bVar.resumeWith(e(objH));
                }
                AbstractC0070a.f(iVar2, objK2);
                try {
                    iVar.getClass();
                } catch (Throwable th) {
                    objK = p012e1.d.k(th);
                }
                g(null, u1.d.a(objK));
            } catch (Throwable th2) {
                AbstractC0070a.f(iVar2, objK2);
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                iVar.getClass();
            } catch (Throwable th4) {
                objK = p012e1.d.k(th4);
            }
            g(th3, u1.d.a(objK));
        }
    }

    public Object e(Object obj) {
        return obj;
    }
}
