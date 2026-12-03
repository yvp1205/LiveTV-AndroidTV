package p037o;

import S0.G;
import S0.I;
import S0.Z;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3999a = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4000b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4001c = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4002d = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4003e = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4004f = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4005g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final I f4006h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final I f4007i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4008j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f4009k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final I f4010l;
    public final Q m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public I f4011n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4012o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final HashMap f4013p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final HashSet f4014q;

    public S() {
        G g2 = I.f2152k;
        Z z2 = Z.f2178n;
        this.f4006h = z2;
        this.f4007i = z2;
        this.f4008j = Integer.MAX_VALUE;
        this.f4009k = Integer.MAX_VALUE;
        this.f4010l = z2;
        this.m = Q.f3998a;
        this.f4011n = z2;
        this.f4012o = 0;
        this.f4013p = new HashMap();
        this.f4014q = new HashSet();
    }

    public S a(int i2, int i3) {
        this.f4003e = i2;
        this.f4004f = i3;
        this.f4005g = true;
        return this;
    }
}
