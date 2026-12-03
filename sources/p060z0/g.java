package p060z0;

import B.z;
import T.I;
import T.q;
import java.util.Collections;
import java.util.List;
import p037o.C;
import p037o.C0135m;
import p044r.k;
import p044r.o;

/* JADX INFO: loaded from: classes.dex */
public final class g implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f6011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f6014f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f6015g;

    public g(List list) {
        this.f6009a = 0;
        this.f6014f = list;
        this.f6015g = new I[list.size()];
        this.f6011c = -9223372036854775807L;
    }

    @Override // p060z0.h
    public final void a() {
        switch (this.f6009a) {
            case 0:
                this.f6010b = false;
                this.f6011c = -9223372036854775807L;
                break;
            default:
                this.f6010b = false;
                this.f6011c = -9223372036854775807L;
                break;
        }
    }

    @Override // p060z0.h
    public final void c(o oVar) {
        boolean z2;
        boolean z3;
        switch (this.f6009a) {
            case 0:
                if (this.f6010b) {
                    if (this.f6012d == 2) {
                        if (oVar.a() == 0) {
                            z3 = false;
                        } else {
                            if (oVar.u() != 32) {
                                this.f6010b = false;
                            }
                            this.f6012d--;
                            z3 = this.f6010b;
                        }
                        if (!z3) {
                        }
                    }
                    if (this.f6012d == 1) {
                        if (oVar.a() == 0) {
                            z2 = false;
                        } else {
                            if (oVar.u() != 0) {
                                this.f6010b = false;
                            }
                            this.f6012d--;
                            z2 = this.f6010b;
                        }
                        if (!z2) {
                        }
                    }
                    int i2 = oVar.f4529b;
                    int iA = oVar.a();
                    for (I i3 : (I[]) this.f6015g) {
                        oVar.G(i2);
                        i3.c(oVar, iA, 0);
                    }
                    this.f6013e += iA;
                }
                break;
            default:
                o oVar2 = (o) this.f6014f;
                k.h((I) this.f6015g);
                if (this.f6010b) {
                    int iA2 = oVar.a();
                    int i4 = this.f6013e;
                    if (i4 < 10) {
                        int iMin = Math.min(iA2, 10 - i4);
                        System.arraycopy(oVar.f4528a, oVar.f4529b, oVar2.f4528a, this.f6013e, iMin);
                        if (this.f6013e + iMin == 10) {
                            oVar2.G(0);
                            if (73 == oVar2.u() && 68 == oVar2.u() && 51 == oVar2.u()) {
                                oVar2.H(3);
                                this.f6012d = oVar2.t() + 10;
                            } else {
                                k.w("Id3Reader", "Discarding invalid ID3 tag");
                                this.f6010b = false;
                            }
                        }
                    }
                    int iMin2 = Math.min(iA2, this.f6012d - this.f6013e);
                    ((I) this.f6015g).c(oVar, iMin2, 0);
                    this.f6013e += iMin2;
                    break;
                }
                break;
        }
    }

    @Override // p060z0.h
    public final void d(boolean z2) {
        int i2;
        switch (this.f6009a) {
            case 0:
                if (this.f6010b) {
                    k.g(this.f6011c != -9223372036854775807L);
                    for (I i3 : (I[]) this.f6015g) {
                        i3.d(this.f6011c, 1, this.f6013e, 0, null);
                    }
                    this.f6010b = false;
                }
                break;
            default:
                k.h((I) this.f6015g);
                if (this.f6010b && (i2 = this.f6012d) != 0 && this.f6013e == i2) {
                    k.g(this.f6011c != -9223372036854775807L);
                    ((I) this.f6015g).d(this.f6011c, 1, this.f6012d, 0, null);
                    this.f6010b = false;
                    break;
                }
                break;
        }
    }

    @Override // p060z0.h
    public final void e(long j2, int i2) {
        switch (this.f6009a) {
            case 0:
                if ((i2 & 4) != 0) {
                    this.f6010b = true;
                    this.f6011c = j2;
                    this.f6013e = 0;
                    this.f6012d = 2;
                    break;
                }
                break;
            default:
                if ((i2 & 4) != 0) {
                    this.f6010b = true;
                    this.f6011c = j2;
                    this.f6012d = 0;
                    this.f6013e = 0;
                    break;
                }
                break;
        }
    }

    @Override // p060z0.h
    public final void f(q qVar, E e2) {
        switch (this.f6009a) {
            case 0:
                I[] iArr = (I[]) this.f6015g;
                for (int i2 = 0; i2 < iArr.length; i2++) {
                    D d2 = (D) ((List) this.f6014f).get(i2);
                    e2.a();
                    e2.b();
                    I iE = qVar.E(e2.f5942d, 3);
                    C0135m c0135m = new C0135m();
                    e2.b();
                    c0135m.f4089a = e2.f5943e;
                    c0135m.m = C.m("application/dvbsubs");
                    c0135m.f4103p = Collections.singletonList(d2.f5938b);
                    c0135m.f4092d = d2.f5937a;
                    z.p(c0135m, iE);
                    iArr[i2] = iE;
                }
                break;
            default:
                e2.a();
                e2.b();
                I iE2 = qVar.E(e2.f5942d, 5);
                this.f6015g = iE2;
                C0135m c0135m2 = new C0135m();
                e2.b();
                c0135m2.f4089a = e2.f5943e;
                c0135m2.m = C.m("application/id3");
                z.p(c0135m2, iE2);
                break;
        }
    }

    public g() {
        this.f6009a = 1;
        this.f6014f = new o(10);
        this.f6011c = -9223372036854775807L;
    }
}
