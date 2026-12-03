package T;

/* JADX INFO: loaded from: classes.dex */
public final class z implements C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E.B f2416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E.B f2417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f2418c;

    public z(long j2, long[] jArr, long[] jArr2) {
        p044r.k.c(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            this.f2416a = new E.B(length);
            this.f2417b = new E.B(length);
        } else {
            int i2 = length + 1;
            E.B b2 = new E.B(i2);
            this.f2416a = b2;
            E.B b3 = new E.B(i2);
            this.f2417b = b3;
            b2.b(0L);
            b3.b(0L);
        }
        this.f2416a.c(jArr);
        this.f2417b.c(jArr2);
        this.f2418c = j2;
    }

    @Override // T.C
    public final boolean f() {
        return this.f2417b.f476j > 0;
    }

    @Override // T.C
    public final B h(long j2) {
        E.B b2 = this.f2417b;
        if (b2.f476j == 0) {
            D d2 = D.f2267c;
            return new B(d2, d2);
        }
        int iB = p044r.w.b(b2, j2);
        long jF = b2.f(iB);
        E.B b3 = this.f2416a;
        D d3 = new D(jF, b3.f(iB));
        if (jF == j2 || iB == b2.f476j - 1) {
            return new B(d3, d3);
        }
        int i2 = iB + 1;
        return new B(d3, new D(b2.f(i2), b3.f(i2)));
    }

    @Override // T.C
    public final long k() {
        return this.f2418c;
    }
}
