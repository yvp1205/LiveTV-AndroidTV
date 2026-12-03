package p060z0;

import R.e;
import T.AbstractC0099b;
import T.C0100c;
import T.I;
import T.K;
import T.q;
import java.util.Objects;
import p037o.C;
import p037o.C0135m;
import p037o.C0136n;
import p044r.k;
import p044r.o;

/* JADX INFO: renamed from: z0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0178b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K f5948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f5949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5951e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f5952f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public I f5953g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5954h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5955i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f5956j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f5957k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C0136n f5958l;
    public int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f5959n;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0178b() {
        this(0, 0, null);
        this.f5947a = 0;
    }

    @Override // p060z0.h
    public final void a() {
        switch (this.f5947a) {
            case 0:
                this.f5954h = 0;
                this.f5955i = 0;
                this.f5956j = false;
                this.f5959n = -9223372036854775807L;
                break;
            default:
                this.f5954h = 0;
                this.f5955i = 0;
                this.f5956j = false;
                this.f5959n = -9223372036854775807L;
                break;
        }
    }

    @Override // p060z0.h
    public final void c(o oVar) {
        switch (this.f5947a) {
            case 0:
                k.h(this.f5953g);
                while (oVar.a() > 0) {
                    int i2 = this.f5954h;
                    o oVar2 = this.f5949c;
                    if (i2 == 0) {
                        while (oVar.a() > 0) {
                            if (this.f5956j) {
                                int iU = oVar.u();
                                if (iU == 119) {
                                    this.f5956j = false;
                                    this.f5954h = 1;
                                    byte[] bArr = oVar2.f4528a;
                                    bArr[0] = 11;
                                    bArr[1] = 119;
                                    this.f5955i = 2;
                                }
                                this.f5956j = iU == 11;
                            } else {
                                this.f5956j = oVar.u() == 11;
                            }
                            break;
                        }
                    } else if (i2 == 1) {
                        byte[] bArr2 = oVar2.f4528a;
                        int iMin = Math.min(oVar.a(), 128 - this.f5955i);
                        oVar.f(bArr2, this.f5955i, iMin);
                        int i3 = this.f5955i + iMin;
                        this.f5955i = i3;
                        if (i3 == 128) {
                            K k2 = this.f5948b;
                            k2.q(0);
                            C0100c c0100cN = AbstractC0099b.n(k2);
                            int i4 = c0100cN.f2326f;
                            int i5 = c0100cN.f2322b;
                            int i6 = c0100cN.f2323c;
                            String str = c0100cN.f2321a;
                            C0136n c0136n = this.f5958l;
                            if (c0136n == null || i6 != c0136n.f4116C || i5 != c0136n.f4117D || !Objects.equals(str, c0136n.f4139n)) {
                                C0135m c0135m = new C0135m();
                                c0135m.f4089a = this.f5952f;
                                c0135m.m = C.m(str);
                                c0135m.f4079B = i6;
                                c0135m.f4080C = i5;
                                c0135m.f4092d = this.f5950d;
                                c0135m.f4094f = this.f5951e;
                                c0135m.f4097i = i4;
                                if ("audio/ac3".equals(str)) {
                                    c0135m.f4096h = i4;
                                }
                                C0136n c0136n2 = new C0136n(c0135m);
                                this.f5958l = c0136n2;
                                this.f5953g.a(c0136n2);
                            }
                            this.m = c0100cN.f2324d;
                            this.f5957k = (((long) c0100cN.f2325e) * 1000000) / ((long) this.f5958l.f4117D);
                            oVar2.G(0);
                            this.f5953g.c(oVar2, 128, 0);
                            this.f5954h = 2;
                        }
                    } else if (i2 == 2) {
                        int iMin2 = Math.min(oVar.a(), this.m - this.f5955i);
                        this.f5953g.c(oVar, iMin2, 0);
                        int i7 = this.f5955i + iMin2;
                        this.f5955i = i7;
                        if (i7 == this.m) {
                            k.g(this.f5959n != -9223372036854775807L);
                            this.f5953g.d(this.f5959n, 1, this.m, 0, null);
                            this.f5959n += this.f5957k;
                            this.f5954h = 0;
                        }
                    }
                }
                break;
            default:
                k.h(this.f5953g);
                while (oVar.a() > 0) {
                    int i8 = this.f5954h;
                    o oVar3 = this.f5949c;
                    if (i8 == 0) {
                        while (oVar.a() > 0) {
                            if (this.f5956j) {
                                int iU2 = oVar.u();
                                this.f5956j = iU2 == 172;
                                if (iU2 == 64 || iU2 == 65) {
                                    boolean z2 = iU2 == 65;
                                    this.f5954h = 1;
                                    byte[] bArr3 = oVar3.f4528a;
                                    bArr3[0] = -84;
                                    bArr3[1] = (byte) (z2 ? 65 : 64);
                                    this.f5955i = 2;
                                }
                            } else {
                                this.f5956j = oVar.u() == 172;
                            }
                            break;
                        }
                    } else if (i8 == 1) {
                        byte[] bArr4 = oVar3.f4528a;
                        int iMin3 = Math.min(oVar.a(), 16 - this.f5955i);
                        oVar.f(bArr4, this.f5955i, iMin3);
                        int i9 = this.f5955i + iMin3;
                        this.f5955i = i9;
                        if (i9 == 16) {
                            K k3 = this.f5948b;
                            k3.q(0);
                            e eVarO = AbstractC0099b.o(k3);
                            int i10 = eVarO.f1979a;
                            C0136n c0136n3 = this.f5958l;
                            if (c0136n3 == null || 2 != c0136n3.f4116C || i10 != c0136n3.f4117D || !"audio/ac4".equals(c0136n3.f4139n)) {
                                C0135m c0135m2 = new C0135m();
                                c0135m2.f4089a = this.f5952f;
                                c0135m2.m = C.m("audio/ac4");
                                c0135m2.f4079B = 2;
                                c0135m2.f4080C = i10;
                                c0135m2.f4092d = this.f5950d;
                                c0135m2.f4094f = this.f5951e;
                                C0136n c0136n4 = new C0136n(c0135m2);
                                this.f5958l = c0136n4;
                                this.f5953g.a(c0136n4);
                            }
                            this.m = eVarO.f1980b;
                            this.f5957k = (((long) eVarO.f1981c) * 1000000) / ((long) this.f5958l.f4117D);
                            oVar3.G(0);
                            this.f5953g.c(oVar3, 16, 0);
                            this.f5954h = 2;
                        }
                    } else if (i8 == 2) {
                        int iMin4 = Math.min(oVar.a(), this.m - this.f5955i);
                        this.f5953g.c(oVar, iMin4, 0);
                        int i11 = this.f5955i + iMin4;
                        this.f5955i = i11;
                        if (i11 == this.m) {
                            k.g(this.f5959n != -9223372036854775807L);
                            this.f5953g.d(this.f5959n, 1, this.m, 0, null);
                            this.f5959n += this.f5957k;
                            this.f5954h = 0;
                        }
                    }
                }
                break;
        }
    }

    @Override // p060z0.h
    public final void d(boolean z2) {
        int i2 = this.f5947a;
    }

    @Override // p060z0.h
    public final void e(long j2, int i2) {
        switch (this.f5947a) {
            case 0:
                this.f5959n = j2;
                break;
            default:
                this.f5959n = j2;
                break;
        }
    }

    @Override // p060z0.h
    public final void f(q qVar, E e2) {
        switch (this.f5947a) {
            case 0:
                e2.a();
                e2.b();
                this.f5952f = e2.f5943e;
                e2.b();
                this.f5953g = qVar.E(e2.f5942d, 1);
                break;
            default:
                e2.a();
                e2.b();
                this.f5952f = e2.f5943e;
                e2.b();
                this.f5953g = qVar.E(e2.f5942d, 1);
                break;
        }
    }

    public C0178b(int i2, int i3, String str) {
        this.f5947a = i3;
        switch (i3) {
            case 1:
                K k2 = new K(new byte[16], 16);
                this.f5948b = k2;
                this.f5949c = new o(k2.f2289b);
                this.f5954h = 0;
                this.f5955i = 0;
                this.f5956j = false;
                this.f5959n = -9223372036854775807L;
                this.f5950d = str;
                this.f5951e = i2;
                break;
            default:
                K k3 = new K(new byte[128], 128);
                this.f5948b = k3;
                this.f5949c = new o(k3.f2289b);
                this.f5954h = 0;
                this.f5959n = -9223372036854775807L;
                this.f5950d = str;
                this.f5951e = i2;
                break;
        }
    }

    private final void b(boolean z2) {
    }

    private final void g(boolean z2) {
    }
}
