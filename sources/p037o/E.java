package p037o;

import B.z;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class E extends Exception {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3949j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f3950k;

    static {
        z.j(0, 1, 2, 3, 4);
        w.E(5);
    }

    public E(String str, Throwable th, int i2, long j2) {
        super(str, th);
        this.f3949j = i2;
        this.f3950k = j2;
    }
}
