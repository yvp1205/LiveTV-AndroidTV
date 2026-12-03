package R;

import p037o.Y;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A.c f2102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f2103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f2104c = new q();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p035n0.d f2105d = new p035n0.d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p035n0.d f2106e = new p035n0.d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p010e.f f2107f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Y f2108g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Y f2109h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f2110i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f2111j;

    public v(A.c cVar, r rVar) {
        this.f2102a = cVar;
        this.f2103b = rVar;
        p010e.f fVar = new p010e.f();
        int iHighestOneBit = Integer.bitCount(16) != 1 ? Integer.highestOneBit(15) << 1 : 16;
        fVar.f2873a = 0;
        fVar.f2874b = 0;
        fVar.f2876d = new long[iHighestOneBit];
        fVar.f2875c = iHighestOneBit - 1;
        this.f2107f = fVar;
        this.f2109h = Y.f4039d;
        this.f2111j = -9223372036854775807L;
    }
}
