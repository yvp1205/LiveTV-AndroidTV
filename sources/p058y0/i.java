package p058y0;

import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;
import p037o.D;
import p044r.o;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f5829a = Pattern.compile("^NOTE([ \t].*)?$");

    public static boolean a(o oVar) {
        oVar.getClass();
        String strI = oVar.i(StandardCharsets.UTF_8);
        return strI != null && strI.startsWith("WEBVTT");
    }

    public static float b(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long c(String str) {
        int i2 = w.f4543a;
        String[] strArrSplit = str.split("\\.", 2);
        long j2 = 0;
        for (String str2 : strArrSplit[0].split(":", -1)) {
            j2 = (j2 * 60) + Long.parseLong(str2);
        }
        long j3 = j2 * 1000;
        if (strArrSplit.length == 2) {
            j3 += Long.parseLong(strArrSplit[1]);
        }
        return j3 * 1000;
    }

    public static void d(o oVar) {
        int i2 = oVar.f4529b;
        if (a(oVar)) {
            return;
        }
        oVar.G(i2);
        throw D.a(null, "Expected WEBVTT. Got " + oVar.i(StandardCharsets.UTF_8));
    }
}
