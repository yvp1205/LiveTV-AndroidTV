package A0;

import T.I;
import T.o;
import T.p;
import T.q;
import T.s;
import android.util.Pair;
import p037o.D;
import p044r.k;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class e implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q f32a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public I f33b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f36e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f35d = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f37f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f38g = -1;

    @Override // T.o
    public final void a(long j2, long j3) {
        this.f34c = j2 == 0 ? 0 : 4;
        c cVar = this.f36e;
        if (cVar != null) {
            cVar.c(j3);
        }
    }

    @Override // T.o
    public final void c(q qVar) {
        this.f32a = qVar;
        this.f33b = qVar.E(0, 1);
        qVar.k();
    }

    @Override // T.o
    public final boolean g(p pVar) {
        return p000a.a.e(pVar);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0188  */
    @Override // T.o
    public final int i(p pVar, s sVar) throws D {
        byte[] bArr;
        int i2;
        k.h(this.f33b);
        int i3 = w.f4543a;
        int i4 = this.f34c;
        int iY = 4;
        if (i4 == 0) {
            k.g(pVar.getPosition() == 0);
            int i5 = this.f37f;
            if (i5 != -1) {
                pVar.q(i5);
                this.f34c = 4;
                return 0;
            }
            if (!p000a.a.e(pVar)) {
                throw D.a(null, "Unsupported or unrecognized wav file type.");
            }
            pVar.q((int) (pVar.z() - pVar.getPosition()));
            this.f34c = 1;
            return 0;
        }
        long jK = -1;
        if (i4 == 1) {
            p044r.o oVar = new p044r.o(8);
            g gVarB = g.b(pVar, oVar);
            if (gVarB.f44a != 1685272116) {
                pVar.o();
            } else {
                pVar.C(8);
                oVar.G(0);
                pVar.B(oVar.f4528a, 0, 8);
                jK = oVar.k();
                pVar.q(((int) gVarB.f45b) + 8);
            }
            this.f35d = jK;
            this.f34c = 2;
            return 0;
        }
        if (i4 != 2) {
            if (i4 != 3) {
                if (i4 != 4) {
                    throw new IllegalStateException();
                }
                k.g(this.f38g != -1);
                long position = this.f38g - pVar.getPosition();
                c cVar = this.f36e;
                cVar.getClass();
                return cVar.b(pVar, position) ? -1 : 0;
            }
            pVar.o();
            g gVarQ = p000a.a.Q(1684108385, pVar, new p044r.o(8));
            pVar.q(8);
            Pair pairCreate = Pair.create(Long.valueOf(pVar.getPosition()), Long.valueOf(gVarQ.f45b));
            this.f37f = ((Long) pairCreate.first).intValue();
            long jLongValue = ((Long) pairCreate.second).longValue();
            long j2 = this.f35d;
            if (j2 != -1 && jLongValue == 4294967295L) {
                jLongValue = j2;
            }
            this.f38g = ((long) this.f37f) + jLongValue;
            long length = pVar.getLength();
            if (length != -1 && this.f38g > length) {
                k.w("WavExtractor", "Data exceeds input length: " + this.f38g + ", " + length);
                this.f38g = length;
            }
            c cVar2 = this.f36e;
            cVar2.getClass();
            cVar2.a(this.f38g, this.f37f);
            this.f34c = 4;
            return 0;
        }
        p044r.o oVar2 = new p044r.o(16);
        long j3 = p000a.a.Q(1718449184, pVar, oVar2).f45b;
        k.g(j3 >= 16);
        pVar.B(oVar2.f4528a, 0, 16);
        oVar2.G(0);
        int iN = oVar2.n();
        int iN2 = oVar2.n();
        int iM = oVar2.m();
        oVar2.m();
        int iN3 = oVar2.n();
        int iN4 = oVar2.n();
        int i6 = ((int) j3) - 16;
        if (i6 > 0) {
            bArr = new byte[i6];
            pVar.B(bArr, 0, i6);
        } else {
            bArr = w.f4548f;
        }
        byte[] bArr2 = bArr;
        pVar.q((int) (pVar.z() - pVar.getPosition()));
        f fVar = new f(iN, iN2, iM, iN3, iN4, bArr2);
        if (iN == 17) {
            this.f36e = new b(this.f32a, this.f33b, fVar);
        } else if (iN == 6) {
            this.f36e = new d(this.f32a, this.f33b, fVar, "audio/g711-alaw", -1);
        } else if (iN == 7) {
            this.f36e = new d(this.f32a, this.f33b, fVar, "audio/g711-mlaw", -1);
        } else {
            if (iN == 1) {
                iY = w.y(iN4);
                i2 = iY;
            } else {
                if (iN != 3) {
                    if (iN == 65534) {
                        iY = w.y(iN4);
                        i2 = iY;
                    }
                } else if (iN4 == 32) {
                    i2 = iY;
                }
                i2 = 0;
            }
            if (i2 == 0) {
                throw D.c("Unsupported WAV format type: " + iN);
            }
            this.f36e = new d(this.f32a, this.f33b, fVar, "audio/raw", i2);
        }
        this.f34c = 3;
        return 0;
    }

    @Override // T.o
    public final void release() {
    }
}
