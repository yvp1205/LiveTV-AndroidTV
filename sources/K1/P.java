package K1;

/* JADX INFO: loaded from: classes.dex */
public final class P extends O {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final T f1124n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Q f1125o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C0028i f1126p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Object f1127q;

    public P(T t2, Q q2, C0028i c0028i, Object obj) {
        this.f1124n = t2;
        this.f1125o = q2;
        this.f1126p = c0028i;
        this.f1127q = obj;
    }

    @Override // D1.l
    public final /* bridge */ /* synthetic */ Object b(Object obj) {
        o((Throwable) obj);
        return u1.g.f4924a;
    }

    @Override // K1.O
    public final void o(Throwable th) {
        C0028i c0028iB = T.B(this.f1126p);
        T t2 = this.f1124n;
        Q q2 = this.f1125o;
        Object obj = this.f1127q;
        if (c0028iB != null) {
            while (AbstractC0038t.d(c0028iB.f1150n, new P(t2, q2, c0028iB, obj), 1) == V.f1137j) {
                c0028iB = T.B(c0028iB);
                if (c0028iB == null) {
                }
            }
            return;
        }
        t2.k(t2.s(q2, obj));
    }
}
