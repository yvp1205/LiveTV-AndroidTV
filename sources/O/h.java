package O;

import S0.AbstractC0097z;
import p037o.C0136n;
import p052v.AbstractC0154f;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Comparable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f1707j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f1708k;

    public h(C0136n c0136n, int i2) {
        this.f1707j = (c0136n.f4131e & 1) != 0;
        this.f1708k = AbstractC0154f.m(i2, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        h hVar = (h) obj;
        return AbstractC0097z.f2255a.c(this.f1708k, hVar.f1708k).c(this.f1707j, hVar.f1707j).e();
    }
}
