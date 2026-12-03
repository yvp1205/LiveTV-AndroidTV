package K;

import java.util.List;
import p037o.C0136n;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f1027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1029f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1030g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1031h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f1032i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0136n[] f1033j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f1034k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f1035l;
    public final String m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final List f1036n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long[] f1037o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f1038p;

    public b(String str, String str2, int i2, String str3, long j2, String str4, int i3, int i4, int i5, int i6, String str5, C0136n[] c0136nArr, List list, long[] jArr, long j3) {
        this.f1035l = str;
        this.m = str2;
        this.f1024a = i2;
        this.f1025b = str3;
        this.f1026c = j2;
        this.f1027d = str4;
        this.f1028e = i3;
        this.f1029f = i4;
        this.f1030g = i5;
        this.f1031h = i6;
        this.f1032i = str5;
        this.f1033j = c0136nArr;
        this.f1036n = list;
        this.f1037o = jArr;
        this.f1038p = j3;
        this.f1034k = list.size();
    }

    public final b a(C0136n[] c0136nArr) {
        return new b(this.f1035l, this.m, this.f1024a, this.f1025b, this.f1026c, this.f1027d, this.f1028e, this.f1029f, this.f1030g, this.f1031h, this.f1032i, c0136nArr, this.f1036n, this.f1037o, this.f1038p);
    }

    public final long b(int i2) {
        if (i2 == this.f1034k - 1) {
            return this.f1038p;
        }
        long[] jArr = this.f1037o;
        return jArr[i2 + 1] - jArr[i2];
    }
}
