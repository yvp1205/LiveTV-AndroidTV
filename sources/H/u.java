package H;

import L.b0;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P.p f831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b0 f832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f835f;

    public u(v vVar, z zVar, int i2, InterfaceC0008d interfaceC0008d) {
        this.f835f = vVar;
        this.f831b = new P.p(B.z.h("ExoPlayer:RtspMediaPeriod:RtspLoaderWrapper ", i2));
        b0 b0Var = new b0(vVar.f841j, null, null);
        this.f832c = b0Var;
        this.f830a = new t(vVar, zVar, i2, b0Var, interfaceC0008d);
        b0Var.f1328f = vVar.f843l;
    }

    public final void a() {
        if (this.f833d) {
            return;
        }
        this.f830a.f827b.f759s = true;
        this.f833d = true;
        v.a(this.f835f);
    }
}
