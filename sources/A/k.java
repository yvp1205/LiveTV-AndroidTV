package A;

import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class k implements p050u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f9a;

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    static {
        boolean z2;
        if ("Amazon".equals(w.f4545c)) {
            String str = w.f4546d;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        f9a = z2;
    }
}
