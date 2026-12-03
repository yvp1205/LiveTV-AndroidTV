package C;

import p037o.C0133k;

/* JADX INFO: loaded from: classes.dex */
public abstract class h implements Comparable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f284j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final g f285k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f286l;
    public final int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f287n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0133k f288o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f289p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f290q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final long f291r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f292s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f293t;

    public h(String str, g gVar, long j2, int i2, long j3, C0133k c0133k, String str2, String str3, long j4, long j5, boolean z2) {
        this.f284j = str;
        this.f285k = gVar;
        this.f286l = j2;
        this.m = i2;
        this.f287n = j3;
        this.f288o = c0133k;
        this.f289p = str2;
        this.f290q = str3;
        this.f291r = j4;
        this.f292s = j5;
        this.f293t = z2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        Long l2 = (Long) obj;
        long jLongValue = l2.longValue();
        long j2 = this.f287n;
        if (j2 > jLongValue) {
            return 1;
        }
        return j2 < l2.longValue() ? -1 : 0;
    }
}
