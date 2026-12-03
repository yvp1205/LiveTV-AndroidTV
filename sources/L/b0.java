package L;

import android.util.SparseArray;
import java.io.EOFException;
import java.util.Objects;
import p037o.C0133k;
import p037o.C0135m;
import p037o.C0136n;
import p037o.InterfaceC0129g;

/* JADX INFO: loaded from: classes.dex */
public class b0 implements T.I {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public C0136n f1316A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public C0136n f1317B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public long f1318C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f1319D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f1320E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public long f1321F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f1322G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y f1323a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final H.p f1325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final A.j f1326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final A.f f1327e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a0 f1328f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0136n f1329g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public A.c f1330h;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1337p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1338q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1339r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1340s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f1341t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f1342u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f1343v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1344w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f1345x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f1346y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f1347z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D.g f1324b = new D.g();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1331i = 1000;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long[] f1332j = new long[1000];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long[] f1333k = new long[1000];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long[] f1335n = new long[1000];
    public int[] m = new int[1000];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int[] f1334l = new int[1000];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public T.H[] f1336o = new T.H[1000];

    public b0(P.e eVar, A.j jVar, A.f fVar) {
        this.f1326d = jVar;
        this.f1327e = fVar;
        this.f1323a = new Y(eVar);
        A0.a aVar = new A0.a(7);
        H.p pVar = new H.p();
        pVar.f803k = new SparseArray();
        pVar.f804l = aVar;
        pVar.f802j = -1;
        this.f1325c = pVar;
        this.f1341t = Long.MIN_VALUE;
        this.f1342u = Long.MIN_VALUE;
        this.f1343v = Long.MIN_VALUE;
        this.f1346y = true;
        this.f1345x = true;
        this.f1319D = true;
    }

