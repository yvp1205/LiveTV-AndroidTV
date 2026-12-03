package I;

import H.C0018n;
import T.AbstractC0099b;
import T.C0100c;
import T.I;
import T.K;
import T.q;
import p044r.o;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class b implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0018n f900a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public I f902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f903d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f905f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f906g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K f901b = new K();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f904e = -9223372036854775807L;

    public b(C0018n c0018n) {
        this.f900a = c0018n;
    }

    @Override // I.i
    public final void a(long j2, long j3) {
        this.f904e = j2;
        this.f906g = j3;
    }

    @Override // I.i
    public final void b(long j2) {
        p044r.k.g(this.f904e == -9223372036854775807L);
        this.f904e = j2;
    }

    @Override // I.i
    public final void c(o oVar, long j2, int i2, boolean z2) {
        int iU = oVar.u() & 3;
        int iU2 = oVar.u() & 255;
        long jT = p000a.a.T(this.f906g, j2, this.f904e, this.f900a.f795b);
        if (iU != 0) {
            if (iU == 1 || iU == 2) {
                int i3 = this.f903d;
                if (i3 > 0) {
                    I i4 = this.f902c;
                    int i5 = w.f4543a;
                    i4.d(this.f905f, 1, i3, 0, null);
                    this.f903d = 0;
                }
            } else if (iU != 3) {
                throw new IllegalArgumentException(String.valueOf(iU));
            }
            int iA = oVar.a();
            I i6 = this.f902c;
            i6.getClass();
            i6.c(oVar, iA, 0);
            int i7 = this.f903d + iA;
            this.f903d = i7;
            this.f905f = jT;
            if (z2 && iU == 3) {
                I i8 = this.f902c;
                int i9 = w.f4543a;
                i8.d(jT, 1, i7, 0, null);
                this.f903d = 0;
                return;
            }
            return;
        }
        int i10 = this.f903d;
        if (i10 > 0) {
            I i11 = this.f902c;
            int i12 = w.f4543a;
            i11.d(this.f905f, 1, i10, 0, null);
            this.f903d = 0;
        }
        if (iU2 == 1) {
            int iA2 = oVar.a();
            I i13 = this.f902c;
            i13.getClass();
            i13.c(oVar, iA2, 0);
            I i14 = this.f902c;
            int i15 = w.f4543a;
            i14.d(jT, 1, iA2, 0, null);
            return;
        }
        byte[] bArr = oVar.f4528a;
        K k2 = this.f901b;
        k2.getClass();
        k2.p(bArr, bArr.length);
        k2.u(2);
        long j3 = jT;
        for (int i16 = 0; i16 < iU2; i16++) {
            C0100c c0100cN = AbstractC0099b.n(k2);
            int i17 = c0100cN.f2324d;
            I i18 = this.f902c;
            i18.getClass();
            i18.c(oVar, i17, 0);
            I i19 = this.f902c;
            int i20 = w.f4543a;
            i19.d(j3, 1, c0100cN.f2324d, 0, null);
            j3 = (((long) (c0100cN.f2325e / c0100cN.f2322b)) * 1000000) + j3;
            k2.u(i17);
        }
    }

    @Override // I.i
    public final void d(q qVar, int i2) {
        I iE = qVar.E(i2, 1);
        this.f902c = iE;
        iE.a(this.f900a.f796c);
    }
}
