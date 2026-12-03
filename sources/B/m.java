package B;

import L.C0057m;
import L.InterfaceC0069z;
import L.c0;
import L.k0;
import S0.G;
import S0.I;
import S0.Z;
import android.net.Uri;
import android.util.SparseArray;
import java.io.IOException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p037o.B;
import p037o.C;
import p037o.C0135m;
import p037o.C0136n;
import p037o.D;
import p037o.P;
import p052v.L;
import p052v.M;
import p052v.h0;

/* JADX INFO: loaded from: classes.dex */
public final class m implements L.A, C.s {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f133A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public k0 f134B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public u[] f135C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public u[] f136D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f137E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public C0057m f138F;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f139j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C.c f140k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final A.c f141l;
    public final p048t.z m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final A.j f142n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final A.f f143o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final k f144p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final A.f f145q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final P.e f146r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final IdentityHashMap f147s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final A.c f148t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final k f149u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f150v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f151w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final w.j f152x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final A.c f153y = new A.c(this, 4);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public InterfaceC0069z f154z;

    public m(c cVar, C.c cVar2, A.c cVar3, p048t.z zVar, A.j jVar, A.f fVar, k kVar, A.f fVar2, P.e eVar, k kVar2, boolean z2, int i2, w.j jVar2) {
        this.f139j = cVar;
        this.f140k = cVar2;
        this.f141l = cVar3;
        this.m = zVar;
        this.f142n = jVar;
        this.f143o = fVar;
        this.f144p = kVar;
        this.f145q = fVar2;
        this.f146r = eVar;
        this.f149u = kVar2;
        this.f150v = z2;
        this.f151w = i2;
        this.f152x = jVar2;
        kVar2.getClass();
        G g2 = I.f2152k;
        Z z3 = Z.f2178n;
        this.f138F = new C0057m(z3, z3);
        this.f147s = new IdentityHashMap();
        this.f148t = new A.c(5);
        this.f135C = new u[0];
        this.f136D = new u[0];
    }

    public static C0136n j(C0136n c0136n, C0136n c0136n2, boolean z2) {
        B b2;
        int i2;
        String str;
        String str2;
        I i3;
        int i4;
        int i5;
        String str3;
        G g2 = I.f2152k;
        Z z3 = Z.f2178n;
        if (c0136n2 != null) {
            str2 = c0136n2.f4137k;
            b2 = c0136n2.f4138l;
            i4 = c0136n2.f4116C;
            i2 = c0136n2.f4131e;
            i5 = c0136n2.f4132f;
            str = c0136n2.f4130d;
            str3 = c0136n2.f4128b;
            i3 = c0136n2.f4129c;
        } else {
            String strT = p044r.w.t(c0136n.f4137k, 1);
            b2 = c0136n.f4138l;
            if (z2) {
                i4 = c0136n.f4116C;
                i2 = c0136n.f4131e;
                i5 = c0136n.f4132f;
                str = c0136n.f4130d;
                str3 = c0136n.f4128b;
                str2 = strT;
                i3 = c0136n.f4129c;
            } else {
                i2 = 0;
                str = null;
                str2 = strT;
                i3 = z3;
                i4 = -1;
                i5 = 0;
                str3 = null;
            }
        }
        String strD = C.d(str2);
        int i6 = z2 ? c0136n.f4134h : -1;
        int i7 = z2 ? c0136n.f4135i : -1;
        C0135m c0135m = new C0135m();
        c0135m.f4089a = c0136n.f4127a;
        c0135m.f4090b = str3;
        c0135m.f4091c = I.j(i3);
        c0135m.f4100l = C.m(c0136n.m);
        c0135m.m = C.m(strD);
        c0135m.f4098j = str2;
        c0135m.f4099k = b2;
        c0135m.f4096h = i6;
        c0135m.f4097i = i7;
        c0135m.f4079B = i4;
        c0135m.f4093e = i2;
        c0135m.f4094f = i5;
        c0135m.f4092d = str;
        return new C0136n(c0135m);
    }

