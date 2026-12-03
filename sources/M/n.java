package M;

import p037o.C0136n;

/* JADX INFO: loaded from: classes.dex */
public abstract class n extends f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f1529s;

    public n(p048t.h hVar, p048t.k kVar, C0136n c0136n, int i2, Object obj, long j2, long j3, long j4) {
        super(hVar, kVar, 1, c0136n, i2, obj, j2, j3);
        c0136n.getClass();
        this.f1529s = j4;
    }

    public long a() {
        long j2 = this.f1529s;
        if (j2 != -1) {
            return j2 + 1;
        }
        return -1L;
    }

    public abstract boolean b();
}
