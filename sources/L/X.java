package L;

/* JADX INFO: loaded from: classes.dex */
public final class X implements p038o0.g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f1298j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f1299k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f1300l;
    public Object m;

    public X(long j2, int i2) {
        p044r.k.g(((P.a) this.f1300l) == null);
        this.f1298j = j2;
        this.f1299k = j2 + ((long) i2);
    }

    @Override // p038o0.g
    public T.C b() {
        p044r.k.g(this.f1298j != -1);
        return new T.t((T.u) this.f1300l, this.f1298j, 0);
    }

    @Override // p038o0.g
    public long e(T.p pVar) {
        long j2 = this.f1299k;
        if (j2 < 0) {
            return -1L;
        }
        long j3 = -(j2 + 2);
        this.f1299k = -1L;
        return j3;
    }

    @Override // p038o0.g
    public void f(long j2) {
        long[] jArr = (long[]) ((C.d) this.m).f275k;
        this.f1299k = jArr[p044r.w.e(jArr, j2, true)];
    }

    public X(String str, byte[] bArr, long j2, long j3) {
        this.f1300l = str;
        this.m = bArr;
        this.f1298j = j2;
        this.f1299k = j3;
    }
}
