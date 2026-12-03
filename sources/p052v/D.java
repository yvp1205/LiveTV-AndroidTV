package p052v;

import B.f;
import L.B;
import L.C;
import L.f0;
import L.k0;
import O.t;
import O.w;
import O.x;
import P.h;
import S0.Z;
import T.L;
import Z.d;
import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseBooleanArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;
import p012e1.b;
import p028k1.c;
import p037o.A;
import p037o.AbstractC0145x;
import p037o.C0125c;
import p037o.C0134l;
import p037o.C0136n;
import p037o.C0144w;
import p037o.C0146y;
import p037o.G;
import p037o.H;
import p037o.I;
import p037o.M;
import p037o.N;
import p037o.O;
import p037o.V;
import p037o.Y;
import p037o.z;
import p044r.g;
import p044r.j;
import p044r.k;
import p044r.p;
import p044r.q;
import p044r.r;
import p044r.s;
import w.a;

/* JADX INFO: loaded from: classes.dex */
public final class D extends d implements InterfaceC0164p {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final c f4930A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final long f4931B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f4932C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f4933D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f4934E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f4935F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final h0 f4936G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public f0 f4937H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final C0163o f4938I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public G f4939J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public z f4940K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public C0136n f4941L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Object f4942M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public Surface f4943N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public SurfaceHolder f4944O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f4945P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final int f4946Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public p f4947R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public C0125c f4948S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f4949T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f4950U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final boolean f4951V;
    public boolean W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final int f4952X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f4953Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public Y f4954Z;
    public z a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f4955b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public b0 f4956b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G f4957c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f4958c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final L f4959d = new L();

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f4960d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f4961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final D f4962f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AbstractC0154f[] f4963g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final w f4964h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final s f4965i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0168u f4966j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final J f4967k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final j f4968l;
    public final CopyOnWriteArraySet m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final M f4969n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList f4970o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f4971p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final B f4972q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final w.c f4973r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Looper f4974s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final P.d f4975t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final q f4976u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final A f4977v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final B f4978w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final f f4979x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final C0153e f4980y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final c f4981z;

    static {
        AbstractC0145x.a("media3.exoplayer");
    }

    public D(C0162n c0162n) {
        try {
            k.o("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.5.1] [" + p044r.w.f4547e + "]");
            Context context = c0162n.f5259a;
            String str = c0162n.f5275r;
            Looper looper = c0162n.f5265g;
            q qVar = c0162n.f5260b;
            this.f4961e = context.getApplicationContext();
            this.f4973r = new w.c(qVar);
            this.f4952X = c0162n.f5266h;
            this.f4948S = c0162n.f5267i;
            this.f4946Q = c0162n.f5268j;
            this.f4950U = false;
            this.f4931B = c0162n.f5272o;
            A a2 = new A(this);
            this.f4977v = a2;
            this.f4978w = new B();
            Handler handler = new Handler(looper);
            AbstractC0154f[] abstractC0154fArrA = ((C0160l) c0162n.f5261c.get()).a(handler, a2, a2, a2, a2);
            this.f4963g = abstractC0154fArrA;
            k.g(abstractC0154fArrA.length > 0);
            this.f4964h = (w) c0162n.f5263e.get();
            this.f4972q = (B) c0162n.f5262d.get();
            this.f4975t = (P.d) c0162n.f5264f.get();
            this.f4971p = c0162n.f5269k;
            this.f4936G = c0162n.f5270l;
            this.f4974s = looper;
            this.f4976u = qVar;
            this.f4962f = this;
            this.f4968l = new j(looper, qVar, new C0167t(this));
            this.m = new CopyOnWriteArraySet();
            this.f4970o = new ArrayList();
            this.f4937H = new f0();
            this.f4938I = C0163o.f5276a;
            this.f4955b = new x(new g0[abstractC0154fArrA.length], new t[abstractC0154fArrA.length], V.f4036b, null);
            this.f4969n = new M();
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            int[] iArr = {1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32};
            for (int i2 = 0; i2 < 20; i2++) {
                int i3 = iArr[i2];
                k.g(!false);
                sparseBooleanArray.append(i3, true);
            }
            this.f4964h.getClass();
            k.g(!false);
            sparseBooleanArray.append(29, true);
            k.g(!false);
            C0134l c0134l = new C0134l(sparseBooleanArray);
            this.f4957c = new G(c0134l);
            SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
            for (int i4 = 0; i4 < c0134l.f4077a.size(); i4++) {
                int iA = c0134l.a(i4);
                k.g(!false);
                sparseBooleanArray2.append(iA, true);
            }
            k.g(!false);
            sparseBooleanArray2.append(4, true);
            k.g(!false);
            sparseBooleanArray2.append(10, true);
            k.g(!false);
            this.f4939J = new G(new C0134l(sparseBooleanArray2));
            this.f4965i = this.f4976u.a(this.f4974s, null);
            C0168u c0168u = new C0168u(this);
            this.f4966j = c0168u;
            this.f4956b0 = b0.i(this.f4955b);
            this.f4973r.K(this.f4962f, this.f4974s);
            this.f4967k = new J(this.f4963g, this.f4964h, this.f4955b, new C0159k(), this.f4975t, this.f4932C, this.f4973r, this.f4936G, c0162n.m, c0162n.f5271n, this.f4974s, this.f4976u, c0168u, p044r.w.f4543a < 31 ? new w.j(str) : p012e1.d.C(this.f4961e, this, c0162n.f5273p, str), this.f4938I);
            this.f4949T = 1.0f;
            this.f4932C = 0;
            z zVar = z.f4204B;
            this.f4940K = zVar;
            this.a0 = zVar;
            this.f4958c0 = -1;
            AudioManager audioManager = (AudioManager) this.f4961e.getSystemService("audio");
            int iGenerateAudioSessionId = audioManager == null ? -1 : audioManager.generateAudioSessionId();
            int i5 = p041q.c.f4390b;
            this.f4951V = true;
            w.c cVar = this.f4973r;
            j jVar = this.f4968l;
            cVar.getClass();
            jVar.a(cVar);
            P.d dVar = this.f4975t;
            Handler handler2 = new Handler(this.f4974s);
            w.c cVar2 = this.f4973r;
            h hVar = (h) dVar;
            hVar.getClass();
            cVar2.getClass();
            A.c cVar3 = hVar.f1822b;
            cVar3.getClass();
            CopyOnWriteArrayList<P.c> copyOnWriteArrayList = (CopyOnWriteArrayList) cVar3.f1k;
            for (P.c cVar4 : copyOnWriteArrayList) {
                if (cVar4.f1800b == cVar2) {
                    cVar4.f1801c = true;
                    copyOnWriteArrayList.remove(cVar4);
                }
            }
            copyOnWriteArrayList.add(new P.c(handler2, cVar2));
            this.m.add(this.f4977v);
            A a3 = this.f4977v;
            f fVar = new f();
            fVar.f78b = context.getApplicationContext();
            fVar.f79c = new RunnableC0149a(fVar, handler, a3);
            this.f4979x = fVar;
            fVar.b();
            C0153e c0153e = new C0153e(context, handler, this.f4977v);
            this.f4980y = c0153e;
            c0153e.b(null);
            c cVar5 = new c(7);
            context.getApplicationContext();
            this.f4981z = cVar5;
            this.f4930A = new c(context);
            this.f4954Z = Y.f4039d;
            this.f4947R = p.f4531c;
            this.f4964h.a(this.f4948S);
            w(1, 10, Integer.valueOf(iGenerateAudioSessionId));
            w(2, 10, Integer.valueOf(iGenerateAudioSessionId));
            w(1, 3, this.f4948S);
            w(2, 4, Integer.valueOf(this.f4946Q));
            w(2, 5, 0);
            w(1, 9, Boolean.valueOf(this.f4950U));
            w(2, 7, this.f4978w);
            w(6, 8, this.f4978w);
            w(-1, 16, Integer.valueOf(this.f4952X));
        } finally {
            this.f4959d.a();
        }
    }

