package p060z0;

import B.z;
import T.AbstractC0099b;
import T.C0098a;
import T.I;
import T.K;
import T.n;
import T.q;
import java.util.Arrays;
import java.util.Collections;
import p037o.C;
import p037o.C0135m;
import p037o.C0136n;
import p037o.D;
import p044r.k;
import p044r.o;
import p044r.w;

/* JADX INFO: renamed from: z0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0181e implements h {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final byte[] f5972w = {73, 68, 51};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5973a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5976d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5977e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f5978f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public I f5979g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public I f5980h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f5984l;
    public boolean m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5987p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f5988q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f5990s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public I f5992u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f5993v;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K f5974b = new K(new byte[7], 7);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f5975c = new o(Arrays.copyOf(f5972w, 10));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5981i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5982j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5983k = 256;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5985n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5986o = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f5989r = -9223372036854775807L;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f5991t = -9223372036854775807L;

    public C0181e(int i2, String str, boolean z2) {
        this.f5973a = z2;
        this.f5976d = str;
        this.f5977e = i2;
    }

    @Override // p060z0.h
    public final void a() {
        this.f5991t = -9223372036854775807L;
        this.m = false;
        this.f5981i = 0;
        this.f5982j = 0;
        this.f5983k = 256;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x01e6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p060z0.h
    public final void c(o oVar) throws D {
        byte b2;
        int i2;
        int i3;
        char c2;
        int i4;
        char c3;
        int i5;
        int i6;
        int i7;
        this.f5979g.getClass();
        int i8 = w.f4543a;
        while (oVar.a() > 0) {
            int i9 = this.f5981i;
            byte b3 = -1;
            o oVar2 = this.f5975c;
            int i10 = 3;
            K k2 = this.f5974b;
            int i11 = 4;
            int i12 = 0;
            int i13 = 1;
            if (i9 == 0) {
                byte[] bArr = oVar.f4528a;
                int i14 = oVar.f4529b;
                int i15 = oVar.f4530c;
                while (true) {
                    if (i14 < i15) {
                        int i16 = i14 + 1;
                        int i17 = i10;
                        byte b4 = bArr[i14];
                        int i18 = b4 & 255;
                        if (this.f5983k == 512 && ((65280 | (((byte) i18) & 255 ? 1 : 0) ? 1 : 0) & 65526) == 65520) {
                            if (!this.m) {
                                int i19 = i14 - 1;
                                oVar.G(i14);
                                byte[] bArr2 = k2.f2289b;
                                if (oVar.a() < i13) {
                                    b2 = -1;
                                } else {
                                    oVar.f(bArr2, i12, i13);
                                    k2.q(i11);
                                    int i20 = k2.i(i13);
                                    int i21 = this.f5985n;
                                    if (i21 == -1 || i20 == i21) {
                                        if (this.f5986o != -1) {
                                            byte[] bArr3 = k2.f2289b;
                                            if (oVar.a() >= i13) {
                                                oVar.f(bArr3, i12, i13);
                                                k2.q(2);
                                                i5 = 4;
                                                if (k2.i(4) != this.f5986o) {
                                                    b2 = -1;
                                                } else {
                                                    oVar.G(i16);
                                                }
                                            }
                                        } else {
                                            i5 = 4;
                                        }
                                        byte[] bArr4 = k2.f2289b;
                                        if (oVar.a() >= i5) {
                                            oVar.f(bArr4, i12, i5);
                                            k2.q(14);
                                            int i22 = k2.i(13);
                                            if (i22 < 7) {
                                                b2 = -1;
                                            } else {
                                                byte[] bArr5 = oVar.f4528a;
                                                int i23 = oVar.f4530c;
                                                int i24 = i19 + i22;
                                                if (i24 < i23) {
                                                    byte b5 = bArr5[i24];
                                                    b2 = -1;
                                                    if (b5 == -1) {
                                                        int i25 = i24 + 1;
                                                        if (i25 != i23) {
                                                            byte b6 = bArr5[i25];
                                                            if (((65280 | (b6 & 255 ? 1 : 0) ? 1 : 0) & 65526) == 65520 && ((b6 & 8) >> 3) == i20) {
                                                            }
                                                        }
                                                    } else if (b5 == 73 && ((i6 = i24 + 1) == i23 || (bArr5[i6] == 68 && ((i7 = i24 + 2) == i23 || bArr5[i7] == 51)))) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        b2 = -1;
                                    }
                                }
                                i2 = 1;
                            }
                            this.f5987p = (b4 & 8) >> 3;
                            this.f5984l = (b4 & 1) == 0;
                            if (this.m) {
                                this.f5981i = i17;
                                this.f5982j = 0;
                            } else {
                                this.f5981i = 1;
                                this.f5982j = 0;
                            }
                            oVar.G(i16);
                        } else {
                            b2 = b3;
                            i2 = i13;
                        }
                        int i26 = this.f5983k;
                        int i27 = i18 | i26;
                        if (i27 == 329) {
                            i3 = 3;
                            c2 = 256;
                            i4 = 0;
                            c3 = 2;
                            this.f5983k = 768;
                        } else if (i27 == 511) {
                            i3 = 3;
                            c2 = 256;
                            i4 = 0;
                            c3 = 2;
                            this.f5983k = 512;
                        } else if (i27 == 836) {
                            i3 = 3;
                            c2 = 256;
                            i4 = 0;
                            c3 = 2;
                            this.f5983k = 1024;
                        } else if (i27 != 1075) {
                            c2 = 256;
                            if (i26 != 256) {
                                this.f5983k = 256;
                                i3 = 3;
                                i4 = 0;
                                c3 = 2;
                            } else {
                                i3 = 3;
                                i4 = 0;
                                c3 = 2;
                            }
                            i13 = i2;
                            b3 = b2;
                            i11 = 4;
                            i12 = i4;
                            i10 = i3;
                        } else {
                            this.f5981i = 2;
                            this.f5982j = 3;
                            this.f5990s = 0;
                            oVar2.G(0);
                            oVar.G(i16);
                        }
                        i14 = i16;
                        i13 = i2;
                        b3 = b2;
                        i11 = 4;
                        i12 = i4;
                        i10 = i3;
                    } else {
                        oVar.G(i14);
                    }
                }
            } else if (i9 != 1) {
                if (i9 == 2) {
                    byte[] bArr6 = oVar2.f4528a;
                    int iMin = Math.min(oVar.a(), 10 - this.f5982j);
                    oVar.f(bArr6, this.f5982j, iMin);
                    int i28 = this.f5982j + iMin;
                    this.f5982j = i28;
                    if (i28 == 10) {
                        this.f5980h.c(oVar2, 10, 0);
                        oVar2.G(6);
                        I i29 = this.f5980h;
                        int iT = oVar2.t() + 10;
                        this.f5981i = 4;
                        this.f5982j = 10;
                        this.f5992u = i29;
                        this.f5993v = 0L;
                        this.f5990s = iT;
                    }
                } else if (i9 == 3) {
                    int i30 = this.f5984l ? 7 : 5;
                    byte[] bArr7 = k2.f2289b;
                    int iMin2 = Math.min(oVar.a(), i30 - this.f5982j);
                    oVar.f(bArr7, this.f5982j, iMin2);
                    int i31 = this.f5982j + iMin2;
                    this.f5982j = i31;
                    if (i31 == i30) {
                        k2.q(0);
                        if (this.f5988q) {
                            k2.t(10);
                        } else {
                            int i32 = k2.i(2) + 1;
                            if (i32 != 2) {
                                k.w("AdtsReader", "Detected audio object type: " + i32 + ", but assuming AAC LC.");
                                i32 = 2;
                            }
                            k2.t(5);
                            byte[] bArrB = AbstractC0099b.b(i32, this.f5986o, k2.i(3));
                            C0098a c0098aP = AbstractC0099b.p(new K(bArrB, 2), false);
                            C0135m c0135m = new C0135m();
                            c0135m.f4089a = this.f5978f;
                            c0135m.m = C.m("audio/mp4a-latm");
                            c0135m.f4098j = c0098aP.f2294a;
                            c0135m.f4079B = c0098aP.f2296c;
                            c0135m.f4080C = c0098aP.f2295b;
                            c0135m.f4103p = Collections.singletonList(bArrB);
                            c0135m.f4092d = this.f5976d;
                            c0135m.f4094f = this.f5977e;
                            C0136n c0136n = new C0136n(c0135m);
                            this.f5989r = 1024000000 / ((long) c0136n.f4117D);
                            this.f5979g.a(c0136n);
                            this.f5988q = true;
                        }
                        k2.t(4);
                        int i33 = k2.i(13);
                        int i34 = i33 - 7;
                        if (this.f5984l) {
                            i34 = i33 - 9;
                        }
                        I i35 = this.f5979g;
                        long j2 = this.f5989r;
                        this.f5981i = 4;
                        this.f5982j = 0;
                        this.f5992u = i35;
                        this.f5993v = j2;
                        this.f5990s = i34;
                    }
                } else {
                    if (i9 != 4) {
                        throw new IllegalStateException();
                    }
                    int iMin3 = Math.min(oVar.a(), this.f5990s - this.f5982j);
                    this.f5992u.c(oVar, iMin3, 0);
                    int i36 = this.f5982j + iMin3;
                    this.f5982j = i36;
                    if (i36 == this.f5990s) {
                        k.g(this.f5991t != -9223372036854775807L);
                        this.f5992u.d(this.f5991t, 1, this.f5990s, 0, null);
                        this.f5991t += this.f5993v;
                        this.f5981i = 0;
                        this.f5982j = 0;
                        this.f5983k = 256;
                    }
                }
            } else if (oVar.a() != 0) {
                k2.f2289b[0] = oVar.f4528a[oVar.f4529b];
                k2.q(2);
                int i37 = k2.i(4);
                int i38 = this.f5986o;
                if (i38 == -1 || i37 == i38) {
                    if (!this.m) {
                        this.m = true;
                        this.f5985n = this.f5987p;
                        this.f5986o = i37;
                    }
                    this.f5981i = 3;
                    this.f5982j = 0;
                } else {
                    this.m = false;
                    this.f5981i = 0;
                    this.f5982j = 0;
                    this.f5983k = 256;
                }
            }
        }
    }

    @Override // p060z0.h
    public final void e(long j2, int i2) {
        this.f5991t = j2;
    }

    @Override // p060z0.h
    public final void f(q qVar, E e2) {
        e2.a();
        e2.b();
        this.f5978f = e2.f5943e;
        e2.b();
        I iE = qVar.E(e2.f5942d, 1);
        this.f5979g = iE;
        this.f5992u = iE;
        if (!this.f5973a) {
            this.f5980h = new n();
            return;
        }
        e2.a();
        e2.b();
        I iE2 = qVar.E(e2.f5942d, 5);
        this.f5980h = iE2;
        C0135m c0135m = new C0135m();
        e2.b();
        c0135m.f4089a = e2.f5943e;
        c0135m.m = C.m("application/id3");
        z.p(c0135m, iE2);
    }

    @Override // p060z0.h
    public final void d(boolean z2) {
    }
}
