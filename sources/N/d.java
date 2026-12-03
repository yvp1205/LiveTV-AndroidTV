package N;

import B.z;
import E.w;
import L.c0;
import S0.F;
import S0.I;
import S0.Z;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Objects;
import p031l1.n;
import p037o.C;
import p037o.C0136n;
import p042q0.e;
import p042q0.i;
import p042q0.l;
import p044r.k;
import p050u.f;
import p052v.A;
import p052v.AbstractC0154f;

/* JADX INFO: loaded from: classes.dex */
public final class d extends AbstractC0154f implements Handler.Callback {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final p028k1.c f1595A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final f f1596B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public a f1597C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final c f1598D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f1599E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f1600F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public e f1601G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public i f1602H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public p042q0.c f1603I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public p042q0.c f1604J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f1605K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final Handler f1606L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final A f1607M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final n f1608N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public boolean f1609O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f1610P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public C0136n f1611Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public long f1612R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public long f1613S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public IOException f1614T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(A a2, Looper looper) {
        super(3);
        A.c cVar = c.f1594e;
        this.f1607M = a2;
        this.f1606L = looper == null ? null : new Handler(looper, this);
        this.f1598D = cVar;
        this.f1595A = new p028k1.c(3);
        this.f1596B = new f(1);
        this.f1608N = new n();
        this.f1613S = -9223372036854775807L;
        this.f1612R = -9223372036854775807L;
    }

