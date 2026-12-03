package p053v0;

import S0.I;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p041q.b;
import p042q0.k;
import p042q0.l;
import p044r.c;
import p044r.o;

/* JADX INFO: loaded from: classes.dex */
public final class a implements l {
    public static final Pattern m = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Pattern f5295n = Pattern.compile("\\{\\\\.*?\\}");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final StringBuilder f5296j = new StringBuilder();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f5297k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final o f5298l = new o();

    public static b a(Spanned spanned, String str) {
        byte b2;
        int i2;
        byte b3;
        int i3;
        float f2;
        float f3;
        if (str == null) {
            return new b(spanned, null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f);
        }
        switch (str) {
            case "{\an1}":
                b2 = 0;
                break;
            case "{\an2}":
                b2 = 6;
                break;
            case "{\an3}":
                b2 = 3;
                break;
            case "{\an4}":
                b2 = 1;
                break;
            case "{\an5}":
                b2 = 7;
                break;
            case "{\an6}":
                b2 = 4;
                break;
            case "{\an7}":
                b2 = 2;
                break;
            case "{\an8}":
                b2 = 8;
                break;
            case "{\an9}":
                b2 = 5;
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0 || b2 == 1 || b2 == 2) {
            i2 = 0;
        } else {
            i2 = (b2 == 3 || b2 == 4 || b2 == 5) ? 2 : 1;
        }
        switch (str) {
            case "{\an1}":
                b3 = 0;
                break;
            case "{\an2}":
                b3 = 1;
                break;
            case "{\an3}":
                b3 = 2;
                break;
            case "{\an4}":
                b3 = 6;
                break;
            case "{\an5}":
                b3 = 7;
                break;
            case "{\an6}":
                b3 = 8;
                break;
            case "{\an7}":
                b3 = 3;
                break;
            case "{\an8}":
                b3 = 4;
                break;
            case "{\an9}":
                b3 = 5;
                break;
            default:
                b3 = -1;
                break;
        }
        if (b3 == 0 || b3 == 1 || b3 == 2) {
            i3 = 2;
        } else {
            i3 = (b3 == 3 || b3 == 4 || b3 == 5) ? 0 : 1;
        }
        if (i2 == 0) {
            f2 = 0.08f;
        } else if (i2 == 1) {
            f2 = 0.5f;
        } else {
            if (i2 != 2) {
                throw new IllegalArgumentException();
            }
            f2 = 0.92f;
        }
        if (i3 == 0) {
            f3 = 0.08f;
        } else if (i3 == 1) {
            f3 = 0.5f;
        } else {
            if (i3 != 2) {
                throw new IllegalArgumentException();
            }
            f3 = 0.92f;
        }
        return new b(spanned, null, null, null, f3, 0, i3, f2, i2, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f);
    }

    public static long b(Matcher matcher, int i2) {
        String strGroup = matcher.group(i2 + 1);
        long j2 = strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L;
        String strGroup2 = matcher.group(i2 + 2);
        strGroup2.getClass();
        long j3 = (Long.parseLong(strGroup2) * 60000) + j2;
        String strGroup3 = matcher.group(i2 + 3);
        strGroup3.getClass();
        long j4 = (Long.parseLong(strGroup3) * 1000) + j3;
        String strGroup4 = matcher.group(i2 + 4);
        if (strGroup4 != null) {
            j4 += Long.parseLong(strGroup4);
        }
        return j4 * 1000;
    }

    @Override // p042q0.l
    public final void f(byte[] bArr, int i2, int i3, k kVar, c cVar) {
        String str;
        a aVar = this;
        long j2 = kVar.f4435a;
        o oVar = aVar.f5298l;
        oVar.E(bArr, i2 + i3);
        oVar.G(i2);
        Charset charsetC = oVar.C();
        if (charsetC == null) {
            charsetC = StandardCharsets.UTF_8;
        }
        long j3 = -9223372036854775807L;
        ArrayList arrayList = (j2 == -9223372036854775807L || !kVar.f4436b) ? null : new ArrayList();
        while (true) {
            String strI = oVar.i(charsetC);
            int i4 = 0;
            if (strI == null) {
                break;
            }
            if (strI.length() != 0) {
                try {
                    Integer.parseInt(strI);
                    String strI2 = oVar.i(charsetC);
                    if (strI2 == null) {
                        p044r.k.w("SubripParser", "Unexpected end");
                        break;
                    }
                    Matcher matcher = m.matcher(strI2);
                    if (matcher.matches()) {
                        long jB = b(matcher, 1);
                        long jB2 = b(matcher, 6);
                        StringBuilder sb = aVar.f5296j;
                        sb.setLength(0);
                        ArrayList arrayList2 = aVar.f5297k;
                        arrayList2.clear();
                        String strI3 = oVar.i(charsetC);
                        while (!TextUtils.isEmpty(strI3)) {
                            long j4 = j3;
                            if (sb.length() > 0) {
                                sb.append("<br>");
                            }
                            String strTrim = strI3.trim();
                            StringBuilder sb2 = new StringBuilder(strTrim);
                            Matcher matcher2 = f5295n.matcher(strTrim);
                            int i5 = i4;
                            while (matcher2.find()) {
                                String strGroup = matcher2.group();
                                arrayList2.add(strGroup);
                                int iStart = matcher2.start() - i5;
                                int length = strGroup.length();
                                sb2.replace(iStart, iStart + length, "");
                                i5 += length;
                                j2 = j2;
                            }
                            sb.append(sb2.toString());
                            strI3 = oVar.i(charsetC);
                            j3 = j4;
                            i4 = 0;
                        }
                        long j5 = j2;
                        long j6 = j3;
                        Spanned spannedFromHtml = Html.fromHtml(sb.toString());
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                str = null;
                                break;
                            }
                            str = (String) arrayList2.get(i6);
                            if (str.matches("\\{\\\\an[1-9]\\}")) {
                                break;
                            } else {
                                i6++;
                            }
                        }
                        if (j5 == j6 || jB >= j5) {
                            cVar.accept(new p042q0.a(I.n(a(spannedFromHtml, str)), jB, jB2 - jB));
                        } else if (arrayList != null) {
                            arrayList.add(new p042q0.a(I.n(a(spannedFromHtml, str)), jB, jB2 - jB));
                        }
                        aVar = this;
                        j3 = j6;
                        j2 = j5;
                    } else {
                        p044r.k.w("SubripParser", "Skipping invalid timing: ".concat(strI2));
                        aVar = this;
                    }
                } catch (NumberFormatException unused) {
                    p044r.k.w("SubripParser", "Skipping invalid index: ".concat(strI));
                }
            }
        }
        if (arrayList != null) {
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                cVar.accept((p042q0.a) obj);
            }
        }
    }

    @Override // p042q0.l
    public final int h() {
        return 1;
    }
}
