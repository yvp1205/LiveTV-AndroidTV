package H;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final H f684c = new H(0, -9223372036854775807L);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f685d = Pattern.compile("npt[:=]([.\\d]+|now)\\s?-\\s?([.\\d]+)?");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f687b;

    public H(long j2, long j3) {
        this.f686a = j2;
        this.f687b = j3;
    }

    public static H a(String str) {
        long j2;
        Matcher matcher = f685d.matcher(str);
        boolean zMatches = matcher.matches();
        Pattern pattern = F.f672a;
        if (!zMatches) {
            throw p037o.D.b(str, null);
        }
        String strGroup = matcher.group(1);
        if (strGroup == null) {
            throw p037o.D.b(str, null);
        }
        int i2 = p044r.w.f4543a;
        long j3 = strGroup.equals("now") ? 0L : (long) (Float.parseFloat(strGroup) * 1000.0f);
        String strGroup2 = matcher.group(2);
        if (strGroup2 != null) {
            try {
                j2 = (long) (Float.parseFloat(strGroup2) * 1000.0f);
                if (j2 < j3) {
                    throw p037o.D.b(str, null);
                }
            } catch (NumberFormatException e2) {
                throw p037o.D.b(strGroup2, e2);
            }
        } else {
            j2 = -9223372036854775807L;
        }
        return new H(j3, j2);
    }
}
