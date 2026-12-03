package p052v;

import B.p;
import B.z;
import L.A;
import L.AbstractC0045a;
import L.C;
import L.C0046b;
import L.C0059o;
import L.InterfaceC0069z;
import L.c0;
import L.e0;
import L.f0;
import L.j0;
import L.k0;
import O.r;
import O.t;
import O.x;
import P.d;
import P.h;
import S0.G;
import S0.I;
import S0.Z;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import io.flutter.plugin.platform.e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import p004b1.g;
import p037o.B;
import p037o.C0136n;
import p037o.C0140s;
import p037o.C0144w;
import p037o.D;
import p037o.F;
import p037o.L;
import p037o.M;
import p037o.N;
import p037o.O;
import p044r.k;
import p044r.n;
import p044r.q;
import p044r.s;
import p044r.w;
import p048t.i;
import p055x.y;
import w.c;
import w.j;

/* JADX INFO: loaded from: classes.dex */
public final class J implements Handler.Callback, InterfaceC0069z, c0 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final long f5001f0 = w.V(10000);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final C0168u f5002A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final Q f5003B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final a0 f5004C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final C0157i f5005D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final long f5006E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final j f5007F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final c f5008G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final s f5009H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public h0 f5010I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public b0 f5011J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public G f5012K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f5013L;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f5015N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public boolean f5016O;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f5018Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public int f5019R;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f5021T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f5022U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f5023V;
    public int W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public I f5024X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f5025Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f5026Z;
    public int a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f5027b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public C0161m f5028c0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public C0163o f5030e0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AbstractC0154f[] f5031j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Set f5032k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AbstractC0154f[] f5033l;
    public final boolean[] m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final O.w f5034n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final x f5035o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C0159k f5036p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final d f5037q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final s f5038r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final n f5039s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Looper f5040t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final N f5041u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final M f5042v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final long f5043w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final g f5044x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ArrayList f5045y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final q f5046z;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public boolean f5020S = false;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f5014M = false;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f5029d0 = -9223372036854775807L;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public long f5017P = -9223372036854775807L;

    public J(AbstractC0154f[] abstractC0154fArr, O.w wVar, x xVar, C0159k c0159k, d dVar, int i2, c cVar, h0 h0Var, C0157i c0157i, long j2, Looper looper, q qVar, C0168u c0168u, j jVar, C0163o c0163o) {
        Looper looper2;
        this.f5002A = c0168u;
        this.f5031j = abstractC0154fArr;
        this.f5034n = wVar;
        this.f5035o = xVar;
        this.f5036p = c0159k;
        this.f5037q = dVar;
        this.f5019R = i2;
        boolean z2 = false;
        this.f5010I = h0Var;
        this.f5005D = c0157i;
        this.f5006E = j2;
        this.f5046z = qVar;
        this.f5007F = jVar;
        this.f5030e0 = c0163o;
        this.f5008G = cVar;
        this.f5043w = c0159k.f5248g;
        L l2 = O.f3992a;
        b0 b0VarI = b0.i(xVar);
        this.f5011J = b0VarI;
        this.f5012K = new G(b0VarI);
        this.f5033l = new AbstractC0154f[abstractC0154fArr.length];
        this.m = new boolean[abstractC0154fArr.length];
        r rVar = (r) wVar;
        rVar.getClass();
        for (int i3 = 0; i3 < abstractC0154fArr.length; i3++) {
            AbstractC0154f abstractC0154f = abstractC0154fArr[i3];
            abstractC0154f.f5177n = i3;
            abstractC0154f.f5178o = jVar;
            abstractC0154f.f5179p = qVar;
            this.f5033l[i3] = abstractC0154f;
            AbstractC0154f abstractC0154f2 = this.f5033l[i3];
            synchronized (abstractC0154f2.f5174j) {
                abstractC0154f2.f5189z = rVar;
            }
        }
        this.f5044x = new g(this, qVar);
        this.f5045y = new ArrayList();
        this.f5032k = Collections.newSetFromMap(new IdentityHashMap());
        this.f5041u = new N();
        this.f5042v = new M();
        wVar.f1775a = this;
        wVar.f1776b = dVar;
        this.f5027b0 = true;
        s sVarA = qVar.a(looper, null);
        this.f5009H = sVarA;
        this.f5003B = new Q(cVar, sVarA, new E.w(this, 19), c0163o);
        this.f5004C = new a0(this, cVar, sVarA, jVar);
        n nVar = new n();
        this.f5039s = nVar;
        synchronized (nVar.f4524d) {
            try {
                if (((Looper) nVar.f4522b) == null) {
                    if (nVar.f4521a == 0 && ((HandlerThread) nVar.f4523c) == null) {
                        z2 = true;
                    }
                    k.g(z2);
                    HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                    nVar.f4523c = handlerThread;
                    handlerThread.start();
                    nVar.f4522b = ((HandlerThread) nVar.f4523c).getLooper();
                }
                nVar.f4521a++;
                looper2 = (Looper) nVar.f4522b;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f5040t = looper2;
        this.f5038r = qVar.a(looper2, this);
    }

    public static Pair J(O o2, I i2, boolean z2, int i3, boolean z3, N n2, M m) {
        int iK;
        O o3 = i2.f4998a;
        if (o2.p()) {
            return null;
        }
        O o4 = o3.p() ? o2 : o3;
        try {
            Pair pairI = o4.i(n2, m, i2.f4999b, i2.f5000c);
            if (!o2.equals(o4)) {
                if (o2.b(pairI.first) == -1) {
                    if (!z2 || (iK = K(n2, m, i3, z3, pairI.first, o4, o2)) == -1) {
                        return null;
                    }
                    return o2.i(n2, m, iK, -9223372036854775807L);
                }
                if (o4.g(pairI.first, m).f3973f && o4.m(m.f3970c, n2, 0L).f3989n == o4.b(pairI.first)) {
                    return o2.i(n2, m, o2.g(pairI.first, m).f3970c, i2.f5000c);
                }
            }
            return pairI;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int K(N n2, M m, int i2, boolean z2, Object obj, O o2, O o3) {
        O o4 = o2;
        Object obj2 = o4.m(o4.g(obj, m).f3970c, n2, 0L).f3977a;
        for (int i3 = 0; i3 < o3.o(); i3++) {
            if (o3.m(i3, n2, 0L).f3977a.equals(obj2)) {
                return i3;
            }
        }
        int iB = o4.b(obj);
        int iH = o4.h();
        int iB2 = -1;
        int i4 = 0;
        while (i4 < iH && iB2 == -1) {
            O o5 = o4;
            int iD = o5.d(iB, m, n2, i2, z2);
            if (iD == -1) {
                break;
            }
            iB2 = o3.b(o5.l(iD));
            i4++;
            o4 = o5;
            iB = iD;
        }
        if (iB2 == -1) {
            return -1;
        }
        return o3.f(iB2, m, false).f3970c;
    }

    public static void R(AbstractC0154f abstractC0154f, long j2) {
        abstractC0154f.f5186w = true;
        if (abstractC0154f instanceof N.d) {
            N.d dVar = (N.d) abstractC0154f;
            k.g(dVar.f5186w);
            dVar.f1613S = j2;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [L.A, L.e0, java.lang.Object] */
    public static boolean p(O o2) {
        if (o2 != null) {
            try {
                ?? r2 = o2.f5056a;
                if (o2.f5060e) {
                    for (c0 c0Var : o2.f5058c) {
                        if (c0Var != null) {
                            c0Var.a();
                        }
                    }
                } else {
                    r2.q();
                }
                if ((!o2.f5060e ? 0L : r2.g()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public static boolean q(AbstractC0154f abstractC0154f) {
        return abstractC0154f.f5180q != 0;
    }

    public final void A() {
        this.f5012K.c(1);
        F(false, false, false, true);
        C0159k c0159k = this.f5036p;
        HashMap map = c0159k.f5249h;
        long id = Thread.currentThread().getId();
        long j2 = c0159k.f5250i;
        k.f("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j2 == -1 || j2 == id);
        c0159k.f5250i = id;
        j jVar = this.f5007F;
        if (!map.containsKey(jVar)) {
            map.put(jVar, new C0158j());
        }
        C0158j c0158j = (C0158j) map.get(jVar);
        c0158j.getClass();
        int i2 = c0159k.f5247f;
        if (i2 == -1) {
            i2 = 13107200;
        }
        c0158j.f5241b = i2;
        c0158j.f5240a = false;
        b0(this.f5011J.f5134a.p() ? 4 : 2);
        h hVar = (h) this.f5037q;
        hVar.getClass();
        a0 a0Var = this.f5004C;
        ArrayList arrayList = a0Var.f5122b;
        k.g(!a0Var.f5131k);
        a0Var.f5132l = hVar;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            Z z2 = (Z) arrayList.get(i3);
            a0Var.e(z2);
            a0Var.f5127g.add(z2);
        }
        a0Var.f5131k = true;
        this.f5038r.e(2);
    }

    public final void B() {
        try {
            F(true, false, true, false);
            C();
            C0159k c0159k = this.f5036p;
            if (c0159k.f5249h.remove(this.f5007F) != null) {
                c0159k.d();
            }
            if (c0159k.f5249h.isEmpty()) {
                c0159k.f5250i = -1L;
            }
            b0(1);
            this.f5039s.f();
            synchronized (this) {
                this.f5013L = true;
                notifyAll();
            }
        } catch (Throwable th) {
            this.f5039s.f();
            synchronized (this) {
                this.f5013L = true;
                notifyAll();
                throw th;
            }
        }
    }

    public final void C() {
        for (int i2 = 0; i2 < this.f5031j.length; i2++) {
            AbstractC0154f abstractC0154f = this.f5033l[i2];
            synchronized (abstractC0154f.f5174j) {
                abstractC0154f.f5189z = null;
            }
            AbstractC0154f abstractC0154f2 = this.f5031j[i2];
            k.g(abstractC0154f2.f5180q == 0);
            abstractC0154f2.r();
        }
    }

    public final void D(int i2, int i3, f0 f0Var) throws Throwable {
        this.f5012K.c(1);
        a0 a0Var = this.f5004C;
        a0Var.getClass();
        k.c(i2 >= 0 && i2 <= i3 && i3 <= a0Var.f5122b.size());
        a0Var.f5130j = f0Var;
        a0Var.g(i2, i3);
        l(a0Var.b(), false);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0102  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    public final void E() throws C0161m {
        int i2;
        int i3;
        float f2 = this.f5044x.d().f3952a;
        Q q2 = this.f5003B;
        O o2 = q2.f5088i;
        O o3 = q2.f5089j;
        x xVar = null;
        O o4 = o2;
        boolean z2 = true;
        while (o4 != null && o4.f5060e) {
            b0 b0Var = this.f5011J;
            x xVarJ = o4.j(f2, b0Var.f5134a, b0Var.f5145l);
            x xVar2 = o4 == this.f5003B.f5088i ? xVarJ : xVar;
            x xVar3 = o4.f5069o;
            t[] tVarArr = xVarJ.f1779c;
            if (xVar3 != null && xVar3.f1779c.length == tVarArr.length) {
                int i4 = 0;
                while (true) {
                    if (i4 >= tVarArr.length) {
                        if (o4 == o3) {
                            z2 = false;
                        }
                        o4 = o4.m;
                        xVar = xVar2;
                    } else if (xVarJ.a(xVar3, i4)) {
                        i4++;
                    }
                }
            }
            if (!z2) {
                i2 = 4;
                this.f5003B.l(o4);
                if (o4.f5060e) {
                    i3 = 4;
                    o4.a(xVarJ, Math.max(o4.f5062g.f5072b, this.f5025Y - o4.f5070p), false, new boolean[o4.f5065j.length]);
                }
                k(true);
                if (this.f5011J.f5138e != i3) {
                    t();
                    k0();
                    this.f5038r.e(2);
                    return;
                }
                return;
            }
            Q q3 = this.f5003B;
            O o5 = q3.f5088i;
            boolean zL = q3.l(o5);
            boolean[] zArr = new boolean[this.f5031j.length];
            xVar2.getClass();
            long jA = o5.a(xVar2, this.f5011J.f5151s, zL, zArr);
            b0 b0Var2 = this.f5011J;
            boolean z3 = (b0Var2.f5138e == 4 || jA == b0Var2.f5151s) ? false : true;
            b0 b0Var3 = this.f5011J;
            i2 = 4;
            this.f5011J = o(b0Var3.f5135b, jA, b0Var3.f5136c, b0Var3.f5137d, z3, 5);
            if (z3) {
                H(jA);
            }
            boolean[] zArr2 = new boolean[this.f5031j.length];
            int i5 = 0;
            while (true) {
                AbstractC0154f[] abstractC0154fArr = this.f5031j;
                if (i5 >= abstractC0154fArr.length) {
                    break;
                }
                AbstractC0154f abstractC0154f = abstractC0154fArr[i5];
                boolean zQ = q(abstractC0154f);
                zArr2[i5] = zQ;
                c0 c0Var = o5.f5058c[i5];
                if (zQ) {
                    if (c0Var != abstractC0154f.f5181r) {
                        c(i5);
                    } else if (zArr[i5]) {
                        long j2 = this.f5025Y;
                        abstractC0154f.f5186w = false;
                        abstractC0154f.f5184u = j2;
                        abstractC0154f.f5185v = j2;
                        abstractC0154f.q(j2, false);
                    }
                }
                i5++;
            }
            e(zArr2, this.f5025Y);
            i3 = i2;
            k(true);
            if (this.f5011J.f5138e != i3) {
                t();
                k0();
                this.f5038r.e(2);
                return;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0090  */
    /* JADX WARN: Code duplicated, block: B:38:0x00be A[PHI: r5 r6 r8
  0x00be: PHI (r5v5 L.C) = (r5v4 L.C), (r5v20 L.C) binds: [B:34:0x0094, B:36:0x00b9] A[DONT_GENERATE, DONT_INLINE]
  0x00be: PHI (r6v2 long) = (r6v1 long), (r6v19 long) binds: [B:34:0x0094, B:36:0x00b9] A[DONT_GENERATE, DONT_INLINE]
  0x00be: PHI (r8v2 long) = (r8v1 long), (r8v10 long) binds: [B:34:0x0094, B:36:0x00b9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:56:0x0127  */
    /* JADX WARN: Code duplicated, block: B:57:0x0129  */
    /* JADX WARN: Code duplicated, block: B:59:0x012e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0133  */
    /* JADX WARN: Code duplicated, block: B:63:0x0138  */
    /* JADX WARN: Code duplicated, block: B:65:0x013d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0142  */
    /* JADX WARN: Code duplicated, block: B:69:0x0149  */
    /* JADX WARN: Code duplicated, block: B:72:0x0170  */
    /* JADX WARN: Code duplicated, block: B:74:0x017a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0188 A[LOOP:3: B:75:0x0180->B:77:0x0188, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x01af  */
    public final void F(boolean z2, boolean z3, boolean z4, boolean z5) {
        AbstractC0154f[] abstractC0154fArr;
        long j2;
        boolean z6;
        O f0Var;
        C c2;
        b0 b0Var;
        C0161m c0161m;
        k0 k0Var;
        x xVar;
        List list;
        Q q2;
        int i2;
        this.f5038r.d(2);
        this.f5028c0 = null;
        m0(false, true);
        g gVar = this.f5044x;
        gVar.f2809k = false;
        i0 i0Var = (i0) gVar.f2810l;
        if (i0Var.f5237k) {
            i0Var.b(i0Var.e());
            i0Var.f5237k = false;
        }
        this.f5025Y = 1000000000000L;
        int i3 = 0;
        while (true) {
            abstractC0154fArr = this.f5031j;
            if (i3 >= abstractC0154fArr.length) {
                break;
            }
            try {
                c(i3);
            } catch (RuntimeException | C0161m e2) {
                k.l("ExoPlayerImplInternal", "Disable failed.", e2);
            }
            i3++;
        }
        if (z2) {
            for (AbstractC0154f abstractC0154f : abstractC0154fArr) {
                if (this.f5032k.remove(abstractC0154f)) {
                    try {
                        abstractC0154f.z();
                    } catch (RuntimeException e3) {
                        k.l("ExoPlayerImplInternal", "Reset failed.", e3);
                    }
                }
            }
        }
        this.W = 0;
        b0 b0Var2 = this.f5011J;
        C c3 = b0Var2.f5135b;
        long jLongValue = b0Var2.f5151s;
        if (this.f5011J.f5135b.b()) {
            j2 = this.f5011J.f5136c;
        } else {
            b0 b0Var3 = this.f5011J;
            M m = this.f5042v;
            C c4 = b0Var3.f5135b;
            O o2 = b0Var3.f5134a;
            if (o2.p() || o2.g(c4.f1180a, m).f3973f) {
                j2 = this.f5011J.f5136c;
            } else {
                j2 = this.f5011J.f5151s;
            }
        }
        if (z3) {
            this.f5024X = null;
            Pair pairG = g(this.f5011J.f5134a);
            c3 = (C) pairG.first;
            jLongValue = ((Long) pairG.second).longValue();
            j2 = -9223372036854775807L;
            z6 = c3.equals(this.f5011J.f5135b) ? false : true;
        }
        long j3 = jLongValue;
        long j4 = j2;
        this.f5003B.b();
        this.f5018Q = false;
        O o3 = this.f5011J.f5134a;
        if (z4 && (o3 instanceof f0)) {
            f0 f0Var2 = (f0) o3;
            f0 f0Var3 = this.f5004C.f5130j;
            O[] oArr = f0Var2.f5197h;
            O[] oArr2 = new O[oArr.length];
            for (int i4 = 0; i4 < oArr.length; i4++) {
                oArr2[i4] = new j0(oArr[i4]);
            }
            f0Var = new f0(oArr2, f0Var2.f5198i, f0Var3);
            if (c3.f1181b != -1) {
                f0Var.g(c3.f1180a, this.f5042v);
                int i5 = this.f5042v.f3970c;
                N n2 = this.f5041u;
                f0Var.m(i5, n2, 0L);
                if (n2.a()) {
                    c2 = new C(c3.f1180a, c3.f1183d);
                }
            }
            b0Var = this.f5011J;
            int i6 = b0Var.f5138e;
            if (z5) {
                c0161m = null;
            } else {
                c0161m = b0Var.f5139f;
            }
            if (z6) {
                k0Var = k0.f1403d;
            } else {
                k0Var = b0Var.f5141h;
            }
            k0 k0Var2 = k0Var;
            if (z6) {
                xVar = this.f5035o;
            } else {
                xVar = b0Var.f5142i;
            }
            x xVar2 = xVar;
            if (z6) {
                G g2 = I.f2152k;
                list = Z.f2178n;
            } else {
                list = b0Var.f5143j;
            }
            this.f5011J = new b0(f0Var, c2, j4, j3, i6, c0161m, false, k0Var2, xVar2, list, c2, b0Var.f5145l, b0Var.m, b0Var.f5146n, b0Var.f5147o, j3, 0L, j3, 0L, false);
            if (z4) {
                q2 = this.f5003B;
                if (!q2.f5094p.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (i2 = 0; i2 < q2.f5094p.size(); i2++) {
                        ((O) q2.f5094p.get(i2)).i();
                    }
                    q2.f5094p = arrayList;
                    q2.f5091l = null;
                    q2.j();
                }
                a0 a0Var = this.f5004C;
                HashMap map = a0Var.f5126f;
                for (Y y2 : map.values()) {
                    try {
                        y2.f5110a.r(y2.f5111b);
                    } catch (RuntimeException e4) {
                        k.l("MediaSourceList", "Failed to release child source.", e4);
                    }
                    AbstractC0045a abstractC0045a = y2.f5110a;
                    X x2 = y2.f5112c;
                    abstractC0045a.u(x2);
                    y2.f5110a.t(x2);
                }
                map.clear();
                a0Var.f5127g.clear();
                a0Var.f5131k = false;
            }
        }
        f0Var = o3;
        c2 = c3;
        b0Var = this.f5011J;
        int i7 = b0Var.f5138e;
        if (z5) {
            c0161m = null;
        } else {
            c0161m = b0Var.f5139f;
        }
        if (z6) {
            k0Var = k0.f1403d;
        } else {
            k0Var = b0Var.f5141h;
        }
        k0 k0Var3 = k0Var;
        if (z6) {
            xVar = this.f5035o;
        } else {
            xVar = b0Var.f5142i;
        }
        x xVar3 = xVar;
        if (z6) {
            G g3 = I.f2152k;
            list = Z.f2178n;
        } else {
            list = b0Var.f5143j;
        }
        this.f5011J = new b0(f0Var, c2, j4, j3, i7, c0161m, false, k0Var3, xVar3, list, c2, b0Var.f5145l, b0Var.m, b0Var.f5146n, b0Var.f5147o, j3, 0L, j3, 0L, false);
        if (z4) {
            q2 = this.f5003B;
            if (!q2.f5094p.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                while (i2 < q2.f5094p.size()) {
                    ((O) q2.f5094p.get(i2)).i();
                }
                q2.f5094p = arrayList2;
                q2.f5091l = null;
                q2.j();
            }
            a0 a0Var2 = this.f5004C;
            HashMap map2 = a0Var2.f5126f;
            while (r5.hasNext()) {
                y2.f5110a.r(y2.f5111b);
                AbstractC0045a abstractC0045a2 = y2.f5110a;
                X x3 = y2.f5112c;
                abstractC0045a2.u(x3);
                y2.f5110a.t(x3);
            }
            map2.clear();
            a0Var2.f5127g.clear();
            a0Var2.f5131k = false;
        }
    }

    public final void G() {
        O o2 = this.f5003B.f5088i;
        this.f5015N = o2 != null && o2.f5062g.f5078h && this.f5014M;
    }

    public final void H(long j2) {
        O o2 = this.f5003B.f5088i;
        long j3 = j2 + (o2 == null ? 1000000000000L : o2.f5070p);
        this.f5025Y = j3;
        ((i0) this.f5044x.f2810l).b(j3);
        for (AbstractC0154f abstractC0154f : this.f5031j) {
            if (q(abstractC0154f)) {
                long j4 = this.f5025Y;
                abstractC0154f.f5186w = false;
                abstractC0154f.f5184u = j4;
                abstractC0154f.f5185v = j4;
                abstractC0154f.q(j4, false);
            }
        }
        for (O o3 = r0.f5088i; o3 != null; o3 = o3.m) {
            for (t tVar : o3.f5069o.f1779c) {
                if (tVar != null) {
                    tVar.r();
                }
            }
        }
    }

    public final void I(O o2, O o3) {
        if (o2.p() && o3.p()) {
            return;
        }
        ArrayList arrayList = this.f5045y;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            z.m(arrayList.get(size));
            throw null;
        }
    }

    public final void L(long j2) {
        this.f5038r.f4537a.sendEmptyMessageAtTime(2, j2 + ((this.f5011J.f5138e != 3 || c0()) ? f5001f0 : 1000L));
    }

    public final void M(boolean z2) throws C0161m {
        C c2 = this.f5003B.f5088i.f5062g.f5071a;
        long jO = O(c2, this.f5011J.f5151s, true, false);
        if (jO != this.f5011J.f5151s) {
            b0 b0Var = this.f5011J;
            this.f5011J = o(c2, jO, b0Var.f5136c, b0Var.f5137d, z2, 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x00c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x00a0 A[Catch: all -> 0x00a3, TryCatch #1 {all -> 0x00a3, blocks: (B:21:0x0096, B:23:0x00a0, B:30:0x00ac, B:32:0x00b2, B:33:0x00b5, B:35:0x00bd, B:39:0x00cd, B:43:0x00d5), top: B:97:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ac A[Catch: all -> 0x00a3, TryCatch #1 {all -> 0x00a3, blocks: (B:21:0x0096, B:23:0x00a0, B:30:0x00ac, B:32:0x00b2, B:33:0x00b5, B:35:0x00bd, B:39:0x00cd, B:43:0x00d5), top: B:97:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00b2 A[Catch: all -> 0x00a3, TryCatch #1 {all -> 0x00a3, blocks: (B:21:0x0096, B:23:0x00a0, B:30:0x00ac, B:32:0x00b2, B:33:0x00b5, B:35:0x00bd, B:39:0x00cd, B:43:0x00d5), top: B:97:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00bd A[Catch: all -> 0x00a3, TRY_LEAVE, TryCatch #1 {all -> 0x00a3, blocks: (B:21:0x0096, B:23:0x00a0, B:30:0x00ac, B:32:0x00b2, B:33:0x00b5, B:35:0x00bd, B:39:0x00cd, B:43:0x00d5), top: B:97:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00de  */
    /* JADX WARN: Code duplicated, block: B:60:0x010f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0119  */
    /* JADX WARN: Code duplicated, block: B:64:0x011b  */
    /* JADX WARN: Code duplicated, block: B:67:0x0124  */
    /* JADX WARN: Code duplicated, block: B:69:0x0127  */
    /* JADX WARN: Code duplicated, block: B:73:0x0131  */
    /* JADX WARN: Code duplicated, block: B:74:0x0134  */
    /* JADX WARN: Type inference failed for: r0v16, types: [L.A, java.lang.Object] */
    public final void N(I i2) throws Throwable {
        long jLongValue;
        C cN;
        long j2;
        boolean z2;
        long j3;
        long j4;
        O o2;
        long jB;
        b0 b0Var;
        int i3;
        long j5;
        C c2;
        int i4;
        long j6;
        boolean z3;
        Q q2;
        boolean z4;
        long jO;
        boolean z5;
        C c3;
        long j7;
        J j8 = this;
        j8.f5012K.c(1);
        Pair pairJ = J(j8.f5011J.f5134a, i2, true, j8.f5019R, j8.f5020S, j8.f5041u, j8.f5042v);
        try {
            if (pairJ != null) {
                Object obj = pairJ.first;
                jLongValue = ((Long) pairJ.second).longValue();
                long j9 = i2.f5000c == -9223372036854775807L ? -9223372036854775807L : jLongValue;
                cN = j8.f5003B.n(j8.f5011J.f5134a, obj, jLongValue);
                if (cN.b()) {
                    j8.f5011J.f5134a.g(cN.f1180a, j8.f5042v);
                    if (j8.f5042v.e(cN.f1181b) == cN.f1182c) {
                        j8.f5042v.f3974g.getClass();
                    }
                    z2 = true;
                    j3 = j9;
                    jLongValue = 0;
                } else {
                    j2 = 0;
                    z2 = i2.f5000c == -9223372036854775807L;
                    j3 = j9;
                }
                if (j8.f5011J.f5134a.p()) {
                    if (pairJ == null) {
                        if (j8.f5011J.f5138e != 1) {
                            j8.b0(4);
                        }
                        j8.F(false, true, false, true);
                    } else {
                        if (cN.equals(j8.f5011J.f5135b)) {
                            try {
                                o2 = j8.f5003B.f5088i;
                                if (o2 == null && o2.f5060e && jLongValue != j2) {
                                    jB = o2.f5056a.b(jLongValue, j8.f5010I);
                                } else {
                                    jB = jLongValue;
                                }
                                if (w.V(jB) != w.V(j8.f5011J.f5151s) && ((i3 = (b0Var = j8.f5011J).f5138e) == 2 || i3 == 3)) {
                                    j5 = b0Var.f5151s;
                                    z2 = z2;
                                    c2 = cN;
                                    i4 = 2;
                                    j6 = j5;
                                }
                            } catch (Throwable th) {
                                th = th;
                                cN = cN;
                                j4 = jLongValue;
                                j8.f5011J = j8.o(cN, j4, j3, j4, z2, 2);
                                throw th;
                            }
                        } else {
                            jB = jLongValue;
                        }
                        try {
                            if (j8.f5011J.f5138e == 4) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            q2 = j8.f5003B;
                            if (q2.f5088i != q2.f5089j) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            jO = j8.O(cN, jB, z4, z3);
                            if (jLongValue != jO) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            z2 |= z5;
                            try {
                                b0 b0Var2 = j8.f5011J;
                                c3 = cN;
                                try {
                                    O o3 = b0Var2.f5134a;
                                    j7 = j3;
                                    try {
                                        j8.l0(o3, c3, o3, b0Var2.f5135b, j7, true);
                                        c2 = c3;
                                        j3 = j7;
                                        j5 = jO;
                                        i4 = 2;
                                        j6 = j5;
                                        j8 = this;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        cN = c3;
                                        j3 = j7;
                                        j4 = jO;
                                        j8.f5011J = j8.o(cN, j4, j3, j4, z2, 2);
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    cN = c3;
                                    j3 = j3;
                                    j4 = jO;
                                    j8.f5011J = j8.o(cN, j4, j3, j4, z2, 2);
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            j3 = j3;
                            j4 = jLongValue;
                            j8.f5011J = j8.o(cN, j4, j3, j4, z2, 2);
                            throw th;
                        }
                    }
                    j8.f5011J = j8.o(c2, j5, j3, j6, z2, i4);
                    return;
                }
                j8.f5024X = i2;
                z2 = z2;
                c2 = cN;
                j5 = jLongValue;
                i4 = 2;
                j6 = j5;
                j8 = this;
                j8.f5011J = j8.o(c2, j5, j3, j6, z2, i4);
                return;
            }
            Pair pairG = j8.g(j8.f5011J.f5134a);
            cN = (C) pairG.first;
            jLongValue = ((Long) pairG.second).longValue();
            z2 = !j8.f5011J.f5134a.p();
            j3 = -9223372036854775807L;
            if (j8.f5011J.f5134a.p()) {
                if (pairJ == null) {
                    if (j8.f5011J.f5138e != 1) {
                        j8.b0(4);
                    }
                    j8.F(false, true, false, true);
                } else {
                    if (cN.equals(j8.f5011J.f5135b)) {
                        o2 = j8.f5003B.f5088i;
                        if (o2 == null) {
                            jB = jLongValue;
                        } else {
                            jB = jLongValue;
                        }
                        if (w.V(jB) != w.V(j8.f5011J.f5151s)) {
                        }
                    } else {
                        jB = jLongValue;
                    }
                    if (j8.f5011J.f5138e == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    q2 = j8.f5003B;
                    if (q2.f5088i != q2.f5089j) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    jO = j8.O(cN, jB, z4, z3);
                    if (jLongValue != jO) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z2 |= z5;
                    b0 b0Var3 = j8.f5011J;
                    c3 = cN;
                    O o4 = b0Var3.f5134a;
                    j7 = j3;
                    j8.l0(o4, c3, o4, b0Var3.f5135b, j7, true);
                    c2 = c3;
                    j3 = j7;
                    j5 = jO;
                    i4 = 2;
                    j6 = j5;
                    j8 = this;
                }
                j8.f5011J = j8.o(c2, j5, j3, j6, z2, i4);
                return;
            }
            j8.f5024X = i2;
            z2 = z2;
            c2 = cN;
            j5 = jLongValue;
            i4 = 2;
            j6 = j5;
            j8 = this;
            j8.f5011J = j8.o(c2, j5, j3, j6, z2, i4);
            return;
        } catch (Throwable th6) {
            th = th6;
        }
        j2 = 0;
    }

    /* JADX WARN: Type inference failed for: r9v8, types: [L.A, java.lang.Object] */
    public final long O(C c2, long j2, boolean z2, boolean z3) throws C0161m {
        AbstractC0154f[] abstractC0154fArr;
        g0();
        m0(false, true);
        if (z3 || this.f5011J.f5138e == 3) {
            b0(2);
        }
        Q q2 = this.f5003B;
        O o2 = q2.f5088i;
        O o3 = o2;
        while (o3 != null && !c2.equals(o3.f5062g.f5071a)) {
            o3 = o3.m;
        }
        if (z2 || o2 != o3 || (o3 != null && o3.f5070p + j2 < 0)) {
            int i2 = 0;
            while (true) {
                abstractC0154fArr = this.f5031j;
                if (i2 >= abstractC0154fArr.length) {
                    break;
                }
                c(i2);
                i2++;
            }
            if (o3 != null) {
                while (q2.f5088i != o3) {
                    q2.a();
                }
                q2.l(o3);
                o3.f5070p = 1000000000000L;
                e(new boolean[abstractC0154fArr.length], q2.f5089j.e());
            }
        }
        if (o3 != null) {
            ?? r9 = o3.f5056a;
            q2.l(o3);
            if (!o3.f5060e) {
                o3.f5062g = o3.f5062g.b(j2);
            } else if (o3.f5061f) {
                j2 = r9.t(j2);
                r9.u(j2 - this.f5043w);
            }
            H(j2);
            t();
        } else {
            q2.b();
            H(j2);
        }
        k(false);
        this.f5038r.e(2);
        return j2;
    }

    public final void P(e0 e0Var) {
        s sVar = this.f5038r;
        if (e0Var.f5170f != this.f5040t) {
            sVar.a(15, e0Var).b();
            return;
        }
        synchronized (e0Var) {
        }
        try {
            e0Var.f5165a.b(e0Var.f5168d, e0Var.f5169e);
            e0Var.b(true);
            int i2 = this.f5011J.f5138e;
            if (i2 == 3 || i2 == 2) {
                sVar.e(2);
            }
        } catch (Throwable th) {
            e0Var.b(true);
            throw th;
        }
    }

    public final void Q(e0 e0Var) {
        Looper looper = e0Var.f5170f;
        if (looper.getThread().isAlive()) {
            this.f5046z.a(looper, null).c(new B.r(this, e0Var));
        } else {
            k.w("TAG", "Trying to send message on a dead thread.");
            e0Var.b(false);
        }
    }

    public final void S(boolean z2, AtomicBoolean atomicBoolean) {
        if (this.f5021T != z2) {
            this.f5021T = z2;
            if (!z2) {
                for (AbstractC0154f abstractC0154f : this.f5031j) {
                    if (!q(abstractC0154f) && this.f5032k.remove(abstractC0154f)) {
                        abstractC0154f.z();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    public final void T(F f2) throws Throwable {
        this.f5012K.c(1);
        int i2 = f2.f4985c;
        f0 f0Var = f2.f4984b;
        ArrayList arrayList = f2.f4983a;
        if (i2 != -1) {
            this.f5024X = new I(new f0(arrayList, f0Var), f2.f4985c, f2.f4986d);
        }
        a0 a0Var = this.f5004C;
        ArrayList arrayList2 = a0Var.f5122b;
        a0Var.g(0, arrayList2.size());
        l(a0Var.a(arrayList2.size(), arrayList, f0Var), false);
    }

    public final void U(boolean z2) throws C0161m {
        this.f5014M = z2;
        G();
        if (this.f5015N) {
            Q q2 = this.f5003B;
            if (q2.f5089j != q2.f5088i) {
                M(true);
                k(false);
            }
        }
    }

    public final void V(boolean z2, int i2, boolean z3, int i3) {
        this.f5012K.c(z3 ? 1 : 0);
        this.f5011J = this.f5011J.d(i3, i2, z2);
        m0(false, false);
        for (O o2 = this.f5003B.f5088i; o2 != null; o2 = o2.m) {
            for (t tVar : o2.f5069o.f1779c) {
                if (tVar != null) {
                    tVar.b(z2);
                }
            }
        }
        if (!c0()) {
            g0();
            k0();
            return;
        }
        int i4 = this.f5011J.f5138e;
        s sVar = this.f5038r;
        if (i4 != 3) {
            if (i4 == 2) {
                sVar.e(2);
            }
        } else {
            g gVar = this.f5044x;
            gVar.f2809k = true;
            ((i0) gVar.f2810l).f();
            e0();
            sVar.e(2);
        }
    }

    public final void W(F f2) {
        this.f5038r.d(16);
        g gVar = this.f5044x;
        gVar.c(f2);
        F fD = gVar.d();
        n(fD, fD.f3952a, true, true);
    }

    public final void X(C0163o c0163o) {
        this.f5030e0 = c0163o;
        O o2 = this.f5011J.f5134a;
        Q q2 = this.f5003B;
        q2.getClass();
        c0163o.getClass();
        if (q2.f5094p.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < q2.f5094p.size(); i2++) {
            ((O) q2.f5094p.get(i2)).i();
        }
        q2.f5094p = arrayList;
        q2.f5091l = null;
        q2.j();
    }

    public final void Y(int i2) throws C0161m {
        this.f5019R = i2;
        O o2 = this.f5011J.f5134a;
        Q q2 = this.f5003B;
        q2.f5086g = i2;
        if (!q2.p(o2)) {
            M(true);
        }
        k(false);
    }

    public final void Z(boolean z2) throws C0161m {
        this.f5020S = z2;
        O o2 = this.f5011J.f5134a;
        Q q2 = this.f5003B;
        q2.f5087h = z2;
        if (!q2.p(o2)) {
            M(true);
        }
        k(false);
    }

    @Override // L.InterfaceC0069z
    public final void a(A a2) {
        this.f5038r.a(8, a2).b();
    }

    public final void a0(f0 f0Var) throws Throwable {
        this.f5012K.c(1);
        a0 a0Var = this.f5004C;
        int size = a0Var.f5122b.size();
        if (f0Var.f1362b.length != size) {
            f0Var = new f0(new Random(f0Var.f1361a.nextLong())).a(size);
        }
        a0Var.f5130j = f0Var;
        l(a0Var.b(), false);
    }

    public final void b(F f2, int i2) throws Throwable {
        this.f5012K.c(1);
        a0 a0Var = this.f5004C;
        if (i2 == -1) {
            i2 = a0Var.f5122b.size();
        }
        l(a0Var.a(i2, f2.f4983a, f2.f4984b), false);
    }

    public final void b0(int i2) {
        b0 b0Var = this.f5011J;
        if (b0Var.f5138e != i2) {
            if (i2 != 2) {
                this.f5029d0 = -9223372036854775807L;
            }
            this.f5011J = b0Var.g(i2);
        }
    }

    public final void c(int i2) {
        AbstractC0154f abstractC0154f = this.f5031j[i2];
        if (q(abstractC0154f)) {
            x(i2, false);
            g gVar = this.f5044x;
            if (abstractC0154f == ((AbstractC0154f) gVar.f2811n)) {
                gVar.f2812o = null;
                gVar.f2811n = null;
                gVar.f2808j = true;
            }
            int i3 = abstractC0154f.f5180q;
            if (i3 == 2) {
                k.g(i3 == 2);
                abstractC0154f.f5180q = 1;
                abstractC0154f.u();
            }
            k.g(abstractC0154f.f5180q == 1);
            abstractC0154f.f5176l.j();
            abstractC0154f.f5180q = 0;
            abstractC0154f.f5181r = null;
            abstractC0154f.f5182s = null;
            abstractC0154f.f5186w = false;
            abstractC0154f.o();
            this.W--;
        }
    }

    public final boolean c0() {
        b0 b0Var = this.f5011J;
        return b0Var.f5145l && b0Var.f5146n == 0;
    }

    /* JADX WARN: Failed to calculate best type for var: r13v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v1 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v1 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v2 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v5 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r23v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v4 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r23v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v6 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r23v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v7 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v40 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v40 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v36 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v36 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v37 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v37 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v40 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v40 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v41 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v41 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v1 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v2 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v5 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v6 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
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
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v1 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public final void d() throws p052v.C0161m {
        /*
            Method dump skipped, instruction units count: 1895
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p052v.J.d():void");
    }

    public final boolean d0(O o2, C c2) {
        if (c2.b() || o2.p()) {
            return false;
        }
        int i2 = o2.g(c2.f1180a, this.f5042v).f3970c;
        N n2 = this.f5041u;
        o2.n(i2, n2);
        return n2.a() && n2.f3985i && n2.f3982f != -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0113  */
    public final void e(boolean[] zArr, long j2) throws C0161m {
        AbstractC0154f[] abstractC0154fArr;
        Set set;
        Q q2;
        N n2;
        Q q3 = this.f5003B;
        O o2 = q3.f5089j;
        x xVar = o2.f5069o;
        int i2 = 0;
        while (true) {
            abstractC0154fArr = this.f5031j;
            int length = abstractC0154fArr.length;
            set = this.f5032k;
            if (i2 >= length) {
                break;
            }
            if (!xVar.b(i2) && set.remove(abstractC0154fArr[i2])) {
                abstractC0154fArr[i2].z();
            }
            i2++;
        }
        int i3 = 0;
        while (i3 < abstractC0154fArr.length) {
            if (xVar.b(i3)) {
                boolean z2 = zArr[i3];
                AbstractC0154f abstractC0154f = abstractC0154fArr[i3];
                if (q(abstractC0154f)) {
                    q2 = q3;
                } else {
                    O o3 = q3.f5089j;
                    boolean z3 = o3 == q3.f5088i;
                    x xVar2 = o3.f5069o;
                    g0 g0Var = xVar2.f1778b[i3];
                    t tVar = xVar2.f1779c[i3];
                    int length2 = tVar != null ? tVar.length() : 0;
                    C0136n[] c0136nArr = new C0136n[length2];
                    for (int i4 = 0; i4 < length2; i4++) {
                        c0136nArr[i4] = tVar.c(i4);
                    }
                    boolean z4 = c0() && this.f5011J.f5138e == 3;
                    boolean z5 = !z2 && z4;
                    this.W++;
                    set.add(abstractC0154f);
                    c0 c0Var = o3.f5058c[i3];
                    q2 = q3;
                    long j3 = o3.f5070p;
                    C c2 = o3.f5062g.f5071a;
                    k.g(abstractC0154f.f5180q == 0);
                    abstractC0154f.m = g0Var;
                    abstractC0154f.f5180q = 1;
                    abstractC0154f.p(z5, z3);
                    boolean z6 = z3;
                    abstractC0154f.y(c0136nArr, c0Var, j2, j3, c2);
                    abstractC0154f.f5186w = false;
                    abstractC0154f.f5184u = j2;
                    abstractC0154f.f5185v = j2;
                    abstractC0154f.q(j2, z5);
                    abstractC0154f.b(11, new E(this));
                    g gVar = this.f5044x;
                    gVar.getClass();
                    N nI = abstractC0154f.i();
                    if (nI != null && nI != (n2 = (N) gVar.f2812o)) {
                        if (n2 != null) {
                            throw new C0161m(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
                        }
                        gVar.f2812o = nI;
                        gVar.f2811n = abstractC0154f;
                        ((y) nI).c(((i0) gVar.f2810l).f5239n);
                    }
                    if (z4 && z6) {
                        k.g(abstractC0154f.f5180q == 1);
                        abstractC0154f.f5180q = 2;
                        abstractC0154f.t();
                    }
                }
            } else {
                q2 = q3;
            }
            i3++;
            q3 = q2;
        }
        o2.f5063h = true;
    }

    public final void e0() {
        O o2 = this.f5003B.f5088i;
        if (o2 == null) {
            return;
        }
        x xVar = o2.f5069o;
        int i2 = 0;
        while (true) {
            AbstractC0154f[] abstractC0154fArr = this.f5031j;
            if (i2 >= abstractC0154fArr.length) {
                return;
            }
            if (xVar.b(i2)) {
                AbstractC0154f abstractC0154f = abstractC0154fArr[i2];
                int i3 = abstractC0154f.f5180q;
                if (i3 == 1) {
                    k.g(i3 == 1);
                    abstractC0154f.f5180q = 2;
                    abstractC0154f.t();
                }
            }
            i2++;
        }
    }

    public final long f(O o2, Object obj, long j2) {
        M m = this.f5042v;
        int i2 = o2.g(obj, m).f3970c;
        N n2 = this.f5041u;
        o2.n(i2, n2);
        if (n2.f3982f != -9223372036854775807L && n2.a() && n2.f3985i) {
            return w.J(w.x(n2.f3983g) - n2.f3982f) - (j2 + m.f3972e);
        }
        return -9223372036854775807L;
    }

    public final void f0(boolean z2, boolean z3) {
        F(z2 || !this.f5021T, false, true, false);
        this.f5012K.c(z3 ? 1 : 0);
        C0159k c0159k = this.f5036p;
        if (c0159k.f5249h.remove(this.f5007F) != null) {
            c0159k.d();
        }
        b0(1);
    }

    public final Pair g(O o2) {
        long j2 = 0;
        if (o2.p()) {
            return Pair.create(b0.f5133u, 0L);
        }
        int iA = o2.a(this.f5020S);
        Pair pairI = o2.i(this.f5041u, this.f5042v, iA, -9223372036854775807L);
        C cN = this.f5003B.n(o2, pairI.first, 0L);
        long jLongValue = ((Long) pairI.second).longValue();
        if (cN.b()) {
            Object obj = cN.f1180a;
            M m = this.f5042v;
            o2.g(obj, m);
            if (cN.f1182c == m.e(cN.f1181b)) {
                m.f3974g.getClass();
            }
        } else {
            j2 = jLongValue;
        }
        return Pair.create(cN, Long.valueOf(j2));
    }

    public final void g0() {
        int i2;
        g gVar = this.f5044x;
        gVar.f2809k = false;
        i0 i0Var = (i0) gVar.f2810l;
        if (i0Var.f5237k) {
            i0Var.b(i0Var.e());
            i0Var.f5237k = false;
        }
        for (AbstractC0154f abstractC0154f : this.f5031j) {
            if (q(abstractC0154f) && (i2 = abstractC0154f.f5180q) == 2) {
                k.g(i2 == 2);
                abstractC0154f.f5180q = 1;
                abstractC0154f.u();
            }
        }
    }

    public final long h(long j2) {
        O o2 = this.f5003B.f5090k;
        if (o2 == null) {
            return 0L;
        }
        return Math.max(0L, j2 - (this.f5025Y - o2.f5070p));
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [L.e0, java.lang.Object] */
    public final void h0() {
        O o2 = this.f5003B.f5090k;
        boolean z2 = this.f5018Q || (o2 != null && o2.f5056a.d());
        b0 b0Var = this.f5011J;
        if (z2 != b0Var.f5140g) {
            this.f5011J = new b0(b0Var.f5134a, b0Var.f5135b, b0Var.f5136c, b0Var.f5137d, b0Var.f5138e, b0Var.f5139f, z2, b0Var.f5141h, b0Var.f5142i, b0Var.f5143j, b0Var.f5144k, b0Var.f5145l, b0Var.m, b0Var.f5146n, b0Var.f5147o, b0Var.f5149q, b0Var.f5150r, b0Var.f5151s, b0Var.f5152t, b0Var.f5148p);
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws Throwable {
        boolean z2;
        boolean z3;
        O o2;
        int i2;
        O o3;
        int i3;
        int i4 = 1000;
        try {
            switch (message.what) {
                case 1:
                    boolean z4 = message.arg1 != 0;
                    int i5 = message.arg2;
                    V(z4, i5 >> 4, true, i5 & 15);
                    break;
                case 2:
                    d();
                    break;
                case 3:
                    N((I) message.obj);
                    break;
                case 4:
                    W((F) message.obj);
                    break;
                case 5:
                    this.f5010I = (h0) message.obj;
                    break;
                case 6:
                    f0(false, true);
                    break;
                case 7:
                    B();
                    return true;
                case 8:
                    m((A) message.obj);
                    break;
                case 9:
                    i((A) message.obj);
                    break;
                case 10:
                    E();
                    break;
                case 11:
                    Y(message.arg1);
                    break;
                case 12:
                    Z(message.arg1 != 0);
                    break;
                case 13:
                    S(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    e0 e0Var = (e0) message.obj;
                    e0Var.getClass();
                    P(e0Var);
                    break;
                case 15:
                    Q((e0) message.obj);
                    break;
                case 16:
                    F f2 = (F) message.obj;
                    n(f2, f2.f3952a, true, false);
                    break;
                case 17:
                    T((F) message.obj);
                    break;
                case 18:
                    b((F) message.obj, message.arg1);
                    break;
                case 19:
                    z.m(message.obj);
                    z();
                    throw null;
                case 20:
                    D(message.arg1, message.arg2, (f0) message.obj);
                    break;
                case 21:
                    a0((f0) message.obj);
                    break;
                case 22:
                    y();
                    break;
                case 23:
                    U(message.arg1 != 0);
                    break;
                case 24:
                default:
                    return false;
                case 25:
                    E();
                    M(true);
                    break;
                case 26:
                    E();
                    M(true);
                    break;
                case 27:
                    j0(message.arg1, message.arg2, (List) message.obj);
                    break;
                case 28:
                    X((C0163o) message.obj);
                    break;
                case 29:
                    A();
                    break;
            }
        } catch (A.d e2) {
            j(e2, e2.f2j);
        } catch (C0046b e3) {
            j(e3, 1002);
        } catch (D e4) {
            boolean z5 = e4.f3947j;
            int i6 = e4.f3948k;
            if (i6 == 1) {
                i3 = z5 ? 3001 : 3003;
            } else {
                if (i6 == 4) {
                    i3 = z5 ? 3002 : 3004;
                }
                j(e4, i4);
            }
            i4 = i3;
            j(e4, i4);
        } catch (i e5) {
            j(e5, e5.f4799j);
        } catch (IOException e6) {
            j(e6, 2000);
        } catch (RuntimeException e7) {
            C0161m c0161m = new C0161m(2, e7, ((e7 instanceof IllegalStateException) || (e7 instanceof IllegalArgumentException)) ? 1004 : 1000);
            k.l("ExoPlayerImplInternal", "Playback error", c0161m);
            f0(true, false);
            this.f5011J = this.f5011J.e(c0161m);
        } catch (C0161m e8) {
            e = e8;
            int i7 = e.f5253l;
            Q q2 = this.f5003B;
            if (i7 == 1 && (o3 = q2.f5089j) != null) {
                e = new C0161m(e.getMessage(), e.getCause(), e.f3949j, e.f5253l, e.m, e.f5254n, e.f5255o, e.f5256p, o3.f5062g.f5071a, e.f3950k, e.f5258r);
            }
            if (e.f5258r && (this.f5028c0 == null || (i2 = e.f3949j) == 5004 || i2 == 5003)) {
                k.x("ExoPlayerImplInternal", "Recoverable renderer error", e);
                C0161m c0161m2 = this.f5028c0;
                if (c0161m2 != null) {
                    c0161m2.addSuppressed(e);
                    e = this.f5028c0;
                } else {
                    this.f5028c0 = e;
                }
                s sVar = this.f5038r;
                p044r.r rVarA = sVar.a(25, e);
                Handler handler = sVar.f4537a;
                Message message2 = rVarA.f4535a;
                message2.getClass();
                handler.sendMessageAtFrontOfQueue(message2);
                rVarA.a();
                z2 = true;
            } else {
                C0161m c0161m3 = this.f5028c0;
                if (c0161m3 != null) {
                    c0161m3.addSuppressed(e);
                    e = this.f5028c0;
                }
                k.l("ExoPlayerImplInternal", "Playback error", e);
                z2 = true;
                if (e.f5253l == 1) {
                    if (q2.f5088i != q2.f5089j) {
                        while (true) {
                            o2 = q2.f5088i;
                            if (o2 == q2.f5089j) {
                                break;
                            }
                            q2.a();
                        }
                        o2.getClass();
                        v();
                        P p2 = o2.f5062g;
                        C c2 = p2.f5071a;
                        long j2 = p2.f5072b;
                        this.f5011J = o(c2, j2, p2.f5073c, j2, true, 0);
                    }
                    z3 = false;
                    z2 = true;
                } else {
                    z3 = false;
                }
                f0(z2, z3);
                this.f5011J = this.f5011J.e(e);
            }
        }
        z2 = true;
        v();
        return z2;
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [L.e0, java.lang.Object] */
    public final void i(A a2) {
        Q q2 = this.f5003B;
        O o2 = q2.f5090k;
        if (o2 == null || o2.f5056a != a2) {
            O o3 = q2.f5091l;
            if (o3 == null || o3.f5056a != a2) {
                return;
            }
            u();
            return;
        }
        long j2 = this.f5025Y;
        if (o2 != null) {
            k.g(o2.m == null);
            if (o2.f5060e) {
                o2.f5056a.v(j2 - o2.f5070p);
            }
        }
        t();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void i0(x xVar) {
        O o2 = this.f5003B.f5090k;
        o2.getClass();
        h(o2.d());
        if (d0(this.f5011J.f5134a, o2.f5062g.f5071a)) {
            long j2 = this.f5005D.f5230h;
        }
        O o3 = this.f5011J.f5134a;
        float f2 = this.f5044x.d().f3952a;
        boolean z2 = this.f5011J.f5145l;
        t[] tVarArr = xVar.f1779c;
        C0159k c0159k = this.f5036p;
        C0158j c0158j = (C0158j) c0159k.f5249h.get(this.f5007F);
        c0158j.getClass();
        int iMax = c0159k.f5247f;
        if (iMax == -1) {
            int length = tVarArr.length;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                int i4 = 13107200;
                if (i2 < length) {
                    t tVar = tVarArr[i2];
                    if (tVar != null) {
                        switch (tVar.l().f3995c) {
                            case -2:
                                i4 = 0;
                                i3 += i4;
                                break;
                            case -1:
                            case 1:
                                i3 += i4;
                                break;
                            case 0:
                                i4 = 144310272;
                                i3 += i4;
                                break;
                            case 2:
                                i4 = 131072000;
                                i3 += i4;
                                break;
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                i4 = 131072;
                                i3 += i4;
                                break;
                            default:
                                throw new IllegalArgumentException();
                        }
                    }
                    i2++;
                } else {
                    iMax = Math.max(13107200, i3);
                }
            }
        }
        c0158j.f5241b = iMax;
        c0159k.d();
    }

    public final void j(IOException iOException, int i2) {
        C0161m c0161m = new C0161m(0, iOException, i2);
        O o2 = this.f5003B.f5088i;
        if (o2 != null) {
            C c2 = o2.f5062g.f5071a;
            c0161m = new C0161m(c0161m.getMessage(), c0161m.getCause(), c0161m.f3949j, c0161m.f5253l, c0161m.m, c0161m.f5254n, c0161m.f5255o, c0161m.f5256p, c2, c0161m.f3950k, c0161m.f5258r);
        }
        k.l("ExoPlayerImplInternal", "Playback error", c0161m);
        f0(false, false);
        this.f5011J = this.f5011J.e(c0161m);
    }

    public final void j0(int i2, int i3, List list) throws Throwable {
        this.f5012K.c(1);
        a0 a0Var = this.f5004C;
        a0Var.getClass();
        ArrayList arrayList = a0Var.f5122b;
        k.c(i2 >= 0 && i2 <= i3 && i3 <= arrayList.size());
        k.c(list.size() == i3 - i2);
        for (int i4 = i2; i4 < i3; i4++) {
            ((Z) arrayList.get(i4)).f5113a.v((C0144w) list.get(i4 - i2));
        }
        l(a0Var.b(), false);
    }

    public final void k(boolean z2) {
        O o2 = this.f5003B.f5090k;
        C c2 = o2 == null ? this.f5011J.f5135b : o2.f5062g.f5071a;
        boolean zEquals = this.f5011J.f5144k.equals(c2);
        if (!zEquals) {
            this.f5011J = this.f5011J.b(c2);
        }
        b0 b0Var = this.f5011J;
        b0Var.f5149q = o2 == null ? b0Var.f5151s : o2.d();
        b0 b0Var2 = this.f5011J;
        b0Var2.f5150r = h(b0Var2.f5149q);
        if ((!zEquals || z2) && o2 != null && o2.f5060e) {
            i0(o2.f5069o);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00cc  */
    /* JADX WARN: Type inference failed for: r2v21, types: [L.A, java.lang.Object] */
    public final void k0() {
        F fD;
        long j2;
        float f2;
        O o2 = this.f5003B.f5088i;
        if (o2 == null) {
            return;
        }
        long jH = o2.f5060e ? o2.f5056a.h() : -9223372036854775807L;
        if (jH != -9223372036854775807L) {
            if (!o2.g()) {
                this.f5003B.l(o2);
                k(false);
                t();
            }
            H(jH);
            if (jH != this.f5011J.f5151s) {
                b0 b0Var = this.f5011J;
                this.f5011J = o(b0Var.f5135b, jH, b0Var.f5136c, jH, true, 5);
            }
        } else {
            g gVar = this.f5044x;
            boolean z2 = o2 != this.f5003B.f5089j;
            i0 i0Var = (i0) gVar.f2810l;
            AbstractC0154f abstractC0154f = (AbstractC0154f) gVar.f2811n;
            if (abstractC0154f == null || abstractC0154f.l() || ((z2 && ((AbstractC0154f) gVar.f2811n).f5180q != 2) || (!((AbstractC0154f) gVar.f2811n).n() && (z2 || ((AbstractC0154f) gVar.f2811n).k())))) {
                gVar.f2808j = true;
                if (gVar.f2809k) {
                    i0Var.f();
                }
            } else {
                N n2 = (N) gVar.f2812o;
                n2.getClass();
                long jE = n2.e();
                if (!gVar.f2808j) {
                    i0Var.b(jE);
                    fD = n2.d();
                    if (!fD.equals(i0Var.f5239n)) {
                        i0Var.c(fD);
                        ((J) gVar.m).f5038r.a(16, fD).b();
                    }
                } else if (jE >= i0Var.e()) {
                    gVar.f2808j = false;
                    if (gVar.f2809k) {
                        i0Var.f();
                    }
                    i0Var.b(jE);
                    fD = n2.d();
                    if (!fD.equals(i0Var.f5239n)) {
                        i0Var.c(fD);
                        ((J) gVar.m).f5038r.a(16, fD).b();
                    }
                } else if (i0Var.f5237k) {
                    i0Var.b(i0Var.e());
                    i0Var.f5237k = false;
                }
            }
            long jE2 = gVar.e();
            this.f5025Y = jE2;
            long j3 = jE2 - o2.f5070p;
            long j4 = this.f5011J.f5151s;
            if (!this.f5045y.isEmpty() && !this.f5011J.f5135b.b()) {
                if (this.f5027b0) {
                    this.f5027b0 = false;
                }
                b0 b0Var2 = this.f5011J;
                b0Var2.f5134a.b(b0Var2.f5135b.f1180a);
                int iMin = Math.min(this.a0, this.f5045y.size());
                if (iMin > 0 && this.f5045y.get(iMin - 1) != null) {
                    throw new ClassCastException();
                }
                if (iMin < this.f5045y.size() && this.f5045y.get(iMin) != null) {
                    throw new ClassCastException();
                }
                this.a0 = iMin;
            }
            if (this.f5044x.a()) {
                boolean z3 = !this.f5012K.f4989c;
                b0 b0Var3 = this.f5011J;
                this.f5011J = o(b0Var3.f5135b, j3, b0Var3.f5136c, j3, z3, 6);
            } else {
                b0 b0Var4 = this.f5011J;
                b0Var4.f5151s = j3;
                b0Var4.f5152t = SystemClock.elapsedRealtime();
            }
        }
        this.f5011J.f5149q = this.f5003B.f5090k.d();
        b0 b0Var5 = this.f5011J;
        b0Var5.f5150r = h(b0Var5.f5149q);
        b0 b0Var6 = this.f5011J;
        if (b0Var6.f5145l && b0Var6.f5138e == 3 && d0(b0Var6.f5134a, b0Var6.f5135b)) {
            b0 b0Var7 = this.f5011J;
            float f3 = 1.0f;
            if (b0Var7.f5147o.f3952a == 1.0f) {
                C0157i c0157i = this.f5005D;
                long jF = f(b0Var7.f5134a, b0Var7.f5135b.f1180a, b0Var7.f5151s);
                long j5 = this.f5011J.f5150r;
                if (c0157i.f5225c != -9223372036854775807L) {
                    long j6 = jF - j5;
                    long j7 = c0157i.m;
                    if (j7 == -9223372036854775807L) {
                        c0157i.m = j6;
                        c0157i.f5235n = 0L;
                    } else {
                        long jMax = Math.max(j6, (long) ((j6 * 9.999871E-4f) + (j7 * 0.999f)));
                        c0157i.m = jMax;
                        c0157i.f5235n = (long) ((9.999871E-4f * Math.abs(j6 - jMax)) + (c0157i.f5235n * 0.999f));
                    }
                    if (c0157i.f5234l != -9223372036854775807L) {
                        j2 = 1000;
                        if (SystemClock.elapsedRealtime() - c0157i.f5234l < 1000) {
                            f3 = c0157i.f5233k;
                        }
                    } else {
                        j2 = 1000;
                    }
                    c0157i.f5234l = SystemClock.elapsedRealtime();
                    long j8 = (c0157i.f5235n * 3) + c0157i.m;
                    if (c0157i.f5230h > j8) {
                        float fJ = w.J(j2);
                        f2 = 1.0E-7f;
                        long[] jArr = {j8, c0157i.f5227e, c0157i.f5230h - (((long) ((c0157i.f5233k - 1.0f) * fJ)) + ((long) ((c0157i.f5231i - 1.0f) * fJ)))};
                        long j9 = jArr[0];
                        for (int i2 = 1; i2 < 3; i2++) {
                            long j10 = jArr[i2];
                            if (j10 > j9) {
                                j9 = j10;
                            }
                        }
                        c0157i.f5230h = j9;
                    } else {
                        f2 = 1.0E-7f;
                        long j11 = w.j(jF - ((long) (Math.max(0.0f, c0157i.f5233k - 1.0f) / 1.0E-7f)), c0157i.f5230h, j8);
                        c0157i.f5230h = j11;
                        long j12 = c0157i.f5229g;
                        if (j12 != -9223372036854775807L && j11 > j12) {
                            c0157i.f5230h = j12;
                        }
                    }
                    long j13 = jF - c0157i.f5230h;
                    if (Math.abs(j13) < c0157i.f5223a) {
                        c0157i.f5233k = 1.0f;
                    } else {
                        c0157i.f5233k = w.h((f2 * j13) + 1.0f, c0157i.f5232j, c0157i.f5231i);
                    }
                    f3 = c0157i.f5233k;
                }
                if (this.f5044x.d().f3952a != f3) {
                    F f4 = new F(f3, this.f5011J.f5147o.f3953b);
                    this.f5038r.d(16);
                    this.f5044x.c(f4);
                    n(this.f5011J.f5147o, this.f5044x.d().f3952a, false, false);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:199:0x0370  */
    /* JADX WARN: Code duplicated, block: B:200:0x0372  */
    /* JADX WARN: Code duplicated, block: B:207:0x0388  */
    /* JADX WARN: Code duplicated, block: B:209:0x0392 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:215:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:218:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:220:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:224:0x03db  */
    /* JADX WARN: Code duplicated, block: B:229:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:230:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:237:0x040a  */
    /* JADX WARN: Code duplicated, block: B:239:0x0414 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:245:0x0429  */
    /* JADX WARN: Code duplicated, block: B:248:0x0435  */
    /* JADX WARN: Code duplicated, block: B:250:0x043d  */
    /* JADX WARN: Code duplicated, block: B:254:0x045e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v39 */
    /* JADX WARN: Type inference failed for: r15v40 */
    /* JADX WARN: Type inference failed for: r38v0, types: [v.J] */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v43, types: [int] */
    /* JADX WARN: Type inference failed for: r4v58 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r9v15, types: [boolean] */
    public final void l(O o2, boolean z2) throws Throwable {
        N n2;
        Object obj;
        int iA;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i3;
        M m;
        O o3;
        long j2;
        long j3;
        H h2;
        int i4;
        long jLongValue;
        boolean z7;
        int i5;
        boolean z8;
        boolean z9;
        long j4;
        int iA2;
        boolean z10;
        O o4;
        boolean z11;
        O o5;
        C c2;
        int i6;
        ?? r15;
        long j5;
        C c3;
        Object obj2;
        ?? r7;
        int i7;
        boolean z12;
        O o6;
        char c4;
        char c5;
        char c6;
        long j6;
        AbstractC0154f[] abstractC0154fArr;
        Q q2;
        boolean z13;
        long j7;
        C c7;
        Object obj3;
        boolean z14;
        int i8;
        b0 b0Var = this.f5011J;
        I i9 = this.f5024X;
        Q q3 = this.f5003B;
        int i10 = this.f5019R;
        boolean z15 = this.f5020S;
        N n3 = this.f5041u;
        M m2 = this.f5042v;
        if (o2.p()) {
            z11 = false;
            o3 = o2;
            h2 = new H(b0.f5133u, 0L, -9223372036854775807L, false, true, false);
        } else {
            C c8 = b0Var.f5135b;
            Object obj4 = c8.f1180a;
            O o7 = b0Var.f5134a;
            boolean z16 = o7.p() || o7.g(c8.f1180a, m2).f3973f;
            long jLongValue2 = (b0Var.f5135b.b() || z16) ? b0Var.f5136c : b0Var.f5151s;
            if (i9 != null) {
                Pair pairJ = J(o2, i9, true, i10, z15, n3, m2);
                if (pairJ == null) {
                    iA2 = o2.a(z15);
                    j4 = jLongValue2;
                    obj = obj4;
                    z9 = false;
                    z10 = true;
                    z8 = false;
                } else {
                    if (i9.f5000c == -9223372036854775807L) {
                        jLongValue = jLongValue2;
                        obj = obj4;
                        z7 = false;
                        i5 = o2.g(pairJ.first, m2).f3970c;
                    } else {
                        obj = pairJ.first;
                        jLongValue = ((Long) pairJ.second).longValue();
                        z7 = true;
                        i5 = -1;
                    }
                    z8 = z7;
                    z9 = b0Var.f5138e == 4;
                    j4 = jLongValue;
                    iA2 = i5;
                    z10 = false;
                }
                z3 = z9;
                z4 = z10;
                z5 = z8;
                iA = iA2;
                jLongValue2 = j4;
                n2 = n3;
                z16 = z16;
                i2 = -1;
            } else {
                if (b0Var.f5134a.p()) {
                    iA = o2.a(z15);
                    n2 = n3;
                    obj = obj4;
                } else if (o2.b(obj4) == -1) {
                    obj = obj4;
                    int iK = K(n3, m2, i10, z15, obj, b0Var.f5134a, o2);
                    n2 = n3;
                    m2 = m2;
                    if (iK == -1) {
                        iK = o2.a(z15);
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    iA = iK;
                    z4 = z6;
                    jLongValue2 = jLongValue2;
                    z16 = z16;
                    i2 = -1;
                    z3 = false;
                    z5 = false;
                } else {
                    n2 = n3;
                    obj = obj4;
                    if (jLongValue2 == -9223372036854775807L) {
                        iA = o2.g(obj, m2).f3970c;
                    } else if (z16) {
                        b0Var.f5134a.g(c8.f1180a, m2);
                        z16 = z16;
                        if (b0Var.f5134a.m(m2.f3970c, n2, 0L).f3989n == b0Var.f5134a.b(c8.f1180a)) {
                            Pair pairI = o2.i(n2, m2, o2.g(obj, m2).f3970c, m2.f3972e + jLongValue2);
                            obj = pairI.first;
                            jLongValue2 = ((Long) pairI.second).longValue();
                        } else {
                            jLongValue2 = jLongValue2;
                        }
                        iA = -1;
                        i2 = -1;
                        z3 = false;
                        z4 = false;
                        z5 = true;
                    } else {
                        z16 = z16;
                        jLongValue2 = jLongValue2;
                        iA = -1;
                        i2 = -1;
                        z3 = false;
                        z4 = false;
                        z5 = false;
                    }
                }
                i2 = -1;
                z3 = false;
                z4 = false;
                z5 = false;
            }
            if (iA != i2) {
                int i11 = iA;
                M m3 = m2;
                i3 = i2;
                o3 = o2;
                Pair pairI2 = o3.i(n2, m3, i11, -9223372036854775807L);
                m = m3;
                obj = pairI2.first;
                jLongValue2 = ((Long) pairI2.second).longValue();
                j2 = -9223372036854775807L;
            } else {
                M m4 = m2;
                i3 = i2;
                m = m4;
                o3 = o2;
                j2 = jLongValue2;
            }
            C cN = q3.n(o3, obj, jLongValue2);
            int i12 = cN.f1184e;
            boolean z17 = c8.f1180a.equals(obj) && !c8.b() && !cN.b() && (i12 == i3 || ((i4 = c8.f1184e) != i3 && i12 >= i4));
            M mG = o3.g(obj, m);
            if (!z16 && jLongValue2 == j2) {
                Object obj5 = c8.f1180a;
                int i13 = c8.f1181b;
                if (obj5.equals(cN.f1180a)) {
                    if (c8.b()) {
                        mG.g(i13);
                    }
                    if (cN.b()) {
                        mG.g(cN.f1181b);
                    }
                }
            }
            if (z17) {
                cN = c8;
            }
            if (!cN.b()) {
                j3 = jLongValue2;
            } else if (cN.equals(c8)) {
                jLongValue2 = b0Var.f5151s;
                j3 = jLongValue2;
            } else {
                o3.g(cN.f1180a, m);
                if (cN.f1182c == m.e(cN.f1181b)) {
                    m.f3974g.getClass();
                }
                j3 = 0;
            }
            h2 = new H(cN, j3, j2, z3, z4, z5);
        }
        C c9 = h2.f4992a;
        long j8 = h2.f4994c;
        boolean z18 = h2.f4995d;
        long jO = h2.f4993b;
        boolean z19 = (this.f5011J.f5135b.equals(c9) && jO == this.f5011J.f5151s) ? false : true;
        try {
            if (h2.f4996e) {
                try {
                    z12 = true;
                    if (this.f5011J.f5138e != 1) {
                        c4 = 4;
                        try {
                            b0(4);
                        } catch (Throwable th) {
                            th = th;
                            z11 = true;
                            o4 = null;
                            o5 = o3;
                            c2 = c9;
                            i6 = 2;
                            r15 = o4;
                        }
                    } else {
                        c4 = 4;
                    }
                    o6 = null;
                    try {
                        F(false, false, false, true);
                        c5 = c4;
                    } catch (Throwable th2) {
                        th = th2;
                        z11 = z12;
                        o4 = o6;
                        o5 = o3;
                        c2 = c9;
                        i6 = 2;
                        r15 = o4;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    z12 = true;
                    o6 = null;
                    z11 = z12;
                    o4 = o6;
                    o5 = o3;
                    c2 = c9;
                    i6 = 2;
                    r15 = o4;
                    b0 b0Var2 = this.f5011J;
                    O o8 = b0Var2.f5134a;
                    C c10 = b0Var2.f5135b;
                    if (h2.f4997f) {
                        j5 = jO;
                    } else {
                        j5 = -9223372036854775807L;
                    }
                    c3 = c2;
                    l0(o5, c3, o8, c10, j5, false);
                    if (z19) {
                        b0 b0Var3 = this.f5011J;
                        obj2 = b0Var3.f5135b.f1180a;
                        O o9 = b0Var3.f5134a;
                        if (z19) {
                            r7 = r15;
                        } else {
                            r7 = r15;
                        }
                        long j9 = this.f5011J.f5137d;
                        if (o5.b(obj2) == -1) {
                            i7 = 4;
                        } else {
                            i7 = 3;
                        }
                        this.f5011J = o(c3, jO, j8, j9, r7, i7);
                    } else {
                        b0 b0Var4 = this.f5011J;
                        obj2 = b0Var4.f5135b.f1180a;
                        O o10 = b0Var4.f5134a;
                        if (z19) {
                            r7 = r15;
                        } else {
                            r7 = r15;
                        }
                        long j10 = this.f5011J.f5137d;
                        if (o5.b(obj2) == -1) {
                            i7 = 4;
                        } else {
                            i7 = 3;
                        }
                        this.f5011J = o(c3, jO, j8, j10, r7, i7);
                    }
                    G();
                    I(o5, this.f5011J.f5134a);
                    this.f5011J = this.f5011J.h(o5);
                    if (!o5.p()) {
                        this.f5024X = null;
                    }
                    k(r15);
                    this.f5038r.e(i6);
                    throw th;
                }
            } else {
                z12 = true;
                o6 = null;
                c5 = 4;
            }
            AbstractC0154f[] abstractC0154fArr2 = this.f5031j;
            int length = abstractC0154fArr2.length;
            for (?? r4 = o6; r4 < length; r4++) {
                AbstractC0154f abstractC0154f = abstractC0154fArr2[r4];
                O o11 = abstractC0154f.f5188y;
                int i14 = w.f4543a;
                if (!Objects.equals(o11, o3)) {
                    abstractC0154f.f5188y = o3;
                }
                o6 = null;
            }
            try {
                if (z19) {
                    o6 = o3;
                    z13 = false;
                    z13 = false;
                    c6 = 0;
                    c5 = 0;
                    z11 = true;
                    if (o6.p()) {
                        c2 = c9;
                    } else {
                        for (O o12 = this.f5003B.f5088i; o12 != null; o12 = o12.m) {
                            if (o12.f5062g.f5071a.equals(c9)) {
                                o12.f5062g = this.f5003B.g(o6, o12.f5062g);
                                o12.k();
                            }
                        }
                        try {
                            Q q4 = this.f5003B;
                            c2 = c9;
                            try {
                                jO = O(c2, jO, q4.f5088i != q4.f5089j, z18);
                            } catch (Throwable th4) {
                                th = th4;
                                jO = jO;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            c2 = c9;
                            c6 = c5;
                        }
                    }
                    b0 b0Var5 = this.f5011J;
                    O o13 = b0Var5.f5134a;
                    C c11 = b0Var5.f5135b;
                    if (h2.f4997f) {
                        j7 = jO;
                    } else {
                        j7 = -9223372036854775807L;
                    }
                    c7 = c2;
                    l0(o2, c7, o13, c11, j7, false);
                    if (z19) {
                        b0 b0Var6 = this.f5011J;
                        obj3 = b0Var6.f5135b.f1180a;
                        O o14 = b0Var6.f5134a;
                        if (z19) {
                            z14 = z13;
                        } else {
                            z14 = z13;
                        }
                        long j11 = this.f5011J.f5137d;
                        if (o2.b(obj3) == -1) {
                            i8 = 4;
                        } else {
                            i8 = 3;
                        }
                        this.f5011J = o(c7, jO, j8, j11, z14, i8);
                    } else {
                        b0 b0Var7 = this.f5011J;
                        obj3 = b0Var7.f5135b.f1180a;
                        O o15 = b0Var7.f5134a;
                        if (z19) {
                            z14 = z13;
                        } else {
                            z14 = z13;
                        }
                        long j12 = this.f5011J.f5137d;
                        if (o2.b(obj3) == -1) {
                            i8 = 4;
                        } else {
                            i8 = 3;
                        }
                        this.f5011J = o(c7, jO, j8, j12, z14, i8);
                    }
                    G();
                    I(r2, this.f5011J.f5134a);
                    this.f5011J = this.f5011J.h(r2);
                    if (!o2.p()) {
                        this.f5024X = null;
                    }
                    k(z13);
                    this.f5038r.e(2);
                    return;
                }
                try {
                    Q q5 = this.f5003B;
                    long j13 = this.f5025Y;
                    try {
                        AbstractC0154f[] abstractC0154fArr3 = this.f5031j;
                        O o16 = q5.f5089j;
                        if (o16 != null) {
                            j6 = o16.f5070p;
                            if (o16.f5060e) {
                                long jMax = j6;
                                int i15 = 0;
                                while (true) {
                                    if (i15 >= abstractC0154fArr3.length) {
                                        j6 = jMax;
                                        j13 = j13;
                                        break;
                                    }
                                    if (q(abstractC0154fArr3[i15])) {
                                        AbstractC0154f abstractC0154f2 = abstractC0154fArr3[i15];
                                        abstractC0154fArr = abstractC0154fArr3;
                                        if (abstractC0154f2.f5181r == o16.f5058c[i15]) {
                                            q2 = q5;
                                            long j14 = abstractC0154f2.f5185v;
                                            if (j14 == Long.MIN_VALUE) {
                                                q5 = q2;
                                                j13 = j13;
                                                j6 = Long.MIN_VALUE;
                                                break;
                                            }
                                            jMax = Math.max(j14, jMax);
                                            c2 = c9;
                                            c6 = c5;
                                            j8 = j8;
                                            i6 = 2;
                                            o5 = o6;
                                            r15 = c6;
                                        }
                                        i15++;
                                        q5 = q2;
                                        o16 = o16;
                                        abstractC0154fArr3 = abstractC0154fArr;
                                    } else {
                                        abstractC0154fArr = abstractC0154fArr3;
                                    }
                                    q2 = q5;
                                    i15++;
                                    q5 = q2;
                                    o16 = o16;
                                    abstractC0154fArr3 = abstractC0154fArr;
                                }
                            }
                        } else {
                            j6 = 0;
                        }
                        c5 = 0;
                        z13 = false;
                        z13 = false;
                        z11 = true;
                        try {
                            if (!q5.q(o2, j13, j6)) {
                                M(false);
                            }
                            c2 = c9;
                            b0 b0Var8 = this.f5011J;
                            O o17 = b0Var8.f5134a;
                            C c12 = b0Var8.f5135b;
                            if (h2.f4997f) {
                                j7 = jO;
                            } else {
                                j7 = -9223372036854775807L;
                            }
                            c7 = c2;
                            l0(o2, c7, o17, c12, j7, false);
                            if (z19 || j8 != this.f5011J.f5136c) {
                                b0 b0Var9 = this.f5011J;
                                obj3 = b0Var9.f5135b.f1180a;
                                O o18 = b0Var9.f5134a;
                                if (z19 || !z2 || o18.p() || o18.g(obj3, this.f5042v).f3973f) {
                                    z14 = z13;
                                } else {
                                    z14 = z11;
                                }
                                long j15 = this.f5011J.f5137d;
                                if (o2.b(obj3) == -1) {
                                    i8 = 4;
                                } else {
                                    i8 = 3;
                                }
                                this.f5011J = o(c7, jO, j8, j15, z14, i8);
                            }
                            G();
                            I(r2, this.f5011J.f5134a);
                            this.f5011J = this.f5011J.h(r2);
                            if (!o2.p()) {
                                this.f5024X = null;
                            }
                            k(z13);
                            this.f5038r.e(2);
                            return;
                        } catch (Throwable th6) {
                            th = th6;
                            o6 = o2;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        o6 = o2;
                        c5 = 0;
                        z11 = true;
                    }
                } catch (Throwable th8) {
                    th = th8;
                }
            } catch (Throwable th9) {
                th = th9;
            }
        } catch (Throwable th10) {
            th = th10;
            o4 = null;
            z11 = true;
        }
        b0 b0Var10 = this.f5011J;
        O o19 = b0Var10.f5134a;
        C c13 = b0Var10.f5135b;
        if (h2.f4997f) {
            j5 = jO;
        } else {
            j5 = -9223372036854775807L;
        }
        c3 = c2;
        l0(o5, c3, o19, c13, j5, false);
        if (z19 || j8 != this.f5011J.f5136c) {
            b0 b0Var11 = this.f5011J;
            obj2 = b0Var11.f5135b.f1180a;
            O o110 = b0Var11.f5134a;
            if (z19 || !z2 || o110.p() || o110.g(obj2, this.f5042v).f3973f) {
                r7 = r15;
            } else {
                r7 = z11;
            }
            long j16 = this.f5011J.f5137d;
            if (o5.b(obj2) == -1) {
                i7 = 4;
            } else {
                i7 = 3;
            }
            this.f5011J = o(c3, jO, j8, j16, r7, i7);
        }
        G();
        I(o5, this.f5011J.f5134a);
        this.f5011J = this.f5011J.h(o5);
        if (!o5.p()) {
            this.f5024X = null;
        }
        k(r15);
        this.f5038r.e(i6);
        throw th;
    }

    public final void l0(O o2, C c2, O o3, C c3, long j2, boolean z2) {
        boolean zD0 = d0(o2, c2);
        Object obj = c2.f1180a;
        if (!zD0) {
            F f2 = c2.b() ? F.f3951d : this.f5011J.f5147o;
            g gVar = this.f5044x;
            if (gVar.d().equals(f2)) {
                return;
            }
            this.f5038r.d(16);
            gVar.c(f2);
            n(this.f5011J.f5147o, f2.f3952a, false, false);
            return;
        }
        M m = this.f5042v;
        int i2 = o2.g(obj, m).f3970c;
        N n2 = this.f5041u;
        o2.n(i2, n2);
        C0140s c0140s = n2.f3986j;
        C0157i c0157i = this.f5005D;
        c0157i.getClass();
        c0157i.f5225c = w.J(c0140s.f4160a);
        c0157i.f5228f = w.J(c0140s.f4161b);
        c0157i.f5229g = w.J(c0140s.f4162c);
        float f3 = c0140s.f4163d;
        if (f3 == -3.4028235E38f) {
            f3 = 0.97f;
        }
        c0157i.f5232j = f3;
        float f4 = c0140s.f4164e;
        if (f4 == -3.4028235E38f) {
            f4 = 1.03f;
        }
        c0157i.f5231i = f4;
        if (f3 == 1.0f && f4 == 1.0f) {
            c0157i.f5225c = -9223372036854775807L;
        }
        c0157i.a();
        if (j2 != -9223372036854775807L) {
            c0157i.f5226d = f(o2, obj, j2);
            c0157i.a();
            return;
        }
        if (!Objects.equals(!o3.p() ? o3.m(o3.g(c3.f1180a, m).f3970c, n2, 0L).f3977a : null, n2.f3977a) || z2) {
            c0157i.f5226d = -9223372036854775807L;
            c0157i.a();
        }
    }

    public final void m(A a2) throws C0161m {
        O o2;
        Q q2 = this.f5003B;
        O o3 = q2.f5090k;
        g gVar = this.f5044x;
        if (o3 != null && o3.f5056a == a2) {
            o3.getClass();
            if (!o3.f5060e) {
                float f2 = gVar.d().f3952a;
                b0 b0Var = this.f5011J;
                o3.f(f2, b0Var.f5134a, b0Var.f5145l);
            }
            i0(o3.f5069o);
            if (o3 == q2.f5088i) {
                H(o3.f5062g.f5072b);
                e(new boolean[this.f5031j.length], q2.f5089j.e());
                b0 b0Var2 = this.f5011J;
                C c2 = b0Var2.f5135b;
                long j2 = o3.f5062g.f5072b;
                this.f5011J = o(c2, j2, b0Var2.f5136c, j2, false, 5);
            }
            t();
            return;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= q2.f5094p.size()) {
                o2 = null;
                break;
            }
            o2 = (O) q2.f5094p.get(i2);
            if (o2.f5056a == a2) {
                break;
            } else {
                i2++;
            }
        }
        if (o2 != null) {
            k.g(!o2.f5060e);
            float f3 = gVar.d().f3952a;
            b0 b0Var3 = this.f5011J;
            o2.f(f3, b0Var3.f5134a, b0Var3.f5145l);
            O o4 = q2.f5091l;
            if (o4 == null || o4.f5056a != a2) {
                return;
            }
            u();
        }
    }

    public final void m0(boolean z2, boolean z3) {
        long jElapsedRealtime;
        this.f5016O = z2;
        if (!z2 || z3) {
            jElapsedRealtime = -9223372036854775807L;
        } else {
            this.f5046z.getClass();
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        this.f5017P = jElapsedRealtime;
    }

    public final void n(F f2, float f3, boolean z2, boolean z3) {
        int i2;
        if (z2) {
            if (z3) {
                this.f5012K.c(1);
            }
            this.f5011J = this.f5011J.f(f2);
        }
        float f4 = f2.f3952a;
        O o2 = this.f5003B.f5088i;
        while (true) {
            i2 = 0;
            if (o2 == null) {
                break;
            }
            t[] tVarArr = o2.f5069o.f1779c;
            int length = tVarArr.length;
            while (i2 < length) {
                t tVar = tVarArr[i2];
                if (tVar != null) {
                    tVar.p(f4);
                }
                i2++;
            }
            o2 = o2.m;
        }
        AbstractC0154f[] abstractC0154fArr = this.f5031j;
        int length2 = abstractC0154fArr.length;
        while (i2 < length2) {
            AbstractC0154f abstractC0154f = abstractC0154fArr[i2];
            if (abstractC0154f != null) {
                abstractC0154f.A(f3, f2.f3952a);
            }
            i2++;
        }
    }

    public final synchronized void n0(C0059o c0059o, long j2) {
        this.f5046z.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j2;
        boolean z2 = false;
        while (!((Boolean) c0059o.get()).booleanValue() && j2 > 0) {
            try {
                this.f5046z.getClass();
                wait(j2);
            } catch (InterruptedException unused) {
                z2 = true;
            }
            this.f5046z.getClass();
            j2 = jElapsedRealtime - SystemClock.elapsedRealtime();
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
    }

    public final b0 o(C c2, long j2, long j3, long j4, boolean z2, int i2) {
        Z zF;
        boolean z3;
        this.f5027b0 = (!this.f5027b0 && j2 == this.f5011J.f5151s && c2.equals(this.f5011J.f5135b)) ? false : true;
        G();
        b0 b0Var = this.f5011J;
        k0 k0Var = b0Var.f5141h;
        x xVar = b0Var.f5142i;
        List list = b0Var.f5143j;
        if (this.f5004C.f5131k) {
            O o2 = this.f5003B.f5088i;
            k0Var = o2 == null ? k0.f1403d : o2.f5068n;
            xVar = o2 == null ? this.f5035o : o2.f5069o;
            t[] tVarArr = xVar.f1779c;
            S0.F f2 = new S0.F(4);
            boolean z4 = false;
            for (t tVar : tVarArr) {
                if (tVar != null) {
                    B b2 = tVar.c(0).f4138l;
                    if (b2 == null) {
                        f2.a(new B(new p037o.A[0]));
                    } else {
                        f2.a(b2);
                        z4 = true;
                    }
                }
            }
            if (z4) {
                zF = f2.f();
            } else {
                G g2 = I.f2152k;
                zF = Z.f2178n;
            }
            list = zF;
            if (o2 != null) {
                P p2 = o2.f5062g;
                if (p2.f5073c != j3) {
                    o2.f5062g = p2.a(j3);
                }
            }
            AbstractC0154f[] abstractC0154fArr = this.f5031j;
            O o3 = this.f5003B.f5088i;
            if (o3 != null) {
                x xVar2 = o3.f5069o;
                int i3 = 0;
                boolean z5 = false;
                while (true) {
                    if (i3 >= abstractC0154fArr.length) {
                        z3 = true;
                        break;
                    }
                    if (xVar2.b(i3)) {
                        if (abstractC0154fArr[i3].f5175k != 1) {
                            z3 = false;
                            break;
                        }
                        if (xVar2.f1778b[i3].f5213a != 0) {
                            z5 = true;
                        }
                    }
                    i3++;
                }
                boolean z6 = z5 && z3;
                if (z6 != this.f5023V) {
                    this.f5023V = z6;
                    if (!z6 && this.f5011J.f5148p) {
                        this.f5038r.e(2);
                    }
                }
            }
        } else if (!c2.equals(b0Var.f5135b)) {
            k0Var = k0.f1403d;
            xVar = this.f5035o;
            list = Z.f2178n;
        }
        k0 k0Var2 = k0Var;
        x xVar3 = xVar;
        List list2 = list;
        if (z2) {
            G g3 = this.f5012K;
            if (!g3.f4989c || g3.f4990d == 5) {
                g3.f4988b = true;
                g3.f4989c = true;
                g3.f4990d = i2;
            } else {
                k.c(i2 == 5);
            }
        }
        b0 b0Var2 = this.f5011J;
        return b0Var2.c(c2, j2, j3, j4, h(b0Var2.f5149q), k0Var2, xVar3, list2);
    }

    public final boolean r() {
        O o2 = this.f5003B.f5088i;
        long j2 = o2.f5062g.f5075e;
        if (o2.f5060e) {
            return j2 == -9223372036854775807L || this.f5011J.f5151s < j2 || !c0();
        }
        return false;
    }

    @Override // L.d0
    public final void s(e0 e0Var) {
        this.f5038r.a(9, (A) e0Var).b();
    }

    /* JADX WARN: Type inference failed for: r1v16, types: [L.A, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v23, types: [L.e0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [L.e0, java.lang.Object] */
    public final void t() {
        boolean zC;
        if (p(this.f5003B.f5090k)) {
            O o2 = this.f5003B.f5090k;
            long jH = h(!o2.f5060e ? 0L : o2.f5056a.g());
            O o3 = this.f5003B.f5088i;
            long j2 = d0(this.f5011J.f5134a, o2.f5062g.f5071a) ? this.f5005D.f5230h : -9223372036854775807L;
            j jVar = this.f5007F;
            O o4 = this.f5011J.f5134a;
            float f2 = this.f5044x.d().f3952a;
            boolean z2 = this.f5011J.f5145l;
            K k2 = new K(jVar, jH, f2, this.f5016O, j2);
            zC = this.f5036p.c(k2);
            O o5 = this.f5003B.f5088i;
            if (!zC && o5.f5060e && jH < 500000 && this.f5043w > 0) {
                o5.f5056a.u(this.f5011J.f5151s);
                zC = this.f5036p.c(k2);
            }
        } else {
            zC = false;
        }
        this.f5018Q = zC;
        if (zC) {
            O o6 = this.f5003B.f5090k;
            o6.getClass();
            L l2 = new L();
            l2.f5050a = this.f5025Y - o6.f5070p;
            float f3 = this.f5044x.d().f3952a;
            k.c(f3 > 0.0f || f3 == -3.4028235E38f);
            l2.f5051b = f3;
            long j3 = this.f5017P;
            k.c(j3 >= 0 || j3 == -9223372036854775807L);
            l2.f5052c = j3;
            M m = new M(l2);
            k.g(o6.m == null);
            o6.f5056a.o(m);
        }
        h0();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [L.A, L.e0, java.lang.Object] */
    public final void u() {
        Q q2 = this.f5003B;
        q2.j();
        O o2 = q2.f5091l;
        if (o2 != null) {
            ?? r2 = o2.f5056a;
            if ((!o2.f5059d || o2.f5060e) && !r2.d()) {
                O o3 = this.f5011J.f5134a;
                if (o2.f5060e) {
                    r2.p();
                }
                Iterator it = this.f5036p.f5249h.values().iterator();
                while (it.hasNext()) {
                    if (((C0158j) it.next()).f5240a) {
                        return;
                    }
                }
                if (!o2.f5059d) {
                    long j2 = o2.f5062g.f5072b;
                    o2.f5059d = true;
                    r2.f(this, j2);
                    return;
                }
                L l2 = new L();
                l2.f5050a = this.f5025Y - o2.f5070p;
                float f2 = this.f5044x.d().f3952a;
                k.c(f2 > 0.0f || f2 == -3.4028235E38f);
                l2.f5051b = f2;
                long j3 = this.f5017P;
                k.c(j3 >= 0 || j3 == -9223372036854775807L);
                l2.f5052c = j3;
                M m = new M(l2);
                k.g(o2.m == null);
                r2.o(m);
            }
        }
    }

    public final void v() {
        G g2 = this.f5012K;
        b0 b0Var = this.f5011J;
        boolean z2 = g2.f4988b | (((b0) g2.f4991e) != b0Var);
        g2.f4988b = z2;
        g2.f4991e = b0Var;
        if (z2) {
            D d2 = this.f5002A.f5285j;
            d2.f4965i.c(new p(10, d2, g2));
            this.f5012K = new G(this.f5011J);
        }
    }

    public final void w(int i2) {
        AbstractC0154f abstractC0154f = this.f5031j[i2];
        try {
            c0 c0Var = abstractC0154f.f5181r;
            c0Var.getClass();
            c0Var.a();
        } catch (IOException | RuntimeException e2) {
            int i3 = abstractC0154f.f5175k;
            if (i3 != 3 && i3 != 5) {
                throw e2;
            }
            x xVar = this.f5003B.f5088i.f5069o;
            k.l("ExoPlayerImplInternal", "Disabling track due to error: " + C0136n.c(xVar.f1779c[i2].m()), e2);
            x xVar2 = new x((g0[]) xVar.f1778b.clone(), (t[]) xVar.f1779c.clone(), xVar.f1780d, xVar.f1781e);
            xVar2.f1778b[i2] = null;
            xVar2.f1779c[i2] = null;
            c(i2);
            O o2 = this.f5003B.f5088i;
            o2.a(xVar2, this.f5011J.f5151s, false, new boolean[o2.f5065j.length]);
        }
    }

    public final void x(int i2, boolean z2) {
        boolean[] zArr = this.m;
        if (zArr[i2] != z2) {
            zArr[i2] = z2;
            this.f5009H.c(new e(this, i2, z2));
        }
    }

    public final void y() throws Throwable {
        l(this.f5004C.b(), true);
    }

    public final void z() {
        this.f5012K.c(1);
        throw null;
    }
}
