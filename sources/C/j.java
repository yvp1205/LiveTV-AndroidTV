package C;

import S0.I;
import S0.e0;
import java.util.List;
import java.util.Map;
import p037o.C0133k;

/* JADX INFO: loaded from: classes.dex */
public final class j extends n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f301f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f302g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f303h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f304i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f305j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f306k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f307l;
    public final long m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f308n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f309o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f310p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C0133k f311q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final I f312r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final I f313s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final e0 f314t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f315u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final i f316v;

    public j(int i2, String str, List list, long j2, boolean z2, long j3, boolean z3, int i3, long j4, int i4, long j5, long j6, boolean z4, boolean z5, boolean z6, C0133k c0133k, List list2, List list3, i iVar, Map map) {
        super(str, list, z4);
        this.f299d = i2;
        this.f303h = j3;
        this.f302g = z2;
        this.f304i = z3;
        this.f305j = i3;
        this.f306k = j4;
        this.f307l = i4;
        this.m = j5;
        this.f308n = j6;
        this.f309o = z5;
        this.f310p = z6;
        this.f311q = c0133k;
        this.f312r = I.j(list2);
        this.f313s = I.j(list3);
        this.f314t = e0.a(map);
        if (!list3.isEmpty()) {
            e eVar = (e) S0.r.j(list3);
            this.f315u = eVar.f287n + eVar.f286l;
        } else if (list2.isEmpty()) {
            this.f315u = 0L;
        } else {
            g gVar = (g) S0.r.j(list2);
            this.f315u = gVar.f287n + gVar.f286l;
        }
        this.f300e = j2 != -9223372036854775807L ? j2 >= 0 ? Math.min(this.f315u, j2) : Math.max(0L, this.f315u + j2) : -9223372036854775807L;
        this.f301f = j2 >= 0;
        this.f316v = iVar;
    }

    @Override // G.a
    public final Object a(List list) {
        return this;
    }
}
