package p051u0;

import android.text.TextUtils;
import p044r.k;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4885e;

    public a(int i2, int i3, int i4, int i5, int i6) {
        this.f4881a = i2;
        this.f4882b = i3;
        this.f4883c = i4;
        this.f4884d = i5;
        this.f4885e = i6;
    }

    public static a a(String str) {
        k.c(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        for (int i6 = 0; i6 < strArrSplit.length; i6++) {
            String strS = p000a.a.S(strArrSplit[i6].trim());
            strS.getClass();
            switch (strS) {
                case "end":
                    i3 = i6;
                    break;
                case "text":
                    i5 = i6;
                    break;
                case "start":
                    i2 = i6;
                    break;
                case "style":
                    i4 = i6;
                    break;
            }
        }
        if (i2 == -1 || i3 == -1 || i5 == -1) {
            return null;
        }
        return new a(i2, i3, i4, i5, strArrSplit.length);
    }
}
