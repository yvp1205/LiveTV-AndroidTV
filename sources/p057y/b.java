package p057y;

import A.f;
import A.j;
import B.k;
import H.p;
import L.A;
import L.C0057m;
import L.InterfaceC0069z;
import L.T;
import L.b0;
import L.c0;
import L.d0;
import L.e0;
import L.k0;
import M.d;
import M.i;
import O.t;
import P.e;
import P.q;
import S0.G;
import S0.I;
import S0.Z;
import S0.r;
import android.util.Pair;
import android.util.SparseArray;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p037o.C;
import p037o.C0135m;
import p037o.C0136n;
import p037o.P;
import p044r.w;
import p048t.z;
import p052v.M;
import p052v.h0;
import p059z.a;
import p059z.c;
import p059z.g;
import p059z.h;
import p059z.m;

/* JADX INFO: loaded from: classes.dex */
public final class b implements A, d0, i {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final Pattern f5666I = Pattern.compile("CC([1-4])=(.+)");

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final Pattern f5667J = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public C0057m f5670C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public c f5671D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f5672E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public List f5673F;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public long f5675H;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f5676j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p f5677k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final z f5678l;
    public final j m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final k f5679n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final T f5680o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f5681p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final q f5682q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final e f5683r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final k0 f5684s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final a[] f5685t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final k f5686u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final n f5687v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final f f5689x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final f f5690y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public InterfaceC0069z f5691z;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f5674G = true;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public M.j[] f5668A = new M.j[0];

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public k[] f5669B = new k[0];

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final IdentityHashMap f5688w = new IdentityHashMap();

