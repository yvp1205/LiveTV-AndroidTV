package I;

import B.z;
import H.C0014j;
import H.C0018n;
import S0.e0;
import T.I;
import T.K;
import T.q;
import p037o.D;
import p044r.o;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class f implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0018n f938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public I f940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f941d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f942e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f943f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f944g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f945h;

    public f(C0018n c0018n) {
        this.f938a = c0018n;
        try {
            this.f939b = e(c0018n.f797d);
            this.f941d = -9223372036854775807L;
            this.f942e = -1;
            this.f943f = 0;
            this.f944g = 0L;
            this.f945h = -9223372036854775807L;
        } catch (D e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public static int e(e0 e0Var) throws D {
        String str = (String) e0Var.get("config");
        int i2 = 0;
        i2 = 0;
        if (str != null && str.length() % 2 == 0) {
            byte[] bArrR = w.r(str);
            K k2 = new K(bArrR, bArrR.length);
            int i3 = k2.i(1);
            if (i3 != 0) {
                throw new D(z.h("unsupported audio mux version: ", i3), null, true, 0);
            }
            p044r.k.b("Only supports allStreamsSameTimeFraming.", k2.i(1) == 1);
            int i4 = k2.i(6);
            p044r.k.b("Only suppors one program.", k2.i(4) == 0);
            p044r.k.b("Only suppors one layer.", k2.i(3) == 0);
            i2 = i4;
        }
        return i2 + 1;
    }

    @Override // I.i
    public final void a(long j2, long j3) {
        this.f941d = j2;
        this.f943f = 0;
        this.f944g = j3;
    }

    @Override // I.i
    public final void b(long j2) {
        p044r.k.g(this.f941d == -9223372036854775807L);
        this.f941d = j2;
    }

    @Override // I.i
    public final void c(o oVar, long j2, int i2, boolean z2) {
        p044r.k.h(this.f940c);
        int iA = C0014j.a(this.f942e);
        if (this.f943f > 0 && iA < i2) {
            I i3 = this.f940c;
            i3.getClass();
            i3.d(this.f945h, 1, this.f943f, 0, null);
            this.f943f = 0;
            this.f945h = -9223372036854775807L;
        }
        for (int i4 = 0; i4 < this.f939b; i4++) {
            int i5 = 0;
            while (oVar.f4529b < oVar.f4530c) {
                int iU = oVar.u();
                i5 += iU;
                if (iU != 255) {
                    break;
                }
            }
            this.f940c.c(oVar, i5, 0);
            this.f943f += i5;
        }
        this.f945h = p000a.a.T(this.f944g, j2, this.f941d, this.f938a.f795b);
        if (z2) {
            I i6 = this.f940c;
            i6.getClass();
            i6.d(this.f945h, 1, this.f943f, 0, null);
            this.f943f = 0;
            this.f945h = -9223372036854775807L;
        }
        this.f942e = i2;
    }

    @Override // I.i
    public final void d(q qVar, int i2) {
        I iE = qVar.E(i2, 2);
        this.f940c = iE;
        int i3 = w.f4543a;
        iE.a(this.f938a.f796c);
    }
}
