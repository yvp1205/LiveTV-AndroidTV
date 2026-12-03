package H;

import android.net.Uri;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f715a = Pattern.compile("([a-z])=\\s?(.+)");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f716b = Pattern.compile("^([a-z])=$");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f717c = Pattern.compile("([\\x21\\x23-\\x27\\x2a\\x2b\\x2d\\x2e\\x30-\\x39\\x41-\\x5a\\x5e-\\x7e]+)(?::(.*))?");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f718d = Pattern.compile("(\\S+)\\s(\\S+)\\s(\\S+)\\s(\\S+)");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:69:0x0121  */
    public static K a(String str) throws p037o.D {
        byte b2;
        byte b3;
        J j2 = new J();
        String str2 = F.f679h;
        if (!str.contains(str2)) {
            str2 = F.f678g;
        }
        int i2 = p044r.w.f4543a;
        byte b4 = -1;
        String[] strArrSplit = str.split(str2, -1);
        int length = strArrSplit.length;
        C0005a c0005a = null;
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            S0.F f2 = j2.f692b;
            if (i3 >= length) {
                if (c0005a != null) {
                    try {
                        f2.a(c0005a.a());
                    } catch (IllegalArgumentException | IllegalStateException e2) {
                        throw p037o.D.b(null, e2);
                    }
                }
                try {
                    return new K(j2);
                } catch (IllegalArgumentException | IllegalStateException e3) {
                    throw p037o.D.b(null, e3);
                }
            }
            String str3 = strArrSplit[i3];
            if ("".equals(str3)) {
                b3 = b4;
            } else {
                Matcher matcher = f715a.matcher(str3);
                if (matcher.matches()) {
                    String strGroup = matcher.group(1);
                    strGroup.getClass();
                    String strGroup2 = matcher.group(2);
                    strGroup2.getClass();
                    switch (strGroup.hashCode()) {
                        case 97:
                            if (!strGroup.equals("a")) {
                                b2 = -1;
                            } else {
                                b2 = 11;
                            }
                            break;
                        case 98:
                            if (!strGroup.equals("b")) {
                                b2 = -1;
                            } else {
                                b2 = 8;
                            }
                            break;
                        case 99:
                            if (!strGroup.equals("c")) {
                                b2 = -1;
                            } else {
                                b2 = 7;
                            }
                            break;
                        case 100:
                        case 102:
                        case 103:
                        case 104:
                        case 106:
                        case 108:
                        case 110:
                        case 113:
                        case 119:
                        case 120:
                        case 121:
                        default:
                            b2 = -1;
                            break;
                        case 101:
                            if (!strGroup.equals("e")) {
                                b2 = -1;
                            } else {
                                b2 = 5;
                            }
                            break;
                        case 105:
                            if (!strGroup.equals("i")) {
                                b2 = -1;
                            } else {
                                b2 = 3;
                            }
                            break;
                        case 107:
                            if (!strGroup.equals("k")) {
                                b2 = -1;
                            } else {
                                b2 = 10;
                            }
                            break;
                        case 109:
                            if (!strGroup.equals("m")) {
                                b2 = -1;
                            } else {
                                b2 = 12;
                            }
                            break;
                        case 111:
                            if (!strGroup.equals("o")) {
                                b2 = -1;
                            } else {
                                b2 = 1;
                            }
                            break;
                        case 112:
                            if (!strGroup.equals("p")) {
                                b2 = -1;
                            } else {
                                b2 = 6;
                            }
                            break;
                        case 114:
                            if (!strGroup.equals("r")) {
                                b2 = -1;
                            } else {
                                b2 = 13;
                            }
                            break;
                        case 115:
                            if (!strGroup.equals("s")) {
                                b2 = -1;
                            } else {
                                b2 = 2;
                            }
                            break;
                        case 116:
                            if (!strGroup.equals("t")) {
                                b2 = -1;
                            } else {
                                b2 = 9;
                            }
                            break;
                        case 117:
                            if (!strGroup.equals("u")) {
                                b2 = -1;
                            } else {
                                b2 = 4;
                            }
                            break;
                        case 118:
                            if (!strGroup.equals("v")) {
                                b2 = -1;
                            } else {
                                b2 = 0;
                            }
                            break;
                        case 122:
                            if (!strGroup.equals("z")) {
                                b2 = -1;
                            } else {
                                b2 = 14;
                            }
                            break;
                    }
                    switch (b2) {
                        case 0:
                            b3 = -1;
                            if (!"0".equals(strGroup2)) {
                                throw p037o.D.b("SDP version " + strGroup2 + " is not supported.", null);
                            }
                            continue;
                            break;
                        case 1:
                            b3 = -1;
                            j2.f695e = strGroup2;
                            continue;
                        case 2:
                            b3 = -1;
                            j2.f694d = strGroup2;
                            continue;
                        case 3:
                            b3 = -1;
                            if (!z2) {
                                if (c0005a != null) {
                                    c0005a.f731g = strGroup2;
                                } else {
                                    j2.f700j = strGroup2;
                                    continue;
                                }
                            }
                            break;
                        case 4:
                            b3 = -1;
                            j2.f697g = Uri.parse(strGroup2);
                            continue;
                        case 5:
                            b3 = -1;
                            j2.f701k = strGroup2;
                            continue;
                        case 6:
                            b3 = -1;
                            j2.f702l = strGroup2;
                            continue;
                        case 7:
                            b3 = -1;
                            if (!z2) {
                                if (c0005a != null) {
                                    c0005a.f732h = strGroup2;
                                } else {
                                    j2.f698h = strGroup2;
                                    continue;
                                }
                            }
                            break;
                        case 8:
                            if (!z2) {
                                b3 = -1;
                                String[] strArrSplit2 = strGroup2.split(":\\s?", -1);
                                p044r.k.c(strArrSplit2.length == 2);
                                int i4 = Integer.parseInt(strArrSplit2[1]);
                                if (c0005a != null) {
                                    c0005a.f730f = i4 * 1000;
                                } else {
                                    j2.f693c = i4 * 1000;
                                    continue;
                                }
                                break;
                            }
                            break;
                        case 9:
                            j2.f696f = strGroup2;
                            break;
                        case 10:
                            if (!z2) {
                                if (c0005a != null) {
                                    c0005a.f733i = strGroup2;
                                } else {
                                    j2.f699i = strGroup2;
                                }
                            }
                            break;
                        case 11:
                            if (!z2) {
                                Matcher matcher2 = f717c.matcher(strGroup2);
                                if (!matcher2.matches()) {
                                    throw p037o.D.b("Malformed Attribute line: " + str3, null);
                                }
                                String strGroup3 = matcher2.group(1);
                                strGroup3.getClass();
                                String strGroup4 = matcher2.group(2);
                                String str4 = strGroup4 != null ? strGroup4 : "";
                                if (c0005a != null) {
                                    c0005a.f729e.put(strGroup3, str4);
                                } else {
                                    j2.f691a.put(strGroup3, str4);
                                }
                            }
                            break;
                        case 12:
                            if (c0005a != null) {
                                try {
                                    f2.a(c0005a.a());
                                } catch (IllegalArgumentException | IllegalStateException e4) {
                                    throw p037o.D.b(null, e4);
                                }
                            }
                            Matcher matcher3 = f718d.matcher(strGroup2);
                            if (!matcher3.matches()) {
                                throw p037o.D.b("Malformed SDP media description line: ".concat(strGroup2), null);
                            }
                            String strGroup5 = matcher3.group(1);
                            strGroup5.getClass();
                            String strGroup6 = matcher3.group(2);
                            strGroup6.getClass();
                            String strGroup7 = matcher3.group(3);
                            strGroup7.getClass();
                            String strGroup8 = matcher3.group(4);
                            strGroup8.getClass();
                            try {
                                c0005a = new C0005a(Integer.parseInt(strGroup6), Integer.parseInt(strGroup8), strGroup5, strGroup7);
                            } catch (NumberFormatException e5) {
                                p044r.k.x("SDPParser", "Malformed SDP media description line: ".concat(strGroup2), e5);
                                c0005a = null;
                            }
                            z2 = c0005a == null;
                            break;
                            break;
                    }
                    b3 = -1;
                } else {
                    Matcher matcher4 = f716b.matcher(str3);
                    if (!matcher4.matches() || !Objects.equals(matcher4.group(1), "i")) {
                        throw p037o.D.b("Malformed SDP line: " + str3, null);
                    }
                    b3 = b4;
                }
            }
            i3++;
            b4 = b3;
        }
    }
}
