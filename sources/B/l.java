package B;

import S0.G;
import S0.I;
import S0.Z;
import T.C0109l;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import p037o.B;
import p037o.C0133k;
import p037o.C0135m;
import p037o.C0136n;
import p060z0.C;
import p060z0.C0177a;
import p060z0.C0179c;
import p060z0.C0180d;

/* JADX INFO: loaded from: classes.dex */
public final class l extends M.n {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final AtomicInteger f105U = new AtomicInteger();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final b f106A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final boolean f107B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final boolean f108C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final p044r.t f109D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final c f110E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final List f111F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final C0133k f112G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final p020h0.h f113H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final p044r.o f114I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final boolean f115J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final boolean f116K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public b f117L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public u f118M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public int f119N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public boolean f120O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public volatile boolean f121P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f122Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public I f123R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public boolean f124S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f125T;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f126t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f127u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Uri f128v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f129w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f130x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final p048t.h f131y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final p048t.k f132z;

    public l(c cVar, p048t.h hVar, p048t.k kVar, C0136n c0136n, boolean z2, p048t.h hVar2, p048t.k kVar2, boolean z3, Uri uri, List list, int i2, Object obj, long j2, long j3, long j4, int i3, boolean z4, int i4, boolean z5, boolean z6, p044r.t tVar, C0133k c0133k, b bVar, p020h0.h hVar3, p044r.o oVar, boolean z7, w.j jVar) {
        super(hVar, kVar, c0136n, i2, obj, j2, j3, j4);
        this.f115J = z2;
        this.f130x = i3;
        this.f125T = z4;
        this.f127u = i4;
        this.f132z = kVar2;
        this.f131y = hVar2;
        this.f120O = kVar2 != null;
        this.f116K = z3;
        this.f128v = uri;
        this.f107B = z6;
        this.f109D = tVar;
        this.f108C = z5;
        this.f110E = cVar;
        this.f111F = list;
        this.f112G = c0133k;
        this.f106A = bVar;
        this.f113H = hVar3;
        this.f114I = oVar;
        this.f129w = z7;
        G g2 = I.f2152k;
        this.f123R = Z.f2178n;
        this.f126t = f105U.getAndIncrement();
    }

