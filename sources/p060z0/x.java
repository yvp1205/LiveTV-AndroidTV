package p060z0;

import T.p;
import p044r.o;
import p044r.t;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f6204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f6205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f6209g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f6210h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f6211i;

    public x(int i2) {
        this.f6203a = i2;
        switch (i2) {
            case 1:
                this.f6204b = new t(0L);
                this.f6209g = -9223372036854775807L;
                this.f6210h = -9223372036854775807L;
                this.f6211i = -9223372036854775807L;
                this.f6205c = new o();
                break;
            default:
                this.f6204b = new t(0L);
                this.f6209g = -9223372036854775807L;
                this.f6210h = -9223372036854775807L;
                this.f6211i = -9223372036854775807L;
                this.f6205c = new o();
                break;
        }
    }

    public static int b(byte[] bArr, int i2) {
        return (bArr[i2 + 3] & 255) | ((bArr[i2] & 255) << 24) | ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2 + 2] & 255) << 8);
    }

    public static long c(o oVar) {
        int i2 = oVar.f4529b;
        if (oVar.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        oVar.f(bArr, 0, 9);
        oVar.G(i2);
        byte b2 = bArr[0];
        if ((b2 & 196) == 68) {
            byte b3 = bArr[2];
            if ((b3 & 4) == 4) {
                byte b4 = bArr[4];
                if ((b4 & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3) {
                    long j2 = b2;
                    long j3 = b3;
                    return ((j3 & 3) << 13) | ((j2 & 3) << 28) | (((56 & j2) >> 3) << 30) | ((((long) bArr[1]) & 255) << 20) | (((j3 & 248) >> 3) << 15) | ((((long) bArr[3]) & 255) << 5) | ((((long) b4) & 248) >> 3);
                }
            }
        }
        return -9223372036854775807L;
    }

    public final void a(p pVar) {
        switch (this.f6203a) {
            case 0:
                byte[] bArr = w.f4548f;
                o oVar = this.f6205c;
                oVar.getClass();
                oVar.E(bArr, bArr.length);
                this.f6206d = true;
                pVar.o();
                break;
            default:
                byte[] bArr2 = w.f4548f;
                o oVar2 = this.f6205c;
                oVar2.getClass();
                oVar2.E(bArr2, bArr2.length);
                this.f6206d = true;
                pVar.o();
                break;
        }
    }
}
