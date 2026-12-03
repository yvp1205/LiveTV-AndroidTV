package O;

import p037o.P;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P f1767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f1768b;

    public s(int i2, P p2, int[] iArr) {
        if (iArr.length == 0) {
            p044r.k.l("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.f1767a = p2;
        this.f1768b = iArr;
    }
}