    public static byte[] e(String str) {
        if (p000a.a.S(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // M.n
    public final boolean b() {
        throw null;
    }

    public final void c(p048t.h hVar, p048t.k kVar, boolean z2, boolean z3) {
        p048t.k kVarA;
        long j2;
        long j3;
        boolean z4 = false;
        if (z2) {
            z4 = this.f119N != 0;
            kVarA = kVar;
        } else {
            kVarA = kVar.a(this.f119N);
        }
        try {
            C0109l c0109lG = g(hVar, kVarA, z3);
            if (z4) {
                c0109lG.q(this.f119N);
            }
            while (!this.f121P && this.f117L.f66a.i(c0109lG, b.f65f) == 0) {
                try {
                    try {
                    } catch (EOFException e2) {
                        if ((this.m.f4132f & 16384) == 0) {
                            throw e2;
                        }
                        this.f117L.f66a.a(0L, 0L);
                        j2 = c0109lG.m;
                        j3 = kVar.f4809e;
                    }
                } catch (Throwable th) {
                    this.f119N = (int) (c0109lG.m - kVar.f4809e);
                    throw th;
                }
            }
            j2 = c0109lG.m;
            j3 = kVar.f4809e;
            this.f119N = (int) (j2 - j3);
            p012e1.d.i(hVar);
        } catch (Throwable th2) {
            p012e1.d.i(hVar);
            throw th2;
        }
    }

    @Override // P.l
    public final void d() {
        b bVar;
        this.f118M.getClass();
        if (this.f117L == null && (bVar = this.f106A) != null) {
            T.o oVar = bVar.f66a;
            if ((oVar instanceof C) || (oVar instanceof p035n0.k)) {
                this.f117L = bVar;
                this.f120O = false;
            }
        }
        p048t.k kVar = this.f132z;
        p048t.h hVar = this.f131y;
        if (this.f120O) {
            hVar.getClass();
            kVar.getClass();
            c(hVar, kVar, this.f116K, false);
            this.f119N = 0;
            this.f120O = false;
        }
        if (this.f121P) {
            return;
        }
        if (!this.f108C) {
            c(this.f1490r, this.f1484k, this.f115J, true);
        }
        this.f122Q = !this.f121P;
    }

    public final int f(int i2) {
        p044r.k.g(!this.f129w);
        if (i2 >= this.f123R.size()) {
            return 0;
        }
        return ((Integer) this.f123R.get(i2)).intValue();
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0285  */
    /* JADX WARN: Code duplicated, block: B:124:0x0287  */
    /* JADX WARN: Code duplicated, block: B:126:0x028a  */
    /* JADX WARN: Code duplicated, block: B:128:0x0291  */
    /* JADX WARN: Code duplicated, block: B:131:0x0298  */
    /* JADX WARN: Code duplicated, block: B:132:0x029b  */
    public final C0109l g(p048t.h hVar, p048t.k kVar, boolean z2) throws IOException {
        int i2;
        long j2;
        long jO;
        b bVar;
        p044r.t tVar;
        T.o c0177a;
        boolean zG;
        p028k1.c cVar;
        boolean z3;
        int i3;
        p028k1.c cVar2;
        T.o kVar2;
        List list;
        List listSingletonList;
        int i4;
        T.o dVar;
        long jC = hVar.c(kVar);
        long j3 = this.f1488p;
        p044r.t tVar2 = this.f109D;
        if (z2) {
            try {
                tVar2.g(j3, this.f107B);
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            } catch (TimeoutException e2) {
                throw new IOException(e2);
            }
        }
        C0109l c0109l = new C0109l(hVar, kVar.f4809e, jC);
        if (this.f117L == null) {
            p044r.o oVar = this.f114I;
            c0109l.f2373o = 0;
            try {
                oVar.D(10);
                c0109l.x(oVar.f4528a, 0, 10, false);
                if (oVar.x() == 4801587) {
                    oVar.H(3);
                    int iT = oVar.t();
                    int i5 = iT + 10;
                    byte[] bArr = oVar.f4528a;
                    j2 = -9223372036854775807L;
                    if (i5 > bArr.length) {
                        oVar.D(i5);
                        System.arraycopy(bArr, 0, oVar.f4528a, 0, 10);
                    }
                    c0109l.x(oVar.f4528a, 10, iT, false);
                    B bY = this.f113H.Y(oVar.f4528a, iT);
                    if (bY == null) {
                        jO = j2;
                        break;
                    }
                    p037o.A[] aArr = bY.f3943j;
                    int length = aArr.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= length) {
                            jO = j2;
                            break;
                        }
                        p037o.A a2 = aArr[i6];
                        if (a2 instanceof p020h0.m) {
                            p020h0.m mVar = (p020h0.m) a2;
                            if ("com.apple.streaming.transportStreamTimestamp".equals(mVar.f2989k)) {
                                System.arraycopy(mVar.f2990l, 0, oVar.f4528a, 0, 8);
                                oVar.G(0);
                                oVar.F(8);
                                jO = oVar.o() & 8589934591L;
                                break;
                            }
                        }
                        i6++;
                    }
                } else {
                    jO = -9223372036854775807L;
                    j2 = -9223372036854775807L;
                }
            } catch (EOFException unused2) {
                j2 = -9223372036854775807L;
            }
            c0109l.f2373o = 0;
            b bVar2 = this.f106A;
            if (bVar2 == null) {
                Uri uri = kVar.f4805a;
                Map mapL = hVar.l();
                c cVar3 = this.f110E;
                cVar3.getClass();
                C0136n c0136n = this.m;
                int iN = p012e1.d.n(c0136n.f4139n);
                List list2 = (List) mapL.get("Content-Type");
                int iN2 = p012e1.d.n((list2 == null || list2.isEmpty()) ? null : (String) list2.get(0));
                int iO = p012e1.d.o(uri);
                ArrayList arrayList = new ArrayList(7);
                c.a(iN, arrayList);
                c.a(iN2, arrayList);
                c.a(iO, arrayList);
                int i7 = 0;
                for (int i8 = 7; i7 < i8; i8 = 7) {
                    c.a(c.f71c[i7], arrayList);
                    i7++;
                }
                c0109l.f2373o = 0;
                int i9 = 0;
                T.o oVar2 = null;
                while (true) {
                    int size = arrayList.size();
                    p044r.t tVar3 = this.f109D;
                    if (i9 >= size) {
                        j3 = j3;
                        i2 = 0;
                        oVar2.getClass();
                        bVar = new b(oVar2, c0136n, tVar3, cVar3.f72a, cVar3.f73b);
                        break;
                    }
                    int iIntValue = ((Integer) arrayList.get(i9)).intValue();
                    int i10 = i9;
                    if (iIntValue == 0) {
                        tVar = tVar3;
                        j3 = j3;
                        arrayList = arrayList;
                        c0177a = new C0177a();
                    } else if (iIntValue == 1) {
                        tVar = tVar3;
                        j3 = j3;
                        arrayList = arrayList;
                        c0177a = new C0179c();
                    } else if (iIntValue == 2) {
                        tVar = tVar3;
                        j3 = j3;
                        arrayList = arrayList;
                        c0177a = new C0180d(0);
                    } else if (iIntValue != 7) {
                        List list3 = this.f111F;
                        p028k1.c cVar4 = p042q0.j.f4433i;
                        if (iIntValue == 8) {
                            p028k1.c cVar5 = cVar3.f72a;
                            boolean z4 = cVar3.f73b;
                            B b2 = c0136n.f4138l;
                            if (b2 == null) {
                                cVar = cVar5;
                            } else {
                                int i11 = 0;
                                while (true) {
                                    p037o.A[] aArr2 = b2.f3943j;
                                    cVar = cVar5;
                                    if (i11 < aArr2.length) {
                                        p037o.A a3 = aArr2[i11];
                                        if (a3 instanceof x) {
                                            z3 = !((x) a3).f242l.isEmpty();
                                            break;
                                        }
                                        i11++;
                                        cVar5 = cVar;
                                    }
                                }
                                if (z3) {
                                    i3 = 4;
                                } else {
                                    i3 = 0;
                                }
                                if (z4) {
                                    cVar2 = cVar;
                                } else {
                                    i3 |= 32;
                                    cVar2 = cVar4;
                                }
                                int i12 = i3;
                                if (list3 != null) {
                                    list = list3;
                                } else {
                                    list = Z.f2178n;
                                }
                                kVar2 = new p035n0.k(cVar2, i12, tVar3, null, list, null);
                                tVar = tVar3;
                            }
                            z3 = false;
                            if (z3) {
                                i3 = 4;
                            } else {
                                i3 = 0;
                            }
                            if (z4) {
                                i3 |= 32;
                                cVar2 = cVar4;
                            } else {
                                cVar2 = cVar;
                            }
                            int i13 = i3;
                            if (list3 != null) {
                                list = list3;
                            } else {
                                list = Z.f2178n;
                            }
                            kVar2 = new p035n0.k(cVar2, i13, tVar3, null, list, null);
                            tVar = tVar3;
                        } else if (iIntValue == 11) {
                            p028k1.c cVar6 = cVar3.f72a;
                            boolean z5 = cVar3.f73b;
                            if (list3 != null) {
                                i4 = 48;
                                listSingletonList = list3;
                            } else {
                                C0135m c0135m = new C0135m();
                                c0135m.m = p037o.C.m("application/cea-608");
                                listSingletonList = Collections.singletonList(new C0136n(c0135m));
                                i4 = 16;
                            }
                            String str = c0136n.f4137k;
                            tVar = tVar3;
                            if (!TextUtils.isEmpty(str)) {
                                if (p037o.C.b(str, "audio/mp4a-latm") == null) {
                                    i4 |= 2;
                                }
                                if (p037o.C.b(str, "video/avc") == null) {
                                    i4 |= 4;
                                }
                            }
                            kVar2 = new C(2, !z5 ? 1 : 0, !z5 ? cVar4 : cVar6, tVar, new E.B(i4, listSingletonList));
                        } else if (iIntValue != 13) {
                            tVar = tVar3;
                            j3 = j3;
                            arrayList = arrayList;
                            c0177a = null;
                        } else {
                            j3 = j3;
                            arrayList = arrayList;
                            c0177a = new A(c0136n.f4130d, tVar3, cVar3.f72a, cVar3.f73b);
                            tVar = tVar3;
                        }
                        c0177a = kVar2;
                    } else {
                        tVar = tVar3;
                        j3 = j3;
                        arrayList = arrayList;
                        c0177a = new p032m0.d(0L);
                    }
                    c0177a.getClass();
                    try {
                        zG = c0177a.g(c0109l);
                        i2 = 0;
                        c0109l.f2373o = 0;
                    } catch (EOFException unused3) {
                        i2 = 0;
                        c0109l.f2373o = 0;
                        zG = false;
                    } catch (Throwable th) {
                        c0109l.f2373o = 0;
                        throw th;
                    }
                    if (zG) {
                        bVar = new b(c0177a, c0136n, tVar, cVar3.f72a, cVar3.f73b);
                        break;
                    }
                    C0136n c0136n2 = c0136n;
                    if (oVar2 == null && (iIntValue == iN || iIntValue == iN2 || iIntValue == iO || iIntValue == 11)) {
                        oVar2 = c0177a;
                    }
                    i9 = i10 + 1;
                    c0136n = c0136n2;
                    arrayList = arrayList;
                    j3 = j3;
                }
            } else {
                T.o oVar3 = bVar2.f66a;
                p044r.k.g(!((oVar3 instanceof C) || (oVar3 instanceof p035n0.k)));
                oVar3.getClass().toString();
                if (oVar3 instanceof A) {
                    dVar = new A(bVar2.f67b.f4130d, bVar2.f68c, bVar2.f69d, bVar2.f70e);
                } else if (oVar3 instanceof C0180d) {
                    dVar = new C0180d(0);
                } else if (oVar3 instanceof C0177a) {
                    dVar = new C0177a();
                } else if (oVar3 instanceof C0179c) {
                    dVar = new C0179c();
                } else {
                    if (!(oVar3 instanceof p032m0.d)) {
                        throw new IllegalStateException("Unexpected extractor type for recreation: ".concat(oVar3.getClass().getSimpleName()));
                    }
                    dVar = new p032m0.d(0);
                }
                bVar = new b(dVar, bVar2.f67b, bVar2.f68c, bVar2.f69d, bVar2.f70e);
                j3 = j3;
                i2 = 0;
            }
            b bVar3 = bVar;
            this.f117L = bVar3;
            T.o oVar4 = bVar3.f66a;
            if ((((oVar4 instanceof C0180d) || (oVar4 instanceof C0177a) || (oVar4 instanceof C0179c) || (oVar4 instanceof p032m0.d)) ? 1 : i2) != 0) {
                u uVar = this.f118M;
                long jB = jO != j2 ? tVar2.b(jO) : j3;
                if (uVar.f215e0 != jB) {
                    uVar.f215e0 = jB;
                    t[] tVarArr = uVar.f191E;
                    int length2 = tVarArr.length;
                    for (int i14 = i2; i14 < length2; i14++) {
                        t tVar4 = tVarArr[i14];
                        if (tVar4.f1321F != jB) {
                            tVar4.f1321F = jB;
                            tVar4.f1347z = true;
                        }
                    }
                }
            } else {
                u uVar2 = this.f118M;
                if (uVar2.f215e0 != 0) {
                    uVar2.f215e0 = 0L;
                    t[] tVarArr2 = uVar2.f191E;
                    int length3 = tVarArr2.length;
                    for (int i15 = i2; i15 < length3; i15++) {
                        t tVar5 = tVarArr2[i15];
                        if (tVar5.f1321F != 0) {
                            tVar5.f1321F = 0L;
                            tVar5.f1347z = true;
                        }
                    }
                }
            }
            this.f118M.f193G.clear();
            this.f117L.f66a.c(this.f118M);
        } else {
            i2 = 0;
        }
        u uVar3 = this.f118M;
        C0133k c0133k = uVar3.f216f0;
        int i16 = p044r.w.f4543a;
        C0133k c0133k2 = this.f112G;
        if (!Objects.equals(c0133k, c0133k2)) {
            uVar3.f216f0 = c0133k2;
            int i17 = i2;
            while (true) {
                t[] tVarArr3 = uVar3.f191E;
                if (i17 >= tVarArr3.length) {
                    break;
                }
                if (uVar3.f209X[i17]) {
                    t tVar6 = tVarArr3[i17];
                    tVar6.f185I = c0133k2;
                    tVar6.f1347z = true;
                }
                i17++;
            }
        }
        return c0109l;
    }

    @Override // P.l
    public final void w() {
        this.f121P = true;
    }
}
