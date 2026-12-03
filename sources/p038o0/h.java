package p038o0;

import S0.I;
import T.AbstractC0099b;
import java.util.ArrayList;
import java.util.Arrays;
import p031l1.n;
import p037o.B;
import p037o.C;
import p037o.C0135m;
import p037o.C0136n;
import p044r.k;
import p044r.o;

/* JADX INFO: loaded from: classes.dex */
public final class h extends i {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final byte[] f4259o = {79, 112, 117, 115, 72, 101, 97, 100};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final byte[] f4260p = {79, 112, 117, 115, 84, 97, 103, 115};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4261n;

    public static boolean e(o oVar, byte[] bArr) {
        if (oVar.a() < bArr.length) {
            return false;
        }
        int i2 = oVar.f4529b;
        byte[] bArr2 = new byte[bArr.length];
        oVar.f(bArr2, 0, bArr.length);
        oVar.G(i2);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // p038o0.i
    public final long b(o oVar) {
        byte[] bArr = oVar.f4528a;
        return (((long) this.f4270i) * AbstractC0099b.l(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0)) / 1000000;
    }

    @Override // p038o0.i
    public final boolean c(o oVar, long j2, n nVar) {
        if (e(oVar, f4259o)) {
            byte[] bArrCopyOf = Arrays.copyOf(oVar.f4528a, oVar.f4530c);
            int i2 = bArrCopyOf[9] & 255;
            ArrayList arrayListC = AbstractC0099b.c(bArrCopyOf);
            if (((C0136n) nVar.f3665j) == null) {
                C0135m c0135m = new C0135m();
                c0135m.m = C.m("audio/opus");
                c0135m.f4079B = i2;
                c0135m.f4080C = 48000;
                c0135m.f4103p = arrayListC;
                nVar.f3665j = new C0136n(c0135m);
                return true;
            }
        } else {
            if (!e(oVar, f4260p)) {
                k.h((C0136n) nVar.f3665j);
                return false;
            }
            k.h((C0136n) nVar.f3665j);
            if (!this.f4261n) {
                this.f4261n = true;
                oVar.H(8);
                B bT = AbstractC0099b.t(I.k((String[]) AbstractC0099b.x(oVar, false, false).f1k));
                if (bT != null) {
                    C0135m c0135mA = ((C0136n) nVar.f3665j).a();
                    c0135mA.f4099k = bT.e(((C0136n) nVar.f3665j).f4138l);
                    nVar.f3665j = new C0136n(c0135mA);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // p038o0.i
    public final void d(boolean z2) {
        super.d(z2);
        if (z2) {
            this.f4261n = false;
        }
    }
}
