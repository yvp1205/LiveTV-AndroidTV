package p060z0;

import B.z;
import T.I;
import T.K;
import T.q;
import java.util.Arrays;
import java.util.Collections;
import p031l1.n;
import p037o.C;
import p037o.C0135m;
import p044r.k;
import p044r.o;
import p044r.w;
import p052v.G;

/* JADX INFO: loaded from: classes.dex */
public final class m implements h {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float[] f6051l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f6052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f6053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean[] f6054c = new boolean[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f6055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final G f6056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l f6057f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f6058g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f6059h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public I f6060i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f6061j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f6062k;

    public m(n nVar) {
        this.f6052a = nVar;
        k kVar = new k();
        kVar.f6042e = new byte[128];
        this.f6055d = kVar;
        this.f6062k = -9223372036854775807L;
        this.f6056e = new G(178);
        this.f6053b = new o();
    }

    @Override // p060z0.h
    public final void a() {
        p046s.o.a(this.f6054c);
        k kVar = this.f6055d;
        kVar.f6038a = false;
        kVar.f6040c = 0;
        kVar.f6039b = 0;
        l lVar = this.f6057f;
        if (lVar != null) {
            lVar.f6044b = false;
            lVar.f6045c = false;
            lVar.f6046d = false;
            lVar.f6047e = -1;
        }
        G g2 = this.f6056e;
        if (g2 != null) {
            g2.d();
        }
        this.f6058g = 0L;
        this.f6062k = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:97:0x022f  */
    @Override // p060z0.h
    public final void c(o oVar) {
        int i2;
        int i3;
        boolean z2;
        int i4;
        int i5;
        float f2;
        k.h(this.f6057f);
        k.h(this.f6060i);
        int i6 = oVar.f4529b;
        int i7 = oVar.f4530c;
        byte[] bArr = oVar.f4528a;
        this.f6058g += (long) oVar.a();
        int i8 = 0;
        this.f6060i.c(oVar, oVar.a(), 0);
        while (true) {
            int iB = p046s.o.b(bArr, i6, i7, this.f6054c);
            k kVar = this.f6055d;
            G g2 = this.f6056e;
            if (iB == i7) {
                if (!this.f6061j) {
                    kVar.a(bArr, i6, i7);
                }
                this.f6057f.a(bArr, i6, i7);
                if (g2 != null) {
                    g2.a(bArr, i6, i7);
                    return;
                }
                return;
            }
            int i9 = iB + 3;
            byte b2 = oVar.f4528a[i9];
            int i10 = b2 & 255;
            int i11 = iB - i6;
            if (this.f6061j) {
                i2 = i7;
                i3 = i9;
            } else {
                if (i11 > 0) {
                    kVar.a(bArr, i6, iB);
                }
                int i12 = i11 < 0 ? -i11 : i8;
                int i13 = kVar.f6039b;
                if (i13 != 0) {
                    i2 = i7;
                    if (i13 == 1) {
                        i3 = i9;
                        i5 = 0;
                        if (i10 != 181) {
                            k.w("H263Reader", "Unexpected start code value");
                            kVar.f6038a = false;
                            kVar.f6040c = 0;
                            kVar.f6039b = 0;
                        } else {
                            kVar.f6039b = 2;
                        }
                    } else if (i13 != 2) {
                        i3 = i9;
                        if (i13 != 3) {
                            if (i13 != 4) {
                                throw new IllegalStateException();
                            }
                            if (i10 == 179 || i10 == 181) {
                                kVar.f6040c -= i12;
                                kVar.f6038a = false;
                                I i14 = this.f6060i;
                                int i15 = kVar.f6041d;
                                String str = this.f6059h;
                                str.getClass();
                                byte[] bArrCopyOf = Arrays.copyOf(kVar.f6042e, kVar.f6040c);
                                K k2 = new K(bArrCopyOf, bArrCopyOf.length);
                                k2.u(i15);
                                k2.u(4);
                                k2.s();
                                k2.t(8);
                                if (k2.h()) {
                                    k2.t(4);
                                    k2.t(3);
                                }
                                int i16 = k2.i(4);
                                if (i16 == 15) {
                                    int i17 = k2.i(8);
                                    int i18 = k2.i(8);
                                    if (i18 == 0) {
                                        k.w("H263Reader", "Invalid aspect ratio");
                                        f2 = 1.0f;
                                    } else {
                                        f2 = i17 / i18;
                                    }
                                } else if (i16 < 7) {
                                    f2 = f6051l[i16];
                                } else {
                                    k.w("H263Reader", "Invalid aspect ratio");
                                    f2 = 1.0f;
                                }
                                if (k2.h()) {
                                    k2.t(2);
                                    k2.t(1);
                                    if (k2.h()) {
                                        k2.t(15);
                                        k2.s();
                                        k2.t(15);
                                        k2.s();
                                        k2.t(15);
                                        k2.s();
                                        k2.t(3);
                                        k2.t(11);
                                        k2.s();
                                        k2.t(15);
                                        k2.s();
                                    }
                                }
                                if (k2.i(2) != 0) {
                                    k.w("H263Reader", "Unhandled video object layer shape");
                                }
                                k2.s();
                                int i19 = k2.i(16);
                                k2.s();
                                if (k2.h()) {
                                    if (i19 == 0) {
                                        k.w("H263Reader", "Invalid vop_increment_time_resolution");
                                    } else {
                                        int i20 = 0;
                                        for (int i21 = i19 - 1; i21 > 0; i21 >>= 1) {
                                            i20++;
                                        }
                                        k2.t(i20);
                                    }
                                }
                                k2.s();
                                int i22 = k2.i(13);
                                k2.s();
                                int i23 = k2.i(13);
                                k2.s();
                                k2.s();
                                C0135m c0135m = new C0135m();
                                c0135m.f4089a = str;
                                c0135m.m = C.m("video/mp4v-es");
                                c0135m.f4107t = i22;
                                c0135m.f4108u = i23;
                                c0135m.f4111x = f2;
                                c0135m.f4103p = Collections.singletonList(bArrCopyOf);
                                z.p(c0135m, i14);
                                this.f6061j = true;
                            } else {
                                i5 = 0;
                            }
                        } else if ((b2 & 240) != 32) {
                            k.w("H263Reader", "Unexpected start code value");
                            i5 = 0;
                            kVar.f6038a = false;
                            kVar.f6040c = 0;
                            kVar.f6039b = 0;
                        } else {
                            i5 = 0;
                            kVar.f6041d = kVar.f6040c;
                            kVar.f6039b = 4;
                        }
                    } else {
                        i3 = i9;
                        i5 = 0;
                        if (i10 > 31) {
                            k.w("H263Reader", "Unexpected start code value");
                            kVar.f6038a = false;
                            kVar.f6040c = 0;
                            kVar.f6039b = 0;
                        } else {
                            kVar.f6039b = 3;
                        }
                    }
                } else {
                    i2 = i7;
                    i3 = i9;
                    i5 = 0;
                    if (i10 == 176) {
                        kVar.f6039b = 1;
                        kVar.f6038a = true;
                    }
                }
                kVar.a(k.f6037f, i5, 3);
            }
            this.f6057f.a(bArr, i6, iB);
            if (g2 == null) {
                z2 = true;
            } else {
                if (i11 > 0) {
                    g2.a(bArr, i6, iB);
                    i4 = 0;
                } else {
                    i4 = -i11;
                }
                if (g2.b(i4)) {
                    int iK = p046s.o.k((byte[]) g2.f4991e, g2.f4990d);
                    int i24 = w.f4543a;
                    byte[] bArr2 = (byte[]) g2.f4991e;
                    o oVar2 = this.f6053b;
                    oVar2.E(bArr2, iK);
                    this.f6052a.k(this.f6062k, oVar2);
                }
                if (i10 == 178) {
                    z2 = true;
                    if (oVar.f4528a[iB + 2] == 1) {
                        g2.e(i10);
                    }
                } else {
                    z2 = true;
                }
            }
            int i25 = i2 - iB;
            this.f6057f.b(i25, this.f6058g - ((long) i25), this.f6061j);
            l lVar = this.f6057f;
            long j2 = this.f6062k;
            lVar.f6047e = i10;
            lVar.f6046d = false;
            lVar.f6044b = (i10 == 182 || i10 == 179) ? z2 : false;
            lVar.f6045c = i10 == 182 ? z2 : false;
            i8 = 0;
            lVar.f6048f = 0;
            lVar.f6050h = j2;
            i7 = i2;
            i6 = i3;
        }
    }

    @Override // p060z0.h
    public final void d(boolean z2) {
        k.h(this.f6057f);
        if (z2) {
            this.f6057f.b(0, this.f6058g, this.f6061j);
            l lVar = this.f6057f;
            lVar.f6044b = false;
            lVar.f6045c = false;
            lVar.f6046d = false;
            lVar.f6047e = -1;
        }
    }

    @Override // p060z0.h
    public final void e(long j2, int i2) {
        this.f6062k = j2;
    }

    @Override // p060z0.h
    public final void f(q qVar, E e2) {
        e2.a();
        e2.b();
        this.f6059h = e2.f5943e;
        e2.b();
        I iE = qVar.E(e2.f5942d, 2);
        this.f6060i = iE;
        this.f6057f = new l(iE);
        this.f6052a.l(qVar, e2);
    }
}
