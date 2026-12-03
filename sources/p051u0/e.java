package p051u0;

import B.z;
import android.graphics.Color;
import p000a.a;
import p044r.k;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f4909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f4910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f4911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4912f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f4913g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4914h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f4915i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4916j;

    public e(String str, int i2, Integer num, Integer num2, float f2, boolean z2, boolean z3, boolean z4, boolean z5, int i3) {
        this.f4907a = str;
        this.f4908b = i2;
        this.f4909c = num;
        this.f4910d = num2;
        this.f4911e = f2;
        this.f4912f = z2;
        this.f4913g = z3;
        this.f4914h = z4;
        this.f4915i = z5;
        this.f4916j = i3;
    }

    public static int a(String str) {
        boolean z2;
        try {
            int i2 = Integer.parseInt(str.trim());
            switch (i2) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    z2 = true;
                    break;
                default:
                    z2 = false;
                    break;
            }
            if (z2) {
                return i2;
            }
        } catch (NumberFormatException unused) {
        }
        z.o("Ignoring unknown alignment: ", str, "SsaStyle");
        return -1;
    }

    public static boolean b(String str) {
        try {
            int i2 = Integer.parseInt(str);
            return i2 == 1 || i2 == -1;
        } catch (NumberFormatException e2) {
            k.x("SsaStyle", "Failed to parse boolean value: '" + str + "'", e2);
            return false;
        }
    }

    public static Integer c(String str) {
        try {
            long j2 = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            k.c(j2 <= 4294967295L);
            return Integer.valueOf(Color.argb(a.k(((j2 >> 24) & 255) ^ 255), a.k(j2 & 255), a.k((j2 >> 8) & 255), a.k((j2 >> 16) & 255)));
        } catch (IllegalArgumentException e2) {
            k.x("SsaStyle", "Failed to parse color expression: '" + str + "'", e2);
            return null;
        }
    }
}
