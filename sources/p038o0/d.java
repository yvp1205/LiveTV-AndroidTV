package p038o0;

import L.X;
import T.AbstractC0099b;
import T.C;
import T.I;
import T.o;
import T.p;
import T.q;
import T.s;
import java.util.Arrays;
import p028k1.c;
import p037o.C0136n;
import p037o.D;
import p044r.k;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class d implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q f4245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i f4246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4247c;

    @Override // T.o
    public final void a(long j2, long j3) {
        i iVar = this.f4246b;
        if (iVar != null) {
            e eVar = iVar.f4262a;
            f fVar = (f) eVar.m;
            fVar.f4252a = 0;
            fVar.f4253b = 0L;
            fVar.f4254c = 0;
            fVar.f4255d = 0;
            fVar.f4256e = 0;
            ((p044r.o) eVar.f4251n).D(0);
            eVar.f4248j = -1;
            eVar.f4250l = false;
            if (j2 == 0) {
                iVar.d(!iVar.f4273l);
                return;
            }
            if (iVar.f4269h != 0) {
                long j4 = (((long) iVar.f4270i) * j3) / 1000000;
                iVar.f4266e = j4;
                g gVar = iVar.f4265d;
                int i2 = w.f4543a;
                gVar.f(j4);
                iVar.f4269h = 2;
            }
        }
    }

    public final boolean b(p pVar) {
        boolean z2;
        f fVar = new f();
        if (fVar.a(pVar, true) && (fVar.f4252a & 2) == 2) {
            int iMin = Math.min(fVar.f4256e, 8);
            p044r.o oVar = new p044r.o(iMin);
            pVar.B(oVar.f4528a, 0, iMin);
            oVar.G(0);
            if (oVar.a() >= 5 && oVar.u() == 127 && oVar.w() == 1179402563) {
                this.f4246b = new c();
                return true;
            }
            oVar.G(0);
            try {
                z2 = AbstractC0099b.z(1, oVar, true);
            } catch (D unused) {
                z2 = false;
            }
            if (z2) {
                this.f4246b = new k();
            } else {
                oVar.G(0);
                if (h.e(oVar, h.f4259o)) {
                    this.f4246b = new h();
                }
            }
            return true;
        }
        return false;
    }

    @Override // T.o
    public final void c(q qVar) {
        this.f4245a = qVar;
    }

    @Override // T.o
    public final boolean g(p pVar) {
        try {
            return b(pVar);
        } catch (D unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x016f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x0170  */
    @Override // T.o
    public final int i(p pVar, s sVar) throws D {
        byte[] bArr;
        k.h(this.f4245a);
        if (this.f4246b == null) {
            if (!b(pVar)) {
                throw D.a(null, "Failed to determine bitstream type");
            }
            pVar.o();
        }
        if (!this.f4247c) {
            I iE = this.f4245a.E(0, 1);
            this.f4245a.k();
            i iVar = this.f4246b;
            iVar.f4264c = this.f4245a;
            iVar.f4263b = iE;
            iVar.d(true);
            this.f4247c = true;
        }
        i iVar2 = this.f4246b;
        e eVar = iVar2.f4262a;
        k.h(iVar2.f4263b);
        int i2 = w.f4543a;
        int i3 = iVar2.f4269h;
        long j2 = -1;
        if (i3 != 0) {
            if (i3 == 1) {
                pVar.q((int) iVar2.f4267f);
                iVar2.f4269h = 2;
                return 0;
            }
            if (i3 != 2) {
                if (i3 == 3) {
                    return -1;
                }
                throw new IllegalStateException();
            }
            long jE = iVar2.f4265d.e(pVar);
            if (jE >= 0) {
                sVar.f2383a = jE;
                return 1;
            }
            if (jE < -1) {
                iVar2.a(-(jE + 2));
            }
            if (!iVar2.f4273l) {
                C cB = iVar2.f4265d.b();
                k.h(cB);
                iVar2.f4264c.s(cB);
                iVar2.f4273l = true;
            }
            if (iVar2.f4272k <= 0 && !eVar.b(pVar)) {
                iVar2.f4269h = 3;
                return -1;
            }
            iVar2.f4272k = 0L;
            p044r.o oVar = (p044r.o) eVar.f4251n;
            long jB = iVar2.b(oVar);
            if (jB >= 0) {
                long j3 = iVar2.f4268g;
                if (j3 + jB >= iVar2.f4266e) {
                    long j4 = (j3 * 1000000) / ((long) iVar2.f4270i);
                    iVar2.f4263b.c(oVar, oVar.f4530c, 0);
                    iVar2.f4263b.d(j4, 1, oVar.f4530c, 0, null);
                    iVar2.f4266e = -1L;
                }
            }
            iVar2.f4268g += jB;
            return 0;
        }
        while (true) {
            boolean zB = eVar.b(pVar);
            p044r.o oVar2 = (p044r.o) eVar.f4251n;
            if (!zB) {
                iVar2.f4269h = 3;
                return -1;
            }
            long position = pVar.getPosition();
            long j5 = j2;
            long j6 = iVar2.f4267f;
            iVar2.f4272k = position - j6;
            if (!iVar2.c(oVar2, j6, iVar2.f4271j)) {
                C0136n c0136n = (C0136n) iVar2.f4271j.f3665j;
                iVar2.f4270i = c0136n.f4117D;
                if (!iVar2.m) {
                    iVar2.f4263b.a(c0136n);
                    iVar2.m = true;
                }
                X x2 = (X) iVar2.f4271j.f3666k;
                if (x2 == null) {
                    if (pVar.getLength() == j5) {
                        iVar2.f4265d = new c(2);
                    } else {
                        f fVar = (f) eVar.m;
                        iVar2.f4265d = new b(iVar2, iVar2.f4267f, pVar.getLength(), fVar.f4255d + fVar.f4256e, fVar.f4253b, (fVar.f4252a & 4) != 0);
                    }
                    iVar2.f4269h = 2;
                    bArr = oVar2.f4528a;
                    if (bArr.length == 65025) {
                        return 0;
                    }
                    oVar2.E(Arrays.copyOf(bArr, Math.max(65025, oVar2.f4530c)), oVar2.f4530c);
                    return 0;
                }
                iVar2.f4265d = x2;
                iVar2.f4269h = 2;
                bArr = oVar2.f4528a;
                if (bArr.length == 65025) {
                    return 0;
                }
                oVar2.E(Arrays.copyOf(bArr, Math.max(65025, oVar2.f4530c)), oVar2.f4530c);
                return 0;
            }
            iVar2.f4267f = pVar.getPosition();
            j2 = j5;
        }
    }

    @Override // T.o
    public final void release() {
    }
}
