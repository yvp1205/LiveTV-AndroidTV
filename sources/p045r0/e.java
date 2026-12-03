package p045r0;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;
import p044r.k;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final boolean[] f4597A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final int[] f4598B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final int[] f4599C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final int[] f4600D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final int[] f4601E;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f4602v = c(2, 2, 2, 0);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f4603w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int[] f4604x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f4605y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f4606z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f4607a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SpannableStringBuilder f4608b = new SpannableStringBuilder();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4612f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4613g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4614h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4615i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4616j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4617k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4618l;
    public int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4619n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4620o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4621p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4622q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4623r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4624s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4625t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f4626u;

    static {
        int iC = c(0, 0, 0, 0);
        f4603w = iC;
        int iC2 = c(0, 0, 0, 3);
        f4604x = new int[]{0, 0, 0, 0, 0, 2, 0};
        f4605y = new int[]{0, 0, 0, 0, 0, 0, 2};
        f4606z = new int[]{3, 3, 3, 3, 3, 3, 1};
        f4597A = new boolean[]{false, false, false, true, true, true, false};
        f4598B = new int[]{iC, iC2, iC, iC, iC2, iC, iC};
        f4599C = new int[]{0, 1, 2, 3, 4, 3, 4};
        f4600D = new int[]{0, 0, 0, 0, 0, 3, 3};
        f4601E = new int[]{iC, iC, iC, iC, iC, iC2, iC2};
    }

    public e() {
        d();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001b  */
    public static int c(int i2, int i3, int i4, int i5) {
        int i6;
        k.e(i2, 4);
        k.e(i3, 4);
        k.e(i4, 4);
        k.e(i5, 4);
        if (i5 == 0 || i5 == 1) {
            i6 = 255;
        } else if (i5 == 2) {
            i6 = 127;
        } else if (i5 != 3) {
            i6 = 255;
        } else {
            i6 = 0;
        }
        return Color.argb(i6, i2 > 1 ? 255 : 0, i3 > 1 ? 255 : 0, i4 <= 1 ? 0 : 255);
    }

    public final void a(char c2) {
        SpannableStringBuilder spannableStringBuilder = this.f4608b;
        if (c2 != '\n') {
            spannableStringBuilder.append(c2);
            return;
        }
        SpannableString spannableStringB = b();
        ArrayList arrayList = this.f4607a;
        arrayList.add(spannableStringB);
        spannableStringBuilder.clear();
        if (this.f4620o != -1) {
            this.f4620o = 0;
        }
        if (this.f4621p != -1) {
            this.f4621p = 0;
        }
        if (this.f4622q != -1) {
            this.f4622q = 0;
        }
        if (this.f4624s != -1) {
            this.f4624s = 0;
        }
        while (true) {
            if (arrayList.size() < this.f4616j && arrayList.size() < 15) {
                this.f4626u = arrayList.size();
                return;
            }
            arrayList.remove(0);
        }
    }

    public final SpannableString b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f4608b);
        int length = spannableStringBuilder.length();
        if (length > 0) {
            if (this.f4620o != -1) {
                spannableStringBuilder.setSpan(new StyleSpan(2), this.f4620o, length, 33);
            }
            if (this.f4621p != -1) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), this.f4621p, length, 33);
            }
            if (this.f4622q != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f4623r), this.f4622q, length, 33);
            }
            if (this.f4624s != -1) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f4625t), this.f4624s, length, 33);
            }
        }
        return new SpannableString(spannableStringBuilder);
    }

    public final void d() {
        this.f4607a.clear();
        this.f4608b.clear();
        this.f4620o = -1;
        this.f4621p = -1;
        this.f4622q = -1;
        this.f4624s = -1;
        this.f4626u = 0;
        this.f4609c = false;
        this.f4610d = false;
        this.f4611e = 4;
        this.f4612f = false;
        this.f4613g = 0;
        this.f4614h = 0;
        this.f4615i = 0;
        this.f4616j = 15;
        this.f4617k = 0;
        this.f4618l = 0;
        this.m = 0;
        int i2 = f4603w;
        this.f4619n = i2;
        this.f4623r = f4602v;
        this.f4625t = i2;
    }

    public final void e(boolean z2, boolean z3) {
        int i2 = this.f4620o;
        SpannableStringBuilder spannableStringBuilder = this.f4608b;
        if (i2 != -1) {
            if (!z2) {
                spannableStringBuilder.setSpan(new StyleSpan(2), this.f4620o, spannableStringBuilder.length(), 33);
                this.f4620o = -1;
            }
        } else if (z2) {
            this.f4620o = spannableStringBuilder.length();
        }
        if (this.f4621p == -1) {
            if (z3) {
                this.f4621p = spannableStringBuilder.length();
            }
        } else {
            if (z3) {
                return;
            }
            spannableStringBuilder.setSpan(new UnderlineSpan(), this.f4621p, spannableStringBuilder.length(), 33);
            this.f4621p = -1;
        }
    }

    public final void f(int i2, int i3) {
        int i4 = this.f4622q;
        SpannableStringBuilder spannableStringBuilder = this.f4608b;
        if (i4 != -1 && this.f4623r != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f4623r), this.f4622q, spannableStringBuilder.length(), 33);
        }
        if (i2 != f4602v) {
            this.f4622q = spannableStringBuilder.length();
            this.f4623r = i2;
        }
        if (this.f4624s != -1 && this.f4625t != i3) {
            spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f4625t), this.f4624s, spannableStringBuilder.length(), 33);
        }
        if (i3 != f4603w) {
            this.f4624s = spannableStringBuilder.length();
            this.f4625t = i3;
        }
    }
}