    public static long p(b0 b0Var) {
        N n2 = new N();
        M m = new M();
        b0Var.f5134a.g(b0Var.f5135b.f1180a, m);
        long j2 = b0Var.f5136c;
        return j2 == -9223372036854775807L ? b0Var.f5134a.m(m.f3970c, n2, 0L).f3988l : m.f3972e + j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v4 */
    public final void A(int i2, int i3, boolean z2) {
        ?? r13 = (!z2 || i2 == -1) ? 0 : 1;
        int i4 = i2 == 0 ? 1 : 0;
        b0 b0Var = this.f4956b0;
        if (b0Var.f5145l == r13 && b0Var.f5146n == i4 && b0Var.m == i3) {
            return;
        }
        this.f4933D++;
        b0 b0Var2 = this.f4956b0;
        boolean z3 = b0Var2.f5148p;
        b0 b0VarA = b0Var2;
        if (z3) {
            b0VarA = b0Var2.a();
        }
        b0 b0VarD = b0VarA.d(i3, i4, r13);
        int i5 = (i4 << 4) | i3;
        s sVar = this.f4967k.f5038r;
        sVar.getClass();
        r rVarB = s.b();
        rVarB.f4535a = sVar.f4537a.obtainMessage(1, r13, i5);
        rVarB.b();
        B(b0VarD, 0, false, 5, -9223372036854775807L, -1);
    }

    public final void B(final b0 b0Var, final int i2, boolean z2, final int i3, long j2, int i4) {
        Pair pair;
        int i5;
        final C0144w c0144w;
        int i6;
        Object obj;
        C0144w c0144w2;
        Object obj2;
        int i7;
        long j3;
        long j4;
        long jP;
        long jP2;
        Object obj3;
        C0144w c0144w3;
        Object obj4;
        int i8;
        b0 b0Var2 = this.f4956b0;
        this.f4956b0 = b0Var;
        boolean zEquals = b0Var2.f5134a.equals(b0Var.f5134a);
        N n2 = (N) this.f2545a;
        M m = this.f4969n;
        O o2 = b0Var2.f5134a;
        C c2 = b0Var2.f5135b;
        O o3 = b0Var.f5134a;
        C c3 = b0Var.f5135b;
        if (o3.p() && o2.p()) {
            pair = new Pair(Boolean.FALSE, -1);
        } else if (o3.p() != o2.p()) {
            pair = new Pair(Boolean.TRUE, 3);
        } else if (o2.m(o2.g(c2.f1180a, m).f3970c, n2, 0L).f3977a.equals(o3.m(o3.g(c3.f1180a, m).f3970c, n2, 0L).f3977a)) {
            pair = (z2 && i3 == 0 && c2.f1183d < c3.f1183d) ? new Pair(Boolean.TRUE, 0) : new Pair(Boolean.FALSE, -1);
        } else {
            if (z2 && i3 == 0) {
                i5 = 1;
            } else if (z2 && i3 == 1) {
                i5 = 2;
            } else {
                if (zEquals) {
                    throw new IllegalStateException();
                }
                i5 = 3;
            }
            pair = new Pair(Boolean.TRUE, Integer.valueOf(i5));
        }
        boolean zBooleanValue = ((Boolean) pair.first).booleanValue();
        final int iIntValue = ((Integer) pair.second).intValue();
        if (zBooleanValue) {
            c0144w = b0Var.f5134a.p() ? null : b0Var.f5134a.m(b0Var.f5134a.g(b0Var.f5135b.f1180a, this.f4969n).f3970c, (N) this.f2545a, 0L).f3979c;
            this.a0 = z.f4204B;
        } else {
            c0144w = null;
        }
        if (zBooleanValue || !b0Var2.f5143j.equals(b0Var.f5143j)) {
            C0146y c0146yA = this.a0.a();
            List list = b0Var.f5143j;
            for (int i9 = 0; i9 < list.size(); i9++) {
                p037o.B b2 = (p037o.B) list.get(i9);
                int i10 = 0;
                while (true) {
                    A[] aArr = b2.f3943j;
                    if (i10 < aArr.length) {
                        aArr[i10].c(c0146yA);
                        i10++;
                    }
                }
            }
            this.a0 = new z(c0146yA);
        }
        z zVarD = d();
        boolean zEquals2 = zVarD.equals(this.f4940K);
        this.f4940K = zVarD;
        boolean z3 = b0Var2.f5145l != b0Var.f5145l;
        boolean z4 = b0Var2.f5138e != b0Var.f5138e;
        if (z4 || z3) {
            C();
        }
        boolean z5 = b0Var2.f5140g != b0Var.f5140g;
        if (!zEquals) {
            final int i11 = 0;
            this.f4968l.c(0, new g() { // from class: v.q
                @Override // p044r.g
                public final void b(Object obj5) {
                    switch (i11) {
                        case 0:
                            O o4 = ((b0) b0Var).f5134a;
                            ((H) obj5).d(i2);
                            break;
                        default:
                            ((H) obj5).z((C0144w) b0Var, i2);
                            break;
                    }
                }
            });
        }
        if (z2) {
            M m2 = new M();
            if (b0Var2.f5134a.p()) {
                i6 = i4;
                obj = null;
                c0144w2 = null;
                obj2 = null;
                i7 = -1;
            } else {
                Object obj5 = b0Var2.f5135b.f1180a;
                b0Var2.f5134a.g(obj5, m2);
                int i12 = m2.f3970c;
                int iB = b0Var2.f5134a.b(obj5);
                obj = b0Var2.f5134a.m(i12, (N) this.f2545a, 0L).f3977a;
                c0144w2 = ((N) this.f2545a).f3979c;
                obj2 = obj5;
                i6 = i12;
                i7 = iB;
            }
            if (i3 == 0) {
                if (b0Var2.f5135b.b()) {
                    C c4 = b0Var2.f5135b;
                    jP = m2.a(c4.f1181b, c4.f1182c);
                    jP2 = p(b0Var2);
                } else {
                    if (b0Var2.f5135b.f1184e != -1) {
                        jP = p(this.f4956b0);
                    } else {
                        j3 = m2.f3972e;
                        j4 = m2.f3971d;
                        jP = j3 + j4;
                    }
                    jP2 = jP;
                }
            } else if (b0Var2.f5135b.b()) {
                jP = b0Var2.f5151s;
                jP2 = p(b0Var2);
            } else {
                j3 = m2.f3972e;
                j4 = b0Var2.f5151s;
                jP = j3 + j4;
                jP2 = jP;
            }
            long jV = p044r.w.V(jP);
            long jV2 = p044r.w.V(jP2);
            C c5 = b0Var2.f5135b;
            final I i13 = new I(obj, i6, c0144w2, obj2, i7, jV, jV2, c5.f1181b, c5.f1182c);
            N n3 = (N) this.f2545a;
            int i14 = i();
            if (this.f4956b0.f5134a.p()) {
                obj3 = null;
                c0144w3 = null;
                obj4 = null;
                i8 = -1;
            } else {
                b0 b0Var3 = this.f4956b0;
                Object obj6 = b0Var3.f5135b.f1180a;
                b0Var3.f5134a.g(obj6, this.f4969n);
                int iB2 = this.f4956b0.f5134a.b(obj6);
                Object obj7 = this.f4956b0.f5134a.m(i14, n3, 0L).f3977a;
                c0144w3 = n3.f3979c;
                i8 = iB2;
                obj4 = obj6;
                obj3 = obj7;
            }
            long jV3 = p044r.w.V(j2);
            long jV4 = this.f4956b0.f5135b.b() ? p044r.w.V(p(this.f4956b0)) : jV3;
            C c6 = this.f4956b0.f5135b;
            final I i15 = new I(obj3, i14, c0144w3, obj4, i8, jV3, jV4, c6.f1181b, c6.f1182c);
            this.f4968l.c(11, new g() { // from class: v.x
                @Override // p044r.g
                public final void b(Object obj8) {
                    H h2 = (H) obj8;
                    h2.getClass();
                    h2.j(i3, i13, i15);
                }
            });
        } else {
            zBooleanValue = zBooleanValue;
            zEquals2 = zEquals2;
            z4 = z4;
        }
        if (zBooleanValue) {
            final int i16 = 1;
            this.f4968l.c(1, new g() { // from class: v.q
                @Override // p044r.g
                public final void b(Object obj8) {
                    switch (i16) {
                        case 0:
                            O o4 = ((b0) c0144w).f5134a;
                            ((H) obj8).d(iIntValue);
                            break;
                        default:
                            ((H) obj8).z((C0144w) c0144w, iIntValue);
                            break;
                    }
                }
            });
        }
        if (b0Var2.f5139f != b0Var.f5139f) {
            final int i17 = 7;
            this.f4968l.c(10, new g() { // from class: v.r
                @Override // p044r.g
                public final void b(Object obj8) {
                    H h2 = (H) obj8;
                    switch (i17) {
                        case 0:
                            b0 b0Var4 = b0Var;
                            boolean z6 = b0Var4.f5140g;
                            h2.getClass();
                            h2.k(b0Var4.f5140g);
                            break;
                        case 1:
                            b0 b0Var5 = b0Var;
                            h2.o(b0Var5.f5138e, b0Var5.f5145l);
                            break;
                        case 2:
                            h2.t(b0Var.f5138e);
                            break;
                        case 3:
                            b0 b0Var6 = b0Var;
                            h2.p(b0Var6.m, b0Var6.f5145l);
                            break;
                        case 4:
                            h2.a(b0Var.f5146n);
                            break;
                        case 5:
                            h2.D(b0Var.k());
                            break;
                        case 6:
                            h2.n(b0Var.f5147o);
                            break;
                        case 7:
                            h2.h(b0Var.f5139f);
                            break;
                        case 8:
                            h2.y(b0Var.f5139f);
                            break;
                        default:
                            h2.e(b0Var.f5142i.f1780d);
                            break;
                    }
                }
            });
            if (b0Var.f5139f != null) {
                final int i18 = 8;
                this.f4968l.c(10, new g() { // from class: v.r
                    @Override // p044r.g
                    public final void b(Object obj8) {
                        H h2 = (H) obj8;
                        switch (i18) {
                            case 0:
                                b0 b0Var4 = b0Var;
                                boolean z6 = b0Var4.f5140g;
                                h2.getClass();
                                h2.k(b0Var4.f5140g);
                                break;
                            case 1:
                                b0 b0Var5 = b0Var;
                                h2.o(b0Var5.f5138e, b0Var5.f5145l);
                                break;
                            case 2:
                                h2.t(b0Var.f5138e);
                                break;
                            case 3:
                                b0 b0Var6 = b0Var;
                                h2.p(b0Var6.m, b0Var6.f5145l);
                                break;
                            case 4:
                                h2.a(b0Var.f5146n);
                                break;
                            case 5:
                                h2.D(b0Var.k());
                                break;
                            case 6:
                                h2.n(b0Var.f5147o);
                                break;
                            case 7:
                                h2.h(b0Var.f5139f);
                                break;
                            case 8:
                                h2.y(b0Var.f5139f);
                                break;
                            default:
                                h2.e(b0Var.f5142i.f1780d);
                                break;
                        }
                    }
                });
            }
        }
        x xVar = b0Var2.f5142i;
        x xVar2 = b0Var.f5142i;
        if (xVar != xVar2) {
            w wVar = this.f4964h;
            Object obj8 = xVar2.f1781e;
            wVar.getClass();
            final int i19 = 9;
            this.f4968l.c(2, new g() { // from class: v.r
                @Override // p044r.g
                public final void b(Object obj9) {
                    H h2 = (H) obj9;
                    switch (i19) {
                        case 0:
                            b0 b0Var4 = b0Var;
                            boolean z6 = b0Var4.f5140g;
                            h2.getClass();
                            h2.k(b0Var4.f5140g);
                            break;
                        case 1:
                            b0 b0Var5 = b0Var;
                            h2.o(b0Var5.f5138e, b0Var5.f5145l);
                            break;
                        case 2:
                            h2.t(b0Var.f5138e);
                            break;
                        case 3:
                            b0 b0Var6 = b0Var;
                            h2.p(b0Var6.m, b0Var6.f5145l);
                            break;
                        case 4:
                            h2.a(b0Var.f5146n);
                            break;
                        case 5:
                            h2.D(b0Var.k());
                            break;
                        case 6:
                            h2.n(b0Var.f5147o);
                            break;
                        case 7:
                            h2.h(b0Var.f5139f);
                            break;
                        case 8:
                            h2.y(b0Var.f5139f);
                            break;
                        default:
                            h2.e(b0Var.f5142i.f1780d);
                            break;
                    }
                }
            });
        }
        if (!zEquals2) {
            this.f4968l.c(14, new E.w(this.f4940K, 13));
        }
        if (z5) {
            final int i20 = 0;
            this.f4968l.c(3, new g() { // from class: v.r
                @Override // p044r.g
                public final void b(Object obj9) {
                    H h2 = (H) obj9;
                    switch (i20) {
                        case 0:
                            b0 b0Var4 = b0Var;
                            boolean z6 = b0Var4.f5140g;
                            h2.getClass();
                            h2.k(b0Var4.f5140g);
                            break;
                        case 1:
                            b0 b0Var5 = b0Var;
                            h2.o(b0Var5.f5138e, b0Var5.f5145l);
                            break;
                        case 2:
                            h2.t(b0Var.f5138e);
                            break;
                        case 3:
                            b0 b0Var6 = b0Var;
                            h2.p(b0Var6.m, b0Var6.f5145l);
                            break;
                        case 4:
                            h2.a(b0Var.f5146n);
                            break;
                        case 5:
                            h2.D(b0Var.k());
                            break;
                        case 6:
                            h2.n(b0Var.f5147o);
                            break;
                        case 7:
                            h2.h(b0Var.f5139f);
                            break;
                        case 8:
                            h2.y(b0Var.f5139f);
                            break;
                        default:
                            h2.e(b0Var.f5142i.f1780d);
                            break;
                    }
                }
            });
        }
        if (z4 || z3) {
            final int i21 = 1;
            this.f4968l.c(-1, new g() { // from class: v.r
                @Override // p044r.g
                public final void b(Object obj9) {
                    H h2 = (H) obj9;
                    switch (i21) {
                        case 0:
                            b0 b0Var4 = b0Var;
                            boolean z6 = b0Var4.f5140g;
                            h2.getClass();
                            h2.k(b0Var4.f5140g);
                            break;
                        case 1:
                            b0 b0Var5 = b0Var;
                            h2.o(b0Var5.f5138e, b0Var5.f5145l);
                            break;
                        case 2:
                            h2.t(b0Var.f5138e);
                            break;
                        case 3:
                            b0 b0Var6 = b0Var;
                            h2.p(b0Var6.m, b0Var6.f5145l);
                            break;
                        case 4:
                            h2.a(b0Var.f5146n);
                            break;
                        case 5:
                            h2.D(b0Var.k());
                            break;
                        case 6:
                            h2.n(b0Var.f5147o);
                            break;
                        case 7:
                            h2.h(b0Var.f5139f);
                            break;
                        case 8:
                            h2.y(b0Var.f5139f);
                            break;
                        default:
                            h2.e(b0Var.f5142i.f1780d);
                            break;
                    }
                }
            });
        }
        if (z4) {
            final int i22 = 2;
            this.f4968l.c(4, new g() { // from class: v.r
                @Override // p044r.g
                public final void b(Object obj9) {
                    H h2 = (H) obj9;
                    switch (i22) {
                        case 0:
                            b0 b0Var4 = b0Var;
                            boolean z6 = b0Var4.f5140g;
                            h2.getClass();
                            h2.k(b0Var4.f5140g);
                            break;
                        case 1:
                            b0 b0Var5 = b0Var;
                            h2.o(b0Var5.f5138e, b0Var5.f5145l);
                            break;
                        case 2:
                            h2.t(b0Var.f5138e);
                            break;
                        case 3:
                            b0 b0Var6 = b0Var;
                            h2.p(b0Var6.m, b0Var6.f5145l);
                            break;
                        case 4:
                            h2.a(b0Var.f5146n);
                            break;
                        case 5:
                            h2.D(b0Var.k());
                            break;
                        case 6:
                            h2.n(b0Var.f5147o);
                            break;
                        case 7:
                            h2.h(b0Var.f5139f);
                            break;
                        case 8:
                            h2.y(b0Var.f5139f);
                            break;
                        default:
                            h2.e(b0Var.f5142i.f1780d);
                            break;
                    }
                }
            });
        }
        if (z3 || b0Var2.m != b0Var.m) {
            final int i23 = 3;
            this.f4968l.c(5, new g() { // from class: v.r
                @Override // p044r.g
                public final void b(Object obj9) {
                    H h2 = (H) obj9;
                    switch (i23) {
                        case 0:
                            b0 b0Var4 = b0Var;
                            boolean z6 = b0Var4.f5140g;
                            h2.getClass();
                            h2.k(b0Var4.f5140g);
                            break;
                        case 1:
                            b0 b0Var5 = b0Var;
                            h2.o(b0Var5.f5138e, b0Var5.f5145l);
                            break;
                        case 2:
                            h2.t(b0Var.f5138e);
                            break;
                        case 3:
                            b0 b0Var6 = b0Var;
                            h2.p(b0Var6.m, b0Var6.f5145l);
                            break;
                        case 4:
                            h2.a(b0Var.f5146n);
                            break;
                        case 5:
                            h2.D(b0Var.k());
                            break;
                        case 6:
                            h2.n(b0Var.f5147o);
                            break;
                        case 7:
                            h2.h(b0Var.f5139f);
                            break;
                        case 8:
                            h2.y(b0Var.f5139f);
                            break;
                        default:
                            h2.e(b0Var.f5142i.f1780d);
                            break;
                    }
                }
            });
        }
        if (b0Var2.f5146n != b0Var.f5146n) {
            final int i24 = 4;
            this.f4968l.c(6, new g() { // from class: v.r
                @Override // p044r.g
                public final void b(Object obj9) {
                    H h2 = (H) obj9;
                    switch (i24) {
                        case 0:
                            b0 b0Var4 = b0Var;
                            boolean z6 = b0Var4.f5140g;
                            h2.getClass();
                            h2.k(b0Var4.f5140g);
                            break;
                        case 1:
                            b0 b0Var5 = b0Var;
                            h2.o(b0Var5.f5138e, b0Var5.f5145l);
                            break;
                        case 2:
                            h2.t(b0Var.f5138e);
                            break;
                        case 3:
                            b0 b0Var6 = b0Var;
                            h2.p(b0Var6.m, b0Var6.f5145l);
                            break;
                        case 4:
                            h2.a(b0Var.f5146n);
                            break;
                        case 5:
                            h2.D(b0Var.k());
                            break;
                        case 6:
                            h2.n(b0Var.f5147o);
                            break;
                        case 7:
                            h2.h(b0Var.f5139f);
                            break;
                        case 8:
                            h2.y(b0Var.f5139f);
                            break;
                        default:
                            h2.e(b0Var.f5142i.f1780d);
                            break;
                    }
                }
            });
        }
        if (b0Var2.k() != b0Var.k()) {
            final int i25 = 5;
            this.f4968l.c(7, new g() { // from class: v.r
                @Override // p044r.g
                public final void b(Object obj9) {
                    H h2 = (H) obj9;
                    switch (i25) {
                        case 0:
                            b0 b0Var4 = b0Var;
                            boolean z6 = b0Var4.f5140g;
                            h2.getClass();
                            h2.k(b0Var4.f5140g);
                            break;
                        case 1:
                            b0 b0Var5 = b0Var;
                            h2.o(b0Var5.f5138e, b0Var5.f5145l);
                            break;
                        case 2:
                            h2.t(b0Var.f5138e);
                            break;
                        case 3:
                            b0 b0Var6 = b0Var;
                            h2.p(b0Var6.m, b0Var6.f5145l);
                            break;
                        case 4:
                            h2.a(b0Var.f5146n);
                            break;
                        case 5:
                            h2.D(b0Var.k());
                            break;
                        case 6:
                            h2.n(b0Var.f5147o);
                            break;
                        case 7:
                            h2.h(b0Var.f5139f);
                            break;
                        case 8:
                            h2.y(b0Var.f5139f);
                            break;
                        default:
                            h2.e(b0Var.f5142i.f1780d);
                            break;
                    }
                }
            });
        }
        if (!b0Var2.f5147o.equals(b0Var.f5147o)) {
            final int i26 = 6;
            this.f4968l.c(12, new g() { // from class: v.r
                @Override // p044r.g
                public final void b(Object obj9) {
                    H h2 = (H) obj9;
                    switch (i26) {
                        case 0:
                            b0 b0Var4 = b0Var;
                            boolean z6 = b0Var4.f5140g;
                            h2.getClass();
                            h2.k(b0Var4.f5140g);
                            break;
                        case 1:
                            b0 b0Var5 = b0Var;
                            h2.o(b0Var5.f5138e, b0Var5.f5145l);
                            break;
                        case 2:
                            h2.t(b0Var.f5138e);
                            break;
                        case 3:
                            b0 b0Var6 = b0Var;
                            h2.p(b0Var6.m, b0Var6.f5145l);
                            break;
                        case 4:
                            h2.a(b0Var.f5146n);
                            break;
                        case 5:
                            h2.D(b0Var.k());
                            break;
                        case 6:
                            h2.n(b0Var.f5147o);
                            break;
                        case 7:
                            h2.h(b0Var.f5139f);
                            break;
                        case 8:
                            h2.y(b0Var.f5139f);
                            break;
                        default:
                            h2.e(b0Var.f5142i.f1780d);
                            break;
                    }
                }
            });
        }
        z();
        this.f4968l.b();
        if (b0Var2.f5148p != b0Var.f5148p) {
            Iterator it = this.m.iterator();
            while (it.hasNext()) {
                ((A) it.next()).f4925a.C();
            }
        }
    }

    public final void C() {
        D();
        int i2 = this.f4956b0.f5138e;
        c cVar = this.f4930A;
        c cVar2 = this.f4981z;
        if (i2 != 1) {
            if (i2 == 2 || i2 == 3) {
                D();
                boolean z2 = this.f4956b0.f5148p;
                o();
                cVar2.getClass();
                o();
                cVar.getClass();
                return;
            }
            if (i2 != 4) {
                throw new IllegalStateException();
            }
        }
        cVar2.getClass();
        cVar.getClass();
    }

    public final void D() {
        L l2 = this.f4959d;
        synchronized (l2) {
            boolean z2 = false;
            while (!l2.f2293a) {
                try {
                    l2.wait();
                } catch (InterruptedException unused) {
                    z2 = true;
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
        }
        if (Thread.currentThread() != this.f4974s.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = this.f4974s.getThread().getName();
            int i2 = p044r.w.f4543a;
            Locale locale = Locale.US;
            String str = "Player is accessed on the wrong thread.\nCurrent thread: '" + name + "'\nExpected thread: '" + name2 + "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread";
            if (this.f4951V) {
                throw new IllegalStateException(str);
            }
            k.x("ExoPlayerImpl", str, this.W ? null : new IllegalStateException());
            this.W = true;
        }
    }

    @Override // Z.d
    public final void c(long j2, int i2) {
        D();
        if (i2 == -1) {
            return;
        }
        k.c(i2 >= 0);
        O o2 = this.f4956b0.f5134a;
        if (o2.p() || i2 < o2.o()) {
            w.c cVar = this.f4973r;
            if (!cVar.f5327i) {
                a aVarE = cVar.E();
                cVar.f5327i = true;
                cVar.J(aVarE, -1, new C0167t(27));
            }
            this.f4933D++;
            if (q()) {
                k.w("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                G g2 = new G(this.f4956b0);
                g2.c(1);
                D d2 = this.f4966j.f5285j;
                d2.f4965i.c(new B.p(10, d2, g2));
                return;
            }
            b0 b0VarG = this.f4956b0;
            int i3 = b0VarG.f5138e;
            if (i3 == 3 || (i3 == 4 && !o2.p())) {
                b0VarG = this.f4956b0.g(2);
            }
            int i4 = i();
            b0 b0VarR = r(b0VarG, o2, s(o2, i2, j2));
            this.f4967k.f5038r.a(3, new I(o2, i2, p044r.w.J(j2))).b();
            B(b0VarR, 0, true, 1, k(b0VarR), i4);
        }
    }

    public final z d() {
        O oL = l();
        if (oL.p()) {
            return this.a0;
        }
        C0144w c0144w = oL.m(i(), (N) this.f2545a, 0L).f3979c;
        C0146y c0146yA = this.a0.a();
        z zVar = c0144w.f4174d;
        if (zVar != null) {
            S0.I i2 = zVar.f4205A;
            byte[] bArr = zVar.f4211f;
            CharSequence charSequence = zVar.f4206a;
            if (charSequence != null) {
                c0146yA.f4179a = charSequence;
            }
            CharSequence charSequence2 = zVar.f4207b;
            if (charSequence2 != null) {
                c0146yA.f4180b = charSequence2;
            }
            CharSequence charSequence3 = zVar.f4208c;
            if (charSequence3 != null) {
                c0146yA.f4181c = charSequence3;
            }
            CharSequence charSequence4 = zVar.f4209d;
            if (charSequence4 != null) {
                c0146yA.f4182d = charSequence4;
            }
            CharSequence charSequence5 = zVar.f4210e;
            if (charSequence5 != null) {
                c0146yA.f4183e = charSequence5;
            }
            if (bArr != null) {
                Integer num = zVar.f4212g;
                c0146yA.f4184f = bArr == null ? null : (byte[]) bArr.clone();
                c0146yA.f4185g = num;
            }
            Integer num2 = zVar.f4213h;
            if (num2 != null) {
                c0146yA.f4186h = num2;
            }
            Integer num3 = zVar.f4214i;
            if (num3 != null) {
                c0146yA.f4187i = num3;
            }
            Integer num4 = zVar.f4215j;
            if (num4 != null) {
                c0146yA.f4188j = num4;
            }
            Boolean bool = zVar.f4216k;
            if (bool != null) {
                c0146yA.f4189k = bool;
            }
            Integer num5 = zVar.f4217l;
            if (num5 != null) {
                c0146yA.f4190l = num5;
            }
            Integer num6 = zVar.m;
            if (num6 != null) {
                c0146yA.f4190l = num6;
            }
            Integer num7 = zVar.f4218n;
            if (num7 != null) {
                c0146yA.m = num7;
            }
            Integer num8 = zVar.f4219o;
            if (num8 != null) {
                c0146yA.f4191n = num8;
            }
            Integer num9 = zVar.f4220p;
            if (num9 != null) {
                c0146yA.f4192o = num9;
            }
            Integer num10 = zVar.f4221q;
            if (num10 != null) {
                c0146yA.f4193p = num10;
            }
            Integer num11 = zVar.f4222r;
            if (num11 != null) {
                c0146yA.f4194q = num11;
            }
            CharSequence charSequence6 = zVar.f4223s;
            if (charSequence6 != null) {
                c0146yA.f4195r = charSequence6;
            }
            CharSequence charSequence7 = zVar.f4224t;
            if (charSequence7 != null) {
                c0146yA.f4196s = charSequence7;
            }
            CharSequence charSequence8 = zVar.f4225u;
            if (charSequence8 != null) {
                c0146yA.f4197t = charSequence8;
            }
            Integer num12 = zVar.f4226v;
            if (num12 != null) {
                c0146yA.f4198u = num12;
            }
            Integer num13 = zVar.f4227w;
            if (num13 != null) {
                c0146yA.f4199v = num13;
            }
            CharSequence charSequence9 = zVar.f4228x;
            if (charSequence9 != null) {
                c0146yA.f4200w = charSequence9;
            }
            CharSequence charSequence10 = zVar.f4229y;
            if (charSequence10 != null) {
                c0146yA.f4201x = charSequence10;
            }
            Integer num14 = zVar.f4230z;
            if (num14 != null) {
                c0146yA.f4202y = num14;
            }
            if (!i2.isEmpty()) {
                c0146yA.f4203z = S0.I.j(i2);
            }
        }
        return new z(c0146yA);
    }

    public final long e() {
        D();
        if (q()) {
            b0 b0Var = this.f4956b0;
            return b0Var.f5144k.equals(b0Var.f5135b) ? p044r.w.V(this.f4956b0.f5149q) : n();
        }
        D();
        if (this.f4956b0.f5134a.p()) {
            return this.f4960d0;
        }
        b0 b0Var2 = this.f4956b0;
        long j2 = 0;
        if (b0Var2.f5144k.f1183d != b0Var2.f5135b.f1183d) {
            return p044r.w.V(b0Var2.f5134a.m(i(), (N) this.f2545a, 0L).m);
        }
        long j3 = b0Var2.f5149q;
        if (this.f4956b0.f5144k.b()) {
            b0 b0Var3 = this.f4956b0;
            b0Var3.f5134a.g(b0Var3.f5144k.f1180a, this.f4969n).d(this.f4956b0.f5144k.f1181b);
        } else {
            j2 = j3;
        }
        b0 b0Var4 = this.f4956b0;
        O o2 = b0Var4.f5134a;
        Object obj = b0Var4.f5144k.f1180a;
        M m = this.f4969n;
        o2.g(obj, m);
        return p044r.w.V(j2 + m.f3972e);
    }

    public final long f(b0 b0Var) {
        C c2 = b0Var.f5135b;
        long j2 = b0Var.f5136c;
        O o2 = b0Var.f5134a;
        if (!c2.b()) {
            return p044r.w.V(k(b0Var));
        }
        Object obj = b0Var.f5135b.f1180a;
        M m = this.f4969n;
        o2.g(obj, m);
        if (j2 == -9223372036854775807L) {
            return p044r.w.V(o2.m(m(b0Var), (N) this.f2545a, 0L).f3988l);
        }
        return p044r.w.V(j2) + p044r.w.V(m.f3972e);
    }

    public final int g() {
        D();
        if (q()) {
            return this.f4956b0.f5135b.f1181b;
        }
        return -1;
    }

    public final int h() {
        D();
        if (q()) {
            return this.f4956b0.f5135b.f1182c;
        }
        return -1;
    }

    public final int i() {
        D();
        int iM = m(this.f4956b0);
        if (iM == -1) {
            return 0;
        }
        return iM;
    }

    public final long j() {
        D();
        return p044r.w.V(k(this.f4956b0));
    }

    public final long k(b0 b0Var) {
        if (b0Var.f5134a.p()) {
            return p044r.w.J(this.f4960d0);
        }
        long j2 = b0Var.f5148p ? b0Var.j() : b0Var.f5151s;
        if (b0Var.f5135b.b()) {
            return j2;
        }
        O o2 = b0Var.f5134a;
        Object obj = b0Var.f5135b.f1180a;
        M m = this.f4969n;
        o2.g(obj, m);
        return j2 + m.f3972e;
    }

    public final O l() {
        D();
        return this.f4956b0.f5134a;
    }

    public final int m(b0 b0Var) {
        return b0Var.f5134a.p() ? this.f4958c0 : b0Var.f5134a.g(b0Var.f5135b.f1180a, this.f4969n).f3970c;
    }

    public final long n() {
        D();
        if (!q()) {
            O oL = l();
            if (oL.p()) {
                return -9223372036854775807L;
            }
            return p044r.w.V(oL.m(i(), (N) this.f2545a, 0L).m);
        }
        b0 b0Var = this.f4956b0;
        C c2 = b0Var.f5135b;
        O o2 = b0Var.f5134a;
        Object obj = c2.f1180a;
        M m = this.f4969n;
        o2.g(obj, m);
        return p044r.w.V(m.a(c2.f1181b, c2.f1182c));
    }

    public final boolean o() {
        D();
        return this.f4956b0.f5145l;
    }

    public final boolean q() {
        D();
        return this.f4956b0.f5135b.b();
    }

    public final b0 r(b0 b0Var, O o2, Pair pair) {
        List list;
        k.c(o2.p() || pair != null);
        O o3 = b0Var.f5134a;
        long jF = f(b0Var);
        b0 b0VarH = b0Var.h(o2);
        if (o2.p()) {
            C c2 = b0.f5133u;
            long J2 = p044r.w.J(this.f4960d0);
            b0 b0VarB = b0VarH.c(c2, J2, J2, J2, 0L, k0.f1403d, this.f4955b, Z.f2178n).b(c2);
            b0VarB.f5149q = b0VarB.f5151s;
            return b0VarB;
        }
        Object obj = b0VarH.f5135b.f1180a;
        boolean zEquals = obj.equals(pair.first);
        C c3 = !zEquals ? new C(pair.first) : b0VarH.f5135b;
        long jLongValue = ((Long) pair.second).longValue();
        long J3 = p044r.w.J(jF);
        if (!o3.p()) {
            J3 -= o3.g(obj, this.f4969n).f3972e;
        }
        if (!zEquals || jLongValue < J3) {
            C c4 = c3;
            k.g(!c4.b());
            k0 k0Var = !zEquals ? k0.f1403d : b0VarH.f5141h;
            x xVar = !zEquals ? this.f4955b : b0VarH.f5142i;
            if (zEquals) {
                list = b0VarH.f5143j;
            } else {
                S0.G g2 = S0.I.f2152k;
                list = Z.f2178n;
            }
            b0 b0VarB2 = b0VarH.c(c4, jLongValue, jLongValue, jLongValue, 0L, k0Var, xVar, list).b(c4);
            b0VarB2.f5149q = jLongValue;
            return b0VarB2;
        }
        if (jLongValue != J3) {
            C c5 = c3;
            k.g(!c5.b());
            long jMax = Math.max(0L, b0VarH.f5150r - (jLongValue - J3));
            long j2 = b0VarH.f5149q;
            if (b0VarH.f5144k.equals(b0VarH.f5135b)) {
                j2 = jLongValue + jMax;
            }
            b0 b0VarC = b0VarH.c(c5, jLongValue, jLongValue, jLongValue, jMax, b0VarH.f5141h, b0VarH.f5142i, b0VarH.f5143j);
            b0VarC.f5149q = j2;
            return b0VarC;
        }
        int iB = o2.b(b0VarH.f5144k.f1180a);
        if (iB != -1 && o2.f(iB, this.f4969n, false).f3970c == o2.g(c3.f1180a, this.f4969n).f3970c) {
            return b0VarH;
        }
        o2.g(c3.f1180a, this.f4969n);
        long jA = c3.b() ? this.f4969n.a(c3.f1181b, c3.f1182c) : this.f4969n.f3971d;
        C c6 = c3;
        b0 b0VarB3 = b0VarH.c(c6, b0VarH.f5151s, b0VarH.f5151s, b0VarH.f5137d, jA - b0VarH.f5151s, b0VarH.f5141h, b0VarH.f5142i, b0VarH.f5143j).b(c6);
        b0VarB3.f5149q = jA;
        return b0VarB3;
    }

    public final Pair s(O o2, int i2, long j2) {
        if (o2.p()) {
            this.f4958c0 = i2;
            if (j2 == -9223372036854775807L) {
                j2 = 0;
            }
            this.f4960d0 = j2;
            return null;
        }
        if (i2 == -1 || i2 >= o2.o()) {
            i2 = o2.a(false);
            j2 = p044r.w.V(o2.m(i2, (N) this.f2545a, 0L).f3988l);
        }
        return o2.i((N) this.f2545a, this.f4969n, i2, p044r.w.J(j2));
    }

    public final void t(final int i2, final int i3) {
        p pVar = this.f4947R;
        if (i2 == pVar.f4532a && i3 == pVar.f4533b) {
            return;
        }
        this.f4947R = new p(i2, i3);
        this.f4968l.e(24, new g() { // from class: v.s
            @Override // p044r.g
            public final void b(Object obj) {
                ((H) obj).v(i2, i3);
            }
        });
        w(2, 14, new p(i2, i3));
    }

    public final void u() {
        D();
        boolean zO = o();
        int iD = this.f4980y.d(2, zO);
        A(iD, iD == -1 ? 2 : 1, zO);
        b0 b0Var = this.f4956b0;
        if (b0Var.f5138e != 1) {
            return;
        }
        b0 b0VarE = b0Var.e(null);
        b0 b0VarG = b0VarE.g(b0VarE.f5134a.p() ? 4 : 2);
        this.f4933D++;
        s sVar = this.f4967k.f5038r;
        sVar.getClass();
        r rVarB = s.b();
        rVarB.f4535a = sVar.f4537a.obtainMessage(29);
        rVarB.b();
        B(b0VarG, 1, false, 5, -9223372036854775807L, -1);
    }

    public final void v() {
        SurfaceHolder surfaceHolder = this.f4944O;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f4977v);
            this.f4944O = null;
        }
    }

    public final void w(int i2, int i3, Object obj) {
        for (AbstractC0154f abstractC0154f : this.f4963g) {
            if (i2 == -1 || abstractC0154f.f5175k == i2) {
                int iM = m(this.f4956b0);
                O o2 = this.f4956b0.f5134a;
                if (iM == -1) {
                    iM = 0;
                }
                q qVar = this.f4976u;
                int i4 = iM;
                J j2 = this.f4967k;
                e0 e0Var = new e0(j2, abstractC0154f, o2, i4, qVar, j2.f5040t);
                k.g(!e0Var.f5171g);
                e0Var.f5168d = i3;
                k.g(!e0Var.f5171g);
                e0Var.f5169e = obj;
                e0Var.c();
            }
        }
    }

    public final void x(Surface surface) {
        ArrayList arrayList = new ArrayList();
        boolean z2 = false;
        for (AbstractC0154f abstractC0154f : this.f4963g) {
            if (abstractC0154f.f5175k == 2) {
                int iM = m(this.f4956b0);
                J j2 = this.f4967k;
                e0 e0Var = new e0(j2, abstractC0154f, this.f4956b0.f5134a, iM == -1 ? 0 : iM, this.f4976u, j2.f5040t);
                k.g(!e0Var.f5171g);
                e0Var.f5168d = 1;
                k.g(!e0Var.f5171g);
                e0Var.f5169e = surface;
                e0Var.c();
                arrayList.add(e0Var);
            }
        }
        Object obj = this.f4942M;
        if (obj != null && obj != surface) {
            try {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    ((e0) obj2).a(this.f4931B);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                z2 = true;
            }
            Object obj3 = this.f4942M;
            Surface surface2 = this.f4943N;
            if (obj3 == surface2) {
                surface2.release();
                this.f4943N = null;
            }
        }
        this.f4942M = surface;
        if (z2) {
            C0161m c0161m = new C0161m(2, new D0.c("Detaching surface timed out."), 1003);
            b0 b0Var = this.f4956b0;
            b0 b0VarB = b0Var.b(b0Var.f5135b);
            b0VarB.f5149q = b0VarB.f5151s;
            b0VarB.f5150r = 0L;
            b0 b0VarE = b0VarB.g(1).e(c0161m);
            this.f4933D++;
            s sVar = this.f4967k.f5038r;
            sVar.getClass();
            r rVarB = s.b();
            rVarB.f4535a = sVar.f4537a.obtainMessage(6);
            rVarB.b();
            B(b0VarE, 0, false, 5, -9223372036854775807L, -1);
        }
    }

    public final void y(Surface surface) {
        D();
        v();
        x(surface);
        int i2 = surface == null ? 0 : -1;
        t(i2, i2);
    }

    public final void z() {
        int iK;
        int iE;
        G g2 = this.f4939J;
        int i2 = p044r.w.f4543a;
        D d2 = this.f4962f;
        boolean zQ = d2.q();
        N n2 = (N) d2.f2545a;
        O oL = d2.l();
        boolean z2 = false;
        boolean z3 = !oL.p() && oL.m(d2.i(), n2, 0L).f3984h;
        O oL2 = d2.l();
        if (oL2.p()) {
            iK = -1;
        } else {
            int i3 = d2.i();
            d2.D();
            int i4 = d2.f4932C;
            if (i4 == 1) {
                i4 = 0;
            }
            d2.D();
            iK = oL2.k(i3, i4);
        }
        boolean z4 = iK != -1;
        O oL3 = d2.l();
        if (oL3.p()) {
            iE = -1;
        } else {
            int i5 = d2.i();
            d2.D();
            int i6 = d2.f4932C;
            if (i6 == 1) {
                i6 = 0;
            }
            d2.D();
            iE = oL3.e(i5, i6, false);
        }
        boolean z5 = iE != -1;
        O oL4 = d2.l();
        boolean z6 = !oL4.p() && oL4.m(d2.i(), n2, 0L).a();
        O oL5 = d2.l();
        boolean z7 = !oL5.p() && oL5.m(d2.i(), n2, 0L).f3985i;
        boolean zP = d2.l().p();
        b bVar = new b();
        M.d dVar = (M.d) bVar.f2888k;
        C0134l c0134l = this.f4957c.f3955a;
        dVar.getClass();
        for (int i7 = 0; i7 < c0134l.f4077a.size(); i7++) {
            dVar.a(c0134l.a(i7));
        }
        boolean z8 = !zQ;
        bVar.h(4, z8);
        bVar.h(5, z3 && !zQ);
        bVar.h(6, z4 && !zQ);
        bVar.h(7, !zP && (z4 || !z6 || z3) && !zQ);
        bVar.h(8, z5 && !zQ);
        bVar.h(9, !zP && (z5 || (z6 && z7)) && !zQ);
        bVar.h(10, z8);
        bVar.h(11, z3 && !zQ);
        if (z3 && !zQ) {
            z2 = true;
        }
        bVar.h(12, z2);
        G g3 = new G(dVar.b());
        this.f4939J = g3;
        if (g3.equals(g2)) {
            return;
        }
        this.f4968l.c(13, new C0168u(this));
    }
}
