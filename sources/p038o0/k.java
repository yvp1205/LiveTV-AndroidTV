package p038o0;

import A.c;
import S0.I;
import T.A;
import T.AbstractC0099b;
import T.K;
import T.L;
import java.util.ArrayList;
import java.util.Arrays;
import p031l1.n;
import p037o.B;
import p037o.C;
import p037o.C0135m;
import p037o.C0136n;
import p037o.D;
import p044r.o;

/* JADX INFO: loaded from: classes.dex */
public final class k extends i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public j f4278n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4279o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4280p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public A f4281q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public c f4282r;

    @Override // p038o0.i
    public final void a(long j2) {
        this.f4268g = j2;
        this.f4280p = j2 != 0;
        A a2 = this.f4281q;
        this.f4279o = a2 != null ? a2.f2263f : 0;
    }

    @Override // p038o0.i
    public final long b(o oVar) {
        byte b2 = oVar.f4528a[0];
        if ((b2 & 1) == 1) {
            return -1L;
        }
        j jVar = this.f4278n;
        p044r.k.h(jVar);
        int i2 = jVar.f4274j;
        A a2 = (A) jVar.f4275k;
        int i3 = !((L[]) jVar.f4277n)[(b2 >> 1) & (255 >>> (8 - i2))].f2293a ? a2.f2263f : a2.f2264g;
        long j2 = this.f4280p ? (this.f4279o + i3) / 4 : 0;
        byte[] bArr = oVar.f4528a;
        int length = bArr.length;
        int i4 = oVar.f4530c + 4;
        if (length < i4) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i4);
            oVar.E(bArrCopyOf, bArrCopyOf.length);
        } else {
            oVar.F(i4);
        }
        byte[] bArr2 = oVar.f4528a;
        int i5 = oVar.f4530c;
        bArr2[i5 - 4] = (byte) (j2 & 255);
        bArr2[i5 - 3] = (byte) ((j2 >>> 8) & 255);
        bArr2[i5 - 2] = (byte) ((j2 >>> 16) & 255);
        bArr2[i5 - 1] = (byte) ((j2 >>> 24) & 255);
        this.f4280p = true;
        this.f4279o = i3;
        return j2;
    }

    /* JADX WARN: Code duplicated, block: B:166:0x03af A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:168:0x03b2  */
    /* JADX WARN: Type inference failed for: r1v59, types: [byte[], java.io.Serializable] */
    @Override // p038o0.i
    public final boolean c(o oVar, long j2, n nVar) throws D {
        j jVar;
        if (this.f4278n != null) {
            ((C0136n) nVar.f3665j).getClass();
            return false;
        }
        A a2 = this.f4281q;
        int i2 = 4;
        if (a2 != null) {
            c cVar = this.f4282r;
            if (cVar == null) {
                this.f4282r = AbstractC0099b.x(oVar, true, true);
            } else {
                int i3 = oVar.f4530c;
                byte[] bArr = new byte[i3];
                System.arraycopy(oVar.f4528a, 0, bArr, 0, i3);
                int i4 = a2.f2258a;
                int i5 = 5;
                AbstractC0099b.z(5, oVar, false);
                int iU = oVar.u() + 1;
                K k2 = new K(oVar.f4528a);
                int i6 = 8;
                k2.t(oVar.f4529b * 8);
                int i7 = 0;
                while (true) {
                    int i8 = 16;
                    if (i7 < iU) {
                        int i9 = i6;
                        if (k2.i(24) != 5653314) {
                            throw D.a(null, "expected code book to start with [0x56, 0x43, 0x42] at " + ((k2.f2291d * 8) + k2.f2292e));
                        }
                        int i10 = k2.i(16);
                        int i11 = k2.i(24);
                        if (k2.h()) {
                            k2.t(i5);
                            int i12 = 0;
                            while (i12 < i11) {
                                int i13 = 0;
                                for (int i14 = i11 - i12; i14 > 0; i14 >>>= 1) {
                                    i13++;
                                }
                                i12 += k2.i(i13);
                            }
                        } else {
                            boolean zH = k2.h();
                            for (int i15 = 0; i15 < i11; i15++) {
                                if (!zH) {
                                    k2.t(i5);
                                } else if (k2.h()) {
                                    k2.t(i5);
                                }
                            }
                        }
                        int i16 = k2.i(4);
                        if (i16 > 2) {
                            throw D.a(null, "lookup type greater than 2 not decodable: " + i16);
                        }
                        if (i16 == 1 || i16 == 2) {
                            k2.t(32);
                            k2.t(32);
                            int i17 = k2.i(4) + 1;
                            k2.t(1);
                            k2.t((int) ((i16 == 1 ? i10 != 0 ? (long) Math.floor(Math.pow(i11, 1.0d / ((double) i10))) : 0L : ((long) i11) * ((long) i10)) * ((long) i17)));
                        }
                        i7++;
                        i6 = i9;
                        i5 = 5;
                    } else {
                        int i18 = i6;
                        int i19 = 6;
                        int i20 = k2.i(6) + 1;
                        for (int i21 = 0; i21 < i20; i21++) {
                            if (k2.i(16) != 0) {
                                throw D.a(null, "placeholder of time domain transforms not zeroed out");
                            }
                        }
                        int i22 = 1;
                        int i23 = k2.i(6) + 1;
                        int i24 = 0;
                        while (true) {
                            int i25 = 3;
                            if (i24 >= i23) {
                                int i26 = k2.i(i19) + 1;
                                int i27 = 0;
                                while (i27 < i26) {
                                    if (k2.i(16) > 2) {
                                        throw D.a(null, "residueType greater than 2 is not decodable");
                                    }
                                    k2.t(24);
                                    k2.t(24);
                                    k2.t(24);
                                    int i28 = k2.i(i19) + 1;
                                    int i29 = 8;
                                    k2.t(8);
                                    int[] iArr = new int[i28];
                                    for (int i30 = 0; i30 < i28; i30++) {
                                        iArr[i30] = ((k2.h() ? k2.i(5) : 0) * 8) + k2.i(3);
                                    }
                                    int i31 = 0;
                                    while (i31 < i28) {
                                        int i32 = 0;
                                        while (i32 < i29) {
                                            if ((iArr[i31] & (1 << i32)) != 0) {
                                                k2.t(i29);
                                            }
                                            i32++;
                                            i29 = 8;
                                        }
                                        i31++;
                                        i29 = 8;
                                    }
                                    i27++;
                                    i19 = 6;
                                }
                                int i33 = k2.i(i19) + 1;
                                for (int i34 = 0; i34 < i33; i34++) {
                                    int i35 = k2.i(16);
                                    if (i35 != 0) {
                                        p044r.k.k("VorbisUtil", "mapping type other than 0 not supported: " + i35);
                                    } else {
                                        int i36 = k2.h() ? k2.i(4) + 1 : 1;
                                        if (k2.h()) {
                                            int i37 = k2.i(8) + 1;
                                            for (int i38 = 0; i38 < i37; i38++) {
                                                int i39 = i4 - 1;
                                                int i40 = 0;
                                                for (int i41 = i39; i41 > 0; i41 >>>= 1) {
                                                    i40++;
                                                }
                                                k2.t(i40);
                                                int i42 = 0;
                                                while (i39 > 0) {
                                                    i42++;
                                                    i39 >>>= 1;
                                                }
                                                k2.t(i42);
                                            }
                                        }
                                        if (k2.i(2) != 0) {
                                            throw D.a(null, "to reserved bits must be zero after mapping coupling steps");
                                        }
                                        if (i36 > 1) {
                                            for (int i43 = 0; i43 < i4; i43++) {
                                                k2.t(4);
                                            }
                                        }
                                        for (int i44 = 0; i44 < i36; i44++) {
                                            k2.t(8);
                                            k2.t(8);
                                            k2.t(8);
                                        }
                                    }
                                }
                                int i45 = k2.i(6);
                                int i46 = i45 + 1;
                                L[] lArr = new L[i46];
                                for (int i47 = 0; i47 < i46; i47++) {
                                    boolean zH2 = k2.h();
                                    k2.i(16);
                                    k2.i(16);
                                    k2.i(8);
                                    L l2 = new L();
                                    l2.f2293a = zH2;
                                    lArr[i47] = l2;
                                }
                                if (!k2.h()) {
                                    throw D.a(null, "framing bit after modes not set as expected");
                                }
                                int i48 = 0;
                                while (i45 > 0) {
                                    i48++;
                                    i45 >>>= 1;
                                }
                                jVar = new j(a2, cVar, bArr, lArr, i48);
                                break;
                            }
                            int i49 = k2.i(i8);
                            if (i49 == 0) {
                                int i50 = i18;
                                k2.t(i50);
                                k2.t(16);
                                k2.t(16);
                                k2.t(6);
                                k2.t(i50);
                                int i51 = k2.i(4) + 1;
                                int i52 = 0;
                                while (i52 < i51) {
                                    k2.t(i50);
                                    i52++;
                                    i50 = 8;
                                }
                            } else {
                                if (i49 != i22) {
                                    throw D.a(null, "floor type greater than 1 not decodable: " + i49);
                                }
                                int i53 = k2.i(5);
                                int[] iArr2 = new int[i53];
                                int i54 = -1;
                                for (int i55 = 0; i55 < i53; i55++) {
                                    int i56 = k2.i(i2);
                                    iArr2[i55] = i56;
                                    if (i56 > i54) {
                                        i54 = i56;
                                    }
                                }
                                int i57 = i54 + 1;
                                int[] iArr3 = new int[i57];
                                int i58 = 0;
                                while (i58 < i57) {
                                    iArr3[i58] = k2.i(i25) + 1;
                                    int i59 = k2.i(2);
                                    int i60 = i18;
                                    if (i59 > 0) {
                                        k2.t(i60);
                                    }
                                    int[] iArr4 = iArr3;
                                    int i61 = 0;
                                    for (int i62 = 1; i61 < (i62 << i59); i62 = 1) {
                                        k2.t(i60);
                                        i61++;
                                        i60 = 8;
                                    }
                                    i58++;
                                    iArr3 = iArr4;
                                    i18 = 8;
                                    i25 = 3;
                                }
                                int[] iArr5 = iArr3;
                                k2.t(2);
                                int i63 = k2.i(4);
                                int i64 = 0;
                                int i65 = 0;
                                for (int i66 = 0; i66 < i53; i66++) {
                                    i64 += iArr5[iArr2[i66]];
                                    while (i65 < i64) {
                                        k2.t(i63);
                                        i65++;
                                    }
                                }
                            }
                            i24++;
                            i18 = 8;
                            i19 = 6;
                            i2 = 4;
                            i8 = 16;
                            i22 = 1;
                        }
                    }
                }
            }
            this.f4278n = jVar;
            if (jVar == null) {
                return true;
            }
            A a3 = (A) jVar.f4275k;
            ArrayList arrayList = new ArrayList();
            arrayList.add((byte[]) a3.f2261d);
            arrayList.add((byte[]) jVar.m);
            B bT = AbstractC0099b.t(I.k((String[]) ((c) jVar.f4276l).f1k));
            C0135m c0135m = new C0135m();
            c0135m.m = C.m("audio/vorbis");
            c0135m.f4096h = a3.f2262e;
            c0135m.f4097i = a3.f2260c;
            c0135m.f4079B = a3.f2258a;
            c0135m.f4080C = a3.f2259b;
            c0135m.f4103p = arrayList;
            c0135m.f4099k = bT;
            nVar.f3665j = new C0136n(c0135m);
            return true;
        }
        AbstractC0099b.z(1, oVar, false);
        oVar.m();
        int iU2 = oVar.u();
        int iM = oVar.m();
        int iJ = oVar.j();
        if (iJ <= 0) {
            iJ = -1;
        }
        int iJ2 = oVar.j();
        int i67 = iJ2 > 0 ? iJ2 : -1;
        oVar.j();
        int iU3 = oVar.u();
        int iPow = (int) Math.pow(2.0d, iU3 & 15);
        int iPow2 = (int) Math.pow(2.0d, (iU3 & 240) >> 4);
        oVar.u();
        ?? CopyOf = Arrays.copyOf(oVar.f4528a, oVar.f4530c);
        A a4 = new A();
        a4.f2258a = iU2;
        a4.f2259b = iM;
        a4.f2260c = iJ;
        a4.f2262e = i67;
        a4.f2263f = iPow;
        a4.f2264g = iPow2;
        a4.f2261d = CopyOf;
        this.f4281q = a4;
        jVar = null;
        this.f4278n = jVar;
        if (jVar == null) {
            return true;
        }
        A a5 = (A) jVar.f4275k;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add((byte[]) a5.f2261d);
        arrayList2.add((byte[]) jVar.m);
        B bT2 = AbstractC0099b.t(I.k((String[]) ((c) jVar.f4276l).f1k));
        C0135m c0135m2 = new C0135m();
        c0135m2.m = C.m("audio/vorbis");
        c0135m2.f4096h = a5.f2262e;
        c0135m2.f4097i = a5.f2260c;
        c0135m2.f4079B = a5.f2258a;
        c0135m2.f4080C = a5.f2259b;
        c0135m2.f4103p = arrayList2;
        c0135m2.f4099k = bT2;
        nVar.f3665j = new C0136n(c0135m2);
        return true;
    }

    @Override // p038o0.i
    public final void d(boolean z2) {
        super.d(z2);
        if (z2) {
            this.f4278n = null;
            this.f4281q = null;
            this.f4282r = null;
        }
        this.f4279o = 0;
        this.f4280p = false;
    }
}
