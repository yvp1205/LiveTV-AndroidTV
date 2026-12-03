package p060z0;

import T.C0109l;
import T.K;
import T.o;
import T.p;
import T.q;
import T.s;
import T.t;
import java.io.EOFException;
import java.io.InterruptedIOException;
import p037o.D;
import p044r.k;

/* JADX INFO: renamed from: z0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0180d implements o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p044r.o f5965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final K f5966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public q f5967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f5968f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5970h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5971i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0181e f5963a = new C0181e(0, null, true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p044r.o f5964b = new p044r.o(2048);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f5969g = -1;

    public C0180d(int i2) {
        p044r.o oVar = new p044r.o(10);
        this.f5965c = oVar;
        byte[] bArr = oVar.f4528a;
        this.f5966d = new K(bArr, bArr.length);
    }

    @Override // T.o
    public final void a(long j2, long j3) {
        this.f5970h = false;
        this.f5963a.a();
        this.f5968f = j3;
    }

    @Override // T.o
    public final void c(q qVar) {
        this.f5967e = qVar;
        this.f5963a.f(qVar, new E(0, 1));
        qVar.k();
    }

    @Override // T.o
    public final boolean g(p pVar) throws EOFException, InterruptedIOException {
        int i2 = 0;
        while (true) {
            p044r.o oVar = this.f5965c;
            pVar.B(oVar.f4528a, 0, 10);
            oVar.G(0);
            if (oVar.x() != 4801587) {
                break;
            }
            oVar.H(3);
            int iT = oVar.t();
            i2 += iT + 10;
            pVar.C(iT);
        }
        pVar.o();
        pVar.C(i2);
        if (this.f5969g == -1) {
            this.f5969g = i2;
        }
        int i3 = i2;
        int i4 = 0;
        int i5 = 0;
        do {
            p044r.o oVar2 = this.f5965c;
            C0109l c0109l = (C0109l) pVar;
            c0109l.x(oVar2.f4528a, 0, 2, false);
            oVar2.G(0);
            if ((oVar2.A() & 65526) == 65520) {
                i4++;
                if (i4 >= 4 && i5 > 188) {
                    return true;
                }
                c0109l.x(oVar2.f4528a, 0, 4, false);
                K k2 = this.f5966d;
                k2.q(14);
                int i6 = k2.i(13);
                if (i6 <= 6) {
                    i3++;
                    c0109l.f2373o = 0;
                    c0109l.a(i3, false);
                } else {
                    c0109l.a(i6 - 6, false);
                    i5 += i6;
                }
            } else {
                i3++;
                c0109l.f2373o = 0;
                c0109l.a(i3, false);
            }
            i4 = 0;
            i5 = 0;
        } while (i3 - i2 < 8192);
        return false;
    }

    @Override // T.o
    public final int i(p pVar, s sVar) throws D {
        k.h(this.f5967e);
        pVar.getLength();
        p044r.o oVar = this.f5964b;
        int i2 = pVar.read(oVar.f4528a, 0, 2048);
        boolean z2 = i2 == -1;
        if (!this.f5971i) {
            this.f5967e.s(new t(-9223372036854775807L));
            this.f5971i = true;
        }
        if (z2) {
            return -1;
        }
        oVar.G(0);
        oVar.F(i2);
        boolean z3 = this.f5970h;
        C0181e c0181e = this.f5963a;
        if (!z3) {
            c0181e.f5991t = this.f5968f;
            this.f5970h = true;
        }
        c0181e.c(oVar);
        return 0;
    }

    @Override // T.o
    public final void release() {
    }
}
