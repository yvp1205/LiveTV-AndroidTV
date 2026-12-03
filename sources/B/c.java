package B;

import java.util.ArrayList;
import p037o.C;
import p037o.C0135m;
import p037o.C0136n;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f71c = {8, 13, 11, 2, 0, 1, 7};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p028k1.c f72a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f73b;

    public static void a(int i2, ArrayList arrayList) {
        if (p000a.a.H(f71c, i2, 0, 7) == -1 || arrayList.contains(Integer.valueOf(i2))) {
            return;
        }
        arrayList.add(Integer.valueOf(i2));
    }

    public final C0136n b(C0136n c0136n) {
        if (!this.f73b || !this.f72a.a(c0136n)) {
            return c0136n;
        }
        C0135m c0135mA = c0136n.a();
        String str = c0136n.f4137k;
        c0135mA.m = C.m("application/x-media3-cues");
        c0135mA.f4085H = this.f72a.c(c0136n);
        StringBuilder sb = new StringBuilder();
        sb.append(c0136n.f4139n);
        sb.append(str != null ? " ".concat(str) : "");
        c0135mA.f4098j = sb.toString();
        c0135mA.f4105r = Long.MAX_VALUE;
        return new C0136n(c0135mA);
    }
}
