package p042q0;

import T.I;
import T.o;
import T.p;
import T.q;
import T.s;
import T.z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import p000a.a;
import p037o.C;
import p037o.C0135m;
import p037o.C0136n;
import p037o.D;
import p044r.k;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class h implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f4422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0136n f4423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f4424c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public I f4427f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4428g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4429h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long[] f4430i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f4431j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f4426e = w.f4548f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p044r.o f4425d = new p044r.o();

    public h(l lVar, C0136n c0136n) {
        this.f4422a = lVar;
        C0135m c0135mA = c0136n.a();
        c0135mA.m = C.m("application/x-media3-cues");
        c0135mA.f4098j = c0136n.f4139n;
        c0135mA.f4085H = lVar.h();
        this.f4423b = new C0136n(c0135mA);
        this.f4424c = new ArrayList();
        this.f4429h = 0;
        this.f4430i = w.f4549g;
        this.f4431j = -9223372036854775807L;
    }

    @Override // T.o
    public final void a(long j2, long j3) {
        int i2 = this.f4429h;
        k.g((i2 == 0 || i2 == 5) ? false : true);
        this.f4431j = j3;
        if (this.f4429h == 2) {
            this.f4429h = 1;
        }
        if (this.f4429h == 4) {
            this.f4429h = 3;
        }
    }

    public final void b(g gVar) {
        k.h(this.f4427f);
        byte[] bArr = gVar.f4421k;
        int length = bArr.length;
        p044r.o oVar = this.f4425d;
        oVar.getClass();
        oVar.E(bArr, bArr.length);
        this.f4427f.c(oVar, length, 0);
        this.f4427f.d(gVar.f4420j, 1, length, 0, null);
    }

    @Override // T.o
    public final void c(q qVar) {
        k.g(this.f4429h == 0);
        I iE = qVar.E(0, 3);
        this.f4427f = iE;
        iE.a(this.f4423b);
        qVar.k();
        qVar.s(new z(-9223372036854775807L, new long[]{0}, new long[]{0}));
        this.f4429h = 1;
    }

    @Override // T.o
    public final boolean g(p pVar) {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0084 A[Catch: RuntimeException -> 0x00c7, TryCatch #0 {RuntimeException -> 0x00c7, blocks: (B:33:0x007e, B:35:0x0084, B:38:0x008f, B:39:0x00b2, B:41:0x00b8, B:44:0x00c9, B:37:0x008c), top: B:68:0x007e }] */
    /* JADX WARN: Code duplicated, block: B:37:0x008c A[Catch: RuntimeException -> 0x00c7, TryCatch #0 {RuntimeException -> 0x00c7, blocks: (B:33:0x007e, B:35:0x0084, B:38:0x008f, B:39:0x00b2, B:41:0x00b8, B:44:0x00c9, B:37:0x008c), top: B:68:0x007e }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b8 A[Catch: RuntimeException -> 0x00c7, LOOP:1: B:39:0x00b2->B:41:0x00b8, LOOP_END, TryCatch #0 {RuntimeException -> 0x00c7, blocks: (B:33:0x007e, B:35:0x0084, B:38:0x008f, B:39:0x00b2, B:41:0x00b8, B:44:0x00c9, B:37:0x008c), top: B:68:0x007e }] */
    /* JADX WARN: Code duplicated, block: B:68:0x007e A[EXC_TOP_SPLITTER, PHI: r22
  0x007e: PHI (r22v4 int) = (r22v5 int), (r22v6 int) binds: [B:32:0x007c, B:29:0x0077] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @Override // T.o
    public final int i(p pVar, s sVar) throws D {
        int i2;
        long j2;
        k kVar;
        int i3;
        int i4 = this.f4429h;
        k.g((i4 == 0 || i4 == 5) ? false : true);
        if (this.f4429h == 1) {
            int iK = pVar.getLength() != -1 ? a.k(pVar.getLength()) : 1024;
            if (iK > this.f4426e.length) {
                this.f4426e = new byte[iK];
            }
            this.f4428g = 0;
            this.f4429h = 2;
        }
        int i5 = this.f4429h;
        ArrayList arrayList = this.f4424c;
        if (i5 == 2) {
            byte[] bArr = this.f4426e;
            if (bArr.length == this.f4428g) {
                this.f4426e = Arrays.copyOf(bArr, bArr.length + 1024);
            }
            byte[] bArr2 = this.f4426e;
            int i6 = this.f4428g;
            int i7 = pVar.read(bArr2, i6, bArr2.length - i6);
            if (i7 != -1) {
                this.f4428g += i7;
            }
            long length = pVar.getLength();
            if (length != -1) {
                i2 = 0;
                if (this.f4428g == length) {
                    try {
                        j2 = this.f4431j;
                        if (j2 != -9223372036854775807L) {
                            kVar = new k(j2, true);
                        } else {
                            kVar = k.f4434c;
                        }
                        this.f4422a.f(this.f4426e, 0, this.f4428g, kVar, new E.w(this, 8));
                        Collections.sort(arrayList);
                        this.f4430i = new long[arrayList.size()];
                        for (i3 = i2; i3 < arrayList.size(); i3++) {
                            this.f4430i[i3] = ((g) arrayList.get(i3)).f4420j;
                        }
                        this.f4426e = w.f4548f;
                        this.f4429h = 4;
                    } catch (RuntimeException e2) {
                        throw D.a(e2, "SubtitleParser failed.");
                    }
                }
            } else {
                i2 = 0;
            }
            if (i7 == -1) {
                j2 = this.f4431j;
                if (j2 != -9223372036854775807L) {
                    kVar = new k(j2, true);
                } else {
                    kVar = k.f4434c;
                }
                this.f4422a.f(this.f4426e, 0, this.f4428g, kVar, new E.w(this, 8));
                Collections.sort(arrayList);
                this.f4430i = new long[arrayList.size()];
                while (i3 < arrayList.size()) {
                    this.f4430i[i3] = ((g) arrayList.get(i3)).f4420j;
                }
                this.f4426e = w.f4548f;
                this.f4429h = 4;
            }
        } else {
            i2 = 0;
        }
        if (this.f4429h == 3) {
            if (pVar.e(pVar.getLength() != -1 ? a.k(pVar.getLength()) : 1024) == -1) {
                long j3 = this.f4431j;
                for (int iE = j3 == -9223372036854775807L ? i2 : w.e(this.f4430i, j3, true); iE < arrayList.size(); iE++) {
                    b((g) arrayList.get(iE));
                }
                this.f4429h = 4;
            }
        }
        if (this.f4429h == 4) {
            return -1;
        }
        return i2;
    }

    @Override // T.o
    public final void release() {
        if (this.f4429h == 5) {
            return;
        }
        this.f4422a.reset();
        this.f4429h = 5;
    }
}