    @Override // C.s
    public final void a() {
        for (u uVar : this.f135C) {
            P.p pVar = uVar.f226s;
            ArrayList arrayList = uVar.f230w;
            if (!arrayList.isEmpty()) {
                l lVar = (l) S0.r.j(arrayList);
                int iB = uVar.m.b(lVar);
                if (iB == 1) {
                    lVar.f125T = true;
                } else if (iB == 0) {
                    uVar.f187A.post(new p(0, uVar, lVar));
                } else if (iB == 2 && !uVar.f213c0 && pVar.d()) {
                    pVar.b();
                }
            }
        }
        this.f154z.s(this);
    }

    @Override // L.A
    public final long b(long j2, h0 h0Var) {
        for (u uVar : this.f136D) {
            if (uVar.f196J == 2) {
                j jVar = uVar.m;
                C.c cVar = jVar.f92g;
                int iO = jVar.f101q.o();
                Uri[] uriArr = jVar.f90e;
                C.j jVarA = (iO >= uriArr.length || iO == -1) ? null : cVar.a(true, uriArr[jVar.f101q.k()]);
                if (jVarA == null) {
                    break;
                }
                I i2 = jVarA.f312r;
                if (i2.isEmpty() || !jVarA.f337c) {
                    break;
                    break;
                }
                long j3 = jVarA.f303h - cVar.f272w;
                long j4 = j2 - j3;
                int iC = p044r.w.c(i2, Long.valueOf(j4), true);
                long j5 = ((C.g) i2.get(iC)).f287n;
                return h0Var.a(j4, j5, iC != i2.size() - 1 ? ((C.g) i2.get(iC + 1)).f287n : j5) + j3;
            }
        }
        return j2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0053 A[LOOP:1: B:17:0x0046->B:22:0x0053, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    /* JADX WARN: Code duplicated, block: B:31:0x0074  */
    /* JADX WARN: Code duplicated, block: B:33:0x007c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    /* JADX WARN: Code duplicated, block: B:36:0x008f  */
    /* JADX WARN: Code duplicated, block: B:44:0x009d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0056 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0057 A[EDGE_INSN: B:53:0x0057->B:24:0x0057 BREAK  A[LOOP:1: B:17:0x0046->B:22:0x0053], SYNTHETIC] */
    @Override // C.s
    public final boolean c(Uri uri, E.B b2, boolean z2) {
        long j2;
        int i2;
        int iU;
        C.b bVar;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = true;
        for (u uVar : this.f135C) {
            j jVar = uVar.m;
            Uri[] uriArr = jVar.f90e;
            if (p044r.w.k(uriArr, uri)) {
                if (!z2) {
                    k kVar = uVar.f225r;
                    P.i iVarM = p000a.a.m(jVar.f101q);
                    kVar.getClass();
                    A0.g gVarF = k.F(iVarM, b2);
                    if (gVarF != null && gVarF.f44a == 2) {
                        j2 = gVarF.f45b;
                    }
                    i2 = 0;
                    while (true) {
                        if (i2 < uriArr.length) {
                            i2 = -1;
                            break;
                        }
                        if (uriArr[i2].equals(uri)) {
                            break;
                        }
                        i2++;
                    }
                    if (i2 != -1 && (iU = jVar.f101q.u(i2)) != -1) {
                        jVar.f103s |= uri.equals(jVar.f99o);
                        if (j2 == -9223372036854775807L) {
                            if (jVar.f101q.i(j2, iU)) {
                                bVar = (C.b) jVar.f92g.m.get(uri);
                                if (bVar != null) {
                                    z3 = !C.b.a(bVar, j2);
                                } else {
                                    z3 = false;
                                }
                                z4 = z3;
                            }
                        }
                    }
                    if (z4 || j2 == -9223372036854775807L) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                }
                j2 = -9223372036854775807L;
                i2 = 0;
                while (true) {
                    if (i2 < uriArr.length) {
                        i2 = -1;
                        break;
                    }
                    if (uriArr[i2].equals(uri)) {
                        break;
                        break;
                    }
                    i2++;
                }
                if (i2 != -1) {
                    jVar.f103s |= uri.equals(jVar.f99o);
                    if (j2 == -9223372036854775807L) {
                        if (jVar.f101q.i(j2, iU)) {
                            bVar = (C.b) jVar.f92g.m.get(uri);
                            if (bVar != null) {
                                z3 = !C.b.a(bVar, j2);
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                            }
                        }
                    }
                }
                if (z4) {
                    z5 = false;
                } else {
                    z5 = false;
                }
            } else {
                z5 = true;
            }
            z6 &= z5;
        }
        this.f154z.s(this);
        return z6;
    }

    @Override // L.e0
    public final boolean d() {
        return this.f138F.d();
    }

    public final u e(String str, int i2, Uri[] uriArr, C0136n[] c0136nArr, C0136n c0136n, List list, Map map, long j2) {
        return new u(str, i2, this.f153y, new j(this.f139j, this.f140k, uriArr, c0136nArr, this.f141l, this.m, this.f148t, list, this.f152x), map, this.f146r, j2, c0136n, this.f142n, this.f143o, this.f144p, this.f145q, this.f151w);
    }

    @Override // L.A
    public final void f(InterfaceC0069z interfaceC0069z, long j2) {
        c cVar;
        boolean z2;
        List list;
        List list2;
        HashSet hashSet;
        int i2;
        boolean z3;
        int i3;
        boolean z4;
        Uri[] uriArr;
        this.f154z = interfaceC0069z;
        C.c cVar2 = this.f140k;
        cVar2.getClass();
        cVar2.f263n.add(this);
        C.m mVar = cVar2.f268s;
        mVar.getClass();
        List list3 = mVar.f329f;
        List list4 = mVar.f328e;
        Map map = Collections.EMPTY_MAP;
        boolean zIsEmpty = list4.isEmpty();
        List list5 = mVar.f330g;
        int i4 = 0;
        this.f133A = 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        c cVar3 = this.f139j;
        boolean z5 = this.f150v;
        if (zIsEmpty) {
            cVar = cVar3;
            z2 = z5;
            list = list3;
            list2 = list5;
        } else {
            C0136n c0136n = mVar.f331h;
            int size = list4.size();
            int[] iArr = new int[size];
            int i5 = 0;
            int i6 = 0;
            while (true) {
                list2 = list5;
                if (i5 >= list4.size()) {
                    break;
                }
                C0136n c0136n2 = ((C.l) list4.get(i5)).f321b;
                int i7 = c0136n2.f4147v;
                String str = c0136n2.f4137k;
                if (i7 > 0 || p044r.w.t(str, 2) != null) {
                    iArr[i5] = 2;
                    i6++;
                } else if (p044r.w.t(str, 1) != null) {
                    iArr[i5] = 1;
                    i4++;
                } else {
                    iArr[i5] = -1;
                }
                i5++;
                list5 = list2;
            }
            if (i6 > 0) {
                z4 = false;
                i3 = i6;
                z3 = true;
            } else if (i4 < size) {
                z3 = false;
                i3 = size - i4;
                z4 = true;
            } else {
                z3 = false;
                i3 = size;
                z4 = false;
            }
            Uri[] uriArr2 = new Uri[i3];
            C0136n[] c0136nArr = new C0136n[i3];
            int[] iArr2 = new int[i3];
            int i8 = 0;
            int i9 = 0;
            while (i8 < list4.size()) {
                if (z3) {
                    uriArr = uriArr2;
                    if (iArr[i8] == 2) {
                    }
                    i8++;
                    uriArr2 = uriArr;
                } else {
                    uriArr = uriArr2;
                }
                if (!z4 || iArr[i8] != 1) {
                    C.l lVar = (C.l) list4.get(i8);
                    uriArr[i9] = lVar.f320a;
                    c0136nArr[i9] = lVar.f321b;
                    iArr2[i9] = i8;
                    i9++;
                }
                i8++;
                uriArr2 = uriArr;
            }
            Uri[] uriArr3 = uriArr2;
            String str2 = c0136nArr[0].f4137k;
            int iS = p044r.w.s(str2, 2);
            int iS2 = p044r.w.s(str2, 1);
            boolean z6 = (iS2 == 1 || (iS2 == 0 && list3.isEmpty())) && iS <= 1 && iS2 + iS > 0;
            cVar = cVar3;
            list = list3;
            z2 = z5;
            u uVarE = e("main", (z3 || iS2 <= 0) ? 0 : 1, uriArr3, c0136nArr, mVar.f331h, mVar.f332i, map, j2);
            arrayList.add(uVarE);
            arrayList2.add(iArr2);
            if (z2 && z6) {
                ArrayList arrayList3 = new ArrayList();
                if (iS > 0) {
                    C0136n[] c0136nArr2 = new C0136n[i3];
                    int i10 = 0;
                    while (i10 < i3) {
                        C0136n c0136n3 = c0136nArr[i10];
                        String strT = p044r.w.t(c0136n3.f4137k, 2);
                        String strD = C.d(strT);
                        C0135m c0135m = new C0135m();
                        c0135m.f4089a = c0136n3.f4127a;
                        c0135m.f4090b = c0136n3.f4128b;
                        c0135m.f4091c = I.j(c0136n3.f4129c);
                        c0135m.f4100l = C.m(c0136n3.m);
                        c0135m.m = C.m(strD);
                        c0135m.f4098j = strT;
                        c0135m.f4099k = c0136n3.f4138l;
                        c0135m.f4096h = c0136n3.f4134h;
                        c0135m.f4097i = c0136n3.f4135i;
                        c0135m.f4107t = c0136n3.f4146u;
                        c0135m.f4108u = c0136n3.f4147v;
                        c0135m.f4109v = c0136n3.f4148w;
                        c0135m.f4093e = c0136n3.f4131e;
                        c0135m.f4094f = c0136n3.f4132f;
                        c0136nArr2[i10] = new C0136n(c0135m);
                        i10++;
                        c0136nArr = c0136nArr;
                    }
                    C0136n[] c0136nArr3 = c0136nArr;
                    arrayList3.add(new P("main", c0136nArr2));
                    if (iS2 > 0 && (c0136n != null || list.isEmpty())) {
                        arrayList3.add(new P("main:audio", j(c0136nArr3[0], c0136n, false)));
                    }
                    List list6 = mVar.f332i;
                    if (list6 != null) {
                        for (int i11 = 0; i11 < list6.size(); i11++) {
                            arrayList3.add(new P(z.h("main:cc:", i11), cVar.b((C0136n) list6.get(i11))));
                        }
                    }
                } else {
                    C0136n[] c0136nArr4 = new C0136n[i3];
                    for (int i12 = 0; i12 < i3; i12++) {
                        c0136nArr4[i12] = j(c0136nArr[i12], c0136n, true);
                    }
                    arrayList3.add(new P("main", c0136nArr4));
                }
                C0135m c0135m2 = new C0135m();
                c0135m2.f4089a = "ID3";
                c0135m2.m = C.m("application/id3");
                P p2 = new P("main:id3", new C0136n(c0135m2));
                arrayList3.add(p2);
                uVarE.F((P[]) arrayList3.toArray(new P[0]), arrayList3.indexOf(p2));
            } else {
                cVar = cVar;
            }
        }
        ArrayList arrayList4 = new ArrayList(list.size());
        ArrayList arrayList5 = new ArrayList(list.size());
        ArrayList arrayList6 = new ArrayList(list.size());
        HashSet hashSet2 = new HashSet();
        int i13 = 0;
        while (i13 < list.size()) {
            List list7 = list;
            String str3 = ((C.k) list7.get(i13)).f319c;
            if (hashSet2.add(str3)) {
                arrayList4.clear();
                arrayList5.clear();
                arrayList6.clear();
                boolean z7 = true;
                for (int i14 = 0; i14 < list7.size(); i14++) {
                    String str4 = ((C.k) list7.get(i14)).f319c;
                    int i15 = p044r.w.f4543a;
                    if (str3.equals(str4)) {
                        C.k kVar = (C.k) list7.get(i14);
                        arrayList6.add(Integer.valueOf(i14));
                        Uri uri = kVar.f317a;
                        C0136n c0136n4 = kVar.f318b;
                        arrayList4.add(uri);
                        arrayList5.add(c0136n4);
                        z7 &= p044r.w.s(c0136n4.f4137k, 1) == 1;
                    }
                }
                String strConcat = "audio:".concat(str3);
                int i16 = p044r.w.f4543a;
                list = list7;
                hashSet = hashSet2;
                i2 = i13;
                u uVarE2 = e(strConcat, 1, (Uri[]) arrayList4.toArray(new Uri[0]), (C0136n[]) arrayList5.toArray(new C0136n[0]), null, Collections.EMPTY_LIST, map, j2);
                arrayList2.add(p000a.a.R(arrayList6));
                arrayList.add(uVarE2);
                if (z2 && z7) {
                    uVarE2.F(new P[]{new P(strConcat, (C0136n[]) arrayList5.toArray(new C0136n[0]))}, new int[0]);
                }
            } else {
                hashSet = hashSet2;
                i2 = i13;
                list = list7;
            }
            i13 = i2 + 1;
            hashSet2 = hashSet;
        }
        this.f137E = arrayList.size();
        for (int i17 = 0; i17 < list2.size(); i17++) {
            C.k kVar2 = (C.k) list2.get(i17);
            String str5 = "subtitle:" + i17 + ":" + kVar2.f319c;
            C0136n c0136n5 = kVar2.f318b;
            u uVarE3 = e(str5, 3, new Uri[]{kVar2.f317a}, new C0136n[]{c0136n5}, null, Collections.EMPTY_LIST, map, j2);
            arrayList2.add(new int[]{i17});
            arrayList.add(uVarE3);
            uVarE3.F(new P[]{new P(str5, cVar.b(c0136n5))}, new int[0]);
        }
        this.f135C = (u[]) arrayList.toArray(new u[0]);
        this.f133A = this.f135C.length;
        for (int i18 = 0; i18 < this.f137E; i18++) {
            this.f135C[i18].m.f97l = true;
        }
        for (u uVar : this.f135C) {
            if (!uVar.f199M) {
                L l2 = new L();
                l2.f5050a = uVar.f210Y;
                uVar.o(new M(l2));
            }
        }
        this.f136D = this.f135C;
    }

    @Override // L.e0
    public final long g() {
        return this.f138F.g();
    }

    @Override // L.A
    public final long h() {
        return -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x026d  */
    /* JADX WARN: Code duplicated, block: B:156:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:85:0x019b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r31v0 */
    /* JADX WARN: Type inference failed for: r31v1 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
    /* JADX WARN: Type inference failed for: r9v52 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    @Override // L.A
    public final long i(O.t[] tVarArr, boolean[] zArr, c0[] c0VarArr, boolean[] zArr2, long j2) {
        IdentityHashMap identityHashMap;
        int i2;
        int[] iArr;
        boolean z2;
        j jVar;
        int i3;
        int i4;
        int i5;
        Object[] objArr;
        int[] iArr2;
        u[] uVarArr;
        u uVar;
        boolean z3;
        boolean z4;
        Object[] objArr2;
        int i6;
        Object[] objArr3;
        Object[] objArr4;
        int i7;
        int[] iArr3 = new int[tVarArr.length];
        int[] iArr4 = new int[tVarArr.length];
        int i8 = 0;
        while (true) {
            int length = tVarArr.length;
            identityHashMap = this.f147s;
            if (i8 >= length) {
                break;
            }
            c0 c0Var = c0VarArr[i8];
            iArr3[i8] = c0Var == null ? -1 : ((Integer) identityHashMap.get(c0Var)).intValue();
            iArr4[i8] = -1;
            O.t tVar = tVarArr[i8];
            if (tVar != null) {
                P pL = tVar.l();
                int i9 = 0;
                while (true) {
                    u[] uVarArr2 = this.f135C;
                    if (i9 >= uVarArr2.length) {
                        break;
                    }
                    u uVar2 = uVarArr2[i9];
                    uVar2.a();
                    if (uVar2.f204R.b(pL) != -1) {
                        iArr4[i8] = i9;
                        break;
                    }
                    i9++;
                }
            }
            i8++;
        }
        identityHashMap.clear();
        int length2 = tVarArr.length;
        int length3 = tVarArr.length;
        c0[] c0VarArr2 = new c0[length3];
        int length4 = tVarArr.length;
        O.t[] tVarArr2 = new O.t[length4];
        boolean z5 = false;
        u[] uVarArr3 = new u[this.f135C.length];
        int i10 = length3;
        int i11 = 0;
        int i12 = 0;
        boolean z6 = false;
        Object[] objArr5 = new c0[length2];
        Object[] objArr6 = c0VarArr2;
        while (true) {
            Object[] objArr7 = objArr6;
            if (i11 >= this.f135C.length) {
                boolean z7 = z5;
                System.arraycopy(objArr5, z7 ? 1 : 0, c0VarArr, z7 ? 1 : 0, length2);
                u[] uVarArr4 = (u[]) p044r.w.L(i12, uVarArr3);
                this.f136D = uVarArr4;
                Z zK = I.k(uVarArr4);
                AbstractList abstractListU = S0.r.u(zK, new A0.a(1));
                this.f149u.getClass();
                this.f138F = new C0057m(zK, abstractListU);
                return j2;
            }
            ?? r7 = z5;
            boolean z8 = true;
            while (true) {
                i2 = length2;
                if (r7 >= tVarArr.length) {
                    break;
                }
                objArr7[r7] = iArr3[r7] == i11 ? c0VarArr[r7] : null;
                tVarArr2[r7] = iArr4[r7] == i11 ? tVarArr[r7] : null;
                length2 = i2;
                r7++;
            }
            u uVar3 = this.f135C[i11];
            P.p pVar = uVar3.f226s;
            int i13 = i11;
            j jVar2 = uVar3.m;
            Uri[] uriArr = jVar2.f90e;
            C.c cVar = jVar2.f92g;
            Object[] objArr8 = objArr5;
            ArrayList arrayList = uVar3.f230w;
            uVar3.a();
            int i14 = uVar3.f200N;
            ?? r6 = z5;
            while (r6 < length4) {
                ?? r31 = r6;
                o oVar = (o) objArr7[r6];
                if (oVar != null && (tVarArr2[r31 == true ? 1 : 0] == null || !zArr[r31 == true ? 1 : 0])) {
                    uVar3.f200N--;
                    if (oVar.f169l != -1) {
                        u uVar4 = oVar.f168k;
                        int i15 = oVar.f167j;
                        uVar4.a();
                        uVar4.f206T.getClass();
                        int i16 = uVar4.f206T[i15];
                        p044r.k.g(uVar4.W[i16]);
                        uVar4.W[i16] = z5;
                        oVar.f169l = -1;
                    }
                    objArr7[r31 == true ? 1 : 0] = null;
                }
                pVar = pVar;
                tVarArr2 = tVarArr2;
                r6 = (r31 == true ? 1 : 0) + 1;
            }
            P.p pVar2 = pVar;
            O.t[] tVarArr3 = tVarArr2;
            if (z6) {
                iArr = iArr3;
                z2 = true;
            } else {
                if (uVar3.f212b0) {
                    if (i14 != 0) {
                        iArr = iArr3;
                    }
                    iArr = iArr3;
                    z2 = true;
                } else {
                    iArr = iArr3;
                    if (j2 != uVar3.f210Y) {
                        z2 = true;
                    }
                }
                z2 = z5;
            }
            O.t tVar2 = jVar2.f101q;
            boolean z9 = z2;
            O.t tVar3 = tVar2;
            ?? r9 = z5;
            while (r9 < length4) {
                ?? r32 = r9;
                O.t tVar4 = tVarArr3[r32 == true ? 1 : 0];
                if (tVar4 == null) {
                    i7 = length4;
                } else {
                    i7 = length4;
                    boolean z10 = z9;
                    int iB = uVar3.f204R.b(tVar4.l());
                    if (iB == uVar3.f207U) {
                        C.b bVar = (C.b) cVar.m.get(uriArr[jVar2.f101q.k()]);
                        if (bVar != null) {
                            bVar.f257t = z5;
                        }
                        jVar2.f101q = tVar4;
                        tVar3 = tVar4;
                    }
                    if (objArr7[r32 == true ? 1 : 0] == null) {
                        uVar3.f200N++;
                        o oVar2 = new o(uVar3, iB);
                        objArr7[r32 == true ? 1 : 0] = oVar2;
                        zArr2[r32 == true ? 1 : 0] = z8;
                        if (uVar3.f206T != null) {
                            oVar2.b();
                            if (z10) {
                                z9 = z10;
                            } else {
                                t tVar5 = uVar3.f191E[uVar3.f206T[iB]];
                                z9 = (tVar5.n() == 0 || tVar5.A(j2, z8)) ? false : true;
                            }
                        } else {
                            z9 = z10;
                        }
                    } else {
                        z9 = z10;
                    }
                }
                length4 = i7;
                z5 = false;
                z8 = true;
                r9 = (r32 == true ? 1 : 0) + 1;
            }
            int i17 = length4;
            boolean z11 = z9;
            if (uVar3.f200N == 0) {
                C.b bVar2 = (C.b) cVar.m.get(uriArr[jVar2.f101q.k()]);
                if (bVar2 != null) {
                    bVar2.f257t = false;
                }
                jVar2.f98n = null;
                uVar3.f202P = null;
                uVar3.a0 = true;
                arrayList.clear();
                if (pVar2.d()) {
                    if (uVar3.f198L) {
                        for (t tVar6 : uVar3.f191E) {
                            tVar6.g();
                        }
                    }
                    pVar2.b();
                } else {
                    uVar3.G();
                }
                jVar = jVar2;
                i6 = i10;
                i4 = i2;
                i5 = i13;
                objArr2 = objArr8;
                z4 = z11;
                iArr2 = iArr4;
                uVarArr = uVarArr3;
                uVar = uVar3;
            } else {
                boolean z12 = true;
                if (arrayList.isEmpty()) {
                    jVar = jVar2;
                    i3 = i10;
                    i4 = i2;
                    i5 = i13;
                    objArr = objArr8;
                    iArr2 = iArr4;
                    uVarArr = uVarArr3;
                    uVar = uVar3;
                    z3 = z6;
                    z4 = z11;
                    objArr2 = objArr;
                } else {
                    int i18 = p044r.w.f4543a;
                    if (Objects.equals(tVar3, tVar2)) {
                        jVar = jVar2;
                        i3 = i10;
                        i4 = i2;
                        i5 = i13;
                        objArr = objArr8;
                        iArr2 = iArr4;
                        uVarArr = uVarArr3;
                        uVar = uVar3;
                    } else {
                        if (uVar3.f212b0) {
                            jVar = jVar2;
                            i3 = i10;
                            i4 = i2;
                            i5 = i13;
                            objArr3 = objArr8;
                            iArr2 = iArr4;
                            uVarArr = uVarArr3;
                            uVar = uVar3;
                        } else {
                            long j3 = j2 < 0 ? -j2 : 0L;
                            l lVarZ = uVar3.z();
                            long j4 = j3;
                            M.o[] oVarArrA = jVar2.a(lVarZ, j2);
                            jVar = jVar2;
                            i3 = i10;
                            i4 = i2;
                            i5 = i13;
                            Object[] objArr9 = objArr8;
                            iArr2 = iArr4;
                            uVarArr = uVarArr3;
                            O.t tVar7 = tVar3;
                            uVar = uVar3;
                            tVar7.h(j2, j4, -9223372036854775807L, uVar3.f231x, oVarArrA);
                            if (tVar7.k() != jVar.f93h.a(lVarZ.m)) {
                                z12 = true;
                                objArr3 = objArr9;
                            } else {
                                z12 = true;
                                objArr = objArr9;
                            }
                        }
                        uVar.a0 = z12;
                        z3 = z12;
                        z4 = z3;
                        objArr2 = objArr3;
                    }
                    z3 = z6;
                    z4 = z11;
                    objArr2 = objArr;
                }
                if (z4) {
                    uVar.H(j2, z3);
                    i6 = i3;
                    int i19 = 0;
                    while (i19 < i6) {
                        if (objArr7[i19] != null) {
                            zArr2[i19] = z12;
                        }
                        i19++;
                        z12 = true;
                    }
                } else {
                    i6 = i3;
                }
            }
            ArrayList arrayList2 = uVar.f188B;
            arrayList2.clear();
            for (int i20 = 0; i20 < i6; i20++) {
                Object obj = objArr7[i20];
                if (obj != null) {
                    arrayList2.add((o) obj);
                }
            }
            uVar.f212b0 = true;
            int i21 = 0;
            boolean z13 = false;
            Object[] objArr10 = objArr2;
            while (i21 < tVarArr.length) {
                Object obj2 = objArr7[i21];
                int i22 = i5;
                if (iArr2[i21] == i22) {
                    obj2.getClass();
                    objArr4 = objArr10;
                    objArr4[i21] = obj2;
                    identityHashMap.put(obj2, Integer.valueOf(i22));
                    z13 = true;
                } else {
                    objArr4 = objArr10;
                    if (iArr[i21] == i22) {
                        p044r.k.g(obj2 == null);
                    }
                }
                i21++;
                objArr10 = objArr4;
                i5 = i22;
            }
            Object[] objArr11 = objArr10;
            int i23 = i5;
            int i24 = i12;
            if (z13) {
                uVarArr[i24] = uVar;
                i12 = i24 + 1;
                if (i24 == 0) {
                    jVar.f97l = true;
                    if (z4) {
                        ((SparseArray) this.f148t.f1k).clear();
                        z6 = true;
                    } else {
                        u[] uVarArr5 = this.f136D;
                        if (uVarArr5.length == 0 || uVar != uVarArr5[0]) {
                            ((SparseArray) this.f148t.f1k).clear();
                            z6 = true;
                        }
                    }
                } else {
                    jVar.f97l = i23 < this.f137E;
                }
            }
            i11 = i23 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            objArr6 = objArr7;
            uVarArr3 = uVarArr;
            tVarArr2 = tVarArr3;
            length2 = i4;
            z5 = false;
            i10 = i6;
            objArr5 = objArr11;
            length4 = i17;
        }
    }

    @Override // L.A
    public final k0 n() {
        k0 k0Var = this.f134B;
        k0Var.getClass();
        return k0Var;
    }

    @Override // L.e0
    public final boolean o(M m) {
        if (this.f134B != null) {
            return this.f138F.o(m);
        }
        for (u uVar : this.f135C) {
            if (!uVar.f199M) {
                L l2 = new L();
                l2.f5050a = uVar.f210Y;
                uVar.o(new M(l2));
            }
        }
        return false;
    }

    @Override // L.e0
    public final long p() {
        return this.f138F.p();
    }

    @Override // L.A
    public final void q() throws IOException {
        for (u uVar : this.f135C) {
            uVar.D();
            if (uVar.f213c0 && !uVar.f199M) {
                throw D.a(null, "Loading finished before preparation is complete.");
            }
        }
    }

    @Override // L.A
    public final long t(long j2) {
        u[] uVarArr = this.f136D;
        if (uVarArr.length > 0) {
            boolean zH = uVarArr[0].H(j2, false);
            int i2 = 1;
            while (true) {
                u[] uVarArr2 = this.f136D;
                if (i2 >= uVarArr2.length) {
                    break;
                }
                uVarArr2[i2].H(j2, zH);
                i2++;
            }
            if (zH) {
                ((SparseArray) this.f148t.f1k).clear();
            }
        }
        return j2;
    }

    @Override // L.A
    public final void u(long j2) throws Throwable {
        for (u uVar : this.f136D) {
            if (uVar.f198L && !uVar.B()) {
                int length = uVar.f191E.length;
                for (int i2 = 0; i2 < length; i2++) {
                    uVar.f191E[i2].f(j2, uVar.W[i2]);
                }
            }
        }
    }

    @Override // L.e0
    public final void v(long j2) {
        this.f138F.v(j2);
    }
}
