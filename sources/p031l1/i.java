package p031l1;

import p028k1.k;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f3657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p f3659c;

    public i(f fVar, String str) {
        s sVar = s.f3670a;
        this.f3657a = fVar;
        this.f3658b = str;
        this.f3659c = sVar;
    }

    public void a(String str, Object obj, k kVar) {
        this.f3657a.g(this.f3658b, this.f3659c.d(new n(obj, str)), kVar == null ? null : new a(1, this, kVar));
    }

    public void b(o oVar) {
        n nVar;
        if (oVar == null) {
            nVar = null;
        } else {
            n nVar2 = new n();
            nVar2.f3666k = this;
            nVar2.f3665j = oVar;
            nVar = nVar2;
        }
        this.f3657a.e(this.f3658b, nVar);
    }

    public i(f fVar, String str, p pVar) {
        this.f3657a = fVar;
        this.f3658b = str;
        this.f3659c = pVar;
    }
}
