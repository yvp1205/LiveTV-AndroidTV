package p038o0;

import C.d;
import L.X;
import T.AbstractC0099b;
import T.u;
import java.util.Arrays;
import p031l1.n;
import p037o.C0136n;
import p044r.o;

/* JADX INFO: loaded from: classes.dex */
public final class c extends i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public u f4243n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public X f4244o;

    @Override // p038o0.i
    public final long b(o oVar) {
        byte[] bArr = oVar.f4528a;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i2 = (bArr[2] & 255) >> 4;
        if (i2 == 6 || i2 == 7) {
            oVar.H(4);
            oVar.B();
        }
        int iV = AbstractC0099b.v(i2, oVar);
        oVar.G(0);
        return iV;
    }

    @Override // p038o0.i
    public final boolean c(o oVar, long j2, n nVar) {
        byte[] bArr = oVar.f4528a;
        u uVar = this.f4243n;
        if (uVar == null) {
            u uVar2 = new u(bArr, 17);
            this.f4243n = uVar2;
            nVar.f3665j = uVar2.c(Arrays.copyOfRange(bArr, 9, oVar.f4530c), null);
            return true;
        }
        byte b2 = bArr[0];
        if ((b2 & 127) != 3) {
            if (b2 != -1) {
                return true;
            }
            X x2 = this.f4244o;
            if (x2 != null) {
                x2.f1298j = j2;
                nVar.f3666k = x2;
            }
            ((C0136n) nVar.f3665j).getClass();
            return false;
        }
        d dVarW = AbstractC0099b.w(oVar);
        u uVar3 = new u(uVar.f2387a, uVar.f2388b, uVar.f2389c, uVar.f2390d, uVar.f2391e, uVar.f2393g, uVar.f2394h, uVar.f2396j, dVarW, uVar.f2398l);
        this.f4243n = uVar3;
        X x3 = new X();
        x3.f1300l = uVar3;
        x3.m = dVarW;
        x3.f1298j = -1L;
        x3.f1299k = -1L;
        this.f4244o = x3;
        return true;
    }

    @Override // p038o0.i
    public final void d(boolean z2) {
        super.d(z2);
        if (z2) {
            this.f4243n = null;
            this.f4244o = null;
        }
    }
}
