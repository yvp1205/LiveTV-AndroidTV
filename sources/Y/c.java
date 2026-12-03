package Y;

import T.AbstractC0099b;
import T.C;
import T.C0109l;
import T.I;
import T.K;
import T.o;
import T.p;
import T.q;
import T.s;
import T.t;
import T.u;
import java.util.Arrays;
import p037o.B;
import p037o.D;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class c implements o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public q f2506e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public I f2507f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public B f2509h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public u f2510i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2511j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2512k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f2513l;
    public int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f2514n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f2502a = new byte[42];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p044r.o f2503b = new p044r.o(new byte[32768], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2504c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f2505d = new s();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2508g = 0;

    @Override // T.o
    public final void a(long j2, long j3) {
        if (j2 == 0) {
            this.f2508g = 0;
        } else {
            b bVar = this.f2513l;
            if (bVar != null) {
                bVar.d(j3);
            }
        }
        this.f2514n = j3 != 0 ? -1L : 0L;
        this.m = 0;
        this.f2503b.D(0);
    }

    @Override // T.o
    public final void c(q qVar) {
        this.f2506e = qVar;
        this.f2507f = qVar.E(0, 1);
        qVar.k();
    }

    @Override // T.o
    public final boolean g(p pVar) {
        AbstractC0099b.u(pVar, false);
        p044r.o oVar = new p044r.o(4);
        ((C0109l) pVar).x(oVar.f4528a, 0, 4, false);
        return oVar.w() == 1716281667;
    }

    @Override // T.o
    public final int i(p pVar, s sVar) throws D {
        u uVar;
        C tVar;
        long j2;
        long j3;
        boolean zD;
        int i2 = this.f2508g;
        boolean z2 = true;
        int i3 = 0;
        if (i2 == 0) {
            boolean z3 = !this.f2504c;
            pVar.o();
            long jZ = pVar.z();
            B bU = AbstractC0099b.u(pVar, z3);
            pVar.q((int) (pVar.z() - jZ));
            this.f2509h = bU;
            this.f2508g = 1;
            return 0;
        }
        byte[] bArr = this.f2502a;
        if (i2 == 1) {
            pVar.B(bArr, 0, bArr.length);
            pVar.o();
            this.f2508g = 2;
            return 0;
        }
        int i4 = 4;
        int i5 = 3;
        if (i2 == 2) {
            p044r.o oVar = new p044r.o(4);
            pVar.readFully(oVar.f4528a, 0, 4);
            if (oVar.w() != 1716281667) {
                throw D.a(null, "Failed to read FLAC stream marker.");
            }
            this.f2508g = 3;
            return 0;
        }
        int i6 = 7;
        int i7 = 6;
        if (i2 == 3) {
            int i8 = 0;
            u uVar2 = this.f2510i;
            boolean z4 = false;
            while (!z4) {
                pVar.o();
                byte[] bArr2 = new byte[i4];
                K k2 = new K(bArr2, i4);
                int i9 = i8;
                pVar.B(bArr2, i9, i4);
                boolean zH = k2.h();
                int i10 = k2.i(i6);
                int i11 = k2.i(24) + i4;
                if (i10 == 0) {
                    byte[] bArr3 = new byte[38];
                    pVar.readFully(bArr3, i9, 38);
                    uVar2 = new u(bArr3, i4);
                } else {
                    if (uVar2 == null) {
                        throw new IllegalArgumentException();
                    }
                    B b2 = uVar2.f2398l;
                    if (i10 == i5) {
                        p044r.o oVar2 = new p044r.o(i11);
                        pVar.readFully(oVar2.f4528a, i9, i11);
                        uVar2 = new u(uVar2.f2387a, uVar2.f2388b, uVar2.f2389c, uVar2.f2390d, uVar2.f2391e, uVar2.f2393g, uVar2.f2394h, uVar2.f2396j, AbstractC0099b.w(oVar2), uVar2.f2398l);
                    } else {
                        if (i10 == i4) {
                            p044r.o oVar3 = new p044r.o(i11);
                            pVar.readFully(oVar3.f4528a, 0, i11);
                            oVar3.H(i4);
                            B bT = AbstractC0099b.t(Arrays.asList((String[]) AbstractC0099b.x(oVar3, false, false).f1k));
                            if (b2 != null) {
                                bT = b2.e(bT);
                            }
                            uVar = new u(uVar2.f2387a, uVar2.f2388b, uVar2.f2389c, uVar2.f2390d, uVar2.f2391e, uVar2.f2393g, uVar2.f2394h, uVar2.f2396j, uVar2.f2397k, bT);
                        } else if (i10 == i7) {
                            p044r.o oVar4 = new p044r.o(i11);
                            pVar.readFully(oVar4.f4528a, 0, i11);
                            oVar4.H(4);
                            B b3 = new B(S0.I.n(p014f0.a.d(oVar4)));
                            if (b2 != null) {
                                b3 = b2.e(b3);
                            }
                            uVar = new u(uVar2.f2387a, uVar2.f2388b, uVar2.f2389c, uVar2.f2390d, uVar2.f2391e, uVar2.f2393g, uVar2.f2394h, uVar2.f2396j, uVar2.f2397k, b3);
                        } else {
                            pVar.q(i11);
                        }
                        uVar2 = uVar;
                    }
                }
                int i12 = w.f4543a;
                this.f2510i = uVar2;
                z4 = zH;
                i4 = 4;
                i5 = 3;
                i6 = 7;
                i7 = 6;
                i8 = 0;
            }
            this.f2510i.getClass();
            this.f2511j = Math.max(this.f2510i.f2389c, 6);
            I i13 = this.f2507f;
            int i14 = w.f4543a;
            i13.a(this.f2510i.c(bArr, this.f2509h));
            this.f2508g = 4;
            return 0;
        }
        long j4 = 0;
        if (i2 == 4) {
            pVar.o();
            p044r.o oVar5 = new p044r.o(2);
            pVar.B(oVar5.f4528a, 0, 2);
            int iA = oVar5.A();
            if ((iA >> 2) != 16382) {
                pVar.o();
                throw D.a(null, "First frame does not start with sync code.");
            }
            pVar.o();
            this.f2512k = iA;
            q qVar = this.f2506e;
            int i15 = w.f4543a;
            long position = pVar.getPosition();
            long length = pVar.getLength();
            this.f2510i.getClass();
            u uVar3 = this.f2510i;
            if (uVar3.f2397k != null) {
                tVar = new t(uVar3, position, 0);
                i3 = 0;
            } else if (length == -1 || uVar3.f2396j <= 0) {
                i3 = 0;
                tVar = new t(uVar3.b());
            } else {
                int i16 = this.f2512k;
                int i17 = uVar3.f2389c;
                E.w wVar = new E.w(uVar3, 4);
                a aVar = new a(uVar3, i16);
                long jB = uVar3.b();
                long j5 = uVar3.f2396j;
                int i18 = uVar3.f2390d;
                if (i18 > 0) {
                    j2 = ((((long) i18) + ((long) i17)) / 2) + 1;
                } else {
                    int i19 = uVar3.f2387a;
                    j2 = 64 + (((((i19 != uVar3.f2388b || i19 <= 0) ? 4096L : i19) * ((long) uVar3.f2393g)) * ((long) uVar3.f2394h)) / 8);
                }
                b bVar = new b(wVar, aVar, jB, j5, position, length, j2, Math.max(6, i17));
                this.f2513l = bVar;
                tVar = bVar.f2498a;
            }
            qVar.s(tVar);
            this.f2508g = 5;
            return i3;
        }
        if (i2 != 5) {
            throw new IllegalStateException();
        }
        this.f2507f.getClass();
        this.f2510i.getClass();
        b bVar2 = this.f2513l;
        if (bVar2 != null && bVar2.f2500c != null) {
            return bVar2.b(pVar, sVar);
        }
        if (this.f2514n == -1) {
            u uVar4 = this.f2510i;
            pVar.o();
            pVar.C(1);
            byte[] bArr4 = new byte[1];
            pVar.B(bArr4, 0, 1);
            boolean z5 = (bArr4[0] & 1) == 1;
            pVar.C(2);
            i6 = z5 ? 7 : 6;
            p044r.o oVar6 = new p044r.o(i6);
            byte[] bArr5 = oVar6.f4528a;
            int i20 = 0;
            while (i20 < i6) {
                int iJ = pVar.j(bArr5, i20, i6 - i20);
                if (iJ == -1) {
                    break;
                }
                i20 += iJ;
            }
            oVar6.F(i20);
            pVar.o();
            try {
                long jB2 = oVar6.B();
                if (!z5) {
                    jB2 *= (long) uVar4.f2388b;
                }
                j4 = jB2;
            } catch (NumberFormatException unused) {
                z2 = false;
            }
            if (!z2) {
                throw D.a(null, null);
            }
            this.f2514n = j4;
        } else {
            p044r.o oVar7 = this.f2503b;
            int i21 = oVar7.f4530c;
            if (i21 < 32768) {
                int i22 = pVar.read(oVar7.f4528a, i21, 32768 - i21);
                z2 = i22 == -1;
                if (!z2) {
                    oVar7.F(i21 + i22);
                } else if (oVar7.a() == 0) {
                    long j6 = this.f2514n * 1000000;
                    u uVar5 = this.f2510i;
                    int i23 = w.f4543a;
                    this.f2507f.d(j6 / ((long) uVar5.f2391e), 1, this.m, 0, null);
                    return -1;
                }
            } else {
                z2 = false;
            }
            int i24 = oVar7.f4529b;
            int i25 = this.m;
            int i26 = this.f2511j;
            if (i25 < i26) {
                oVar7.H(Math.min(i26 - i25, oVar7.a()));
            }
            this.f2510i.getClass();
            int i27 = oVar7.f4529b;
            while (true) {
                int i28 = oVar7.f4530c - 16;
                s sVar2 = this.f2505d;
                if (i27 > i28) {
                    if (z2) {
                        while (true) {
                            int i29 = oVar7.f4530c;
                            if (i27 <= i29 - this.f2511j) {
                                oVar7.G(i27);
                                try {
                                    zD = AbstractC0099b.d(oVar7, this.f2510i, this.f2512k, sVar2);
                                } catch (IndexOutOfBoundsException unused2) {
                                    zD = false;
                                }
                                if (oVar7.f4529b > oVar7.f4530c) {
                                    zD = false;
                                }
                                if (zD) {
                                    oVar7.G(i27);
                                    j3 = sVar2.f2383a;
                                    break;
                                }
                                i27++;
                            } else {
                                oVar7.G(i29);
                            }
                        }
                    } else {
                        oVar7.G(i27);
                    }
                    j3 = -1;
                    break;
                }
                oVar7.G(i27);
                if (AbstractC0099b.d(oVar7, this.f2510i, this.f2512k, sVar2)) {
                    oVar7.G(i27);
                    j3 = sVar2.f2383a;
                    break;
                }
                i27++;
            }
            int i30 = oVar7.f4529b - i24;
            oVar7.G(i24);
            this.f2507f.c(oVar7, i30, 0);
            int i31 = this.m + i30;
            this.m = i31;
            if (j3 != -1) {
                long j7 = this.f2514n * 1000000;
                u uVar6 = this.f2510i;
                int i32 = w.f4543a;
                this.f2507f.d(j7 / ((long) uVar6.f2391e), 1, i31, 0, null);
                this.m = 0;
                this.f2514n = j3;
            }
            if (oVar7.a() < 16) {
                int iA2 = oVar7.a();
                byte[] bArr6 = oVar7.f4528a;
                System.arraycopy(bArr6, oVar7.f4529b, bArr6, 0, iA2);
                oVar7.G(0);
                oVar7.F(iA2);
            }
        }
        return 0;
    }

    @Override // T.o
    public final void release() {
    }
}
