package p030l0;

import B.z;
import C.p;
import E.B;
import P1.x;
import T.AbstractC0099b;
import T.C;
import T.C0098a;
import T.C0102e;
import T.C0108k;
import T.C0109l;
import T.H;
import T.I;
import T.J;
import T.K;
import T.o;
import T.q;
import T.s;
import T.t;
import android.util.Pair;
import android.util.SparseArray;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import p012e1.b;
import p037o.AbstractC0127e;
import p037o.C0128f;
import p037o.C0132j;
import p037o.C0133k;
import p037o.C0135m;
import p037o.C0136n;
import p037o.D;
import p042q0.j;
import p044r.k;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class d implements o {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final byte[] f3589e0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final byte[] f3590f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final byte[] f3591g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final byte[] f3592h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final UUID f3593i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final Map f3594j0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f3595A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f3596B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public long f3597C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public long f3598D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public B f3599E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public B f3600F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f3601G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f3602H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f3603I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public long f3604J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public long f3605K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f3606L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f3607M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public int[] f3608N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f3609O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f3610P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f3611Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public int f3612R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public boolean f3613S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public long f3614T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f3615U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f3616V;
    public int W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f3617X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f3618Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f3619Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f3620a;
    public int a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f3621b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public byte f3622b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseArray f3623c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f3624c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3625d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public q f3626d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f3628f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p044r.o f3629g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p044r.o f3630h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p044r.o f3631i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p044r.o f3632j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p044r.o f3633k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p044r.o f3634l;
    public final p044r.o m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p044r.o f3635n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p044r.o f3636o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p044r.o f3637p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ByteBuffer f3638q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f3639r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f3640s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f3641t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f3642u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f3643v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public c f3644w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f3645x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f3646y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f3647z;

    static {
        int i2 = w.f4543a;
        f3590f0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        f3591g0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        f3592h0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        f3593i0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap map = new HashMap();
        z.l(0, map, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        z.l(180, map, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        f3594j0 = Collections.unmodifiableMap(map);
    }

    public d(j jVar, int i2) {
        b bVar = new b();
        this.f3640s = -1L;
        this.f3641t = -9223372036854775807L;
        this.f3642u = -9223372036854775807L;
        this.f3643v = -9223372036854775807L;
        this.f3596B = -1L;
        this.f3597C = -1L;
        this.f3598D = -9223372036854775807L;
        this.f3620a = bVar;
        bVar.f3535d = new b(this, 19);
        this.f3628f = jVar;
        this.f3625d = (i2 & 1) == 0;
        this.f3627e = (i2 & 2) == 0;
        this.f3621b = new e();
        this.f3623c = new SparseArray();
        this.f3631i = new p044r.o(4);
        this.f3632j = new p044r.o(ByteBuffer.allocate(4).putInt(-1).array());
        this.f3633k = new p044r.o(4);
        this.f3629g = new p044r.o(p046s.o.f4711a);
        this.f3630h = new p044r.o(4);
        this.f3634l = new p044r.o();
        this.m = new p044r.o();
        this.f3635n = new p044r.o(8);
        this.f3636o = new p044r.o();
        this.f3637p = new p044r.o();
        this.f3608N = new int[1];
    }

    public static byte[] h(long j2, long j3, String str) {
        k.c(j2 != -9223372036854775807L);
        int i2 = (int) (j2 / 3600000000L);
        long j4 = j2 - (((long) i2) * 3600000000L);
        int i3 = (int) (j4 / 60000000);
        long j5 = j4 - (((long) i3) * 60000000);
        int i4 = (int) (j5 / 1000000);
        String str2 = String.format(Locale.US, str, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf((int) ((j5 - (((long) i4) * 1000000)) / j3)));
        int i5 = w.f4543a;
        return str2.getBytes(StandardCharsets.UTF_8);
    }

    @Override // T.o
    public final void a(long j2, long j3) {
        this.f3598D = -9223372036854775807L;
        this.f3603I = 0;
        b bVar = this.f3620a;
        bVar.f3536e = 0;
        bVar.f3533b.clear();
        e eVar = bVar.f3534c;
        eVar.f3650b = 0;
        eVar.f3651c = 0;
        e eVar2 = this.f3621b;
        eVar2.f3650b = 0;
        eVar2.f3651c = 0;
        k();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.f3623c;
            if (i2 >= sparseArray.size()) {
                return;
            }
            J j4 = ((c) sparseArray.valueAt(i2)).f3559U;
            if (j4 != null) {
                j4.f2282b = false;
                j4.f2283c = 0;
            }
            i2++;
        }
    }

    public final void b(int i2) {
        if (this.f3599E == null || this.f3600F == null) {
            throw D.a(null, "Element " + i2 + " must be in a Cues");
        }
    }

    @Override // T.o
    public final void c(q qVar) {
        if (this.f3627e) {
            qVar = new p(qVar, this.f3628f);
        }
        this.f3626d0 = qVar;
    }

    public final void d(int i2) {
        if (this.f3644w != null) {
            return;
        }
        throw D.a(null, "Element " + i2 + " must be in a TrackEntry");
    }

    public final void f(c cVar, long j2, int i2, int i3, int i4) {
        byte[] bArrH;
        int i5;
        int i6;
        J j3 = cVar.f3559U;
        if (j3 != null) {
            j3.b(cVar.f3562Y, j2, i2, i3, i4, cVar.f3573j);
        } else {
            if ("S_TEXT/UTF8".equals(cVar.f3565b) || "S_TEXT/ASS".equals(cVar.f3565b) || "S_TEXT/WEBVTT".equals(cVar.f3565b)) {
                if (this.f3607M > 1) {
                    k.w("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j4 = this.f3605K;
                    if (j4 == -9223372036854775807L) {
                        k.w("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = cVar.f3565b;
                        p044r.o oVar = this.m;
                        byte[] bArr = oVar.f4528a;
                        str.getClass();
                        switch (str) {
                            case "S_TEXT/ASS":
                                bArrH = h(j4, 10000L, "%01d:%02d:%02d:%02d");
                                i5 = 21;
                                break;
                            case "S_TEXT/WEBVTT":
                                bArrH = h(j4, 1000L, "%02d:%02d:%02d.%03d");
                                i5 = 25;
                                break;
                            case "S_TEXT/UTF8":
                                bArrH = h(j4, 1000L, "%02d:%02d:%02d,%03d");
                                i5 = 19;
                                break;
                            default:
                                throw new IllegalArgumentException();
                        }
                        System.arraycopy(bArrH, 0, bArr, i5, bArrH.length);
                        for (int i7 = oVar.f4529b; i7 < oVar.f4530c; i7++) {
                            if (oVar.f4528a[i7] == 0) {
                                oVar.F(i7);
                                cVar.f3562Y.c(oVar, oVar.f4530c, 0);
                                i6 = i3 + oVar.f4530c;
                            }
                        }
                        cVar.f3562Y.c(oVar, oVar.f4530c, 0);
                        i6 = i3 + oVar.f4530c;
                    }
                }
                i6 = i3;
            } else {
                i6 = i3;
            }
            if ((i2 & 268435456) != 0) {
                int i8 = this.f3607M;
                p044r.o oVar2 = this.f3637p;
                if (i8 > 1) {
                    oVar2.D(0);
                } else {
                    int i9 = oVar2.f4530c;
                    cVar.f3562Y.c(oVar2, i9, 2);
                    i6 += i9;
                }
            }
            cVar.f3562Y.d(j2, i2, i6, i4, cVar.f3573j);
        }
        this.f3602H = true;
    }

    @Override // T.o
    public final boolean g(T.p pVar) throws EOFException, InterruptedIOException {
        B b2 = new B(4, false);
        p044r.o oVar = (p044r.o) b2.f477k;
        C0109l c0109l = (C0109l) pVar;
        long j2 = c0109l.f2371l;
        long j3 = 1024;
        if (j2 != -1 && j2 <= 1024) {
            j3 = j2;
        }
        int i2 = (int) j3;
        c0109l.x(oVar.f4528a, 0, 4, false);
        b2.f476j = 4;
        for (long jW = oVar.w(); jW != 440786851; jW = ((jW << 8) & (-256)) | ((long) (oVar.f4528a[0] & 255))) {
            int i3 = b2.f476j + 1;
            b2.f476j = i3;
            if (i3 == i2) {
                return false;
            }
            c0109l.x(oVar.f4528a, 0, 1, false);
        }
        long jI = b2.i(c0109l);
        long j4 = b2.f476j;
        if (jI != Long.MIN_VALUE && (j2 == -1 || j4 + jI < j2)) {
            while (true) {
                long j5 = b2.f476j;
                long j6 = j4 + jI;
                if (j5 < j6) {
                    if (b2.i(c0109l) == Long.MIN_VALUE) {
                        break;
                    }
                    long jI2 = b2.i(c0109l);
                    if (jI2 < 0 || jI2 > 2147483647L) {
                        break;
                    }
                    if (jI2 != 0) {
                        int i4 = (int) jI2;
                        c0109l.a(i4, false);
                        b2.f476j += i4;
                    }
                } else if (j5 == j6) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:235:0x0392  */
    /* JADX WARN: Code duplicated, block: B:523:0x08eb  */
    /* JADX WARN: Code duplicated, block: B:528:0x0902  */
    /* JADX WARN: Code duplicated, block: B:529:0x0904  */
    /* JADX WARN: Code duplicated, block: B:532:0x0915  */
    /* JADX WARN: Code duplicated, block: B:533:0x0922  */
    /* JADX WARN: Code duplicated, block: B:535:0x0928  */
    /* JADX WARN: Code duplicated, block: B:537:0x092c  */
    /* JADX WARN: Code duplicated, block: B:539:0x0931  */
    /* JADX WARN: Code duplicated, block: B:542:0x0939  */
    /* JADX WARN: Code duplicated, block: B:544:0x093e  */
    /* JADX WARN: Code duplicated, block: B:547:0x0943  */
    /* JADX WARN: Code duplicated, block: B:550:0x0951  */
    /* JADX WARN: Code duplicated, block: B:553:0x0957  */
    /* JADX WARN: Code duplicated, block: B:555:0x095d  */
    /* JADX WARN: Code duplicated, block: B:575:0x0a13  */
    /* JADX WARN: Code duplicated, block: B:577:0x0a2f  */
    /* JADX WARN: Code duplicated, block: B:580:0x0a34  */
    /* JADX WARN: Code duplicated, block: B:583:0x0a49  */
    /* JADX WARN: Code duplicated, block: B:586:0x0a4f  */
    /* JADX WARN: Code duplicated, block: B:605:0x0a9c  */
    /* JADX WARN: Code duplicated, block: B:607:0x0ab6  */
    /* JADX WARN: Code duplicated, block: B:609:0x0abc  */
    /* JADX WARN: Code duplicated, block: B:625:0x0ae8  */
    /* JADX WARN: Code duplicated, block: B:97:0x01db  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v39, types: [java.lang.Object, l0.c] */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v44, types: [java.lang.RuntimeException] */
    @Override // T.o
    public final int i(T.p pVar, s sVar) throws D {
        T.p pVar2;
        boolean z2;
        int i2;
        boolean z3;
        String str;
        long j2;
        int i3;
        int iA;
        d dVar;
        boolean z4;
        byte b2;
        List listSingletonList;
        int iY;
        int i4;
        int i5;
        List list;
        int i6;
        RuntimeException runtimeException;
        Pair pair;
        String str2;
        List list2;
        List listN;
        String str3;
        List list3;
        List list4;
        List list5;
        int i7;
        C0135m c0135m;
        boolean zI;
        int i8;
        int i9;
        int i10;
        float f2;
        C0128f c0128f;
        String str4;
        int iIntValue;
        int i11;
        byte[] bArr;
        int i12;
        int i13;
        int i14;
        String str5;
        d dVar2;
        x xVarC;
        List list6;
        ArrayList arrayList;
        C tVar;
        int i15;
        long[] jArrCopyOf;
        d dVar3 = this;
        dVar3.f3602H = false;
        boolean z5 = true;
        while (true) {
            int i16 = -1;
            if (z5 && !dVar3.f3602H) {
                b bVar = dVar3.f3620a;
                e eVar = bVar.f3534c;
                ArrayDeque arrayDeque = bVar.f3533b;
                k.h(bVar.f3535d);
                while (true) {
                    a aVar = (a) arrayDeque.peek();
                    if (aVar == null || pVar.getPosition() < aVar.f3531b) {
                        int i17 = 0;
                        if (bVar.f3536e == 0) {
                            pVar2 = pVar;
                            int i18 = 4;
                            long jB = eVar.b(pVar2, true, false, 4);
                            if (jB == -2) {
                                byte[] bArr2 = bVar.f3532a;
                                pVar2.o();
                                while (true) {
                                    pVar2.B(bArr2, i17, i18);
                                    byte b3 = bArr2[i17];
                                    int i19 = 0;
                                    while (true) {
                                        if (i19 >= 8) {
                                            i3 = -1;
                                        } else if ((e.f3648d[i19] & ((long) b3)) != 0) {
                                            i3 = i19 + 1;
                                        } else {
                                            i19++;
                                        }
                                    }
                                    if (i3 != -1 && i3 <= 4) {
                                        iA = (int) e.a(i3, false, bArr2);
                                        Object obj = bVar.f3535d.f2888k;
                                        if (iA == 357149030 || iA == 524531317 || iA == 475249515 || iA == 374648427) {
                                        }
                                    }
                                    pVar2.q(1);
                                    i17 = 0;
                                    i18 = 4;
                                }
                                pVar2.q(i3);
                                j2 = iA;
                            } else {
                                j2 = jB;
                            }
                            z2 = true;
                            if (j2 == -1) {
                                z5 = false;
                                z3 = false;
                            } else {
                                bVar.f3537f = (int) j2;
                                bVar.f3536e = 1;
                            }
                        } else {
                            pVar2 = pVar;
                            z2 = true;
                        }
                        if (bVar.f3536e == z2) {
                            bVar.f3538g = eVar.b(pVar2, false, z2, 8);
                            bVar.f3536e = 2;
                        }
                        b bVar2 = bVar.f3535d;
                        int i20 = bVar.f3537f;
                        Object obj2 = bVar2.f2888k;
                        switch (i20) {
                            case 131:
                            case 136:
                            case 155:
                            case 159:
                            case 176:
                            case 179:
                            case 186:
                            case 215:
                            case 231:
                            case 238:
                            case 241:
                            case 251:
                            case 16871:
                            case 16980:
                            case 17029:
                            case 17143:
                            case 18401:
                            case 18408:
                            case 20529:
                            case 20530:
                            case 21420:
                            case 21432:
                            case 21680:
                            case 21682:
                            case 21690:
                            case 21930:
                            case 21938:
                            case 21945:
                            case 21946:
                            case 21947:
                            case 21948:
                            case 21949:
                            case 21998:
                            case 22186:
                            case 22203:
                            case 25188:
                            case 30114:
                            case 30321:
                            case 2352003:
                            case 2807729:
                                i2 = 2;
                                break;
                            case 134:
                            case 17026:
                            case 21358:
                            case 2274716:
                                i2 = 3;
                                break;
                            case 160:
                            case 166:
                            case 174:
                            case 183:
                            case 187:
                            case 224:
                            case 225:
                            case 16868:
                            case 18407:
                            case 19899:
                            case 20532:
                            case 20533:
                            case 21936:
                            case 21968:
                            case 25152:
                            case 28032:
                            case 30113:
                            case 30320:
                            case 290298740:
                            case 357149030:
                            case 374648427:
                            case 408125543:
                            case 440786851:
                            case 475249515:
                            case 524531317:
                                i2 = 1;
                                break;
                            case 161:
                            case 163:
                            case 165:
                            case 16877:
                            case 16981:
                            case 18402:
                            case 21419:
                            case 25506:
                            case 30322:
                                i2 = 4;
                                break;
                            case 181:
                            case 17545:
                            case 21969:
                            case 21970:
                            case 21971:
                            case 21972:
                            case 21973:
                            case 21974:
                            case 21975:
                            case 21976:
                            case 21977:
                            case 21978:
                            case 30323:
                            case 30324:
                            case 30325:
                                i2 = 5;
                                break;
                            default:
                                i2 = 0;
                                break;
                        }
                        if (i2 == 0) {
                            pVar2.q((int) bVar.f3538g);
                            bVar.f3536e = 0;
                            i16 = -1;
                        } else if (i2 == 1) {
                            long position = pVar2.getPosition();
                            arrayDeque.push(new a(bVar.f3538g + position, bVar.f3537f));
                            b bVar3 = bVar.f3535d;
                            int i21 = bVar.f3537f;
                            long j3 = bVar.f3538g;
                            d dVar4 = (d) bVar3.f2888k;
                            k.h(dVar4.f3626d0);
                            if (i21 != 160) {
                                if (i21 == 174) {
                                    c cVar = new c();
                                    cVar.m = -1;
                                    cVar.f3576n = -1;
                                    cVar.f3577o = -1;
                                    cVar.f3578p = -1;
                                    cVar.f3579q = -1;
                                    cVar.f3580r = 0;
                                    cVar.f3581s = -1;
                                    cVar.f3582t = 0.0f;
                                    cVar.f3583u = 0.0f;
                                    cVar.f3584v = 0.0f;
                                    cVar.f3585w = null;
                                    cVar.f3586x = -1;
                                    cVar.f3587y = false;
                                    cVar.f3588z = -1;
                                    cVar.f3539A = -1;
                                    cVar.f3540B = -1;
                                    cVar.f3541C = 1000;
                                    cVar.f3542D = 200;
                                    cVar.f3543E = -1.0f;
                                    cVar.f3544F = -1.0f;
                                    cVar.f3545G = -1.0f;
                                    cVar.f3546H = -1.0f;
                                    cVar.f3547I = -1.0f;
                                    cVar.f3548J = -1.0f;
                                    cVar.f3549K = -1.0f;
                                    cVar.f3550L = -1.0f;
                                    cVar.f3551M = -1.0f;
                                    cVar.f3552N = -1.0f;
                                    cVar.f3554P = 1;
                                    cVar.f3555Q = -1;
                                    cVar.f3556R = 8000;
                                    cVar.f3557S = 0L;
                                    cVar.f3558T = 0L;
                                    cVar.W = true;
                                    cVar.f3561X = "eng";
                                    dVar4.f3644w = cVar;
                                } else if (i21 == 187) {
                                    z3 = false;
                                    dVar4.f3601G = false;
                                } else if (i21 == 19899) {
                                    dVar4.f3646y = -1;
                                    dVar4.f3647z = -1L;
                                } else if (i21 == 20533) {
                                    dVar4.d(i21);
                                    dVar4.f3644w.f3571h = true;
                                } else if (i21 == 21968) {
                                    dVar4.d(i21);
                                    dVar4.f3644w.f3587y = true;
                                } else if (i21 == 408125543) {
                                    long j4 = dVar4.f3640s;
                                    if (j4 != -1 && j4 != position) {
                                        throw D.a(null, "Multiple Segment elements not supported");
                                    }
                                    dVar4.f3640s = position;
                                    dVar4.f3639r = j3;
                                } else if (i21 == 475249515) {
                                    dVar4.f3599E = new B(5, false);
                                    dVar4.f3600F = new B(5, false);
                                } else if (i21 == 524531317 && !dVar4.f3645x) {
                                    if (!dVar4.f3625d || dVar4.f3596B == -1) {
                                        dVar4.f3626d0.s(new t(dVar4.f3643v));
                                        dVar4.f3645x = true;
                                    } else {
                                        dVar4.f3595A = true;
                                    }
                                }
                                z3 = false;
                            } else {
                                z3 = false;
                                dVar4.f3613S = false;
                                dVar4.f3614T = 0L;
                            }
                            bVar.f3536e = z3 ? 1 : 0;
                        } else if (i2 == 2) {
                            long j5 = bVar.f3538g;
                            if (j5 > 8) {
                                throw D.a(null, "Invalid integer size: " + bVar.f3538g);
                            }
                            bVar2.m(bVar.a(pVar2, (int) j5), i20);
                            z3 = false;
                            bVar.f3536e = 0;
                        } else if (i2 == 3) {
                            long j6 = bVar.f3538g;
                            if (j6 > 2147483647L) {
                                throw D.a(null, "String element size: " + bVar.f3538g);
                            }
                            int i22 = (int) j6;
                            if (i22 == 0) {
                                str = "";
                            } else {
                                byte[] bArr3 = new byte[i22];
                                pVar2.readFully(bArr3, 0, i22);
                                while (i22 > 0 && bArr3[i22 - 1] == 0) {
                                    i22--;
                                }
                                str = new String(bArr3, 0, i22);
                            }
                            d dVar5 = (d) bVar2.f2888k;
                            if (i20 == 134) {
                                dVar5.d(i20);
                                dVar5.f3644w.f3565b = str;
                            } else if (i20 != 17026) {
                                if (i20 == 21358) {
                                    dVar5.d(i20);
                                    dVar5.f3644w.f3564a = str;
                                } else if (i20 == 2274716) {
                                    dVar5.d(i20);
                                    dVar5.f3644w.f3561X = str;
                                }
                            } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                                throw D.a(null, "DocType " + str + " not supported");
                            }
                            z3 = false;
                            bVar.f3536e = 0;
                        } else if (i2 == 4) {
                            bVar2.i(i20, (int) bVar.f3538g, pVar2);
                            z3 = false;
                            bVar.f3536e = 0;
                        } else {
                            if (i2 != 5) {
                                throw D.a(null, "Invalid element type " + i2);
                            }
                            long j7 = bVar.f3538g;
                            if (j7 != 4 && j7 != 8) {
                                throw D.a(null, "Invalid float size: " + bVar.f3538g);
                            }
                            int i23 = (int) j7;
                            long jA = bVar.a(pVar2, i23);
                            double dIntBitsToFloat = i23 == 4 ? Float.intBitsToFloat((int) jA) : Double.longBitsToDouble(jA);
                            d dVar6 = (d) bVar2.f2888k;
                            if (i20 == 181) {
                                dVar6.d(i20);
                                dVar6.f3644w.f3556R = (int) dIntBitsToFloat;
                            } else if (i20 != 17545) {
                                switch (i20) {
                                    case 21969:
                                        dVar6.d(i20);
                                        dVar6.f3644w.f3543E = (float) dIntBitsToFloat;
                                        break;
                                    case 21970:
                                        dVar6.d(i20);
                                        dVar6.f3644w.f3544F = (float) dIntBitsToFloat;
                                        break;
                                    case 21971:
                                        dVar6.d(i20);
                                        dVar6.f3644w.f3545G = (float) dIntBitsToFloat;
                                        break;
                                    case 21972:
                                        dVar6.d(i20);
                                        dVar6.f3644w.f3546H = (float) dIntBitsToFloat;
                                        break;
                                    case 21973:
                                        dVar6.d(i20);
                                        dVar6.f3644w.f3547I = (float) dIntBitsToFloat;
                                        break;
                                    case 21974:
                                        dVar6.d(i20);
                                        dVar6.f3644w.f3548J = (float) dIntBitsToFloat;
                                        break;
                                    case 21975:
                                        dVar6.d(i20);
                                        dVar6.f3644w.f3549K = (float) dIntBitsToFloat;
                                        break;
                                    case 21976:
                                        dVar6.d(i20);
                                        dVar6.f3644w.f3550L = (float) dIntBitsToFloat;
                                        break;
                                    case 21977:
                                        dVar6.d(i20);
                                        dVar6.f3644w.f3551M = (float) dIntBitsToFloat;
                                        break;
                                    case 21978:
                                        dVar6.d(i20);
                                        dVar6.f3644w.f3552N = (float) dIntBitsToFloat;
                                        break;
                                    default:
                                        switch (i20) {
                                            case 30323:
                                                dVar6.d(i20);
                                                dVar6.f3644w.f3582t = (float) dIntBitsToFloat;
                                                break;
                                            case 30324:
                                                dVar6.d(i20);
                                                dVar6.f3644w.f3583u = (float) dIntBitsToFloat;
                                                break;
                                            case 30325:
                                                dVar6.d(i20);
                                                dVar6.f3644w.f3584v = (float) dIntBitsToFloat;
                                                break;
                                        }
                                        break;
                                }
                            } else {
                                dVar6.f3642u = (long) dIntBitsToFloat;
                            }
                            z3 = false;
                            bVar.f3536e = 0;
                        }
                    } else {
                        b bVar4 = bVar.f3535d;
                        int i24 = ((a) arrayDeque.pop()).f3530a;
                        d dVar7 = (d) bVar4.f2888k;
                        SparseArray sparseArray = dVar7.f3623c;
                        k.h(dVar7.f3626d0);
                        if (i24 == 160) {
                            if (dVar7.f3603I == 2) {
                                c cVar2 = (c) sparseArray.get(dVar7.f3609O);
                                cVar2.f3562Y.getClass();
                                if (dVar7.f3614T > 0 && "A_OPUS".equals(cVar2.f3565b)) {
                                    p044r.o oVar = dVar7.f3637p;
                                    byte[] bArrArray = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(dVar7.f3614T).array();
                                    oVar.getClass();
                                    oVar.E(bArrArray, bArrArray.length);
                                }
                                int i25 = 0;
                                for (int i26 = 0; i26 < dVar7.f3607M; i26++) {
                                    i25 += dVar7.f3608N[i26];
                                }
                                int i27 = 0;
                                while (i27 < dVar7.f3607M) {
                                    long j8 = dVar7.f3604J + ((long) ((cVar2.f3568e * i27) / 1000));
                                    int i28 = dVar7.f3611Q;
                                    if (i27 == 0 && !dVar7.f3613S) {
                                        i28 |= 1;
                                    }
                                    int i29 = dVar7.f3608N[i27];
                                    int i30 = i25 - i29;
                                    dVar7.f(cVar2, j8, i28, i29, i30);
                                    i27++;
                                    i25 = i30;
                                }
                                z4 = false;
                                dVar7.f3603I = 0;
                            }
                            pVar2 = pVar;
                            z3 = z4;
                        } else if (i24 == 174) {
                            ?? r3 = dVar7.f3644w;
                            k.h(r3);
                            String str6 = r3.f3565b;
                            if (str6 == null) {
                                throw D.a(null, "CodecId is missing in TrackEntry element");
                            }
                            switch (str6) {
                                case "V_MPEG4/ISO/AP":
                                case "V_MPEG4/ISO/SP":
                                case "A_MS/ACM":
                                case "A_TRUEHD":
                                case "A_VORBIS":
                                case "A_MPEG/L2":
                                case "A_MPEG/L3":
                                case "V_MS/VFW/FOURCC":
                                case "S_DVBSUB":
                                case "V_MPEG4/ISO/ASP":
                                case "V_MPEG4/ISO/AVC":
                                case "S_VOBSUB":
                                case "A_DTS/LOSSLESS":
                                case "A_AAC":
                                case "A_AC3":
                                case "A_DTS":
                                case "V_AV1":
                                case "V_VP8":
                                case "V_VP9":
                                case "S_HDMV/PGS":
                                case "V_THEORA":
                                case "A_DTS/EXPRESS":
                                case "A_PCM/FLOAT/IEEE":
                                case "A_PCM/INT/BIG":
                                case "A_PCM/INT/LIT":
                                case "S_TEXT/ASS":
                                case "V_MPEGH/ISO/HEVC":
                                case "S_TEXT/WEBVTT":
                                case "S_TEXT/UTF8":
                                case "V_MPEG2":
                                case "A_EAC3":
                                case "A_FLAC":
                                case "A_OPUS":
                                    q qVar = dVar7.f3626d0;
                                    int i31 = r3.f3566c;
                                    switch (str6) {
                                        case "V_MPEG4/ISO/AP":
                                            b2 = 0;
                                            break;
                                        case "V_MPEG4/ISO/SP":
                                            b2 = 1;
                                            break;
                                        case "A_MS/ACM":
                                            b2 = 2;
                                            break;
                                        case "A_TRUEHD":
                                            b2 = 3;
                                            break;
                                        case "A_VORBIS":
                                            b2 = 4;
                                            break;
                                        case "A_MPEG/L2":
                                            b2 = 5;
                                            break;
                                        case "A_MPEG/L3":
                                            b2 = 6;
                                            break;
                                        case "V_MS/VFW/FOURCC":
                                            b2 = 7;
                                            break;
                                        case "S_DVBSUB":
                                            b2 = 8;
                                            break;
                                        case "V_MPEG4/ISO/ASP":
                                            b2 = 9;
                                            break;
                                        case "V_MPEG4/ISO/AVC":
                                            b2 = 10;
                                            break;
                                        case "S_VOBSUB":
                                            b2 = 11;
                                            break;
                                        case "A_DTS/LOSSLESS":
                                            b2 = 12;
                                            break;
                                        case "A_AAC":
                                            b2 = 13;
                                            break;
                                        case "A_AC3":
                                            b2 = 14;
                                            break;
                                        case "A_DTS":
                                            b2 = 15;
                                            break;
                                        case "V_AV1":
                                            b2 = 16;
                                            break;
                                        case "V_VP8":
                                            b2 = 17;
                                            break;
                                        case "V_VP9":
                                            b2 = 18;
                                            break;
                                        case "S_HDMV/PGS":
                                            b2 = 19;
                                            break;
                                        case "V_THEORA":
                                            b2 = 20;
                                            break;
                                        case "A_DTS/EXPRESS":
                                            b2 = 21;
                                            break;
                                        case "A_PCM/FLOAT/IEEE":
                                            b2 = 22;
                                            break;
                                        case "A_PCM/INT/BIG":
                                            b2 = 23;
                                            break;
                                        case "A_PCM/INT/LIT":
                                            b2 = 24;
                                            break;
                                        case "S_TEXT/ASS":
                                            b2 = 25;
                                            break;
                                        case "V_MPEGH/ISO/HEVC":
                                            b2 = 26;
                                            break;
                                        case "S_TEXT/WEBVTT":
                                            b2 = 27;
                                            break;
                                        case "S_TEXT/UTF8":
                                            b2 = 28;
                                            break;
                                        case "V_MPEG2":
                                            b2 = 29;
                                            break;
                                        case "A_EAC3":
                                            b2 = 30;
                                            break;
                                        case "A_FLAC":
                                            b2 = 31;
                                            break;
                                        case "A_OPUS":
                                            b2 = 32;
                                            break;
                                        default:
                                            b2 = -1;
                                            break;
                                    }
                                    String str7 = "video/x-unknown";
                                    switch (b2) {
                                        case 0:
                                        case 1:
                                        case 9:
                                            byte[] bArr4 = r3.f3574k;
                                            listSingletonList = bArr4 == null ? null : Collections.singletonList(bArr4);
                                            str7 = "video/mp4v-es";
                                            listN = listSingletonList;
                                            i5 = -1;
                                            list4 = listN;
                                            i6 = -1;
                                            list = list4;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.f3553O != null && (xVarC = x.c(new p044r.o(r3.f3553O))) != null) {
                                                str2 = xVarC.f1914b;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z6 = r3.W;
                                            if (r3.f3560V) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i32 = (z6 ? 1 : 0) | i7;
                                            c0135m = new C0135m();
                                            zI = p037o.C.i(str7);
                                            d dVar8 = dVar7;
                                            Map map = f3594j0;
                                            if (zI) {
                                                c0135m.f4079B = r3.f3554P;
                                                c0135m.f4080C = r3.f3556R;
                                                c0135m.f4081D = i5;
                                                i8 = 1;
                                            } else if (p037o.C.l(str7)) {
                                                if (r3.f3580r == 0) {
                                                    i13 = r3.f3578p;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.m;
                                                    }
                                                    r3.f3578p = i13;
                                                    i14 = r3.f3579q;
                                                    if (i14 == -1) {
                                                        i14 = r3.f3576n;
                                                    }
                                                    r3.f3579q = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.f3578p;
                                                if (i10 != i9 || (i12 = r3.f3579q) == i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = (r3.f3576n * i10) / (r3.m * i12);
                                                }
                                                if (r3.f3587y) {
                                                    if (r3.f3543E != -1.0f || r3.f3544F == -1.0f || r3.f3545G == -1.0f || r3.f3546H == -1.0f || r3.f3547I == -1.0f || r3.f3548J == -1.0f || r3.f3549K == -1.0f || r3.f3550L == -1.0f || r3.f3551M == -1.0f || r3.f3552N == -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        byte[] bArr5 = new byte[25];
                                                        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr5).order(ByteOrder.LITTLE_ENDIAN);
                                                        byteBufferOrder.put((byte) 0);
                                                        byteBufferOrder.putShort((short) ((r3.f3543E * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((r3.f3544F * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((r3.f3545G * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((r3.f3546H * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((r3.f3547I * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((r3.f3548J * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((r3.f3549K * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((r3.f3550L * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) (r3.f3551M + 0.5f));
                                                        byteBufferOrder.putShort((short) (r3.f3552N + 0.5f));
                                                        byteBufferOrder.putShort((short) r3.f3541C);
                                                        byteBufferOrder.putShort((short) r3.f3542D);
                                                        bArr = bArr5;
                                                    }
                                                    int i33 = r3.f3588z;
                                                    int i34 = r3.f3540B;
                                                    int i35 = r3.f3539A;
                                                    int i36 = r3.f3577o;
                                                    c0128f = new C0128f(i33, i34, i35, i36, i36, bArr);
                                                } else {
                                                    c0128f = null;
                                                }
                                                str4 = r3.f3564a;
                                                if (str4 == null && map.containsKey(str4)) {
                                                    iIntValue = ((Integer) map.get(r3.f3564a)).intValue();
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.f3581s == 0 || Float.compare(r3.f3582t, 0.0f) != 0 || Float.compare(r3.f3583u, 0.0f) != 0) {
                                                    i11 = iIntValue;
                                                } else if (Float.compare(r3.f3584v, 0.0f) == 0) {
                                                    i11 = 0;
                                                } else if (Float.compare(r3.f3584v, 90.0f) == 0) {
                                                    i11 = 90;
                                                } else if (Float.compare(r3.f3584v, -180.0f) == 0 || Float.compare(r3.f3584v, 180.0f) == 0) {
                                                    i11 = 180;
                                                } else if (Float.compare(r3.f3584v, -90.0f) == 0) {
                                                    i11 = 270;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                c0135m.f4107t = r3.m;
                                                c0135m.f4108u = r3.f3576n;
                                                c0135m.f4111x = f2;
                                                c0135m.f4110w = i11;
                                                c0135m.f4112y = r3.f3585w;
                                                c0135m.f4113z = r3.f3586x;
                                                c0135m.f4078A = c0128f;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7) && !"text/x-ssa".equals(str7) && !"text/vtt".equals(str7) && !"application/vobsub".equals(str7) && !"application/pgs".equals(str7) && !"application/dvbsubs".equals(str7)) {
                                                    throw D.a(null, "Unexpected MIME type.");
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.f3564a;
                                            if (str5 != null && !map.containsKey(str5)) {
                                                c0135m.f4090b = r3.f3564a;
                                            }
                                            c0135m.f4089a = Integer.toString(i31);
                                            c0135m.m = p037o.C.m(str7);
                                            c0135m.f4101n = i6;
                                            c0135m.f4092d = r3.f3561X;
                                            c0135m.f4093e = i32;
                                            c0135m.f4103p = list5;
                                            c0135m.f4098j = str2;
                                            c0135m.f4104q = r3.f3575l;
                                            C0136n c0136n = new C0136n(c0135m);
                                            I iE = qVar.E(r3.f3566c, i8);
                                            r3.f3562Y = iE;
                                            iE.a(c0136n);
                                            sparseArray.put(r3.f3566c, r3);
                                            dVar2 = dVar8;
                                            break;
                                        case 2:
                                            qVar = qVar;
                                            dVar7 = dVar7;
                                            p044r.o oVar2 = new p044r.o(r3.a(r3.f3565b));
                                            try {
                                                int iN = oVar2.n();
                                                if (iN != 1) {
                                                    if (iN == 65534) {
                                                        oVar2.G(24);
                                                        long jO = oVar2.o();
                                                        UUID uuid = f3593i0;
                                                        if (jO != uuid.getMostSignificantBits() || oVar2.o() != uuid.getLeastSignificantBits()) {
                                                        }
                                                        str7 = "audio/x-unknown";
                                                        i5 = -1;
                                                        list4 = null;
                                                        i6 = -1;
                                                        list = list4;
                                                        str2 = null;
                                                        list5 = list;
                                                        if (r3.f3553O != null) {
                                                            str2 = xVarC.f1914b;
                                                            str7 = "video/dolby-vision";
                                                        }
                                                        boolean z7 = r3.W;
                                                        if (r3.f3560V) {
                                                            i7 = 2;
                                                        } else {
                                                            i7 = 0;
                                                        }
                                                        int i37 = (z7 ? 1 : 0) | i7;
                                                        c0135m = new C0135m();
                                                        zI = p037o.C.i(str7);
                                                        d dVar9 = dVar7;
                                                        Map map2 = f3594j0;
                                                        if (zI) {
                                                            c0135m.f4079B = r3.f3554P;
                                                            c0135m.f4080C = r3.f3556R;
                                                            c0135m.f4081D = i5;
                                                            i8 = 1;
                                                        } else if (p037o.C.l(str7)) {
                                                            if (r3.f3580r == 0) {
                                                                i13 = r3.f3578p;
                                                                i9 = -1;
                                                                if (i13 == -1) {
                                                                    i13 = r3.m;
                                                                }
                                                                r3.f3578p = i13;
                                                                i14 = r3.f3579q;
                                                                if (i14 == -1) {
                                                                    i14 = r3.f3576n;
                                                                }
                                                                r3.f3579q = i14;
                                                            } else {
                                                                i9 = -1;
                                                            }
                                                            i10 = r3.f3578p;
                                                            if (i10 != i9) {
                                                                f2 = -1.0f;
                                                            } else {
                                                                f2 = -1.0f;
                                                            }
                                                            if (r3.f3587y) {
                                                                if (r3.f3543E != -1.0f) {
                                                                    bArr = null;
                                                                } else {
                                                                    bArr = null;
                                                                }
                                                                int i38 = r3.f3588z;
                                                                int i39 = r3.f3540B;
                                                                int i310 = r3.f3539A;
                                                                int i311 = r3.f3577o;
                                                                c0128f = new C0128f(i38, i39, i310, i311, i311, bArr);
                                                            } else {
                                                                c0128f = null;
                                                            }
                                                            str4 = r3.f3564a;
                                                            if (str4 == null) {
                                                                iIntValue = -1;
                                                            } else {
                                                                iIntValue = -1;
                                                            }
                                                            if (r3.f3581s == 0) {
                                                                i11 = iIntValue;
                                                            } else {
                                                                i11 = iIntValue;
                                                            }
                                                            c0135m.f4107t = r3.m;
                                                            c0135m.f4108u = r3.f3576n;
                                                            c0135m.f4111x = f2;
                                                            c0135m.f4110w = i11;
                                                            c0135m.f4112y = r3.f3585w;
                                                            c0135m.f4113z = r3.f3586x;
                                                            c0135m.f4078A = c0128f;
                                                            i8 = 2;
                                                        } else {
                                                            if ("application/x-subrip".equals(str7)) {
                                                            }
                                                            i8 = 3;
                                                        }
                                                        str5 = r3.f3564a;
                                                        if (str5 != null) {
                                                            c0135m.f4090b = r3.f3564a;
                                                        }
                                                        c0135m.f4089a = Integer.toString(i31);
                                                        c0135m.m = p037o.C.m(str7);
                                                        c0135m.f4101n = i6;
                                                        c0135m.f4092d = r3.f3561X;
                                                        c0135m.f4093e = i37;
                                                        c0135m.f4103p = list5;
                                                        c0135m.f4098j = str2;
                                                        c0135m.f4104q = r3.f3575l;
                                                        C0136n c0136n2 = new C0136n(c0135m);
                                                        I iE2 = qVar.E(r3.f3566c, i8);
                                                        r3.f3562Y = iE2;
                                                        iE2.a(c0136n2);
                                                        sparseArray.put(r3.f3566c, r3);
                                                        dVar2 = dVar9;
                                                    }
                                                    k.w("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                                                    str7 = "audio/x-unknown";
                                                    i5 = -1;
                                                    list4 = null;
                                                    i6 = -1;
                                                    list = list4;
                                                    str2 = null;
                                                    list5 = list;
                                                    if (r3.f3553O != null) {
                                                        str2 = xVarC.f1914b;
                                                        str7 = "video/dolby-vision";
                                                    }
                                                    boolean z8 = r3.W;
                                                    if (r3.f3560V) {
                                                        i7 = 2;
                                                    } else {
                                                        i7 = 0;
                                                    }
                                                    int i312 = (z8 ? 1 : 0) | i7;
                                                    c0135m = new C0135m();
                                                    zI = p037o.C.i(str7);
                                                    d dVar10 = dVar7;
                                                    Map map3 = f3594j0;
                                                    if (zI) {
                                                        c0135m.f4079B = r3.f3554P;
                                                        c0135m.f4080C = r3.f3556R;
                                                        c0135m.f4081D = i5;
                                                        i8 = 1;
                                                    } else if (p037o.C.l(str7)) {
                                                        if (r3.f3580r == 0) {
                                                            i13 = r3.f3578p;
                                                            i9 = -1;
                                                            if (i13 == -1) {
                                                                i13 = r3.m;
                                                            }
                                                            r3.f3578p = i13;
                                                            i14 = r3.f3579q;
                                                            if (i14 == -1) {
                                                                i14 = r3.f3576n;
                                                            }
                                                            r3.f3579q = i14;
                                                        } else {
                                                            i9 = -1;
                                                        }
                                                        i10 = r3.f3578p;
                                                        if (i10 != i9) {
                                                            f2 = -1.0f;
                                                        } else {
                                                            f2 = -1.0f;
                                                        }
                                                        if (r3.f3587y) {
                                                            if (r3.f3543E != -1.0f) {
                                                                bArr = null;
                                                            } else {
                                                                bArr = null;
                                                            }
                                                            int i313 = r3.f3588z;
                                                            int i314 = r3.f3540B;
                                                            int i315 = r3.f3539A;
                                                            int i316 = r3.f3577o;
                                                            c0128f = new C0128f(i313, i314, i315, i316, i316, bArr);
                                                        } else {
                                                            c0128f = null;
                                                        }
                                                        str4 = r3.f3564a;
                                                        if (str4 == null) {
                                                            iIntValue = -1;
                                                        } else {
                                                            iIntValue = -1;
                                                        }
                                                        if (r3.f3581s == 0) {
                                                            i11 = iIntValue;
                                                        } else {
                                                            i11 = iIntValue;
                                                        }
                                                        c0135m.f4107t = r3.m;
                                                        c0135m.f4108u = r3.f3576n;
                                                        c0135m.f4111x = f2;
                                                        c0135m.f4110w = i11;
                                                        c0135m.f4112y = r3.f3585w;
                                                        c0135m.f4113z = r3.f3586x;
                                                        c0135m.f4078A = c0128f;
                                                        i8 = 2;
                                                    } else {
                                                        if ("application/x-subrip".equals(str7)) {
                                                        }
                                                        i8 = 3;
                                                    }
                                                    str5 = r3.f3564a;
                                                    if (str5 != null) {
                                                        c0135m.f4090b = r3.f3564a;
                                                    }
                                                    c0135m.f4089a = Integer.toString(i31);
                                                    c0135m.m = p037o.C.m(str7);
                                                    c0135m.f4101n = i6;
                                                    c0135m.f4092d = r3.f3561X;
                                                    c0135m.f4093e = i312;
                                                    c0135m.f4103p = list5;
                                                    c0135m.f4098j = str2;
                                                    c0135m.f4104q = r3.f3575l;
                                                    C0136n c0136n3 = new C0136n(c0135m);
                                                    I iE3 = qVar.E(r3.f3566c, i8);
                                                    r3.f3562Y = iE3;
                                                    iE3.a(c0136n3);
                                                    sparseArray.put(r3.f3566c, r3);
                                                    dVar2 = dVar10;
                                                    break;
                                                }
                                                iY = w.y(r3.f3555Q);
                                                if (iY == 0) {
                                                    k.w("MatroskaExtractor", "Unsupported PCM bit depth: " + r3.f3555Q + ". Setting mimeType to audio/x-unknown");
                                                    str7 = "audio/x-unknown";
                                                    i5 = -1;
                                                    list4 = null;
                                                    i6 = -1;
                                                    list = list4;
                                                    str2 = null;
                                                    list5 = list;
                                                    if (r3.f3553O != null) {
                                                        str2 = xVarC.f1914b;
                                                        str7 = "video/dolby-vision";
                                                    }
                                                    boolean z9 = r3.W;
                                                    if (r3.f3560V) {
                                                        i7 = 2;
                                                    } else {
                                                        i7 = 0;
                                                    }
                                                    int i317 = (z9 ? 1 : 0) | i7;
                                                    c0135m = new C0135m();
                                                    zI = p037o.C.i(str7);
                                                    d dVar11 = dVar7;
                                                    Map map4 = f3594j0;
                                                    if (zI) {
                                                        c0135m.f4079B = r3.f3554P;
                                                        c0135m.f4080C = r3.f3556R;
                                                        c0135m.f4081D = i5;
                                                        i8 = 1;
                                                    } else if (p037o.C.l(str7)) {
                                                        if (r3.f3580r == 0) {
                                                            i13 = r3.f3578p;
                                                            i9 = -1;
                                                            if (i13 == -1) {
                                                                i13 = r3.m;
                                                            }
                                                            r3.f3578p = i13;
                                                            i14 = r3.f3579q;
                                                            if (i14 == -1) {
                                                                i14 = r3.f3576n;
                                                            }
                                                            r3.f3579q = i14;
                                                        } else {
                                                            i9 = -1;
                                                        }
                                                        i10 = r3.f3578p;
                                                        if (i10 != i9) {
                                                            f2 = -1.0f;
                                                        } else {
                                                            f2 = -1.0f;
                                                        }
                                                        if (r3.f3587y) {
                                                            if (r3.f3543E != -1.0f) {
                                                                bArr = null;
                                                            } else {
                                                                bArr = null;
                                                            }
                                                            int i318 = r3.f3588z;
                                                            int i319 = r3.f3540B;
                                                            int i3110 = r3.f3539A;
                                                            int i3111 = r3.f3577o;
                                                            c0128f = new C0128f(i318, i319, i3110, i3111, i3111, bArr);
                                                        } else {
                                                            c0128f = null;
                                                        }
                                                        str4 = r3.f3564a;
                                                        if (str4 == null) {
                                                            iIntValue = -1;
                                                        } else {
                                                            iIntValue = -1;
                                                        }
                                                        if (r3.f3581s == 0) {
                                                            i11 = iIntValue;
                                                        } else {
                                                            i11 = iIntValue;
                                                        }
                                                        c0135m.f4107t = r3.m;
                                                        c0135m.f4108u = r3.f3576n;
                                                        c0135m.f4111x = f2;
                                                        c0135m.f4110w = i11;
                                                        c0135m.f4112y = r3.f3585w;
                                                        c0135m.f4113z = r3.f3586x;
                                                        c0135m.f4078A = c0128f;
                                                        i8 = 2;
                                                    } else {
                                                        if ("application/x-subrip".equals(str7)) {
                                                        }
                                                        i8 = 3;
                                                    }
                                                    str5 = r3.f3564a;
                                                    if (str5 != null) {
                                                        c0135m.f4090b = r3.f3564a;
                                                    }
                                                    c0135m.f4089a = Integer.toString(i31);
                                                    c0135m.m = p037o.C.m(str7);
                                                    c0135m.f4101n = i6;
                                                    c0135m.f4092d = r3.f3561X;
                                                    c0135m.f4093e = i317;
                                                    c0135m.f4103p = list5;
                                                    c0135m.f4098j = str2;
                                                    c0135m.f4104q = r3.f3575l;
                                                    C0136n c0136n4 = new C0136n(c0135m);
                                                    I iE4 = qVar.E(r3.f3566c, i8);
                                                    r3.f3562Y = iE4;
                                                    iE4.a(c0136n4);
                                                    sparseArray.put(r3.f3566c, r3);
                                                    dVar2 = dVar11;
                                                }
                                                i5 = iY;
                                                str7 = "audio/raw";
                                                list4 = null;
                                                i6 = -1;
                                                list = list4;
                                                str2 = null;
                                                list5 = list;
                                                if (r3.f3553O != null) {
                                                    str2 = xVarC.f1914b;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z10 = r3.W;
                                                if (r3.f3560V) {
                                                    i7 = 2;
                                                } else {
                                                    i7 = 0;
                                                }
                                                int i3112 = (z10 ? 1 : 0) | i7;
                                                c0135m = new C0135m();
                                                zI = p037o.C.i(str7);
                                                d dVar12 = dVar7;
                                                Map map5 = f3594j0;
                                                if (zI) {
                                                    c0135m.f4079B = r3.f3554P;
                                                    c0135m.f4080C = r3.f3556R;
                                                    c0135m.f4081D = i5;
                                                    i8 = 1;
                                                } else if (p037o.C.l(str7)) {
                                                    if (r3.f3580r == 0) {
                                                        i13 = r3.f3578p;
                                                        i9 = -1;
                                                        if (i13 == -1) {
                                                            i13 = r3.m;
                                                        }
                                                        r3.f3578p = i13;
                                                        i14 = r3.f3579q;
                                                        if (i14 == -1) {
                                                            i14 = r3.f3576n;
                                                        }
                                                        r3.f3579q = i14;
                                                    } else {
                                                        i9 = -1;
                                                    }
                                                    i10 = r3.f3578p;
                                                    if (i10 != i9) {
                                                        f2 = -1.0f;
                                                    } else {
                                                        f2 = -1.0f;
                                                    }
                                                    if (r3.f3587y) {
                                                        if (r3.f3543E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i3113 = r3.f3588z;
                                                        int i3114 = r3.f3540B;
                                                        int i3115 = r3.f3539A;
                                                        int i3116 = r3.f3577o;
                                                        c0128f = new C0128f(i3113, i3114, i3115, i3116, i3116, bArr);
                                                    } else {
                                                        c0128f = null;
                                                    }
                                                    str4 = r3.f3564a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r3.f3581s == 0) {
                                                        i11 = iIntValue;
                                                    } else {
                                                        i11 = iIntValue;
                                                    }
                                                    c0135m.f4107t = r3.m;
                                                    c0135m.f4108u = r3.f3576n;
                                                    c0135m.f4111x = f2;
                                                    c0135m.f4110w = i11;
                                                    c0135m.f4112y = r3.f3585w;
                                                    c0135m.f4113z = r3.f3586x;
                                                    c0135m.f4078A = c0128f;
                                                    i8 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i8 = 3;
                                                }
                                                str5 = r3.f3564a;
                                                if (str5 != null) {
                                                    c0135m.f4090b = r3.f3564a;
                                                }
                                                c0135m.f4089a = Integer.toString(i31);
                                                c0135m.m = p037o.C.m(str7);
                                                c0135m.f4101n = i6;
                                                c0135m.f4092d = r3.f3561X;
                                                c0135m.f4093e = i3112;
                                                c0135m.f4103p = list5;
                                                c0135m.f4098j = str2;
                                                c0135m.f4104q = r3.f3575l;
                                                C0136n c0136n5 = new C0136n(c0135m);
                                                I iE5 = qVar.E(r3.f3566c, i8);
                                                r3.f3562Y = iE5;
                                                iE5.a(c0136n5);
                                                sparseArray.put(r3.f3566c, r3);
                                                dVar2 = dVar12;
                                            } catch (ArrayIndexOutOfBoundsException unused) {
                                                throw D.a(null, "Error parsing MS/ACM codec private");
                                            }
                                            break;
                                        case 3:
                                            qVar = qVar;
                                            dVar7 = dVar7;
                                            r3.f3559U = new J();
                                            str7 = "audio/true-hd";
                                            i5 = -1;
                                            list4 = null;
                                            i6 = -1;
                                            list = list4;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.f3553O != null) {
                                                str2 = xVarC.f1914b;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z11 = r3.W;
                                            if (r3.f3560V) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i3117 = (z11 ? 1 : 0) | i7;
                                            c0135m = new C0135m();
                                            zI = p037o.C.i(str7);
                                            d dVar13 = dVar7;
                                            Map map6 = f3594j0;
                                            if (zI) {
                                                c0135m.f4079B = r3.f3554P;
                                                c0135m.f4080C = r3.f3556R;
                                                c0135m.f4081D = i5;
                                                i8 = 1;
                                            } else if (p037o.C.l(str7)) {
                                                if (r3.f3580r == 0) {
                                                    i13 = r3.f3578p;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.m;
                                                    }
                                                    r3.f3578p = i13;
                                                    i14 = r3.f3579q;
                                                    if (i14 == -1) {
                                                        i14 = r3.f3576n;
                                                    }
                                                    r3.f3579q = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.f3578p;
                                                if (i10 != i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (r3.f3587y) {
                                                    if (r3.f3543E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i3118 = r3.f3588z;
                                                    int i3119 = r3.f3540B;
                                                    int i31110 = r3.f3539A;
                                                    int i31111 = r3.f3577o;
                                                    c0128f = new C0128f(i3118, i3119, i31110, i31111, i31111, bArr);
                                                } else {
                                                    c0128f = null;
                                                }
                                                str4 = r3.f3564a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.f3581s == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                c0135m.f4107t = r3.m;
                                                c0135m.f4108u = r3.f3576n;
                                                c0135m.f4111x = f2;
                                                c0135m.f4110w = i11;
                                                c0135m.f4112y = r3.f3585w;
                                                c0135m.f4113z = r3.f3586x;
                                                c0135m.f4078A = c0128f;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.f3564a;
                                            if (str5 != null) {
                                                c0135m.f4090b = r3.f3564a;
                                            }
                                            c0135m.f4089a = Integer.toString(i31);
                                            c0135m.m = p037o.C.m(str7);
                                            c0135m.f4101n = i6;
                                            c0135m.f4092d = r3.f3561X;
                                            c0135m.f4093e = i3117;
                                            c0135m.f4103p = list5;
                                            c0135m.f4098j = str2;
                                            c0135m.f4104q = r3.f3575l;
                                            C0136n c0136n6 = new C0136n(c0135m);
                                            I iE6 = qVar.E(r3.f3566c, i8);
                                            r3.f3562Y = iE6;
                                            iE6.a(c0136n6);
                                            sparseArray.put(r3.f3566c, r3);
                                            dVar2 = dVar13;
                                            break;
                                        case 4:
                                            byte[] bArrA = r3.a(str6);
                                            try {
                                                try {
                                                    if (bArrA[0] != 2) {
                                                        throw D.a(null, "Error parsing vorbis codec private");
                                                    }
                                                    int i40 = 0;
                                                    int i41 = 1;
                                                    while (true) {
                                                        int i42 = bArrA[i41] & 255;
                                                        if (i42 != 255) {
                                                            int i43 = i41 + 1;
                                                            int i44 = i40 + i42;
                                                            int i45 = 0;
                                                            while (true) {
                                                                int i46 = bArrA[i43] & 255;
                                                                if (i46 != 255) {
                                                                    int i47 = i43 + 1;
                                                                    int i48 = i45 + i46;
                                                                    if (bArrA[i47] != 1) {
                                                                        throw D.a(null, "Error parsing vorbis codec private");
                                                                    }
                                                                    byte[] bArr6 = new byte[i44];
                                                                    System.arraycopy(bArrA, i47, bArr6, 0, i44);
                                                                    int i49 = i47 + i44;
                                                                    if (bArrA[i49] != 3) {
                                                                        throw D.a(null, "Error parsing vorbis codec private");
                                                                    }
                                                                    int i50 = i49 + i48;
                                                                    if (bArrA[i50] != 5) {
                                                                        throw D.a(null, "Error parsing vorbis codec private");
                                                                    }
                                                                    byte[] bArr7 = new byte[bArrA.length - i50];
                                                                    System.arraycopy(bArrA, i50, bArr7, 0, bArrA.length - i50);
                                                                    ArrayList arrayList2 = new ArrayList(2);
                                                                    arrayList2.add(bArr6);
                                                                    arrayList2.add(bArr7);
                                                                    str7 = "audio/vorbis";
                                                                    i4 = 8192;
                                                                    arrayList = arrayList2;
                                                                    i6 = i4;
                                                                    str2 = null;
                                                                    list6 = arrayList;
                                                                    list5 = list6;
                                                                    i5 = -1;
                                                                    if (r3.f3553O != null) {
                                                                        str2 = xVarC.f1914b;
                                                                        str7 = "video/dolby-vision";
                                                                    }
                                                                    boolean z12 = r3.W;
                                                                    if (r3.f3560V) {
                                                                        i7 = 2;
                                                                    } else {
                                                                        i7 = 0;
                                                                    }
                                                                    int i31112 = (z12 ? 1 : 0) | i7;
                                                                    c0135m = new C0135m();
                                                                    zI = p037o.C.i(str7);
                                                                    d dVar14 = dVar7;
                                                                    Map map7 = f3594j0;
                                                                    if (zI) {
                                                                        c0135m.f4079B = r3.f3554P;
                                                                        c0135m.f4080C = r3.f3556R;
                                                                        c0135m.f4081D = i5;
                                                                        i8 = 1;
                                                                    } else if (p037o.C.l(str7)) {
                                                                        if (r3.f3580r == 0) {
                                                                            i13 = r3.f3578p;
                                                                            i9 = -1;
                                                                            if (i13 == -1) {
                                                                                i13 = r3.m;
                                                                            }
                                                                            r3.f3578p = i13;
                                                                            i14 = r3.f3579q;
                                                                            if (i14 == -1) {
                                                                                i14 = r3.f3576n;
                                                                            }
                                                                            r3.f3579q = i14;
                                                                        } else {
                                                                            i9 = -1;
                                                                        }
                                                                        i10 = r3.f3578p;
                                                                        if (i10 != i9) {
                                                                            f2 = -1.0f;
                                                                        } else {
                                                                            f2 = -1.0f;
                                                                        }
                                                                        if (r3.f3587y) {
                                                                            if (r3.f3543E != -1.0f) {
                                                                                bArr = null;
                                                                            } else {
                                                                                bArr = null;
                                                                            }
                                                                            int i31113 = r3.f3588z;
                                                                            int i31114 = r3.f3540B;
                                                                            int i31115 = r3.f3539A;
                                                                            int i31116 = r3.f3577o;
                                                                            c0128f = new C0128f(i31113, i31114, i31115, i31116, i31116, bArr);
                                                                        } else {
                                                                            c0128f = null;
                                                                        }
                                                                        str4 = r3.f3564a;
                                                                        if (str4 == null) {
                                                                            iIntValue = -1;
                                                                        } else {
                                                                            iIntValue = -1;
                                                                        }
                                                                        if (r3.f3581s == 0) {
                                                                            i11 = iIntValue;
                                                                        } else {
                                                                            i11 = iIntValue;
                                                                        }
                                                                        c0135m.f4107t = r3.m;
                                                                        c0135m.f4108u = r3.f3576n;
                                                                        c0135m.f4111x = f2;
                                                                        c0135m.f4110w = i11;
                                                                        c0135m.f4112y = r3.f3585w;
                                                                        c0135m.f4113z = r3.f3586x;
                                                                        c0135m.f4078A = c0128f;
                                                                        i8 = 2;
                                                                    } else {
                                                                        if ("application/x-subrip".equals(str7)) {
                                                                        }
                                                                        i8 = 3;
                                                                    }
                                                                    str5 = r3.f3564a;
                                                                    if (str5 != null) {
                                                                        c0135m.f4090b = r3.f3564a;
                                                                    }
                                                                    c0135m.f4089a = Integer.toString(i31);
                                                                    c0135m.m = p037o.C.m(str7);
                                                                    c0135m.f4101n = i6;
                                                                    c0135m.f4092d = r3.f3561X;
                                                                    c0135m.f4093e = i31112;
                                                                    c0135m.f4103p = list5;
                                                                    c0135m.f4098j = str2;
                                                                    c0135m.f4104q = r3.f3575l;
                                                                    C0136n c0136n7 = new C0136n(c0135m);
                                                                    I iE7 = qVar.E(r3.f3566c, i8);
                                                                    r3.f3562Y = iE7;
                                                                    iE7.a(c0136n7);
                                                                    sparseArray.put(r3.f3566c, r3);
                                                                    dVar2 = dVar14;
                                                                } else {
                                                                    i45 += 255;
                                                                    i43++;
                                                                }
                                                            }
                                                        } else {
                                                            i40 += 255;
                                                            i41++;
                                                        }
                                                    }
                                                } catch (ArrayIndexOutOfBoundsException unused2) {
                                                    throw D.a(r3, "Error parsing vorbis codec private");
                                                }
                                            } catch (ArrayIndexOutOfBoundsException unused3) {
                                                r3 = 0;
                                            }
                                            break;
                                        case 5:
                                            str7 = "audio/mpeg-L2";
                                            i5 = -1;
                                            list = null;
                                            i6 = 4096;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.f3553O != null) {
                                                str2 = xVarC.f1914b;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z13 = r3.W;
                                            if (r3.f3560V) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i31117 = (z13 ? 1 : 0) | i7;
                                            c0135m = new C0135m();
                                            zI = p037o.C.i(str7);
                                            d dVar15 = dVar7;
                                            Map map8 = f3594j0;
                                            if (zI) {
                                                c0135m.f4079B = r3.f3554P;
                                                c0135m.f4080C = r3.f3556R;
                                                c0135m.f4081D = i5;
                                                i8 = 1;
                                            } else if (p037o.C.l(str7)) {
                                                if (r3.f3580r == 0) {
                                                    i13 = r3.f3578p;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.m;
                                                    }
                                                    r3.f3578p = i13;
                                                    i14 = r3.f3579q;
                                                    if (i14 == -1) {
                                                        i14 = r3.f3576n;
                                                    }
                                                    r3.f3579q = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.f3578p;
                                                if (i10 != i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (r3.f3587y) {
                                                    if (r3.f3543E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i31118 = r3.f3588z;
                                                    int i31119 = r3.f3540B;
                                                    int i311110 = r3.f3539A;
                                                    int i311111 = r3.f3577o;
                                                    c0128f = new C0128f(i31118, i31119, i311110, i311111, i311111, bArr);
                                                } else {
                                                    c0128f = null;
                                                }
                                                str4 = r3.f3564a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.f3581s == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                c0135m.f4107t = r3.m;
                                                c0135m.f4108u = r3.f3576n;
                                                c0135m.f4111x = f2;
                                                c0135m.f4110w = i11;
                                                c0135m.f4112y = r3.f3585w;
                                                c0135m.f4113z = r3.f3586x;
                                                c0135m.f4078A = c0128f;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.f3564a;
                                            if (str5 != null) {
                                                c0135m.f4090b = r3.f3564a;
                                            }
                                            c0135m.f4089a = Integer.toString(i31);
                                            c0135m.m = p037o.C.m(str7);
                                            c0135m.f4101n = i6;
                                            c0135m.f4092d = r3.f3561X;
                                            c0135m.f4093e = i31117;
                                            c0135m.f4103p = list5;
                                            c0135m.f4098j = str2;
                                            c0135m.f4104q = r3.f3575l;
                                            C0136n c0136n8 = new C0136n(c0135m);
                                            I iE8 = qVar.E(r3.f3566c, i8);
                                            r3.f3562Y = iE8;
                                            iE8.a(c0136n8);
                                            sparseArray.put(r3.f3566c, r3);
                                            dVar2 = dVar15;
                                            break;
                                        case 6:
                                            str7 = "audio/mpeg";
                                            i5 = -1;
                                            list = null;
                                            i6 = 4096;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.f3553O != null) {
                                                str2 = xVarC.f1914b;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z14 = r3.W;
                                            if (r3.f3560V) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i311112 = (z14 ? 1 : 0) | i7;
                                            c0135m = new C0135m();
                                            zI = p037o.C.i(str7);
                                            d dVar16 = dVar7;
                                            Map map9 = f3594j0;
                                            if (zI) {
                                                c0135m.f4079B = r3.f3554P;
                                                c0135m.f4080C = r3.f3556R;
                                                c0135m.f4081D = i5;
                                                i8 = 1;
                                            } else if (p037o.C.l(str7)) {
                                                if (r3.f3580r == 0) {
                                                    i13 = r3.f3578p;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.m;
                                                    }
                                                    r3.f3578p = i13;
                                                    i14 = r3.f3579q;
                                                    if (i14 == -1) {
                                                        i14 = r3.f3576n;
                                                    }
                                                    r3.f3579q = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.f3578p;
                                                if (i10 != i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (r3.f3587y) {
                                                    if (r3.f3543E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i311113 = r3.f3588z;
                                                    int i311114 = r3.f3540B;
                                                    int i311115 = r3.f3539A;
                                                    int i311116 = r3.f3577o;
                                                    c0128f = new C0128f(i311113, i311114, i311115, i311116, i311116, bArr);
                                                } else {
                                                    c0128f = null;
                                                }
                                                str4 = r3.f3564a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.f3581s == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                c0135m.f4107t = r3.m;
                                                c0135m.f4108u = r3.f3576n;
                                                c0135m.f4111x = f2;
                                                c0135m.f4110w = i11;
                                                c0135m.f4112y = r3.f3585w;
                                                c0135m.f4113z = r3.f3586x;
                                                c0135m.f4078A = c0128f;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.f3564a;
                                            if (str5 != null) {
                                                c0135m.f4090b = r3.f3564a;
                                            }
                                            c0135m.f4089a = Integer.toString(i31);
                                            c0135m.m = p037o.C.m(str7);
                                            c0135m.f4101n = i6;
                                            c0135m.f4092d = r3.f3561X;
                                            c0135m.f4093e = i311112;
                                            c0135m.f4103p = list5;
                                            c0135m.f4098j = str2;
                                            c0135m.f4104q = r3.f3575l;
                                            C0136n c0136n9 = new C0136n(c0135m);
                                            I iE9 = qVar.E(r3.f3566c, i8);
                                            r3.f3562Y = iE9;
                                            iE9.a(c0136n9);
                                            sparseArray.put(r3.f3566c, r3);
                                            dVar2 = dVar16;
                                            break;
                                        case 7:
                                            qVar = qVar;
                                            dVar7 = dVar7;
                                            p044r.o oVar3 = new p044r.o(r3.a(r3.f3565b));
                                            try {
                                                oVar3.H(16);
                                                long jL = oVar3.l();
                                                if (jL == 1482049860) {
                                                    runtimeException = null;
                                                    try {
                                                        pair = new Pair("video/divx", null);
                                                        str2 = null;
                                                    } catch (ArrayIndexOutOfBoundsException unused4) {
                                                    }
                                                } else {
                                                    if (jL == 859189832) {
                                                        pair = new Pair("video/3gpp", null);
                                                    } else {
                                                        if (jL == 826496599) {
                                                            int i51 = oVar3.f4529b + 20;
                                                            byte[] bArr8 = oVar3.f4528a;
                                                            while (true) {
                                                                if (i51 < bArr8.length - 4) {
                                                                    if (bArr8[i51] == 0 && bArr8[i51 + 1] == 0 && bArr8[i51 + 2] == 1) {
                                                                        if (bArr8[i51 + 3] == 15) {
                                                                            pair = new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArr8, i51, bArr8.length)));
                                                                        }
                                                                    }
                                                                    i51++;
                                                                } else {
                                                                    try {
                                                                        throw D.a(null, "Failed to find FourCC VC1 initialization data");
                                                                    } catch (ArrayIndexOutOfBoundsException unused5) {
                                                                        runtimeException = null;
                                                                    }
                                                                }
                                                                throw D.a(runtimeException, "Error parsing FourCC private data");
                                                            }
                                                        }
                                                        k.w("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                                                        str2 = null;
                                                        pair = new Pair("video/x-unknown", null);
                                                    }
                                                    str2 = null;
                                                }
                                                str7 = (String) pair.first;
                                                list2 = (List) pair.second;
                                                i5 = -1;
                                                i6 = -1;
                                                list5 = list2;
                                                if (r3.f3553O != null) {
                                                    str2 = xVarC.f1914b;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z15 = r3.W;
                                                if (r3.f3560V) {
                                                    i7 = 2;
                                                } else {
                                                    i7 = 0;
                                                }
                                                int i311117 = (z15 ? 1 : 0) | i7;
                                                c0135m = new C0135m();
                                                zI = p037o.C.i(str7);
                                                d dVar17 = dVar7;
                                                Map map10 = f3594j0;
                                                if (zI) {
                                                    c0135m.f4079B = r3.f3554P;
                                                    c0135m.f4080C = r3.f3556R;
                                                    c0135m.f4081D = i5;
                                                    i8 = 1;
                                                } else if (p037o.C.l(str7)) {
                                                    if (r3.f3580r == 0) {
                                                        i13 = r3.f3578p;
                                                        i9 = -1;
                                                        if (i13 == -1) {
                                                            i13 = r3.m;
                                                        }
                                                        r3.f3578p = i13;
                                                        i14 = r3.f3579q;
                                                        if (i14 == -1) {
                                                            i14 = r3.f3576n;
                                                        }
                                                        r3.f3579q = i14;
                                                    } else {
                                                        i9 = -1;
                                                    }
                                                    i10 = r3.f3578p;
                                                    if (i10 != i9) {
                                                        f2 = -1.0f;
                                                    } else {
                                                        f2 = -1.0f;
                                                    }
                                                    if (r3.f3587y) {
                                                        if (r3.f3543E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i311118 = r3.f3588z;
                                                        int i311119 = r3.f3540B;
                                                        int i3111110 = r3.f3539A;
                                                        int i3111111 = r3.f3577o;
                                                        c0128f = new C0128f(i311118, i311119, i3111110, i3111111, i3111111, bArr);
                                                    } else {
                                                        c0128f = null;
                                                    }
                                                    str4 = r3.f3564a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r3.f3581s == 0) {
                                                        i11 = iIntValue;
                                                    } else {
                                                        i11 = iIntValue;
                                                    }
                                                    c0135m.f4107t = r3.m;
                                                    c0135m.f4108u = r3.f3576n;
                                                    c0135m.f4111x = f2;
                                                    c0135m.f4110w = i11;
                                                    c0135m.f4112y = r3.f3585w;
                                                    c0135m.f4113z = r3.f3586x;
                                                    c0135m.f4078A = c0128f;
                                                    i8 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i8 = 3;
                                                }
                                                str5 = r3.f3564a;
                                                if (str5 != null) {
                                                    c0135m.f4090b = r3.f3564a;
                                                }
                                                c0135m.f4089a = Integer.toString(i31);
                                                c0135m.m = p037o.C.m(str7);
                                                c0135m.f4101n = i6;
                                                c0135m.f4092d = r3.f3561X;
                                                c0135m.f4093e = i311117;
                                                c0135m.f4103p = list5;
                                                c0135m.f4098j = str2;
                                                c0135m.f4104q = r3.f3575l;
                                                C0136n c0136n10 = new C0136n(c0135m);
                                                I iE10 = qVar.E(r3.f3566c, i8);
                                                r3.f3562Y = iE10;
                                                iE10.a(c0136n10);
                                                sparseArray.put(r3.f3566c, r3);
                                                dVar2 = dVar17;
                                            } catch (ArrayIndexOutOfBoundsException unused6) {
                                                runtimeException = null;
                                            }
                                            break;
                                        case 8:
                                            qVar = qVar;
                                            dVar7 = dVar7;
                                            byte[] bArr9 = new byte[4];
                                            System.arraycopy(r3.a(str6), 0, bArr9, 0, 4);
                                            listN = S0.I.n(bArr9);
                                            str7 = "application/dvbsubs";
                                            i5 = -1;
                                            list4 = listN;
                                            i6 = -1;
                                            list = list4;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.f3553O != null) {
                                                str2 = xVarC.f1914b;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z16 = r3.W;
                                            if (r3.f3560V) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i3111112 = (z16 ? 1 : 0) | i7;
                                            c0135m = new C0135m();
                                            zI = p037o.C.i(str7);
                                            d dVar18 = dVar7;
                                            Map map11 = f3594j0;
                                            if (zI) {
                                                c0135m.f4079B = r3.f3554P;
                                                c0135m.f4080C = r3.f3556R;
                                                c0135m.f4081D = i5;
                                                i8 = 1;
                                            } else if (p037o.C.l(str7)) {
                                                if (r3.f3580r == 0) {
                                                    i13 = r3.f3578p;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.m;
                                                    }
                                                    r3.f3578p = i13;
                                                    i14 = r3.f3579q;
                                                    if (i14 == -1) {
                                                        i14 = r3.f3576n;
                                                    }
                                                    r3.f3579q = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.f3578p;
                                                if (i10 != i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (r3.f3587y) {
                                                    if (r3.f3543E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i3111113 = r3.f3588z;
                                                    int i3111114 = r3.f3540B;
                                                    int i3111115 = r3.f3539A;
                                                    int i3111116 = r3.f3577o;
                                                    c0128f = new C0128f(i3111113, i3111114, i3111115, i3111116, i3111116, bArr);
                                                } else {
                                                    c0128f = null;
                                                }
                                                str4 = r3.f3564a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.f3581s == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                c0135m.f4107t = r3.m;
                                                c0135m.f4108u = r3.f3576n;
                                                c0135m.f4111x = f2;
                                                c0135m.f4110w = i11;
                                                c0135m.f4112y = r3.f3585w;
                                                c0135m.f4113z = r3.f3586x;
                                                c0135m.f4078A = c0128f;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.f3564a;
                                            if (str5 != null) {
                                                c0135m.f4090b = r3.f3564a;
                                            }
                                            c0135m.f4089a = Integer.toString(i31);
                                            c0135m.m = p037o.C.m(str7);
                                            c0135m.f4101n = i6;
                                            c0135m.f4092d = r3.f3561X;
                                            c0135m.f4093e = i3111112;
                                            c0135m.f4103p = list5;
                                            c0135m.f4098j = str2;
                                            c0135m.f4104q = r3.f3575l;
                                            C0136n c0136n11 = new C0136n(c0135m);
                                            I iE11 = qVar.E(r3.f3566c, i8);
                                            r3.f3562Y = iE11;
                                            iE11.a(c0136n11);
                                            sparseArray.put(r3.f3566c, r3);
                                            dVar2 = dVar18;
                                            break;
                                        case 10:
                                            C0102e c0102eA = C0102e.a(new p044r.o(r3.a(r3.f3565b)));
                                            ArrayList arrayList3 = c0102eA.f2333a;
                                            r3.f3563Z = c0102eA.f2334b;
                                            str3 = c0102eA.f2344l;
                                            str7 = "video/avc";
                                            list3 = arrayList3;
                                            str2 = str3;
                                            list2 = list3;
                                            i5 = -1;
                                            i6 = -1;
                                            list5 = list2;
                                            if (r3.f3553O != null) {
                                                str2 = xVarC.f1914b;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z17 = r3.W;
                                            if (r3.f3560V) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i3111117 = (z17 ? 1 : 0) | i7;
                                            c0135m = new C0135m();
                                            zI = p037o.C.i(str7);
                                            d dVar19 = dVar7;
                                            Map map12 = f3594j0;
                                            if (zI) {
                                                c0135m.f4079B = r3.f3554P;
                                                c0135m.f4080C = r3.f3556R;
                                                c0135m.f4081D = i5;
                                                i8 = 1;
                                            } else if (p037o.C.l(str7)) {
                                                if (r3.f3580r == 0) {
                                                    i13 = r3.f3578p;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.m;
                                                    }
                                                    r3.f3578p = i13;
                                                    i14 = r3.f3579q;
                                                    if (i14 == -1) {
                                                        i14 = r3.f3576n;
                                                    }
                                                    r3.f3579q = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.f3578p;
                                                if (i10 != i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (r3.f3587y) {
                                                    if (r3.f3543E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i3111118 = r3.f3588z;
                                                    int i3111119 = r3.f3540B;
                                                    int i31111110 = r3.f3539A;
                                                    int i31111111 = r3.f3577o;
                                                    c0128f = new C0128f(i3111118, i3111119, i31111110, i31111111, i31111111, bArr);
                                                } else {
                                                    c0128f = null;
                                                }
                                                str4 = r3.f3564a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.f3581s == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                c0135m.f4107t = r3.m;
                                                c0135m.f4108u = r3.f3576n;
                                                c0135m.f4111x = f2;
                                                c0135m.f4110w = i11;
                                                c0135m.f4112y = r3.f3585w;
                                                c0135m.f4113z = r3.f3586x;
                                                c0135m.f4078A = c0128f;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.f3564a;
                                            if (str5 != null) {
                                                c0135m.f4090b = r3.f3564a;
                                            }
                                            c0135m.f4089a = Integer.toString(i31);
                                            c0135m.m = p037o.C.m(str7);
                                            c0135m.f4101n = i6;
                                            c0135m.f4092d = r3.f3561X;
                                            c0135m.f4093e = i3111117;
                                            c0135m.f4103p = list5;
                                            c0135m.f4098j = str2;
                                            c0135m.f4104q = r3.f3575l;
                                            C0136n c0136n12 = new C0136n(c0135m);
                                            I iE12 = qVar.E(r3.f3566c, i8);
                                            r3.f3562Y = iE12;
                                            iE12.a(c0136n12);
                                            sparseArray.put(r3.f3566c, r3);
                                            dVar2 = dVar19;
                                            break;
                                        case 11:
                                            qVar = qVar;
                                            dVar7 = dVar7;
                                            listN = S0.I.n(r3.a(str6));
                                            str7 = "application/vobsub";
                                            i5 = -1;
                                            list4 = listN;
                                            i6 = -1;
                                            list = list4;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.f3553O != null) {
                                                str2 = xVarC.f1914b;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z18 = r3.W;
                                            if (r3.f3560V) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i31111112 = (z18 ? 1 : 0) | i7;
                                            c0135m = new C0135m();
                                            zI = p037o.C.i(str7);
                                            d dVar110 = dVar7;
                                            Map map13 = f3594j0;
                                            if (zI) {
                                                c0135m.f4079B = r3.f3554P;
                                                c0135m.f4080C = r3.f3556R;
                                                c0135m.f4081D = i5;
                                                i8 = 1;
                                            } else if (p037o.C.l(str7)) {
                                                if (r3.f3580r == 0) {
                                                    i13 = r3.f3578p;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.m;
                                                    }
                                                    r3.f3578p = i13;
                                                    i14 = r3.f3579q;
                                                    if (i14 == -1) {
                                                        i14 = r3.f3576n;
                                                    }
                                                    r3.f3579q = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.f3578p;
                                                if (i10 != i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (r3.f3587y) {
                                                    if (r3.f3543E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i31111113 = r3.f3588z;
                                                    int i31111114 = r3.f3540B;
                                                    int i31111115 = r3.f3539A;
                                                    int i31111116 = r3.f3577o;
                                                    c0128f = new C0128f(i31111113, i31111114, i31111115, i31111116, i31111116, bArr);
                                                } else {
                                                    c0128f = null;
                                                }
                                                str4 = r3.f3564a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.f3581s == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                c0135m.f4107t = r3.m;
                                                c0135m.f4108u = r3.f3576n;
                                                c0135m.f4111x = f2;
                                                c0135m.f4110w = i11;
                                                c0135m.f4112y = r3.f3585w;
                                                c0135m.f4113z = r3.f3586x;
                                                c0135m.f4078A = c0128f;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.f3564a;
                                            if (str5 != null) {
                                                c0135m.f4090b = r3.f3564a;
                                            }
                                            c0135m.f4089a = Integer.toString(i31);
                                            c0135m.m = p037o.C.m(str7);
                                            c0135m.f4101n = i6;
                                            c0135m.f4092d = r3.f3561X;
                                            c0135m.f4093e = i31111112;
                                            c0135m.f4103p = list5;
                                            c0135m.f4098j = str2;
                                            c0135m.f4104q = r3.f3575l;
                                            C0136n c0136n13 = new C0136n(c0135m);
                                            I iE13 = qVar.E(r3.f3566c, i8);
                                            r3.f3562Y = iE13;
                                            iE13.a(c0136n13);
                                            sparseArray.put(r3.f3566c, r3);
                                            dVar2 = dVar110;
                                            break;
                                        case 12:
                                            qVar = qVar;
                                            dVar7 = dVar7;
                                            str7 = "audio/vnd.dts.hd";
                                            i5 = -1;
                                            list4 = null;
                                            i6 = -1;
                                            list = list4;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.f3553O != null) {
                                                str2 = xVarC.f1914b;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z19 = r3.W;
                                            if (r3.f3560V) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i31111117 = (z19 ? 1 : 0) | i7;
                                            c0135m = new C0135m();
                                            zI = p037o.C.i(str7);
                                            d dVar111 = dVar7;
                                            Map map14 = f3594j0;
                                            if (zI) {
                                                c0135m.f4079B = r3.f3554P;
                                                c0135m.f4080C = r3.f3556R;
                                                c0135m.f4081D = i5;
                                                i8 = 1;
                                            } else if (p037o.C.l(str7)) {
                                                if (r3.f3580r == 0) {
                                                    i13 = r3.f3578p;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.m;
                                                    }
                                                    r3.f3578p = i13;
                                                    i14 = r3.f3579q;
                                                    if (i14 == -1) {
                                                        i14 = r3.f3576n;
                                                    }
                                                    r3.f3579q = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.f3578p;
                                                if (i10 != i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (r3.f3587y) {
                                                    if (r3.f3543E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i31111118 = r3.f3588z;
                                                    int i31111119 = r3.f3540B;
                                                    int i311111110 = r3.f3539A;
                                                    int i311111111 = r3.f3577o;
                                                    c0128f = new C0128f(i31111118, i31111119, i311111110, i311111111, i311111111, bArr);
                                                } else {
                                                    c0128f = null;
                                                }
                                                str4 = r3.f3564a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.f3581s == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                c0135m.f4107t = r3.m;
                                                c0135m.f4108u = r3.f3576n;
                                                c0135m.f4111x = f2;
                                                c0135m.f4110w = i11;
                                                c0135m.f4112y = r3.f3585w;
                                                c0135m.f4113z = r3.f3586x;
                                                c0135m.f4078A = c0128f;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.f3564a;
                                            if (str5 != null) {
                                                c0135m.f4090b = r3.f3564a;
                                            }
                                            c0135m.f4089a = Integer.toString(i31);
                                            c0135m.m = p037o.C.m(str7);
                                            c0135m.f4101n = i6;
                                            c0135m.f4092d = r3.f3561X;
                                            c0135m.f4093e = i31111117;
                                            c0135m.f4103p = list5;
                                            c0135m.f4098j = str2;
                                            c0135m.f4104q = r3.f3575l;
                                            C0136n c0136n14 = new C0136n(c0135m);
                                            I iE14 = qVar.E(r3.f3566c, i8);
                                            r3.f3562Y = iE14;
                                            iE14.a(c0136n14);
                                            sparseArray.put(r3.f3566c, r3);
                                            dVar2 = dVar111;
                                            break;
                                        case 13:
                                            qVar = qVar;
                                            dVar7 = dVar7;
                                            List listSingletonList2 = Collections.singletonList(r3.a(str6));
                                            byte[] bArr10 = r3.f3574k;
                                            C0098a c0098aP = AbstractC0099b.p(new K(bArr10, bArr10.length), false);
                                            r3.f3556R = c0098aP.f2295b;
                                            r3.f3554P = c0098aP.f2296c;
                                            str7 = "audio/mp4a-latm";
                                            str2 = c0098aP.f2294a;
                                            i6 = -1;
                                            list6 = listSingletonList2;
                                            list5 = list6;
                                            i5 = -1;
                                            if (r3.f3553O != null) {
                                                str2 = xVarC.f1914b;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z110 = r3.W;
                                            if (r3.f3560V) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i311111112 = (z110 ? 1 : 0) | i7;
                                            c0135m = new C0135m();
                                            zI = p037o.C.i(str7);
                                            d dVar112 = dVar7;
                                            Map map15 = f3594j0;
                                            if (zI) {
                                                c0135m.f4079B = r3.f3554P;
                                                c0135m.f4080C = r3.f3556R;
                                                c0135m.f4081D = i5;
                                                i8 = 1;
                                            } else if (p037o.C.l(str7)) {
                                                if (r3.f3580r == 0) {
                                                    i13 = r3.f3578p;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.m;
                                                    }
                                                    r3.f3578p = i13;
                                                    i14 = r3.f3579q;
                                                    if (i14 == -1) {
                                                        i14 = r3.f3576n;
                                                    }
                                                    r3.f3579q = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.f3578p;
                                                if (i10 != i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (r3.f3587y) {
                                                    if (r3.f3543E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i311111113 = r3.f3588z;
                                                    int i311111114 = r3.f3540B;
                                                    int i311111115 = r3.f3539A;
                                                    int i311111116 = r3.f3577o;
                                                    c0128f = new C0128f(i311111113, i311111114, i311111115, i311111116, i311111116, bArr);
                                                } else {
                                                    c0128f = null;
                                                }
                                                str4 = r3.f3564a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.f3581s == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                c0135m.f4107t = r3.m;
                                                c0135m.f4108u = r3.f3576n;
                                                c0135m.f4111x = f2;
                                                c0135m.f4110w = i11;
                                                c0135m.f4112y = r3.f3585w;
                                                c0135m.f4113z = r3.f3586x;
                                                c0135m.f4078A = c0128f;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.f3564a;
                                            if (str5 != null) {
                                                c0135m.f4090b = r3.f3564a;
                                            }
                                            c0135m.f4089a = Integer.toString(i31);
                                            c0135m.m = p037o.C.m(str7);
                                            c0135m.f4101n = i6;
                                            c0135m.f4092d = r3.f3561X;
                                            c0135m.f4093e = i311111112;
                                            c0135m.f4103p = list5;
                                            c0135m.f4098j = str2;
                                            c0135m.f4104q = r3.f3575l;
                                            C0136n c0136n15 = new C0136n(c0135m);
                                            I iE15 = qVar.E(r3.f3566c, i8);
                                            r3.f3562Y = iE15;
                                            iE15.a(c0136n15);
                                            sparseArray.put(r3.f3566c, r3);
                                            dVar2 = dVar112;
                                            break;
                                        case 14:
                                            qVar = qVar;
                                            dVar7 = dVar7;
                                            str7 = "audio/ac3";
                                            i5 = -1;
                                            list4 = null;
                                            i6 = -1;
                                            list = list4;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.f3553O != null) {
                                                str2 = xVarC.f1914b;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z111 = r3.W;
                                            if (r3.f3560V) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i311111117 = (z111 ? 1 : 0) | i7;
                                            c0135m = new C0135m();
                                            zI = p037o.C.i(str7);
                                            d dVar113 = dVar7;
                                            Map map16 = f3594j0;
                                            if (zI) {
                                                c0135m.f4079B = r3.f3554P;
                                                c0135m.f4080C = r3.f3556R;
                                                c0135m.f4081D = i5;
                                                i8 = 1;
                                            } else if (p037o.C.l(str7)) {
                                                if (r3.f3580r == 0) {
                                                    i13 = r3.f3578p;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.m;
                                                    }
                                                    r3.f3578p = i13;
                                                    i14 = r3.f3579q;
                                                    if (i14 == -1) {
                                                        i14 = r3.f3576n;
                                                    }
                                                    r3.f3579q = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.f3578p;
                                                if (i10 != i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (r3.f3587y) {
                                                    if (r3.f3543E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i311111118 = r3.f3588z;
                                                    int i311111119 = r3.f3540B;
                                                    int i3111111110 = r3.f3539A;
                                                    int i3111111111 = r3.f3577o;
                                                    c0128f = new C0128f(i311111118, i311111119, i3111111110, i3111111111, i3111111111, bArr);
                                                } else {
                                                    c0128f = null;
                                                }
                                                str4 = r3.f3564a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.f3581s == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                c0135m.f4107t = r3.m;
                                                c0135m.f4108u = r3.f3576n;
                                                c0135m.f4111x = f2;
                                                c0135m.f4110w = i11;
                                                c0135m.f4112y = r3.f3585w;
                                                c0135m.f4113z = r3.f3586x;
                                                c0135m.f4078A = c0128f;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.f3564a;
                                            if (str5 != null) {
                                                c0135m.f4090b = r3.f3564a;
                                            }
                                            c0135m.f4089a = Integer.toString(i31);
                                            c0135m.m = p037o.C.m(str7);
                                            c0135m.f4101n = i6;
                                            c0135m.f4092d = r3.f3561X;
                                            c0135m.f4093e = i311111117;
                                            c0135m.f4103p = list5;
                                            c0135m.f4098j = str2;
                                            c0135m.f4104q = r3.f3575l;
                                            C0136n c0136n16 = new C0136n(c0135m);
                                            I iE16 = qVar.E(r3.f3566c, i8);
                                            r3.f3562Y = iE16;
                                            iE16.a(c0136n16);
                                            sparseArray.put(r3.f3566c, r3);
                                            dVar2 = dVar113;
                                            break;
                                        case 15:
                                        case 21:
                                            qVar = qVar;
                                            dVar7 = dVar7;
                                            str7 = "audio/vnd.dts";
                                            i5 = -1;
                                            list4 = null;
                                            i6 = -1;
                                            list = list4;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.f3553O != null) {
                                                str2 = xVarC.f1914b;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z112 = r3.W;
                                            if (r3.f3560V) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i3111111112 = (z112 ? 1 : 0) | i7;
                                            c0135m = new C0135m();
                                            zI = p037o.C.i(str7);
                                            d dVar114 = dVar7;
                                            Map map17 = f3594j0;
                                            if (zI) {
                                                c0135m.f4079B = r3.f3554P;
                                                c0135m.f4080C = r3.f3556R;
                                                c0135m.f4081D = i5;
                                                i8 = 1;
                                            } else if (p037o.C.l(str7)) {
                                                if (r3.f3580r == 0) {
                                                    i13 = r3.f3578p;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.m;
                                                    }
                                                    r3.f3578p = i13;
                                                    i14 = r3.f3579q;
                                                    if (i14 == -1) {
                                                        i14 = r3.f3576n;
                                                    }
                                                    r3.f3579q = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.f3578p;
                                                if (i10 != i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (r3.f3587y) {
                                                    if (r3.f3543E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i3111111113 = r3.f3588z;
                                                    int i3111111114 = r3.f3540B;
                                                    int i3111111115 = r3.f3539A;
                                                    int i3111111116 = r3.f3577o;
                                                    c0128f = new C0128f(i3111111113, i3111111114, i3111111115, i3111111116, i3111111116, bArr);
                                                } else {
                                                    c0128f = null;
                                                }
                                                str4 = r3.f3564a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.f3581s == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                c0135m.f4107t = r3.m;
                                                c0135m.f4108u = r3.f3576n;
                                                c0135m.f4111x = f2;
                                                c0135m.f4110w = i11;
                                                c0135m.f4112y = r3.f3585w;
                                                c0135m.f4113z = r3.f3586x;
                                                c0135m.f4078A = c0128f;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.f3564a;
                                            if (str5 != null) {
                                                c0135m.f4090b = r3.f3564a;
                                            }
                                            c0135m.f4089a = Integer.toString(i31);
                                            c0135m.m = p037o.C.m(str7);
                                            c0135m.f4101n = i6;
                                            c0135m.f4092d = r3.f3561X;
                                            c0135m.f4093e = i3111111112;
                                            c0135m.f4103p = list5;
                                            c0135m.f4098j = str2;
                                            c0135m.f4104q = r3.f3575l;
                                            C0136n c0136n17 = new C0136n(c0135m);
                                            I iE17 = qVar.E(r3.f3566c, i8);
                                            r3.f3562Y = iE17;
                                            iE17.a(c0136n17);
                                            sparseArray.put(r3.f3566c, r3);
                                            dVar2 = dVar114;
                                            break;
                                        case 16:
                                            qVar = qVar;
                                            dVar7 = dVar7;
                                            str7 = "video/av01";
                                            i5 = -1;
                                            list4 = null;
                                            i6 = -1;
                                            list = list4;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.f3553O != null) {
                                                str2 = xVarC.f1914b;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z113 = r3.W;
                                            if (r3.f3560V) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i3111111117 = (z113 ? 1 : 0) | i7;
                                            c0135m = new C0135m();
                                            zI = p037o.C.i(str7);
                                            d dVar115 = dVar7;
                                            Map map18 = f3594j0;
                                            if (zI) {
                                                c0135m.f4079B = r3.f3554P;
                                                c0135m.f4080C = r3.f3556R;
                                                c0135m.f4081D = i5;
                                                i8 = 1;
                                            } else if (p037o.C.l(str7)) {
                                                if (r3.f3580r == 0) {
                                                    i13 = r3.f3578p;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.m;
                                                    }
                                                    r3.f3578p = i13;
                                                    i14 = r3.f3579q;
                                                    if (i14 == -1) {
                                                        i14 = r3.f3576n;
                                                    }
                                                    r3.f3579q = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.f3578p;
                                                if (i10 != i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (r3.f3587y) {
                                                    if (r3.f3543E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i3111111118 = r3.f3588z;
                                                    int i3111111119 = r3.f3540B;
                                                    int i31111111110 = r3.f3539A;
                                                    int i31111111111 = r3.f3577o;
                                                    c0128f = new C0128f(i3111111118, i3111111119, i31111111110, i31111111111, i31111111111, bArr);
                                                } else {
                                                    c0128f = null;
                                                }
                                                str4 = r3.f3564a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.f3581s == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                c0135m.f4107t = r3.m;
                                                c0135m.f4108u = r3.f3576n;
                                                c0135m.f4111x = f2;
                                                c0135m.f4110w = i11;
                                                c0135m.f4112y = r3.f3585w;
                                                c0135m.f4113z = r3.f3586x;
                                                c0135m.f4078A = c0128f;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.f3564a;
                                            if (str5 != null) {
                                                c0135m.f4090b = r3.f3564a;
                                            }
                                            c0135m.f4089a = Integer.toString(i31);
                                            c0135m.m = p037o.C.m(str7);
                                            c0135m.f4101n = i6;
                                            c0135m.f4092d = r3.f3561X;
                                            c0135m.f4093e = i3111111117;
                                            c0135m.f4103p = list5;
                                            c0135m.f4098j = str2;
                                            c0135m.f4104q = r3.f3575l;
                                            C0136n c0136n18 = new C0136n(c0135m);
                                            I iE18 = qVar.E(r3.f3566c, i8);
                                            r3.f3562Y = iE18;
                                            iE18.a(c0136n18);
                                            sparseArray.put(r3.f3566c, r3);
                                            dVar2 = dVar115;
                                            break;
                                        case 17:
                                            qVar = qVar;
                                            dVar7 = dVar7;
                                            str7 = "video/x-vnd.on2.vp8";
                                            i5 = -1;
                                            list4 = null;
                                            i6 = -1;
                                            list = list4;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.f3553O != null) {
                                                str2 = xVarC.f1914b;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z114 = r3.W;
                                            if (r3.f3560V) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i31111111112 = (z114 ? 1 : 0) | i7;
                                            c0135m = new C0135m();
                                            zI = p037o.C.i(str7);
                                            d dVar116 = dVar7;
                                            Map map19 = f3594j0;
                                            if (zI) {
                                                c0135m.f4079B = r3.f3554P;
                                                c0135m.f4080C = r3.f3556R;
                                                c0135m.f4081D = i5;
                                                i8 = 1;
                                            } else if (p037o.C.l(str7)) {
                                                if (r3.f3580r == 0) {
                                                    i13 = r3.f3578p;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.m;
                                                    }
                                                    r3.f3578p = i13;
                                                    i14 = r3.f3579q;
                                                    if (i14 == -1) {
                                                        i14 = r3.f3576n;
                                                    }
                                                    r3.f3579q = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.f3578p;
                                                if (i10 != i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (r3.f3587y) {
                                                    if (r3.f3543E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i31111111113 = r3.f3588z;
                                                    int i31111111114 = r3.f3540B;
                                                    int i31111111115 = r3.f3539A;
                                                    int i31111111116 = r3.f3577o;
                                                    c0128f = new C0128f(i31111111113, i31111111114, i31111111115, i31111111116, i31111111116, bArr);
                                                } else {
                                                    c0128f = null;
                                                }
                                                str4 = r3.f3564a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.f3581s == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                c0135m.f4107t = r3.m;
                                                c0135m.f4108u = r3.f3576n;
                                                c0135m.f4111x = f2;
                                                c0135m.f4110w = i11;
                                                c0135m.f4112y = r3.f3585w;
                                                c0135m.f4113z = r3.f3586x;
                                                c0135m.f4078A = c0128f;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.f3564a;
                                            if (str5 != null) {
                                                c0135m.f4090b = r3.f3564a;
                                            }
                                            c0135m.f4089a = Integer.toString(i31);
                                            c0135m.m = p037o.C.m(str7);
                                            c0135m.f4101n = i6;
                                            c0135m.f4092d = r3.f3561X;
                                            c0135m.f4093e = i31111111112;
                                            c0135m.f4103p = list5;
                                            c0135m.f4098j = str2;
                                            c0135m.f4104q = r3.f3575l;
                                            C0136n c0136n19 = new C0136n(c0135m);
                                            I iE19 = qVar.E(r3.f3566c, i8);
                                            r3.f3562Y = iE19;
                                            iE19.a(c0136n19);
                                            sparseArray.put(r3.f3566c, r3);
                                            dVar2 = dVar116;
                                            break;
                                        case 18:
                                            qVar = qVar;
                                            dVar7 = dVar7;
                                            str7 = "video/x-vnd.on2.vp9";
                                            i5 = -1;
                                            list4 = null;
                                            i6 = -1;
                                            list = list4;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.f3553O != null) {
                                                str2 = xVarC.f1914b;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z115 = r3.W;
                                            if (r3.f3560V) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i31111111117 = (z115 ? 1 : 0) | i7;
                                            c0135m = new C0135m();
                                            zI = p037o.C.i(str7);
                                            d dVar117 = dVar7;
                                            Map map110 = f3594j0;
                                            if (zI) {
                                                c0135m.f4079B = r3.f3554P;
                                                c0135m.f4080C = r3.f3556R;
                                                c0135m.f4081D = i5;
                                                i8 = 1;
                                            } else if (p037o.C.l(str7)) {
                                                if (r3.f3580r == 0) {
                                                    i13 = r3.f3578p;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.m;
                                                    }
                                                    r3.f3578p = i13;
                                                    i14 = r3.f3579q;
                                                    if (i14 == -1) {
                                                        i14 = r3.f3576n;
                                                    }
                                                    r3.f3579q = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.f3578p;
                                                if (i10 != i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (r3.f3587y) {
                                                    if (r3.f3543E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i31111111118 = r3.f3588z;
                                                    int i31111111119 = r3.f3540B;
                                                    int i311111111110 = r3.f3539A;
                                                    int i311111111111 = r3.f3577o;
                                                    c0128f = new C0128f(i31111111118, i31111111119, i311111111110, i311111111111, i311111111111, bArr);
                                                } else {
                                                    c0128f = null;
                                                }
                                                str4 = r3.f3564a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.f3581s == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                c0135m.f4107t = r3.m;
                                                c0135m.f4108u = r3.f3576n;
                                                c0135m.f4111x = f2;
                                                c0135m.f4110w = i11;
                                                c0135m.f4112y = r3.f3585w;
                                                c0135m.f4113z = r3.f3586x;
                                                c0135m.f4078A = c0128f;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.f3564a;
                                            if (str5 != null) {
                                                c0135m.f4090b = r3.f3564a;
                                            }
                                            c0135m.f4089a = Integer.toString(i31);
                                            c0135m.m = p037o.C.m(str7);
                                            c0135m.f4101n = i6;
                                            c0135m.f4092d = r3.f3561X;
                                            c0135m.f4093e = i31111111117;
                                            c0135m.f4103p = list5;
                                            c0135m.f4098j = str2;
                                            c0135m.f4104q = r3.f3575l;
                                            C0136n c0136n110 = new C0136n(c0135m);
                                            I iE110 = qVar.E(r3.f3566c, i8);
                                            r3.f3562Y = iE110;
                                            iE110.a(c0136n110);
                                            sparseArray.put(r3.f3566c, r3);
                                            dVar2 = dVar117;
                                            break;
                                        case 19:
                                            qVar = qVar;
                                            dVar7 = dVar7;
                                            str7 = "application/pgs";
                                            i5 = -1;
                                            list4 = null;
                                            i6 = -1;
                                            list = list4;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.f3553O != null) {
                                                str2 = xVarC.f1914b;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z116 = r3.W;
                                            if (r3.f3560V) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i311111111112 = (z116 ? 1 : 0) | i7;
                                            c0135m = new C0135m();
                                            zI = p037o.C.i(str7);
                                            d dVar118 = dVar7;
                                            Map map111 = f3594j0;
                                            if (zI) {
                                                c0135m.f4079B = r3.f3554P;
                                                c0135m.f4080C = r3.f3556R;
                                                c0135m.f4081D = i5;
                                                i8 = 1;
                                            } else if (p037o.C.l(str7)) {
                                                if (r3.f3580r == 0) {
                                                    i13 = r3.f3578p;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.m;
                                                    }
                                                    r3.f3578p = i13;
                                                    i14 = r3.f3579q;
                                                    if (i14 == -1) {
                                                        i14 = r3.f3576n;
                                                    }
                                                    r3.f3579q = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.f3578p;
                                                if (i10 != i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (r3.f3587y) {
                                                    if (r3.f3543E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i311111111113 = r3.f3588z;
                                                    int i311111111114 = r3.f3540B;
                                                    int i311111111115 = r3.f3539A;
                                                    int i311111111116 = r3.f3577o;
                                                    c0128f = new C0128f(i311111111113, i311111111114, i311111111115, i311111111116, i311111111116, bArr);
                                                } else {
                                                    c0128f = null;
                                                }
                                                str4 = r3.f3564a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.f3581s == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                c0135m.f4107t = r3.m;
                                                c0135m.f4108u = r3.f3576n;
                                                c0135m.f4111x = f2;
                                                c0135m.f4110w = i11;
                                                c0135m.f4112y = r3.f3585w;
                                                c0135m.f4113z = r3.f3586x;
                                                c0135m.f4078A = c0128f;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.f3564a;
                                            if (str5 != null) {
                                                c0135m.f4090b = r3.f3564a;
                                            }
                                            c0135m.f4089a = Integer.toString(i31);
                                            c0135m.m = p037o.C.m(str7);
                                            c0135m.f4101n = i6;
                                            c0135m.f4092d = r3.f3561X;
                                            c0135m.f4093e = i311111111112;
                                            c0135m.f4103p = list5;
                                            c0135m.f4098j = str2;
                                            c0135m.f4104q = r3.f3575l;
                                            C0136n c0136n111 = new C0136n(c0135m);
                                            I iE111 = qVar.E(r3.f3566c, i8);
                                            r3.f3562Y = iE111;
                                            iE111.a(c0136n111);
                                            sparseArray.put(r3.f3566c, r3);
                                            dVar2 = dVar118;
                                            break;
                                        case 20:
                                            qVar = qVar;
                                            dVar7 = dVar7;
                                            i5 = -1;
                                            list4 = null;
                                            i6 = -1;
                                            list = list4;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.f3553O != null) {
                                                str2 = xVarC.f1914b;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z117 = r3.W;
                                            if (r3.f3560V) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i311111111117 = (z117 ? 1 : 0) | i7;
                                            c0135m = new C0135m();
                                            zI = p037o.C.i(str7);
                                            d dVar119 = dVar7;
                                            Map map112 = f3594j0;
                                            if (zI) {
                                                c0135m.f4079B = r3.f3554P;
                                                c0135m.f4080C = r3.f3556R;
                                                c0135m.f4081D = i5;
                                                i8 = 1;
                                            } else if (p037o.C.l(str7)) {
                                                if (r3.f3580r == 0) {
                                                    i13 = r3.f3578p;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.m;
                                                    }
                                                    r3.f3578p = i13;
                                                    i14 = r3.f3579q;
                                                    if (i14 == -1) {
                                                        i14 = r3.f3576n;
                                                    }
                                                    r3.f3579q = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.f3578p;
                                                if (i10 != i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (r3.f3587y) {
                                                    if (r3.f3543E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i311111111118 = r3.f3588z;
                                                    int i311111111119 = r3.f3540B;
                                                    int i3111111111110 = r3.f3539A;
                                                    int i3111111111111 = r3.f3577o;
                                                    c0128f = new C0128f(i311111111118, i311111111119, i3111111111110, i3111111111111, i3111111111111, bArr);
                                                } else {
                                                    c0128f = null;
                                                }
                                                str4 = r3.f3564a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.f3581s == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                c0135m.f4107t = r3.m;
                                                c0135m.f4108u = r3.f3576n;
                                                c0135m.f4111x = f2;
                                                c0135m.f4110w = i11;
                                                c0135m.f4112y = r3.f3585w;
                                                c0135m.f4113z = r3.f3586x;
                                                c0135m.f4078A = c0128f;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.f3564a;
                                            if (str5 != null) {
                                                c0135m.f4090b = r3.f3564a;
                                            }
                                            c0135m.f4089a = Integer.toString(i31);
                                            c0135m.m = p037o.C.m(str7);
                                            c0135m.f4101n = i6;
                                            c0135m.f4092d = r3.f3561X;
                                            c0135m.f4093e = i311111111117;
                                            c0135m.f4103p = list5;
                                            c0135m.f4098j = str2;
                                            c0135m.f4104q = r3.f3575l;
                                            C0136n c0136n112 = new C0136n(c0135m);
                                            I iE112 = qVar.E(r3.f3566c, i8);
                                            r3.f3562Y = iE112;
                                            iE112.a(c0136n112);
                                            sparseArray.put(r3.f3566c, r3);
                                            dVar2 = dVar119;
                                            break;
                                        case 22:
                                            qVar = qVar;
                                            dVar7 = dVar7;
                                            if (r3.f3555Q == 32) {
                                                str7 = "audio/raw";
                                                i5 = 4;
                                            } else {
                                                k.w("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + r3.f3555Q + ". Setting mimeType to audio/x-unknown");
                                                str7 = "audio/x-unknown";
                                                i5 = -1;
                                            }
                                            list4 = null;
                                            i6 = -1;
                                            list = list4;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.f3553O != null) {
                                                str2 = xVarC.f1914b;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z118 = r3.W;
                                            if (r3.f3560V) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i3111111111112 = (z118 ? 1 : 0) | i7;
                                            c0135m = new C0135m();
                                            zI = p037o.C.i(str7);
                                            d dVar1110 = dVar7;
                                            Map map113 = f3594j0;
                                            if (zI) {
                                                c0135m.f4079B = r3.f3554P;
                                                c0135m.f4080C = r3.f3556R;
                                                c0135m.f4081D = i5;
                                                i8 = 1;
                                            } else if (p037o.C.l(str7)) {
                                                if (r3.f3580r == 0) {
                                                    i13 = r3.f3578p;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.m;
                                                    }
                                                    r3.f3578p = i13;
                                                    i14 = r3.f3579q;
                                                    if (i14 == -1) {
                                                        i14 = r3.f3576n;
                                                    }
                                                    r3.f3579q = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.f3578p;
                                                if (i10 != i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (r3.f3587y) {
                                                    if (r3.f3543E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i3111111111113 = r3.f3588z;
                                                    int i3111111111114 = r3.f3540B;
                                                    int i3111111111115 = r3.f3539A;
                                                    int i3111111111116 = r3.f3577o;
                                                    c0128f = new C0128f(i3111111111113, i3111111111114, i3111111111115, i3111111111116, i3111111111116, bArr);
                                                } else {
                                                    c0128f = null;
                                                }
                                                str4 = r3.f3564a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.f3581s == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                c0135m.f4107t = r3.m;
                                                c0135m.f4108u = r3.f3576n;
                                                c0135m.f4111x = f2;
                                                c0135m.f4110w = i11;
                                                c0135m.f4112y = r3.f3585w;
                                                c0135m.f4113z = r3.f3586x;
                                                c0135m.f4078A = c0128f;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.f3564a;
                                            if (str5 != null) {
                                                c0135m.f4090b = r3.f3564a;
                                            }
                                            c0135m.f4089a = Integer.toString(i31);
                                            c0135m.m = p037o.C.m(str7);
                                            c0135m.f4101n = i6;
                                            c0135m.f4092d = r3.f3561X;
                                            c0135m.f4093e = i3111111111112;
                                            c0135m.f4103p = list5;
                                            c0135m.f4098j = str2;
                                            c0135m.f4104q = r3.f3575l;
                                            C0136n c0136n113 = new C0136n(c0135m);
                                            I iE113 = qVar.E(r3.f3566c, i8);
                                            r3.f3562Y = iE113;
                                            iE113.a(c0136n113);
                                            sparseArray.put(r3.f3566c, r3);
                                            dVar2 = dVar1110;
                                            break;
                                        case 23:
                                            qVar = qVar;
                                            dVar7 = dVar7;
                                            int i52 = r3.f3555Q;
                                            if (i52 == 8) {
                                                str7 = "audio/raw";
                                                i5 = 3;
                                            } else {
                                                if (i52 == 16) {
                                                    i5 = 268435456;
                                                } else if (i52 == 24) {
                                                    i5 = 1342177280;
                                                } else if (i52 == 32) {
                                                    i5 = 1610612736;
                                                } else {
                                                    k.w("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + r3.f3555Q + ". Setting mimeType to audio/x-unknown");
                                                    str7 = "audio/x-unknown";
                                                    i5 = -1;
                                                }
                                                str7 = "audio/raw";
                                            }
                                            list4 = null;
                                            i6 = -1;
                                            list = list4;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.f3553O != null) {
                                                str2 = xVarC.f1914b;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z119 = r3.W;
                                            if (r3.f3560V) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i3111111111117 = (z119 ? 1 : 0) | i7;
                                            c0135m = new C0135m();
                                            zI = p037o.C.i(str7);
                                            d dVar1111 = dVar7;
                                            Map map114 = f3594j0;
                                            if (zI) {
                                                c0135m.f4079B = r3.f3554P;
                                                c0135m.f4080C = r3.f3556R;
                                                c0135m.f4081D = i5;
                                                i8 = 1;
                                            } else if (p037o.C.l(str7)) {
                                                if (r3.f3580r == 0) {
                                                    i13 = r3.f3578p;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.m;
                                                    }
                                                    r3.f3578p = i13;
                                                    i14 = r3.f3579q;
                                                    if (i14 == -1) {
                                                        i14 = r3.f3576n;
                                                    }
                                                    r3.f3579q = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.f3578p;
                                                if (i10 != i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (r3.f3587y) {
                                                    if (r3.f3543E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i3111111111118 = r3.f3588z;
                                                    int i3111111111119 = r3.f3540B;
                                                    int i31111111111110 = r3.f3539A;
                                                    int i31111111111111 = r3.f3577o;
                                                    c0128f = new C0128f(i3111111111118, i3111111111119, i31111111111110, i31111111111111, i31111111111111, bArr);
                                                } else {
                                                    c0128f = null;
                                                }
                                                str4 = r3.f3564a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.f3581s == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                c0135m.f4107t = r3.m;
                                                c0135m.f4108u = r3.f3576n;
                                                c0135m.f4111x = f2;
                                                c0135m.f4110w = i11;
                                                c0135m.f4112y = r3.f3585w;
                                                c0135m.f4113z = r3.f3586x;
                                                c0135m.f4078A = c0128f;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.f3564a;
                                            if (str5 != null) {
                                                c0135m.f4090b = r3.f3564a;
                                            }
                                            c0135m.f4089a = Integer.toString(i31);
                                            c0135m.m = p037o.C.m(str7);
                                            c0135m.f4101n = i6;
                                            c0135m.f4092d = r3.f3561X;
                                            c0135m.f4093e = i3111111111117;
                                            c0135m.f4103p = list5;
                                            c0135m.f4098j = str2;
                                            c0135m.f4104q = r3.f3575l;
                                            C0136n c0136n114 = new C0136n(c0135m);
                                            I iE114 = qVar.E(r3.f3566c, i8);
                                            r3.f3562Y = iE114;
                                            iE114.a(c0136n114);
                                            sparseArray.put(r3.f3566c, r3);
                                            dVar2 = dVar1111;
                                            break;
                                        case 24:
                                            qVar = qVar;
                                            dVar7 = dVar7;
                                            iY = w.y(r3.f3555Q);
                                            if (iY == 0) {
                                                k.w("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + r3.f3555Q + ". Setting mimeType to audio/x-unknown");
                                                str7 = "audio/x-unknown";
                                                i5 = -1;
                                                list4 = null;
                                                i6 = -1;
                                                list = list4;
                                                str2 = null;
                                                list5 = list;
                                                if (r3.f3553O != null) {
                                                    str2 = xVarC.f1914b;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z1110 = r3.W;
                                                if (r3.f3560V) {
                                                    i7 = 2;
                                                } else {
                                                    i7 = 0;
                                                }
                                                int i31111111111112 = (z1110 ? 1 : 0) | i7;
                                                c0135m = new C0135m();
                                                zI = p037o.C.i(str7);
                                                d dVar1112 = dVar7;
                                                Map map115 = f3594j0;
                                                if (zI) {
                                                    c0135m.f4079B = r3.f3554P;
                                                    c0135m.f4080C = r3.f3556R;
                                                    c0135m.f4081D = i5;
                                                    i8 = 1;
                                                } else if (p037o.C.l(str7)) {
                                                    if (r3.f3580r == 0) {
                                                        i13 = r3.f3578p;
                                                        i9 = -1;
                                                        if (i13 == -1) {
                                                            i13 = r3.m;
                                                        }
                                                        r3.f3578p = i13;
                                                        i14 = r3.f3579q;
                                                        if (i14 == -1) {
                                                            i14 = r3.f3576n;
                                                        }
                                                        r3.f3579q = i14;
                                                    } else {
                                                        i9 = -1;
                                                    }
                                                    i10 = r3.f3578p;
                                                    if (i10 != i9) {
                                                        f2 = -1.0f;
                                                    } else {
                                                        f2 = -1.0f;
                                                    }
                                                    if (r3.f3587y) {
                                                        if (r3.f3543E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i31111111111113 = r3.f3588z;
                                                        int i31111111111114 = r3.f3540B;
                                                        int i31111111111115 = r3.f3539A;
                                                        int i31111111111116 = r3.f3577o;
                                                        c0128f = new C0128f(i31111111111113, i31111111111114, i31111111111115, i31111111111116, i31111111111116, bArr);
                                                    } else {
                                                        c0128f = null;
                                                    }
                                                    str4 = r3.f3564a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r3.f3581s == 0) {
                                                        i11 = iIntValue;
                                                    } else {
                                                        i11 = iIntValue;
                                                    }
                                                    c0135m.f4107t = r3.m;
                                                    c0135m.f4108u = r3.f3576n;
                                                    c0135m.f4111x = f2;
                                                    c0135m.f4110w = i11;
                                                    c0135m.f4112y = r3.f3585w;
                                                    c0135m.f4113z = r3.f3586x;
                                                    c0135m.f4078A = c0128f;
                                                    i8 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i8 = 3;
                                                }
                                                str5 = r3.f3564a;
                                                if (str5 != null) {
                                                    c0135m.f4090b = r3.f3564a;
                                                }
                                                c0135m.f4089a = Integer.toString(i31);
                                                c0135m.m = p037o.C.m(str7);
                                                c0135m.f4101n = i6;
                                                c0135m.f4092d = r3.f3561X;
                                                c0135m.f4093e = i31111111111112;
                                                c0135m.f4103p = list5;
                                                c0135m.f4098j = str2;
                                                c0135m.f4104q = r3.f3575l;
                                                C0136n c0136n115 = new C0136n(c0135m);
                                                I iE115 = qVar.E(r3.f3566c, i8);
                                                r3.f3562Y = iE115;
                                                iE115.a(c0136n115);
                                                sparseArray.put(r3.f3566c, r3);
                                                dVar2 = dVar1112;
                                            }
                                            i5 = iY;
                                            str7 = "audio/raw";
                                            list4 = null;
                                            i6 = -1;
                                            list = list4;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.f3553O != null) {
                                                str2 = xVarC.f1914b;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z1111 = r3.W;
                                            if (r3.f3560V) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i31111111111117 = (z1111 ? 1 : 0) | i7;
                                            c0135m = new C0135m();
                                            zI = p037o.C.i(str7);
                                            d dVar1113 = dVar7;
                                            Map map116 = f3594j0;
                                            if (zI) {
                                                c0135m.f4079B = r3.f3554P;
                                                c0135m.f4080C = r3.f3556R;
                                                c0135m.f4081D = i5;
                                                i8 = 1;
                                            } else if (p037o.C.l(str7)) {
                                                if (r3.f3580r == 0) {
                                                    i13 = r3.f3578p;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.m;
                                                    }
                                                    r3.f3578p = i13;
                                                    i14 = r3.f3579q;
                                                    if (i14 == -1) {
                                                        i14 = r3.f3576n;
                                                    }
                                                    r3.f3579q = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.f3578p;
                                                if (i10 != i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (r3.f3587y) {
                                                    if (r3.f3543E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i31111111111118 = r3.f3588z;
                                                    int i31111111111119 = r3.f3540B;
                                                    int i311111111111110 = r3.f3539A;
                                                    int i311111111111111 = r3.f3577o;
                                                    c0128f = new C0128f(i31111111111118, i31111111111119, i311111111111110, i311111111111111, i311111111111111, bArr);
                                                } else {
                                                    c0128f = null;
                                                }
                                                str4 = r3.f3564a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.f3581s == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                c0135m.f4107t = r3.m;
                                                c0135m.f4108u = r3.f3576n;
                                                c0135m.f4111x = f2;
                                                c0135m.f4110w = i11;
                                                c0135m.f4112y = r3.f3585w;
                                                c0135m.f4113z = r3.f3586x;
                                                c0135m.f4078A = c0128f;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.f3564a;
                                            if (str5 != null) {
                                                c0135m.f4090b = r3.f3564a;
                                            }
                                            c0135m.f4089a = Integer.toString(i31);
                                            c0135m.m = p037o.C.m(str7);
                                            c0135m.f4101n = i6;
                                            c0135m.f4092d = r3.f3561X;
                                            c0135m.f4093e = i31111111111117;
                                            c0135m.f4103p = list5;
                                            c0135m.f4098j = str2;
                                            c0135m.f4104q = r3.f3575l;
                                            C0136n c0136n116 = new C0136n(c0135m);
                                            I iE116 = qVar.E(r3.f3566c, i8);
                                            r3.f3562Y = iE116;
                                            iE116.a(c0136n116);
                                            sparseArray.put(r3.f3566c, r3);
                                            dVar2 = dVar1113;
                                            break;
                                        case 25:
                                            qVar = qVar;
                                            dVar7 = dVar7;
                                            listN = S0.I.o(f3590f0, r3.a(str6));
                                            str7 = "text/x-ssa";
                                            i5 = -1;
                                            list4 = listN;
                                            i6 = -1;
                                            list = list4;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.f3553O != null) {
                                                str2 = xVarC.f1914b;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z1112 = r3.W;
                                            if (r3.f3560V) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i311111111111112 = (z1112 ? 1 : 0) | i7;
                                            c0135m = new C0135m();
                                            zI = p037o.C.i(str7);
                                            d dVar1114 = dVar7;
                                            Map map117 = f3594j0;
                                            if (zI) {
                                                c0135m.f4079B = r3.f3554P;
                                                c0135m.f4080C = r3.f3556R;
                                                c0135m.f4081D = i5;
                                                i8 = 1;
                                            } else if (p037o.C.l(str7)) {
                                                if (r3.f3580r == 0) {
                                                    i13 = r3.f3578p;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.m;
                                                    }
                                                    r3.f3578p = i13;
                                                    i14 = r3.f3579q;
                                                    if (i14 == -1) {
                                                        i14 = r3.f3576n;
                                                    }
                                                    r3.f3579q = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.f3578p;
                                                if (i10 != i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (r3.f3587y) {
                                                    if (r3.f3543E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i311111111111113 = r3.f3588z;
                                                    int i311111111111114 = r3.f3540B;
                                                    int i311111111111115 = r3.f3539A;
                                                    int i311111111111116 = r3.f3577o;
                                                    c0128f = new C0128f(i311111111111113, i311111111111114, i311111111111115, i311111111111116, i311111111111116, bArr);
                                                } else {
                                                    c0128f = null;
                                                }
                                                str4 = r3.f3564a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.f3581s == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                c0135m.f4107t = r3.m;
                                                c0135m.f4108u = r3.f3576n;
                                                c0135m.f4111x = f2;
                                                c0135m.f4110w = i11;
                                                c0135m.f4112y = r3.f3585w;
                                                c0135m.f4113z = r3.f3586x;
                                                c0135m.f4078A = c0128f;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.f3564a;
                                            if (str5 != null) {
                                                c0135m.f4090b = r3.f3564a;
                                            }
                                            c0135m.f4089a = Integer.toString(i31);
                                            c0135m.m = p037o.C.m(str7);
                                            c0135m.f4101n = i6;
                                            c0135m.f4092d = r3.f3561X;
                                            c0135m.f4093e = i311111111111112;
                                            c0135m.f4103p = list5;
                                            c0135m.f4098j = str2;
                                            c0135m.f4104q = r3.f3575l;
                                            C0136n c0136n117 = new C0136n(c0135m);
                                            I iE117 = qVar.E(r3.f3566c, i8);
                                            r3.f3562Y = iE117;
                                            iE117.a(c0136n117);
                                            sparseArray.put(r3.f3566c, r3);
                                            dVar2 = dVar1114;
                                            break;
                                        case 26:
                                            T.x xVarA = T.x.a(new p044r.o(r3.a(r3.f3565b)), false, null);
                                            List list7 = xVarA.f2403a;
                                            r3.f3563Z = xVarA.f2404b;
                                            str3 = xVarA.f2413k;
                                            str7 = "video/hevc";
                                            list3 = list7;
                                            str2 = str3;
                                            list2 = list3;
                                            i5 = -1;
                                            i6 = -1;
                                            list5 = list2;
                                            if (r3.f3553O != null) {
                                                str2 = xVarC.f1914b;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z1113 = r3.W;
                                            if (r3.f3560V) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i311111111111117 = (z1113 ? 1 : 0) | i7;
                                            c0135m = new C0135m();
                                            zI = p037o.C.i(str7);
                                            d dVar1115 = dVar7;
                                            Map map118 = f3594j0;
                                            if (zI) {
                                                c0135m.f4079B = r3.f3554P;
                                                c0135m.f4080C = r3.f3556R;
                                                c0135m.f4081D = i5;
                                                i8 = 1;
                                            } else if (p037o.C.l(str7)) {
                                                if (r3.f3580r == 0) {
                                                    i13 = r3.f3578p;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.m;
                                                    }
                                                    r3.f3578p = i13;
                                                    i14 = r3.f3579q;
                                                    if (i14 == -1) {
                                                        i14 = r3.f3576n;
                                                    }
                                                    r3.f3579q = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.f3578p;
                                                if (i10 != i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (r3.f3587y) {
                                                    if (r3.f3543E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i311111111111118 = r3.f3588z;
                                                    int i311111111111119 = r3.f3540B;
                                                    int i3111111111111110 = r3.f3539A;
                                                    int i3111111111111111 = r3.f3577o;
                                                    c0128f = new C0128f(i311111111111118, i311111111111119, i3111111111111110, i3111111111111111, i3111111111111111, bArr);
                                                } else {
                                                    c0128f = null;
                                                }
                                                str4 = r3.f3564a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.f3581s == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                c0135m.f4107t = r3.m;
                                                c0135m.f4108u = r3.f3576n;
                                                c0135m.f4111x = f2;
                                                c0135m.f4110w = i11;
                                                c0135m.f4112y = r3.f3585w;
                                                c0135m.f4113z = r3.f3586x;
                                                c0135m.f4078A = c0128f;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.f3564a;
                                            if (str5 != null) {
                                                c0135m.f4090b = r3.f3564a;
                                            }
                                            c0135m.f4089a = Integer.toString(i31);
                                            c0135m.m = p037o.C.m(str7);
                                            c0135m.f4101n = i6;
                                            c0135m.f4092d = r3.f3561X;
                                            c0135m.f4093e = i311111111111117;
                                            c0135m.f4103p = list5;
                                            c0135m.f4098j = str2;
                                            c0135m.f4104q = r3.f3575l;
                                            C0136n c0136n118 = new C0136n(c0135m);
                                            I iE118 = qVar.E(r3.f3566c, i8);
                                            r3.f3562Y = iE118;
                                            iE118.a(c0136n118);
                                            sparseArray.put(r3.f3566c, r3);
                                            dVar2 = dVar1115;
                                            break;
                                        case 27:
                                            qVar = qVar;
                                            dVar7 = dVar7;
                                            str7 = "text/vtt";
                                            i5 = -1;
                                            list4 = null;
                                            i6 = -1;
                                            list = list4;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.f3553O != null) {
                                                str2 = xVarC.f1914b;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z1114 = r3.W;
                                            if (r3.f3560V) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i3111111111111112 = (z1114 ? 1 : 0) | i7;
                                            c0135m = new C0135m();
                                            zI = p037o.C.i(str7);
                                            d dVar1116 = dVar7;
                                            Map map119 = f3594j0;
                                            if (zI) {
                                                c0135m.f4079B = r3.f3554P;
                                                c0135m.f4080C = r3.f3556R;
                                                c0135m.f4081D = i5;
                                                i8 = 1;
                                            } else if (p037o.C.l(str7)) {
                                                if (r3.f3580r == 0) {
                                                    i13 = r3.f3578p;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.m;
                                                    }
                                                    r3.f3578p = i13;
                                                    i14 = r3.f3579q;
                                                    if (i14 == -1) {
                                                        i14 = r3.f3576n;
                                                    }
                                                    r3.f3579q = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.f3578p;
                                                if (i10 != i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (r3.f3587y) {
                                                    if (r3.f3543E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i3111111111111113 = r3.f3588z;
                                                    int i3111111111111114 = r3.f3540B;
                                                    int i3111111111111115 = r3.f3539A;
                                                    int i3111111111111116 = r3.f3577o;
                                                    c0128f = new C0128f(i3111111111111113, i3111111111111114, i3111111111111115, i3111111111111116, i3111111111111116, bArr);
                                                } else {
                                                    c0128f = null;
                                                }
                                                str4 = r3.f3564a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.f3581s == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                c0135m.f4107t = r3.m;
                                                c0135m.f4108u = r3.f3576n;
                                                c0135m.f4111x = f2;
                                                c0135m.f4110w = i11;
                                                c0135m.f4112y = r3.f3585w;
                                                c0135m.f4113z = r3.f3586x;
                                                c0135m.f4078A = c0128f;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.f3564a;
                                            if (str5 != null) {
                                                c0135m.f4090b = r3.f3564a;
                                            }
                                            c0135m.f4089a = Integer.toString(i31);
                                            c0135m.m = p037o.C.m(str7);
                                            c0135m.f4101n = i6;
                                            c0135m.f4092d = r3.f3561X;
                                            c0135m.f4093e = i3111111111111112;
                                            c0135m.f4103p = list5;
                                            c0135m.f4098j = str2;
                                            c0135m.f4104q = r3.f3575l;
                                            C0136n c0136n119 = new C0136n(c0135m);
                                            I iE119 = qVar.E(r3.f3566c, i8);
                                            r3.f3562Y = iE119;
                                            iE119.a(c0136n119);
                                            sparseArray.put(r3.f3566c, r3);
                                            dVar2 = dVar1116;
                                            break;
                                        case 28:
                                            qVar = qVar;
                                            dVar7 = dVar7;
                                            str7 = "application/x-subrip";
                                            i5 = -1;
                                            list4 = null;
                                            i6 = -1;
                                            list = list4;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.f3553O != null) {
                                                str2 = xVarC.f1914b;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z1115 = r3.W;
                                            if (r3.f3560V) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i3111111111111117 = (z1115 ? 1 : 0) | i7;
                                            c0135m = new C0135m();
                                            zI = p037o.C.i(str7);
                                            d dVar1117 = dVar7;
                                            Map map1110 = f3594j0;
                                            if (zI) {
                                                c0135m.f4079B = r3.f3554P;
                                                c0135m.f4080C = r3.f3556R;
                                                c0135m.f4081D = i5;
                                                i8 = 1;
                                            } else if (p037o.C.l(str7)) {
                                                if (r3.f3580r == 0) {
                                                    i13 = r3.f3578p;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.m;
                                                    }
                                                    r3.f3578p = i13;
                                                    i14 = r3.f3579q;
                                                    if (i14 == -1) {
                                                        i14 = r3.f3576n;
                                                    }
                                                    r3.f3579q = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.f3578p;
                                                if (i10 != i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (r3.f3587y) {
                                                    if (r3.f3543E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i3111111111111118 = r3.f3588z;
                                                    int i3111111111111119 = r3.f3540B;
                                                    int i31111111111111110 = r3.f3539A;
                                                    int i31111111111111111 = r3.f3577o;
                                                    c0128f = new C0128f(i3111111111111118, i3111111111111119, i31111111111111110, i31111111111111111, i31111111111111111, bArr);
                                                } else {
                                                    c0128f = null;
                                                }
                                                str4 = r3.f3564a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.f3581s == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                c0135m.f4107t = r3.m;
                                                c0135m.f4108u = r3.f3576n;
                                                c0135m.f4111x = f2;
                                                c0135m.f4110w = i11;
                                                c0135m.f4112y = r3.f3585w;
                                                c0135m.f4113z = r3.f3586x;
                                                c0135m.f4078A = c0128f;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.f3564a;
                                            if (str5 != null) {
                                                c0135m.f4090b = r3.f3564a;
                                            }
                                            c0135m.f4089a = Integer.toString(i31);
                                            c0135m.m = p037o.C.m(str7);
                                            c0135m.f4101n = i6;
                                            c0135m.f4092d = r3.f3561X;
                                            c0135m.f4093e = i3111111111111117;
                                            c0135m.f4103p = list5;
                                            c0135m.f4098j = str2;
                                            c0135m.f4104q = r3.f3575l;
                                            C0136n c0136n1110 = new C0136n(c0135m);
                                            I iE1110 = qVar.E(r3.f3566c, i8);
                                            r3.f3562Y = iE1110;
                                            iE1110.a(c0136n1110);
                                            sparseArray.put(r3.f3566c, r3);
                                            dVar2 = dVar1117;
                                            break;
                                        case 29:
                                            qVar = qVar;
                                            dVar7 = dVar7;
                                            str7 = "video/mpeg2";
                                            i5 = -1;
                                            list4 = null;
                                            i6 = -1;
                                            list = list4;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.f3553O != null) {
                                                str2 = xVarC.f1914b;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z1116 = r3.W;
                                            if (r3.f3560V) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i31111111111111112 = (z1116 ? 1 : 0) | i7;
                                            c0135m = new C0135m();
                                            zI = p037o.C.i(str7);
                                            d dVar1118 = dVar7;
                                            Map map1111 = f3594j0;
                                            if (zI) {
                                                c0135m.f4079B = r3.f3554P;
                                                c0135m.f4080C = r3.f3556R;
                                                c0135m.f4081D = i5;
                                                i8 = 1;
                                            } else if (p037o.C.l(str7)) {
                                                if (r3.f3580r == 0) {
                                                    i13 = r3.f3578p;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.m;
                                                    }
                                                    r3.f3578p = i13;
                                                    i14 = r3.f3579q;
                                                    if (i14 == -1) {
                                                        i14 = r3.f3576n;
                                                    }
                                                    r3.f3579q = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.f3578p;
                                                if (i10 != i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (r3.f3587y) {
                                                    if (r3.f3543E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i31111111111111113 = r3.f3588z;
                                                    int i31111111111111114 = r3.f3540B;
                                                    int i31111111111111115 = r3.f3539A;
                                                    int i31111111111111116 = r3.f3577o;
                                                    c0128f = new C0128f(i31111111111111113, i31111111111111114, i31111111111111115, i31111111111111116, i31111111111111116, bArr);
                                                } else {
                                                    c0128f = null;
                                                }
                                                str4 = r3.f3564a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.f3581s == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                c0135m.f4107t = r3.m;
                                                c0135m.f4108u = r3.f3576n;
                                                c0135m.f4111x = f2;
                                                c0135m.f4110w = i11;
                                                c0135m.f4112y = r3.f3585w;
                                                c0135m.f4113z = r3.f3586x;
                                                c0135m.f4078A = c0128f;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.f3564a;
                                            if (str5 != null) {
                                                c0135m.f4090b = r3.f3564a;
                                            }
                                            c0135m.f4089a = Integer.toString(i31);
                                            c0135m.m = p037o.C.m(str7);
                                            c0135m.f4101n = i6;
                                            c0135m.f4092d = r3.f3561X;
                                            c0135m.f4093e = i31111111111111112;
                                            c0135m.f4103p = list5;
                                            c0135m.f4098j = str2;
                                            c0135m.f4104q = r3.f3575l;
                                            C0136n c0136n1111 = new C0136n(c0135m);
                                            I iE1111 = qVar.E(r3.f3566c, i8);
                                            r3.f3562Y = iE1111;
                                            iE1111.a(c0136n1111);
                                            sparseArray.put(r3.f3566c, r3);
                                            dVar2 = dVar1118;
                                            break;
                                        case 30:
                                            qVar = qVar;
                                            dVar7 = dVar7;
                                            str7 = "audio/eac3";
                                            i5 = -1;
                                            list4 = null;
                                            i6 = -1;
                                            list = list4;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.f3553O != null) {
                                                str2 = xVarC.f1914b;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z1117 = r3.W;
                                            if (r3.f3560V) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i31111111111111117 = (z1117 ? 1 : 0) | i7;
                                            c0135m = new C0135m();
                                            zI = p037o.C.i(str7);
                                            d dVar1119 = dVar7;
                                            Map map1112 = f3594j0;
                                            if (zI) {
                                                c0135m.f4079B = r3.f3554P;
                                                c0135m.f4080C = r3.f3556R;
                                                c0135m.f4081D = i5;
                                                i8 = 1;
                                            } else if (p037o.C.l(str7)) {
                                                if (r3.f3580r == 0) {
                                                    i13 = r3.f3578p;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.m;
                                                    }
                                                    r3.f3578p = i13;
                                                    i14 = r3.f3579q;
                                                    if (i14 == -1) {
                                                        i14 = r3.f3576n;
                                                    }
                                                    r3.f3579q = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.f3578p;
                                                if (i10 != i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (r3.f3587y) {
                                                    if (r3.f3543E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i31111111111111118 = r3.f3588z;
                                                    int i31111111111111119 = r3.f3540B;
                                                    int i311111111111111110 = r3.f3539A;
                                                    int i311111111111111111 = r3.f3577o;
                                                    c0128f = new C0128f(i31111111111111118, i31111111111111119, i311111111111111110, i311111111111111111, i311111111111111111, bArr);
                                                } else {
                                                    c0128f = null;
                                                }
                                                str4 = r3.f3564a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.f3581s == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                c0135m.f4107t = r3.m;
                                                c0135m.f4108u = r3.f3576n;
                                                c0135m.f4111x = f2;
                                                c0135m.f4110w = i11;
                                                c0135m.f4112y = r3.f3585w;
                                                c0135m.f4113z = r3.f3586x;
                                                c0135m.f4078A = c0128f;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.f3564a;
                                            if (str5 != null) {
                                                c0135m.f4090b = r3.f3564a;
                                            }
                                            c0135m.f4089a = Integer.toString(i31);
                                            c0135m.m = p037o.C.m(str7);
                                            c0135m.f4101n = i6;
                                            c0135m.f4092d = r3.f3561X;
                                            c0135m.f4093e = i31111111111111117;
                                            c0135m.f4103p = list5;
                                            c0135m.f4098j = str2;
                                            c0135m.f4104q = r3.f3575l;
                                            C0136n c0136n1112 = new C0136n(c0135m);
                                            I iE1112 = qVar.E(r3.f3566c, i8);
                                            r3.f3562Y = iE1112;
                                            iE1112.a(c0136n1112);
                                            sparseArray.put(r3.f3566c, r3);
                                            dVar2 = dVar1119;
                                            break;
                                        case 31:
                                            listSingletonList = Collections.singletonList(r3.a(str6));
                                            str7 = "audio/flac";
                                            listN = listSingletonList;
                                            i5 = -1;
                                            list4 = listN;
                                            i6 = -1;
                                            list = list4;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.f3553O != null) {
                                                str2 = xVarC.f1914b;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z1118 = r3.W;
                                            if (r3.f3560V) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i311111111111111112 = (z1118 ? 1 : 0) | i7;
                                            c0135m = new C0135m();
                                            zI = p037o.C.i(str7);
                                            d dVar11110 = dVar7;
                                            Map map1113 = f3594j0;
                                            if (zI) {
                                                c0135m.f4079B = r3.f3554P;
                                                c0135m.f4080C = r3.f3556R;
                                                c0135m.f4081D = i5;
                                                i8 = 1;
                                            } else if (p037o.C.l(str7)) {
                                                if (r3.f3580r == 0) {
                                                    i13 = r3.f3578p;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.m;
                                                    }
                                                    r3.f3578p = i13;
                                                    i14 = r3.f3579q;
                                                    if (i14 == -1) {
                                                        i14 = r3.f3576n;
                                                    }
                                                    r3.f3579q = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.f3578p;
                                                if (i10 != i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (r3.f3587y) {
                                                    if (r3.f3543E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i311111111111111113 = r3.f3588z;
                                                    int i311111111111111114 = r3.f3540B;
                                                    int i311111111111111115 = r3.f3539A;
                                                    int i311111111111111116 = r3.f3577o;
                                                    c0128f = new C0128f(i311111111111111113, i311111111111111114, i311111111111111115, i311111111111111116, i311111111111111116, bArr);
                                                } else {
                                                    c0128f = null;
                                                }
                                                str4 = r3.f3564a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.f3581s == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                c0135m.f4107t = r3.m;
                                                c0135m.f4108u = r3.f3576n;
                                                c0135m.f4111x = f2;
                                                c0135m.f4110w = i11;
                                                c0135m.f4112y = r3.f3585w;
                                                c0135m.f4113z = r3.f3586x;
                                                c0135m.f4078A = c0128f;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.f3564a;
                                            if (str5 != null) {
                                                c0135m.f4090b = r3.f3564a;
                                            }
                                            c0135m.f4089a = Integer.toString(i31);
                                            c0135m.m = p037o.C.m(str7);
                                            c0135m.f4101n = i6;
                                            c0135m.f4092d = r3.f3561X;
                                            c0135m.f4093e = i311111111111111112;
                                            c0135m.f4103p = list5;
                                            c0135m.f4098j = str2;
                                            c0135m.f4104q = r3.f3575l;
                                            C0136n c0136n1113 = new C0136n(c0135m);
                                            I iE1113 = qVar.E(r3.f3566c, i8);
                                            r3.f3562Y = iE1113;
                                            iE1113.a(c0136n1113);
                                            sparseArray.put(r3.f3566c, r3);
                                            dVar2 = dVar11110;
                                            break;
                                        case 32:
                                            ArrayList arrayList4 = new ArrayList(3);
                                            arrayList4.add(r3.a(r3.f3565b));
                                            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                                            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                                            arrayList4.add(byteBufferAllocate.order(byteOrder).putLong(r3.f3557S).array());
                                            arrayList4.add(ByteBuffer.allocate(8).order(byteOrder).putLong(r3.f3558T).array());
                                            str7 = "audio/opus";
                                            i4 = 5760;
                                            arrayList = arrayList4;
                                            i6 = i4;
                                            str2 = null;
                                            list6 = arrayList;
                                            list5 = list6;
                                            i5 = -1;
                                            if (r3.f3553O != null) {
                                                str2 = xVarC.f1914b;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z1119 = r3.W;
                                            if (r3.f3560V) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i311111111111111117 = (z1119 ? 1 : 0) | i7;
                                            c0135m = new C0135m();
                                            zI = p037o.C.i(str7);
                                            d dVar11111 = dVar7;
                                            Map map1114 = f3594j0;
                                            if (zI) {
                                                c0135m.f4079B = r3.f3554P;
                                                c0135m.f4080C = r3.f3556R;
                                                c0135m.f4081D = i5;
                                                i8 = 1;
                                            } else if (p037o.C.l(str7)) {
                                                if (r3.f3580r == 0) {
                                                    i13 = r3.f3578p;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.m;
                                                    }
                                                    r3.f3578p = i13;
                                                    i14 = r3.f3579q;
                                                    if (i14 == -1) {
                                                        i14 = r3.f3576n;
                                                    }
                                                    r3.f3579q = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.f3578p;
                                                if (i10 != i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (r3.f3587y) {
                                                    if (r3.f3543E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i311111111111111118 = r3.f3588z;
                                                    int i311111111111111119 = r3.f3540B;
                                                    int i3111111111111111110 = r3.f3539A;
                                                    int i3111111111111111111 = r3.f3577o;
                                                    c0128f = new C0128f(i311111111111111118, i311111111111111119, i3111111111111111110, i3111111111111111111, i3111111111111111111, bArr);
                                                } else {
                                                    c0128f = null;
                                                }
                                                str4 = r3.f3564a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.f3581s == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                c0135m.f4107t = r3.m;
                                                c0135m.f4108u = r3.f3576n;
                                                c0135m.f4111x = f2;
                                                c0135m.f4110w = i11;
                                                c0135m.f4112y = r3.f3585w;
                                                c0135m.f4113z = r3.f3586x;
                                                c0135m.f4078A = c0128f;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.f3564a;
                                            if (str5 != null) {
                                                c0135m.f4090b = r3.f3564a;
                                            }
                                            c0135m.f4089a = Integer.toString(i31);
                                            c0135m.m = p037o.C.m(str7);
                                            c0135m.f4101n = i6;
                                            c0135m.f4092d = r3.f3561X;
                                            c0135m.f4093e = i311111111111111117;
                                            c0135m.f4103p = list5;
                                            c0135m.f4098j = str2;
                                            c0135m.f4104q = r3.f3575l;
                                            C0136n c0136n1114 = new C0136n(c0135m);
                                            I iE1114 = qVar.E(r3.f3566c, i8);
                                            r3.f3562Y = iE1114;
                                            iE1114.a(c0136n1114);
                                            sparseArray.put(r3.f3566c, r3);
                                            dVar2 = dVar11111;
                                            break;
                                        default:
                                            throw D.a(null, "Unrecognized codec identifier.");
                                    }
                                    break;
                                default:
                                    dVar2 = dVar7;
                                    break;
                            }
                            dVar2.f3644w = null;
                        } else {
                            if (i24 == 19899) {
                                int i53 = dVar7.f3646y;
                                if (i53 != i16) {
                                    long j9 = dVar7.f3647z;
                                    if (j9 != -1) {
                                        if (i53 == 475249515) {
                                            dVar7.f3596B = j9;
                                        }
                                    }
                                }
                                throw D.a(null, "Mandatory element SeekID or SeekPosition not found");
                            }
                            if (i24 == 25152) {
                                dVar7.d(i24);
                                c cVar3 = dVar7.f3644w;
                                if (cVar3.f3571h) {
                                    H h2 = cVar3.f3573j;
                                    if (h2 == null) {
                                        throw D.a(null, "Encrypted Track found but ContentEncKeyID was not found");
                                    }
                                    cVar3.f3575l = new C0133k(new C0132j(AbstractC0127e.f4056a, null, "video/webm", h2.f2278b));
                                }
                            } else if (i24 == 28032) {
                                dVar7.d(i24);
                                c cVar4 = dVar7.f3644w;
                                if (cVar4.f3571h && cVar4.f3572i != null) {
                                    throw D.a(null, "Combining encryption and compression is not supported");
                                }
                            } else if (i24 == 357149030) {
                                if (dVar7.f3641t == -9223372036854775807L) {
                                    dVar7.f3641t = 1000000L;
                                }
                                long j10 = dVar7.f3642u;
                                if (j10 != -9223372036854775807L) {
                                    dVar7.f3643v = dVar7.l(j10);
                                }
                            } else if (i24 == 374648427) {
                                if (sparseArray.size() == 0) {
                                    throw D.a(null, "No valid tracks were found");
                                }
                                dVar7.f3626d0.k();
                            } else if (i24 == 475249515) {
                                if (!dVar7.f3645x) {
                                    q qVar2 = dVar7.f3626d0;
                                    B b4 = dVar7.f3599E;
                                    B b5 = dVar7.f3600F;
                                    if (dVar7.f3640s == -1 || dVar7.f3643v == -9223372036854775807L || b4 == null || (i15 = b4.f476j) == 0 || b5 == null || b5.f476j != i15) {
                                        tVar = new t(dVar7.f3643v);
                                    } else {
                                        int[] iArrCopyOf = new int[i15];
                                        long[] jArrCopyOf2 = new long[i15];
                                        long[] jArrCopyOf3 = new long[i15];
                                        long[] jArr = new long[i15];
                                        int i54 = 0;
                                        while (i54 < i15) {
                                            jArr[i54] = b4.f(i54);
                                            jArrCopyOf2[i54] = b5.f(i54) + dVar7.f3640s;
                                            i54++;
                                            jArr = jArr;
                                        }
                                        long[] jArr2 = jArr;
                                        int i55 = 0;
                                        while (true) {
                                            int i56 = i15 - 1;
                                            if (i55 < i56) {
                                                int i57 = i55 + 1;
                                                iArrCopyOf[i55] = (int) (jArrCopyOf2[i57] - jArrCopyOf2[i55]);
                                                jArrCopyOf3[i55] = jArr2[i57] - jArr2[i55];
                                                i55 = i57;
                                            } else {
                                                int i58 = i56;
                                                while (i58 > 0 && jArr2[i58] > dVar7.f3643v) {
                                                    i58--;
                                                }
                                                iArrCopyOf[i58] = (int) ((dVar7.f3640s + dVar7.f3639r) - jArrCopyOf2[i58]);
                                                jArrCopyOf3[i58] = dVar7.f3643v - jArr2[i58];
                                                if (i58 < i56) {
                                                    k.w("MatroskaExtractor", "Discarding trailing cue points with timestamps greater than total duration");
                                                    int i59 = i58 + 1;
                                                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i59);
                                                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i59);
                                                    jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i59);
                                                    jArrCopyOf = Arrays.copyOf(jArr2, i59);
                                                } else {
                                                    jArrCopyOf = jArr2;
                                                }
                                                tVar = new C0108k(iArrCopyOf, jArrCopyOf2, jArrCopyOf3, jArrCopyOf);
                                            }
                                        }
                                    }
                                    qVar2.s(tVar);
                                    dVar7.f3645x = true;
                                }
                                dVar7.f3599E = null;
                                dVar7.f3600F = null;
                            }
                        }
                        z4 = false;
                        pVar2 = pVar;
                        z3 = z4;
                    }
                    z5 = true;
                }
                if (z5) {
                    long position2 = pVar2.getPosition();
                    dVar = this;
                    if (dVar.f3595A) {
                        dVar.f3597C = position2;
                        sVar.f2383a = dVar.f3596B;
                        dVar.f3595A = z3;
                        return 1;
                    }
                    if (dVar.f3645x) {
                        long j11 = dVar.f3597C;
                        if (j11 != -1) {
                            sVar.f2383a = j11;
                            dVar.f3597C = -1L;
                            return 1;
                        }
                    } else {
                        continue;
                    }
                } else {
                    dVar = this;
                }
                dVar3 = dVar;
            }
        }
        d dVar20 = dVar3;
        if (z5) {
            return 0;
        }
        int i60 = 0;
        while (true) {
            SparseArray sparseArray2 = dVar20.f3623c;
            if (i60 >= sparseArray2.size()) {
                return -1;
            }
            c cVar5 = (c) sparseArray2.valueAt(i60);
            cVar5.f3562Y.getClass();
            J j12 = cVar5.f3559U;
            if (j12 != null) {
                j12.a(cVar5.f3562Y, cVar5.f3573j);
            }
            i60++;
        }
    }

    public final void j(T.p pVar, int i2) {
        p044r.o oVar = this.f3631i;
        if (oVar.f4530c >= i2) {
            return;
        }
        byte[] bArr = oVar.f4528a;
        if (bArr.length < i2) {
            oVar.b(Math.max(bArr.length * 2, i2));
        }
        byte[] bArr2 = oVar.f4528a;
        int i3 = oVar.f4530c;
        pVar.readFully(bArr2, i3, i2 - i3);
        oVar.F(i2);
    }

    public final void k() {
        this.f3615U = 0;
        this.f3616V = 0;
        this.W = 0;
        this.f3617X = false;
        this.f3618Y = false;
        this.f3619Z = false;
        this.a0 = 0;
        this.f3622b0 = (byte) 0;
        this.f3624c0 = false;
        this.f3634l.D(0);
    }

    public final long l(long j2) throws D {
        long j3 = this.f3641t;
        if (j3 == -9223372036854775807L) {
            throw D.a(null, "Can't scale timecode prior to timecodeScale being set.");
        }
        int i2 = w.f4543a;
        return w.R(j2, j3, 1000L, RoundingMode.DOWN);
    }

    public final int m(T.p pVar, c cVar, int i2, boolean z2) {
        int iB;
        int iB2;
        boolean z3;
        int i3;
        if ("S_TEXT/UTF8".equals(cVar.f3565b)) {
            n(pVar, f3589e0, i2);
            int i4 = this.f3616V;
            k();
            return i4;
        }
        if ("S_TEXT/ASS".equals(cVar.f3565b)) {
            n(pVar, f3591g0, i2);
            int i5 = this.f3616V;
            k();
            return i5;
        }
        if ("S_TEXT/WEBVTT".equals(cVar.f3565b)) {
            n(pVar, f3592h0, i2);
            int i6 = this.f3616V;
            k();
            return i6;
        }
        I i7 = cVar.f3562Y;
        boolean z4 = this.f3617X;
        p044r.o oVar = this.f3634l;
        if (!z4) {
            boolean z5 = cVar.f3571h;
            p044r.o oVar2 = this.f3631i;
            if (z5) {
                this.f3611Q &= -1073741825;
                if (!this.f3618Y) {
                    pVar.readFully(oVar2.f4528a, 0, 1);
                    this.f3615U++;
                    byte b2 = oVar2.f4528a[0];
                    if ((b2 & 128) == 128) {
                        throw D.a(null, "Extension bit is set in signal byte");
                    }
                    this.f3622b0 = b2;
                    this.f3618Y = true;
                }
                byte b3 = this.f3622b0;
                if ((b3 & 1) == 1) {
                    boolean z6 = (b3 & 2) == 2;
                    this.f3611Q |= 1073741824;
                    if (!this.f3624c0) {
                        p044r.o oVar3 = this.f3635n;
                        pVar.readFully(oVar3.f4528a, 0, 8);
                        this.f3615U += 8;
                        this.f3624c0 = true;
                        oVar2.f4528a[0] = (byte) ((z6 ? 128 : 0) | 8);
                        oVar2.G(0);
                        i7.c(oVar2, 1, 1);
                        this.f3616V++;
                        oVar3.G(0);
                        i7.c(oVar3, 8, 1);
                        this.f3616V += 8;
                    }
                    if (z6) {
                        if (!this.f3619Z) {
                            pVar.readFully(oVar2.f4528a, 0, 1);
                            this.f3615U++;
                            oVar2.G(0);
                            this.a0 = oVar2.u();
                            this.f3619Z = true;
                        }
                        int i8 = this.a0 * 4;
                        oVar2.D(i8);
                        pVar.readFully(oVar2.f4528a, 0, i8);
                        this.f3615U += i8;
                        short s2 = (short) ((this.a0 / 2) + 1);
                        int i9 = (s2 * 6) + 2;
                        ByteBuffer byteBuffer = this.f3638q;
                        if (byteBuffer == null || byteBuffer.capacity() < i9) {
                            this.f3638q = ByteBuffer.allocate(i9);
                        }
                        this.f3638q.position(0);
                        this.f3638q.putShort(s2);
                        int i10 = 0;
                        int i11 = 0;
                        while (true) {
                            i3 = this.a0;
                            if (i10 >= i3) {
                                break;
                            }
                            int iY = oVar2.y();
                            if (i10 % 2 == 0) {
                                this.f3638q.putShort((short) (iY - i11));
                            } else {
                                this.f3638q.putInt(iY - i11);
                            }
                            i10++;
                            i11 = iY;
                        }
                        int i12 = (i2 - this.f3615U) - i11;
                        if (i3 % 2 == 1) {
                            this.f3638q.putInt(i12);
                        } else {
                            this.f3638q.putShort((short) i12);
                            this.f3638q.putInt(0);
                        }
                        byte[] bArrArray = this.f3638q.array();
                        p044r.o oVar4 = this.f3636o;
                        oVar4.E(bArrArray, i9);
                        i7.c(oVar4, i9, 1);
                        this.f3616V += i9;
                    }
                }
            } else {
                byte[] bArr = cVar.f3572i;
                if (bArr != null) {
                    oVar.E(bArr, bArr.length);
                }
            }
            if ("A_OPUS".equals(cVar.f3565b)) {
                z3 = z2;
            } else {
                z3 = cVar.f3569f > 0;
            }
            if (z3) {
                this.f3611Q |= 268435456;
                this.f3637p.D(0);
                int i13 = (oVar.f4530c + i2) - this.f3615U;
                oVar2.D(4);
                byte[] bArr2 = oVar2.f4528a;
                bArr2[0] = (byte) ((i13 >> 24) & 255);
                bArr2[1] = (byte) ((i13 >> 16) & 255);
                bArr2[2] = (byte) ((i13 >> 8) & 255);
                bArr2[3] = (byte) (i13 & 255);
                i7.c(oVar2, 4, 2);
                this.f3616V += 4;
            }
            this.f3617X = true;
        }
        int i14 = i2 + oVar.f4530c;
        if (!"V_MPEG4/ISO/AVC".equals(cVar.f3565b) && !"V_MPEGH/ISO/HEVC".equals(cVar.f3565b)) {
            if (cVar.f3559U != null) {
                k.g(oVar.f4530c == 0);
                cVar.f3559U.c(pVar);
            }
            while (true) {
                int i15 = this.f3615U;
                if (i15 >= i14) {
                    break;
                }
                int i16 = i14 - i15;
                int iA = oVar.a();
                if (iA > 0) {
                    iB2 = Math.min(i16, iA);
                    i7.c(oVar, iB2, 0);
                } else {
                    iB2 = i7.b(pVar, i16, false);
                }
                this.f3615U += iB2;
                this.f3616V += iB2;
            }
        } else {
            p044r.o oVar5 = this.f3630h;
            byte[] bArr3 = oVar5.f4528a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i17 = cVar.f3563Z;
            int i18 = 4 - i17;
            while (this.f3615U < i14) {
                int i19 = this.W;
                if (i19 == 0) {
                    int iMin = Math.min(i17, oVar.a());
                    pVar.readFully(bArr3, i18 + iMin, i17 - iMin);
                    if (iMin > 0) {
                        oVar.f(bArr3, i18, iMin);
                    }
                    this.f3615U += i17;
                    oVar5.G(0);
                    this.W = oVar5.y();
                    p044r.o oVar6 = this.f3629g;
                    oVar6.G(0);
                    i7.c(oVar6, 4, 0);
                    this.f3616V += 4;
                } else {
                    int iA2 = oVar.a();
                    if (iA2 > 0) {
                        iB = Math.min(i19, iA2);
                        i7.c(oVar, iB, 0);
                    } else {
                        iB = i7.b(pVar, i19, false);
                    }
                    this.f3615U += iB;
                    this.f3616V += iB;
                    this.W -= iB;
                }
            }
        }
        if ("A_VORBIS".equals(cVar.f3565b)) {
            p044r.o oVar7 = this.f3632j;
            oVar7.G(0);
            i7.c(oVar7, 4, 0);
            this.f3616V += 4;
        }
        int i20 = this.f3616V;
        k();
        return i20;
    }

    public final void n(T.p pVar, byte[] bArr, int i2) {
        int length = bArr.length + i2;
        p044r.o oVar = this.m;
        byte[] bArr2 = oVar.f4528a;
        if (bArr2.length < length) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, length + i2);
            oVar.getClass();
            oVar.E(bArrCopyOf, bArrCopyOf.length);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        pVar.readFully(oVar.f4528a, bArr.length, i2);
        oVar.G(0);
        oVar.F(length);
    }

    @Override // T.o
    public final void release() {
    }
}
