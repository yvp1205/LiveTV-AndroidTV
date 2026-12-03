package U;

import E.B;
import T.C;
import T.I;
import T.n;
import T.o;
import T.p;
import T.q;
import T.s;
import T.t;
import T.z;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import p037o.C0135m;
import p037o.D;
import p044r.k;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class a implements o {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f2419q = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f2420r = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final byte[] f2421s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final byte[] f2422t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f2424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f2426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2428f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2430h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f2431i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public q f2432j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public I f2433k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public I f2434l;
    public C m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f2435n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f2436o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f2437p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f2423a = new byte[1];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2429g = -1;

    static {
        int i2 = w.f4543a;
        Charset charset = StandardCharsets.UTF_8;
        f2421s = "#!AMR\n".getBytes(charset);
        f2422t = "#!AMR-WB\n".getBytes(charset);
    }

    public a() {
        n nVar = new n();
        this.f2424b = nVar;
        this.f2434l = nVar;
    }

    @Override // T.o
    public final void a(long j2, long j3) {
        this.f2426d = 0L;
        this.f2427e = 0;
        this.f2428f = 0;
        this.f2436o = j3;
        C c2 = this.m;
        if (!(c2 instanceof z)) {
            if (j2 == 0 || !(c2 instanceof p032m0.a)) {
                this.f2431i = 0L;
                return;
            } else {
                p032m0.a aVar = (p032m0.a) c2;
                this.f2431i = (Math.max(0L, j2 - aVar.f3674b) * 8000000) / ((long) aVar.f3677e);
                return;
            }
        }
        z zVar = (z) c2;
        B b2 = zVar.f2417b;
        long jF = b2.f476j == 0 ? -9223372036854775807L : b2.f(w.b(zVar.f2416a, j2));
        this.f2431i = jF;
        if (Math.abs(this.f2436o - jF) < 20000) {
            return;
        }
        this.f2435n = true;
        this.f2434l = this.f2424b;
    }

    public final int b(p pVar) throws D {
        boolean z2;
        pVar.o();
        byte[] bArr = this.f2423a;
        pVar.B(bArr, 0, 1);
        byte b2 = bArr[0];
        if ((b2 & 131) > 0) {
            throw D.a(null, "Invalid padding bits for frame header " + ((int) b2));
        }
        int i2 = (b2 >> 3) & 15;
        if (i2 >= 0 && i2 <= 15 && (((z2 = this.f2425c) && (i2 < 10 || i2 > 13)) || (!z2 && (i2 < 12 || i2 > 14)))) {
            return z2 ? f2420r[i2] : f2419q[i2];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.f2425c ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i2);
        throw D.a(null, sb.toString());
    }

    @Override // T.o
    public final void c(q qVar) {
        this.f2432j = qVar;
        I iE = qVar.E(0, 1);
        this.f2433k = iE;
        this.f2434l = iE;
        qVar.k();
    }

    public final boolean d(p pVar) {
        pVar.o();
        byte[] bArr = f2421s;
        byte[] bArr2 = new byte[bArr.length];
        pVar.B(bArr2, 0, bArr.length);
        if (Arrays.equals(bArr2, bArr)) {
            this.f2425c = false;
            pVar.q(bArr.length);
            return true;
        }
        pVar.o();
        byte[] bArr3 = f2422t;
        byte[] bArr4 = new byte[bArr3.length];
        pVar.B(bArr4, 0, bArr3.length);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.f2425c = true;
        pVar.q(bArr3.length);
        return true;
    }

    @Override // T.o
    public final boolean g(p pVar) {
        return d(pVar);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00df A[PHI: r4
  0x00df: PHI (r4v1 T.p) = (r4v0 T.p), (r4v5 T.p) binds: [B:50:0x00dd, B:53:0x00eb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f6  */
    @Override // T.o
    public final int i(p pVar, s sVar) throws D {
        p pVar2;
        int iB;
        int i2;
        k.h(this.f2433k);
        int i3 = w.f4543a;
        if (pVar.getPosition() == 0 && !d(pVar)) {
            throw D.a(null, "Could not find AMR header.");
        }
        if (!this.f2437p) {
            this.f2437p = true;
            boolean z2 = this.f2425c;
            String str = z2 ? "audio/amr-wb" : "audio/3gpp";
            int i4 = z2 ? 16000 : 8000;
            int i5 = z2 ? f2420r[8] : f2419q[7];
            I i6 = this.f2434l;
            C0135m c0135m = new C0135m();
            c0135m.m = p037o.C.m(str);
            c0135m.f4101n = i5;
            c0135m.f4079B = 1;
            c0135m.f4080C = i4;
            B.z.p(c0135m, i6);
        }
        int i7 = 0;
        if (this.f2428f == 0) {
            try {
                int iB2 = b(pVar);
                this.f2427e = iB2;
                this.f2428f = iB2;
                if (this.f2429g == -1) {
                    pVar.getPosition();
                    this.f2429g = this.f2427e;
                }
                if (this.f2429g == this.f2427e) {
                    this.f2430h++;
                }
                C c2 = this.m;
                if (c2 instanceof z) {
                    z zVar = (z) c2;
                    long j2 = this.f2431i + this.f2426d + 20000;
                    long position = pVar.getPosition() + ((long) this.f2427e);
                    B b2 = zVar.f2417b;
                    int i8 = b2.f476j;
                    if (i8 == 0 || j2 - b2.f(i8 - 1) >= 100000) {
                        B b3 = zVar.f2416a;
                        B b4 = zVar.f2417b;
                        if (b4.f476j == 0 && j2 > 0) {
                            b3.b(0L);
                            b4.b(0L);
                        }
                        b3.b(position);
                        b4.b(j2);
                    }
                    if (this.f2435n && Math.abs(this.f2436o - j2) < 20000) {
                        this.f2435n = false;
                        this.f2434l = this.f2433k;
                    }
                }
                pVar2 = pVar;
                iB = this.f2434l.b(pVar2, this.f2428f, true);
                if (iB == -1) {
                    i7 = -1;
                } else {
                    i2 = this.f2428f - iB;
                    this.f2428f = i2;
                    if (i2 <= 0) {
                        this.f2434l.d(this.f2426d + this.f2431i, 1, this.f2427e, 0, null);
                        this.f2426d += 20000;
                    }
                }
            } catch (EOFException unused) {
                pVar2 = pVar;
            }
        } else {
            pVar2 = pVar;
            iB = this.f2434l.b(pVar2, this.f2428f, true);
            if (iB == -1) {
                i7 = -1;
            } else {
                i2 = this.f2428f - iB;
                this.f2428f = i2;
                if (i2 <= 0) {
                    this.f2434l.d(this.f2426d + this.f2431i, 1, this.f2427e, 0, null);
                    this.f2426d += 20000;
                }
            }
        }
        pVar2.getLength();
        if (this.m == null) {
            t tVar = new t(-9223372036854775807L);
            this.m = tVar;
            this.f2432j.s(tVar);
        }
        if (i7 == -1) {
            C c3 = this.m;
            if (c3 instanceof z) {
                ((z) c3).f2418c = this.f2431i + this.f2426d;
                this.f2432j.s(c3);
            }
        }
        return i7;
    }

    @Override // T.o
    public final void release() {
    }
}
