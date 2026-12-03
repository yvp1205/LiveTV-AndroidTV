package S;

import java.nio.ByteBuffer;
import p031l1.n;
import p037o.C0136n;
import p044r.o;
import p044r.w;
import p050u.f;
import p052v.AbstractC0154f;
import p052v.B;

/* JADX INFO: loaded from: classes.dex */
public final class a extends AbstractC0154f {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final f f2135A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final o f2136B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public B f2137C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public long f2138D;

    public a() {
        super(6);
        this.f2135A = new f(1);
        this.f2136B = new o();
    }

    @Override // p052v.AbstractC0154f
    public final int B(C0136n c0136n) {
        return "application/x-camera-motion".equals(c0136n.f4139n) ? AbstractC0154f.f(4, 0, 0, 0) : AbstractC0154f.f(0, 0, 0, 0);
    }

    @Override // p052v.AbstractC0154f, p052v.d0
    public final void b(int i2, Object obj) {
        if (i2 == 8) {
            this.f2137C = (B) obj;
        }
    }

    @Override // p052v.AbstractC0154f
    public final String j() {
        return "CameraMotionRenderer";
    }

    @Override // p052v.AbstractC0154f
    public final boolean l() {
        return k();
    }

    @Override // p052v.AbstractC0154f
    public final boolean n() {
        return true;
    }

    @Override // p052v.AbstractC0154f
    public final void o() {
        B b2 = this.f2137C;
        if (b2 != null) {
            b2.c();
        }
    }

    @Override // p052v.AbstractC0154f
    public final void q(long j2, boolean z2) {
        this.f2138D = Long.MIN_VALUE;
        B b2 = this.f2137C;
        if (b2 != null) {
            b2.c();
        }
    }

    @Override // p052v.AbstractC0154f
    public final void x(long j2, long j3) {
        float[] fArr;
        while (!k() && this.f2138D < 100000 + j2) {
            f fVar = this.f2135A;
            fVar.h();
            n nVar = this.f5176l;
            nVar.j();
            if (w(nVar, fVar, 0) != -4 || fVar.g(4)) {
                return;
            }
            long j4 = fVar.f4876p;
            this.f2138D = j4;
            boolean z2 = j4 < this.f5184u;
            if (this.f2137C != null && !z2) {
                fVar.k();
                ByteBuffer byteBuffer = fVar.f4874n;
                int i2 = w.f4543a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] bArrArray = byteBuffer.array();
                    int iLimit = byteBuffer.limit();
                    o oVar = this.f2136B;
                    oVar.E(bArrArray, iLimit);
                    oVar.G(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i3 = 0; i3 < 3; i3++) {
                        fArr2[i3] = Float.intBitsToFloat(oVar.j());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.f2137C.a();
                }
            }
        }
    }
}
