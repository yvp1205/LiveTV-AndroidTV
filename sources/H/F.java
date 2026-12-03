package H;

import S0.Z;
import S0.n0;
import android.net.Uri;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f672a = Pattern.compile("([A-Z_]+) (.*) RTSP/1\\.0");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f673b = Pattern.compile("RTSP/1\\.0 (\\d+) (.+)");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f674c = Pattern.compile("Content-Length:\\s?(\\d+)", 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f675d = Pattern.compile("([\\w$\\-_.+]+)(?:;\\s?timeout=(\\d+))?");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f676e = Pattern.compile("Digest realm=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\",\\s?(?:domain=\"(.+)\",\\s?)?nonce=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\"(?:,\\s?opaque=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\")?");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f677f = Pattern.compile("Basic realm=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\"");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f678g = new String(new byte[]{10});

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f679h = new String(new byte[]{13, 10});

    public static int a(String str) {
        str.getClass();
        switch (str) {
            case "RECORD":
                return 8;
            case "TEARDOWN":
                return 12;
            case "GET_PARAMETER":
                return 3;
            case "OPTIONS":
                return 4;
            case "PLAY_NOTIFY":
                return 7;
            case "PLAY":
                return 6;
            case "REDIRECT":
                return 9;
            case "SET_PARAMETER":
                return 11;
            case "PAUSE":
                return 5;
            case "SETUP":
                return 10;
            case "ANNOUNCE":
                return 1;
            case "DESCRIBE":
                return 2;
            default:
                return 0;
        }
    }

    public static Z b(String str) {
        if (str == null) {
            S0.G g2 = S0.I.f2152k;
            return Z.f2178n;
        }
        S0.r.d("initialCapacity", 4);
        Object[] objArrCopyOf = new Object[4];
        int i2 = p044r.w.f4543a;
        int i3 = 0;
        for (String str2 : str.split(",\\s?", -1)) {
            int iA = a(str2);
            if (iA != 0) {
                Integer numValueOf = Integer.valueOf(iA);
                int i4 = i3 + 1;
                int iE = S0.C.e(objArrCopyOf.length, i4);
                if (iE > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iE);
                }
                objArrCopyOf[i3] = numValueOf;
                i3 = i4;
            }
        }
        return S0.I.h(i3, objArrCopyOf);
    }

    public static E c(String str) throws p037o.D {
        long j2;
        Matcher matcher = f675d.matcher(str);
        if (!matcher.matches()) {
            throw p037o.D.b(str, null);
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        String strGroup2 = matcher.group(2);
        if (strGroup2 != null) {
            try {
                j2 = ((long) Integer.parseInt(strGroup2)) * 1000;
            } catch (NumberFormatException e2) {
                throw p037o.D.b(str, e2);
            }
        } else {
            j2 = 60000;
        }
        return new E(strGroup, j2);
    }

    public static D d(Uri uri) {
        String userInfo = uri.getUserInfo();
        if (userInfo == null || !userInfo.contains(":")) {
            return null;
        }
        int i2 = p044r.w.f4543a;
        String[] strArrSplit = userInfo.split(":", 2);
        return new D(0, strArrSplit[0], strArrSplit[1]);
    }

    public static p044r.n e(String str) throws p037o.D {
        Matcher matcher = f676e.matcher(str);
        if (matcher.find()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            String strGroup2 = matcher.group(3);
            strGroup2.getClass();
            String strGroup3 = matcher.group(4);
            return new p044r.n(2, strGroup, strGroup2, strGroup3 != null ? strGroup3 : "");
        }
        Matcher matcher2 = f677f.matcher(str);
        if (matcher2.matches()) {
            String strGroup4 = matcher2.group(1);
            strGroup4.getClass();
            return new p044r.n(1, strGroup4, "", "");
        }
        throw p037o.D.b("Invalid WWW-Authenticate header " + str, null);
    }

    public static Uri f(Uri uri) {
        if (uri.getUserInfo() == null) {
            return uri;
        }
        String encodedAuthority = uri.getEncodedAuthority();
        encodedAuthority.getClass();
        p044r.k.c(encodedAuthority.contains("@"));
        int i2 = p044r.w.f4543a;
        return uri.buildUpon().encodedAuthority(encodedAuthority.split("@", -1)[1]).build();
    }

    public static Z g(G g2) {
        p044r.k.c(g2.f682c.b("CSeq") != null);
        S0.F f2 = new S0.F(4);
        Object[] objArr = {h(g2.f681b), g2.f680a, "RTSP/1.0"};
        int i2 = p044r.w.f4543a;
        f2.a(String.format(Locale.US, "%s %s %s", objArr));
        S0.J j2 = g2.f682c.f823a;
        n0 it = j2.m.keySet().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            S0.I iD = j2.d(str);
            for (int i3 = 0; i3 < iD.size(); i3++) {
                f2.a(String.format(Locale.US, "%s: %s", str, iD.get(i3)));
            }
        }
        f2.a("");
        f2.a(g2.f683d);
        return f2.f();
    }

    public static String h(int i2) {
        switch (i2) {
            case 1:
                return "ANNOUNCE";
            case 2:
                return "DESCRIBE";
            case 3:
                return "GET_PARAMETER";
            case 4:
                return "OPTIONS";
            case 5:
                return "PAUSE";
            case 6:
                return "PLAY";
            case 7:
                return "PLAY_NOTIFY";
            case 8:
                return "RECORD";
            case 9:
                return "REDIRECT";
            case 10:
                return "SETUP";
            case 11:
                return "SET_PARAMETER";
            case 12:
                return "TEARDOWN";
            default:
                throw new IllegalStateException();
        }
    }
}
