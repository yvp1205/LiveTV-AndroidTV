package I;

import B.z;
import H.C0014j;
import H.C0018n;
import T.I;
import T.q;
import java.util.Locale;
import p037o.C0135m;
import p037o.C0136n;
import p044r.o;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class k implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0018n f965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public I f966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f967c = -9223372036854775807L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f968d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f969e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f970f = -9223372036854775807L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f971g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f972h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f973i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f974j;

    public k(C0018n c0018n) {
        this.f965a = c0018n;
    }

    @Override // I.i
    public final void a(long j2, long j3) {
        this.f967c = j2;
        this.f969e = -1;
        this.f971g = j3;
    }

    @Override // I.i
    public final void b(long j2) {
        p044r.k.g(this.f967c == -9223372036854775807L);
        this.f967c = j2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // I.i
    public final void c(o oVar, long j2, int i2, boolean z2) {
        p044r.k.h(this.f966b);
        int iU = oVar.u();
        if ((iU & 16) == 16 && (iU & 7) == 0) {
            if (this.f972h && this.f969e > 0) {
                I i3 = this.f966b;
                i3.getClass();
                i3.d(this.f970f, this.f973i ? 1 : 0, this.f969e, 0, null);
                this.f969e = -1;
                this.f970f = -9223372036854775807L;
                this.f972h = false;
            }
            this.f972h = true;
        } else {
            if (!this.f972h) {
                p044r.k.w("RtpVP8Reader", "RTP packet is not the start of a new VP8 partition, skipping.");
                return;
            }
            int iA = C0014j.a(this.f968d);
            if (i2 < iA) {
                int i4 = w.f4543a;
                Locale locale = Locale.US;
                p044r.k.w("RtpVP8Reader", "Received RTP packet with unexpected sequence number. Expected: " + iA + "; received: " + i2 + ". Dropping packet.");
                return;
            }
        }
        if ((iU & 128) != 0) {
            int iU2 = oVar.u();
            if ((iU2 & 128) != 0 && (oVar.u() & 128) != 0) {
                oVar.H(1);
            }
            if ((iU2 & 64) != 0) {
                oVar.H(1);
            }
            if ((iU2 & 32) != 0 || (iU2 & 16) != 0) {
                oVar.H(1);
            }
        }
        if (this.f969e == -1 && this.f972h) {
            this.f973i = (oVar.e() & 1) == 0;
        }
        if (!this.f974j) {
            int i5 = oVar.f4529b;
            oVar.G(i5 + 6);
            int iN = oVar.n() & 16383;
            int iN2 = oVar.n() & 16383;
            oVar.G(i5);
            C0136n c0136n = this.f965a.f796c;
            if (iN != c0136n.f4146u || iN2 != c0136n.f4147v) {
                I i6 = this.f966b;
                C0135m c0135mA = c0136n.a();
                c0135mA.f4107t = iN;
                c0135mA.f4108u = iN2;
                z.p(c0135mA, i6);
            }
            this.f974j = true;
        }
        int iA2 = oVar.a();
        this.f966b.c(oVar, iA2, 0);
        int i7 = this.f969e;
        if (i7 == -1) {
            this.f969e = iA2;
        } else {
            this.f969e = i7 + iA2;
        }
        this.f970f = p000a.a.T(this.f971g, j2, this.f967c, 90000);
        if (z2) {
            I i8 = this.f966b;
            i8.getClass();
            i8.d(this.f970f, this.f973i ? 1 : 0, this.f969e, 0, null);
            this.f969e = -1;
            this.f970f = -9223372036854775807L;
            this.f972h = false;
        }
        this.f968d = i2;
    }

    @Override // I.i
    public final void d(q qVar, int i2) {
        I iE = qVar.E(i2, 2);
        this.f966b = iE;
        iE.a(this.f965a.f796c);
    }
}
