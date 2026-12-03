package p060z0;

import T.I;
import T.q;
import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;
import p031l1.n;
import p037o.C;
import p037o.C0135m;
import p037o.C0136n;
import p044r.k;
import p044r.o;
import p044r.w;
import p052v.G;

/* JADX INFO: loaded from: classes.dex */
public final class j implements h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final double[] f6021q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f6022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public I f6023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f6024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f6025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final G f6026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean[] f6027f = new boolean[4];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f6028g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f6029h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f6030i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f6031j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f6032k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f6033l;
    public long m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f6034n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f6035o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f6036p;

    public j(n nVar) {
        this.f6024c = nVar;
        i iVar = new i();
        iVar.f6020d = new byte[128];
        this.f6028g = iVar;
        if (nVar != null) {
            this.f6026e = new G(178);
            this.f6025d = new o();
        } else {
            this.f6026e = null;
            this.f6025d = null;
        }
        this.f6033l = -9223372036854775807L;
        this.f6034n = -9223372036854775807L;
    }

    @Override // p060z0.h
    public final void a() {
        p046s.o.a(this.f6027f);
        i iVar = this.f6028g;
        iVar.f6017a = false;
        iVar.f6018b = 0;
        iVar.f6019c = 0;
        G g2 = this.f6026e;
        if (g2 != null) {
            g2.d();
        }
        this.f6029h = 0L;
        this.f6030i = false;
        this.f6033l = -9223372036854775807L;
        this.f6034n = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0115  */
    /* JADX WARN: Code duplicated, block: B:63:0x0187  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3, types: [int] */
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
    public final void c(o oVar) {
        i iVar;
        G g2;
        int i2;
        boolean z2;
        boolean z3;
        int i3;
        float f2;
        int i4;
        float f3;
        int i5;
        long j2;
        k.h(this.f6023b);
        int i6 = oVar.f4529b;
        int i7 = oVar.f4530c;
        byte[] bArr = oVar.f4528a;
        this.f6029h += (long) oVar.a();
        boolean z4 = false;
        this.f6023b.c(oVar, oVar.a(), 0);
        while (true) {
            int iB = p046s.o.b(bArr, i6, i7, this.f6027f);
            iVar = this.f6028g;
            g2 = this.f6026e;
            if (iB == i7) {
                break;
            }
            int i8 = iB + 3;
            int i9 = oVar.f4528a[i8] & 255;
            int i10 = iB - i6;
            if (this.f6031j) {
                i2 = i7;
            } else {
                if (i10 > 0) {
                    iVar.a(bArr, i6, iB);
                }
                ?? r12 = i10 < 0 ? -i10 : z4;
                if (iVar.f6017a) {
                    ?? r15 = iVar.f6018b - r12;
                    iVar.f6018b = r15;
                    if (iVar.f6019c == 0 && i9 == 181) {
                        iVar.f6019c = r15;
                        i2 = i7;
                    } else {
                        iVar.f6017a = z4;
                        String str = this.f6022a;
                        str.getClass();
                        byte[] bArrCopyOf = Arrays.copyOf(iVar.f6020d, iVar.f6018b);
                        int i11 = bArrCopyOf[4] & 255;
                        byte b2 = bArrCopyOf[5];
                        i2 = i7;
                        int i12 = ((b2 & 255) >> 4) | (i11 << 4);
                        int i13 = (bArrCopyOf[6] & 255) | ((b2 & 15) << 8);
                        int i14 = (bArrCopyOf[7] & 240) >> 4;
                        if (i14 == 2) {
                            f2 = i13 * 4;
                            i4 = i12 * 3;
                        } else if (i14 != 3) {
                            if (i14 != 4) {
                                f3 = 1.0f;
                            } else {
                                f2 = i13 * 121;
                                i4 = i12 * 100;
                            }
                            C0135m c0135m = new C0135m();
                            c0135m.f4089a = str;
                            c0135m.m = C.m("video/mpeg2");
                            c0135m.f4107t = i12;
                            c0135m.f4108u = i13;
                            c0135m.f4111x = f3;
                            c0135m.f4103p = Collections.singletonList(bArrCopyOf);
                            C0136n c0136n = new C0136n(c0135m);
                            i5 = (bArrCopyOf[7] & 15) - 1;
                            if (i5 >= 0 || i5 >= 8) {
                                j2 = 0;
                            } else {
                                double d2 = f6021q[i5];
                                byte b3 = bArrCopyOf[iVar.f6019c + 9];
                                int i15 = (b3 & 96) >> 5;
                                int i16 = b3 & 31;
                                if (i15 != i16) {
                                    d2 *= (((double) i15) + 1.0d) / ((double) (i16 + 1));
                                }
                                j2 = (long) (1000000.0d / d2);
                            }
                            Pair pairCreate = Pair.create(c0136n, Long.valueOf(j2));
                            this.f6023b.a((C0136n) pairCreate.first);
                            this.f6032k = ((Long) pairCreate.second).longValue();
                            this.f6031j = true;
                        } else {
                            f2 = i13 * 16;
                            i4 = i12 * 9;
                        }
                        f3 = f2 / i4;
                        C0135m c0135m2 = new C0135m();
                        c0135m2.f4089a = str;
                        c0135m2.m = C.m("video/mpeg2");
                        c0135m2.f4107t = i12;
                        c0135m2.f4108u = i13;
                        c0135m2.f4111x = f3;
                        c0135m2.f4103p = Collections.singletonList(bArrCopyOf);
                        C0136n c0136n2 = new C0136n(c0135m2);
                        i5 = (bArrCopyOf[7] & 15) - 1;
                        if (i5 >= 0) {
                            j2 = 0;
                        } else {
                            j2 = 0;
                        }
                        Pair pairCreate2 = Pair.create(c0136n2, Long.valueOf(j2));
                        this.f6023b.a((C0136n) pairCreate2.first);
                        this.f6032k = ((Long) pairCreate2.second).longValue();
                        this.f6031j = true;
                    }
                } else {
                    i2 = i7;
                    if (i9 == 179) {
                        iVar.f6017a = true;
                    }
                }
                iVar.a(i.f6016e, 0, 3);
            }
            if (g2 == null) {
                z2 = true;
            } else {
                if (i10 > 0) {
                    g2.a(bArr, i6, iB);
                    i3 = 0;
                } else {
                    i3 = -i10;
                }
                if (g2.b(i3)) {
                    int iK = p046s.o.k((byte[]) g2.f4991e, g2.f4990d);
                    int i17 = w.f4543a;
                    byte[] bArr2 = (byte[]) g2.f4991e;
                    o oVar2 = this.f6025d;
                    oVar2.E(bArr2, iK);
                    this.f6024c.k(this.f6034n, oVar2);
                }
                if (i9 == 178) {
                    z2 = true;
                    if (oVar.f4528a[iB + 2] == 1) {
                        g2.e(i9);
                    }
                } else {
                    z2 = true;
                }
            }
            if (i9 == 0 || i9 == 179) {
                int i18 = i2 - iB;
                if (this.f6036p && this.f6031j) {
                    long j3 = this.f6034n;
                    if (j3 != -9223372036854775807L) {
                        this.f6023b.d(j3, this.f6035o ? 1 : 0, ((int) (this.f6029h - this.m)) - i18, i18, null);
                    }
                }
                if (!this.f6030i || this.f6036p) {
                    this.m = this.f6029h - ((long) i18);
                    long j4 = this.f6033l;
                    if (j4 == -9223372036854775807L) {
                        long j5 = this.f6034n;
                        j4 = j5 != -9223372036854775807L ? j5 + this.f6032k : -9223372036854775807L;
                    }
                    this.f6034n = j4;
                    z4 = false;
                    this.f6035o = false;
                    this.f6033l = -9223372036854775807L;
                    z3 = true;
                    this.f6030i = true;
                } else {
                    z3 = true;
                    z4 = false;
                }
                this.f6036p = i9 == 0 ? z3 : z4;
            } else {
                if (i9 == 184) {
                    this.f6035o = z2;
                }
                z4 = false;
            }
            i6 = i8;
            i7 = i2;
        }
        if (!this.f6031j) {
            iVar.a(bArr, i6, i7);
        }
        if (g2 != null) {
            g2.a(bArr, i6, i7);
        }
    }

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
    public final void d(boolean z2) {
        k.h(this.f6023b);
        if (z2) {
            boolean z3 = this.f6035o;
            this.f6023b.d(this.f6034n, z3 ? 1 : 0, (int) (this.f6029h - this.m), 0, null);
        }
    }

    @Override // p060z0.h
    public final void e(long j2, int i2) {
        this.f6033l = j2;
    }

    @Override // p060z0.h
    public final void f(q qVar, E e2) {
        e2.a();
        e2.b();
        this.f6022a = e2.f5943e;
        e2.b();
        this.f6023b = qVar.E(e2.f5942d, 2);
        n nVar = this.f6024c;
        if (nVar != null) {
            nVar.l(qVar, e2);
        }
    }
}
