package p003b0;

import H.E;
import T.B;
import T.C;
import T.D;
import T.v;

/* JADX INFO: loaded from: classes.dex */
public final class c extends v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C f2759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ E f2760c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(E e2, C c2, C c3) {
        super(c2);
        this.f2760c = e2;
        this.f2759b = c3;
    }

    @Override // T.v, T.C
    public final B h(long j2) {
        B bH = this.f2759b.h(j2);
        D d2 = bH.f2265a;
        long j3 = d2.f2268a;
        long j4 = d2.f2269b;
        long j5 = this.f2760c.f670j;
        D d3 = new D(j3, j4 + j5);
        D d4 = bH.f2266b;
        return new B(d3, new D(d4.f2268a, d4.f2269b + j5));
    }
}