    public final synchronized boolean A(long j2, boolean z2) throws Throwable {
        Throwable th;
        b0 b0Var;
        long j3;
        int iJ;
        try {
            synchronized (this) {
                try {
                    try {
                        this.f1340s = 0;
                        Y y2 = this.f1323a;
                        y2.f1305e = y2.f1304d;
                        int iO = o(0);
                        int i2 = this.f1340s;
                        int i3 = this.f1337p;
                        if (!(i2 != i3) || j2 < this.f1335n[iO] || (j2 > this.f1343v && !z2)) {
                            return false;
                        }
                        if (this.f1319D) {
                            iJ = i3 - i2;
                            int i4 = 0;
                            while (true) {
                                if (i4 >= iJ) {
                                    if (!z2) {
                                        iJ = -1;
                                        break;
                                    }
                                    break;
                                }
                                try {
                                    if (this.f1335n[iO] >= j2) {
                                        iJ = i4;
                                        break;
                                    }
                                    iO++;
                                    if (iO == this.f1331i) {
                                        iO = 0;
                                    }
                                    i4++;
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                            b0Var = this;
                            j3 = j2;
                        } else {
                            b0Var = this;
                            j3 = j2;
                            iJ = b0Var.j(iO, i3 - i2, j3, true);
                        }
                        if (iJ == -1) {
                            return false;
                        }
                        b0Var.f1341t = j3;
                        b0Var.f1340s += iJ;
                        return true;
                    } catch (Throwable th3) {
                        th = th3;
                        while (true) {
                            try {
                                throw th;
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    th = th;
                }
                th = th;
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000e  */
    public final synchronized void B(int i2) {
        boolean z2;
        if (i2 >= 0) {
            try {
                if (this.f1340s + i2 <= this.f1337p) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        } else {
            z2 = false;
        }
        p044r.k.c(z2);
        this.f1340s += i2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005b A[Catch: all -> 0x0059, TryCatch #0 {all -> 0x0059, blocks: (B:4:0x000a, B:8:0x0018, B:13:0x002a, B:15:0x0043, B:19:0x005d, B:18:0x005b), top: B:29:0x000a }] */
    @Override // T.I
    public final void a(C0136n c0136n) {
        C0136n c0136nK = k(c0136n);
        boolean z2 = false;
        this.f1347z = false;
        this.f1316A = c0136n;
        synchronized (this) {
            try {
                this.f1346y = false;
                C0136n c0136n2 = this.f1317B;
                int i2 = p044r.w.f4543a;
                if (!Objects.equals(c0136nK, c0136n2)) {
                    if (((SparseArray) this.f1325c.f803k).size() == 0) {
                        this.f1317B = c0136nK;
                    } else {
                        SparseArray sparseArray = (SparseArray) this.f1325c.f803k;
                        if (((Z) sparseArray.valueAt(sparseArray.size() - 1)).f1308a.equals(c0136nK)) {
                            SparseArray sparseArray2 = (SparseArray) this.f1325c.f803k;
                            this.f1317B = ((Z) sparseArray2.valueAt(sparseArray2.size() - 1)).f1308a;
                        } else {
                            this.f1317B = c0136nK;
                        }
                    }
                    boolean z3 = this.f1319D;
                    C0136n c0136n3 = this.f1317B;
                    this.f1319D = z3 & p037o.C.a(c0136n3.f4139n, c0136n3.f4137k);
                    this.f1320E = false;
                    z2 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        a0 a0Var = this.f1328f;
        if (a0Var == null || !z2) {
            return;
        }
        a0Var.r();
    }

    @Override // T.I
    public final int b(InterfaceC0129g interfaceC0129g, int i2, boolean z2) throws EOFException {
        Y y2 = this.f1323a;
        int iC = y2.c(i2);
        X x2 = y2.f1306f;
        P.a aVar = (P.a) x2.f1300l;
        int i3 = interfaceC0129g.read(aVar.f1794a, ((int) (y2.f1307g - x2.f1298j)) + aVar.f1795b, iC);
        if (i3 == -1) {
            if (z2) {
                return -1;
            }
            throw new EOFException();
        }
        long j2 = y2.f1307g + ((long) i3);
        y2.f1307g = j2;
        X x3 = y2.f1306f;
        if (j2 == x3.f1299k) {
            y2.f1306f = (X) x3.m;
        }
        return i3;
    }

    @Override // T.I
    public final void c(p044r.o oVar, int i2, int i3) {
        while (true) {
            Y y2 = this.f1323a;
            if (i2 <= 0) {
                y2.getClass();
                return;
            }
            int iC = y2.c(i2);
            X x2 = y2.f1306f;
            P.a aVar = (P.a) x2.f1300l;
            oVar.f(aVar.f1794a, ((int) (y2.f1307g - x2.f1298j)) + aVar.f1795b, iC);
            i2 -= iC;
            long j2 = y2.f1307g + ((long) iC);
            y2.f1307g = j2;
            X x3 = y2.f1306f;
            if (j2 == x3.f1299k) {
                y2.f1306f = (X) x3.m;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0178 A[Catch: all -> 0x00de, TryCatch #1 {all -> 0x00de, blocks: (B:69:0x00c0, B:71:0x00c4, B:75:0x00da, B:78:0x00e1, B:82:0x00e9, B:87:0x0124, B:110:0x019e, B:112:0x01a7, B:89:0x013f, B:91:0x0148, B:93:0x0150, B:95:0x0164, B:99:0x016d, B:100:0x0172, B:102:0x0178, B:106:0x0186, B:108:0x018b, B:109:0x019b, B:92:0x014e), top: B:118:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0183  */
    /* JADX WARN: Code duplicated, block: B:105:0x0185  */
    /* JADX WARN: Code duplicated, block: B:108:0x018b A[Catch: all -> 0x00de, TryCatch #1 {all -> 0x00de, blocks: (B:69:0x00c0, B:71:0x00c4, B:75:0x00da, B:78:0x00e1, B:82:0x00e9, B:87:0x0124, B:110:0x019e, B:112:0x01a7, B:89:0x013f, B:91:0x0148, B:93:0x0150, B:95:0x0164, B:99:0x016d, B:100:0x0172, B:102:0x0178, B:106:0x0186, B:108:0x018b, B:109:0x019b, B:92:0x014e), top: B:118:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    /* JADX WARN: Code duplicated, block: B:89:0x013f A[Catch: all -> 0x00de, TryCatch #1 {all -> 0x00de, blocks: (B:69:0x00c0, B:71:0x00c4, B:75:0x00da, B:78:0x00e1, B:82:0x00e9, B:87:0x0124, B:110:0x019e, B:112:0x01a7, B:89:0x013f, B:91:0x0148, B:93:0x0150, B:95:0x0164, B:99:0x016d, B:100:0x0172, B:102:0x0178, B:106:0x0186, B:108:0x018b, B:109:0x019b, B:92:0x014e), top: B:118:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0148 A[Catch: all -> 0x00de, TryCatch #1 {all -> 0x00de, blocks: (B:69:0x00c0, B:71:0x00c4, B:75:0x00da, B:78:0x00e1, B:82:0x00e9, B:87:0x0124, B:110:0x019e, B:112:0x01a7, B:89:0x013f, B:91:0x0148, B:93:0x0150, B:95:0x0164, B:99:0x016d, B:100:0x0172, B:102:0x0178, B:106:0x0186, B:108:0x018b, B:109:0x019b, B:92:0x014e), top: B:118:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x014e A[Catch: all -> 0x00de, TryCatch #1 {all -> 0x00de, blocks: (B:69:0x00c0, B:71:0x00c4, B:75:0x00da, B:78:0x00e1, B:82:0x00e9, B:87:0x0124, B:110:0x019e, B:112:0x01a7, B:89:0x013f, B:91:0x0148, B:93:0x0150, B:95:0x0164, B:99:0x016d, B:100:0x0172, B:102:0x0178, B:106:0x0186, B:108:0x018b, B:109:0x019b, B:92:0x014e), top: B:118:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0164 A[Catch: all -> 0x00de, TryCatch #1 {all -> 0x00de, blocks: (B:69:0x00c0, B:71:0x00c4, B:75:0x00da, B:78:0x00e1, B:82:0x00e9, B:87:0x0124, B:110:0x019e, B:112:0x01a7, B:89:0x013f, B:91:0x0148, B:93:0x0150, B:95:0x0164, B:99:0x016d, B:100:0x0172, B:102:0x0178, B:106:0x0186, B:108:0x018b, B:109:0x019b, B:92:0x014e), top: B:118:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x016a  */
    /* JADX WARN: Code duplicated, block: B:98:0x016c  */
    @Override // T.I
    public void d(long j2, int i2, int i3, int i4, T.H h2) {
        int i5;
        A.j jVar;
        A.i iVar;
        H.p pVar;
        int i6;
        SparseArray sparseArray;
        int iKeyAt;
        boolean z2;
        boolean z3;
        boolean z4;
        if (this.f1347z) {
            C0136n c0136n = this.f1316A;
            p044r.k.h(c0136n);
            a(c0136n);
        }
        int i7 = i2 & 1;
        boolean z5 = i7 != 0;
        if (this.f1345x) {
            if (!z5) {
                return;
            } else {
                this.f1345x = false;
            }
        }
        long j3 = j2 + this.f1321F;
        if (!this.f1319D) {
            i5 = i2;
        } else {
            if (j3 < this.f1341t) {
                return;
            }
            if (i7 == 0) {
                if (!this.f1320E) {
                    p044r.k.w("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.f1317B);
                    this.f1320E = true;
                }
                i5 = i2 | 1;
            } else {
                i5 = i2;
            }
        }
        if (this.f1322G) {
            if (!z5) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.f1337p == 0) {
                        z4 = j3 > this.f1342u;
                    } else {
                        synchronized (this) {
                            long jMax = Math.max(this.f1342u, m(this.f1340s));
                            if (jMax >= j3) {
                                z4 = false;
                            } else {
                                int i8 = this.f1337p;
                                int iO = o(i8 - 1);
                                while (i8 > this.f1340s && this.f1335n[iO] >= j3) {
                                    i8--;
                                    iO--;
                                    if (iO == -1) {
                                        iO = this.f1331i - 1;
                                    }
                                }
                                h(this.f1338q + i8);
                                z4 = true;
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z4) {
                return;
            } else {
                this.f1322G = false;
            }
        }
        long j4 = (this.f1323a.f1307g - ((long) i3)) - ((long) i4);
        synchronized (this) {
            try {
                int i9 = this.f1337p;
                if (i9 > 0) {
                    int iO2 = o(i9 - 1);
                    p044r.k.c(this.f1333k[iO2] + ((long) this.f1334l[iO2]) <= j4);
                }
                this.f1344w = (536870912 & i5) != 0;
                this.f1343v = Math.max(this.f1343v, j3);
                int iO3 = o(this.f1337p);
                this.f1335n[iO3] = j3;
                this.f1333k[iO3] = j4;
                this.f1334l[iO3] = i3;
                this.m[iO3] = i5;
                this.f1336o[iO3] = h2;
                this.f1332j[iO3] = this.f1318C;
                if (((SparseArray) this.f1325c.f803k).size() == 0) {
                    C0136n c0136n2 = this.f1317B;
                    c0136n2.getClass();
                    jVar = this.f1326d;
                    if (jVar != null) {
                        jVar.getClass();
                        iVar = A.i.f7a;
                    } else {
                        iVar = A.i.f7a;
                    }
                    pVar = this.f1325c;
                    i6 = this.f1338q + this.f1337p;
                    Z z6 = new Z(c0136n2, iVar);
                    sparseArray = (SparseArray) pVar.f803k;
                    if (pVar.f802j == -1) {
                        if (sparseArray.size() == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        p044r.k.g(z3);
                        pVar.f802j = 0;
                    }
                    if (sparseArray.size() > 0) {
                        iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
                        if (i6 >= iKeyAt) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        p044r.k.c(z2);
                        if (iKeyAt == i6) {
                            ((A0.a) pVar.f804l).accept(sparseArray.valueAt(sparseArray.size() - 1));
                        }
                    }
                    sparseArray.append(i6, z6);
                } else {
                    SparseArray sparseArray2 = (SparseArray) this.f1325c.f803k;
                    if (!((Z) sparseArray2.valueAt(sparseArray2.size() - 1)).f1308a.equals(this.f1317B)) {
                        C0136n c0136n3 = this.f1317B;
                        c0136n3.getClass();
                        jVar = this.f1326d;
                        if (jVar != null) {
                            jVar.getClass();
                            iVar = A.i.f7a;
                        } else {
                            iVar = A.i.f7a;
                        }
                        pVar = this.f1325c;
                        i6 = this.f1338q + this.f1337p;
                        Z z7 = new Z(c0136n3, iVar);
                        sparseArray = (SparseArray) pVar.f803k;
                        if (pVar.f802j == -1) {
                            if (sparseArray.size() == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            p044r.k.g(z3);
                            pVar.f802j = 0;
                        }
                        if (sparseArray.size() > 0) {
                            iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
                            if (i6 >= iKeyAt) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            p044r.k.c(z2);
                            if (iKeyAt == i6) {
                                ((A0.a) pVar.f804l).accept(sparseArray.valueAt(sparseArray.size() - 1));
                            }
                        }
                        sparseArray.append(i6, z7);
                    }
                }
                int i10 = this.f1337p + 1;
                this.f1337p = i10;
                int i11 = this.f1331i;
                if (i10 == i11) {
                    int i12 = i11 + 1000;
                    long[] jArr = new long[i12];
                    long[] jArr2 = new long[i12];
                    long[] jArr3 = new long[i12];
                    int[] iArr = new int[i12];
                    int[] iArr2 = new int[i12];
                    T.H[] hArr = new T.H[i12];
                    int i13 = this.f1339r;
                    int i14 = i11 - i13;
                    System.arraycopy(this.f1333k, i13, jArr2, 0, i14);
                    System.arraycopy(this.f1335n, this.f1339r, jArr3, 0, i14);
                    System.arraycopy(this.m, this.f1339r, iArr, 0, i14);
                    System.arraycopy(this.f1334l, this.f1339r, iArr2, 0, i14);
                    System.arraycopy(this.f1336o, this.f1339r, hArr, 0, i14);
                    System.arraycopy(this.f1332j, this.f1339r, jArr, 0, i14);
                    int i15 = this.f1339r;
                    System.arraycopy(this.f1333k, 0, jArr2, i14, i15);
                    System.arraycopy(this.f1335n, 0, jArr3, i14, i15);
                    System.arraycopy(this.m, 0, iArr, i14, i15);
                    System.arraycopy(this.f1334l, 0, iArr2, i14, i15);
                    System.arraycopy(this.f1336o, 0, hArr, i14, i15);
                    System.arraycopy(this.f1332j, 0, jArr, i14, i15);
                    this.f1333k = jArr2;
                    this.f1335n = jArr3;
                    this.m = iArr;
                    this.f1334l = iArr2;
                    this.f1336o = hArr;
                    this.f1332j = jArr;
                    this.f1339r = 0;
                    this.f1331i = i12;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final long e(int i2) {
        this.f1342u = Math.max(this.f1342u, m(i2));
        this.f1337p -= i2;
        int i3 = this.f1338q + i2;
        this.f1338q = i3;
        int i4 = this.f1339r + i2;
        this.f1339r = i4;
        int i5 = this.f1331i;
        if (i4 >= i5) {
            this.f1339r = i4 - i5;
        }
        int i6 = this.f1340s - i2;
        this.f1340s = i6;
        int i7 = 0;
        if (i6 < 0) {
            this.f1340s = 0;
        }
        H.p pVar = this.f1325c;
        SparseArray sparseArray = (SparseArray) pVar.f803k;
        while (i7 < sparseArray.size() - 1) {
            int i8 = i7 + 1;
            if (i3 < sparseArray.keyAt(i8)) {
                break;
            }
            ((A0.a) pVar.f804l).accept(sparseArray.valueAt(i7));
            sparseArray.removeAt(i7);
            int i9 = pVar.f802j;
            if (i9 > 0) {
                pVar.f802j = i9 - 1;
            }
            i7 = i8;
        }
        if (this.f1337p != 0) {
            return this.f1333k[this.f1339r];
        }
        int i10 = this.f1339r;
        if (i10 == 0) {
            i10 = this.f1331i;
        }
        int i11 = i10 - 1;
        return this.f1333k[i11] + ((long) this.f1334l[i11]);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    public final void f(long j2, boolean z2) throws Throwable {
        Throwable th;
        Y y2 = this.f1323a;
        synchronized (this) {
            try {
                try {
                    int i2 = this.f1337p;
                    long jE = -1;
                    if (i2 != 0) {
                        long[] jArr = this.f1335n;
                        int i3 = this.f1339r;
                        if (j2 >= jArr[i3]) {
                            if (z2) {
                                try {
                                    int i4 = this.f1340s;
                                    if (i4 != i2) {
                                        i2 = i4 + 1;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    throw th;
                                }
                            }
                            int iJ = j(i3, i2, j2, false);
                            if (iJ != -1) {
                                jE = e(iJ);
                            }
                        }
                    }
                    y2.b(jE);
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                th = th;
                throw th;
            }
        }
    }

    public final void g() {
        long jE;
        Y y2 = this.f1323a;
        synchronized (this) {
            int i2 = this.f1337p;
            jE = i2 == 0 ? -1L : e(i2);
        }
        y2.b(jE);
    }

    public final long h(int i2) {
        int i3 = this.f1338q;
        int i4 = this.f1337p;
        int i5 = (i3 + i4) - i2;
        boolean z2 = false;
        p044r.k.c(i5 >= 0 && i5 <= i4 - this.f1340s);
        int i6 = this.f1337p - i5;
        this.f1337p = i6;
        this.f1343v = Math.max(this.f1342u, m(i6));
        if (i5 == 0 && this.f1344w) {
            z2 = true;
        }
        this.f1344w = z2;
        H.p pVar = this.f1325c;
        SparseArray sparseArray = (SparseArray) pVar.f803k;
        for (int size = sparseArray.size() - 1; size >= 0 && i2 < sparseArray.keyAt(size); size--) {
            ((A0.a) pVar.f804l).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        pVar.f802j = sparseArray.size() > 0 ? Math.min(pVar.f802j, sparseArray.size() - 1) : -1;
        int i7 = this.f1337p;
        if (i7 == 0) {
            return 0L;
        }
        int iO = o(i7 - 1);
        return this.f1333k[iO] + ((long) this.f1334l[iO]);
    }

    public final void i(int i2) {
        long jH = h(i2);
        Y y2 = this.f1323a;
        int i3 = y2.f1302b;
        p044r.k.c(jH <= y2.f1307g);
        y2.f1307g = jH;
        if (jH != 0) {
            X x2 = y2.f1304d;
            if (jH != x2.f1298j) {
                while (y2.f1307g > x2.f1299k) {
                    x2 = (X) x2.m;
                }
                X x3 = (X) x2.m;
                x3.getClass();
                y2.a(x3);
                X x4 = new X(x2.f1299k, i3);
                x2.m = x4;
                if (y2.f1307g == x2.f1299k) {
                    x2 = x4;
                }
                y2.f1306f = x2;
                if (y2.f1305e == x3) {
                    y2.f1305e = x4;
                    return;
                }
                return;
            }
        }
        y2.a(y2.f1304d);
        X x5 = new X(y2.f1307g, i3);
        y2.f1304d = x5;
        y2.f1305e = x5;
        y2.f1306f = x5;
    }

    public final int j(int i2, int i3, long j2, boolean z2) {
        int i4 = -1;
        for (int i5 = 0; i5 < i3; i5++) {
            long j3 = this.f1335n[i2];
            if (j3 > j2) {
                break;
            }
            if (!z2 || (this.m[i2] & 1) != 0) {
                if (j3 == j2) {
                    return i5;
                }
                i4 = i5;
            }
            i2++;
            if (i2 == this.f1331i) {
                i2 = 0;
            }
        }
        return i4;
    }

    public C0136n k(C0136n c0136n) {
        if (this.f1321F == 0 || c0136n.f4144s == Long.MAX_VALUE) {
            return c0136n;
        }
        C0135m c0135mA = c0136n.a();
        c0135mA.f4105r = c0136n.f4144s + this.f1321F;
        return new C0136n(c0135mA);
    }

    public final synchronized long l() {
        return this.f1343v;
    }

    public final long m(int i2) {
        long jMax = Long.MIN_VALUE;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int iO = o(i2 - 1);
        for (int i3 = 0; i3 < i2; i3++) {
            jMax = Math.max(jMax, this.f1335n[iO]);
            if ((this.m[iO] & 1) != 0) {
                return jMax;
            }
            iO--;
            if (iO == -1) {
                iO = this.f1331i - 1;
            }
        }
        return jMax;
    }

    public final int n() {
        return this.f1338q + this.f1340s;
    }

    public final int o(int i2) {
        int i3 = this.f1339r + i2;
        int i4 = this.f1331i;
        return i3 < i4 ? i3 : i3 - i4;
    }

    public final synchronized int p(long j2, boolean z2) {
        try {
            try {
                int iO = o(this.f1340s);
                int i2 = this.f1340s;
                int i3 = this.f1337p;
                if (!(i2 != i3) || j2 < this.f1335n[iO]) {
                    return 0;
                }
                if (j2 > this.f1343v && z2) {
                    return i3 - i2;
                }
                int iJ = j(iO, i3 - i2, j2, true);
                if (iJ == -1) {
                    return 0;
                }
                return iJ;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final synchronized C0136n q() {
        return this.f1346y ? null : this.f1317B;
    }

    public final synchronized boolean r(boolean z2) {
        C0136n c0136n;
        boolean z3 = false;
        if (this.f1340s != this.f1337p) {
            if (((Z) this.f1325c.c(n())).f1308a != this.f1329g) {
                return true;
            }
            return s(o(this.f1340s));
        }
        if (z2 || this.f1344w || ((c0136n = this.f1317B) != null && c0136n != this.f1329g)) {
            z3 = true;
        }
        return z3;
    }

    public final boolean s(int i2) {
        A.c cVar = this.f1330h;
        if (cVar == null || cVar.D() == 4) {
            return true;
        }
        if ((this.m[i2] & 1073741824) != 0) {
            return false;
        }
        this.f1330h.getClass();
        return false;
    }

    public final void t() throws A.d {
        A.c cVar = this.f1330h;
        if (cVar == null || cVar.D() != 1) {
            return;
        }
        A.d dVarA = this.f1330h.A();
        dVarA.getClass();
        throw dVarA;
    }

    public final void u(C0136n c0136n, p031l1.n nVar) {
        C0136n c0136n2;
        C0136n c0136n3 = this.f1329g;
        boolean z2 = c0136n3 == null;
        C0133k c0133k = c0136n3 == null ? null : c0136n3.f4143r;
        this.f1329g = c0136n;
        C0133k c0133k2 = c0136n.f4143r;
        A.j jVar = this.f1326d;
        if (jVar != null) {
            int iA = jVar.a(c0136n);
            C0135m c0135mA = c0136n.a();
            c0135mA.f4088K = iA;
            c0136n2 = new C0136n(c0135mA);
        } else {
            c0136n2 = c0136n;
        }
        nVar.f3666k = c0136n2;
        nVar.f3665j = this.f1330h;
        if (jVar == null) {
            return;
        }
        if (z2 || !Objects.equals(c0133k, c0133k2)) {
            A.c cVar = this.f1330h;
            A.f fVar = this.f1327e;
            A.c cVarD = jVar.d(fVar, c0136n);
            this.f1330h = cVarD;
            nVar.f3665j = cVarD;
            if (cVar != null) {
                cVar.J(fVar);
            }
        }
    }

    public final synchronized long v() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return this.f1340s != this.f1337p ? this.f1332j[o(this.f1340s)] : this.f1318C;
    }

    public final int w(p031l1.n nVar, p050u.f fVar, int i2, boolean z2) {
        int i3;
        boolean z3 = (i2 & 2) != 0;
        D.g gVar = this.f1324b;
        synchronized (this) {
            try {
                fVar.f4875o = false;
                i3 = -3;
                if (this.f1340s != this.f1337p) {
                    C0136n c0136n = ((Z) this.f1325c.c(n())).f1308a;
                    if (z3 || c0136n != this.f1329g) {
                        u(c0136n, nVar);
                        i3 = -5;
                    } else {
                        int iO = o(this.f1340s);
                        if (s(iO)) {
                            fVar.f4657k = this.m[iO];
                            if (this.f1340s == this.f1337p - 1 && (z2 || this.f1344w)) {
                                fVar.b(536870912);
                            }
                            fVar.f4876p = this.f1335n[iO];
                            gVar.f449a = this.f1334l[iO];
                            gVar.f450b = this.f1333k[iO];
                            gVar.f451c = this.f1336o[iO];
                            i3 = -4;
                        } else {
                            fVar.f4875o = true;
                        }
                    }
                } else if (z2 || this.f1344w) {
                    fVar.f4657k = 4;
                    fVar.f4876p = Long.MIN_VALUE;
                    i3 = -4;
                } else {
                    C0136n c0136n2 = this.f1317B;
                    if (c0136n2 != null && (z3 || c0136n2 != this.f1329g)) {
                        u(c0136n2, nVar);
                        i3 = -5;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i3 == -4 && !fVar.g(4)) {
            boolean z4 = (i2 & 1) != 0;
            if ((i2 & 4) == 0) {
                if (z4) {
                    Y y2 = this.f1323a;
                    Y.f(y2.f1305e, fVar, this.f1324b, y2.f1303c);
                } else {
                    Y y3 = this.f1323a;
                    y3.f1305e = Y.f(y3.f1305e, fVar, this.f1324b, y3.f1303c);
                }
            }
            if (!z4) {
                this.f1340s++;
            }
        }
        return i3;
    }

    public final void x() {
        y(true);
        A.c cVar = this.f1330h;
        if (cVar != null) {
            cVar.J(this.f1327e);
            this.f1330h = null;
            this.f1329g = null;
        }
    }

    public final void y(boolean z2) {
        Y y2 = this.f1323a;
        y2.a(y2.f1304d);
        X x2 = y2.f1304d;
        int i2 = y2.f1302b;
        p044r.k.g(((P.a) x2.f1300l) == null);
        x2.f1298j = 0L;
        x2.f1299k = i2;
        X x3 = y2.f1304d;
        y2.f1305e = x3;
        y2.f1306f = x3;
        y2.f1307g = 0L;
        y2.f1301a.b();
        this.f1337p = 0;
        this.f1338q = 0;
        this.f1339r = 0;
        this.f1340s = 0;
        this.f1345x = true;
        this.f1341t = Long.MIN_VALUE;
        this.f1342u = Long.MIN_VALUE;
        this.f1343v = Long.MIN_VALUE;
        this.f1344w = false;
        H.p pVar = this.f1325c;
        SparseArray sparseArray = (SparseArray) pVar.f803k;
        for (int i3 = 0; i3 < sparseArray.size(); i3++) {
            ((A0.a) pVar.f804l).accept(sparseArray.valueAt(i3));
        }
        pVar.f802j = -1;
        sparseArray.clear();
        if (z2) {
            this.f1316A = null;
            this.f1317B = null;
            this.f1346y = true;
            this.f1319D = true;
        }
    }

    public final synchronized boolean z(int i2) {
        synchronized (this) {
            this.f1340s = 0;
            Y y2 = this.f1323a;
            y2.f1305e = y2.f1304d;
        }
        int i3 = this.f1338q;
        if (i2 >= i3 && i2 <= this.f1337p + i3) {
            this.f1341t = Long.MIN_VALUE;
            this.f1340s = i2 - i3;
            return true;
        }
        return false;
    }
}
