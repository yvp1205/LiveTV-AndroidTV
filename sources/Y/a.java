package Y;

import T.AbstractC0099b;
import T.C0106i;
import T.InterfaceC0107j;
import T.p;
import T.s;
import T.u;
import p044r.o;

/* JADX INFO: loaded from: classes.dex */
public final class a implements InterfaceC0107j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final u f2495j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f2496k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final s f2497l = new s();

    public a(u uVar, int i2) {
        this.f2495j = uVar;
        this.f2496k = i2;
    }

    @Override // T.InterfaceC0107j
    public final C0106i a(p pVar, long j2) {
        long position = pVar.getPosition();
        long jB = b(pVar);
        long jZ = pVar.z();
        pVar.C(Math.max(6, this.f2495j.f2389c));
        long jB2 = b(pVar);
        long jZ2 = pVar.z();
        if (jB > j2 || jB2 <= j2) {
            return jB2 <= j2 ? new C0106i(-2, jB2, jZ2) : new C0106i(-1, jB, position);
        }
        return new C0106i(0, -9223372036854775807L, jZ);
    }

    public final long b(p pVar) {
        s sVar;
        u uVar;
        int iJ;
        while (true) {
            long jZ = pVar.z();
            long length = pVar.getLength() - 6;
            sVar = this.f2497l;
            uVar = this.f2495j;
            if (jZ >= length) {
                break;
            }
            long jZ2 = pVar.z();
            byte[] bArr = new byte[2];
            int i2 = 0;
            boolean zD = false;
            pVar.B(bArr, 0, 2);
            int i3 = ((bArr[0] & 255) << 8) | (bArr[1] & 255);
            int i4 = this.f2496k;
            if (i3 != i4) {
                pVar.o();
                pVar.C((int) (jZ2 - pVar.getPosition()));
            } else {
                o oVar = new o(16);
                System.arraycopy(bArr, 0, oVar.f4528a, 0, 2);
                byte[] bArr2 = oVar.f4528a;
                while (i2 < 14 && (iJ = pVar.j(bArr2, 2 + i2, 14 - i2)) != -1) {
                    i2 += iJ;
                }
                oVar.F(i2);
                pVar.o();
                pVar.C((int) (jZ2 - pVar.getPosition()));
                zD = AbstractC0099b.d(oVar, uVar, i4, sVar);
            }
            if (zD) {
                break;
            }
            pVar.C(1);
        }
        if (pVar.z() < pVar.getLength() - 6) {
            return sVar.f2383a;
        }
        pVar.C((int) (pVar.getLength() - pVar.z()));
        return uVar.f2396j;
    }
}
