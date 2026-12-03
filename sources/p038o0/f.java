package p038o0;

import T.p;
import java.io.EOFException;
import p037o.D;
import p044r.k;
import p044r.o;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f4253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f4257f = new int[255];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o f4258g = new o(255);

    public final boolean a(p pVar, boolean z2) throws D, EOFException {
        boolean zX;
        boolean zX2;
        this.f4252a = 0;
        this.f4253b = 0L;
        this.f4254c = 0;
        this.f4255d = 0;
        this.f4256e = 0;
        o oVar = this.f4258g;
        oVar.D(27);
        try {
            zX = pVar.x(oVar.f4528a, 0, 27, z2);
        } catch (EOFException e2) {
            if (!z2) {
                throw e2;
            }
            zX = false;
        }
        if (zX && oVar.w() == 1332176723) {
            if (oVar.u() == 0) {
                this.f4252a = oVar.u();
                this.f4253b = oVar.k();
                oVar.l();
                oVar.l();
                oVar.l();
                int iU = oVar.u();
                this.f4254c = iU;
                this.f4255d = iU + 27;
                oVar.D(iU);
                try {
                    zX2 = pVar.x(oVar.f4528a, 0, this.f4254c, z2);
                } catch (EOFException e3) {
                    if (!z2) {
                        throw e3;
                    }
                    zX2 = false;
                }
                if (zX2) {
                    for (int i2 = 0; i2 < this.f4254c; i2++) {
                        int iU2 = oVar.u();
                        this.f4257f[i2] = iU2;
                        this.f4256e += iU2;
                    }
                    return true;
                }
            } else if (!z2) {
                throw D.c("unsupported bit stream revision");
            }
        }
        return false;
    }

    public final boolean b(p pVar, long j2) {
        boolean zX;
        k.c(pVar.getPosition() == pVar.z());
        o oVar = this.f4258g;
        oVar.D(4);
        while (true) {
            if (j2 != -1 && pVar.getPosition() + 4 >= j2) {
                break;
            }
            try {
                zX = pVar.x(oVar.f4528a, 0, 4, true);
            } catch (EOFException unused) {
                zX = false;
            }
            if (!zX) {
                break;
            }
            oVar.G(0);
            if (oVar.w() == 1332176723) {
                pVar.o();
                return true;
            }
            pVar.q(1);
        }
        do {
            if (j2 != -1 && pVar.getPosition() >= j2) {
                break;
            }
        } while (pVar.e(1) != -1);
        return false;
    }
}