    public b(int i2, c cVar, T t2, int i3, p pVar, z zVar, j jVar, f fVar, k kVar, f fVar2, long j2, q qVar, e eVar, k kVar2, d dVar, w.j jVar2) {
        int i4;
        int i5;
        int[][] iArr;
        boolean[] zArr;
        C0136n[] c0136nArrK;
        p059z.f fVarC;
        Integer num;
        this.f5676j = i2;
        this.f5671D = cVar;
        this.f5680o = t2;
        this.f5672E = i3;
        this.f5677k = pVar;
        this.f5678l = zVar;
        this.m = jVar;
        this.f5690y = fVar;
        this.f5679n = kVar;
        this.f5689x = fVar2;
        this.f5681p = j2;
        this.f5682q = qVar;
        this.f5683r = eVar;
        this.f5686u = kVar2;
        boolean z2 = true;
        this.f5687v = new n(cVar, dVar, eVar);
        int i6 = 0;
        kVar2.getClass();
        G g2 = I.f2152k;
        Z z3 = Z.f2178n;
        this.f5670C = new C0057m(z3, z3);
        h hVarB = cVar.b(i3);
        List list = hVarB.f5878d;
        this.f5673F = list;
        List list2 = hVarB.f5877c;
        int size = list2.size();
        HashMap map = new HashMap(r.a(size));
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i7 = 0; i7 < size; i7++) {
            map.put(Long.valueOf(((a) list2.get(i7)).f5836a), Integer.valueOf(i7));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i7));
            arrayList.add(arrayList2);
            sparseArray.put(i7, arrayList2);
        }
        int i8 = 0;
        while (i8 < size) {
            a aVar = (a) list2.get(i8);
            List list3 = aVar.f5840e;
            List list4 = aVar.f5841f;
            p059z.f fVarC2 = c(list3, "http://dashif.org/guidelines/trickmode");
            fVarC2 = fVarC2 == null ? c(list4, "http://dashif.org/guidelines/trickmode") : fVarC2;
            int iIntValue = (fVarC2 == null || (num = (Integer) map.get(Long.valueOf(Long.parseLong(fVarC2.f5869b)))) == null) ? i8 : num.intValue();
            if (iIntValue == i8 && (fVarC = c(list4, "urn:mpeg:dash:adaptation-set-switching:2016")) != null) {
                String str = fVarC.f5869b;
                int i9 = w.f4543a;
                String[] strArrSplit = str.split(",", -1);
                int length = strArrSplit.length;
                int i10 = 0;
                while (i10 < length) {
                    boolean z4 = z2;
                    Integer num2 = (Integer) map.get(Long.valueOf(Long.parseLong(strArrSplit[i10])));
                    if (num2 != null) {
                        iIntValue = Math.min(iIntValue, num2.intValue());
                    }
                    i10++;
                    z2 = z4;
                }
            }
            boolean z5 = z2;
            if (iIntValue != i8) {
                List list5 = (List) sparseArray.get(i8);
                List list6 = (List) sparseArray.get(iIntValue);
                list6.addAll(list5);
                sparseArray.put(i8, list6);
                arrayList.remove(list5);
            }
            i8++;
            z2 = z5;
        }
        boolean z6 = z2;
        int size2 = arrayList.size();
        int[][] iArr2 = new int[size2][];
        for (int i11 = 0; i11 < size2; i11++) {
            int[] iArrR = p000a.a.R((Collection) arrayList.get(i11));
            iArr2[i11] = iArrR;
            Arrays.sort(iArrR);
        }
        boolean[] zArr2 = new boolean[size2];
        C0136n[][] c0136nArr = new C0136n[size2][];
        int i12 = 0;
        int i13 = 0;
        while (i12 < size2) {
            int[] iArr3 = iArr2[i12];
            int length2 = iArr3.length;
            int i14 = i6;
            while (true) {
                if (i14 >= length2) {
                    iArr = iArr2;
                    break;
                }
                List list7 = ((a) list2.get(iArr3[i14])).f5838c;
                iArr = iArr2;
                while (i6 < list7.size()) {
                    if (!((m) list7.get(i6)).m.isEmpty()) {
                        zArr2[i12] = z6;
                        i13++;
                        break;
                    }
                    i6++;
                }
                i14++;
                iArr2 = iArr;
                i6 = 0;
            }
            int[] iArr4 = iArr[i12];
            int length3 = iArr4.length;
            int i15 = 0;
            while (true) {
                if (i15 >= length3) {
                    zArr = zArr2;
                    c0136nArrK = new C0136n[0];
                    break;
                }
                int i16 = iArr4[i15];
                a aVar2 = (a) list2.get(i16);
                List list8 = ((a) list2.get(i16)).f5839d;
                int[] iArr5 = iArr4;
                int i17 = 0;
                while (i17 < list8.size()) {
                    p059z.f fVar3 = (p059z.f) list8.get(i17);
                    int i18 = length3;
                    zArr = zArr2;
                    if ("urn:scte:dash:cc:cea-608:2015".equals(fVar3.f5868a)) {
                        C0135m c0135m = new C0135m();
                        c0135m.m = C.m("application/cea-608");
                        c0135m.f4089a = aVar2.f5836a + ":cea608";
                        c0136nArrK = k(fVar3, f5666I, new C0136n(c0135m));
                        break;
                    }
                    if ("urn:scte:dash:cc:cea-708:2015".equals(fVar3.f5868a)) {
                        C0135m c0135m2 = new C0135m();
                        c0135m2.m = C.m("application/cea-708");
                        c0135m2.f4089a = aVar2.f5836a + ":cea708";
                        c0136nArrK = k(fVar3, f5667J, new C0136n(c0135m2));
                        break;
                    }
                    i17++;
                    zArr2 = zArr;
                    length3 = i18;
                }
                i15++;
                iArr4 = iArr5;
            }
            c0136nArr[i12] = c0136nArrK;
            if (c0136nArrK.length != 0) {
                i13++;
            }
            i12++;
            zArr2 = zArr;
            iArr2 = iArr;
            i6 = 0;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        int size3 = list.size() + i13 + size2;
        P[] pArr = new P[size3];
        a[] aVarArr = new a[size3];
        int i19 = 0;
        int i20 = 0;
        while (i19 < size2) {
            int[] iArr7 = iArr6[i19];
            ArrayList arrayList3 = new ArrayList();
            int length4 = iArr7.length;
            int i21 = 0;
            while (i21 < length4) {
                arrayList3.addAll(((a) list2.get(iArr7[i21])).f5838c);
                i21++;
                size2 = size2;
            }
            int i22 = size2;
            int size4 = arrayList3.size();
            C0136n[] c0136nArr2 = new C0136n[size4];
            int i23 = 0;
            while (i23 < size4) {
                int i24 = size4;
                C0136n c0136n = ((m) arrayList3.get(i23)).f5891j;
                C0136n[][] c0136nArr3 = c0136nArr;
                C0135m c0135mA = c0136n.a();
                c0135mA.f4088K = jVar.a(c0136n);
                c0136nArr2[i23] = new C0136n(c0135mA);
                i23++;
                size4 = i24;
                c0136nArr = c0136nArr3;
            }
            C0136n[][] c0136nArr4 = c0136nArr;
            a aVar3 = (a) list2.get(iArr7[0]);
            int i25 = i20;
            long j3 = aVar3.f5836a;
            String string = j3 != -1 ? Long.toString(j3) : B.z.h("unset:", i19);
            int i26 = i25 + 1;
            if (zArr3[i19]) {
                i4 = i25 + 2;
            } else {
                i4 = i26;
                i26 = -1;
            }
            if (c0136nArr4[i19].length != 0) {
                i5 = i4 + 1;
            } else {
                i5 = i4;
                i4 = -1;
            }
            j(pVar, c0136nArr2);
            List list9 = list2;
            pArr[i25] = new P(string, c0136nArr2);
            int i27 = aVar3.f5837b;
            G g3 = I.f2152k;
            Z z7 = Z.f2178n;
            a aVar4 = new a(i27, 0, iArr7, i25, i26, i4, -1, z7);
            int i28 = i25;
            aVarArr[i28] = aVar4;
            int i29 = -1;
            if (i26 != -1) {
                String str2 = string + ":emsg";
                C0135m c0135m3 = new C0135m();
                c0135m3.f4089a = str2;
                c0135m3.m = C.m("application/x-emsg");
                pArr[i26] = new P(str2, new C0136n(c0135m3));
                a aVar5 = new a(5, 1, iArr7, i28, -1, -1, -1, z7);
                i28 = i28;
                aVarArr[i26] = aVar5;
                i29 = -1;
            }
            if (i4 != i29) {
                aVarArr[i4] = new a(3, 1, iArr7, i28, -1, -1, -1, I.k(c0136nArr4[i19]));
                j(pVar, c0136nArr4[i19]);
                pArr[i4] = new P(string + ":cc", c0136nArr4[i19]);
            }
            i19++;
            size2 = i22;
            i20 = i5;
            c0136nArr = c0136nArr4;
            list2 = list9;
        }
        int i30 = 0;
        while (i30 < list.size()) {
            g gVar = (g) list.get(i30);
            C0135m c0135m4 = new C0135m();
            c0135m4.f4089a = gVar.a();
            c0135m4.m = C.m("application/x-emsg");
            pArr[i20] = new P(gVar.a() + ":" + i30, new C0136n(c0135m4));
            G g4 = I.f2152k;
            aVarArr[i20] = new a(5, 2, new int[0], -1, -1, -1, i30, Z.f2178n);
            i30++;
            i20++;
        }
        Pair pairCreate = Pair.create(new k0(pArr), aVarArr);
        this.f5684s = (k0) pairCreate.first;
        this.f5685t = (a[]) pairCreate.second;
    }

    public static p059z.f c(List list, String str) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            p059z.f fVar = (p059z.f) list.get(i2);
            if (str.equals(fVar.f5868a)) {
                return fVar;
            }
        }
        return null;
    }

    public static void j(p pVar, C0136n[] c0136nArr) {
        for (int i2 = 0; i2 < c0136nArr.length; i2++) {
            C0136n c0136n = c0136nArr[i2];
            d dVar = (d) pVar.f804l;
            if (dVar.f1471a && ((p028k1.c) dVar.f1472b).a(c0136n)) {
                C0135m c0135mA = c0136n.a();
                String str = c0136n.f4137k;
                c0135mA.m = C.m("application/x-media3-cues");
                c0135mA.f4085H = ((p028k1.c) dVar.f1472b).c(c0136n);
                StringBuilder sb = new StringBuilder();
                sb.append(c0136n.f4139n);
                sb.append(str != null ? " ".concat(str) : "");
                c0135mA.f4098j = sb.toString();
                c0135mA.f4105r = Long.MAX_VALUE;
                c0136n = new C0136n(c0135mA);
            }
            c0136nArr[i2] = c0136n;
        }
    }

    public static C0136n[] k(p059z.f fVar, Pattern pattern, C0136n c0136n) {
        String str = fVar.f5869b;
        if (str == null) {
            return new C0136n[]{c0136n};
        }
        int i2 = w.f4543a;
        String[] strArrSplit = str.split(";", -1);
        C0136n[] c0136nArr = new C0136n[strArrSplit.length];
        for (int i3 = 0; i3 < strArrSplit.length; i3++) {
            Matcher matcher = pattern.matcher(strArrSplit[i3]);
            if (!matcher.matches()) {
                return new C0136n[]{c0136n};
            }
            int i4 = Integer.parseInt(matcher.group(1));
            C0135m c0135mA = c0136n.a();
            c0135mA.f4089a = c0136n.f4127a + ":" + i4;
            c0135mA.f4084G = i4;
            c0135mA.f4092d = matcher.group(2);
            c0136nArr[i3] = new C0136n(c0135mA);
        }
        return c0136nArr;
    }

    @Override // L.A
    public final long b(long j2, h0 h0Var) {
        for (M.j jVar : this.f5668A) {
            if (jVar.f1503j == 2) {
                return jVar.f1506n.b(j2, h0Var);
            }
        }
        return j2;
    }

    @Override // L.e0
    public final boolean d() {
        return this.f5670C.d();
    }

    public final int e(int i2, int[] iArr) {
        int i3 = iArr[i2];
        if (i3 != -1) {
            a[] aVarArr = this.f5685t;
            int i4 = aVarArr[i3].f5662e;
            for (int i5 = 0; i5 < iArr.length; i5++) {
                int i6 = iArr[i5];
                if (i6 == i4 && aVarArr[i6].f5660c == 0) {
                    return i5;
                }
            }
        }
        return -1;
    }

    @Override // L.A
    public final void f(InterfaceC0069z interfaceC0069z, long j2) {
        this.f5691z = interfaceC0069z;
        interfaceC0069z.a(this);
    }

    @Override // L.e0
    public final long g() {
        return this.f5670C.g();
    }

    @Override // L.A
    public final long h() {
        for (M.j jVar : this.f5668A) {
            jVar.getClass();
            try {
                boolean z2 = jVar.f1501G;
                jVar.f1501G = false;
                if (z2) {
                    return this.f5675H;
                }
            } catch (Throwable th) {
                jVar.f1501G = false;
                throw th;
            }
        }
        return -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // L.A
    public final long i(t[] tVarArr, boolean[] zArr, c0[] c0VarArr, boolean[] zArr2, long j2) throws Throwable {
        int i2;
        boolean z2;
        int[] iArr;
        int i3;
        int i4;
        int i5;
        P pA;
        I i6;
        int i7;
        m mVar;
        boolean z3;
        int[] iArr2 = new int[tVarArr.length];
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i9 >= tVarArr.length) {
                break;
            }
            t tVar = tVarArr[i9];
            if (tVar != null) {
                iArr2[i9] = this.f5684s.b(tVar.l());
            } else {
                iArr2[i9] = -1;
            }
            i9++;
        }
        for (int i10 = 0; i10 < tVarArr.length; i10++) {
            if (tVarArr[i10] == null || !zArr[i10]) {
                c0 c0Var = c0VarArr[i10];
                if (c0Var instanceof M.j) {
                    ((M.j) c0Var).B(this);
                } else if (c0Var instanceof M.h) {
                    M.h hVar = (M.h) c0Var;
                    M.j jVar = hVar.f1494n;
                    boolean[] zArr3 = jVar.m;
                    int i11 = hVar.f1493l;
                    p044r.k.g(zArr3[i11]);
                    jVar.m[i11] = false;
                }
                c0VarArr[i10] = null;
            }
        }
        int i12 = 0;
        while (true) {
            z2 = true;
            if (i12 >= tVarArr.length) {
                break;
            }
            c0 c0Var2 = c0VarArr[i12];
            if ((c0Var2 instanceof L.r) || (c0Var2 instanceof M.h)) {
                int iE = e(i12, iArr2);
                if (iE == -1) {
                    z3 = c0VarArr[i12] instanceof L.r;
                } else {
                    c0 c0Var3 = c0VarArr[i12];
                    z3 = (c0Var3 instanceof M.h) && ((M.h) c0Var3).f1491j == c0VarArr[iE];
                }
                if (!z3) {
                    c0 c0Var4 = c0VarArr[i12];
                    if (c0Var4 instanceof M.h) {
                        M.h hVar2 = (M.h) c0Var4;
                        M.j jVar2 = hVar2.f1494n;
                        boolean[] zArr4 = jVar2.m;
                        int i13 = hVar2.f1493l;
                        p044r.k.g(zArr4[i13]);
                        jVar2.m[i13] = false;
                    }
                    c0VarArr[i12] = null;
                }
            }
            i12++;
        }
        int i14 = 0;
        while (i14 < tVarArr.length) {
            t tVar2 = tVarArr[i14];
            if (tVar2 == null) {
                iArr = iArr2;
                i3 = i8;
                i4 = i14;
            } else {
                c0 c0Var5 = c0VarArr[i14];
                if (c0Var5 == null) {
                    zArr2[i14] = z2;
                    a aVar = this.f5685t[iArr2[i14]];
                    int i15 = aVar.f5660c;
                    if (i15 == 0) {
                        int i16 = aVar.f5663f;
                        boolean z4 = i16 != i2 ? z2 ? 1 : 0 : i8;
                        if (z4 != 0) {
                            pA = this.f5684s.a(i16);
                            i5 = z2 ? 1 : 0;
                        } else {
                            i5 = i8;
                            pA = null;
                        }
                        int i17 = aVar.f5664g;
                        if (i17 != i2) {
                            i6 = this.f5685t[i17].f5665h;
                        } else {
                            G g2 = I.f2152k;
                            i6 = Z.f2178n;
                        }
                        int size = i6.size() + i5;
                        C0136n[] c0136nArr = new C0136n[size];
                        int[] iArr3 = new int[size];
                        if (z4 != 0) {
                            c0136nArr[i8] = pA.f3996d[i8];
                            iArr3[i8] = 5;
                            i7 = z2 ? 1 : 0;
                        } else {
                            i7 = i8;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (int i18 = i8; i18 < i6.size(); i18++) {
                            C0136n c0136n = (C0136n) i6.get(i18);
                            c0136nArr[i7] = c0136n;
                            iArr3[i7] = 3;
                            arrayList.add(c0136n);
                            i7 += z2 ? 1 : 0;
                        }
                        if (!this.f5671D.f5849d || z4 == 0) {
                            mVar = null;
                        } else {
                            n nVar = this.f5687v;
                            mVar = new m(nVar, nVar.f5774j);
                        }
                        p pVar = this.f5677k;
                        q qVar = this.f5682q;
                        c cVar = this.f5671D;
                        T t2 = this.f5680o;
                        int i19 = this.f5672E;
                        int[] iArr4 = aVar.f5658a;
                        int i20 = aVar.f5659b;
                        iArr = iArr2;
                        long j3 = this.f5681p;
                        z zVar = this.f5678l;
                        p048t.h hVarE = ((p048t.g) pVar.f803k).e();
                        if (zVar != null) {
                            hVarE.p(zVar);
                        }
                        m mVar2 = mVar;
                        i3 = 0;
                        i4 = i14;
                        M.j jVar3 = new M.j(aVar.f5659b, iArr3, c0136nArr, new j((d) pVar.f804l, qVar, cVar, t2, i19, iArr4, tVar2, i20, hVarE, j3, pVar.f802j, z4, arrayList, mVar), this, this.f5683r, j2, this.m, this.f5690y, this.f5679n, this.f5689x, this.f5674G);
                        synchronized (this) {
                            this.f5688w.put(jVar3, mVar2);
                        }
                        c0VarArr[i4] = jVar3;
                    } else {
                        iArr = iArr2;
                        i3 = i8;
                        i4 = i14;
                        if (i15 == 2) {
                            c0VarArr[i4] = new k((g) this.f5673F.get(aVar.f5661d), tVar2.l().f3996d[i3], this.f5671D.f5849d);
                        }
                    }
                } else {
                    iArr = iArr2;
                    i3 = i8;
                    i4 = i14;
                    if (c0Var5 instanceof M.j) {
                        ((j) ((M.j) c0Var5).f1506n).f5756j = tVar2;
                    }
                }
            }
            i14 = i4 + 1;
            i8 = i3;
            iArr2 = iArr;
            i2 = -1;
            z2 = true;
        }
        int[] iArr5 = iArr2;
        boolean z5 = i8;
        int i21 = z5 ? 1 : 0;
        while (i21 < tVarArr.length) {
            if (c0VarArr[i21] == null && tVarArr[i21] != null) {
                a aVar2 = this.f5685t[iArr5[i21]];
                if (aVar2.f5660c == 1) {
                    iArr5 = iArr5;
                    int iE2 = e(i21, iArr5);
                    if (iE2 == -1) {
                        c0VarArr[i21] = new L.r();
                    } else {
                        M.j jVar4 = (M.j) c0VarArr[iE2];
                        int i22 = aVar2.f5659b;
                        boolean[] zArr5 = jVar4.m;
                        b0[] b0VarArr = jVar4.f1515w;
                        int i23 = z5 ? 1 : 0;
                        while (true) {
                            if (i23 >= b0VarArr.length) {
                                throw new IllegalStateException();
                            }
                            if (jVar4.f1504k[i23] == i22) {
                                p044r.k.g(!zArr5[i23]);
                                zArr5[i23] = true;
                                b0VarArr[i23].A(j2, true);
                                c0VarArr[i21] = new M.h(jVar4, jVar4, b0VarArr[i23], i23);
                                break;
                            }
                            i23++;
                        }
                    }
                }
                i21++;
                iArr5 = iArr5;
            }
            i21++;
            iArr5 = iArr5;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int length = c0VarArr.length;
        for (int i24 = z5 ? 1 : 0; i24 < length; i24++) {
            c0 c0Var6 = c0VarArr[i24];
            if (c0Var6 instanceof M.j) {
                arrayList2.add((M.j) c0Var6);
            } else if (c0Var6 instanceof k) {
                arrayList3.add((k) c0Var6);
            }
        }
        M.j[] jVarArr = new M.j[arrayList2.size()];
        this.f5668A = jVarArr;
        arrayList2.toArray(jVarArr);
        k[] kVarArr = new k[arrayList3.size()];
        this.f5669B = kVarArr;
        arrayList3.toArray(kVarArr);
        k kVar = this.f5686u;
        AbstractList abstractListU = r.u(arrayList2, new w.b(20));
        kVar.getClass();
        this.f5670C = new C0057m(arrayList2, abstractListU);
        if (this.f5674G) {
            this.f5674G = z5;
            this.f5675H = j2;
        }
        return j2;
    }

    @Override // L.A
    public final k0 n() {
        return this.f5684s;
    }

    @Override // L.e0
    public final boolean o(M m) {
        return this.f5670C.o(m);
    }

    @Override // L.e0
    public final long p() {
        return this.f5670C.p();
    }

    @Override // L.A
    public final void q() {
        this.f5682q.a();
    }

    @Override // L.d0
    public final void s(e0 e0Var) {
        this.f5691z.s(this);
    }

    @Override // L.A
    public final long t(long j2) throws Throwable {
        for (M.j jVar : this.f5668A) {
            jVar.C(j2);
        }
        for (k kVar : this.f5669B) {
            int iA = w.a(kVar.f5762l, j2, true);
            kVar.f5765p = iA;
            kVar.f5766q = (kVar.m && iA == kVar.f5762l.length) ? j2 : -9223372036854775807L;
        }
        return j2;
    }

    @Override // L.A
    public final void u(long j2) throws Throwable {
        for (M.j jVar : this.f5668A) {
            jVar.u(j2);
        }
    }

    @Override // L.e0
    public final void v(long j2) {
        this.f5670C.v(j2);
    }
}
