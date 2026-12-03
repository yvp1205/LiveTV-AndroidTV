package p035n0;

import T.I;
import p044r.o;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f3804a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u f3807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f3808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3809f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3810g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3811h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3812i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3815l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f3805b = new t();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f3806c = new o();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final o f3813j = new o(1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final o f3814k = new o();

    public j(I i2, u uVar, g gVar) {
        this.f3804a = i2;
        this.f3807d = uVar;
        this.f3808e = gVar;
        this.f3807d = uVar;
        this.f3808e = gVar;
        i2.a(uVar.f3935a.f3908g);
        e();
    }

    public final int a() {
        int i2;
        if (this.f3815l) {
            i2 = this.f3805b.f3928j[this.f3809f] ? 1 : 0;
        } else {
            i2 = this.f3807d.f3941g[this.f3809f];
        }
        return b() != null ? i2 | 1073741824 : i2;
    }

    public final s b() {
        if (this.f3815l) {
            t tVar = this.f3805b;
            g gVar = tVar.f3919a;
            int i2 = w.f4543a;
            int i3 = gVar.f3796a;
            s sVar = tVar.m;
            if (sVar == null) {
                s[] sVarArr = this.f3807d.f3935a.f3913l;
                sVar = sVarArr == null ? null : sVarArr[i3];
            }
            if (sVar != null && sVar.f3914a) {
                return sVar;
            }
        }
        return null;
    }

    public final boolean c() {
        this.f3809f++;
        if (!this.f3815l) {
            return false;
        }
        int i2 = this.f3810g + 1;
        this.f3810g = i2;
        int[] iArr = this.f3805b.f3925g;
        int i3 = this.f3811h;
        if (i2 != iArr[i3]) {
            return true;
        }
        this.f3811h = i3 + 1;
        this.f3810g = 0;
        return false;
    }

    public final int d(int i2, int i3) {
        o oVar;
        s sVarB = b();
        if (sVarB == null) {
            return 0;
        }
        int length = sVarB.f3917d;
        t tVar = this.f3805b;
        if (length != 0) {
            oVar = tVar.f3931n;
        } else {
            byte[] bArr = sVarB.f3918e;
            int i4 = w.f4543a;
            int length2 = bArr.length;
            o oVar2 = this.f3814k;
            oVar2.E(bArr, length2);
            length = bArr.length;
            oVar = oVar2;
        }
        boolean z2 = tVar.f3929k && tVar.f3930l[this.f3809f];
        boolean z3 = z2 || i3 != 0;
        o oVar3 = this.f3813j;
        oVar3.f4528a[0] = (byte) ((z3 ? 128 : 0) | length);
        oVar3.G(0);
        I i5 = this.f3804a;
        i5.c(oVar3, 1, 1);
        i5.c(oVar, length, 1);
        if (!z3) {
            return length + 1;
        }
        o oVar4 = this.f3806c;
        if (!z2) {
            oVar4.D(8);
            byte[] bArr2 = oVar4.f4528a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = (byte) 0;
            bArr2[3] = (byte) (i3 & 255);
            bArr2[4] = (byte) ((i2 >> 24) & 255);
            bArr2[5] = (byte) ((i2 >> 16) & 255);
            bArr2[6] = (byte) ((i2 >> 8) & 255);
            bArr2[7] = (byte) (i2 & 255);
            i5.c(oVar4, 8, 1);
            return length + 9;
        }
        o oVar5 = tVar.f3931n;
        int iA = oVar5.A();
        oVar5.H(-2);
        int i6 = (iA * 6) + 2;
        if (i3 != 0) {
            oVar4.D(i6);
            byte[] bArr3 = oVar4.f4528a;
            oVar5.f(bArr3, 0, i6);
            int i7 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i3;
            bArr3[2] = (byte) ((i7 >> 8) & 255);
            bArr3[3] = (byte) (i7 & 255);
        } else {
            oVar4 = oVar5;
        }
        i5.c(oVar4, i6, 1);
        return length + 1 + i6;
    }

    public final void e() {
        t tVar = this.f3805b;
        tVar.f3922d = 0;
        tVar.f3933p = 0L;
        tVar.f3934q = false;
        tVar.f3929k = false;
        tVar.f3932o = false;
        tVar.m = null;
        this.f3809f = 0;
        this.f3811h = 0;
        this.f3810g = 0;
        this.f3812i = 0;
        this.f3815l = false;
    }
}
