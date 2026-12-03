package K1;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: K1.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0028i extends M implements InterfaceC0027h {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final T f1150n;

    public C0028i(T t2) {
        this.f1150n = t2;
    }

    @Override // D1.l
    public final /* bridge */ /* synthetic */ Object b(Object obj) {
        o((Throwable) obj);
        return u1.g.f4924a;
    }

    @Override // K1.InterfaceC0027h
    public final boolean f(Throwable th) {
        T tN = n();
        if (th instanceof CancellationException) {
            return true;
        }
        return tN.m(th) && tN.u();
    }

    @Override // K1.O
    public final void o(Throwable th) {
        this.f1150n.m(n());
    }
}
