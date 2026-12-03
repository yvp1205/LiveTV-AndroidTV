package p035n0;

import B.z;
import C.p;
import S0.G;
import S0.I;
import S0.Z;
import T.AbstractC0099b;
import T.B;
import T.C;
import T.D;
import T.J;
import T.o;
import T.q;
import T.s;
import T.t;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import p023i0.a;
import p023i0.c;
import p037o.A;
import p037o.C0135m;
import p037o.C0136n;
import p042q0.j;
import p044r.k;
import p044r.w;
import p046s.b;
import p046s.d;
import p046s.e;

/* JADX INFO: loaded from: classes.dex */
public final class n implements o, C {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public m[] f3863A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long[][] f3864B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f3865C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public long f3866D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f3867E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public a f3868F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f3869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p044r.o f3871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p044r.o f3872d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p044r.o f3873e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p044r.o f3874f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayDeque f3875g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p f3876h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f3877i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Z f3878j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3879k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3880l;
    public long m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3881n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p044r.o f3882o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3883p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3884q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f3885r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3886s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3887t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f3888u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f3889v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f3890w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f3891x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f3892y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public q f3893z;

    public n(j jVar, int i2) {
        this.f3869a = jVar;
        this.f3870b = i2;
        G g2 = I.f2152k;
        this.f3878j = Z.f2178n;
        this.f3879k = (i2 & 4) != 0 ? 3 : 0;
        this.f3876h = new p();
        this.f3877i = new ArrayList();
        this.f3874f = new p044r.o(16);
        this.f3875g = new ArrayDeque();
        this.f3871c = new p044r.o(p046s.o.f4711a);
        this.f3872d = new p044r.o(5);
        this.f3873e = new p044r.o();
        this.f3883p = -1;
        this.f3893z = q.f2382g;
        this.f3863A = new m[0];
        this.f3887t = (i2 & 32) == 0;
    }

    @Override // T.o
    public final void a(long j2, long j3) {
        this.f3875g.clear();
        this.f3881n = 0;
        this.f3883p = -1;
        this.f3884q = 0;
        this.f3885r = 0;
        this.f3886s = 0;
        this.f3887t = (this.f3870b & 32) == 0;
        if (j2 == 0) {
            if (this.f3879k != 3) {
                this.f3879k = 0;
                this.f3881n = 0;
                return;
            } else {
                p pVar = this.f3876h;
                pVar.f3898a.clear();
                pVar.f3899b = 0;
                this.f3877i.clear();
                return;
            }
        }
        for (m mVar : this.f3863A) {
            u uVar = mVar.f3859b;
            int iE = w.e(uVar.f3940f, j3, false);
            while (true) {
                if (iE < 0) {
                    iE = -1;
                    break;
                } else if ((uVar.f3941g[iE] & 1) != 0) {
                    break;
                } else {
                    iE--;
                }
            }
            if (iE == -1) {
                iE = uVar.a(j3);
            }
            mVar.f3862e = iE;
            J j4 = mVar.f3861d;
            if (j4 != null) {
                j4.f2282b = false;
                j4.f2283c = 0;
            }
        }
    }

    @Override // T.o
    public final void c(q qVar) {
        if ((this.f3870b & 16) == 0) {
            qVar = new p(qVar, this.f3869a);
        }
        this.f3893z = qVar;
    }

    @Override // T.o
    public final List e() {
        return this.f3878j;
    }

    @Override // T.C
    public final boolean f() {
        return true;
    }

