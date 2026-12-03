package p045r0;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f4561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f4562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final StringBuilder f4563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4567g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4568h;

    public b(int i2, int i3) {
        ArrayList arrayList = new ArrayList();
        this.f4561a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f4562b = arrayList2;
        StringBuilder sb = new StringBuilder();
        this.f4563c = sb;
        this.f4567g = i2;
        arrayList.clear();
        arrayList2.clear();
        sb.setLength(0);
        this.f4564d = 15;
        this.f4565e = 0;
        this.f4566f = 0;
        this.f4568h = i3;
    }

    public final void a(char c2) {
        StringBuilder sb = this.f4563c;
        if (sb.length() < 32) {
            sb.append(c2);
        }
    }

    public final void b() {
        StringBuilder sb = this.f4563c;
        int length = sb.length();
        if (length > 0) {
            sb.delete(length - 1, length);
            ArrayList arrayList = this.f4561a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                a aVar = (a) arrayList.get(size);
                int i2 = aVar.f4560c;
                if (i2 != length) {
                    return;
                }
                aVar.f4560c = i2 - 1;
            }
        }
    }

    public final p041q.b c(int i2) {
        int i3;
        float f2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.f4562b;
            if (i4 >= arrayList.size()) {
                break;
            }
            spannableStringBuilder.append((CharSequence) arrayList.get(i4));
            spannableStringBuilder.append('\n');
            i4++;
        }
        spannableStringBuilder.append((CharSequence) d());
        if (spannableStringBuilder.length() == 0) {
            return null;
        }
        int i5 = this.f4565e + this.f4566f;
        int length = (32 - i5) - spannableStringBuilder.length();
        int i6 = i5 - length;
        if (i2 != Integer.MIN_VALUE) {
            i3 = i2;
        } else if (this.f4567g != 2 || (Math.abs(i6) >= 3 && length >= 0)) {
            i3 = (this.f4567g != 2 || i6 <= 0) ? 0 : 2;
        } else {
            i3 = 1;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                i5 = 32 - length;
            }
            f2 = ((i5 / 32.0f) * 0.8f) + 0.1f;
        } else {
            f2 = 0.5f;
        }
        float f3 = f2;
        int i7 = this.f4564d;
        if (i7 > 7) {
            i7 -= 17;
        } else if (this.f4567g == 1) {
            i7 -= this.f4568h - 1;
        }
        return new p041q.b(spannableStringBuilder, Layout.Alignment.ALIGN_NORMAL, null, null, i7, 1, Integer.MIN_VALUE, f3, i3, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f);
    }

    public final SpannableString d() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f4563c);
        int length = spannableStringBuilder.length();
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = 0;
        int i7 = 0;
        boolean z2 = false;
        while (true) {
            ArrayList arrayList = this.f4561a;
            if (i6 >= arrayList.size()) {
                break;
            }
            a aVar = (a) arrayList.get(i6);
            boolean z3 = aVar.f4559b;
            int i8 = aVar.f4558a;
            if (i8 != 8) {
                boolean z4 = i8 == 7;
                if (i8 != 7) {
                    i5 = c.f4570B[i8];
                }
                z2 = z4;
            }
            int i9 = aVar.f4560c;
            i6++;
            if (i9 != (i6 < arrayList.size() ? ((a) arrayList.get(i6)).f4560c : length)) {
                if (i2 != -1 && !z3) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), i2, i9, 33);
                    i2 = -1;
                } else if (i2 == -1 && z3) {
                    i2 = i9;
                }
                if (i3 != -1 && !z2) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), i3, i9, 33);
                    i3 = -1;
                } else if (i3 == -1 && z2) {
                    i3 = i9;
                }
                if (i5 != i4) {
                    if (i4 != -1) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(i4), i7, i9, 33);
                    }
                    i4 = i5;
                    i7 = i9;
                }
            }
        }
        if (i2 != -1 && i2 != length) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i2, length, 33);
        }
        if (i3 != -1 && i3 != length) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i3, length, 33);
        }
        if (i7 != length && i4 != -1) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i4), i7, length, 33);
        }
        return new SpannableString(spannableStringBuilder);
    }

    public final boolean e() {
        return this.f4561a.isEmpty() && this.f4562b.isEmpty() && this.f4563c.length() == 0;
    }
}
