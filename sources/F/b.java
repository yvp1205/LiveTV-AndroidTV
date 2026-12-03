package F;

import E.w;
import L.C;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import p031l1.n;
import p037o.B;
import p037o.C0136n;
import p037o.C0146y;
import p037o.z;
import p044r.j;
import p044r.k;
import p052v.A;
import p052v.AbstractC0154f;
import p052v.D;

/* JADX INFO: loaded from: classes.dex */
public final class b extends AbstractC0154f implements Handler.Callback {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final a f629A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final A f630B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final Handler f631C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final p006c0.a f632D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public p000a.a f633E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f634F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f635G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public long f636H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public B f637I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public long f638J;

    public b(A a2, Looper looper) {
        super(5);
        this.f630B = a2;
        this.f631C = looper == null ? null : new Handler(looper, this);
        this.f629A = a.f628a;
        this.f632D = new p006c0.a(1);
        this.f638J = -9223372036854775807L;
    }

    @Override // p052v.AbstractC0154f
    public final int B(C0136n c0136n) {
        if (this.f629A.b(c0136n)) {
            return AbstractC0154f.f(c0136n.f4125L == 0 ? 4 : 2, 0, 0, 0);
        }
        return AbstractC0154f.f(0, 0, 0, 0);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003e  */
    public final void D(B b2, ArrayList arrayList) {
        int i2 = 0;
        while (true) {
            p037o.A[] aArr = b2.f3943j;
            if (i2 >= aArr.length) {
                return;
            }
            C0136n c0136nA = aArr[i2].a();
            if (c0136nA != null) {
                a aVar = this.f629A;
                if (aVar.b(c0136nA)) {
                    p000a.a aVarA = aVar.a(c0136nA);
                    byte[] bArrB = aArr[i2].b();
                    bArrB.getClass();
                    p006c0.a aVar2 = this.f632D;
                    aVar2.h();
                    aVar2.j(bArrB.length);
                    aVar2.f4874n.put(bArrB);
                    aVar2.k();
                    B bO = aVarA.o(aVar2);
                    if (bO != null) {
                        D(bO, arrayList);
                    }
                } else {
                    arrayList.add(aArr[i2]);
                }
            } else {
                arrayList.add(aArr[i2]);
            }
            i2++;
        }
    }

    public final long E(long j2) {
        k.g(j2 != -9223372036854775807L);
        k.g(this.f638J != -9223372036854775807L);
        return j2 - this.f638J;
    }

    public final void F(B b2) {
        A a2 = this.f630B;
        D d2 = a2.f4925a;
        z zVar = d2.a0;
        j jVar = d2.f4968l;
        C0146y c0146yA = zVar.a();
        int i2 = 0;
        while (true) {
            p037o.A[] aArr = b2.f3943j;
            if (i2 >= aArr.length) {
                break;
            }
            aArr[i2].c(c0146yA);
            i2++;
        }
        d2.a0 = new z(c0146yA);
        z zVarD = d2.d();
        if (!zVarD.equals(d2.f4940K)) {
            d2.f4940K = zVarD;
            jVar.c(14, new w(a2, 16));
        }
        jVar.c(28, new w(b2, 17));
        jVar.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        F((B) message.obj);
        return true;
    }

    @Override // p052v.AbstractC0154f
    public final String j() {
        return "MetadataRenderer";
    }

    @Override // p052v.AbstractC0154f
    public final boolean l() {
        return this.f635G;
    }

    @Override // p052v.AbstractC0154f
    public final boolean n() {
        return true;
    }

    @Override // p052v.AbstractC0154f
    public final void o() {
        this.f637I = null;
        this.f633E = null;
        this.f638J = -9223372036854775807L;
    }

    @Override // p052v.AbstractC0154f
    public final void q(long j2, boolean z2) {
        this.f637I = null;
        this.f634F = false;
        this.f635G = false;
    }

    @Override // p052v.AbstractC0154f
    public final void v(C0136n[] c0136nArr, long j2, long j3, C c2) {
        this.f633E = this.f629A.a(c0136nArr[0]);
        B b2 = this.f637I;
        if (b2 != null) {
            long j4 = b2.f3944k;
            long j5 = (this.f638J + j4) - j3;
            if (j4 != j5) {
                b2 = new B(j5, b2.f3943j);
            }
            this.f637I = b2;
        }
        this.f638J = j3;
    }

    @Override // p052v.AbstractC0154f
    public final void x(long j2, long j3) {
        boolean z2 = true;
        while (z2) {
            if (!this.f634F && this.f637I == null) {
                p006c0.a aVar = this.f632D;
                aVar.h();
                n nVar = this.f5176l;
                nVar.j();
                int iW = w(nVar, aVar, 0);
                if (iW == -4) {
                    if (aVar.g(4)) {
                        this.f634F = true;
                    } else if (aVar.f4876p >= this.f5184u) {
                        aVar.f2821s = this.f636H;
                        aVar.k();
                        p000a.a aVar2 = this.f633E;
                        int i2 = p044r.w.f4543a;
                        B bO = aVar2.o(aVar);
                        if (bO != null) {
                            ArrayList arrayList = new ArrayList(bO.f3943j.length);
                            D(bO, arrayList);
                            if (!arrayList.isEmpty()) {
                                this.f637I = new B(E(aVar.f4876p), (p037o.A[]) arrayList.toArray(new p037o.A[0]));
                            }
                        }
                    }
                } else if (iW == -5) {
                    C0136n c0136n = (C0136n) nVar.f3666k;
                    c0136n.getClass();
                    this.f636H = c0136n.f4144s;
                }
            }
            B b2 = this.f637I;
            if (b2 == null || b2.f3944k > E(j2)) {
                z2 = false;
            } else {
                B b3 = this.f637I;
                Handler handler = this.f631C;
                if (handler != null) {
                    handler.obtainMessage(1, b3).sendToTarget();
                } else {
                    F(b3);
                }
                this.f637I = null;
                z2 = true;
            }
            if (this.f634F && this.f637I == null) {
                this.f635G = true;
            }
        }
    }
}
