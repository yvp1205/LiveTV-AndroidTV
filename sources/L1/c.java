package L1;

import E1.h;
import K1.AbstractC0035p;
import K1.AbstractC0043y;
import K1.C0036q;
import K1.InterfaceC0041w;
import K1.K;
import P1.p;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class c extends AbstractC0035p implements InterfaceC0041w {
    private volatile c _immediate;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Handler f1456l;
    public final boolean m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final c f1457n;

    public c(Handler handler, boolean z2) {
        this.f1456l = handler;
        this.m = z2;
        this._immediate = z2 ? this : null;
        c cVar = this._immediate;
        if (cVar == null) {
            cVar = new c(handler, true);
            this._immediate = cVar;
        }
        this.f1457n = cVar;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof c) && ((c) obj).f1456l == this.f1456l;
    }

    @Override // K1.AbstractC0035p
    public final void f(i iVar, Runnable runnable) {
        if (this.f1456l.post(runnable)) {
            return;
        }
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        K k2 = (K) iVar.d(C0036q.f1164k);
        if (k2 != null) {
            k2.b(cancellationException);
        }
        AbstractC0043y.f1179b.f(iVar, runnable);
    }

    @Override // K1.AbstractC0035p
    public final boolean g() {
        return (this.m && h.a(Looper.myLooper(), this.f1456l.getLooper())) ? false : true;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f1456l);
    }

    @Override // K1.AbstractC0035p
    public final String toString() {
        c cVar;
        String str;
        Q1.d dVar = AbstractC0043y.f1178a;
        c cVar2 = p.f1908a;
        if (this == cVar2) {
            str = "Dispatchers.Main";
        } else {
            try {
                cVar = cVar2.f1457n;
            } catch (UnsupportedOperationException unused) {
                cVar = null;
            }
            str = this == cVar ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.f1456l.toString();
        if (!this.m) {
            return string;
        }
        return string + ".immediate";
    }
}
