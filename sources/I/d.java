package I;

import B.z;
import H.C0014j;
import H.C0018n;
import T.I;
import T.q;
import java.util.Locale;
import p037o.C0135m;
import p037o.C0136n;
import p044r.o;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class d implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0018n f917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public I f918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f920e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f921f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f922g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f923h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f924i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f925j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f926k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f927l;
    public boolean m;

    public d(C0018n c0018n, int i2) {
        this.f916a = i2;
        switch (i2) {
            case 1:
                this.f917b = c0018n;
                this.f919d = -9223372036854775807L;
                this.f922g = -1;
                this.f923h = -9223372036854775807L;
                this.f920e = 0L;
                this.f921f = -1;
                this.f924i = -1;
                this.f925j = -1;
                break;
            default:
                this.f917b = c0018n;
                this.f919d = -9223372036854775807L;
                this.f922g = -1;
                break;
        }
    }

    @Override // I.i
    public final void a(long j2, long j3) {
        switch (this.f916a) {
            case 0:
                this.f919d = j2;
                this.f921f = 0;
                this.f920e = j3;
                break;
            default:
                this.f919d = j2;
                this.f922g = -1;
                this.f920e = j3;
                break;
        }
    }

    @Override // I.i
    public final void b(long j2) {
        switch (this.f916a) {
            case 0:
                p044r.k.g(this.f919d == -9223372036854775807L);
                this.f919d = j2;
                break;
            default:
                p044r.k.g(this.f919d == -9223372036854775807L);
                this.f919d = j2;
                break;
        }
    }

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
    @Override // I.i
    public final void c(o oVar, long j2, int i2, boolean z2) {
        int i3;
        int i4;
        int i5 = this.f916a;
        C0018n c0018n = this.f917b;
        switch (i5) {
            case 0:
                p044r.k.h(this.f918c);
                int i6 = oVar.f4529b;
                int iA = oVar.A();
                Object[] objArr = (iA & 1024) > 0;
                if ((iA & 512) == 0 && (iA & 504) == 0 && (iA & 7) == 0) {
                    if (objArr == true) {
                        if (this.m && this.f921f > 0) {
                            I i7 = this.f918c;
                            i7.getClass();
                            i7.d(this.f923h, this.f926k ? 1 : 0, this.f921f, 0, null);
                            this.f921f = 0;
                            this.f923h = -9223372036854775807L;
                            this.f926k = false;
                            this.m = false;
                        }
                        this.m = true;
                        if ((oVar.e() & 252) < 128) {
                            p044r.k.w("RtpH263Reader", "Picture start Code (PSC) missing, dropping packet.");
                        } else {
                            byte[] bArr = oVar.f4528a;
                            bArr[i6] = 0;
                            bArr[i6 + 1] = 0;
                            oVar.G(i6);
                        }
                    } else if (this.m) {
                        int iA2 = C0014j.a(this.f922g);
                        if (i2 < iA2) {
                            int i8 = w.f4543a;
                            Locale locale = Locale.US;
                            p044r.k.w("RtpH263Reader", "Received RTP packet with unexpected sequence number. Expected: " + iA2 + "; received: " + i2 + ". Dropping packet.");
                        }
                    } else {
                        p044r.k.w("RtpH263Reader", "First payload octet of the H263 packet is not the beginning of a new H263 partition, Dropping current packet.");
                    }
                    if (this.f921f == 0) {
                        boolean z3 = this.f927l;
                        int i9 = oVar.f4529b;
                        if (((oVar.w() >> 10) & 63) == 32) {
                            int iE = oVar.e();
                            int i10 = (iE >> 1) & 1;
                            if (!z3 && i10 == 0) {
                                int i11 = (iE >> 2) & 7;
                                if (i11 == 1) {
                                    this.f924i = 128;
                                    this.f925j = 96;
                                } else {
                                    int i12 = i11 - 2;
                                    this.f924i = 176 << i12;
                                    this.f925j = 144 << i12;
                                }
                            }
                            oVar.G(i9);
                            this.f926k = i10 == 0;
                        } else {
                            oVar.G(i9);
                            this.f926k = false;
                        }
                        if (!this.f927l && this.f926k) {
                            int i13 = this.f924i;
                            C0136n c0136n = c0018n.f796c;
                            if (i13 != c0136n.f4146u || this.f925j != c0136n.f4147v) {
                                I i14 = this.f918c;
                                C0135m c0135mA = c0136n.a();
                                c0135mA.f4107t = this.f924i;
                                c0135mA.f4108u = this.f925j;
                                z.p(c0135mA, i14);
                            }
                            this.f927l = true;
                        }
                    }
                    int iA3 = oVar.a();
                    this.f918c.c(oVar, iA3, 0);
                    this.f921f += iA3;
                    this.f923h = p000a.a.T(this.f920e, j2, this.f919d, 90000);
                    if (z2) {
                        I i15 = this.f918c;
                        i15.getClass();
                        i15.d(this.f923h, this.f926k ? 1 : 0, this.f921f, 0, null);
                        this.f921f = 0;
                        this.f923h = -9223372036854775807L;
                        this.f926k = false;
                        this.m = false;
                    }
                    this.f922g = i2;
                } else {
                    p044r.k.w("RtpH263Reader", "Dropping packet: video reduncancy coding is not supported, packet header VRC, or PLEN or PEBIT is non-zero");
                }
                break;
            default:
                p044r.k.h(this.f918c);
                int iU = oVar.u();
                if ((iU & 8) == 8) {
                    if (this.f926k && this.f922g > 0) {
                        I i16 = this.f918c;
                        i16.getClass();
                        i16.d(this.f923h, this.m ? 1 : 0, this.f922g, 0, null);
                        this.f922g = -1;
                        this.f923h = -9223372036854775807L;
                        this.f926k = false;
                    }
                    this.f926k = true;
                } else if (this.f926k) {
                    int iA4 = C0014j.a(this.f921f);
                    if (i2 < iA4) {
                        int i17 = w.f4543a;
                        Locale locale2 = Locale.US;
                        p044r.k.w("RtpVp9Reader", "Received RTP packet with unexpected sequence number. Expected: " + iA4 + "; received: " + i2 + ". Dropping packet.");
                    }
                } else {
                    p044r.k.w("RtpVp9Reader", "First payload octet of the RTP packet is not the beginning of a new VP9 partition, Dropping current packet.");
                }
                if ((iU & 128) == 0 || (oVar.u() & 128) == 0 || oVar.a() >= 1) {
                    int i18 = iU & 16;
                    p044r.k.b("VP9 flexible mode is not supported.", i18 == 0);
                    if ((iU & 32) != 0) {
                        oVar.H(1);
                        if (oVar.a() >= 1) {
                            if (i18 == 0) {
                                oVar.H(1);
                            }
                        }
                    }
                    if ((iU & 2) != 0) {
                        int iU2 = oVar.u();
                        int i19 = (iU2 >> 5) & 7;
                        if ((iU2 & 16) != 0) {
                            int i20 = i19 + 1;
                            if (oVar.a() >= i20 * 4) {
                                for (int i21 = 0; i21 < i20; i21++) {
                                    this.f924i = oVar.A();
                                    this.f925j = oVar.A();
                                }
                            }
                        }
                        if ((iU2 & 8) != 0) {
                            int iU3 = oVar.u();
                            if (oVar.a() >= iU3) {
                                for (int i22 = 0; i22 < iU3; i22++) {
                                    int iA5 = (oVar.A() & 12) >> 2;
                                    if (oVar.a() >= iA5) {
                                        oVar.H(iA5);
                                    }
                                    break;
                                }
                            }
                        }
                    }
                    if (this.f922g == -1 && this.f926k) {
                        this.m = (oVar.e() & 4) == 0;
                    }
                    if (!this.f927l && (i3 = this.f924i) != -1 && (i4 = this.f925j) != -1) {
                        C0136n c0136n2 = c0018n.f796c;
                        if (i3 != c0136n2.f4146u || i4 != c0136n2.f4147v) {
                            I i23 = this.f918c;
                            C0135m c0135mA2 = c0136n2.a();
                            c0135mA2.f4107t = this.f924i;
                            c0135mA2.f4108u = this.f925j;
                            z.p(c0135mA2, i23);
                        }
                        this.f927l = true;
                    }
                    int iA6 = oVar.a();
                    this.f918c.c(oVar, iA6, 0);
                    int i24 = this.f922g;
                    if (i24 == -1) {
                        this.f922g = iA6;
                    } else {
                        this.f922g = i24 + iA6;
                    }
                    this.f923h = p000a.a.T(this.f920e, j2, this.f919d, 90000);
                    if (z2) {
                        I i25 = this.f918c;
                        i25.getClass();
                        i25.d(this.f923h, this.m ? 1 : 0, this.f922g, 0, null);
                        this.f922g = -1;
                        this.f923h = -9223372036854775807L;
                        this.f926k = false;
                    }
                    this.f921f = i2;
                }
                break;
        }
    }

    @Override // I.i
    public final void d(q qVar, int i2) {
        switch (this.f916a) {
            case 0:
                I iE = qVar.E(i2, 2);
                this.f918c = iE;
                iE.a(this.f917b.f796c);
                break;
            default:
                I iE2 = qVar.E(i2, 2);
                this.f918c = iE2;
                iE2.a(this.f917b.f796c);
                break;
        }
    }
}
