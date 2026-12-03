package p057y;

import L.Y;
import L.b0;
import P.e;
import T.H;
import T.I;
import android.os.Handler;
import p006c0.a;
import p031l1.n;
import p037o.B;
import p037o.C0136n;
import p037o.D;
import p037o.InterfaceC0129g;
import p044r.o;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class m implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f5769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f5770b = new n();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f5771c = new a(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f5772d = -9223372036854775807L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f5773e;

    public m(n nVar, e eVar) {
        this.f5773e = nVar;
        this.f5769a = new b0(eVar, null, null);
    }

    @Override // T.I
    public final void a(C0136n c0136n) {
        this.f5769a.a(c0136n);
    }

    @Override // T.I
    public final int b(InterfaceC0129g interfaceC0129g, int i2, boolean z2) {
        return this.f5769a.b(interfaceC0129g, i2, z2);
    }

    @Override // T.I
    public final void c(o oVar, int i2, int i3) {
        this.f5769a.c(oVar, i2, 0);
    }

    @Override // T.I
    public final void d(long j2, int i2, int i3, int i4, H h2) {
        long jE;
        long jM;
        this.f5769a.d(j2, i2, i3, i4, h2);
        while (this.f5769a.r(false)) {
            a aVar = this.f5771c;
            aVar.h();
            if (this.f5769a.w(this.f5770b, aVar, 0, false) == -4) {
                aVar.k();
            } else {
                aVar = null;
            }
            if (aVar != null) {
                long j3 = aVar.f4876p;
                B bO = this.f5773e.f5776l.o(aVar);
                if (bO != null) {
                    p011e0.a aVar2 = (p011e0.a) bO.f3943j[0];
                    String str = aVar2.f2881j;
                    String str2 = aVar2.f2882k;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            jM = w.M(w.n(aVar2.f2884n));
                        } catch (D unused) {
                            jM = -9223372036854775807L;
                        }
                        if (jM != -9223372036854775807L) {
                            l lVar = new l(j3, jM);
                            Handler handler = this.f5773e.m;
                            handler.sendMessage(handler.obtainMessage(1, lVar));
                        }
                    }
                }
            }
        }
        b0 b0Var = this.f5769a;
        Y y2 = b0Var.f1323a;
        synchronized (b0Var) {
            int i5 = b0Var.f1340s;
            jE = i5 == 0 ? -1L : b0Var.e(i5);
        }
        y2.b(jE);
    }
}
