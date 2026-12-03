package p057y;

import java.util.List;
import p037o.C0124b;
import p037o.C0140s;
import p037o.C0144w;
import p037o.M;
import p037o.N;
import p037o.O;
import p044r.k;
import p044r.w;
import p059z.a;
import p059z.c;
import p059z.h;
import p059z.m;

/* JADX INFO: loaded from: classes.dex */
public final class e extends O {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5699e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f5700f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f5701g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f5702h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f5703i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0144w f5704j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0140s f5705k;

    public e(long j2, long j3, long j4, int i2, long j5, long j6, long j7, c cVar, C0144w c0144w, C0140s c0140s) {
        k.g(cVar.f5849d == (c0140s != null));
        this.f5696b = j2;
        this.f5697c = j3;
        this.f5698d = j4;
        this.f5699e = i2;
        this.f5700f = j5;
        this.f5701g = j6;
        this.f5702h = j7;
        this.f5703i = cVar;
        this.f5704j = c0144w;
        this.f5705k = c0140s;
    }

    @Override // p037o.O
    public final int b(Object obj) {
        int iIntValue;
        if ((obj instanceof Integer) && (iIntValue = ((Integer) obj).intValue() - this.f5699e) >= 0 && iIntValue < h()) {
            return iIntValue;
        }
        return -1;
    }

    @Override // p037o.O
    public final M f(int i2, M m, boolean z2) {
        k.e(i2, h());
        c cVar = this.f5703i;
        String str = z2 ? cVar.b(i2).f5875a : null;
        Integer numValueOf = z2 ? Integer.valueOf(this.f5699e + i2) : null;
        long jD = cVar.d(i2);
        long J2 = w.J(cVar.b(i2).f5876b - cVar.b(0).f5876b) - this.f5700f;
        m.getClass();
        m.h(str, numValueOf, 0, jD, J2, C0124b.f4049c, false);
        return m;
    }

    @Override // p037o.O
    public final int h() {
        return this.f5703i.m.size();
    }

    @Override // p037o.O
    public final Object l(int i2) {
        k.e(i2, h());
        return Integer.valueOf(this.f5699e + i2);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00c7  */
    @Override // p037o.O
    public final N m(int i2, N n2, long j2) {
        boolean z2;
        long j3;
        long j4;
        boolean z3;
        long j5;
        h hVarD;
        k.e(i2, 1);
        c cVar = this.f5703i;
        boolean z4 = cVar.f5849d;
        long jB = this.f5702h;
        if (z4 && cVar.f5850e != -9223372036854775807L && cVar.f5847b == -9223372036854775807L) {
            long j6 = 0;
            if (j2 > 0) {
                jB += j2;
                if (jB > this.f5701g) {
                    z2 = true;
                    j4 = -9223372036854775807L;
                    j3 = -9223372036854775807L;
                }
                Object obj = N.f3975q;
                if (cVar.f5849d || cVar.f5850e == j3 || cVar.f5847b != j3) {
                    z3 = false;
                } else {
                    z3 = z2;
                }
                n2.b(this.f5704j, cVar, this.f5696b, this.f5697c, this.f5698d, true, z3, this.f5705k, j4, this.f5701g, h() - 1, this.f5700f);
                return n2;
            }
            long j7 = this.f5700f + jB;
            long jD = cVar.d(0);
            int i3 = 0;
            while (i3 < cVar.m.size() - 1 && j7 >= jD) {
                j7 -= jD;
                i3++;
                jD = cVar.d(i3);
            }
            h hVarB = cVar.b(i3);
            List list = hVarB.f5877c;
            z2 = true;
            int size = list.size();
            j3 = -9223372036854775807L;
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    j5 = j6;
                    i4 = -1;
                    break;
                }
                j5 = j6;
                if (((a) list.get(i4)).f5837b == 2) {
                    break;
                }
                i4++;
                j6 = j5;
            }
            if (i4 != -1 && (hVarD = ((m) ((a) hVarB.f5877c.get(i4)).f5838c.get(0)).d()) != null && hVarD.w(jD) != j5) {
                jB = (hVarD.b(hVarD.a(j7, jD)) + jB) - j7;
            }
        } else {
            z2 = true;
            j3 = -9223372036854775807L;
        }
        j4 = jB;
        Object obj2 = N.f3975q;
        if (cVar.f5849d) {
            z3 = false;
        } else {
            z3 = false;
        }
        n2.b(this.f5704j, cVar, this.f5696b, this.f5697c, this.f5698d, true, z3, this.f5705k, j4, this.f5701g, h() - 1, this.f5700f);
        return n2;
    }

    @Override // p037o.O
    public final int o() {
        return 1;
    }
}
