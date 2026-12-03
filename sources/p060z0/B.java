package p060z0;

import T.q;
import p044r.o;
import p044r.t;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class B implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f5912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f5913b = new o(32);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5916e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5917f;

    public B(A a2) {
        this.f5912a = a2;
    }

    @Override // p060z0.F
    public final void a() {
        this.f5917f = true;
    }

    @Override // p060z0.F
    public final void b(t tVar, q qVar, E e2) {
        this.f5912a.b(tVar, qVar, e2);
        this.f5917f = true;
    }

    @Override // p060z0.F
    public final void c(int i2, o oVar) {
        int iU;
        boolean z2 = (i2 & 1) != 0;
        if (z2) {
            iU = oVar.f4529b + oVar.u();
        } else {
            iU = -1;
        }
        if (this.f5917f) {
            if (!z2) {
                return;
            }
            this.f5917f = false;
            oVar.G(iU);
            this.f5915d = 0;
        }
        while (oVar.a() > 0) {
            int i3 = this.f5915d;
            o oVar2 = this.f5913b;
            if (i3 < 3) {
                if (i3 == 0) {
                    int iU2 = oVar.u();
                    oVar.G(oVar.f4529b - 1);
                    if (iU2 == 255) {
                        this.f5917f = true;
                        return;
                    }
                }
                int iMin = Math.min(oVar.a(), 3 - this.f5915d);
                oVar.f(oVar2.f4528a, this.f5915d, iMin);
                int i4 = this.f5915d + iMin;
                this.f5915d = i4;
                if (i4 == 3) {
                    oVar2.G(0);
                    oVar2.F(3);
                    oVar2.H(1);
                    int iU3 = oVar2.u();
                    int iU4 = oVar2.u();
                    this.f5916e = (iU3 & 128) != 0;
                    int i5 = (((iU3 & 15) << 8) | iU4) + 3;
                    this.f5914c = i5;
                    byte[] bArr = oVar2.f4528a;
                    if (bArr.length < i5) {
                        oVar2.b(Math.min(4098, Math.max(i5, bArr.length * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(oVar.a(), this.f5914c - this.f5915d);
                oVar.f(oVar2.f4528a, this.f5915d, iMin2);
                int i6 = this.f5915d + iMin2;
                this.f5915d = i6;
                int i7 = this.f5914c;
                if (i6 != i7) {
                    continue;
                } else {
                    if (!this.f5916e) {
                        oVar2.F(i7);
                    } else {
                        if (w.l(0, i7, -1, oVar2.f4528a) != 0) {
                            this.f5917f = true;
                            return;
                        }
                        oVar2.F(this.f5914c - 4);
                    }
                    oVar2.G(0);
                    this.f5912a.c(oVar2);
                    this.f5915d = 0;
                }
            }
        }
    }
}
