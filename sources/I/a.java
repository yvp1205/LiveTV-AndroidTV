package I;

import H.C0018n;
import T.I;
import T.K;
import T.q;
import java.math.RoundingMode;
import p044r.o;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class a implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0018n f891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K f892b = new K();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f896f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f897g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public I f898h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f899i;

    public a(C0018n c0018n) {
        this.f891a = c0018n;
        this.f893c = c0018n.f795b;
        String str = (String) c0018n.f797d.get("mode");
        str.getClass();
        if (p000a.a.x(str, "AAC-hbr")) {
            this.f894d = 13;
            this.f895e = 3;
        } else {
            if (!p000a.a.x(str, "AAC-lbr")) {
                throw new UnsupportedOperationException("AAC mode not supported");
            }
            this.f894d = 6;
            this.f895e = 2;
        }
        this.f896f = this.f895e + this.f894d;
    }

    @Override // I.i
    public final void a(long j2, long j3) {
        this.f897g = j2;
        this.f899i = j3;
    }

    @Override // I.i
    public final void b(long j2) {
        this.f897g = j2;
    }

    @Override // I.i
    public final void c(o oVar, long j2, int i2, boolean z2) {
        this.f898h.getClass();
        short sR = oVar.r();
        int i3 = sR / this.f896f;
        long jT = p000a.a.T(this.f899i, j2, this.f897g, this.f893c);
        K k2 = this.f892b;
        k2.o(oVar);
        int i4 = this.f895e;
        int i5 = this.f894d;
        if (i3 == 1) {
            int i6 = k2.i(i5);
            k2.t(i4);
            this.f898h.c(oVar, oVar.a(), 0);
            if (z2) {
                this.f898h.d(jT, 1, i6, 0, null);
                return;
            }
            return;
        }
        oVar.H((sR + 7) / 8);
        long jR = jT;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = k2.i(i5);
            k2.t(i4);
            this.f898h.c(oVar, i8, 0);
            this.f898h.d(jR, 1, i8, 0, null);
            jR += w.R(i3, 1000000L, this.f893c, RoundingMode.DOWN);
        }
    }

    @Override // I.i
    public final void d(q qVar, int i2) {
        I iE = qVar.E(i2, 1);
        this.f898h = iE;
        iE.a(this.f891a.f796c);
    }
}
