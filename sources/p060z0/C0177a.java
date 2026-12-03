package p060z0;

import T.AbstractC0099b;
import T.C0109l;
import T.o;
import T.p;
import T.q;
import T.s;
import T.t;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: renamed from: z0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0177a implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0178b f5944a = new C0178b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p044r.o f5945b = new p044r.o(2786);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5946c;

    @Override // T.o
    public final void a(long j2, long j3) {
        this.f5946c = false;
        this.f5944a.a();
    }

    @Override // T.o
    public final void c(q qVar) {
        this.f5944a.f(qVar, new E(0, 1));
        qVar.k();
        qVar.s(new t(-9223372036854775807L));
    }

    @Override // T.o
    public final boolean g(p pVar) throws EOFException, InterruptedIOException {
        C0109l c0109l;
        int iH;
        p044r.o oVar = new p044r.o(10);
        int i2 = 0;
        while (true) {
            c0109l = (C0109l) pVar;
            c0109l.x(oVar.f4528a, 0, 10, false);
            oVar.G(0);
            if (oVar.x() != 4801587) {
                break;
            }
            oVar.H(3);
            int iT = oVar.t();
            i2 += iT + 10;
            c0109l.a(iT, false);
        }
        c0109l.f2373o = 0;
        c0109l.a(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            c0109l.x(oVar.f4528a, 0, 6, false);
            oVar.G(0);
            if (oVar.A() != 2935) {
                c0109l.f2373o = 0;
                i4++;
                if (i4 - i2 >= 8192) {
                    break;
                }
                c0109l.a(i4, false);
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = oVar.f4528a;
                if (bArr.length < 6) {
                    iH = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    iH = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) * 2;
                } else {
                    byte b2 = bArr[4];
                    iH = AbstractC0099b.h((b2 & 192) >> 6, b2 & 63);
                }
                if (iH == -1) {
                    break;
                }
                c0109l.a(iH - 6, false);
            }
        }
        return false;
    }

    @Override // T.o
    public final int i(p pVar, s sVar) {
        p044r.o oVar = this.f5945b;
        int i2 = pVar.read(oVar.f4528a, 0, 2786);
        if (i2 == -1) {
            return -1;
        }
        oVar.G(0);
        oVar.F(i2);
        boolean z2 = this.f5946c;
        C0178b c0178b = this.f5944a;
        if (!z2) {
            c0178b.f5959n = 0L;
            this.f5946c = true;
        }
        c0178b.c(oVar);
        return 0;
    }

    @Override // T.o
    public final void release() {
    }
}
