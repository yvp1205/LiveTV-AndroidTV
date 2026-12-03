package p055x;

import B.z;
import C.p;
import H0.i;
import R.y;
import S0.G;
import S0.I;
import S0.Z;
import S0.r;
import T.AbstractC0099b;
import T.C0101d;
import T.K;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p012e1.b;
import p031l1.n;
import p035n0.c;
import p037o.C;
import p037o.C0125c;
import p037o.C0126d;
import p037o.C0136n;
import p037o.F;
import p037o.H;
import p040p.a;
import p040p.d;
import p040p.g;
import p040p.h;
import p044r.k;
import p044r.u;
import p044r.w;
import p052v.A;
import p052v.D;
import p052v.E;
import p052v.V;
import w.j;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final Object f5568j0 = new Object();

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static ScheduledExecutorService f5569k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static int f5570l0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public q f5571A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public q f5572B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public F f5573C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f5574D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public ByteBuffer f5575E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f5576F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public long f5577G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public long f5578H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public long f5579I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public long f5580J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f5581K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f5582L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f5583M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public long f5584N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public float f5585O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public ByteBuffer f5586P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f5587Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public ByteBuffer f5588R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public boolean f5589S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f5590T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f5591U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f5592V;
    public boolean W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public int f5593X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public C0126d f5594Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public b f5595Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5596a;
    public boolean a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f5597b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f5598b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f5599c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f5600c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C f5601d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f5602d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Z f5603e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f5604e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Z f5605f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Looper f5606f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n f5607g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f5608g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayDeque f5609h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f5610h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f5611i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public Handler f5612i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5613j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p f5614k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final s f5615l;
    public final s m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final w f5616n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final n f5617o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final w f5618p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public j f5619q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public x f5620r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public p f5621s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public p f5622t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public a f5623u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public AudioTrack f5624v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public C0175b f5625w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public e f5626x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public p f5627y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public C0125c f5628z;

    public v(R.j jVar) {
        C0175b c0175bC;
        Context context = jVar.f2028a;
        this.f5596a = context;
        C0125c c0125c = C0125c.f4053c;
        this.f5628z = c0125c;
        if (context != null) {
            C0175b c0175b = C0175b.f5464c;
            int i2 = w.f4543a;
            c0175bC = C0175b.c(context, c0125c, null);
        } else {
            c0175bC = (C0175b) jVar.f2030c;
        }
        this.f5625w = c0175bC;
        this.f5597b = (p) jVar.f2031d;
        int i3 = w.f4543a;
        this.f5611i = false;
        this.f5613j = 0;
        this.f5616n = (w) jVar.f2032e;
        n nVar = (n) jVar.f2034g;
        nVar.getClass();
        this.f5617o = nVar;
        this.f5607g = new n(new b(this, 29));
        o oVar = new o();
        this.f5599c = oVar;
        C c2 = new C();
        c2.m = w.f4548f;
        this.f5601d = c2;
        h hVar = new h();
        G g2 = I.f2152k;
        Object[] objArr = {hVar, oVar, c2};
        r.b(3, objArr);
        this.f5603e = I.h(3, objArr);
        this.f5605f = I.n(new B());
        this.f5585O = 1.0f;
        this.f5593X = 0;
        this.f5594Y = new C0126d();
        F f2 = F.f3951d;
        this.f5572B = new q(f2, 0L, 0L);
        this.f5573C = f2;
        this.f5574D = false;
        this.f5609h = new ArrayDeque();
        this.f5615l = new s();
        this.m = new s();
        this.f5618p = (w) jVar.f2033f;
    }

    public static boolean p(AudioTrack audioTrack) {
        return w.f4543a >= 29 && audioTrack.isOffloadedPlayback();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:23:0x0056  */
    public final void a(long j2) {
        F f2;
        boolean z2;
        boolean zX = x();
        p pVar = this.f5597b;
        if (zX) {
            f2 = F.f3951d;
        } else {
            if (this.a0) {
                f2 = F.f3951d;
            } else {
                p pVar2 = this.f5622t;
                if (pVar2.f5548c == 0) {
                    int i2 = pVar2.f5546a.f4118E;
                    f2 = this.f5573C;
                    g gVar = (g) pVar.f340l;
                    float f3 = f2.f3952a;
                    if (gVar.f4326c != f3) {
                        gVar.f4326c = f3;
                        gVar.f4332i = true;
                    }
                    float f4 = f2.f3953b;
                    if (gVar.f4327d != f4) {
                        gVar.f4327d = f4;
                        gVar.f4332i = true;
                    }
                } else {
                    f2 = F.f3951d;
                }
            }
            this.f5573C = f2;
        }
        F f5 = f2;
        if (this.a0) {
            z2 = false;
        } else {
            p pVar3 = this.f5622t;
            if (pVar3.f5548c == 0) {
                int i3 = pVar3.f5546a.f4118E;
                z2 = this.f5574D;
                ((A) pVar.f339k).f5445o = z2;
            } else {
                z2 = false;
            }
        }
        this.f5574D = z2;
        this.f5609h.add(new q(f5, Math.max(0L, j2), w.P(k(), this.f5622t.f5550e)));
        a aVar = this.f5622t.f5554i;
        this.f5623u = aVar;
        aVar.a();
        x xVar = this.f5620r;
        if (xVar != null) {
            final boolean z3 = this.f5574D;
            final y yVar = ((y) xVar.f5631j).f5633M0;
            Handler handler = yVar.f2117a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: x.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        A a2 = yVar.f2118b;
                        int i4 = w.f4543a;
                        D d2 = a2.f4925a;
                        boolean z4 = d2.f4950U;
                        final boolean z5 = z3;
                        if (z4 == z5) {
                            return;
                        }
                        d2.f4950U = z5;
                        d2.f4968l.e(23, new p044r.g() { // from class: v.z
                            @Override // p044r.g
                            public final void b(Object obj) {
                                ((H) obj).l(z5);
                            }
                        });
                    }
                });
            }
        }
    }

    public final AudioTrack b(C0101d c0101d, C0125c c0125c, int i2, C0136n c0136n) throws j {
        try {
            AudioTrack audioTrackA = this.f5618p.a(c0101d, c0125c, i2);
            int state = audioTrackA.getState();
            if (state == 1) {
                return audioTrackA;
            }
            try {
                audioTrackA.release();
            } catch (Exception unused) {
            }
            throw new j(state, c0101d.f2328b, c0101d.f2329c, c0101d.f2327a, c0136n, c0101d.f2331e, null);
        } catch (IllegalArgumentException | UnsupportedOperationException e2) {
            throw new j(0, c0101d.f2328b, c0101d.f2329c, c0101d.f2327a, c0136n, c0101d.f2331e, e2);
        }
    }

    public final AudioTrack c(p pVar) throws j {
        try {
            return b(pVar.a(), this.f5628z, this.f5593X, pVar.f5546a);
        } catch (j e2) {
            x xVar = this.f5620r;
            if (xVar != null) {
                xVar.c(e2);
            }
            throw e2;
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r10v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v6 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v1 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v1 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v2 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v3 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v4 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v5 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v6 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r19v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r19v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r19v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r19v2 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r19v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r19v3 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r23v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v1 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r23v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v2 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v1 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public final void d(p037o.C0136n r28, int[] r29) throws p055x.i {
        /*
            Method dump skipped, instruction units count: 688
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p055x.v.d(o.n, int[]):void");
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b4  */
    public final void e(long j2) throws k {
        int iWrite;
        x xVar;
        E e2;
        boolean z2;
        s sVar = this.m;
        if (this.f5588R == null) {
            return;
        }
        boolean z3 = false;
        if (sVar.f5563a != null) {
            synchronized (f5568j0) {
                z2 = f5570l0 > 0;
            }
            if (z2 || SystemClock.elapsedRealtime() < sVar.f5565c) {
                return;
            }
        }
        int iRemaining = this.f5588R.remaining();
        if (this.a0) {
            k.g(j2 != -9223372036854775807L);
            if (j2 == Long.MIN_VALUE) {
                j2 = this.f5598b0;
            } else {
                this.f5598b0 = j2;
            }
            AudioTrack audioTrack = this.f5624v;
            ByteBuffer byteBuffer = this.f5588R;
            if (w.f4543a >= 26) {
                iWrite = audioTrack.write(byteBuffer, iRemaining, 1, 1000 * j2);
            } else {
                if (this.f5575E == null) {
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
                    this.f5575E = byteBufferAllocate;
                    byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
                    this.f5575E.putInt(1431633921);
                }
                if (this.f5576F == 0) {
                    this.f5575E.putInt(4, iRemaining);
                    this.f5575E.putLong(8, j2 * 1000);
                    this.f5575E.position(0);
                    this.f5576F = iRemaining;
                }
                int iRemaining2 = this.f5575E.remaining();
                if (iRemaining2 <= 0) {
                    iWrite = audioTrack.write(byteBuffer, iRemaining, 1);
                    if (iWrite < 0) {
                        this.f5576F = 0;
                    } else {
                        this.f5576F -= iWrite;
                    }
                } else {
                    int iWrite2 = audioTrack.write(this.f5575E, iRemaining2, 1);
                    if (iWrite2 < 0) {
                        this.f5576F = 0;
                        iWrite = iWrite2;
                    } else if (iWrite2 < iRemaining2) {
                        iWrite = 0;
                    } else {
                        iWrite = audioTrack.write(byteBuffer, iRemaining, 1);
                        if (iWrite < 0) {
                            this.f5576F = 0;
                        } else {
                            this.f5576F -= iWrite;
                        }
                    }
                }
            }
        } else {
            iWrite = this.f5624v.write(this.f5588R, iRemaining, 1);
        }
        this.f5600c0 = SystemClock.elapsedRealtime();
        if (iWrite < 0) {
            if ((w.f4543a >= 24 && iWrite == -6) || iWrite == -32) {
                if (k() > 0) {
                    z3 = true;
                } else if (p(this.f5624v)) {
                    if (this.f5622t.f5548c == 1) {
                        this.f5602d0 = true;
                    }
                    z3 = true;
                }
            }
            k kVar = new k(iWrite, this.f5622t.f5546a, z3);
            x xVar2 = this.f5620r;
            if (xVar2 != null) {
                xVar2.c(kVar);
            }
            if (kVar.f5495k) {
                this.f5625w = C0175b.f5464c;
                throw kVar;
            }
            sVar.a(kVar);
            return;
        }
        sVar.f5563a = null;
        sVar.f5564b = -9223372036854775807L;
        sVar.f5565c = -9223372036854775807L;
        if (p(this.f5624v)) {
            if (this.f5580J > 0) {
                this.f5604e0 = false;
            }
            if (this.f5592V && (xVar = this.f5620r) != null && iWrite < iRemaining && !this.f5604e0 && (e2 = ((y) xVar.f5631j).f570O) != null) {
                e2.f4982a.f5022U = true;
            }
        }
        int i2 = this.f5622t.f5548c;
        if (i2 == 0) {
            this.f5579I += (long) iWrite;
        }
        if (iWrite == iRemaining) {
            if (i2 != 0) {
                k.g(this.f5588R == this.f5586P);
                this.f5580J = (((long) this.f5581K) * ((long) this.f5587Q)) + this.f5580J;
            }
            this.f5588R = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0043 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0044 A[RETURN] */
    public final boolean f() throws k {
        ByteBuffer byteBuffer;
        if (!this.f5623u.d()) {
            e(Long.MIN_VALUE);
            if (this.f5588R == null) {
                return true;
            }
            return false;
        }
        a aVar = this.f5623u;
        if (aVar.d() && !aVar.f4289d) {
            aVar.f4289d = true;
            ((d) aVar.f4287b.get(0)).d();
        }
        t(Long.MIN_VALUE);
        if (!this.f5623u.c() || ((byteBuffer = this.f5588R) != null && byteBuffer.hasRemaining())) {
            return false;
        }
        return true;
    }

    public final void g() {
        p pVar;
        if (o()) {
            this.f5577G = 0L;
            this.f5578H = 0L;
            this.f5579I = 0L;
            this.f5580J = 0L;
            this.f5604e0 = false;
            this.f5581K = 0;
            this.f5572B = new q(this.f5573C, 0L, 0L);
            this.f5584N = 0L;
            this.f5571A = null;
            this.f5609h.clear();
            this.f5586P = null;
            this.f5587Q = 0;
            this.f5588R = null;
            this.f5590T = false;
            this.f5589S = false;
            this.f5591U = false;
            this.f5575E = null;
            this.f5576F = 0;
            this.f5601d.f5459o = 0L;
            a aVar = this.f5622t.f5554i;
            this.f5623u = aVar;
            aVar.a();
            AudioTrack audioTrack = this.f5607g.f5521c;
            audioTrack.getClass();
            if (audioTrack.getPlayState() == 3) {
                this.f5624v.pause();
            }
            if (p(this.f5624v)) {
                p pVar2 = this.f5614k;
                pVar2.getClass();
                this.f5624v.unregisterStreamEventCallback((u) pVar2.f339k);
                ((Handler) pVar2.f338j).removeCallbacksAndMessages(null);
            }
            C0101d c0101dA = this.f5622t.a();
            p pVar3 = this.f5621s;
            if (pVar3 != null) {
                this.f5622t = pVar3;
                this.f5621s = null;
            }
            n nVar = this.f5607g;
            nVar.d();
            nVar.f5521c = null;
            nVar.f5523e = null;
            if (w.f4543a >= 24 && (pVar = this.f5627y) != null) {
                AudioTrack audioTrack2 = (AudioTrack) pVar.f338j;
                r rVar = (r) pVar.f340l;
                rVar.getClass();
                audioTrack2.removeOnRoutingChangedListener(rVar);
                pVar.f340l = null;
                this.f5627y = null;
            }
            AudioTrack audioTrack3 = this.f5624v;
            x xVar = this.f5620r;
            Handler handler = new Handler(Looper.myLooper());
            synchronized (f5568j0) {
                try {
                    if (f5569k0 == null) {
                        f5569k0 = Executors.newSingleThreadScheduledExecutor(new u());
                    }
                    f5570l0++;
                    f5569k0.schedule(new V(audioTrack3, xVar, handler, c0101dA, 3), 20L, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f5624v = null;
        }
        s sVar = this.m;
        sVar.f5563a = null;
        sVar.f5564b = -9223372036854775807L;
        sVar.f5565c = -9223372036854775807L;
        s sVar2 = this.f5615l;
        sVar2.f5563a = null;
        sVar2.f5564b = -9223372036854775807L;
        sVar2.f5565c = -9223372036854775807L;
        this.f5608g0 = 0L;
        this.f5610h0 = 0L;
        Handler handler2 = this.f5612i0;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
        }
    }

    public final f h(C0136n c0136n) {
        boolean zBooleanValue;
        AudioManager audioManager;
        if (this.f5602d0) {
            return f.f5483d;
        }
        C0125c c0125c = this.f5628z;
        n nVar = this.f5617o;
        nVar.getClass();
        c0136n.getClass();
        int i2 = c0136n.f4117D;
        c0125c.getClass();
        int i3 = w.f4543a;
        if (i3 < 29 || i2 == -1) {
            return f.f5483d;
        }
        Context context = (Context) nVar.f3665j;
        Boolean bool = (Boolean) nVar.f3666k;
        boolean z2 = false;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            if (context == null || (audioManager = (AudioManager) context.getSystemService("audio")) == null) {
                nVar.f3666k = Boolean.FALSE;
            } else {
                String parameters = audioManager.getParameters("offloadVariableRateSupported");
                nVar.f3666k = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
            }
            zBooleanValue = ((Boolean) nVar.f3666k).booleanValue();
        }
        String str = c0136n.f4139n;
        str.getClass();
        int iC = C.c(str, c0136n.f4137k);
        if (iC == 0 || i3 < w.o(iC)) {
            return f.f5483d;
        }
        int iQ = w.q(c0136n.f4116C);
        if (iQ == 0) {
            return f.f5483d;
        }
        try {
            AudioFormat audioFormatP = w.p(i2, iQ, iC);
            if (i3 < 31) {
                if (!AudioManager.isOffloadedPlaybackSupported(audioFormatP, (AudioAttributes) c0125c.a().f2888k)) {
                    return f.f5483d;
                }
                c cVar = new c();
                cVar.f3785a = true;
                cVar.f3787c = zBooleanValue;
                return cVar.a();
            }
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormatP, (AudioAttributes) c0125c.a().f2888k);
            if (playbackOffloadSupport == 0) {
                return f.f5483d;
            }
            c cVar2 = new c();
            if (i3 > 32 && playbackOffloadSupport == 2) {
                z2 = true;
            }
            cVar2.f3785a = true;
            cVar2.f3786b = z2;
            cVar2.f3787c = zBooleanValue;
            return cVar2.a();
        } catch (IllegalArgumentException unused) {
            return f.f5483d;
        }
    }

    public final int i(C0136n c0136n) {
        q();
        String str = c0136n.f4139n;
        int i2 = c0136n.f4118E;
        if ("audio/raw".equals(str)) {
            if (!w.F(i2)) {
                z.k(i2, "Invalid PCM encoding: ", "DefaultAudioSink");
                return 0;
            }
            if (i2 != 2) {
                return 1;
            }
        } else if (this.f5625w.d(this.f5628z, c0136n) == null) {
            return 0;
        }
        return 2;
    }

    public final long j() {
        p pVar = this.f5622t;
        return pVar.f5548c == 0 ? this.f5577G / ((long) pVar.f5547b) : this.f5578H;
    }

    public final long k() {
        p pVar = this.f5622t;
        if (pVar.f5548c != 0) {
            return this.f5580J;
        }
        long j2 = this.f5579I;
        long j3 = pVar.f5549d;
        int i2 = w.f4543a;
        return ((j2 + j3) - 1) / j3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x018b  */
    /* JADX WARN: Code duplicated, block: B:102:0x0190  */
    /* JADX WARN: Code duplicated, block: B:104:0x0195  */
    /* JADX WARN: Code duplicated, block: B:106:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:107:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:108:0x01be  */
    /* JADX WARN: Code duplicated, block: B:109:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:111:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:114:0x01df  */
    /* JADX WARN: Code duplicated, block: B:118:0x01eb A[LOOP:0: B:110:0x01cc->B:118:0x01eb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:121:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:122:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:124:0x0209  */
    /* JADX WARN: Code duplicated, block: B:125:0x020b  */
    /* JADX WARN: Code duplicated, block: B:128:0x0213  */
    /* JADX WARN: Code duplicated, block: B:129:0x0216  */
    /* JADX WARN: Code duplicated, block: B:131:0x0229  */
    /* JADX WARN: Code duplicated, block: B:132:0x022d  */
    /* JADX WARN: Code duplicated, block: B:135:0x023e  */
    /* JADX WARN: Code duplicated, block: B:138:0x0248  */
    /* JADX WARN: Code duplicated, block: B:140:0x024d  */
    /* JADX WARN: Code duplicated, block: B:160:0x027b  */
    /* JADX WARN: Code duplicated, block: B:161:0x027e  */
    /* JADX WARN: Code duplicated, block: B:163:0x0284  */
    /* JADX WARN: Code duplicated, block: B:164:0x0286  */
    /* JADX WARN: Code duplicated, block: B:166:0x0294  */
    /* JADX WARN: Code duplicated, block: B:169:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:171:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:174:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:193:0x033b  */
    /* JADX WARN: Code duplicated, block: B:195:0x0342  */
    /* JADX WARN: Code duplicated, block: B:196:0x0344  */
    /* JADX WARN: Code duplicated, block: B:198:0x0350 A[LOOP:1: B:197:0x034e->B:198:0x0350, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:201:0x0363 A[LOOP:2: B:200:0x0361->B:201:0x0363, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:205:0x0384  */
    /* JADX WARN: Code duplicated, block: B:206:0x038a  */
    /* JADX WARN: Code duplicated, block: B:213:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:216:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:217:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:219:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:223:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:227:0x0400  */
    /* JADX WARN: Code duplicated, block: B:230:0x0407  */
    /* JADX WARN: Code duplicated, block: B:232:0x0418  */
    /* JADX WARN: Code duplicated, block: B:237:0x0428  */
    /* JADX WARN: Code duplicated, block: B:238:0x0433  */
    /* JADX WARN: Code duplicated, block: B:240:0x0441  */
    /* JADX WARN: Code duplicated, block: B:242:0x044c  */
    /* JADX WARN: Code duplicated, block: B:244:0x0453  */
    /* JADX WARN: Code duplicated, block: B:246:0x045d  */
    /* JADX WARN: Code duplicated, block: B:250:0x0473  */
    /* JADX WARN: Code duplicated, block: B:253:0x00b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x01e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:0x01f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:67:0x0107 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x0109  */
    /* JADX WARN: Code duplicated, block: B:70:0x010c  */
    /* JADX WARN: Code duplicated, block: B:71:0x010e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0122 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:80:0x0138  */
    /* JADX WARN: Code duplicated, block: B:82:0x014e  */
    /* JADX WARN: Code duplicated, block: B:85:0x015e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0166  */
    /* JADX WARN: Code duplicated, block: B:88:0x0168  */
    /* JADX WARN: Code duplicated, block: B:92:0x0174  */
    /* JADX WARN: Code duplicated, block: B:94:0x017a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0185  */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x039a, code lost:
    
        if (r13 == 0) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0114, code lost:
    
        if (r9.b() == 0) goto L12;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:223:0x03dc, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l(long j2, ByteBuffer byteBuffer, int i2) throws k, j {
        boolean zO;
        s sVar;
        int playState;
        boolean z2;
        boolean z3;
        p pVar;
        long jP;
        x xVar;
        x xVar2;
        int i3;
        byte b2;
        int i4;
        int i5;
        int i6;
        byte b3;
        int i7;
        int i8;
        int i9;
        byte b4;
        int iL;
        int i10;
        byte b5;
        int i11;
        byte b6;
        int iReverseBytes;
        int i12;
        int i13;
        int i14;
        char c2;
        int iPosition;
        int iLimit;
        int i15;
        int i16;
        boolean z4;
        int i17;
        int iReverseBytes2;
        char c3;
        int i18;
        long jV;
        v vVar;
        long jElapsedRealtime;
        y yVar;
        Handler handler;
        l lVar;
        ByteBuffer byteBuffer2 = this.f5586P;
        k.c(byteBuffer2 == null || byteBuffer == byteBuffer2);
        p pVar2 = this.f5621s;
        n nVar = this.f5607g;
        if (pVar2 == null) {
            zO = o();
            sVar = this.f5615l;
            if (!zO) {
                sVar.f5563a = null;
                sVar.f5564b = -9223372036854775807L;
                sVar.f5565c = -9223372036854775807L;
                if (this.f5583M) {
                    this.f5584N = Math.max(0L, j2);
                    this.f5582L = false;
                    this.f5583M = false;
                    if (x()) {
                        v();
                    }
                    a(j2);
                    if (this.f5592V) {
                        r();
                    }
                }
                long jK = k();
                AudioTrack audioTrack = nVar.f5521c;
                audioTrack.getClass();
                playState = audioTrack.getPlayState();
                if (nVar.f5525g) {
                    if (playState == 2) {
                        nVar.f5532o = false;
                        return false;
                    }
                    if (playState == 1) {
                    }
                }
                z2 = nVar.f5532o;
                boolean zC = nVar.c(jK);
                nVar.f5532o = zC;
                if (z2) {
                    b bVar = nVar.f5519a;
                    i18 = nVar.f5522d;
                    jV = w.V(nVar.f5526h);
                    vVar = (v) bVar.f2888k;
                    if (vVar.f5620r != null) {
                        jElapsedRealtime = SystemClock.elapsedRealtime() - vVar.f5600c0;
                        yVar = ((y) vVar.f5620r.f5631j).f5633M0;
                        handler = yVar.f2117a;
                        if (handler != null) {
                            handler.post(new g(yVar, i18, jV, jElapsedRealtime));
                        }
                    }
                }
                if (this.f5586P != null) {
                    if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    k.c(z3);
                    if (byteBuffer.hasRemaining()) {
                        pVar = this.f5622t;
                        if (pVar.f5548c != 0) {
                            i3 = pVar.f5552g;
                            if (i3 != 20) {
                                if ((byteBuffer.get(5) & 2) == 0) {
                                    i8 = 0;
                                } else {
                                    b2 = byteBuffer.get(26);
                                    i4 = 28;
                                    i5 = 28;
                                    for (i6 = 0; i6 < b2; i6++) {
                                        i5 += byteBuffer.get(i6 + 27);
                                    }
                                    b3 = byteBuffer.get(i5 + 26);
                                    for (i7 = 0; i7 < b3; i7++) {
                                        i4 += byteBuffer.get(i5 + 27 + i7);
                                    }
                                    i8 = i5 + i4;
                                }
                                i9 = byteBuffer.get(i8 + 26) + 27 + i8;
                                byte b7 = byteBuffer.get(i9);
                                if (byteBuffer.limit() - i9 > 1) {
                                    b4 = byteBuffer.get(i9 + 1);
                                } else {
                                    b4 = 0;
                                }
                                iL = (int) ((AbstractC0099b.l(b7, b4) * 48000) / 1000000);
                            } else if (i3 != 30) {
                                switch (i3) {
                                    case 5:
                                    case 6:
                                        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                                            iL = AbstractC0099b.f2299c[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
                                        } else {
                                            iL = 1536;
                                        }
                                        break;
                                    case 7:
                                    case 8:
                                        if (byteBuffer.getInt(0) != -233094848) {
                                            iL = 1024;
                                        } else {
                                            iL = 1024;
                                        }
                                        break;
                                    case 9:
                                        iReverseBytes = byteBuffer.getInt(byteBuffer.position());
                                        if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                            iReverseBytes = Integer.reverseBytes(iReverseBytes);
                                        }
                                        if ((iReverseBytes & (-2097152)) == -2097152) {
                                            i12 = -1;
                                        } else {
                                            i12 = -1;
                                        }
                                        if (i12 != -1) {
                                            throw new IllegalArgumentException();
                                        }
                                        iL = i12;
                                        break;
                                        break;
                                    case 10:
                                        iL = 1024;
                                        break;
                                    case 11:
                                    case 12:
                                        iL = 2048;
                                        break;
                                    default:
                                        c2 = 16;
                                        switch (i3) {
                                            case 14:
                                                iPosition = byteBuffer.position();
                                                iLimit = byteBuffer.limit() - 10;
                                                i15 = iPosition;
                                                while (true) {
                                                    if (i15 <= iLimit) {
                                                        iReverseBytes2 = byteBuffer.getInt(i15 + 4);
                                                        c3 = c2;
                                                        if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                                            iReverseBytes2 = Integer.reverseBytes(iReverseBytes2);
                                                        }
                                                        if ((iReverseBytes2 & (-2)) == -126718022) {
                                                            i16 = i15 - iPosition;
                                                        } else {
                                                            i15++;
                                                            c2 = c3;
                                                        }
                                                    } else {
                                                        i16 = -1;
                                                    }
                                                }
                                                if (i16 == -1) {
                                                    iL = 0;
                                                } else {
                                                    if ((byteBuffer.get(byteBuffer.position() + i16 + 7) & 255) == 187) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                    int iPosition2 = byteBuffer.position() + i16;
                                                    if (z4) {
                                                        i17 = 9;
                                                    } else {
                                                        i17 = 8;
                                                    }
                                                    iL = (40 << ((byteBuffer.get(iPosition2 + i17) >> 4) & 7)) * 16;
                                                }
                                                break;
                                            case 15:
                                                iL = 512;
                                                break;
                                            case 16:
                                                iL = 1024;
                                                break;
                                            case 17:
                                                byte[] bArr = new byte[16];
                                                int iPosition3 = byteBuffer.position();
                                                byteBuffer.get(bArr);
                                                byteBuffer.position(iPosition3);
                                                iL = AbstractC0099b.o(new K(bArr, 16)).f1981c;
                                                break;
                                            case 18:
                                                if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                                                    iL = AbstractC0099b.f2299c[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
                                                } else {
                                                    iL = 1536;
                                                }
                                                break;
                                            default:
                                                throw new IllegalStateException(z.h("Unexpected audio encoding: ", i3));
                                        }
                                        break;
                                }
                            } else if (byteBuffer.getInt(0) != -233094848) {
                                iL = 1024;
                            } else {
                                iL = 1024;
                            }
                            this.f5581K = iL;
                        }
                        if (this.f5571A == null) {
                            jP = w.P(j() - this.f5601d.f5459o, this.f5622t.f5546a.f4117D) + this.f5584N;
                            if (!this.f5582L) {
                                xVar2 = this.f5620r;
                                if (xVar2 != null) {
                                    xVar2.c(new i("Unexpected audio track timestamp discontinuity: expected " + jP + ", got " + j2));
                                }
                                this.f5582L = true;
                            }
                            if (this.f5582L) {
                                if (f()) {
                                    long j3 = j2 - jP;
                                    this.f5584N += j3;
                                    this.f5582L = false;
                                    a(j2);
                                    xVar = this.f5620r;
                                    if (xVar != null) {
                                        ((y) xVar.f5631j).f5641V0 = true;
                                    }
                                }
                            }
                            if (this.f5622t.f5548c == 0) {
                                this.f5577G += (long) byteBuffer.remaining();
                            } else {
                                this.f5578H = (((long) this.f5581K) * ((long) i2)) + this.f5578H;
                            }
                            this.f5586P = byteBuffer;
                            this.f5587Q = i2;
                            t(j2);
                            if (!this.f5586P.hasRemaining()) {
                                this.f5586P = null;
                                this.f5587Q = 0;
                                return true;
                            }
                            long jK2 = k();
                            if (nVar.f5542y != -9223372036854775807L) {
                                nVar.f5518I.getClass();
                                if (SystemClock.elapsedRealtime() - nVar.f5542y >= 200) {
                                    k.w("DefaultAudioSink", "Resetting stalled audio track");
                                    g();
                                    return true;
                                }
                            }
                        } else if (f()) {
                            a(j2);
                            this.f5571A = null;
                            jP = w.P(j() - this.f5601d.f5459o, this.f5622t.f5546a.f4117D) + this.f5584N;
                            if (!this.f5582L) {
                                xVar2 = this.f5620r;
                                if (xVar2 != null) {
                                    xVar2.c(new i("Unexpected audio track timestamp discontinuity: expected " + jP + ", got " + j2));
                                }
                                this.f5582L = true;
                            }
                            if (this.f5582L) {
                                if (f()) {
                                    long j4 = j2 - jP;
                                    this.f5584N += j4;
                                    this.f5582L = false;
                                    a(j2);
                                    xVar = this.f5620r;
                                    if (xVar != null) {
                                        ((y) xVar.f5631j).f5641V0 = true;
                                    }
                                }
                            }
                            if (this.f5622t.f5548c == 0) {
                                this.f5577G += (long) byteBuffer.remaining();
                            } else {
                                this.f5578H = (((long) this.f5581K) * ((long) i2)) + this.f5578H;
                            }
                            this.f5586P = byteBuffer;
                            this.f5587Q = i2;
                            t(j2);
                            if (!this.f5586P.hasRemaining()) {
                                this.f5586P = null;
                                this.f5587Q = 0;
                                return true;
                            }
                            long jK3 = k();
                            if (nVar.f5542y != -9223372036854775807L) {
                                nVar.f5518I.getClass();
                                if (SystemClock.elapsedRealtime() - nVar.f5542y >= 200) {
                                    k.w("DefaultAudioSink", "Resetting stalled audio track");
                                    g();
                                    return true;
                                }
                            }
                        }
                    }
                    return true;
                }
                t(j2);
                if (!this.f5586P.hasRemaining()) {
                    this.f5586P = null;
                    this.f5587Q = 0;
                    return true;
                }
                long jK4 = k();
                if (nVar.f5542y != -9223372036854775807L) {
                    nVar.f5518I.getClass();
                    if (SystemClock.elapsedRealtime() - nVar.f5542y >= 200) {
                        k.w("DefaultAudioSink", "Resetting stalled audio track");
                        g();
                        return true;
                    }
                }
                return false;
            }
            try {
                if (n()) {
                    sVar.f5563a = null;
                    sVar.f5564b = -9223372036854775807L;
                    sVar.f5565c = -9223372036854775807L;
                    if (this.f5583M) {
                        this.f5584N = Math.max(0L, j2);
                        this.f5582L = false;
                        this.f5583M = false;
                        if (x()) {
                            v();
                        }
                        a(j2);
                        if (this.f5592V) {
                            r();
                        }
                    }
                    long jK5 = k();
                    AudioTrack audioTrack2 = nVar.f5521c;
                    audioTrack2.getClass();
                    playState = audioTrack2.getPlayState();
                    if (nVar.f5525g) {
                        if (playState == 2) {
                            nVar.f5532o = false;
                            return false;
                        }
                        if (playState == 1) {
                        }
                    }
                    z2 = nVar.f5532o;
                    boolean zC2 = nVar.c(jK5);
                    nVar.f5532o = zC2;
                    if (z2 && !zC2 && playState != 1) {
                        b bVar2 = nVar.f5519a;
                        i18 = nVar.f5522d;
                        jV = w.V(nVar.f5526h);
                        vVar = (v) bVar2.f2888k;
                        if (vVar.f5620r != null) {
                            jElapsedRealtime = SystemClock.elapsedRealtime() - vVar.f5600c0;
                            yVar = ((y) vVar.f5620r.f5631j).f5633M0;
                            handler = yVar.f2117a;
                            if (handler != null) {
                                handler.post(new g(yVar, i18, jV, jElapsedRealtime));
                            }
                        }
                    }
                    if (this.f5586P != null) {
                        if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        k.c(z3);
                        if (byteBuffer.hasRemaining()) {
                            pVar = this.f5622t;
                            if (pVar.f5548c != 0 && this.f5581K == 0) {
                                i3 = pVar.f5552g;
                                if (i3 != 20) {
                                    if ((byteBuffer.get(5) & 2) == 0) {
                                        i8 = 0;
                                    } else {
                                        b2 = byteBuffer.get(26);
                                        i4 = 28;
                                        i5 = 28;
                                        while (i6 < b2) {
                                            i5 += byteBuffer.get(i6 + 27);
                                        }
                                        b3 = byteBuffer.get(i5 + 26);
                                        while (i7 < b3) {
                                            i4 += byteBuffer.get(i5 + 27 + i7);
                                        }
                                        i8 = i5 + i4;
                                    }
                                    i9 = byteBuffer.get(i8 + 26) + 27 + i8;
                                    byte b8 = byteBuffer.get(i9);
                                    if (byteBuffer.limit() - i9 > 1) {
                                        b4 = byteBuffer.get(i9 + 1);
                                    } else {
                                        b4 = 0;
                                    }
                                    iL = (int) ((AbstractC0099b.l(b8, b4) * 48000) / 1000000);
                                } else if (i3 != 30) {
                                    switch (i3) {
                                        case 5:
                                        case 6:
                                            if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                                                iL = AbstractC0099b.f2299c[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
                                            } else {
                                                iL = 1536;
                                            }
                                            break;
                                        case 7:
                                        case 8:
                                            if (byteBuffer.getInt(0) != -233094848 || byteBuffer.getInt(0) == -398277519) {
                                                iL = 1024;
                                            } else if (byteBuffer.getInt(0) == 622876772) {
                                                iL = 4096;
                                            } else {
                                                int iPosition4 = byteBuffer.position();
                                                byte b9 = byteBuffer.get(iPosition4);
                                                if (b9 != -2) {
                                                    if (b9 == -1) {
                                                        i10 = (byteBuffer.get(iPosition4 + 4) & 7) << 4;
                                                        b6 = byteBuffer.get(iPosition4 + 7);
                                                    } else if (b9 != 31) {
                                                        i10 = (byteBuffer.get(iPosition4 + 4) & 1) << 6;
                                                        b5 = byteBuffer.get(iPosition4 + 5);
                                                    } else {
                                                        i10 = (byteBuffer.get(iPosition4 + 5) & 7) << 4;
                                                        b6 = byteBuffer.get(iPosition4 + 6);
                                                    }
                                                    i11 = b6 & 60;
                                                    iL = (((i11 >> 2) | i10) + 1) * 32;
                                                } else {
                                                    i10 = (byteBuffer.get(iPosition4 + 5) & 1) << 6;
                                                    b5 = byteBuffer.get(iPosition4 + 4);
                                                }
                                                i11 = b5 & 252;
                                                iL = (((i11 >> 2) | i10) + 1) * 32;
                                            }
                                            break;
                                        case 9:
                                            iReverseBytes = byteBuffer.getInt(byteBuffer.position());
                                            if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                                iReverseBytes = Integer.reverseBytes(iReverseBytes);
                                            }
                                            if ((iReverseBytes & (-2097152)) == -2097152 || (i13 = (iReverseBytes >>> 19) & 3) == 1 || (i14 = (iReverseBytes >>> 17) & 3) == 0) {
                                                i12 = -1;
                                            } else {
                                                int i19 = (iReverseBytes >>> 12) & 15;
                                                int i20 = (iReverseBytes >>> 10) & 3;
                                                if (i19 == 0 || i19 == 15 || i20 == 3) {
                                                    i12 = -1;
                                                } else {
                                                    i12 = 1152;
                                                    if (i14 != 1) {
                                                        if (i14 != 2) {
                                                            if (i14 != 3) {
                                                                throw new IllegalArgumentException();
                                                            }
                                                            i12 = 384;
                                                        }
                                                    } else if (i13 != 3) {
                                                        i12 = 576;
                                                    }
                                                }
                                            }
                                            if (i12 != -1) {
                                                throw new IllegalArgumentException();
                                            }
                                            iL = i12;
                                            break;
                                            break;
                                        case 10:
                                            iL = 1024;
                                            break;
                                        case 11:
                                        case 12:
                                            iL = 2048;
                                            break;
                                        default:
                                            c2 = 16;
                                            switch (i3) {
                                                case 14:
                                                    iPosition = byteBuffer.position();
                                                    iLimit = byteBuffer.limit() - 10;
                                                    i15 = iPosition;
                                                    while (true) {
                                                        if (i15 <= iLimit) {
                                                            iReverseBytes2 = byteBuffer.getInt(i15 + 4);
                                                            c3 = c2;
                                                            if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                                                iReverseBytes2 = Integer.reverseBytes(iReverseBytes2);
                                                            }
                                                            if ((iReverseBytes2 & (-2)) == -126718022) {
                                                                i16 = i15 - iPosition;
                                                            } else {
                                                                i15++;
                                                                c2 = c3;
                                                            }
                                                        } else {
                                                            i16 = -1;
                                                        }
                                                    }
                                                    if (i16 == -1) {
                                                        iL = 0;
                                                    } else {
                                                        if ((byteBuffer.get(byteBuffer.position() + i16 + 7) & 255) == 187) {
                                                            z4 = true;
                                                        } else {
                                                            z4 = false;
                                                        }
                                                        int iPosition5 = byteBuffer.position() + i16;
                                                        if (z4) {
                                                            i17 = 9;
                                                        } else {
                                                            i17 = 8;
                                                        }
                                                        iL = (40 << ((byteBuffer.get(iPosition5 + i17) >> 4) & 7)) * 16;
                                                    }
                                                    break;
                                                case 15:
                                                    iL = 512;
                                                    break;
                                                case 16:
                                                    iL = 1024;
                                                    break;
                                                case 17:
                                                    byte[] bArr2 = new byte[16];
                                                    int iPosition6 = byteBuffer.position();
                                                    byteBuffer.get(bArr2);
                                                    byteBuffer.position(iPosition6);
                                                    iL = AbstractC0099b.o(new K(bArr2, 16)).f1981c;
                                                    break;
                                                case 18:
                                                    if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                                                        iL = AbstractC0099b.f2299c[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
                                                    } else {
                                                        iL = 1536;
                                                    }
                                                    break;
                                                default:
                                                    throw new IllegalStateException(z.h("Unexpected audio encoding: ", i3));
                                            }
                                            break;
                                    }
                                } else if (byteBuffer.getInt(0) != -233094848) {
                                    iL = 1024;
                                } else {
                                    iL = 1024;
                                }
                                this.f5581K = iL;
                            }
                            if (this.f5571A == null) {
                                jP = w.P(j() - this.f5601d.f5459o, this.f5622t.f5546a.f4117D) + this.f5584N;
                                if (!this.f5582L && Math.abs(jP - j2) > 200000) {
                                    xVar2 = this.f5620r;
                                    if (xVar2 != null) {
                                        xVar2.c(new i("Unexpected audio track timestamp discontinuity: expected " + jP + ", got " + j2));
                                    }
                                    this.f5582L = true;
                                }
                                if (this.f5582L) {
                                    if (f()) {
                                        long j5 = j2 - jP;
                                        this.f5584N += j5;
                                        this.f5582L = false;
                                        a(j2);
                                        xVar = this.f5620r;
                                        if (xVar != null && j5 != 0) {
                                            ((y) xVar.f5631j).f5641V0 = true;
                                        }
                                    }
                                }
                                if (this.f5622t.f5548c == 0) {
                                    this.f5577G += (long) byteBuffer.remaining();
                                } else {
                                    this.f5578H = (((long) this.f5581K) * ((long) i2)) + this.f5578H;
                                }
                                this.f5586P = byteBuffer;
                                this.f5587Q = i2;
                                t(j2);
                                if (!this.f5586P.hasRemaining()) {
                                    this.f5586P = null;
                                    this.f5587Q = 0;
                                    return true;
                                }
                                long jK6 = k();
                                if (nVar.f5542y != -9223372036854775807L) {
                                    nVar.f5518I.getClass();
                                    if (SystemClock.elapsedRealtime() - nVar.f5542y >= 200) {
                                        k.w("DefaultAudioSink", "Resetting stalled audio track");
                                        g();
                                        return true;
                                    }
                                }
                            } else if (f()) {
                                a(j2);
                                this.f5571A = null;
                                jP = w.P(j() - this.f5601d.f5459o, this.f5622t.f5546a.f4117D) + this.f5584N;
                                if (!this.f5582L) {
                                    xVar2 = this.f5620r;
                                    if (xVar2 != null) {
                                        xVar2.c(new i("Unexpected audio track timestamp discontinuity: expected " + jP + ", got " + j2));
                                    }
                                    this.f5582L = true;
                                }
                                if (this.f5582L) {
                                    if (f()) {
                                        long j6 = j2 - jP;
                                        this.f5584N += j6;
                                        this.f5582L = false;
                                        a(j2);
                                        xVar = this.f5620r;
                                        if (xVar != null) {
                                            ((y) xVar.f5631j).f5641V0 = true;
                                        }
                                    }
                                }
                                if (this.f5622t.f5548c == 0) {
                                    this.f5577G += (long) byteBuffer.remaining();
                                } else {
                                    this.f5578H = (((long) this.f5581K) * ((long) i2)) + this.f5578H;
                                }
                                this.f5586P = byteBuffer;
                                this.f5587Q = i2;
                                t(j2);
                                if (!this.f5586P.hasRemaining()) {
                                    this.f5586P = null;
                                    this.f5587Q = 0;
                                    return true;
                                }
                                long jK7 = k();
                                if (nVar.f5542y != -9223372036854775807L) {
                                    nVar.f5518I.getClass();
                                    if (SystemClock.elapsedRealtime() - nVar.f5542y >= 200) {
                                        k.w("DefaultAudioSink", "Resetting stalled audio track");
                                        g();
                                        return true;
                                    }
                                }
                            }
                        }
                        return true;
                    }
                    t(j2);
                    if (!this.f5586P.hasRemaining()) {
                        this.f5586P = null;
                        this.f5587Q = 0;
                        return true;
                    }
                    long jK8 = k();
                    if (nVar.f5542y != -9223372036854775807L && jK8 > 0) {
                        nVar.f5518I.getClass();
                        if (SystemClock.elapsedRealtime() - nVar.f5542y >= 200) {
                            k.w("DefaultAudioSink", "Resetting stalled audio track");
                            g();
                            return true;
                        }
                    }
                    return false;
                }
            } catch (j e2) {
                if (e2.f5493k) {
                    throw e2;
                }
                sVar.a(e2);
                return false;
            }
        } else if (f()) {
            p pVar3 = this.f5621s;
            p pVar4 = this.f5622t;
            pVar3.getClass();
            if (pVar4.f5548c == pVar3.f5548c && pVar4.f5552g == pVar3.f5552g && pVar4.f5550e == pVar3.f5550e && pVar4.f5551f == pVar3.f5551f && pVar4.f5549d == pVar3.f5549d && pVar4.f5555j == pVar3.f5555j && pVar4.f5556k == pVar3.f5556k) {
                this.f5622t = this.f5621s;
                this.f5621s = null;
                AudioTrack audioTrack3 = this.f5624v;
                if (audioTrack3 != null && p(audioTrack3) && this.f5622t.f5556k) {
                    if (this.f5624v.getPlayState() == 3) {
                        this.f5624v.setOffloadEndOfStream();
                        nVar.f5516G = true;
                        m mVar = nVar.f5523e;
                        if (mVar != null && (lVar = mVar.f5504a) != null) {
                            lVar.f5502f = true;
                        }
                    }
                    AudioTrack audioTrack4 = this.f5624v;
                    C0136n c0136n = this.f5622t.f5546a;
                    audioTrack4.setOffloadDelayPadding(c0136n.f4119F, c0136n.f4120G);
                    this.f5604e0 = true;
                }
            } else {
                s();
                if (!m()) {
                    g();
                }
            }
            a(j2);
            zO = o();
            sVar = this.f5615l;
            if (!zO) {
                sVar.f5563a = null;
                sVar.f5564b = -9223372036854775807L;
                sVar.f5565c = -9223372036854775807L;
                if (this.f5583M) {
                    this.f5584N = Math.max(0L, j2);
                    this.f5582L = false;
                    this.f5583M = false;
                    if (x()) {
                        v();
                    }
                    a(j2);
                    if (this.f5592V) {
                        r();
                    }
                }
                long jK9 = k();
                AudioTrack audioTrack5 = nVar.f5521c;
                audioTrack5.getClass();
                playState = audioTrack5.getPlayState();
                if (nVar.f5525g) {
                    if (playState == 2) {
                        nVar.f5532o = false;
                        return false;
                    }
                    if (playState == 1) {
                    }
                }
                z2 = nVar.f5532o;
                boolean zC3 = nVar.c(jK9);
                nVar.f5532o = zC3;
                if (z2) {
                    b bVar3 = nVar.f5519a;
                    i18 = nVar.f5522d;
                    jV = w.V(nVar.f5526h);
                    vVar = (v) bVar3.f2888k;
                    if (vVar.f5620r != null) {
                        jElapsedRealtime = SystemClock.elapsedRealtime() - vVar.f5600c0;
                        yVar = ((y) vVar.f5620r.f5631j).f5633M0;
                        handler = yVar.f2117a;
                        if (handler != null) {
                            handler.post(new g(yVar, i18, jV, jElapsedRealtime));
                        }
                    }
                }
                if (this.f5586P != null) {
                    if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    k.c(z3);
                    if (byteBuffer.hasRemaining()) {
                        pVar = this.f5622t;
                        if (pVar.f5548c != 0) {
                            i3 = pVar.f5552g;
                            if (i3 != 20) {
                                if ((byteBuffer.get(5) & 2) == 0) {
                                    i8 = 0;
                                } else {
                                    b2 = byteBuffer.get(26);
                                    i4 = 28;
                                    i5 = 28;
                                    while (i6 < b2) {
                                        i5 += byteBuffer.get(i6 + 27);
                                    }
                                    b3 = byteBuffer.get(i5 + 26);
                                    while (i7 < b3) {
                                        i4 += byteBuffer.get(i5 + 27 + i7);
                                    }
                                    i8 = i5 + i4;
                                }
                                i9 = byteBuffer.get(i8 + 26) + 27 + i8;
                                byte b10 = byteBuffer.get(i9);
                                if (byteBuffer.limit() - i9 > 1) {
                                    b4 = byteBuffer.get(i9 + 1);
                                } else {
                                    b4 = 0;
                                }
                                iL = (int) ((AbstractC0099b.l(b10, b4) * 48000) / 1000000);
                            } else if (i3 != 30) {
                                switch (i3) {
                                    case 5:
                                    case 6:
                                        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                                            iL = AbstractC0099b.f2299c[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
                                        } else {
                                            iL = 1536;
                                        }
                                        break;
                                    case 7:
                                    case 8:
                                        if (byteBuffer.getInt(0) != -233094848) {
                                            iL = 1024;
                                        } else {
                                            iL = 1024;
                                        }
                                        break;
                                    case 9:
                                        iReverseBytes = byteBuffer.getInt(byteBuffer.position());
                                        if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                            iReverseBytes = Integer.reverseBytes(iReverseBytes);
                                        }
                                        if ((iReverseBytes & (-2097152)) == -2097152) {
                                            i12 = -1;
                                        } else {
                                            i12 = -1;
                                        }
                                        if (i12 != -1) {
                                            throw new IllegalArgumentException();
                                        }
                                        iL = i12;
                                        break;
                                        break;
                                    case 10:
                                        iL = 1024;
                                        break;
                                    case 11:
                                    case 12:
                                        iL = 2048;
                                        break;
                                    default:
                                        c2 = 16;
                                        switch (i3) {
                                            case 14:
                                                iPosition = byteBuffer.position();
                                                iLimit = byteBuffer.limit() - 10;
                                                i15 = iPosition;
                                                while (true) {
                                                    if (i15 <= iLimit) {
                                                        iReverseBytes2 = byteBuffer.getInt(i15 + 4);
                                                        c3 = c2;
                                                        if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                                            iReverseBytes2 = Integer.reverseBytes(iReverseBytes2);
                                                        }
                                                        if ((iReverseBytes2 & (-2)) == -126718022) {
                                                            i16 = i15 - iPosition;
                                                        } else {
                                                            i15++;
                                                            c2 = c3;
                                                        }
                                                    } else {
                                                        i16 = -1;
                                                    }
                                                }
                                                if (i16 == -1) {
                                                    iL = 0;
                                                } else {
                                                    if ((byteBuffer.get(byteBuffer.position() + i16 + 7) & 255) == 187) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                    int iPosition7 = byteBuffer.position() + i16;
                                                    if (z4) {
                                                        i17 = 9;
                                                    } else {
                                                        i17 = 8;
                                                    }
                                                    iL = (40 << ((byteBuffer.get(iPosition7 + i17) >> 4) & 7)) * 16;
                                                }
                                                break;
                                            case 15:
                                                iL = 512;
                                                break;
                                            case 16:
                                                iL = 1024;
                                                break;
                                            case 17:
                                                byte[] bArr3 = new byte[16];
                                                int iPosition8 = byteBuffer.position();
                                                byteBuffer.get(bArr3);
                                                byteBuffer.position(iPosition8);
                                                iL = AbstractC0099b.o(new K(bArr3, 16)).f1981c;
                                                break;
                                            case 18:
                                                if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                                                    iL = AbstractC0099b.f2299c[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
                                                } else {
                                                    iL = 1536;
                                                }
                                                break;
                                            default:
                                                throw new IllegalStateException(z.h("Unexpected audio encoding: ", i3));
                                        }
                                        break;
                                }
                            } else if (byteBuffer.getInt(0) != -233094848) {
                                iL = 1024;
                            } else {
                                iL = 1024;
                            }
                            this.f5581K = iL;
                        }
                        if (this.f5571A == null) {
                            jP = w.P(j() - this.f5601d.f5459o, this.f5622t.f5546a.f4117D) + this.f5584N;
                            if (!this.f5582L) {
                                xVar2 = this.f5620r;
                                if (xVar2 != null) {
                                    xVar2.c(new i("Unexpected audio track timestamp discontinuity: expected " + jP + ", got " + j2));
                                }
                                this.f5582L = true;
                            }
                            if (this.f5582L) {
                                if (f()) {
                                    long j7 = j2 - jP;
                                    this.f5584N += j7;
                                    this.f5582L = false;
                                    a(j2);
                                    xVar = this.f5620r;
                                    if (xVar != null) {
                                        ((y) xVar.f5631j).f5641V0 = true;
                                    }
                                }
                            }
                            if (this.f5622t.f5548c == 0) {
                                this.f5577G += (long) byteBuffer.remaining();
                            } else {
                                this.f5578H = (((long) this.f5581K) * ((long) i2)) + this.f5578H;
                            }
                            this.f5586P = byteBuffer;
                            this.f5587Q = i2;
                            t(j2);
                            if (!this.f5586P.hasRemaining()) {
                                this.f5586P = null;
                                this.f5587Q = 0;
                                return true;
                            }
                            long jK10 = k();
                            if (nVar.f5542y != -9223372036854775807L) {
                                nVar.f5518I.getClass();
                                if (SystemClock.elapsedRealtime() - nVar.f5542y >= 200) {
                                    k.w("DefaultAudioSink", "Resetting stalled audio track");
                                    g();
                                    return true;
                                }
                            }
                        } else if (f()) {
                            a(j2);
                            this.f5571A = null;
                            jP = w.P(j() - this.f5601d.f5459o, this.f5622t.f5546a.f4117D) + this.f5584N;
                            if (!this.f5582L) {
                                xVar2 = this.f5620r;
                                if (xVar2 != null) {
                                    xVar2.c(new i("Unexpected audio track timestamp discontinuity: expected " + jP + ", got " + j2));
                                }
                                this.f5582L = true;
                            }
                            if (this.f5582L) {
                                if (f()) {
                                    long j8 = j2 - jP;
                                    this.f5584N += j8;
                                    this.f5582L = false;
                                    a(j2);
                                    xVar = this.f5620r;
                                    if (xVar != null) {
                                        ((y) xVar.f5631j).f5641V0 = true;
                                    }
                                }
                            }
                            if (this.f5622t.f5548c == 0) {
                                this.f5577G += (long) byteBuffer.remaining();
                            } else {
                                this.f5578H = (((long) this.f5581K) * ((long) i2)) + this.f5578H;
                            }
                            this.f5586P = byteBuffer;
                            this.f5587Q = i2;
                            t(j2);
                            if (!this.f5586P.hasRemaining()) {
                                this.f5586P = null;
                                this.f5587Q = 0;
                                return true;
                            }
                            long jK11 = k();
                            if (nVar.f5542y != -9223372036854775807L) {
                                nVar.f5518I.getClass();
                                if (SystemClock.elapsedRealtime() - nVar.f5542y >= 200) {
                                    k.w("DefaultAudioSink", "Resetting stalled audio track");
                                    g();
                                    return true;
                                }
                            }
                        }
                    }
                    return true;
                }
                t(j2);
                if (!this.f5586P.hasRemaining()) {
                    this.f5586P = null;
                    this.f5587Q = 0;
                    return true;
                }
                long jK12 = k();
                if (nVar.f5542y != -9223372036854775807L) {
                    nVar.f5518I.getClass();
                    if (SystemClock.elapsedRealtime() - nVar.f5542y >= 200) {
                        k.w("DefaultAudioSink", "Resetting stalled audio track");
                        g();
                        return true;
                    }
                }
                return false;
            }
            if (n()) {
                sVar.f5563a = null;
                sVar.f5564b = -9223372036854775807L;
                sVar.f5565c = -9223372036854775807L;
                if (this.f5583M) {
                    this.f5584N = Math.max(0L, j2);
                    this.f5582L = false;
                    this.f5583M = false;
                    if (x()) {
                        v();
                    }
                    a(j2);
                    if (this.f5592V) {
                        r();
                    }
                }
                long jK13 = k();
                AudioTrack audioTrack6 = nVar.f5521c;
                audioTrack6.getClass();
                playState = audioTrack6.getPlayState();
                if (nVar.f5525g) {
                    if (playState == 2) {
                        nVar.f5532o = false;
                        return false;
                    }
                    if (playState == 1) {
                    }
                }
                z2 = nVar.f5532o;
                boolean zC4 = nVar.c(jK13);
                nVar.f5532o = zC4;
                if (z2) {
                    b bVar4 = nVar.f5519a;
                    i18 = nVar.f5522d;
                    jV = w.V(nVar.f5526h);
                    vVar = (v) bVar4.f2888k;
                    if (vVar.f5620r != null) {
                        jElapsedRealtime = SystemClock.elapsedRealtime() - vVar.f5600c0;
                        yVar = ((y) vVar.f5620r.f5631j).f5633M0;
                        handler = yVar.f2117a;
                        if (handler != null) {
                            handler.post(new g(yVar, i18, jV, jElapsedRealtime));
                        }
                    }
                }
                if (this.f5586P != null) {
                    if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    k.c(z3);
                    if (byteBuffer.hasRemaining()) {
                        pVar = this.f5622t;
                        if (pVar.f5548c != 0) {
                            i3 = pVar.f5552g;
                            if (i3 != 20) {
                                if ((byteBuffer.get(5) & 2) == 0) {
                                    i8 = 0;
                                } else {
                                    b2 = byteBuffer.get(26);
                                    i4 = 28;
                                    i5 = 28;
                                    while (i6 < b2) {
                                        i5 += byteBuffer.get(i6 + 27);
                                    }
                                    b3 = byteBuffer.get(i5 + 26);
                                    while (i7 < b3) {
                                        i4 += byteBuffer.get(i5 + 27 + i7);
                                    }
                                    i8 = i5 + i4;
                                }
                                i9 = byteBuffer.get(i8 + 26) + 27 + i8;
                                byte b11 = byteBuffer.get(i9);
                                if (byteBuffer.limit() - i9 > 1) {
                                    b4 = byteBuffer.get(i9 + 1);
                                } else {
                                    b4 = 0;
                                }
                                iL = (int) ((AbstractC0099b.l(b11, b4) * 48000) / 1000000);
                            } else if (i3 != 30) {
                                switch (i3) {
                                    case 5:
                                    case 6:
                                        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                                            iL = AbstractC0099b.f2299c[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
                                        } else {
                                            iL = 1536;
                                        }
                                        break;
                                    case 7:
                                    case 8:
                                        if (byteBuffer.getInt(0) != -233094848) {
                                            iL = 1024;
                                        } else {
                                            iL = 1024;
                                        }
                                        break;
                                    case 9:
                                        iReverseBytes = byteBuffer.getInt(byteBuffer.position());
                                        if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                            iReverseBytes = Integer.reverseBytes(iReverseBytes);
                                        }
                                        if ((iReverseBytes & (-2097152)) == -2097152) {
                                            i12 = -1;
                                        } else {
                                            i12 = -1;
                                        }
                                        if (i12 != -1) {
                                            throw new IllegalArgumentException();
                                        }
                                        iL = i12;
                                        break;
                                        break;
                                    case 10:
                                        iL = 1024;
                                        break;
                                    case 11:
                                    case 12:
                                        iL = 2048;
                                        break;
                                    default:
                                        c2 = 16;
                                        switch (i3) {
                                            case 14:
                                                iPosition = byteBuffer.position();
                                                iLimit = byteBuffer.limit() - 10;
                                                i15 = iPosition;
                                                while (true) {
                                                    if (i15 <= iLimit) {
                                                        iReverseBytes2 = byteBuffer.getInt(i15 + 4);
                                                        c3 = c2;
                                                        if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                                            iReverseBytes2 = Integer.reverseBytes(iReverseBytes2);
                                                        }
                                                        if ((iReverseBytes2 & (-2)) == -126718022) {
                                                            i16 = i15 - iPosition;
                                                        } else {
                                                            i15++;
                                                            c2 = c3;
                                                        }
                                                    } else {
                                                        i16 = -1;
                                                    }
                                                }
                                                if (i16 == -1) {
                                                    iL = 0;
                                                } else {
                                                    if ((byteBuffer.get(byteBuffer.position() + i16 + 7) & 255) == 187) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                    int iPosition9 = byteBuffer.position() + i16;
                                                    if (z4) {
                                                        i17 = 9;
                                                    } else {
                                                        i17 = 8;
                                                    }
                                                    iL = (40 << ((byteBuffer.get(iPosition9 + i17) >> 4) & 7)) * 16;
                                                }
                                                break;
                                            case 15:
                                                iL = 512;
                                                break;
                                            case 16:
                                                iL = 1024;
                                                break;
                                            case 17:
                                                byte[] bArr4 = new byte[16];
                                                int iPosition10 = byteBuffer.position();
                                                byteBuffer.get(bArr4);
                                                byteBuffer.position(iPosition10);
                                                iL = AbstractC0099b.o(new K(bArr4, 16)).f1981c;
                                                break;
                                            case 18:
                                                if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                                                    iL = AbstractC0099b.f2299c[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
                                                } else {
                                                    iL = 1536;
                                                }
                                                break;
                                            default:
                                                throw new IllegalStateException(z.h("Unexpected audio encoding: ", i3));
                                        }
                                        break;
                                }
                            } else if (byteBuffer.getInt(0) != -233094848) {
                                iL = 1024;
                            } else {
                                iL = 1024;
                            }
                            this.f5581K = iL;
                        }
                        if (this.f5571A == null) {
                            jP = w.P(j() - this.f5601d.f5459o, this.f5622t.f5546a.f4117D) + this.f5584N;
                            if (!this.f5582L) {
                                xVar2 = this.f5620r;
                                if (xVar2 != null) {
                                    xVar2.c(new i("Unexpected audio track timestamp discontinuity: expected " + jP + ", got " + j2));
                                }
                                this.f5582L = true;
                            }
                            if (this.f5582L) {
                                if (f()) {
                                    long j9 = j2 - jP;
                                    this.f5584N += j9;
                                    this.f5582L = false;
                                    a(j2);
                                    xVar = this.f5620r;
                                    if (xVar != null) {
                                        ((y) xVar.f5631j).f5641V0 = true;
                                    }
                                }
                            }
                            if (this.f5622t.f5548c == 0) {
                                this.f5577G += (long) byteBuffer.remaining();
                            } else {
                                this.f5578H = (((long) this.f5581K) * ((long) i2)) + this.f5578H;
                            }
                            this.f5586P = byteBuffer;
                            this.f5587Q = i2;
                            t(j2);
                            if (!this.f5586P.hasRemaining()) {
                                this.f5586P = null;
                                this.f5587Q = 0;
                                return true;
                            }
                            long jK14 = k();
                            if (nVar.f5542y != -9223372036854775807L) {
                                nVar.f5518I.getClass();
                                if (SystemClock.elapsedRealtime() - nVar.f5542y >= 200) {
                                    k.w("DefaultAudioSink", "Resetting stalled audio track");
                                    g();
                                    return true;
                                }
                            }
                        } else if (f()) {
                            a(j2);
                            this.f5571A = null;
                            jP = w.P(j() - this.f5601d.f5459o, this.f5622t.f5546a.f4117D) + this.f5584N;
                            if (!this.f5582L) {
                                xVar2 = this.f5620r;
                                if (xVar2 != null) {
                                    xVar2.c(new i("Unexpected audio track timestamp discontinuity: expected " + jP + ", got " + j2));
                                }
                                this.f5582L = true;
                            }
                            if (this.f5582L) {
                                if (f()) {
                                    long j10 = j2 - jP;
                                    this.f5584N += j10;
                                    this.f5582L = false;
                                    a(j2);
                                    xVar = this.f5620r;
                                    if (xVar != null) {
                                        ((y) xVar.f5631j).f5641V0 = true;
                                    }
                                }
                            }
                            if (this.f5622t.f5548c == 0) {
                                this.f5577G += (long) byteBuffer.remaining();
                            } else {
                                this.f5578H = (((long) this.f5581K) * ((long) i2)) + this.f5578H;
                            }
                            this.f5586P = byteBuffer;
                            this.f5587Q = i2;
                            t(j2);
                            if (!this.f5586P.hasRemaining()) {
                                this.f5586P = null;
                                this.f5587Q = 0;
                                return true;
                            }
                            long jK15 = k();
                            if (nVar.f5542y != -9223372036854775807L) {
                                nVar.f5518I.getClass();
                                if (SystemClock.elapsedRealtime() - nVar.f5542y >= 200) {
                                    k.w("DefaultAudioSink", "Resetting stalled audio track");
                                    g();
                                    return true;
                                }
                            }
                        }
                    }
                    return true;
                }
                t(j2);
                if (!this.f5586P.hasRemaining()) {
                    this.f5586P = null;
                    this.f5587Q = 0;
                    return true;
                }
                long jK16 = k();
                if (nVar.f5542y != -9223372036854775807L) {
                    nVar.f5518I.getClass();
                    if (SystemClock.elapsedRealtime() - nVar.f5542y >= 200) {
                        k.w("DefaultAudioSink", "Resetting stalled audio track");
                        g();
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public final boolean m() {
        if (o()) {
            return !(w.f4543a >= 29 && this.f5624v.isOffloadedPlayback() && this.f5591U) && this.f5607g.c(k());
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:80:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:91:? A[SYNTHETIC] */
    public final boolean n() throws j {
        AudioTrack audioTrackC;
        e eVar;
        j jVar;
        boolean z2;
        s sVar = this.f5615l;
        if (sVar.f5563a != null) {
            synchronized (f5568j0) {
                z2 = f5570l0 > 0;
            }
            if (z2 || SystemClock.elapsedRealtime() < sVar.f5565c) {
                return false;
            }
        }
        try {
            p pVar = this.f5622t;
            pVar.getClass();
            audioTrackC = c(pVar);
        } catch (j e2) {
            p pVar2 = this.f5622t;
            if (pVar2.f5553h > 1000000) {
                p pVar3 = new p(pVar2.f5546a, pVar2.f5547b, pVar2.f5548c, pVar2.f5549d, pVar2.f5550e, pVar2.f5551f, pVar2.f5552g, 1000000, pVar2.f5554i, pVar2.f5555j, pVar2.f5556k, pVar2.f5557l);
                try {
                    audioTrackC = c(pVar3);
                    this.f5622t = pVar3;
                } catch (j e3) {
                    e2.addSuppressed(e3);
                    if (this.f5622t.f5548c == 1) {
                        throw e2;
                    }
                    this.f5602d0 = true;
                    throw e2;
                }
            }
            if (this.f5622t.f5548c == 1) {
                throw e2;
            }
            this.f5602d0 = true;
            throw e2;
        }
        this.f5624v = audioTrackC;
        if (p(audioTrackC)) {
            AudioTrack audioTrack = this.f5624v;
            if (this.f5614k == null) {
                p pVar4 = new p();
                pVar4.f340l = this;
                pVar4.f338j = new Handler(Looper.myLooper());
                pVar4.f339k = new u(pVar4);
                this.f5614k = pVar4;
            }
            p pVar5 = this.f5614k;
            Handler handler = (Handler) pVar5.f338j;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new t(handler), (u) pVar5.f339k);
            p pVar6 = this.f5622t;
            if (pVar6.f5556k) {
                AudioTrack audioTrack2 = this.f5624v;
                C0136n c0136n = pVar6.f5546a;
                audioTrack2.setOffloadDelayPadding(c0136n.f4119F, c0136n.f4120G);
            }
        }
        int i2 = w.f4543a;
        if (i2 >= 31 && (jVar = this.f5619q) != null) {
            AudioTrack audioTrack3 = this.f5624v;
            w.i iVar = jVar.f5373b;
            iVar.getClass();
            LogSessionId logSessionId = iVar.f5371a;
            LogSessionId unused = LogSessionId.LOG_SESSION_ID_NONE;
            if (!logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                audioTrack3.setLogSessionId(logSessionId);
            }
        }
        this.f5593X = this.f5624v.getAudioSessionId();
        n nVar = this.f5607g;
        AudioTrack audioTrack4 = this.f5624v;
        p pVar7 = this.f5622t;
        boolean z3 = pVar7.f5548c == 2;
        int i3 = pVar7.f5552g;
        int i4 = pVar7.f5549d;
        int i5 = pVar7.f5553h;
        nVar.f5521c = audioTrack4;
        nVar.f5522d = i5;
        nVar.f5523e = new m(audioTrack4);
        nVar.f5524f = audioTrack4.getSampleRate();
        nVar.f5525g = z3 && i2 < 23 && (i3 == 5 || i3 == 6);
        boolean zF = w.F(i3);
        nVar.f5533p = zF;
        nVar.f5526h = zF ? w.P(i5 / i4, nVar.f5524f) : -9223372036854775807L;
        nVar.f5536s = 0L;
        nVar.f5537t = 0L;
        nVar.f5516G = false;
        nVar.f5517H = 0L;
        nVar.f5538u = 0L;
        nVar.f5532o = false;
        nVar.f5541x = -9223372036854775807L;
        nVar.f5542y = -9223372036854775807L;
        nVar.f5534q = 0L;
        nVar.f5531n = 0L;
        nVar.f5527i = 1.0f;
        if (o()) {
            this.f5624v.setVolume(this.f5585O);
        }
        this.f5594Y.getClass();
        b bVar = this.f5595Z;
        if (bVar != null && i2 >= 23) {
            this.f5624v.setPreferredDevice((AudioDeviceInfo) bVar.f2888k);
            e eVar2 = this.f5626x;
            if (eVar2 != null) {
                eVar2.b((AudioDeviceInfo) this.f5595Z.f2888k);
            }
        }
        if (i2 >= 24 && (eVar = this.f5626x) != null) {
            AudioTrack audioTrack5 = this.f5624v;
            final p pVar8 = new p();
            pVar8.f338j = audioTrack5;
            pVar8.f339k = eVar;
            pVar8.f340l = new AudioRouting.OnRoutingChangedListener() { // from class: x.r
                @Override // android.media.AudioRouting.OnRoutingChangedListener
                public final void onRoutingChanged(AudioRouting audioRouting) {
                    p pVar9 = pVar8;
                    if (((r) pVar9.f340l) == null || audioRouting.getRoutedDevice() == null) {
                        return;
                    }
                    ((e) pVar9.f339k).b(audioRouting.getRoutedDevice());
                }
            };
            audioTrack5.addOnRoutingChangedListener((r) pVar8.f340l, new Handler(Looper.myLooper()));
            this.f5627y = pVar8;
        }
        this.f5583M = true;
        x xVar = this.f5620r;
        if (xVar != null) {
            C0101d c0101dA = this.f5622t.a();
            y yVar = ((y) xVar.f5631j).f5633M0;
            Handler handler2 = yVar.f2117a;
            if (handler2 != null) {
                handler2.post(new g(yVar, c0101dA, 1));
            }
        }
        return true;
    }

    public final boolean o() {
        return this.f5624v != null;
    }

    public final void q() {
        Context context;
        C0175b c0175bB;
        C0176c c0176c;
        if (this.f5626x != null || (context = this.f5596a) == null) {
            return;
        }
        this.f5606f0 = Looper.myLooper();
        e eVar = new e(context, new E.w(this, 24), this.f5628z, this.f5595Z);
        this.f5626x = eVar;
        if (eVar.f5482j) {
            c0175bB = eVar.f5479g;
            c0175bB.getClass();
        } else {
            eVar.f5482j = true;
            d dVar = eVar.f5478f;
            if (dVar != null) {
                dVar.f5470a.registerContentObserver(dVar.f5471b, false, dVar);
            }
            int i2 = w.f4543a;
            Handler handler = eVar.f5475c;
            Context context2 = eVar.f5473a;
            if (i2 >= 23 && (c0176c = eVar.f5476d) != null) {
                AudioManager audioManager = (AudioManager) context2.getSystemService("audio");
                audioManager.getClass();
                audioManager.registerAudioDeviceCallback(c0176c, handler);
            }
            c0175bB = C0175b.b(context2, context2.registerReceiver(eVar.f5477e, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), eVar.f5481i, eVar.f5480h);
            eVar.f5479g = c0175bB;
        }
        this.f5625w = c0175bB;
    }

    public final void r() {
        this.f5592V = true;
        if (o()) {
            n nVar = this.f5607g;
            if (nVar.f5541x != -9223372036854775807L) {
                nVar.f5518I.getClass();
                nVar.f5541x = w.J(SystemClock.elapsedRealtime());
            }
            m mVar = nVar.f5523e;
            mVar.getClass();
            mVar.a();
            this.f5624v.play();
        }
    }

    public final void s() {
        if (this.f5590T) {
            return;
        }
        this.f5590T = true;
        long jK = k();
        n nVar = this.f5607g;
        nVar.f5543z = nVar.b();
        nVar.f5518I.getClass();
        nVar.f5541x = w.J(SystemClock.elapsedRealtime());
        nVar.f5510A = jK;
        if (p(this.f5624v)) {
            this.f5591U = false;
        }
        this.f5624v.stop();
        this.f5576F = 0;
    }

    public final void t(long j2) throws k {
        ByteBuffer byteBuffer;
        e(j2);
        if (this.f5588R != null) {
            return;
        }
        if (!this.f5623u.d()) {
            ByteBuffer byteBuffer2 = this.f5586P;
            if (byteBuffer2 != null) {
                w(byteBuffer2);
                e(j2);
                return;
            }
            return;
        }
        while (!this.f5623u.c()) {
            do {
                a aVar = this.f5623u;
                if (aVar.d()) {
                    ByteBuffer byteBuffer3 = aVar.f4288c[aVar.b()];
                    if (byteBuffer3.hasRemaining()) {
                        byteBuffer = byteBuffer3;
                    } else {
                        aVar.e(d.f4295a);
                        byteBuffer = aVar.f4288c[aVar.b()];
                    }
                } else {
                    byteBuffer = d.f4295a;
                }
                if (byteBuffer.hasRemaining()) {
                    w(byteBuffer);
                    e(j2);
                } else {
                    ByteBuffer byteBuffer4 = this.f5586P;
                    if (byteBuffer4 == null || !byteBuffer4.hasRemaining()) {
                        return;
                    }
                    a aVar2 = this.f5623u;
                    ByteBuffer byteBuffer5 = this.f5586P;
                    if (aVar2.d() && !aVar2.f4289d) {
                        aVar2.e(byteBuffer5);
                    }
                }
            } while (this.f5588R == null);
            return;
        }
    }

    public final void u() {
        g();
        G gListIterator = this.f5603e.listIterator(0);
        while (gListIterator.hasNext()) {
            ((d) gListIterator.next()).reset();
        }
        G gListIterator2 = this.f5605f.listIterator(0);
        while (gListIterator2.hasNext()) {
            ((d) gListIterator2.next()).reset();
        }
        a aVar = this.f5623u;
        if (aVar != null) {
            I i2 = aVar.f4286a;
            for (int i3 = 0; i3 < i2.size(); i3++) {
                d dVar = (d) i2.get(i3);
                dVar.flush();
                dVar.reset();
            }
            aVar.f4288c = new ByteBuffer[0];
            p040p.b bVar = p040p.b.f4290e;
            aVar.f4289d = false;
        }
        this.f5592V = false;
        this.f5602d0 = false;
    }

    public final void v() {
        if (o()) {
            try {
                this.f5624v.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(this.f5573C.f3952a).setPitch(this.f5573C.f3953b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e2) {
                k.x("DefaultAudioSink", "Failed to set playback params", e2);
            }
            F f2 = new F(this.f5624v.getPlaybackParams().getSpeed(), this.f5624v.getPlaybackParams().getPitch());
            this.f5573C = f2;
            float f3 = f2.f3952a;
            n nVar = this.f5607g;
            nVar.f5527i = f3;
            m mVar = nVar.f5523e;
            if (mVar != null) {
                mVar.a();
            }
            nVar.d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0038  */
    /* JADX WARN: Code duplicated, block: B:47:0x0141  */
    /* JADX WARN: Code duplicated, block: B:49:0x0144  */
    /* JADX WARN: Code duplicated, block: B:51:0x0147 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0149  */
    /* JADX WARN: Code duplicated, block: B:54:0x014d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0151  */
    /* JADX WARN: Code duplicated, block: B:58:0x0155  */
    /* JADX WARN: Code duplicated, block: B:60:0x0159  */
    /* JADX WARN: Code duplicated, block: B:63:0x0177  */
    /* JADX WARN: Code duplicated, block: B:64:0x018a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0197  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:69:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:81:0x0171 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x01ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0057 A[SYNTHETIC] */
    public final void w(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferOrder;
        int i2;
        byte b2;
        int i3;
        int i4;
        int i5;
        k.g(this.f5588R == null);
        if (byteBuffer.hasRemaining()) {
            if (this.f5622t.f5548c != 0) {
                byteBufferOrder = byteBuffer;
            } else {
                int iR = (int) w.R(w.J(20L), this.f5622t.f5550e, 1000000L, RoundingMode.UP);
                long jK = k();
                long j2 = iR;
                if (jK >= j2) {
                    byteBufferOrder = byteBuffer;
                } else {
                    p pVar = this.f5622t;
                    int i6 = pVar.f5552g;
                    int i7 = pVar.f5549d;
                    int i8 = (int) jK;
                    byteBufferOrder = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int iPosition = byteBuffer.position();
                    while (byteBuffer.hasRemaining() && i8 < iR) {
                        if (i6 != 2) {
                            if (i6 == 3) {
                                i4 = (byteBuffer.get() & 255) << 24;
                            } else if (i6 == 4) {
                                float fH = w.h(byteBuffer.getFloat(), -1.0f, 1.0f);
                                i4 = (int) (fH < 0.0f ? (-fH) * (-2.1474836E9f) : fH * 2.1474836E9f);
                            } else if (i6 != 21) {
                                if (i6 == 22) {
                                    i2 = (byteBuffer.get() & 255) | ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
                                    b2 = byteBuffer.get();
                                } else if (i6 == 268435456) {
                                    i2 = (byteBuffer.get() & 255) << 24;
                                    i3 = (byteBuffer.get() & 255) << 16;
                                } else if (i6 == 1342177280) {
                                    i2 = ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16);
                                    i3 = (byteBuffer.get() & 255) << 8;
                                } else {
                                    if (i6 != 1610612736) {
                                        throw new IllegalStateException();
                                    }
                                    i2 = ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16) | ((byteBuffer.get() & 255) << 8);
                                    i3 = byteBuffer.get() & 255;
                                }
                                i4 = i2 | i3;
                            } else {
                                i2 = ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
                                b2 = byteBuffer.get();
                            }
                            i5 = (int) ((((long) i4) * ((long) i8)) / j2);
                            if (i6 != 2) {
                                byteBufferOrder.put((byte) (i5 >> 16));
                                byteBufferOrder.put((byte) (i5 >> 24));
                            } else if (i6 != 3) {
                                byteBufferOrder.put((byte) (i5 >> 24));
                            } else if (i6 != 4) {
                                if (i6 != 21) {
                                    byteBufferOrder.put((byte) (i5 >> 8));
                                    byteBufferOrder.put((byte) (i5 >> 16));
                                    byteBufferOrder.put((byte) (i5 >> 24));
                                } else if (i6 != 22) {
                                    byteBufferOrder.put((byte) i5);
                                    byteBufferOrder.put((byte) (i5 >> 8));
                                    byteBufferOrder.put((byte) (i5 >> 16));
                                    byteBufferOrder.put((byte) (i5 >> 24));
                                } else if (i6 != 268435456) {
                                    byteBufferOrder.put((byte) (i5 >> 24));
                                    byteBufferOrder.put((byte) (i5 >> 16));
                                } else if (i6 != 1342177280) {
                                    byteBufferOrder.put((byte) (i5 >> 24));
                                    byteBufferOrder.put((byte) (i5 >> 16));
                                    byteBufferOrder.put((byte) (i5 >> 8));
                                } else {
                                    if (i6 == 1610612736) {
                                        throw new IllegalStateException();
                                    }
                                    byteBufferOrder.put((byte) (i5 >> 24));
                                    byteBufferOrder.put((byte) (i5 >> 16));
                                    byteBufferOrder.put((byte) (i5 >> 8));
                                    byteBufferOrder.put((byte) i5);
                                }
                            } else if (i5 < 0) {
                                byteBufferOrder.putFloat((-i5) / (-2.1474836E9f));
                            } else {
                                byteBufferOrder.putFloat(i5 / 2.1474836E9f);
                            }
                            if (byteBuffer.position() == iPosition + i7) {
                                i8++;
                                iPosition = byteBuffer.position();
                            }
                        } else {
                            i2 = (byteBuffer.get() & 255) << 16;
                            b2 = byteBuffer.get();
                        }
                        i3 = (b2 & 255) << 24;
                        i4 = i2 | i3;
                        i5 = (int) ((((long) i4) * ((long) i8)) / j2);
                        if (i6 != 2) {
                            byteBufferOrder.put((byte) (i5 >> 16));
                            byteBufferOrder.put((byte) (i5 >> 24));
                        } else if (i6 != 3) {
                            byteBufferOrder.put((byte) (i5 >> 24));
                        } else if (i6 != 4) {
                            if (i6 != 21) {
                                byteBufferOrder.put((byte) (i5 >> 8));
                                byteBufferOrder.put((byte) (i5 >> 16));
                                byteBufferOrder.put((byte) (i5 >> 24));
                            } else if (i6 != 22) {
                                byteBufferOrder.put((byte) i5);
                                byteBufferOrder.put((byte) (i5 >> 8));
                                byteBufferOrder.put((byte) (i5 >> 16));
                                byteBufferOrder.put((byte) (i5 >> 24));
                            } else if (i6 != 268435456) {
                                byteBufferOrder.put((byte) (i5 >> 24));
                                byteBufferOrder.put((byte) (i5 >> 16));
                            } else if (i6 != 1342177280) {
                                byteBufferOrder.put((byte) (i5 >> 24));
                                byteBufferOrder.put((byte) (i5 >> 16));
                                byteBufferOrder.put((byte) (i5 >> 8));
                            } else {
                                if (i6 == 1610612736) {
                                    throw new IllegalStateException();
                                }
                                byteBufferOrder.put((byte) (i5 >> 24));
                                byteBufferOrder.put((byte) (i5 >> 16));
                                byteBufferOrder.put((byte) (i5 >> 8));
                                byteBufferOrder.put((byte) i5);
                            }
                        } else if (i5 < 0) {
                            byteBufferOrder.putFloat((-i5) / (-2.1474836E9f));
                        } else {
                            byteBufferOrder.putFloat(i5 / 2.1474836E9f);
                        }
                        if (byteBuffer.position() == iPosition + i7) {
                            i8++;
                            iPosition = byteBuffer.position();
                        }
                    }
                    byteBufferOrder.put(byteBuffer);
                    byteBufferOrder.flip();
                }
            }
            this.f5588R = byteBufferOrder;
        }
    }

    public final boolean x() {
        p pVar = this.f5622t;
        return pVar != null && pVar.f5555j && w.f4543a >= 23;
    }
}
