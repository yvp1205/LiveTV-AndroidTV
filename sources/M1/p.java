package M1;

import K1.C0024e;

/* JADX INFO: loaded from: classes.dex */
public final class p extends E1.i implements D1.l {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0024e f1590k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(C0024e c0024e) {
        super(1);
        this.f1590k = c0024e;
    }

    @Override // D1.l
    public final Object b(Object obj) {
        C0024e c0024e = this.f1590k;
        u1.g gVar = u1.g.f4924a;
        c0024e.resumeWith(gVar);
        return gVar;
    }
}
