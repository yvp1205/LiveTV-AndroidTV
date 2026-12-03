package p035n0;

import android.util.SparseArray;
import p037o.C0136n;
import p044r.k;
import p044r.o;
import p044r.w;
import p046s.c;

/* JADX INFO: loaded from: classes.dex */
public final class e implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f3794c;

    public e(int i2, int i3, SparseArray sparseArray) {
        this.f3792a = i2;
        this.f3793b = i3;
        this.f3794c = sparseArray;
    }

    @Override // p035n0.b
    public int a() {
        return this.f3792a;
    }

    @Override // p035n0.b
    public int b() {
        return this.f3793b;
    }

    @Override // p035n0.b
    public int c() {
        int i2 = this.f3792a;
        return i2 == -1 ? ((o) this.f3794c).y() : i2;
    }

    public e(c cVar, C0136n c0136n) {
        o oVar = cVar.f4655l;
        this.f3794c = oVar;
        oVar.G(12);
        int iY = oVar.y();
        if ("audio/raw".equals(c0136n.f4139n)) {
            int iZ = w.z(c0136n.f4118E, c0136n.f4116C);
            if (iY == 0 || iY % iZ != 0) {
                k.w("BoxParsers", "Audio sample size mismatch. stsd sample size: " + iZ + ", stsz sample size: " + iY);
                iY = iZ;
            }
        }
        this.f3792a = iY == 0 ? -1 : iY;
        this.f3793b = oVar.y();
    }
}
