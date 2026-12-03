package I;

import H.C0014j;
import H.C0018n;
import T.I;
import T.q;
import java.util.Locale;
import p037o.C0136n;
import p044r.o;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class g implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f951f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f952g;

    public g(C0018n c0018n) {
        this.f951f = c0018n;
        this.f949d = -9223372036854775807L;
        this.f947b = -1;
    }

    @Override // I.i
    public void a(long j2, long j3) {
        this.f949d = j2;
        this.f950e = j3;
        this.f948c = 0;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007e  */
    @Override // I.i
    public void c(o oVar, long j2, int i2, boolean z2) {
        int i3;
        int iA;
        p044r.k.h((I) this.f952g);
        int i4 = this.f947b;
        if (i4 != -1 && i2 != (iA = C0014j.a(i4))) {
            int i5 = w.f4543a;
            Locale locale = Locale.US;
            p044r.k.w("RtpMpeg4Reader", "Received RTP packet with unexpected sequence number. Expected: " + iA + "; received: " + i2 + ". Dropping packet.");
        }
        int iA2 = oVar.a();
        ((I) this.f952g).c(oVar, iA2, 0);
        if (this.f948c == 0) {
            byte[] bArr = oVar.f4528a;
            byte[] bArr2 = {0, 0, 1, -74};
            if (bArr == null) {
                throw new NullPointerException("array");
            }
            int i6 = 0;
            loop0: while (true) {
                if (i6 >= bArr.length - 3) {
                    i6 = -1;
                    break;
                }
                int i7 = 0;
                while (true) {
                    if (i7 >= 4) {
                        break loop0;
                    } else if (bArr[i6 + i7] != bArr2[i7]) {
                        break;
                    } else {
                        i7++;
                    }
                }
                i6++;
            }
            if (i6 != -1) {
                oVar.G(i6 + 4);
                if ((oVar.e() >> 6) == 0) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
            } else {
                i3 = 0;
            }
            this.f946a = i3;
        }
        this.f948c += iA2;
        if (z2) {
            if (this.f949d == -9223372036854775807L) {
                this.f949d = j2;
            }
            ((I) this.f952g).d(p000a.a.T(this.f950e, j2, this.f949d, 90000), this.f946a, this.f948c, 0, null);
            this.f948c = 0;
        }
        this.f947b = i2;
    }

    @Override // I.i
    public void d(q qVar, int i2) {
        I iE = qVar.E(i2, 2);
        this.f952g = iE;
        int i3 = w.f4543a;
        iE.a(((C0018n) this.f951f).f796c);
    }

    public g(int i2, int i3, C0136n c0136n, int i4, Object obj, long j2, long j3) {
        this.f946a = i2;
        this.f947b = i3;
        this.f951f = c0136n;
        this.f948c = i4;
        this.f952g = obj;
        this.f949d = j2;
        this.f950e = j3;
    }

    @Override // I.i
    public void b(long j2) {
    }
}
