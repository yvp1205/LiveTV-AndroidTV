package p041q;

import android.os.Bundle;
import android.text.Spanned;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f4392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f4393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f4394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f4395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f4396e;

    static {
        int i2 = w.f4543a;
        f4392a = Integer.toString(0, 36);
        f4393b = Integer.toString(1, 36);
        f4394c = Integer.toString(2, 36);
        f4395d = Integer.toString(3, 36);
        f4396e = Integer.toString(4, 36);
    }

    public static Bundle a(Spanned spanned, Object obj, int i2, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f4392a, spanned.getSpanStart(obj));
        bundle2.putInt(f4393b, spanned.getSpanEnd(obj));
        bundle2.putInt(f4394c, spanned.getSpanFlags(obj));
        bundle2.putInt(f4395d, i2);
        if (bundle != null) {
            bundle2.putBundle(f4396e, bundle);
        }
        return bundle2;
    }
}
