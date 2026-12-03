package p035n0;

import T.AbstractC0099b;
import p037o.D;
import p044r.o;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f3779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o f3781f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o f3782g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3783h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3784i;

    public a(o oVar, o oVar2, boolean z2) throws D {
        this.f3782g = oVar;
        this.f3781f = oVar2;
        this.f3780e = z2;
        oVar2.G(12);
        this.f3776a = oVar2.y();
        oVar.G(12);
        this.f3784i = oVar.y();
        AbstractC0099b.e("first_chunk must be 1", oVar.h() == 1);
        this.f3777b = -1;
    }

    public final boolean a() {
        int i2 = this.f3777b + 1;
        this.f3777b = i2;
        if (i2 == this.f3776a) {
            return false;
        }
        boolean z2 = this.f3780e;
        o oVar = this.f3781f;
        this.f3779d = z2 ? oVar.z() : oVar.w();
        if (this.f3777b == this.f3783h) {
            o oVar2 = this.f3782g;
            this.f3778c = oVar2.y();
            oVar2.H(4);
            int i3 = this.f3784i - 1;
            this.f3784i = i3;
            this.f3783h = i3 > 0 ? oVar2.y() - 1 : -1;
        }
        return true;
    }
}
