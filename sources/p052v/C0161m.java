package p052v;

import B.z;
import L.C;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import p037o.C0136n;
import p037o.E;
import p044r.k;
import p044r.w;

/* JADX INFO: renamed from: v.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0161m extends E {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f5253l;
    public final String m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f5254n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0136n f5255o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f5256p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C f5257q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f5258r;

    static {
        z.j(1001, 1002, 1003, 1004, 1005);
        w.E(1006);
    }

    public C0161m(int i2, Exception exc, int i3) {
        this(i2, exc, i3, null, -1, null, 4, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0161m(String str, Throwable th, int i2, int i3, String str2, int i4, C0136n c0136n, int i5, C c2, long j2, boolean z2) {
        super(str, th, i2, j2);
        Bundle bundle = Bundle.EMPTY;
        k.c(!z2 || i3 == 1);
        k.c(th != null || i3 == 3);
        this.f5253l = i3;
        this.m = str2;
        this.f5254n = i4;
        this.f5255o = c0136n;
        this.f5256p = i5;
        this.f5257q = c2;
        this.f5258r = z2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0161m(int i2, Exception exc, int i3, String str, int i4, C0136n c0136n, int i5, boolean z2) {
        String str2;
        int i6;
        C0136n c0136n2;
        String string;
        String str3;
        if (i2 == 0) {
            str2 = str;
            i6 = i4;
            c0136n2 = c0136n;
            string = "Source error";
        } else if (i2 != 1) {
            if (i2 != 3) {
                string = "Unexpected runtime error";
            } else {
                string = "Remote error";
            }
            str2 = str;
            i6 = i4;
            c0136n2 = c0136n;
        } else {
            StringBuilder sb = new StringBuilder();
            str2 = str;
            sb.append(str2);
            sb.append(" error, index=");
            i6 = i4;
            sb.append(i6);
            sb.append(", format=");
            c0136n2 = c0136n;
            sb.append(c0136n2);
            sb.append(", format_supported=");
            int i7 = w.f4543a;
            if (i5 == 0) {
                str3 = "NO";
            } else if (i5 == 1) {
                str3 = "NO_UNSUPPORTED_TYPE";
            } else if (i5 == 2) {
                str3 = "NO_UNSUPPORTED_DRM";
            } else if (i5 == 3) {
                str3 = "NO_EXCEEDS_CAPABILITIES";
            } else if (i5 == 4) {
                str3 = "YES";
            } else {
                throw new IllegalStateException();
            }
            sb.append(str3);
            string = sb.toString();
        }
        if (!TextUtils.isEmpty(null)) {
            string = string + ": null";
        }
        this(string, exc, i3, i2, str2, i6, c0136n2, i5, null, SystemClock.elapsedRealtime(), z2);
    }
}
