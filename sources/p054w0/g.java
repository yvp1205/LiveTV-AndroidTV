package p054w0;

import android.text.Layout;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f5416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5420e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f5426k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f5427l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Layout.Alignment f5429o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Layout.Alignment f5430p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public b f5432r;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5421f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5422g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5423h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5424i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5425j = -1;
    public int m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5428n = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5431q = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f5433s = Float.MAX_VALUE;

    public final void a(g gVar) {
        int i2;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (gVar != null) {
            if (!this.f5418c && gVar.f5418c) {
                this.f5417b = gVar.f5417b;
                this.f5418c = true;
            }
            if (this.f5423h == -1) {
                this.f5423h = gVar.f5423h;
            }
            if (this.f5424i == -1) {
                this.f5424i = gVar.f5424i;
            }
            if (this.f5416a == null && (str = gVar.f5416a) != null) {
                this.f5416a = str;
            }
            if (this.f5421f == -1) {
                this.f5421f = gVar.f5421f;
            }
            if (this.f5422g == -1) {
                this.f5422g = gVar.f5422g;
            }
            if (this.f5428n == -1) {
                this.f5428n = gVar.f5428n;
            }
            if (this.f5429o == null && (alignment2 = gVar.f5429o) != null) {
                this.f5429o = alignment2;
            }
            if (this.f5430p == null && (alignment = gVar.f5430p) != null) {
                this.f5430p = alignment;
            }
            if (this.f5431q == -1) {
                this.f5431q = gVar.f5431q;
            }
            if (this.f5425j == -1) {
                this.f5425j = gVar.f5425j;
                this.f5426k = gVar.f5426k;
            }
            if (this.f5432r == null) {
                this.f5432r = gVar.f5432r;
            }
            if (this.f5433s == Float.MAX_VALUE) {
                this.f5433s = gVar.f5433s;
            }
            if (!this.f5420e && gVar.f5420e) {
                this.f5419d = gVar.f5419d;
                this.f5420e = true;
            }
            if (this.m != -1 || (i2 = gVar.m) == -1) {
                return;
            }
            this.m = i2;
        }
    }
}
