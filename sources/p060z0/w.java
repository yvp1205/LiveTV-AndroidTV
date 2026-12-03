package p060z0;

import B.z;
import T.K;
import T.q;
import p044r.k;
import p044r.o;
import p044r.t;

/* JADX INFO: loaded from: classes.dex */
public final class w implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f6191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K f6192b = new K(new byte[10], 10);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6193c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public t f6195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6196f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6197g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f6198h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6199i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6200j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f6201k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f6202l;

    public w(h hVar) {
        this.f6191a = hVar;
    }

    @Override // p060z0.F
    public final void a() {
        this.f6193c = 0;
        this.f6194d = 0;
        this.f6198h = false;
        this.f6191a.a();
    }

    @Override // p060z0.F
    public final void b(t tVar, q qVar, E e2) {
        this.f6195e = tVar;
        this.f6191a.f(qVar, e2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [T.K] */
    /* JADX WARN: Type inference failed for: r11v3, types: [int] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r4v0, types: [z0.h] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p060z0.F
    public final void c(int i2, o oVar) {
        int i3;
        ?? r7;
        int i4;
        k.h(this.f6195e);
        int i5 = i2 & 1;
        ?? r4 = this.f6191a;
        int i6 = 2;
        ?? r8 = 0;
        if (i5 != 0) {
            int i7 = this.f6193c;
            if (i7 != 0 && i7 != 1) {
                if (i7 == 2) {
                    k.w("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i7 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.f6200j != -1) {
                        k.w("PesReader", "Unexpected start indicator: expected " + this.f6200j + " more bytes");
                    }
                    r4.d(oVar.f4530c == 0);
                }
            }
            this.f6193c = 1;
            this.f6194d = 0;
        }
        int i8 = i2;
        while (oVar.a() > 0) {
            int i9 = this.f6193c;
            if (i9 != 0) {
                ?? r11 = this.f6192b;
                if (i9 != 1) {
                    if (i9 == i6) {
                        if (d(oVar, r11.f2289b, Math.min(10, this.f6199i)) && d(oVar, null, this.f6199i)) {
                            r11.q(r8);
                            this.f6202l = -9223372036854775807L;
                            if (this.f6196f) {
                                r11.t(4);
                                long jI = ((long) r11.i(3)) << 30;
                                r11.t(1);
                                long jI2 = ((long) (r11.i(15) << 15)) | jI;
                                r11.t(1);
                                long jI3 = jI2 | ((long) r11.i(15));
                                r11.t(1);
                                if (!this.f6198h && this.f6197g) {
                                    r11.t(4);
                                    long jI4 = ((long) r11.i(3)) << 30;
                                    r11.t(1);
                                    long jI5 = jI4 | ((long) (r11.i(15) << 15));
                                    r11.t(1);
                                    long jI6 = jI5 | ((long) r11.i(15));
                                    r11.t(1);
                                    this.f6195e.b(jI6);
                                    this.f6198h = true;
                                }
                                this.f6202l = this.f6195e.b(jI3);
                            }
                            i8 |= this.f6201k ? 4 : 0;
                            r4.e(this.f6202l, i8);
                            this.f6193c = 3;
                            this.f6194d = 0;
                            r8 = 0;
                            i6 = 2;
                        }
                    } else {
                        if (i9 != 3) {
                            throw new IllegalStateException();
                        }
                        int iA = oVar.a();
                        int i10 = this.f6200j;
                        ?? r12 = i10 == -1 ? r8 : iA - i10;
                        if (r12 > 0) {
                            iA -= r12;
                            oVar.F(oVar.f4529b + iA);
                        }
                        r4.c(oVar);
                        int i11 = this.f6200j;
                        if (i11 != -1) {
                            int i12 = i11 - iA;
                            this.f6200j = i12;
                            if (i12 == 0) {
                                r4.d(r8);
                                this.f6193c = 1;
                                this.f6194d = r8;
                            }
                        }
                    }
                    i3 = i6;
                    r7 = r8;
                } else {
                    ?? r9 = r8;
                    if (d(oVar, r11.f2289b, 9)) {
                        r11.q(r9 == true ? 1 : 0);
                        int i13 = r11.i(24);
                        if (i13 != 1) {
                            z.k(i13, "Unexpected start code prefix: ", "PesReader");
                            this.f6200j = -1;
                            i4 = 0;
                            i3 = 2;
                        } else {
                            r11.t(8);
                            int i14 = r11.i(16);
                            r11.t(5);
                            this.f6201k = r11.h();
                            i3 = 2;
                            r11.t(2);
                            this.f6196f = r11.h();
                            this.f6197g = r11.h();
                            r11.t(6);
                            int i15 = r11.i(8);
                            this.f6199i = i15;
                            if (i14 == 0) {
                                this.f6200j = -1;
                            } else {
                                int i16 = (i14 - 3) - i15;
                                this.f6200j = i16;
                                if (i16 < 0) {
                                    k.w("PesReader", "Found negative packet payload size: " + this.f6200j);
                                    this.f6200j = -1;
                                }
                            }
                            i4 = 2;
                        }
                        this.f6193c = i4;
                        r7 = 0;
                        this.f6194d = 0;
                    } else {
                        i3 = 2;
                        r7 = r9;
                    }
                }
            } else {
                i3 = i6;
                r7 = r8;
                oVar.H(oVar.a());
            }
            r8 = r7;
            i6 = i3;
        }
    }

    public final boolean d(o oVar, byte[] bArr, int i2) {
        int iMin = Math.min(oVar.a(), i2 - this.f6194d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            oVar.H(iMin);
        } else {
            oVar.f(bArr, this.f6194d, iMin);
        }
        int i3 = this.f6194d + iMin;
        this.f6194d = i3;
        return i3 == i2;
    }
}
