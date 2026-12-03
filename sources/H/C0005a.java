package H;

import S0.e0;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: renamed from: H.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0005a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f729e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f730f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f732h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f733i;

    public C0005a(int i2, int i3, String str, String str2) {
        this.f725a = str;
        this.f726b = i2;
        this.f727c = str2;
        this.f728d = i3;
    }

    public static String b(int i2, int i3, int i4, String str) {
        int i5 = p044r.w.f4543a;
        Locale locale = Locale.US;
        return i2 + " " + str + "/" + i3 + "/" + i4;
    }

    public final C0007c a() {
        String strB;
        C0006b c0006bA;
        HashMap map = this.f729e;
        try {
            if (map.containsKey("rtpmap")) {
                String str = (String) map.get("rtpmap");
                int i2 = p044r.w.f4543a;
                c0006bA = C0006b.a(str);
            } else {
                int i3 = this.f728d;
                p044r.k.c(i3 < 96);
                if (i3 == 0) {
                    strB = b(0, 8000, 1, "PCMU");
                } else if (i3 == 8) {
                    strB = b(8, 8000, 1, "PCMA");
                } else if (i3 == 10) {
                    strB = b(10, 44100, 2, "L16");
                } else {
                    if (i3 != 11) {
                        throw new IllegalStateException(B.z.h("Unsupported static paylod type ", i3));
                    }
                    strB = b(11, 44100, 1, "L16");
                }
                c0006bA = C0006b.a(strB);
            }
            return new C0007c(this, e0.a(map), c0006bA);
        } catch (p037o.D e2) {
            throw new IllegalStateException(e2);
        }
    }
}
