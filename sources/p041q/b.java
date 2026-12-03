package p041q;

import android.graphics.Bitmap;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.util.Arrays;
import p044r.k;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final String f4355A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final String f4356B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final String f4357C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final String f4358D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final String f4359E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final String f4360F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final String f4361G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final String f4362H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final String f4363I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final String f4364J;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f4365r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f4366s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f4367t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f4368u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f4369v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f4370w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f4371x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f4372y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f4373z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f4374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Layout.Alignment f4375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Layout.Alignment f4376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bitmap f4377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f4378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4379f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4380g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f4381h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4382i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f4383j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f4384k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f4385l;
    public final int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f4386n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f4387o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f4388p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f4389q;

    static {
        new b("", null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f);
        int i2 = w.f4543a;
        f4365r = Integer.toString(0, 36);
        f4366s = Integer.toString(17, 36);
        f4367t = Integer.toString(1, 36);
        f4368u = Integer.toString(2, 36);
        f4369v = Integer.toString(3, 36);
        f4370w = Integer.toString(18, 36);
        f4371x = Integer.toString(4, 36);
        f4372y = Integer.toString(5, 36);
        f4373z = Integer.toString(6, 36);
        f4355A = Integer.toString(7, 36);
        f4356B = Integer.toString(8, 36);
        f4357C = Integer.toString(9, 36);
        f4358D = Integer.toString(10, 36);
        f4359E = Integer.toString(11, 36);
        f4360F = Integer.toString(12, 36);
        f4361G = Integer.toString(13, 36);
        f4362H = Integer.toString(14, 36);
        f4363I = Integer.toString(15, 36);
        f4364J = Integer.toString(16, 36);
    }

    public b(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f2, int i2, int i3, float f3, int i4, int i5, float f4, float f5, float f6, boolean z2, int i6, int i7, float f7) {
        if (charSequence == null) {
            bitmap.getClass();
        } else {
            k.c(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f4374a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f4374a = charSequence.toString();
        } else {
            this.f4374a = null;
        }
        this.f4375b = alignment;
        this.f4376c = alignment2;
        this.f4377d = bitmap;
        this.f4378e = f2;
        this.f4379f = i2;
        this.f4380g = i3;
        this.f4381h = f3;
        this.f4382i = i4;
        this.f4383j = f5;
        this.f4384k = f6;
        this.f4385l = z2;
        this.m = i6;
        this.f4386n = i5;
        this.f4387o = f4;
        this.f4388p = i7;
        this.f4389q = f7;
    }

    public final boolean equals(Object obj) {
        Bitmap bitmap;
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            Bitmap bitmap2 = bVar.f4377d;
            if (TextUtils.equals(this.f4374a, bVar.f4374a) && this.f4375b == bVar.f4375b && this.f4376c == bVar.f4376c && ((bitmap = this.f4377d) != null ? !(bitmap2 == null || !bitmap.sameAs(bitmap2)) : bitmap2 == null) && this.f4378e == bVar.f4378e && this.f4379f == bVar.f4379f && this.f4380g == bVar.f4380g && this.f4381h == bVar.f4381h && this.f4382i == bVar.f4382i && this.f4383j == bVar.f4383j && this.f4384k == bVar.f4384k && this.f4385l == bVar.f4385l && this.m == bVar.m && this.f4386n == bVar.f4386n && this.f4387o == bVar.f4387o && this.f4388p == bVar.f4388p && this.f4389q == bVar.f4389q) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4374a, this.f4375b, this.f4376c, this.f4377d, Float.valueOf(this.f4378e), Integer.valueOf(this.f4379f), Integer.valueOf(this.f4380g), Float.valueOf(this.f4381h), Integer.valueOf(this.f4382i), Float.valueOf(this.f4383j), Float.valueOf(this.f4384k), Boolean.valueOf(this.f4385l), Integer.valueOf(this.m), Integer.valueOf(this.f4386n), Float.valueOf(this.f4387o), Integer.valueOf(this.f4388p), Float.valueOf(this.f4389q)});
    }
}
