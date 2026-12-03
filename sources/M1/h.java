package M1;

/* JADX INFO: loaded from: classes.dex */
public final class h extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f1583a;

    public h(Throwable th) {
        this.f1583a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return E1.h.a(this.f1583a, ((h) obj).f1583a);
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f1583a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // M1.i
    public final String toString() {
        return "Closed(" + this.f1583a + ')';
    }
}
