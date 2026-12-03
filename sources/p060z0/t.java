package p060z0;

import T.A;
import T.I;
import T.q;
import p037o.C;
import p037o.C0135m;
import p037o.C0136n;
import p044r.k;
import p044r.o;

/* JADX INFO: loaded from: classes.dex */
public final class t implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f6156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A f6157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6159d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public I f6160e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f6161f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6162g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6163h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f6164i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f6165j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f6166k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6167l;
    public long m;

    public t(String str, int i2) {
        o oVar = new o(4);
        this.f6156a = oVar;
        oVar.f4528a[0] = -1;
        this.f6157b = new A();
        this.m = -9223372036854775807L;
        this.f6158c = str;
        this.f6159d = i2;
    }

    @Override // p060z0.h
    public final void a() {
        this.f6162g = 0;
        this.f6163h = 0;
        this.f6165j = false;
        this.m = -9223372036854775807L;
    }

    @Override // p060z0.h
    public final void c(o oVar) {
        k.h(this.f6160e);
        while (oVar.a() > 0) {
            int i2 = this.f6162g;
            o oVar2 = this.f6156a;
            if (i2 == 0) {
                byte[] bArr = oVar.f4528a;
                int i3 = oVar.f4529b;
                int i4 = oVar.f4530c;
                while (true) {
                    if (i3 >= i4) {
                        oVar.G(i4);
                        break;
                    }
                    byte b2 = bArr[i3];
                    boolean z2 = (b2 & 255) == 255;
                    boolean z3 = this.f6165j && (b2 & 224) == 224;
                    this.f6165j = z2;
                    if (z3) {
                        oVar.G(i3 + 1);
                        this.f6165j = false;
                        oVar2.f4528a[1] = bArr[i3];
                        this.f6163h = 2;
                        this.f6162g = 1;
                        break;
                    }
                    i3++;
                }
            } else if (i2 == 1) {
                int iMin = Math.min(oVar.a(), 4 - this.f6163h);
                oVar.f(oVar2.f4528a, this.f6163h, iMin);
                int i5 = this.f6163h + iMin;
                this.f6163h = i5;
                if (i5 >= 4) {
                    oVar2.G(0);
                    int iH = oVar2.h();
                    A a2 = this.f6157b;
                    if (a2.a(iH)) {
                        this.f6167l = a2.f2259b;
                        if (!this.f6164i) {
                            this.f6166k = (((long) a2.f2264g) * 1000000) / ((long) a2.f2260c);
                            C0135m c0135m = new C0135m();
                            c0135m.f4089a = this.f6161f;
                            c0135m.m = C.m((String) a2.f2261d);
                            c0135m.f4101n = 4096;
                            c0135m.f4079B = a2.f2262e;
                            c0135m.f4080C = a2.f2260c;
                            c0135m.f4092d = this.f6158c;
                            c0135m.f4094f = this.f6159d;
                            this.f6160e.a(new C0136n(c0135m));
                            this.f6164i = true;
                        }
                        oVar2.G(0);
                        this.f6160e.c(oVar2, 4, 0);
                        this.f6162g = 2;
                    } else {
                        this.f6163h = 0;
                        this.f6162g = 1;
                    }
                }
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException();
                }
                int iMin2 = Math.min(oVar.a(), this.f6167l - this.f6163h);
                this.f6160e.c(oVar, iMin2, 0);
                int i6 = this.f6163h + iMin2;
                this.f6163h = i6;
                if (i6 >= this.f6167l) {
                    k.g(this.m != -9223372036854775807L);
                    this.f6160e.d(this.m, 1, this.f6167l, 0, null);
                    this.m += this.f6166k;
                    this.f6163h = 0;
                    this.f6162g = 0;
                }
            }
        }
    }

    @Override // p060z0.h
    public final void e(long j2, int i2) {
        this.m = j2;
    }

    @Override // p060z0.h
    public final void f(q qVar, E e2) {
        e2.a();
        e2.b();
        this.f6161f = e2.f5943e;
        e2.b();
        this.f6160e = qVar.E(e2.f5942d, 1);
    }

    @Override // p060z0.h
    public final void d(boolean z2) {
    }
}
