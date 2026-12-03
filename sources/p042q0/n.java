package p042q0;

import B.z;
import T.H;
import T.I;
import java.io.EOFException;
import p037o.C;
import p037o.C0135m;
import p037o.C0136n;
import p037o.InterfaceC0129g;
import p044r.k;
import p044r.o;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class n implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f4440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f4441b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public l f4446g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0136n f4447h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4443d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4444e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f4445f = w.f4548f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f4442c = new o();

    public n(I i2, j jVar) {
        this.f4440a = i2;
        this.f4441b = jVar;
    }

    @Override // T.I
    public final void a(C0136n c0136n) {
        c0136n.f4139n.getClass();
        String str = c0136n.f4139n;
        k.c(C.h(str) == 3);
        boolean zEquals = c0136n.equals(this.f4447h);
        j jVar = this.f4441b;
        if (!zEquals) {
            this.f4447h = c0136n;
            this.f4446g = jVar.a(c0136n) ? jVar.d(c0136n) : null;
        }
        l lVar = this.f4446g;
        I i2 = this.f4440a;
        if (lVar == null) {
            i2.a(c0136n);
            return;
        }
        C0135m c0135mA = c0136n.a();
        c0135mA.m = C.m("application/x-media3-cues");
        c0135mA.f4098j = str;
        c0135mA.f4105r = Long.MAX_VALUE;
        c0135mA.f4085H = jVar.c(c0136n);
        z.p(c0135mA, i2);
    }

    @Override // T.I
    public final int b(InterfaceC0129g interfaceC0129g, int i2, boolean z2) throws EOFException {
        if (this.f4446g == null) {
            return this.f4440a.b(interfaceC0129g, i2, z2);
        }
        e(i2);
        int i3 = interfaceC0129g.read(this.f4445f, this.f4444e, i2);
        if (i3 != -1) {
            this.f4444e += i3;
            return i3;
        }
        if (z2) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // T.I
    public final void c(o oVar, int i2, int i3) {
        if (this.f4446g == null) {
            this.f4440a.c(oVar, i2, i3);
            return;
        }
        e(i2);
        oVar.f(this.f4445f, this.f4444e, i2);
        this.f4444e += i2;
    }

    @Override // T.I
    public final void d(long j2, int i2, int i3, int i4, H h2) {
        if (this.f4446g == null) {
            this.f4440a.d(j2, i2, i3, i4, h2);
            return;
        }
        k.b("DRM on subtitles is not supported", h2 == null);
        int i5 = (this.f4444e - i4) - i3;
        this.f4446g.f(this.f4445f, i5, i3, k.f4434c, new m(this, j2, i2));
        int i6 = i5 + i3;
        this.f4443d = i6;
        if (i6 == this.f4444e) {
            this.f4443d = 0;
            this.f4444e = 0;
        }
    }

    public final void e(int i2) {
        int length = this.f4445f.length;
        int i3 = this.f4444e;
        if (length - i3 >= i2) {
            return;
        }
        int i4 = i3 - this.f4443d;
        int iMax = Math.max(i4 * 2, i2 + i4);
        byte[] bArr = this.f4445f;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.f4443d, bArr2, 0, i4);
        this.f4443d = 0;
        this.f4444e = i4;
        this.f4445f = bArr2;
    }
}
