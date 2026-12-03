package L;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: renamed from: L.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0063t implements p048t.h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p048t.h f1432j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f1433k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final P f1434l;
    public final byte[] m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1435n;

    public C0063t(p048t.h hVar, int i2, P p2) {
        p044r.k.c(i2 > 0);
        this.f1432j = hVar;
        this.f1433k = i2;
        this.f1434l = p2;
        this.m = new byte[1];
        this.f1435n = i2;
    }

    @Override // p048t.h
    public final long c(p048t.k kVar) {
        throw new UnsupportedOperationException();
    }

    @Override // p048t.h
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // p048t.h
    public final Map l() {
        return this.f1432j.l();
    }

    @Override // p048t.h
    public final void p(p048t.z zVar) {
        zVar.getClass();
        this.f1432j.p(zVar);
    }

    @Override // p037o.InterfaceC0129g
    public final int read(byte[] bArr, int i2, int i3) {
        int i4 = this.f1435n;
        p048t.h hVar = this.f1432j;
        if (i4 == 0) {
            byte[] bArr2 = this.m;
            if (hVar.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & 255) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    int i7 = 0;
                    while (i6 > 0) {
                        int i8 = hVar.read(bArr3, i7, i6);
                        if (i8 != -1) {
                            i7 += i8;
                            i6 -= i8;
                        }
                    }
                    while (i5 > 0 && bArr3[i5 - 1] == 0) {
                        i5--;
                    }
                    if (i5 > 0) {
                        p044r.o oVar = new p044r.o(bArr3, i5);
                        P p2 = this.f1434l;
                        long jMax = !p2.f1231u ? p2.f1228r : Math.max(p2.f1232v.w(true), p2.f1228r);
                        int iA = oVar.a();
                        T.I i9 = p2.f1230t;
                        i9.getClass();
                        i9.c(oVar, iA, 0);
                        i9.d(jMax, 1, iA, 0, null);
                        p2.f1231u = true;
                    }
                }
                this.f1435n = this.f1433k;
            }
            return -1;
        }
        int i10 = hVar.read(bArr, i2, Math.min(this.f1435n, i3));
        if (i10 != -1) {
            this.f1435n -= i10;
        }
        return i10;
    }

    @Override // p048t.h
    public final Uri v() {
        return this.f1432j.v();
    }
}