    @Override // T.o
    public final boolean g(T.p pVar) {
        Z zN;
        T.G gK = q.k(pVar, false, (this.f3870b & 2) != 0);
        if (gK != null) {
            zN = I.n(gK);
        } else {
            G g2 = I.f2152k;
            zN = Z.f2178n;
        }
        this.f3878j = zN;
        return gK == null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0070  */
    /* JADX WARN: Code duplicated, block: B:36:0x0074  */
    /* JADX WARN: Code duplicated, block: B:38:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x0092 A[LOOP:2: B:37:0x0087->B:41:0x0092, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x0098  */
    /* JADX WARN: Code duplicated, block: B:46:0x009e  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bc A[LOOP:3: B:51:0x00b2->B:55:0x00bc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00da  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e4 A[EDGE_INSN: B:73:0x00e4->B:65:0x00e4 BREAK  A[LOOP:1: B:32:0x006b->B:64:0x00e0], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x008f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00ba A[EDGE_INSN: B:81:0x00ba->B:54:0x00ba BREAK  A[LOOP:3: B:51:0x00b2->B:55:0x00bc], SYNTHETIC] */
    @Override // T.C
    public final B h(long j2) {
        long j3;
        long j4;
        long j5;
        int i2;
        long jMin;
        m[] mVarArr;
        int i3;
        u uVar;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int iE;
        int iA;
        int iE2;
        int iA2;
        m[] mVarArr2 = this.f3863A;
        int length = mVarArr2.length;
        D d2 = D.f2267c;
        if (length == 0) {
            return new B(d2, d2);
        }
        int i4 = this.f3865C;
        boolean z2 = false;
        int i5 = -1;
        long jMin2 = -1;
        if (i4 != -1) {
            u uVar2 = mVarArr2[i4].f3859b;
            long[] jArr3 = uVar2.f3940f;
            int iE3 = w.e(jArr3, j2, false);
            while (true) {
                if (iE3 < 0) {
                    iE3 = -1;
                    break;
                }
                if ((uVar2.f3941g[iE3] & 1) != 0) {
                    break;
                }
                iE3--;
            }
            if (iE3 == -1) {
                iE3 = uVar2.a(j2);
            }
            long[] jArr4 = uVar2.f3937c;
            if (iE3 == -1) {
                return new B(d2, d2);
            }
            j4 = jArr3[iE3];
            j3 = jArr4[iE3];
            if (j4 < j2 && iE3 < uVar2.f3936b - 1 && (iA2 = uVar2.a(j2)) != -1 && iA2 != iE3) {
                j5 = jArr3[iA2];
                jMin2 = jArr4[iA2];
            }
            i2 = 0;
            jMin = j3;
            while (true) {
                mVarArr = this.f3863A;
                if (i2 < mVarArr.length) {
                    break;
                }
                if (i2 != this.f3865C) {
                    uVar = mVarArr[i2].f3859b;
                    jArr = uVar.f3937c;
                    iArr = uVar.f3941g;
                    jArr2 = uVar.f3940f;
                    iE = w.e(jArr2, j4, z2);
                    while (true) {
                        if (iE >= 0) {
                            iA = i5;
                            break;
                        }
                        if ((iArr[iE] & 1) != 0) {
                            iA = iE;
                            break;
                        }
                        iE--;
                    }
                    if (iA == i5) {
                        iA = uVar.a(j4);
                    }
                    if (iA == i5) {
                        jMin = Math.min(jArr[iA], jMin);
                    }
                    if (j5 != -9223372036854775807L) {
                        z2 = false;
                        iE2 = w.e(jArr2, j5, false);
                        while (true) {
                            if (iE2 >= 0) {
                                iE2 = -1;
                                break;
                            }
                            if ((iArr[iE2] & 1) != 0) {
                                break;
                            }
                            iE2--;
                        }
                        i3 = -1;
                        if (iE2 == -1) {
                            iE2 = uVar.a(j5);
                        }
                        if (iE2 == -1) {
                            jMin2 = jMin2;
                        } else {
                            jMin2 = Math.min(jArr[iE2], jMin2);
                        }
                    } else {
                        jMin2 = jMin2;
                        z2 = false;
                        i3 = -1;
                    }
                } else {
                    i3 = i5;
                }
                i2++;
                i5 = i3;
            }
            D d3 = new D(j4, jMin);
            return j5 == -9223372036854775807L ? new B(d3, d3) : new B(d3, new D(j5, jMin2));
        }
        j3 = Long.MAX_VALUE;
        j4 = j2;
        j5 = -9223372036854775807L;
        i2 = 0;
        jMin = j3;
        while (true) {
            mVarArr = this.f3863A;
            if (i2 < mVarArr.length) {
                break;
                break;
            }
            if (i2 != this.f3865C) {
                uVar = mVarArr[i2].f3859b;
                jArr = uVar.f3937c;
                iArr = uVar.f3941g;
                jArr2 = uVar.f3940f;
                iE = w.e(jArr2, j4, z2);
                while (true) {
                    if (iE >= 0) {
                        iA = i5;
                        break;
                    }
                    if ((iArr[iE] & 1) != 0) {
                        iA = iE;
                        break;
                    }
                    iE--;
                }
                if (iA == i5) {
                    iA = uVar.a(j4);
                }
                if (iA == i5) {
                    jMin = Math.min(jArr[iA], jMin);
                }
                if (j5 != -9223372036854775807L) {
                    z2 = false;
                    iE2 = w.e(jArr2, j5, false);
                    while (true) {
                        if (iE2 >= 0) {
                            iE2 = -1;
                            break;
                        }
                        if ((iArr[iE2] & 1) != 0) {
                            break;
                            break;
                        }
                        iE2--;
                    }
                    i3 = -1;
                    if (iE2 == -1) {
                        iE2 = uVar.a(j5);
                    }
                    if (iE2 == -1) {
                        jMin2 = jMin2;
                    } else {
                        jMin2 = Math.min(jArr[iE2], jMin2);
                    }
                } else {
                    jMin2 = jMin2;
                    z2 = false;
                    i3 = -1;
                }
            } else {
                i3 = i5;
            }
            i2++;
            i5 = i3;
        }
        D d4 = new D(j4, jMin);
        if (j5 == -9223372036854775807L) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:250:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:255:0x0501  */
    /* JADX WARN: Code duplicated, block: B:276:0x0575  */
    /* JADX WARN: Code duplicated, block: B:277:0x0588  */
    /* JADX WARN: Code duplicated, block: B:279:0x058e  */
    /* JADX WARN: Code duplicated, block: B:286:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:289:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:304:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:355:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:359:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:363:0x06eb  */
    /* JADX WARN: Code duplicated, block: B:364:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:373:0x0504 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:377:0x06fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:381:0x0006 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:388:0x014e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:390:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:393:0x015d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:62:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:65:0x0101  */
    /* JADX WARN: Code duplicated, block: B:67:0x0115  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // T.o
    public final int i(T.p pVar, s sVar) throws p037o.D {
        int i2;
        int i3;
        char c2;
        int i4;
        ArrayList arrayList;
        List listK;
        int i5;
        List listK2;
        boolean z2;
        boolean z3;
        long j2;
        long length;
        b bVar;
        long j3;
        int i6;
        int i7;
        long j4;
        long j5;
        long j6;
        int i8;
        boolean z4;
        while (true) {
            int i9 = this.f3879k;
            ArrayDeque arrayDeque = this.f3875g;
            int i10 = this.f3870b;
            p044r.o oVar = this.f3873e;
            int i11 = 4;
            int i12 = 2;
            if (i9 == 0) {
                int i13 = this.f3881n;
                p044r.o oVar2 = this.f3874f;
                if (i13 != 0) {
                    j2 = this.m;
                    if (j2 == 1) {
                        pVar.readFully(oVar2.f4528a, 8, 8);
                        this.f3881n += 8;
                        this.m = oVar2.z();
                    } else if (j2 == 0) {
                        length = pVar.getLength();
                        if (length == -1 && (bVar = (b) arrayDeque.peek()) != null) {
                            length = bVar.f4653l;
                        }
                        if (length != -1) {
                            this.m = (length - pVar.getPosition()) + ((long) this.f3881n);
                        }
                    }
                    j3 = this.m;
                    i6 = this.f3881n;
                    if (j3 >= i6) {
                        throw p037o.D.c("Atom size less than header length (unsupported).");
                    }
                    i7 = this.f3880l;
                    if (i7 != 1836019574 || i7 == 1953653099 || i7 == 1835297121 || i7 == 1835626086 || i7 == 1937007212 || i7 == 1701082227 || i7 == 1835365473 || i7 == 1701082724) {
                        long position = pVar.getPosition();
                        j4 = this.m;
                        j5 = this.f3881n;
                        j6 = (position + j4) - j5;
                        if (j4 != j5 && this.f3880l == 1835365473) {
                            oVar.D(8);
                            pVar.B(oVar.f4528a, 0, 8);
                            byte[] bArr = f.f3795a;
                            i8 = oVar.f4529b;
                            oVar.H(4);
                            if (oVar.h() != 1751411826) {
                                i8 += 4;
                            }
                            oVar.G(i8);
                            pVar.q(oVar.f4529b);
                            pVar.o();
                        }
                        arrayDeque.push(new b(j6, this.f3880l));
                        if (this.m == this.f3881n) {
                            l(j6);
                        } else {
                            this.f3879k = 0;
                            this.f3881n = 0;
                        }
                    } else if (i7 == 1835296868 || i7 == 1836476516 || i7 == 1751411826 || i7 == 1937011556 || i7 == 1937011827 || i7 == 1937011571 || i7 == 1668576371 || i7 == 1701606260 || i7 == 1937011555 || i7 == 1937011578 || i7 == 1937013298 || i7 == 1937007471 || i7 == 1668232756 || i7 == 1953196132 || i7 == 1718909296 || i7 == 1969517665 || i7 == 1801812339 || i7 == 1768715124) {
                        k.g(i6 == 8);
                        k.g(this.m <= 2147483647L);
                        p044r.o oVar3 = new p044r.o((int) this.m);
                        System.arraycopy(oVar2.f4528a, 0, oVar3.f4528a, 0, 8);
                        this.f3882o = oVar3;
                        this.f3879k = 1;
                    } else {
                        long position2 = pVar.getPosition();
                        long j7 = this.f3881n;
                        long j8 = position2 - j7;
                        if (this.f3880l == 1836086884) {
                            this.f3868F = new a(0L, j8, -9223372036854775807L, j8 + j7, this.m - j7);
                        }
                        this.f3882o = null;
                        this.f3879k = 1;
                    }
                    z4 = true;
                } else if (pVar.g(oVar2.f4528a, 0, 8, true)) {
                    this.f3881n = 8;
                    oVar2.G(0);
                    this.m = oVar2.w();
                    this.f3880l = oVar2.h();
                    j2 = this.m;
                    if (j2 == 1) {
                        pVar.readFully(oVar2.f4528a, 8, 8);
                        this.f3881n += 8;
                        this.m = oVar2.z();
                    } else if (j2 == 0) {
                        length = pVar.getLength();
                        if (length == -1) {
                            length = bVar.f4653l;
                        }
                        if (length != -1) {
                            this.m = (length - pVar.getPosition()) + ((long) this.f3881n);
                        }
                    }
                    j3 = this.m;
                    i6 = this.f3881n;
                    if (j3 >= i6) {
                        throw p037o.D.c("Atom size less than header length (unsupported).");
                    }
                    i7 = this.f3880l;
                    if (i7 != 1836019574) {
                        long position3 = pVar.getPosition();
                        j4 = this.m;
                        j5 = this.f3881n;
                        j6 = (position3 + j4) - j5;
                        if (j4 != j5) {
                            oVar.D(8);
                            pVar.B(oVar.f4528a, 0, 8);
                            byte[] bArr2 = f.f3795a;
                            i8 = oVar.f4529b;
                            oVar.H(4);
                            if (oVar.h() != 1751411826) {
                                i8 += 4;
                            }
                            oVar.G(i8);
                            pVar.q(oVar.f4529b);
                            pVar.o();
                        }
                        arrayDeque.push(new b(j6, this.f3880l));
                        if (this.m == this.f3881n) {
                            l(j6);
                        } else {
                            this.f3879k = 0;
                            this.f3881n = 0;
                        }
                    } else {
                        long position4 = pVar.getPosition();
                        j4 = this.m;
                        j5 = this.f3881n;
                        j6 = (position4 + j4) - j5;
                        if (j4 != j5) {
                            oVar.D(8);
                            pVar.B(oVar.f4528a, 0, 8);
                            byte[] bArr3 = f.f3795a;
                            i8 = oVar.f4529b;
                            oVar.H(4);
                            if (oVar.h() != 1751411826) {
                                i8 += 4;
                            }
                            oVar.G(i8);
                            pVar.q(oVar.f4529b);
                            pVar.o();
                        }
                        arrayDeque.push(new b(j6, this.f3880l));
                        if (this.m == this.f3881n) {
                            l(j6);
                        } else {
                            this.f3879k = 0;
                            this.f3881n = 0;
                        }
                    }
                    z4 = true;
                } else {
                    if (this.f3867E == 2 && (i10 & 2) != 0) {
                        T.I iE = this.f3893z.E(0, 4);
                        a aVar = this.f3868F;
                        p037o.B b2 = aVar == null ? null : new p037o.B(aVar);
                        C0135m c0135m = new C0135m();
                        c0135m.f4099k = b2;
                        z.p(c0135m, iE);
                        this.f3893z.k();
                        this.f3893z.s(new t(-9223372036854775807L));
                    }
                    z4 = false;
                }
                if (!z4) {
                    return -1;
                }
            } else {
                if (i9 != 1) {
                    if (i9 == 2) {
                        int i14 = 4;
                        long position5 = pVar.getPosition();
                        if (this.f3883p == -1) {
                            int i15 = 0;
                            int i16 = -1;
                            int i17 = -1;
                            boolean z5 = true;
                            boolean z6 = true;
                            long j9 = Long.MAX_VALUE;
                            long j10 = Long.MAX_VALUE;
                            long j11 = Long.MAX_VALUE;
                            while (true) {
                                m[] mVarArr = this.f3863A;
                                if (i15 >= mVarArr.length) {
                                    break;
                                }
                                m mVar = mVarArr[i15];
                                int i18 = mVar.f3862e;
                                u uVar = mVar.f3859b;
                                if (i18 != uVar.f3936b) {
                                    long j12 = uVar.f3937c[i18];
                                    long[][] jArr = this.f3864B;
                                    int i19 = w.f4543a;
                                    long j13 = jArr[i15][i18];
                                    long j14 = j12 - position5;
                                    boolean z7 = j14 < 0 || j14 >= 262144;
                                    if ((!z7 && z6) || (z7 == z6 && j14 < j11)) {
                                        i17 = i15;
                                        z6 = z7;
                                        j11 = j14;
                                        j10 = j13;
                                    }
                                    if (j13 < j9) {
                                        i16 = i15;
                                        z5 = z7;
                                        j9 = j13;
                                    }
                                }
                                i15++;
                            }
                            if (j9 == Long.MAX_VALUE || !z5 || j10 < j9 + 10485760) {
                                i16 = i17;
                            }
                            this.f3883p = i16;
                            if (i16 == -1) {
                                return -1;
                            }
                        }
                        m mVar2 = this.f3863A[this.f3883p];
                        T.I i20 = mVar2.f3860c;
                        r rVar = mVar2.f3858a;
                        u uVar2 = mVar2.f3859b;
                        int i21 = mVar2.f3862e;
                        long j15 = uVar2.f3937c[i21] + this.f3892y;
                        int i22 = uVar2.f3938d[i21];
                        J j16 = mVar2.f3861d;
                        long j17 = (j15 - position5) + ((long) this.f3884q);
                        if (j17 < 0 || j17 >= 262144) {
                            sVar.f2383a = j15;
                            return 1;
                        }
                        int i23 = rVar.f3909h;
                        C0136n c0136n = rVar.f3908g;
                        if (i23 == 1) {
                            j17 += 8;
                            i22 -= 8;
                        }
                        pVar.q((int) j17);
                        if (!Objects.equals(c0136n.f4139n, "video/avc")) {
                            this.f3887t = true;
                        }
                        int i24 = rVar.f3912k;
                        if (i24 == 0) {
                            if ("audio/ac4".equals(c0136n.f4139n)) {
                                if (this.f3885r == 0) {
                                    AbstractC0099b.i(i22, oVar);
                                    i20.c(oVar, 7, 0);
                                    this.f3885r += 7;
                                }
                                i22 += 7;
                            } else if (j16 != null) {
                                j16.c(pVar);
                            }
                            while (true) {
                                int i25 = this.f3885r;
                                if (i25 >= i22) {
                                    break;
                                }
                                int iB = i20.b(pVar, i22 - i25, false);
                                this.f3884q += iB;
                                this.f3885r += iB;
                                this.f3886s -= iB;
                            }
                        } else {
                            p044r.o oVar4 = this.f3872d;
                            byte[] bArr4 = oVar4.f4528a;
                            bArr4[0] = 0;
                            bArr4[1] = 0;
                            bArr4[2] = 0;
                            int i26 = i24 + 1;
                            int i27 = 4 - i24;
                            while (this.f3885r < i22) {
                                int i28 = this.f3886s;
                                if (i28 == 0) {
                                    pVar.readFully(bArr4, i27, i26);
                                    this.f3884q += i26;
                                    oVar4.G(0);
                                    int iH = oVar4.h();
                                    if (iH < 1) {
                                        throw p037o.D.a(null, "Invalid NAL length");
                                    }
                                    this.f3886s = iH - 1;
                                    p044r.o oVar5 = this.f3871c;
                                    oVar5.G(0);
                                    int i29 = i14;
                                    i20.c(oVar5, i29, 0);
                                    i20.c(oVar4, 1, 0);
                                    this.f3885r += 5;
                                    i22 += i27;
                                    if (!this.f3887t && p046s.o.c(bArr4[i29])) {
                                        this.f3887t = true;
                                    }
                                } else {
                                    int iB2 = i20.b(pVar, i28, false);
                                    this.f3884q += iB2;
                                    this.f3885r += iB2;
                                    this.f3886s -= iB2;
                                }
                                i14 = 4;
                            }
                        }
                        int i30 = i22;
                        long j18 = uVar2.f3940f[i21];
                        int i31 = uVar2.f3941g[i21];
                        if (!this.f3887t) {
                            i31 |= 67108864;
                        }
                        int i32 = i31;
                        if (j16 != null) {
                            j16.b(i20, j18, i32, i30, 0, null);
                            if (i21 + 1 == uVar2.f3936b) {
                                j16.a(i20, null);
                            }
                        } else {
                            i20.d(j18, i32, i30, 0, null);
                        }
                        mVar2.f3862e++;
                        this.f3883p = -1;
                        this.f3884q = 0;
                        this.f3885r = 0;
                        this.f3886s = 0;
                        this.f3887t = (i10 & 32) == 0;
                        return 0;
                    }
                    if (i9 != 3) {
                        throw new IllegalStateException();
                    }
                    p pVar2 = this.f3876h;
                    ArrayList arrayList2 = pVar2.f3898a;
                    int i33 = pVar2.f3899b;
                    if (i33 != 0) {
                        if (i33 != 1) {
                            short s2 = 2817;
                            int i34 = 8;
                            short s3 = 2192;
                            if (i33 == 2) {
                                long length2 = pVar.getLength();
                                int i35 = pVar2.f3900c - 20;
                                p044r.o oVar6 = new p044r.o(i35);
                                pVar.readFully(oVar6.f4528a, 0, i35);
                                int i36 = 0;
                                while (i36 < i35 / 12) {
                                    oVar6.H(i12);
                                    byte[] bArr5 = oVar6.f4528a;
                                    int i37 = oVar6.f4529b;
                                    int i38 = i12;
                                    int i39 = i37 + 1;
                                    oVar6.f4529b = i39;
                                    int i40 = bArr5[i37] & 255;
                                    oVar6.f4529b = i37 + 2;
                                    short s4 = (short) (i40 | ((bArr5[i39] & 255) << 8));
                                    if (s4 != s3 && s4 != 2816 && s4 != s2) {
                                        if (s4 != 2819 && s4 != 2820) {
                                            oVar6.H(i34);
                                        }
                                        i36++;
                                        i35 = i35;
                                        i12 = i38;
                                        s3 = 2192;
                                        s2 = 2817;
                                        i34 = 8;
                                    }
                                    arrayList2.add(new o((length2 - ((long) pVar2.f3900c)) - ((long) oVar6.j()), oVar6.j()));
                                    i36++;
                                    i35 = i35;
                                    i12 = i38;
                                    s3 = 2192;
                                    s2 = 2817;
                                    i34 = 8;
                                }
                                if (arrayList2.isEmpty()) {
                                    sVar.f2383a = 0L;
                                } else {
                                    pVar2.f3899b = 3;
                                    sVar.f2383a = ((o) arrayList2.get(0)).f3894a;
                                }
                            } else {
                                if (i33 != 3) {
                                    throw new IllegalStateException();
                                }
                                long position6 = pVar.getPosition();
                                int length3 = (int) ((pVar.getLength() - pVar.getPosition()) - ((long) pVar2.f3900c));
                                p044r.o oVar7 = new p044r.o(length3);
                                pVar.readFully(oVar7.f4528a, 0, length3);
                                int i41 = 0;
                                while (i41 < arrayList2.size()) {
                                    o oVar8 = (o) arrayList2.get(i41);
                                    oVar7.G((int) (oVar8.f3894a - position6));
                                    oVar7.H(i11);
                                    int iJ = oVar7.j();
                                    Charset charset = StandardCharsets.UTF_8;
                                    String strS = oVar7.s(iJ, charset);
                                    int i42 = i11;
                                    switch (strS.hashCode()) {
                                        case -1711564334:
                                            if (strS.equals("SlowMotion_Data")) {
                                                i3 = 0;
                                            }
                                            switch (i3) {
                                                case 0:
                                                    c2 = 2192;
                                                    break;
                                                case 1:
                                                    c2 = 2819;
                                                    break;
                                                case 2:
                                                    c2 = 2816;
                                                    break;
                                                case 3:
                                                    c2 = 2820;
                                                    break;
                                                case 4:
                                                    c2 = 2817;
                                                    break;
                                                default:
                                                    throw p037o.D.a(null, "Invalid SEF name");
                                            }
                                            i4 = oVar8.f3895b - (iJ + 8);
                                            if (c2 != 2192) {
                                                arrayList = new ArrayList();
                                                listK = p.f3897e.k(oVar7.s(i4, charset));
                                                for (i5 = 0; i5 < listK.size(); i5++) {
                                                    listK2 = p.f3896d.k((CharSequence) listK.get(i5));
                                                    if (listK2.size() == 3) {
                                                        throw p037o.D.a(null, null);
                                                    }
                                                    try {
                                                        arrayList.add(new p023i0.b(1 << (Integer.parseInt((String) listK2.get(2)) - 1), Long.parseLong((String) listK2.get(0)), Long.parseLong((String) listK2.get(1))));
                                                    } catch (NumberFormatException e2) {
                                                        throw p037o.D.a(e2, null);
                                                    }
                                                }
                                                this.f3877i.add(new c(arrayList));
                                            } else if (c2 != 2816 && c2 != 2817 && c2 != 2819 && c2 != 2820) {
                                                throw new IllegalStateException();
                                            }
                                            i41++;
                                            i11 = i42;
                                            break;
                                        case -1332107749:
                                            if (strS.equals("Super_SlowMotion_Edit_Data")) {
                                                i3 = 1;
                                            }
                                            switch (i3) {
                                                case 0:
                                                    c2 = 2192;
                                                    break;
                                                case 1:
                                                    c2 = 2819;
                                                    break;
                                                case 2:
                                                    c2 = 2816;
                                                    break;
                                                case 3:
                                                    c2 = 2820;
                                                    break;
                                                case 4:
                                                    c2 = 2817;
                                                    break;
                                                default:
                                                    throw p037o.D.a(null, "Invalid SEF name");
                                            }
                                            i4 = oVar8.f3895b - (iJ + 8);
                                            if (c2 != 2192) {
                                                arrayList = new ArrayList();
                                                listK = p.f3897e.k(oVar7.s(i4, charset));
                                                while (i5 < listK.size()) {
                                                    listK2 = p.f3896d.k((CharSequence) listK.get(i5));
                                                    if (listK2.size() == 3) {
                                                        throw p037o.D.a(null, null);
                                                    }
                                                    arrayList.add(new p023i0.b(1 << (Integer.parseInt((String) listK2.get(2)) - 1), Long.parseLong((String) listK2.get(0)), Long.parseLong((String) listK2.get(1))));
                                                }
                                                this.f3877i.add(new c(arrayList));
                                            } else if (c2 != 2816) {
                                                continue;
                                            }
                                            i41++;
                                            i11 = i42;
                                            break;
                                        case -1251387154:
                                            if (strS.equals("Super_SlowMotion_Data")) {
                                                i3 = 2;
                                            }
                                            switch (i3) {
                                                case 0:
                                                    c2 = 2192;
                                                    break;
                                                case 1:
                                                    c2 = 2819;
                                                    break;
                                                case 2:
                                                    c2 = 2816;
                                                    break;
                                                case 3:
                                                    c2 = 2820;
                                                    break;
                                                case 4:
                                                    c2 = 2817;
                                                    break;
                                                default:
                                                    throw p037o.D.a(null, "Invalid SEF name");
                                            }
                                            i4 = oVar8.f3895b - (iJ + 8);
                                            if (c2 != 2192) {
                                                arrayList = new ArrayList();
                                                listK = p.f3897e.k(oVar7.s(i4, charset));
                                                while (i5 < listK.size()) {
                                                    listK2 = p.f3896d.k((CharSequence) listK.get(i5));
                                                    if (listK2.size() == 3) {
                                                        throw p037o.D.a(null, null);
                                                    }
                                                    arrayList.add(new p023i0.b(1 << (Integer.parseInt((String) listK2.get(2)) - 1), Long.parseLong((String) listK2.get(0)), Long.parseLong((String) listK2.get(1))));
                                                }
                                                this.f3877i.add(new c(arrayList));
                                            } else if (c2 != 2816) {
                                                continue;
                                            }
                                            i41++;
                                            i11 = i42;
                                            break;
                                        case -830665521:
                                            if (strS.equals("Super_SlowMotion_Deflickering_On")) {
                                                i3 = 3;
                                            }
                                            switch (i3) {
                                                case 0:
                                                    c2 = 2192;
                                                    break;
                                                case 1:
                                                    c2 = 2819;
                                                    break;
                                                case 2:
                                                    c2 = 2816;
                                                    break;
                                                case 3:
                                                    c2 = 2820;
                                                    break;
                                                case 4:
                                                    c2 = 2817;
                                                    break;
                                                default:
                                                    throw p037o.D.a(null, "Invalid SEF name");
                                            }
                                            i4 = oVar8.f3895b - (iJ + 8);
                                            if (c2 != 2192) {
                                                arrayList = new ArrayList();
                                                listK = p.f3897e.k(oVar7.s(i4, charset));
                                                while (i5 < listK.size()) {
                                                    listK2 = p.f3896d.k((CharSequence) listK.get(i5));
                                                    if (listK2.size() == 3) {
                                                        throw p037o.D.a(null, null);
                                                    }
                                                    arrayList.add(new p023i0.b(1 << (Integer.parseInt((String) listK2.get(2)) - 1), Long.parseLong((String) listK2.get(0)), Long.parseLong((String) listK2.get(1))));
                                                }
                                                this.f3877i.add(new c(arrayList));
                                            } else if (c2 != 2816) {
                                                continue;
                                            }
                                            i41++;
                                            i11 = i42;
                                            break;
                                        case 1760745220:
                                            if (strS.equals("Super_SlowMotion_BGM")) {
                                                i3 = i42;
                                            }
                                            switch (i3) {
                                                case 0:
                                                    c2 = 2192;
                                                    break;
                                                case 1:
                                                    c2 = 2819;
                                                    break;
                                                case 2:
                                                    c2 = 2816;
                                                    break;
                                                case 3:
                                                    c2 = 2820;
                                                    break;
                                                case 4:
                                                    c2 = 2817;
                                                    break;
                                                default:
                                                    throw p037o.D.a(null, "Invalid SEF name");
                                            }
                                            i4 = oVar8.f3895b - (iJ + 8);
                                            if (c2 != 2192) {
                                                arrayList = new ArrayList();
                                                listK = p.f3897e.k(oVar7.s(i4, charset));
                                                while (i5 < listK.size()) {
                                                    listK2 = p.f3896d.k((CharSequence) listK.get(i5));
                                                    if (listK2.size() == 3) {
                                                        throw p037o.D.a(null, null);
                                                    }
                                                    arrayList.add(new p023i0.b(1 << (Integer.parseInt((String) listK2.get(2)) - 1), Long.parseLong((String) listK2.get(0)), Long.parseLong((String) listK2.get(1))));
                                                }
                                                this.f3877i.add(new c(arrayList));
                                            } else if (c2 != 2816) {
                                                continue;
                                            }
                                            i41++;
                                            i11 = i42;
                                            break;
                                    }
                                    i3 = -1;
                                    switch (i3) {
                                        case 0:
                                            c2 = 2192;
                                            break;
                                        case 1:
                                            c2 = 2819;
                                            break;
                                        case 2:
                                            c2 = 2816;
                                            break;
                                        case 3:
                                            c2 = 2820;
                                            break;
                                        case 4:
                                            c2 = 2817;
                                            break;
                                        default:
                                            throw p037o.D.a(null, "Invalid SEF name");
                                    }
                                    i4 = oVar8.f3895b - (iJ + 8);
                                    if (c2 != 2192) {
                                        arrayList = new ArrayList();
                                        listK = p.f3897e.k(oVar7.s(i4, charset));
                                        while (i5 < listK.size()) {
                                            listK2 = p.f3896d.k((CharSequence) listK.get(i5));
                                            if (listK2.size() == 3) {
                                                throw p037o.D.a(null, null);
                                            }
                                            arrayList.add(new p023i0.b(1 << (Integer.parseInt((String) listK2.get(2)) - 1), Long.parseLong((String) listK2.get(0)), Long.parseLong((String) listK2.get(1))));
                                        }
                                        this.f3877i.add(new c(arrayList));
                                    } else if (c2 != 2816) {
                                        continue;
                                    }
                                    i41++;
                                    i11 = i42;
                                }
                                sVar.f2383a = 0L;
                            }
                        } else {
                            p044r.o oVar9 = new p044r.o(8);
                            pVar.readFully(oVar9.f4528a, 0, 8);
                            pVar2.f3900c = oVar9.j() + 8;
                            if (oVar9.h() != 1397048916) {
                                sVar.f2383a = 0L;
                            } else {
                                sVar.f2383a = pVar.getPosition() - ((long) (pVar2.f3900c - 12));
                                pVar2.f3899b = 2;
                            }
                        }
                        i2 = 1;
                    } else {
                        long length4 = pVar.getLength();
                        sVar.f2383a = (length4 == -1 || length4 < 8) ? 0L : length4 - 8;
                        i2 = 1;
                        pVar2.f3899b = 1;
                    }
                    if (sVar.f2383a != 0) {
                        return i2;
                    }
                    this.f3879k = 0;
                    this.f3881n = 0;
                    return i2;
                }
                long j19 = this.m - ((long) this.f3881n);
                long position7 = pVar.getPosition() + j19;
                p044r.o oVar10 = this.f3882o;
                if (oVar10 != null) {
                    pVar.readFully(oVar10.f4528a, this.f3881n, (int) j19);
                    if (this.f3880l == 1718909296) {
                        this.f3888u = true;
                        oVar10.G(8);
                        int iH2 = oVar10.h();
                        int i43 = iH2 != 1751476579 ? iH2 != 1903435808 ? 0 : 1 : 2;
                        if (i43 == 0) {
                            oVar10.H(4);
                            do {
                                if (oVar10.a() <= 0) {
                                    i43 = 0;
                                    break;
                                }
                                int iH3 = oVar10.h();
                                i43 = iH3 != 1751476579 ? iH3 != 1903435808 ? 0 : 1 : 2;
                            } while (i43 == 0);
                        }
                        this.f3867E = i43;
                    } else if (!arrayDeque.isEmpty()) {
                        ((b) arrayDeque.peek()).m.add(new p046s.c(this.f3880l, oVar10));
                    }
                } else {
                    if (!this.f3888u && this.f3880l == 1835295092) {
                        this.f3867E = 1;
                    }
                    if (j19 < 262144) {
                        pVar.q((int) j19);
                    } else {
                        sVar.f2383a = pVar.getPosition() + j19;
                        z2 = true;
                    }
                    l(position7);
                    if (this.f3889v) {
                        this.f3891x = true;
                        sVar.f2383a = this.f3890w;
                        this.f3889v = false;
                        z2 = true;
                    }
                    if (z2 || this.f3879k == 2) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                        return 1;
                    }
                }
                z2 = false;
                l(position7);
                if (this.f3889v) {
                    this.f3891x = true;
                    sVar.f2383a = this.f3890w;
                    this.f3889v = false;
                    z2 = true;
                }
                if (z2) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                if (z3) {
                    return 1;
                }
            }
        }
    }

    @Override // T.C
    public final long k() {
        return this.f3866D;
    }

    /* JADX WARN: Code duplicated, block: B:285:0x055e A[EDGE_INSN: B:285:0x055e->B:288:0x0582 BREAK  A[LOOP:9: B:244:0x04d9->B:286:0x0571]] */
    /* JADX WARN: Code duplicated, block: B:41:0x0106  */
    /* JADX WARN: Code duplicated, block: B:426:0x0867 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:432:0x0002 A[SYNTHETIC] */
    public final void l(long j2) {
        ArrayList arrayList;
        p037o.B b2;
        ArrayDeque arrayDeque;
        boolean z2;
        ArrayList arrayList2;
        p037o.B b3;
        p037o.B b4;
        p037o.B b5;
        p037o.B b6;
        p037o.B b7;
        ArrayList arrayList3;
        int i2;
        int i3;
        int i4;
        ArrayDeque arrayDeque2;
        boolean z3;
        ArrayList arrayList4;
        p037o.B b8;
        p037o.B bE;
        p037o.B b9;
        int iV;
        p037o.B b10;
        p037o.B b11;
        Object obj;
        Object objJ;
        Object obj2;
        p020h0.n nVar;
        p046s.a aVarB;
        int i5;
        p046s.a aVar;
        while (true) {
            ArrayDeque arrayDeque3 = this.f3875g;
            if (arrayDeque3.isEmpty() || ((b) arrayDeque3.peek()).f4653l != j2) {
                break;
            }
            b bVar = (b) arrayDeque3.pop();
            if (bVar.f4657k == 1836019574) {
                b bVarH = bVar.h(1835365473);
                ArrayList arrayList5 = new ArrayList();
                boolean z4 = true;
                int i6 = 4;
                int i7 = 1684108385;
                long j3 = 0;
                int i8 = this.f3870b;
                int i9 = 8;
                if (bVarH != null) {
                    byte[] bArr = f.f3795a;
                    p046s.c cVarI = bVarH.i(1751411826);
                    p046s.c cVarI2 = bVarH.i(1801812339);
                    p046s.c cVarI3 = bVarH.i(1768715124);
                    if (cVarI == null || cVarI2 == null || cVarI3 == null) {
                        b2 = null;
                    } else {
                        p044r.o oVar = cVarI.f4655l;
                        oVar.G(16);
                        if (oVar.h() != 1835299937) {
                            b2 = null;
                        } else {
                            p044r.o oVar2 = cVarI2.f4655l;
                            oVar2.G(12);
                            int iH = oVar2.h();
                            String[] strArr = new String[iH];
                            int i10 = 0;
                            while (i10 < iH) {
                                int iH2 = oVar2.h();
                                oVar2.H(i6);
                                strArr[i10] = oVar2.s(iH2 - 8, StandardCharsets.UTF_8);
                                i10++;
                                i6 = 4;
                            }
                            p044r.o oVar3 = cVarI3.f4655l;
                            oVar3.G(8);
                            ArrayList arrayList6 = new ArrayList();
                            while (oVar3.a() > i9) {
                                int i11 = oVar3.f4529b;
                                int iH3 = oVar3.h();
                                int iH4 = oVar3.h() - 1;
                                if (iH4 < 0 || iH4 >= iH) {
                                    z.k(iH4, "Skipped metadata with unknown key index: ", "BoxParsers");
                                } else {
                                    String str = strArr[iH4];
                                    int i12 = i11 + iH3;
                                    while (true) {
                                        int i13 = oVar3.f4529b;
                                        if (i13 >= i12) {
                                            aVar = null;
                                            break;
                                        }
                                        int iH5 = oVar3.h();
                                        if (oVar3.h() == i7) {
                                            int iH6 = oVar3.h();
                                            int iH7 = oVar3.h();
                                            int i14 = iH5 - 16;
                                            byte[] bArr2 = new byte[i14];
                                            oVar3.f(bArr2, 0, i14);
                                            aVar = new p046s.a(str, bArr2, iH7, iH6);
                                            break;
                                        }
                                        oVar3.G(i13 + iH5);
                                        i7 = 1684108385;
                                    }
                                    if (aVar != null) {
                                        arrayList6.add(aVar);
                                    }
                                }
                                oVar3.G(i11 + iH3);
                                i9 = 8;
                                i7 = 1684108385;
                            }
                            if (arrayList6.isEmpty()) {
                                b2 = null;
                            } else {
                                b2 = new p037o.B(arrayList6);
                            }
                        }
                    }
                    if (this.f3891x) {
                        k.h(b2);
                        p046s.a aVarB2 = q.b(b2, "editable.tracks.samples.location");
                        if (aVarB2 != null && aVarB2.f4651k[0] == 0) {
                            this.f3892y = this.f3890w + 16;
                        }
                        p046s.a aVarB3 = q.b(b2, "editable.tracks.map");
                        k.h(aVarB3);
                        ArrayList arrayListD = aVarB3.d();
                        ArrayList arrayList7 = new ArrayList(arrayListD.size());
                        for (int i15 = 0; i15 < arrayListD.size(); i15++) {
                            int iIntValue = ((Integer) arrayListD.get(i15)).intValue();
                            if (iIntValue == 0) {
                                i5 = 1;
                            } else if (iIntValue == 1) {
                                i5 = 2;
                            } else if (iIntValue != 2) {
                                i5 = iIntValue != 3 ? 0 : 4;
                            } else {
                                i5 = 3;
                            }
                            arrayList7.add(Integer.valueOf(i5));
                        }
                        arrayList = arrayList7;
                    } else {
                        if (b2 != null && (i8 & 64) != 0 && (aVarB = q.b(b2, "editable.tracks.offset")) != null) {
                            long jZ = new p044r.o(aVarB.f4651k).z();
                            if (jZ > 0) {
                                this.f3890w = jZ;
                                this.f3889v = true;
                                arrayDeque = arrayDeque3;
                            }
                            arrayDeque.clear();
                            if (!this.f3889v) {
                                this.f3879k = 2;
                            }
                        }
                        arrayList = arrayList5;
                    }
                } else {
                    arrayList = arrayList5;
                    b2 = null;
                }
                ArrayList arrayList8 = new ArrayList();
                boolean z5 = this.f3867E == 1;
                T.w wVar = new T.w();
                p046s.c cVarI4 = bVar.i(1969517665);
                if (cVarI4 != null) {
                    byte[] bArr3 = f.f3795a;
                    p044r.o oVar4 = cVarI4.f4655l;
                    int i16 = 8;
                    oVar4.G(8);
                    p037o.B b12 = new p037o.B(new A[0]);
                    while (oVar4.a() >= i16) {
                        int i17 = oVar4.f4529b;
                        int iH8 = oVar4.h();
                        int iH9 = oVar4.h();
                        if (iH9 == 1835365473) {
                            oVar4.G(i17);
                            int i18 = i17 + iH8;
                            oVar4.H(i16);
                            int i19 = oVar4.f4529b;
                            oVar4.H(4);
                            if (oVar4.h() != 1751411826) {
                                i19 += 4;
                            }
                            oVar4.G(i19);
                            while (true) {
                                int i20 = oVar4.f4529b;
                                if (i20 < i18) {
                                    int iH10 = oVar4.h();
                                    boolean z6 = z4;
                                    if (oVar4.h() == 1768715124) {
                                        oVar4.G(i20);
                                        int i21 = i20 + iH10;
                                        oVar4.H(8);
                                        ArrayList arrayList9 = new ArrayList();
                                        while (true) {
                                            int i22 = oVar4.f4529b;
                                            if (i22 >= i21) {
                                                break;
                                            }
                                            int iH11 = oVar4.h() + i22;
                                            int iH12 = oVar4.h();
                                            ArrayDeque arrayDeque4 = arrayDeque3;
                                            int i23 = (iH12 >> 24) & 255;
                                            int i24 = i21;
                                            boolean z7 = z5;
                                            ArrayList arrayList10 = arrayList8;
                                            if (i23 == 169 || i23 == 253) {
                                                obj = null;
                                                int i25 = 16777215 & iH12;
                                                if (i25 == 6516084) {
                                                    objJ = q.d(iH12, oVar4);
                                                } else if (i25 == 7233901 || i25 == 7631467) {
                                                    objJ = q.j(iH12, "TIT2", oVar4);
                                                } else if (i25 == 6516589 || i25 == 7828084) {
                                                    objJ = q.j(iH12, "TCOM", oVar4);
                                                } else if (i25 == 6578553) {
                                                    objJ = q.j(iH12, "TDRC", oVar4);
                                                } else if (i25 == 4280916) {
                                                    objJ = q.j(iH12, "TPE1", oVar4);
                                                } else if (i25 == 7630703) {
                                                    objJ = q.j(iH12, "TSSE", oVar4);
                                                } else if (i25 == 6384738) {
                                                    objJ = q.j(iH12, "TALB", oVar4);
                                                } else if (i25 == 7108978) {
                                                    objJ = q.j(iH12, "USLT", oVar4);
                                                } else if (i25 == 6776174) {
                                                    objJ = q.j(iH12, "TCON", oVar4);
                                                } else if (i25 == 6779504) {
                                                    objJ = q.j(iH12, "TIT1", oVar4);
                                                } else {
                                                    k.j("MetadataUtil", "Skipped unknown metadata entry: " + d.c(iH12));
                                                    oVar4.G(iH11);
                                                    objJ = obj;
                                                }
                                                oVar4.G(iH11);
                                            } else if (iH12 == 1735291493) {
                                                try {
                                                    String strA = p020h0.j.a(q.g(oVar4) - 1);
                                                    if (strA != null) {
                                                        obj2 = null;
                                                        nVar = new p020h0.n("TCON", null, I.n(strA));
                                                    } else {
                                                        obj2 = null;
                                                        k.w("MetadataUtil", "Failed to parse standard genre code");
                                                        nVar = null;
                                                    }
                                                    oVar4.G(iH11);
                                                    objJ = nVar;
                                                } catch (Throwable th) {
                                                    oVar4.G(iH11);
                                                    throw th;
                                                }
                                            } else {
                                                obj = null;
                                                if (iH12 == 1684632427) {
                                                    objJ = q.f(iH12, "TPOS", oVar4);
                                                } else if (iH12 == 1953655662) {
                                                    objJ = q.f(iH12, "TRCK", oVar4);
                                                } else if (iH12 == 1953329263) {
                                                    objJ = q.h(iH12, "TBPM", oVar4, z6, false);
                                                } else if (iH12 == 1668311404) {
                                                    objJ = q.h(iH12, "TCMP", oVar4, true, true);
                                                } else if (iH12 == 1668249202) {
                                                    objJ = q.e(oVar4);
                                                } else if (iH12 == 1631670868) {
                                                    objJ = q.j(iH12, "TPE2", oVar4);
                                                } else if (iH12 == 1936682605) {
                                                    objJ = q.j(iH12, "TSOT", oVar4);
                                                } else if (iH12 == 1936679276) {
                                                    objJ = q.j(iH12, "TSOA", oVar4);
                                                } else if (iH12 == 1936679282) {
                                                    objJ = q.j(iH12, "TSOP", oVar4);
                                                } else if (iH12 == 1936679265) {
                                                    objJ = q.j(iH12, "TSO2", oVar4);
                                                } else if (iH12 == 1936679791) {
                                                    objJ = q.j(iH12, "TSOC", oVar4);
                                                } else if (iH12 == 1920233063) {
                                                    objJ = q.h(iH12, "ITUNESADVISORY", oVar4, false, false);
                                                } else if (iH12 == 1885823344) {
                                                    objJ = q.h(iH12, "ITUNESGAPLESS", oVar4, false, true);
                                                } else if (iH12 == 1936683886) {
                                                    objJ = q.j(iH12, "TVSHOWSORT", oVar4);
                                                } else if (iH12 == 1953919848) {
                                                    objJ = q.j(iH12, "TVSHOW", oVar4);
                                                } else if (iH12 == 757935405) {
                                                    String strQ = null;
                                                    String strQ2 = null;
                                                    int i26 = -1;
                                                    int i27 = -1;
                                                    while (true) {
                                                        int i28 = oVar4.f4529b;
                                                        if (i28 >= iH11) {
                                                            break;
                                                        }
                                                        int iH13 = oVar4.h();
                                                        int i29 = i27;
                                                        int iH14 = oVar4.h();
                                                        oVar4.H(4);
                                                        if (iH14 == 1835360622) {
                                                            strQ2 = oVar4.q(iH13 - 12);
                                                        } else if (iH14 == 1851878757) {
                                                            strQ = oVar4.q(iH13 - 12);
                                                        } else {
                                                            if (iH14 == 1684108385) {
                                                                i27 = iH13;
                                                                i26 = i28;
                                                            } else {
                                                                i27 = i29;
                                                            }
                                                            oVar4.H(iH13 - 12);
                                                        }
                                                        i27 = i29;
                                                    }
                                                    int i30 = i27;
                                                    if (strQ2 == null || strQ == null || i26 == -1) {
                                                        objJ = null;
                                                    } else {
                                                        oVar4.G(i26);
                                                        oVar4.H(16);
                                                        objJ = new p020h0.k(strQ2, strQ, oVar4.q(i30 - 16));
                                                    }
                                                    oVar4.G(iH11);
                                                } else {
                                                    k.j("MetadataUtil", "Skipped unknown metadata entry: " + d.c(iH12));
                                                    oVar4.G(iH11);
                                                    objJ = obj;
                                                }
                                                oVar4.G(iH11);
                                            }
                                            if (objJ != null) {
                                                arrayList9.add(objJ);
                                            }
                                            arrayDeque3 = arrayDeque4;
                                            i21 = i24;
                                            z5 = z7;
                                            arrayList8 = arrayList10;
                                            z6 = true;
                                        }
                                        arrayDeque2 = arrayDeque3;
                                        z3 = z5;
                                        arrayList4 = arrayList8;
                                        b10 = null;
                                        if (!arrayList9.isEmpty()) {
                                            b11 = new p037o.B(arrayList9);
                                            break;
                                        }
                                        break;
                                    }
                                    oVar4.G(i20 + iH10);
                                    z4 = true;
                                } else {
                                    arrayDeque2 = arrayDeque3;
                                    z3 = z5;
                                    arrayList4 = arrayList8;
                                    b10 = null;
                                }
                                b11 = b10;
                                break;
                            }
                            b12 = b12.e(b11);
                            i16 = 8;
                        } else {
                            arrayDeque2 = arrayDeque3;
                            z3 = z5;
                            arrayList4 = arrayList8;
                            if (iH9 == 1936553057) {
                                oVar4.G(i17);
                                int i31 = i17 + iH8;
                                oVar4.H(12);
                                while (true) {
                                    int i32 = oVar4.f4529b;
                                    if (i32 < i31) {
                                        int iH15 = oVar4.h();
                                        if (oVar4.h() == 1935766900) {
                                            if (iH15 >= 16) {
                                                oVar4.H(4);
                                                int i33 = -1;
                                                int i34 = 0;
                                                for (int i35 = 0; i35 < 2; i35++) {
                                                    int iU = oVar4.u();
                                                    int iU2 = oVar4.u();
                                                    if (iU == 0) {
                                                        i33 = iU2;
                                                    } else if (iU == 1) {
                                                        i34 = iU2;
                                                    }
                                                }
                                                if (i33 != 12) {
                                                    if (i33 != 13) {
                                                        if (i33 != 21) {
                                                            iV = -2147483647;
                                                        } else {
                                                            i16 = 8;
                                                            if (oVar4.a() >= 8 && oVar4.f4529b + 8 <= i31) {
                                                                int iH16 = oVar4.h();
                                                                int iH17 = oVar4.h();
                                                                if (iH16 >= 12 && iH17 == 1936877170) {
                                                                    iV = oVar4.v();
                                                                }
                                                            }
                                                            iV = -2147483647;
                                                        }
                                                        if (iV == -2147483647) {
                                                            b9 = new p037o.B(new p023i0.d(iV, i34));
                                                            break;
                                                        }
                                                        break;
                                                    }
                                                    iV = 120;
                                                } else {
                                                    iV = 240;
                                                }
                                                i16 = 8;
                                                if (iV == -2147483647) {
                                                    b9 = new p037o.B(new p023i0.d(iV, i34));
                                                    break;
                                                }
                                                break;
                                            }
                                            b9 = null;
                                            i16 = 8;
                                            break;
                                        }
                                        oVar4.G(i32 + iH15);
                                    } else {
                                        i16 = 8;
                                    }
                                    b9 = null;
                                    break;
                                }
                                bE = b12.e(b9);
                            } else {
                                i16 = 8;
                                if (iH9 == -1451722374) {
                                    short sR = oVar4.r();
                                    oVar4.H(2);
                                    String strS = oVar4.s(sR, StandardCharsets.UTF_8);
                                    int iMax = Math.max(strS.lastIndexOf(43), strS.lastIndexOf(45));
                                    try {
                                        b8 = new p037o.B(new e(Float.parseFloat(strS.substring(0, iMax)), Float.parseFloat(strS.substring(iMax, strS.length() - 1))));
                                    } catch (IndexOutOfBoundsException | NumberFormatException unused) {
                                        b8 = null;
                                    }
                                    bE = b12.e(b8);
                                }
                            }
                            b12 = bE;
                        }
                        oVar4.G(i17 + iH8);
                        arrayDeque3 = arrayDeque2;
                        z5 = z3;
                        arrayList8 = arrayList4;
                        z4 = true;
                    }
                    arrayDeque = arrayDeque3;
                    z2 = z5;
                    arrayList2 = arrayList8;
                    b3 = null;
                    wVar.b(b12);
                    b4 = b12;
                } else {
                    arrayDeque = arrayDeque3;
                    z2 = z5;
                    arrayList2 = arrayList8;
                    b3 = null;
                    b4 = null;
                }
                p046s.c cVarI5 = bVar.i(1836476516);
                cVarI5.getClass();
                p037o.B b13 = new p037o.B(f.d(cVarI5.f4655l));
                ArrayList arrayListG = f.g(bVar, wVar, -9223372036854775807L, null, (i8 & 1) != 0, z2, new A0.a(21));
                if (this.f3891x) {
                    boolean z8 = arrayList.size() == arrayListG.size();
                    Locale locale = Locale.US;
                    k.f("The number of auxiliary track types from metadata (" + arrayList.size() + ") is not same as the number of editable video tracks (" + arrayListG.size() + ")", z8);
                }
                int i36 = 0;
                int i37 = 0;
                int size = -1;
                long j4 = -9223372036854775807L;
                while (i36 < arrayListG.size()) {
                    u uVar = (u) arrayListG.get(i36);
                    int i38 = uVar.f3936b;
                    int i39 = uVar.f3939e;
                    if (i38 == 0) {
                        b7 = b4;
                        b5 = b2;
                        b6 = b13;
                        arrayListG = arrayListG;
                        arrayList3 = arrayList2;
                    } else {
                        r rVar = uVar.f3935a;
                        b5 = b2;
                        p037o.B b14 = b13;
                        long j5 = rVar.f3906e;
                        C0136n c0136n = rVar.f3908g;
                        int i40 = rVar.f3903b;
                        long j6 = j5 != -9223372036854775807L ? j5 : uVar.f3942h;
                        long jMax = Math.max(j4, j6);
                        int i41 = i37 + 1;
                        m mVar = new m(rVar, uVar, this.f3893z.E(i37, i40));
                        int i42 = "audio/true-hd".equals(c0136n.f4139n) ? i39 * 16 : i39 + 30;
                        C0135m c0135mA = c0136n.a();
                        c0135mA.f4101n = i42;
                        if (i40 == 2) {
                            int i43 = c0136n.f4132f;
                            if ((i8 & 8) != 0) {
                                i43 |= size == -1 ? 1 : 2;
                            }
                            if (c0136n.f4148w == -1.0f && j6 > 0 && (i4 = uVar.f3936b) > 0) {
                                c0135mA.f4109v = i4 / (j6 / 1000000.0f);
                            }
                            if (this.f3891x) {
                                i43 |= 32768;
                                c0135mA.f4095g = ((Integer) arrayList.get(i36)).intValue();
                            }
                            c0135mA.f4094f = i43;
                        }
                        wVar = wVar;
                        if (i40 == 1 && (i2 = wVar.f2401a) != -1 && (i3 = wVar.f2402b) != -1) {
                            c0135mA.f4082E = i2;
                            c0135mA.f4083F = i3;
                        }
                        ArrayList arrayList11 = this.f3877i;
                        p037o.B b15 = arrayList11.isEmpty() ? b3 : new p037o.B(arrayList11);
                        b6 = b14;
                        p037o.B[] bArr4 = {b15, b4, b6};
                        p037o.B b16 = new p037o.B(new A[0]);
                        if (b5 != null) {
                            int i44 = 0;
                            while (true) {
                                A[] aArr = b5.f3943j;
                                b7 = b4;
                                if (i44 >= aArr.length) {
                                    break;
                                }
                                A a2 = aArr[i44];
                                if (a2 instanceof p046s.a) {
                                    p046s.a aVar2 = (p046s.a) a2;
                                    if (!aVar2.f4650j.equals("com.android.capture.fps")) {
                                        b16 = b16.d(aVar2);
                                    } else if (i40 == 2) {
                                        b16 = b16.d(aVar2);
                                    }
                                }
                                i44++;
                                b4 = b7;
                            }
                        } else {
                            b7 = b4;
                        }
                        for (int i45 = 0; i45 < 3; i45++) {
                            b16 = b16.e(bArr4[i45]);
                        }
                        if (b16.f3943j.length > 0) {
                            c0135mA.f4099k = b16;
                        }
                        z.p(c0135mA, mVar.f3860c);
                        if (i40 == 2 && size == -1) {
                            size = arrayList2.size();
                        }
                        arrayList3 = arrayList2;
                        arrayList3.add(mVar);
                        i37 = i41;
                        j4 = jMax;
                    }
                    i36++;
                    arrayList2 = arrayList3;
                    b4 = b7;
                    arrayListG = arrayListG;
                    b13 = b6;
                    b2 = b5;
                }
                this.f3865C = size;
                this.f3866D = j4;
                m[] mVarArr = (m[]) arrayList2.toArray(new m[0]);
                this.f3863A = mVarArr;
                long[][] jArr = new long[mVarArr.length][];
                int[] iArr = new int[mVarArr.length];
                long[] jArr2 = new long[mVarArr.length];
                boolean[] zArr = new boolean[mVarArr.length];
                for (int i46 = 0; i46 < mVarArr.length; i46++) {
                    jArr[i46] = new long[mVarArr[i46].f3859b.f3936b];
                    jArr2[i46] = mVarArr[i46].f3859b.f3940f[0];
                }
                int i47 = 0;
                while (i47 < mVarArr.length) {
                    long j7 = Long.MAX_VALUE;
                    int i48 = -1;
                    for (int i49 = 0; i49 < mVarArr.length; i49++) {
                        if (!zArr[i49]) {
                            long j8 = jArr2[i49];
                            if (j8 <= j7) {
                                i48 = i49;
                                j7 = j8;
                            }
                        }
                    }
                    int i50 = iArr[i48];
                    long[] jArr3 = jArr[i48];
                    jArr3[i50] = j3;
                    u uVar2 = mVarArr[i48].f3859b;
                    j3 += (long) uVar2.f3938d[i50];
                    int i51 = i50 + 1;
                    iArr[i48] = i51;
                    if (i51 < jArr3.length) {
                        jArr2[i48] = uVar2.f3940f[i51];
                    } else {
                        zArr[i48] = true;
                        i47++;
                    }
                }
                this.f3864B = jArr;
                this.f3893z.k();
                this.f3893z.s(this);
                arrayDeque.clear();
                if (!this.f3889v) {
                    this.f3879k = 2;
                }
            } else if (!arrayDeque3.isEmpty()) {
                ((b) arrayDeque3.peek()).f4654n.add(bVar);
            }
        }
        if (this.f3879k != 2) {
            this.f3879k = 0;
            this.f3881n = 0;
        }
    }

    @Override // T.o
    public final void release() {
    }
}
