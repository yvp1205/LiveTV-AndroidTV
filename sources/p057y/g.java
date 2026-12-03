package p057y;

import A.f;
import A.j;
import B.k;
import B.y;
import L.A;
import L.AbstractC0045a;
import L.C;
import L.C0046b;
import L.C0064u;
import L.T;
import P.e;
import P.p;
import P.q;
import P.r;
import P.s;
import Q.b;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p037o.AbstractC0145x;
import p037o.C0140s;
import p037o.C0141t;
import p037o.C0144w;
import p044r.w;
import p048t.h;
import p048t.z;
import p059z.a;
import p059z.c;
import p059z.m;

/* JADX INFO: loaded from: classes.dex */
public final class g extends AbstractC0045a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final r f5707A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final d f5708B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final Object f5709C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final SparseArray f5710D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final c f5711E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final c f5712F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final d f5713G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final q f5714H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public h f5715I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public p f5716J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public z f5717K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public y f5718L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Handler f5719M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public C0140s f5720N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public Uri f5721O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final Uri f5722P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public c f5723Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f5724R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public long f5725S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public long f5726T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public long f5727U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f5728V;
    public long W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public int f5729X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public C0144w f5730Y;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f5731q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final p048t.g f5732r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final H.p f5733s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final k f5734t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final j f5735u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final k f5736v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final T f5737w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final long f5738x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final long f5739y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final f f5740z;

    static {
        AbstractC0145x.a("media3.exoplayer.dash");
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [y.c] */
    /* JADX WARN: Type inference failed for: r2v12, types: [y.c] */
    public g(C0144w c0144w, p048t.g gVar, r rVar, H.p pVar, k kVar, j jVar, k kVar2, long j2, long j3) {
        this.f5730Y = c0144w;
        this.f5720N = c0144w.f4173c;
        C0141t c0141t = c0144w.f4172b;
        c0141t.getClass();
        Uri uri = c0141t.f4165a;
        this.f5721O = uri;
        this.f5722P = uri;
        this.f5723Q = null;
        this.f5732r = gVar;
        this.f5707A = rVar;
        this.f5733s = pVar;
        this.f5735u = jVar;
        this.f5736v = kVar2;
        this.f5738x = j2;
        this.f5739y = j3;
        this.f5734t = kVar;
        this.f5737w = new T(6);
        this.f5731q = false;
        this.f5740z = a(null);
        this.f5709C = new Object();
        this.f5710D = new SparseArray();
        this.f5713G = new d(this, 1);
        this.W = -9223372036854775807L;
        this.f5727U = -9223372036854775807L;
        this.f5708B = new d(this, 2);
        this.f5714H = new d(this, 3);
        final int i2 = 0;
        this.f5711E = new Runnable(this) { // from class: y.c

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public final /* synthetic */ g f5693k;

            {
                this.f5693k = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i2) {
                    case 0:
                        this.f5693k.B();
                        break;
                    default:
                        this.f5693k.A(false);
                        break;
                }
            }
        };
        final int i3 = 1;
        this.f5712F = new Runnable(this) { // from class: y.c

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public final /* synthetic */ g f5693k;

            {
                this.f5693k = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i3) {
                    case 0:
                        this.f5693k.B();
                        break;
                    default:
                        this.f5693k.A(false);
                        break;
                }
            }
        };
    }

    public static boolean w(p059z.h hVar) {
        List list = hVar.f5877c;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int i3 = ((a) list.get(i2)).f5837b;
            if (i3 == 1 || i3 == 2) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0294  */
    /* JADX WARN: Code duplicated, block: B:156:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:159:0x0304  */
    /* JADX WARN: Code duplicated, block: B:195:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:196:0x03c0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18, types: [int] */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r15v10, types: [int] */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r5v34, types: [O.t] */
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
    public final void A(boolean z2) {
        long j2;
        long jMax;
        long j3;
        boolean z3;
        boolean z4;
        long j4;
        long j5;
        long j6;
        int i2;
        long jMin;
        float f2;
        float f3;
        long jV;
        long J2;
        long jMin2;
        boolean z5;
        boolean z6 = false;
        int i3 = 0;
        while (true) {
            SparseArray sparseArray = this.f5710D;
            if (i3 >= sparseArray.size()) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i3);
            if (iKeyAt >= this.f5729X) {
                b bVar = (b) sparseArray.valueAt(i3);
                c cVar = this.f5723Q;
                int i4 = iKeyAt - this.f5729X;
                bVar.f5671D = cVar;
                bVar.f5672E = i4;
                n nVar = bVar.f5687v;
                nVar.f5780q = z6;
                nVar.f5778o = cVar;
                Iterator it = nVar.f5777n.entrySet().iterator();
                while (it.hasNext()) {
                    if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < nVar.f5778o.f5853h) {
                        it.remove();
                    }
                }
                M.j[] jVarArr = bVar.f5668A;
                if (jVarArr != null) {
                    int length = jVarArr.length;
                    for (?? r10 = z6; r10 < length; r10++) {
                        j jVar = (j) jVarArr[r10].f1506n;
                        i[] iVarArr = jVar.f5755i;
                        try {
                            jVar.f5757k = cVar;
                            jVar.f5758l = i4;
                            long jD = cVar.d(i4);
                            ArrayList arrayListH = jVar.h();
                            for (?? r15 = z6; r15 < iVarArr.length; r15++) {
                                try {
                                    iVarArr[r15] = iVarArr[r15].a(jD, (m) arrayListH.get(jVar.f5756j.e(r15)));
                                } catch (C0046b e2) {
                                    e = e2;
                                    jVar.m = e;
                                }
                            }
                        } catch (C0046b e3) {
                            e = e3;
                        }
                        z6 = false;
                    }
                    z5 = true;
                    bVar.f5691z.s(bVar);
                } else {
                    z5 = true;
                }
                bVar.f5673F = cVar.b(i4).f5878d;
                for (k kVar : bVar.f5669B) {
                    for (p059z.g gVar : bVar.f5673F) {
                        if (gVar.a().equals(kVar.f5763n.a())) {
                            kVar.b(gVar, (cVar.f5849d && i4 == cVar.m.size() + (-1)) ? z5 : false);
                            break;
                        }
                    }
                }
            }
            i3++;
            z6 = false;
        }
        int i5 = 1;
        p059z.h hVarB = this.f5723Q.b(0);
        int size = this.f5723Q.m.size() - 1;
        p059z.h hVarB2 = this.f5723Q.b(size);
        long jD2 = this.f5723Q.d(size);
        long J3 = w.J(w.x(this.f5727U));
        long jD3 = this.f5723Q.d(0);
        long j7 = hVarB.f5876b;
        List list = hVarB.f5877c;
        long J4 = w.J(j7);
        boolean zW = w(hVarB);
        long jMax2 = J4;
        int i6 = 0;
        while (true) {
            long j8 = J4;
            if (i6 >= list.size()) {
                j2 = 0;
                jMax = jMax2;
                break;
            }
            a aVar = (a) list.get(i6);
            j2 = 0;
            List list2 = aVar.f5838c;
            int i7 = aVar.f5837b;
            boolean z7 = (i7 == i5 || i7 == 2) ? false : true;
            if ((!zW || !z7) && !list2.isEmpty()) {
                h hVarD = ((m) list2.get(0)).d();
                if (hVarD == null || hVarD.y(jD3, J3) == 0) {
                    jMax = j8;
                    break;
                }
                jMax2 = Math.max(jMax2, hVarD.b(hVarD.i(jD3, J3)) + j8);
            }
            i6++;
            J4 = j8;
            i5 = 1;
        }
        long j9 = hVarB2.f5876b;
        List list3 = hVarB2.f5877c;
        long J5 = w.J(j9);
        boolean zW2 = w(hVarB2);
        long jMin3 = Long.MAX_VALUE;
        int i8 = 0;
        while (true) {
            if (i8 >= list3.size()) {
                j3 = jMin3;
                break;
            }
            a aVar2 = (a) list3.get(i8);
            boolean z8 = zW2;
            List list4 = aVar2.f5838c;
            int i9 = aVar2.f5837b;
            long j10 = J5;
            boolean z9 = (i9 == 1 || i9 == 2) ? false : true;
            if ((!z8 || !z9) && !list4.isEmpty()) {
                h hVarD2 = ((m) list4.get(0)).d();
                if (hVarD2 == null) {
                    j3 = j10 + jD2;
                    break;
                }
                long jY = hVarD2.y(jD2, J3);
                if (jY == j2) {
                    j3 = j10;
                    break;
                } else {
                    long jI = (hVarD2.i(jD2, J3) + jY) - 1;
                    jMin3 = Math.min(jMin3, hVarD2.f(jI, jD2) + hVarD2.b(jI) + j10);
                }
            }
            i8++;
            zW2 = z8;
            J5 = j10;
        }
        if (!this.f5723Q.f5849d) {
            z3 = false;
            break;
        }
        int i10 = 0;
        while (true) {
            if (i10 >= list3.size()) {
                z3 = true;
                break;
            }
            h hVarD3 = ((m) ((a) list3.get(i10)).f5838c.get(0)).d();
            if (hVarD3 == null || hVarD3.r()) {
                z3 = false;
                break;
            }
            i10++;
        }
        if (z3) {
            long j11 = this.f5723Q.f5851f;
            if (j11 != -9223372036854775807L) {
                jMax = Math.max(jMax, j3 - w.J(j11));
            }
        }
        long j12 = j3 - jMax;
        c cVar2 = this.f5723Q;
        if (cVar2.f5849d) {
            p044r.k.g(cVar2.f5846a != -9223372036854775807L);
            long J6 = (J3 - w.J(this.f5723Q.f5846a)) - jMax;
            C0140s c0140s = i().f4173c;
            long jV2 = w.V(J6);
            long j13 = c0140s.f4162c;
            if (j13 != -9223372036854775807L) {
                jMin = Math.min(jV2, j13);
            } else {
                p037o.r rVar = this.f5723Q.f5855j;
                if (rVar != null) {
                    long j14 = rVar.f4157c;
                    if (j14 != -9223372036854775807L) {
                        jMin = Math.min(jV2, j14);
                    } else {
                        jMin = jV2;
                    }
                } else {
                    jMin = jV2;
                }
            }
            long jV3 = w.V(J6 - j12);
            if (jV3 < j2 && jMin > j2) {
                jV3 = j2;
            }
            j4 = -9223372036854775807L;
            long j15 = this.f5723Q.f5848c;
            if (j15 != -9223372036854775807L) {
                jV3 = Math.min(jV3 + j15, jV2);
            }
            long j16 = jV3;
            long j17 = c0140s.f4161b;
            if (j17 != -9223372036854775807L) {
                j16 = w.j(j17, j16, jV2);
            } else {
                p037o.r rVar2 = this.f5723Q.f5855j;
                if (rVar2 != null) {
                    long j18 = rVar2.f4156b;
                    if (j18 != -9223372036854775807L) {
                        j16 = w.j(j18, j16, jV2);
                    }
                }
            }
            long j19 = j16;
            long j20 = j19 > jMin ? j19 : jMin;
            long j21 = this.f5720N.f4160a;
            if (j21 == -9223372036854775807L) {
                c cVar3 = this.f5723Q;
                p037o.r rVar3 = cVar3.f5855j;
                if (rVar3 != null) {
                    long j22 = rVar3.f4155a;
                    if (j22 != -9223372036854775807L) {
                        j21 = j22;
                    } else {
                        j21 = cVar3.f5852g;
                        if (j21 == -9223372036854775807L) {
                            j21 = this.f5738x;
                        }
                    }
                } else {
                    j21 = cVar3.f5852g;
                    if (j21 == -9223372036854775807L) {
                        j21 = this.f5738x;
                    }
                }
            }
            if (j21 < j19) {
                j21 = j19;
            }
            long j23 = this.f5739y;
            long j24 = j21 > j20 ? w.j(w.V(J6 - Math.min(j23, j12 / 2)), j19, j20) : j21;
            z4 = z3;
            long j25 = j20;
            float f4 = c0140s.f4163d;
            if (f4 == -3.4028235E38f) {
                p037o.r rVar4 = this.f5723Q.f5855j;
                f4 = rVar4 != null ? rVar4.f4158d : -3.4028235E38f;
            }
            float f5 = c0140s.f4164e;
            if (f5 == -3.4028235E38f) {
                p037o.r rVar5 = this.f5723Q.f5855j;
                f5 = rVar5 != null ? rVar5.f4159e : -3.4028235E38f;
            }
            if (f4 == -3.4028235E38f && f5 == -3.4028235E38f) {
                p037o.r rVar6 = this.f5723Q.f5855j;
                if (rVar6 == null || rVar6.f4155a == -9223372036854775807L) {
                    f3 = 1.0f;
                    f2 = 1.0f;
                }
                p037o.r rVar7 = new p037o.r();
                rVar7.f4155a = j24;
                rVar7.f4156b = j19;
                rVar7.f4157c = j25;
                rVar7.f4158d = f3;
                rVar7.f4159e = f2;
                this.f5720N = new C0140s(rVar7);
                jV = w.V(jMax) + this.f5723Q.f5846a;
                J2 = J6 - w.J(this.f5720N.f4160a);
                jMin2 = Math.min(j23, j12 / 2);
                if (J2 < jMin2) {
                    j6 = jMin2;
                    j5 = jV;
                } else {
                    j5 = jV;
                    j6 = J2;
                }
            }
            f3 = f4;
            f2 = f5;
            p037o.r rVar8 = new p037o.r();
            rVar8.f4155a = j24;
            rVar8.f4156b = j19;
            rVar8.f4157c = j25;
            rVar8.f4158d = f3;
            rVar8.f4159e = f2;
            this.f5720N = new C0140s(rVar8);
            jV = w.V(jMax) + this.f5723Q.f5846a;
            J2 = J6 - w.J(this.f5720N.f4160a);
            jMin2 = Math.min(j23, j12 / 2);
            if (J2 < jMin2) {
                j6 = jMin2;
                j5 = jV;
            } else {
                j5 = jV;
                j6 = J2;
            }
        } else {
            z4 = z3;
            j4 = -9223372036854775807L;
            j5 = -9223372036854775807L;
            j6 = j2;
        }
        long J7 = jMax - w.J(hVarB.f5876b);
        c cVar4 = this.f5723Q;
        p(new e(cVar4.f5846a, j5, this.f5727U, this.f5729X, J7, j12, j6, cVar4, i(), this.f5723Q.f5849d ? this.f5720N : null));
        if (this.f5731q) {
            return;
        }
        Handler handler = this.f5719M;
        c cVar5 = this.f5712F;
        handler.removeCallbacks(cVar5);
        if (z4) {
            Handler handler2 = this.f5719M;
            c cVar6 = this.f5723Q;
            long jX = w.x(this.f5727U);
            int size2 = cVar6.m.size() - 1;
            p059z.h hVarB3 = cVar6.b(size2);
            long j26 = hVarB3.f5876b;
            List list5 = hVarB3.f5877c;
            long J8 = w.J(j26);
            long jD4 = cVar6.d(size2);
            long J9 = w.J(jX);
            long J10 = w.J(cVar6.f5846a);
            long J11 = w.J(5000L);
            int i11 = 0;
            while (i11 < list5.size()) {
                List list6 = ((a) list5.get(i11)).f5838c;
                if (list6.isEmpty()) {
                    i2 = i11;
                } else {
                    i2 = i11;
                    h hVarD4 = ((m) list6.get(0)).d();
                    if (hVarD4 != null) {
                        long jM = (hVarD4.m(jD4, J9) + (J10 + J8)) - J9;
                        if (jM < J11 - 100000 || (jM > J11 && jM < J11 + 100000)) {
                            J11 = jM;
                        }
                    }
                }
                i11 = i2 + 1;
            }
            handler2.postDelayed(cVar5, p000a.a.s(J11, 1000L, RoundingMode.CEILING));
        }
        if (this.f5724R) {
            B();
            return;
        }
        if (z2) {
            c cVar7 = this.f5723Q;
            if (cVar7.f5849d) {
                long j27 = cVar7.f5850e;
                if (j27 != j4) {
                    this.f5719M.postDelayed(this.f5711E, Math.max(j2, (this.f5725S + (j27 == j2 ? 5000L : j27)) - SystemClock.elapsedRealtime()));
                }
            }
        }
    }

    public final void B() {
        Uri uri;
        this.f5719M.removeCallbacks(this.f5711E);
        if (this.f5716J.c()) {
            return;
        }
        if (this.f5716J.d()) {
            this.f5724R = true;
            return;
        }
        synchronized (this.f5709C) {
            uri = this.f5721O;
        }
        this.f5724R = false;
        s sVar = new s(this.f5715I, uri, 4, this.f5707A);
        d dVar = this.f5708B;
        this.f5736v.getClass();
        this.f5716J.f(sVar, dVar, 3);
        this.f5740z.h(new C0064u(sVar.f1853k), sVar.f1854l, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // L.AbstractC0045a
    public final A b(C c2, e eVar, long j2) {
        int iIntValue = ((Integer) c2.f1180a).intValue() - this.f5729X;
        f fVarA = a(c2);
        f fVar = new f(this.m.f6c, 0, c2);
        int i2 = this.f5729X + iIntValue;
        c cVar = this.f5723Q;
        z zVar = this.f5717K;
        long j3 = this.f5727U;
        w.j jVar = this.f1315p;
        p044r.k.h(jVar);
        b bVar = new b(i2, cVar, this.f5737w, iIntValue, this.f5733s, zVar, this.f5735u, fVar, this.f5736v, fVarA, j3, this.f5714H, eVar, this.f5734t, this.f5713G, jVar);
        this.f5710D.put(i2, bVar);
        return bVar;
    }

    @Override // L.AbstractC0045a
    public final synchronized C0144w i() {
        return this.f5730Y;
    }

    @Override // L.AbstractC0045a
    public final void k() {
        this.f5714H.a();
    }

    @Override // L.AbstractC0045a
    public final void o(z zVar) {
        this.f5717K = zVar;
        Looper looperMyLooper = Looper.myLooper();
        w.j jVar = this.f1315p;
        p044r.k.h(jVar);
        j jVar2 = this.f5735u;
        jVar2.c(looperMyLooper, jVar);
        jVar2.b();
        if (this.f5731q) {
            A(false);
            return;
        }
        this.f5715I = this.f5732r.e();
        this.f5716J = new p("DashMediaSource");
        this.f5719M = w.m(null);
        B();
    }

    @Override // L.AbstractC0045a
    public final void q(A a2) {
        b bVar = (b) a2;
        n nVar = bVar.f5687v;
        nVar.f5781r = true;
        nVar.m.removeCallbacksAndMessages(null);
        for (M.j jVar : bVar.f5668A) {
            jVar.B(bVar);
        }
        bVar.f5691z = null;
        this.f5710D.remove(bVar.f5676j);
    }

    @Override // L.AbstractC0045a
    public final void s() {
        this.f5724R = false;
        this.f5715I = null;
        p pVar = this.f5716J;
        if (pVar != null) {
            pVar.e(null);
            this.f5716J = null;
        }
        this.f5725S = 0L;
        this.f5726T = 0L;
        this.f5721O = this.f5722P;
        this.f5718L = null;
        Handler handler = this.f5719M;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f5719M = null;
        }
        this.f5727U = -9223372036854775807L;
        this.f5728V = 0;
        this.W = -9223372036854775807L;
        this.f5710D.clear();
        T t2 = this.f5737w;
        ((HashMap) t2.f1237j).clear();
        ((HashMap) t2.f1238k).clear();
        ((HashMap) t2.f1239l).clear();
        this.f5735u.release();
    }

    @Override // L.AbstractC0045a
    public final synchronized void v(C0144w c0144w) {
        this.f5730Y = c0144w;
    }

    public final void x() {
        boolean z2;
        p pVar = this.f5716J;
        d dVar = new d(this, 0);
        synchronized (b.f1922b) {
            z2 = b.f1923c;
        }
        if (z2) {
            dVar.b();
            return;
        }
        if (pVar == null) {
            pVar = new p("SntpClient");
        }
        pVar.f(new k(15), new A.c(dVar, 19), 1);
    }

    public final void y(s sVar, long j2) {
        long j3 = sVar.f1852j;
        Uri uri = sVar.m.f4853l;
        C0064u c0064u = new C0064u(j2);
        this.f5736v.getClass();
        this.f5740z.c(c0064u, sVar.f1854l, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void z(IOException iOException) {
        p044r.k.l("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.f5727U = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        A(true);
    }
}
