package I;

import H.C0014j;
import H.C0018n;
import T.I;
import T.q;
import java.util.Locale;
import java.util.TreeMap;
import p037o.D;
import p044r.o;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class e implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f932e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f933f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f934g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f935h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f936i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f937j;

    public e(String str, String str2, long j2, int i2, int i3, int i4, int[] iArr, TreeMap treeMap) {
        this.f928a = 2;
        this.f929b = str;
        this.f930c = str2;
        this.f934g = j2;
        this.f937j = 0L;
        this.f933f = i2;
        this.f935h = i3;
        this.f936i = i4;
        this.f931d = iArr;
        this.f932e = treeMap;
    }

    @Override // I.i
    public void a(long j2, long j3) {
        switch (this.f928a) {
            case 0:
                this.f934g = j2;
                this.f936i = 0;
                this.f937j = j3;
                break;
            default:
                this.f934g = j2;
                this.f936i = 0;
                this.f937j = j3;
                break;
        }
    }

    @Override // I.i
    public void b(long j2) {
        int i2 = this.f928a;
    }

    @Override // I.i
    public void c(o oVar, long j2, int i2, boolean z2) throws D {
        int i3;
        int i4 = this.f928a;
        Object obj = this.f929b;
        int i5 = 1;
        switch (i4) {
            case 0:
                try {
                    int i6 = oVar.f4528a[0] & 31;
                    p044r.k.h((I) this.f932e);
                    if (i6 > 0 && i6 < 24) {
                        int iA = oVar.a();
                        this.f936i = g() + this.f936i;
                        ((I) this.f932e).c(oVar, iA, 0);
                        this.f936i += iA;
                        this.f933f = (oVar.f4528a[0] & 31) == 5 ? 1 : 0;
                    } else if (i6 == 24) {
                        oVar.u();
                        while (oVar.a() > 4) {
                            int iA2 = oVar.A();
                            this.f936i = g() + this.f936i;
                            ((I) this.f932e).c(oVar, iA2, 0);
                            this.f936i += iA2;
                        }
                        this.f933f = 0;
                    } else {
                        if (i6 != 28) {
                            throw D.b(String.format("RTP H264 packetization mode [%d] not supported.", Integer.valueOf(i6)), null);
                        }
                        o oVar2 = (o) obj;
                        byte[] bArr = oVar.f4528a;
                        byte b2 = bArr[0];
                        byte b3 = bArr[1];
                        int i7 = (b2 & 224) | (b3 & 31);
                        boolean z3 = (b3 & 128) > 0;
                        boolean z4 = (b3 & 64) > 0;
                        if (z3) {
                            this.f936i = g() + this.f936i;
                            byte[] bArr2 = oVar.f4528a;
                            i3 = 1;
                            bArr2[1] = (byte) i7;
                            oVar2.getClass();
                            oVar2.E(bArr2, bArr2.length);
                            oVar2.G(1);
                        } else {
                            i3 = 1;
                            int iA3 = C0014j.a(this.f935h);
                            if (i2 != iA3) {
                                int i8 = w.f4543a;
                                Locale locale = Locale.US;
                                p044r.k.w("RtpH264Reader", "Received RTP packet with unexpected sequence number. Expected: " + iA3 + "; received: " + i2 + ". Dropping packet.");
                            } else {
                                byte[] bArr3 = oVar.f4528a;
                                oVar2.getClass();
                                oVar2.E(bArr3, bArr3.length);
                                oVar2.G(2);
                            }
                        }
                        int iA4 = oVar2.a();
                        ((I) this.f932e).c(oVar2, iA4, 0);
                        this.f936i += iA4;
                        if (z4) {
                            this.f933f = (i7 & 31) == 5 ? i3 : 0;
                        }
                    }
                    if (z2) {
                        if (this.f934g == -9223372036854775807L) {
                            this.f934g = j2;
                        }
                        ((I) this.f932e).d(p000a.a.T(this.f937j, j2, this.f934g, 90000), this.f933f, this.f936i, 0, null);
                        this.f936i = 0;
                    }
                    this.f935h = i2;
                    return;
                } catch (IndexOutOfBoundsException e2) {
                    throw D.b(null, e2);
                }
            default:
                o oVar3 = (o) this.f930c;
                byte[] bArr4 = oVar.f4528a;
                if (bArr4.length == 0) {
                    throw D.b("Empty RTP data packet.", null);
                }
                int i9 = (bArr4[0] >> 1) & 63;
                p044r.k.h((I) this.f932e);
                if (i9 >= 0 && i9 < 48) {
                    int iA5 = oVar.a();
                    int i10 = this.f936i;
                    oVar3.G(0);
                    int iA6 = oVar3.a();
                    I i11 = (I) this.f932e;
                    i11.getClass();
                    i11.c(oVar3, iA6, 0);
                    this.f936i = iA6 + i10;
                    ((I) this.f932e).c(oVar, iA5, 0);
                    this.f936i += iA5;
                    int i12 = (oVar.f4528a[0] >> 1) & 63;
                    if (i12 != 19 && i12 != 20) {
                        i5 = 0;
                    }
                    this.f933f = i5;
                } else {
                    if (i9 == 48) {
                        throw new UnsupportedOperationException("need to implement processAggregationPacket");
                    }
                    if (i9 != 49) {
                        throw D.b(String.format("RTP H265 payload type [%d] not supported.", Integer.valueOf(i9)), null);
                    }
                    o oVar4 = (o) obj;
                    byte[] bArr5 = oVar.f4528a;
                    if (bArr5.length < 3) {
                        throw D.b("Malformed FU header.", null);
                    }
                    int i13 = bArr5[1] & 7;
                    byte b4 = bArr5[2];
                    int i14 = b4 & 63;
                    boolean z5 = (b4 & 128) > 0;
                    boolean z6 = (b4 & 64) > 0;
                    if (z5) {
                        int i15 = this.f936i;
                        oVar3.G(0);
                        int iA7 = oVar3.a();
                        I i16 = (I) this.f932e;
                        i16.getClass();
                        i16.c(oVar3, iA7, 0);
                        this.f936i = iA7 + i15;
                        byte[] bArr6 = oVar.f4528a;
                        bArr6[1] = (byte) ((i14 << 1) & 127);
                        bArr6[2] = (byte) i13;
                        oVar4.getClass();
                        oVar4.E(bArr6, bArr6.length);
                        oVar4.G(1);
                    } else {
                        int i17 = (this.f935h + 1) % 65535;
                        if (i2 != i17) {
                            int i18 = w.f4543a;
                            Locale locale2 = Locale.US;
                            p044r.k.w("RtpH265Reader", "Received RTP packet with unexpected sequence number. Expected: " + i17 + "; received: " + i2 + ". Dropping packet.");
                        } else {
                            oVar4.getClass();
                            oVar4.E(bArr5, bArr5.length);
                            oVar4.G(3);
                        }
                    }
                    int iA8 = oVar4.a();
                    ((I) this.f932e).c(oVar4, iA8, 0);
                    this.f936i += iA8;
                    if (z6) {
                        this.f933f = (i14 == 19 || i14 == 20) ? 1 : 0;
                    }
                }
                if (z2) {
                    if (this.f934g == -9223372036854775807L) {
                        this.f934g = j2;
                    }
                    ((I) this.f932e).d(p000a.a.T(this.f937j, j2, this.f934g, 90000), this.f933f, this.f936i, 0, null);
                    this.f936i = 0;
                }
                this.f935h = i2;
                return;
        }
    }

    @Override // I.i
    public void d(q qVar, int i2) {
        switch (this.f928a) {
            case 0:
                I iE = qVar.E(i2, 2);
                this.f932e = iE;
                int i3 = w.f4543a;
                iE.a(((C0018n) this.f931d).f796c);
                break;
            default:
                I iE2 = qVar.E(i2, 2);
                this.f932e = iE2;
                iE2.a(((C0018n) this.f931d).f796c);
                break;
        }
    }

    public int g() {
        o oVar = (o) this.f930c;
        oVar.G(0);
        int iA = oVar.a();
        I i2 = (I) this.f932e;
        i2.getClass();
        i2.c(oVar, iA, 0);
        return iA;
    }

    public e(C0018n c0018n, int i2) {
        this.f928a = i2;
        switch (i2) {
            case 1:
                this.f929b = new o();
                this.f930c = new o(p046s.o.f4711a);
                this.f931d = c0018n;
                this.f934g = -9223372036854775807L;
                this.f935h = -1;
                break;
            default:
                this.f930c = new o(p046s.o.f4711a);
                this.f931d = c0018n;
                this.f929b = new o();
                this.f934g = -9223372036854775807L;
                this.f935h = -1;
                break;
        }
    }

    private final void e(long j2) {
    }

    private final void f(long j2) {
    }
}
