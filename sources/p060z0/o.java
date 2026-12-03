package p060z0;

import T.I;
import T.K;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f6078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f6079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6080c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final K f6083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f6084g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6085h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6086i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f6087j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f6089l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f6092p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f6093q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f6094r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f6095s;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseArray f6081d = new SparseArray();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseArray f6082e = new SparseArray();
    public n m = new n();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public n f6090n = new n();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f6088k = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f6091o = false;

    public o(I i2, boolean z2, boolean z3) {
        this.f6078a = i2;
        this.f6079b = z2;
        this.f6080c = z3;
        byte[] bArr = new byte[128];
        this.f6084g = bArr;
        this.f6083f = new K(bArr, 0, 0);
        n nVar = this.f6090n;
        nVar.f6064b = false;
        nVar.f6063a = false;
    }

    public final void a() {
        boolean z2;
        int i2;
        boolean z3 = false;
        if (this.f6079b) {
            n nVar = this.f6090n;
            z2 = nVar.f6064b && ((i2 = nVar.f6067e) == 7 || i2 == 2);
        } else {
            z2 = this.f6095s;
        }
        boolean z4 = this.f6094r;
        int i3 = this.f6086i;
        if (i3 == 5 || (z2 && i3 == 1)) {
            z3 = true;
        }
        this.f6094r = z4 | z3;
    }
}
