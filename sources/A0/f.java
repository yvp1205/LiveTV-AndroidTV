package A0;

import p044r.o;

/* JADX INFO: loaded from: classes.dex */
public final class f implements p035n0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f39a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f40b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f42d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f43e;

    public f(int i2, int i3, int i4, int i5, int i6, byte[] bArr) {
        this.f39a = i3;
        this.f40b = i4;
        this.f41c = i5;
        this.f42d = i6;
        this.f43e = bArr;
    }

    @Override // p035n0.b
    public int a() {
        return -1;
    }

    @Override // p035n0.b
    public int b() {
        return this.f39a;
    }

    @Override // p035n0.b
    public int c() {
        o oVar = (o) this.f43e;
        int i2 = this.f40b;
        if (i2 == 8) {
            return oVar.u();
        }
        if (i2 == 16) {
            return oVar.A();
        }
        int i3 = this.f41c;
        this.f41c = i3 + 1;
        if (i3 % 2 != 0) {
            return this.f42d & 15;
        }
        int iU = oVar.u();
        this.f42d = iU;
        return (iU & 240) >> 4;
    }

    public f(p046s.c cVar) {
        o oVar = cVar.f4655l;
        this.f43e = oVar;
        oVar.G(12);
        this.f40b = oVar.y() & 255;
        this.f39a = oVar.y();
    }
}
