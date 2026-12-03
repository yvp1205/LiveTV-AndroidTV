package p052v;

/* JADX INFO: loaded from: classes.dex */
public final class B implements d0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public B f4926j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public B f4927k;

    public final void a() {
        B b2 = this.f4927k;
        if (b2 != null) {
            b2.a();
        }
    }

    @Override // p052v.d0
    public final void b(int i2, Object obj) {
        if (i2 == 7) {
            this.f4926j = (B) obj;
        } else if (i2 == 8) {
            this.f4927k = (B) obj;
        } else if (i2 == 10000 && obj != null) {
            throw new ClassCastException();
        }
    }

    public final void c() {
        B b2 = this.f4927k;
        if (b2 != null) {
            b2.c();
        }
    }

    public final void d() {
        B b2 = this.f4926j;
        if (b2 != null) {
            b2.d();
        }
    }
}
