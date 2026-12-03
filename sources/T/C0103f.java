package T;

/* JADX INFO: renamed from: T.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0103f implements C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0105h f2345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2348d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f2349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f2350f;

    public C0103f(InterfaceC0105h interfaceC0105h, long j2, long j3, long j4, long j5, long j6) {
        this.f2345a = interfaceC0105h;
        this.f2346b = j2;
        this.f2347c = j3;
        this.f2348d = j4;
        this.f2349e = j5;
        this.f2350f = j6;
    }

    @Override // T.C
    public final boolean f() {
        return true;
    }

    @Override // T.C
    public final B h(long j2) {
        D d2 = new D(j2, C0104g.a(this.f2345a.p(j2), 0L, this.f2347c, this.f2348d, this.f2349e, this.f2350f));
        return new B(d2, d2);
    }

    @Override // T.C
    public final long k() {
        return this.f2346b;
    }
}