    @Override // p052v.AbstractC0154f
    public final int B(C0136n c0136n) {
        boolean zEquals = Objects.equals(c0136n.f4139n, "application/x-media3-cues");
        String str = c0136n.f4139n;
        if (!zEquals) {
            A.c cVar = (A.c) this.f1598D;
            cVar.getClass();
            if (!((p028k1.c) cVar.f1k).a(c0136n) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return C.k(str) ? AbstractC0154f.f(1, 0, 0, 0) : AbstractC0154f.f(0, 0, 0, 0);
            }
        }
        return AbstractC0154f.f(c0136n.f4125L == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void D() {
        k.f("Legacy decoding is disabled, can't handle " + this.f1611Q.f4139n + " samples (expected application/x-media3-cues).", Objects.equals(this.f1611Q.f4139n, "application/cea-608") || Objects.equals(this.f1611Q.f4139n, "application/x-mp4-cea-608") || Objects.equals(this.f1611Q.f4139n, "application/cea-708"));
    }

    public final long E() {
        if (this.f1605K == -1) {
            return Long.MAX_VALUE;
        }
        this.f1603I.getClass();
        if (this.f1605K >= this.f1603I.f()) {
            return Long.MAX_VALUE;
        }
        return this.f1603I.d(this.f1605K);
    }

    public final long F(long j2) {
        k.g(j2 != -9223372036854775807L);
        return j2 - this.f5183t;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0050  */
    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:27:0x0075  */
    public final void G() {
        e bVar;
        byte b2 = 1;
        this.f1599E = true;
        C0136n c0136n = this.f1611Q;
        c0136n.getClass();
        p028k1.c cVar = (p028k1.c) ((A.c) this.f1598D).f1k;
        String str = c0136n.f4139n;
        int i2 = c0136n.f4121H;
        if (str != null) {
            switch (str.hashCode()) {
                case 930165504:
                    b2 = !str.equals("application/x-mp4-cea-608") ? (byte) -1 : (byte) 0;
                    break;
                case 1566015601:
                    if (!str.equals("application/cea-608")) {
                        b2 = -1;
                    }
                    break;
                case 1566016562:
                    b2 = !str.equals("application/cea-708") ? (byte) -1 : (byte) 2;
                    break;
                default:
                    b2 = -1;
                    break;
            }
            switch (b2) {
                case 0:
                case 1:
                    bVar = new p045r0.c(str, i2);
                    break;
                case 2:
                    bVar = new p045r0.f(i2, c0136n.f4142q);
                    break;
                default:
                    if (cVar.a(c0136n)) {
                        throw new IllegalArgumentException(z.i("Attempted to create decoder for unsupported MIME type: ", str));
                    }
                    l lVarD = cVar.d(c0136n);
                    lVarD.getClass().getSimpleName().concat("Decoder");
                    bVar = new D.b(lVarD);
                    break;
                    break;
            }
        } else {
            if (cVar.a(c0136n)) {
                throw new IllegalArgumentException(z.i("Attempted to create decoder for unsupported MIME type: ", str));
            }
            l lVarD2 = cVar.d(c0136n);
            lVarD2.getClass().getSimpleName().concat("Decoder");
            bVar = new D.b(lVarD2);
        }
        this.f1601G = bVar;
        bVar.a(this.f5184u);
    }

    public final void H(p041q.c cVar) {
        I i2 = cVar.f4391a;
        A a2 = this.f1607M;
        a2.f4925a.f4968l.e(27, new w(i2, 18));
        a2.f4925a.f4968l.e(27, new w(cVar, 15));
    }

    public final void I() {
        this.f1602H = null;
        this.f1605K = -1;
        p042q0.c cVar = this.f1603I;
        if (cVar != null) {
            cVar.i();
            this.f1603I = null;
        }
        p042q0.c cVar2 = this.f1604J;
        if (cVar2 != null) {
            cVar2.i();
            this.f1604J = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        H((p041q.c) message.obj);
        return true;
    }

    @Override // p052v.AbstractC0154f
    public final String j() {
        return "TextRenderer";
    }

    @Override // p052v.AbstractC0154f
    public final boolean l() {
        return this.f1610P;
    }

    @Override // p052v.AbstractC0154f
    public final boolean n() {
        if (this.f1611Q != null) {
            if (this.f1614T == null) {
                try {
                    c0 c0Var = this.f5181r;
                    c0Var.getClass();
                    c0Var.a();
                } catch (IOException e2) {
                    this.f1614T = e2;
                }
            }
            if (this.f1614T != null) {
                C0136n c0136n = this.f1611Q;
                c0136n.getClass();
                if (Objects.equals(c0136n.f4139n, "application/x-media3-cues")) {
                    a aVar = this.f1597C;
                    aVar.getClass();
                    return aVar.i(this.f1612R) != Long.MIN_VALUE;
                }
                if (!this.f1610P) {
                    if (this.f1609O) {
                        p042q0.c cVar = this.f1603I;
                        long j2 = this.f1612R;
                        if (cVar == null || cVar.d(cVar.f() - 1) <= j2) {
                            p042q0.c cVar2 = this.f1604J;
                            long j3 = this.f1612R;
                            if ((cVar2 == null || cVar2.d(cVar2.f() - 1) <= j3) && this.f1602H != null) {
                            }
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    @Override // p052v.AbstractC0154f
    public final void o() {
        this.f1611Q = null;
        this.f1613S = -9223372036854775807L;
        Z z2 = Z.f2178n;
        F(this.f1612R);
        p041q.c cVar = new p041q.c(z2);
        Handler handler = this.f1606L;
        if (handler != null) {
            handler.obtainMessage(1, cVar).sendToTarget();
        } else {
            H(cVar);
        }
        this.f1612R = -9223372036854775807L;
        if (this.f1601G != null) {
            I();
            e eVar = this.f1601G;
            eVar.getClass();
            eVar.release();
            this.f1601G = null;
            this.f1600F = 0;
        }
    }

    @Override // p052v.AbstractC0154f
    public final void q(long j2, boolean z2) {
        this.f1612R = j2;
        a aVar = this.f1597C;
        if (aVar != null) {
            aVar.clear();
        }
        Z z3 = Z.f2178n;
        F(this.f1612R);
        p041q.c cVar = new p041q.c(z3);
        Handler handler = this.f1606L;
        if (handler != null) {
            handler.obtainMessage(1, cVar).sendToTarget();
        } else {
            H(cVar);
        }
        this.f1609O = false;
        this.f1610P = false;
        this.f1613S = -9223372036854775807L;
        C0136n c0136n = this.f1611Q;
        if (c0136n == null || Objects.equals(c0136n.f4139n, "application/x-media3-cues")) {
            return;
        }
        if (this.f1600F == 0) {
            I();
            e eVar = this.f1601G;
            eVar.getClass();
            eVar.flush();
            eVar.a(this.f5184u);
            return;
        }
        I();
        e eVar2 = this.f1601G;
        eVar2.getClass();
        eVar2.release();
        this.f1601G = null;
        this.f1600F = 0;
        G();
    }

    @Override // p052v.AbstractC0154f
    public final void v(C0136n[] c0136nArr, long j2, long j3, L.C c2) {
        C0136n c0136n = c0136nArr[0];
        this.f1611Q = c0136n;
        if (Objects.equals(c0136n.f4139n, "application/x-media3-cues")) {
            this.f1597C = this.f1611Q.f4122I == 1 ? new b() : new A.c(15);
            return;
        }
        D();
        if (this.f1601G != null) {
            this.f1600F = 1;
        } else {
            G();
        }
    }

    @Override // p052v.AbstractC0154f
    public final void x(long j2, long j3) {
        boolean z2;
        n nVar;
        boolean z3;
        long jD;
        if (this.f5186w) {
            long j4 = this.f1613S;
            if (j4 != -9223372036854775807L && j2 >= j4) {
                I();
                this.f1610P = true;
            }
        }
        if (this.f1610P) {
            return;
        }
        C0136n c0136n = this.f1611Q;
        c0136n.getClass();
        boolean zEquals = Objects.equals(c0136n.f4139n, "application/x-media3-cues");
        Handler handler = this.f1606L;
        n nVar2 = this.f1608N;
        boolean zD = false;
        zD = false;
        zD = false;
        if (zEquals) {
            this.f1597C.getClass();
            if (!this.f1609O) {
                f fVar = this.f1596B;
                if (w(nVar2, fVar, 0) == -4) {
                    if (fVar.g(4)) {
                        this.f1609O = true;
                    } else {
                        fVar.k();
                        ByteBuffer byteBuffer = fVar.f4874n;
                        byteBuffer.getClass();
                        long j5 = fVar.f4876p;
                        byte[] bArrArray = byteBuffer.array();
                        int iArrayOffset = byteBuffer.arrayOffset();
                        int iLimit = byteBuffer.limit();
                        this.f1595A.getClass();
                        Parcel parcelObtain = Parcel.obtain();
                        parcelObtain.unmarshall(bArrArray, iArrayOffset, iLimit);
                        parcelObtain.setDataPosition(0);
                        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
                        parcelObtain.recycle();
                        ArrayList parcelableArrayList = bundle.getParcelableArrayList("c");
                        parcelableArrayList.getClass();
                        A0.a aVar = new A0.a(25);
                        F fI = I.i();
                        for (int i2 = 0; i2 < parcelableArrayList.size(); i2++) {
                            Bundle bundle2 = (Bundle) parcelableArrayList.get(i2);
                            bundle2.getClass();
                            fI.a(aVar.apply(bundle2));
                        }
                        p042q0.a aVar2 = new p042q0.a(fI.f(), j5, bundle.getLong("d"));
                        fVar.h();
                        zD = this.f1597C.d(aVar2, j2);
                    }
                }
            }
            long jI = this.f1597C.i(this.f1612R);
            if (jI == Long.MIN_VALUE && this.f1609O && !zD) {
                this.f1610P = true;
            }
            if (jI != Long.MIN_VALUE && jI <= j2) {
                zD = true;
            }
            if (zD) {
                I iB = this.f1597C.b(j2);
                long jK = this.f1597C.k(j2);
                F(jK);
                p041q.c cVar = new p041q.c(iB);
                if (handler != null) {
                    handler.obtainMessage(1, cVar).sendToTarget();
                } else {
                    H(cVar);
                }
                this.f1597C.o(jK);
            }
            this.f1612R = j2;
            return;
        }
        D();
        this.f1612R = j2;
        if (this.f1604J == null) {
            e eVar = this.f1601G;
            eVar.getClass();
            eVar.b(j2);
            try {
                e eVar2 = this.f1601G;
                eVar2.getClass();
                this.f1604J = (p042q0.c) eVar2.d();
            } catch (p042q0.f e2) {
                k.l("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.f1611Q, e2);
                Z z4 = Z.f2178n;
                F(this.f1612R);
                p041q.c cVar2 = new p041q.c(z4);
                if (handler != null) {
                    handler.obtainMessage(1, cVar2).sendToTarget();
                } else {
                    H(cVar2);
                }
                I();
                e eVar3 = this.f1601G;
                eVar3.getClass();
                eVar3.release();
                this.f1601G = null;
                this.f1600F = 0;
                G();
                return;
            }
        }
        if (this.f5180q != 2) {
            return;
        }
        if (this.f1603I != null) {
            long jE = E();
            z2 = false;
            while (jE <= j2) {
                this.f1605K++;
                jE = E();
                z2 = true;
            }
        } else {
            z2 = false;
        }
        p042q0.c cVar3 = this.f1604J;
        if (cVar3 == null) {
            nVar = nVar2;
            z3 = z2;
        } else if (cVar3.g(4)) {
            if (!z2 && E() == Long.MAX_VALUE) {
                if (this.f1600F == 2) {
                    I();
                    e eVar4 = this.f1601G;
                    eVar4.getClass();
                    eVar4.release();
                    this.f1601G = null;
                    this.f1600F = 0;
                    G();
                } else {
                    I();
                    this.f1610P = true;
                }
            }
            nVar = nVar2;
            z3 = z2;
        } else {
            nVar = nVar2;
            z3 = z2;
            if (cVar3.f4879l <= j2) {
                p042q0.c cVar4 = this.f1603I;
                if (cVar4 != null) {
                    cVar4.i();
                }
                this.f1605K = cVar3.a(j2);
                this.f1603I = cVar3;
                this.f1604J = null;
                z3 = true;
            }
        }
        if (z3) {
            this.f1603I.getClass();
            int iA = this.f1603I.a(j2);
            if (iA == 0 || this.f1603I.f() == 0) {
                jD = this.f1603I.f4879l;
            } else if (iA == -1) {
                p042q0.c cVar5 = this.f1603I;
                jD = cVar5.d(cVar5.f() - 1);
            } else {
                jD = this.f1603I.d(iA - 1);
            }
            F(jD);
            p041q.c cVar6 = new p041q.c(this.f1603I.e(j2));
            if (handler != null) {
                handler.obtainMessage(1, cVar6).sendToTarget();
            } else {
                H(cVar6);
            }
        }
        if (this.f1600F == 2) {
            return;
        }
        while (!this.f1609O) {
            try {
                i iVar = this.f1602H;
                if (iVar == null) {
                    e eVar5 = this.f1601G;
                    eVar5.getClass();
                    iVar = (i) eVar5.e();
                    if (iVar == null) {
                        return;
                    } else {
                        this.f1602H = iVar;
                    }
                }
                if (this.f1600F == 1) {
                    iVar.f4657k = 4;
                    e eVar6 = this.f1601G;
                    eVar6.getClass();
                    eVar6.c(iVar);
                    this.f1602H = null;
                    this.f1600F = 2;
                    return;
                }
                int iW = w(nVar, iVar, 0);
                if (iW == -4) {
                    if (iVar.g(4)) {
                        this.f1609O = true;
                        this.f1599E = false;
                    } else {
                        C0136n c0136n2 = (C0136n) nVar.f3666k;
                        if (c0136n2 == null) {
                            return;
                        }
                        iVar.f4432s = c0136n2.f4144s;
                        iVar.k();
                        this.f1599E &= !iVar.g(1);
                    }
                    if (!this.f1599E) {
                        e eVar7 = this.f1601G;
                        eVar7.getClass();
                        eVar7.c(iVar);
                        this.f1602H = null;
                    }
                } else if (iW == -3) {
                    return;
                }
            } catch (p042q0.f e3) {
                k.l("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.f1611Q, e3);
                Z z5 = Z.f2178n;
                F(this.f1612R);
                p041q.c cVar7 = new p041q.c(z5);
                if (handler != null) {
                    handler.obtainMessage(1, cVar7).sendToTarget();
                } else {
                    H(cVar7);
                }
                I();
                e eVar8 = this.f1601G;
                eVar8.getClass();
                eVar8.release();
                this.f1601G = null;
                this.f1600F = 0;
                G();
                return;
            }
        }
    }
}
