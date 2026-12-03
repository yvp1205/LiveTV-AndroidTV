package M;

import T.H;
import T.I;
import p037o.C0136n;
import p037o.InterfaceC0129g;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class c implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0136n f1466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T.n f1467c = new T.n();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0136n f1468d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public I f1469e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f1470f;

    public c(int i2, int i3, C0136n c0136n) {
        this.f1465a = i3;
        this.f1466b = c0136n;
    }

    @Override // T.I
    public final void a(C0136n c0136n) {
        C0136n c0136n2 = this.f1466b;
        if (c0136n2 != null) {
            c0136n = c0136n.d(c0136n2);
        }
        this.f1468d = c0136n;
        I i2 = this.f1469e;
        int i3 = w.f4543a;
        i2.a(c0136n);
    }

    @Override // T.I
    public final int b(InterfaceC0129g interfaceC0129g, int i2, boolean z2) {
        I i3 = this.f1469e;
        int i4 = w.f4543a;
        return i3.b(interfaceC0129g, i2, z2);
    }

    @Override // T.I
    public final void c(p044r.o oVar, int i2, int i3) {
        I i4 = this.f1469e;
        int i5 = w.f4543a;
        i4.c(oVar, i2, 0);
    }

    @Override // T.I
    public final void d(long j2, int i2, int i3, int i4, H h2) {
        long j3 = this.f1470f;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            this.f1469e = this.f1467c;
        }
        I i5 = this.f1469e;
        int i6 = w.f4543a;
        i5.d(j2, i2, i3, i4, h2);
    }
}
