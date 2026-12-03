package p058y0;

import java.util.regex.Pattern;
import p044r.o;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f5782c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f5783d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f5784a = new o();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StringBuilder f5785b = new StringBuilder();

    public static String a(o oVar, StringBuilder sb) {
        boolean z2 = false;
        sb.setLength(0);
        int i2 = oVar.f4529b;
        int i3 = oVar.f4530c;
        while (i2 < i3 && !z2) {
            char c2 = (char) oVar.f4528a[i2];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                z2 = true;
            } else {
                i2++;
                sb.append(c2);
            }
        }
        oVar.H(i2 - oVar.f4529b);
        return sb.toString();
    }

    public static String b(o oVar, StringBuilder sb) {
        c(oVar);
        if (oVar.a() == 0) {
            return null;
        }
        String strA = a(oVar, sb);
        if (!"".equals(strA)) {
            return strA;
        }
        return "" + ((char) oVar.u());
    }

    public static void c(o oVar) {
        while (true) {
            for (boolean z2 = true; oVar.a() > 0 && z2; z2 = false) {
                int i2 = oVar.f4529b;
                byte[] bArr = oVar.f4528a;
                byte b2 = bArr[i2];
                char c2 = (char) b2;
                if (c2 == '\t' || c2 == '\n' || c2 == '\f' || c2 == '\r' || c2 == ' ') {
                    oVar.H(1);
                } else {
                    int i3 = oVar.f4530c;
                    int i4 = i2 + 2;
                    if (i4 <= i3) {
                        int i5 = i2 + 1;
                        if (b2 == 47 && bArr[i5] == 42) {
                            while (true) {
                                int i6 = i4 + 1;
                                if (i6 >= i3) {
                                    break;
                                }
                                if (((char) bArr[i4]) == '*' && ((char) bArr[i6]) == '/') {
                                    i4 += 2;
                                    i3 = i4;
                                } else {
                                    i4 = i6;
                                }
                            }
                            oVar.H(i3 - oVar.f4529b);
                        }
                    }
                }
            }
            return;
        }
    }
}
