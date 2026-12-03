package A0;

import T.I;
import T.p;
import T.q;
import java.math.RoundingMode;
import p037o.C;
import p037o.C0135m;
import p037o.C0136n;
import p037o.D;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f24a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I f25b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f26c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0136n f27d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f28e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f29f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f30g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f31h;

    public d(q qVar, I i2, f fVar, String str, int i3) throws D {
        this.f24a = qVar;
        this.f25b = i2;
        this.f26c = fVar;
        int i4 = fVar.f39a;
        int i5 = fVar.f40b;
        int i6 = (fVar.f42d * i4) / 8;
        int i7 = fVar.f41c;
        if (i7 != i6) {
            throw D.a(null, "Expected block size: " + i6 + "; got: " + i7);
        }
        int i8 = i5 * i6;
        int i9 = i8 * 8;
        int iMax = Math.max(i6, i8 / 10);
        this.f28e = iMax;
        C0135m c0135m = new C0135m();
        c0135m.m = C.m(str);
        c0135m.f4096h = i9;
        c0135m.f4097i = i9;
        c0135m.f4101n = iMax;
        c0135m.f4079B = i4;
        c0135m.f4080C = i5;
        c0135m.f4081D = i3;
        this.f27d = new C0136n(c0135m);
    }

    @Override // A0.c
    public final void a(long j2, int i2) {
        this.f24a.s(new h(this.f26c, 1, i2, j2));
        this.f25b.a(this.f27d);
    }

    @Override // A0.c
    public final boolean b(p pVar, long j2) {
        int i2;
        int i3;
        long j3 = j2;
        while (j3 > 0 && (i2 = this.f30g) < (i3 = this.f28e)) {
            int iB = this.f25b.b(pVar, (int) Math.min(i3 - i2, j3), true);
            if (iB == -1) {
                j3 = 0;
            } else {
                this.f30g += iB;
                j3 -= (long) iB;
            }
        }
        f fVar = this.f26c;
        int i4 = fVar.f41c;
        int i5 = this.f30g / i4;
        if (i5 > 0) {
            long j4 = this.f29f;
            long j5 = this.f31h;
            long j6 = fVar.f40b;
            int i6 = w.f4543a;
            long jR = j4 + w.R(j5, 1000000L, j6, RoundingMode.DOWN);
            int i7 = i5 * i4;
            int i8 = this.f30g - i7;
            this.f25b.d(jR, 1, i7, i8, null);
            this.f31h += (long) i5;
            this.f30g = i8;
        }
        return j3 <= 0;
    }

    @Override // A0.c
    public final void c(long j2) {
        this.f29f = j2;
        this.f30g = 0;
        this.f31h = 0L;
    }
}
