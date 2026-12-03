package p060z0;

import T.C0109l;
import T.o;
import T.p;
import T.q;
import T.s;
import T.t;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: renamed from: z0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0179c implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0178b f5960a = new C0178b(0, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p044r.o f5961b = new p044r.o(16384);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5962c;

    @Override // T.o
    public final void a(long j2, long j3) {
        this.f5962c = false;
        this.f5960a.a();
    }

    @Override // T.o
    public final void c(q qVar) {
        this.f5960a.f(qVar, new E(0, 1));
        qVar.k();
        qVar.s(new t(-9223372036854775807L));
    }

    @Override // T.o
    public final boolean g(p pVar) throws EOFException, InterruptedIOException {
        C0109l c0109l;
        int i2;
        p044r.o oVar = new p044r.o(10);
        int i3 = 0;
        while (true) {
            c0109l = (C0109l) pVar;
            c0109l.x(oVar.f4528a, 0, 10, false);
            oVar.G(0);
            if (oVar.x() != 4801587) {
                break;
            }
            oVar.H(3);
            int iT = oVar.t();
            i3 += iT + 10;
            c0109l.a(iT, false);
        }
        c0109l.f2373o = 0;
        c0109l.a(i3, false);
        int i4 = 0;
        int i5 = i3;
        while (true) {
            int i6 = 7;
            c0109l.x(oVar.f4528a, 0, 7, false);
            oVar.G(0);
            int iA = oVar.A();
            if (iA == 44096 || iA == 44097) {
                i4++;
                if (i4 >= 4) {
                    return true;
                }
                byte[] bArr = oVar.f4528a;
                if (bArr.length < 7) {
                    i2 = -1;
                } else {
                    int i7 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
                    if (i7 == 65535) {
                        i7 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
                    } else {
                        i6 = 4;
                    }
                    if (iA == 44097) {
                        i6 += 2;
                    }
                    i2 = i7 + i6;
                }
                if (i2 == -1) {
                    break;
                }
                c0109l.a(i2 - 7, false);
            } else {
                c0109l.f2373o = 0;
                i5++;
                if (i5 - i3 >= 8192) {
                    break;
                }
                c0109l.a(i5, false);
                i4 = 0;
            }
        }
        return false;
    }

    @Override // T.o
    public final int i(p pVar, s sVar) {
        p044r.o oVar = this.f5961b;
        int i2 = pVar.read(oVar.f4528a, 0, 16384);
        if (i2 == -1) {
            return -1;
        }
        oVar.G(0);
        oVar.F(i2);
        boolean z2 = this.f5962c;
        C0178b c0178b = this.f5960a;
        if (!z2) {
            c0178b.f5959n = 0L;
            this.f5962c = true;
        }
        c0178b.c(oVar);
        return 0;
    }

    @Override // T.o
    public final void release() {
    }
}
