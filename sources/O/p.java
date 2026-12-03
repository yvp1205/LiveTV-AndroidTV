package O;

import p037o.C0136n;
import p037o.P;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1742j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final P f1743k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f1744l;
    public final C0136n m;

    public p(int i2, P p2, int i3) {
        this.f1742j = i2;
        this.f1743k = p2;
        this.f1744l = i3;
        this.m = p2.f3996d[i3];
    }

    public abstract int a();

    public abstract boolean b(p pVar);
}
