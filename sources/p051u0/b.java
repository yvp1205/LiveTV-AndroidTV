package p051u0;

import B.z;
import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p000a.a;
import p042q0.l;
import p044r.c;
import p044r.k;
import p044r.o;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class b implements l {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Pattern f4886p = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f4887j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f4888k;
    public LinkedHashMap m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f4890n = -3.4028235E38f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f4891o = -3.4028235E38f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final o f4889l = new o();

    public b(List list) {
        if (list == null || list.isEmpty()) {
            this.f4887j = false;
            this.f4888k = null;
            return;
        }
        this.f4887j = true;
        String strN = w.n((byte[]) list.get(0));
        k.c(strN.startsWith("Format:"));
        a aVarA = a.a(strN);
        aVarA.getClass();
        this.f4888k = aVarA;
        b(new o((byte[]) list.get(1)), StandardCharsets.UTF_8);
    }

    public static int a(long j2, ArrayList arrayList, ArrayList arrayList2) {
        int i2;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i2 = 0;
                break;
            }
            if (((Long) arrayList.get(size)).longValue() == j2) {
                return size;
            }
            if (((Long) arrayList.get(size)).longValue() < j2) {
                i2 = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i2, Long.valueOf(j2));
        arrayList2.add(i2, i2 == 0 ? new ArrayList() : new ArrayList((Collection) arrayList2.get(i2 - 1)));
        return i2;
    }

    public static long c(String str) {
        Matcher matcher = f4886p.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        String strGroup = matcher.group(1);
        int i2 = w.f4543a;
        return (Long.parseLong(matcher.group(4)) * 10000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(2)) * 60000000) + (Long.parseLong(strGroup) * 3600000000L);
    }

    /* JADX WARN: Code duplicated, block: B:163:0x02d8  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void b(o oVar, Charset charset) {
        int i2;
        e eVar;
        while (true) {
            String strI = oVar.i(charset);
            if (strI == null) {
                return;
            }
            int i3 = 2;
            int i4 = 0;
            char c2 = '[';
            if ("[Script Info]".equalsIgnoreCase(strI)) {
                while (true) {
                    String strI2 = oVar.i(charset);
                    if (strI2 == null || (oVar.a() != 0 && oVar.c(charset) == '[')) {
                        break;
                    }
                    String[] strArrSplit = strI2.split(":");
                    if (strArrSplit.length == 2) {
                        String strS = a.S(strArrSplit[0].trim());
                        strS.getClass();
                        if (strS.equals("playresx")) {
                            this.f4890n = Float.parseFloat(strArrSplit[1].trim());
                        } else if (strS.equals("playresy")) {
                            try {
                                this.f4891o = Float.parseFloat(strArrSplit[1].trim());
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                }
            } else if ("[V4+ Styles]".equalsIgnoreCase(strI)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (true) {
                    c cVar = null;
                    while (true) {
                        String strI3 = oVar.i(charset);
                        if (strI3 != null && (oVar.a() == 0 || oVar.c(charset) != c2)) {
                            int i5 = -1;
                            if (strI3.startsWith("Format:")) {
                                String[] strArrSplit2 = TextUtils.split(strI3.substring(7), ",");
                                int i6 = -1;
                                int i7 = -1;
                                int i8 = -1;
                                int i9 = -1;
                                int i10 = -1;
                                int i11 = -1;
                                int i12 = -1;
                                int i13 = -1;
                                int i14 = -1;
                                int i15 = -1;
                                for (int i16 = i4; i16 < strArrSplit2.length; i16++) {
                                    String strS2 = a.S(strArrSplit2[i16].trim());
                                    strS2.getClass();
                                    switch (strS2.hashCode()) {
                                        case -1178781136:
                                            i2 = strS2.equals("italic") ? i4 : -1;
                                            break;
                                        case -1026963764:
                                            i2 = strS2.equals("underline") ? 1 : -1;
                                            break;
                                        case -192095652:
                                            i2 = strS2.equals("strikeout") ? i3 : -1;
                                            break;
                                        case -70925746:
                                            i2 = strS2.equals("primarycolour") ? 3 : -1;
                                            break;
                                        case 3029637:
                                            i2 = strS2.equals("bold") ? 4 : -1;
                                            break;
                                        case 3373707:
                                            i2 = strS2.equals("name") ? 5 : -1;
                                            break;
                                        case 366554320:
                                            i2 = strS2.equals("fontsize") ? 6 : -1;
                                            break;
                                        case 767321349:
                                            i2 = strS2.equals("borderstyle") ? 7 : -1;
                                            break;
                                        case 1767875043:
                                            i2 = strS2.equals("alignment") ? 8 : -1;
                                            break;
                                        case 1988365454:
                                            i2 = strS2.equals("outlinecolour") ? 9 : -1;
                                            break;
                                        default:
                                            i2 = -1;
                                            break;
                                    }
                                    switch (i2) {
                                        case 0:
                                            i12 = i16;
                                            break;
                                        case 1:
                                            i13 = i16;
                                            break;
                                        case 2:
                                            i14 = i16;
                                            break;
                                        case 3:
                                            i8 = i16;
                                            break;
                                        case 4:
                                            i11 = i16;
                                            break;
                                        case 5:
                                            i6 = i16;
                                            break;
                                        case 6:
                                            i10 = i16;
                                            break;
                                        case 7:
                                            i15 = i16;
                                            break;
                                        case 8:
                                            i7 = i16;
                                            break;
                                        case 9:
                                            i9 = i16;
                                            break;
                                    }
                                }
                                if (i6 != -1) {
                                    cVar = new c(i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, strArrSplit2.length);
                                }
                            } else {
                                if (strI3.startsWith("Style:")) {
                                    if (cVar == null) {
                                        k.w("SsaParser", "Skipping 'Style:' line before 'Format:' line: ".concat(strI3));
                                    } else {
                                        k.c(strI3.startsWith("Style:"));
                                        String[] strArrSplit3 = TextUtils.split(strI3.substring(6), ",");
                                        int length = strArrSplit3.length;
                                        int i17 = cVar.f4902k;
                                        if (length != i17) {
                                            int length2 = strArrSplit3.length;
                                            int i18 = w.f4543a;
                                            Locale locale = Locale.US;
                                            k.w("SsaStyle", "Skipping malformed 'Style:' line (expected " + i17 + " values, found " + length2 + "): '" + strI3 + "'");
                                        } else {
                                            try {
                                                String strTrim = strArrSplit3[cVar.f4892a].trim();
                                                int i19 = cVar.f4893b;
                                                int iA = i19 != -1 ? e.a(strArrSplit3[i19].trim()) : -1;
                                                int i20 = cVar.f4894c;
                                                Integer numC = i20 != -1 ? e.c(strArrSplit3[i20].trim()) : null;
                                                int i21 = cVar.f4895d;
                                                Integer numC2 = i21 != -1 ? e.c(strArrSplit3[i21].trim()) : null;
                                                int i22 = cVar.f4896e;
                                                float f2 = -3.4028235E38f;
                                                if (i22 != -1) {
                                                    String strTrim2 = strArrSplit3[i22].trim();
                                                    try {
                                                        f2 = Float.parseFloat(strTrim2);
                                                    } catch (NumberFormatException e2) {
                                                        k.x("SsaStyle", "Failed to parse font size: '" + strTrim2 + "'", e2);
                                                    }
                                                }
                                                float f3 = f2;
                                                int i23 = cVar.f4897f;
                                                boolean z2 = i23 != -1 && e.b(strArrSplit3[i23].trim());
                                                int i24 = cVar.f4898g;
                                                boolean z3 = i24 != -1 && e.b(strArrSplit3[i24].trim());
                                                int i25 = cVar.f4899h;
                                                boolean z4 = i25 != -1 && e.b(strArrSplit3[i25].trim());
                                                int i26 = cVar.f4900i;
                                                boolean z5 = i26 != -1 && e.b(strArrSplit3[i26].trim());
                                                int i27 = cVar.f4901j;
                                                if (i27 != -1) {
                                                    String strTrim3 = strArrSplit3[i27].trim();
                                                    try {
                                                        int i28 = Integer.parseInt(strTrim3.trim());
                                                        if (i28 == 1 || i28 == 3) {
                                                            i5 = i28;
                                                        } else {
                                                            k.w("SsaStyle", "Ignoring unknown BorderStyle: " + strTrim3);
                                                        }
                                                    } catch (NumberFormatException unused2) {
                                                    }
                                                }
                                                eVar = new e(strTrim, iA, numC, numC2, f3, z2, z3, z4, z5, i5);
                                            } catch (RuntimeException e3) {
                                                k.x("SsaStyle", "Skipping malformed 'Style:' line: '" + strI3 + "'", e3);
                                                eVar = null;
                                            }
                                            if (eVar != null) {
                                                linkedHashMap.put(eVar.f4907a, eVar);
                                            }
                                        }
                                        eVar = null;
                                        if (eVar != null) {
                                            linkedHashMap.put(eVar.f4907a, eVar);
                                        }
                                    }
                                }
                                i3 = 2;
                                i4 = 0;
                                c2 = '[';
                            }
                        }
                    }
                }
                this.m = linkedHashMap;
            } else if ("[V4 Styles]".equalsIgnoreCase(strI)) {
                k.o("SsaParser", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strI)) {
                return;
            }
        }
    }

    @Override // p042q0.l
    public final void f(byte[] bArr, int i2, int i3, p042q0.k kVar, c cVar) {
        Charset charset;
        a aVar;
        long j2;
        int i4;
        float f2;
        int i5;
        Layout.Alignment alignment;
        int i6;
        int i7;
        float f3;
        float f4;
        float f5;
        int i8;
        int i9;
        float f6;
        int i10;
        float f7;
        int i11;
        int i12;
        int iA;
        int i13;
        b bVar = this;
        long j3 = kVar.f4435a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        o oVar = bVar.f4889l;
        oVar.E(bArr, i2 + i3);
        oVar.G(i2);
        Charset charsetC = oVar.C();
        if (charsetC == null) {
            charsetC = StandardCharsets.UTF_8;
        }
        boolean z2 = bVar.f4887j;
        if (!z2) {
            bVar.b(oVar, charsetC);
        }
        a aVarA = z2 ? bVar.f4888k : null;
        while (true) {
            String strI = oVar.i(charsetC);
            if (strI == null) {
                long j4 = j3;
                ArrayList arrayList3 = (j4 == -9223372036854775807L || !kVar.f4436b) ? null : new ArrayList();
                int i14 = 0;
                for (int i15 = 0; i15 < arrayList.size(); i15++) {
                    List list = (List) arrayList.get(i15);
                    if (!list.isEmpty() || i15 == 0) {
                        if (i15 == arrayList.size() - 1) {
                            throw new IllegalStateException();
                        }
                        long jLongValue = ((Long) arrayList2.get(i15)).longValue();
                        long jLongValue2 = ((Long) arrayList2.get(i15 + 1)).longValue() - ((Long) arrayList2.get(i15)).longValue();
                        if (j4 == -9223372036854775807L || jLongValue >= j4) {
                            cVar.accept(new p042q0.a(list, jLongValue, jLongValue2));
                        } else if (arrayList3 != null) {
                            arrayList3.add(new p042q0.a(list, jLongValue, jLongValue2));
                        }
                    }
                }
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i14 < size) {
                        Object obj = arrayList3.get(i14);
                        i14++;
                        cVar.accept((p042q0.a) obj);
                    }
                    return;
                }
                return;
            }
            if (strI.startsWith("Format:")) {
                aVarA = a.a(strI);
            } else {
                if (strI.startsWith("Dialogue:")) {
                    if (aVarA == null) {
                        k.w("SsaParser", "Skipping dialogue line before complete format: ".concat(strI));
                    } else {
                        int i16 = aVarA.f4885e;
                        k.c(strI.startsWith("Dialogue:"));
                        String[] strArrSplit = strI.substring(9).split(",", i16);
                        if (strArrSplit.length != i16) {
                            k.w("SsaParser", "Skipping dialogue line with fewer columns than format: ".concat(strI));
                        } else {
                            long jC = c(strArrSplit[aVarA.f4881a]);
                            charset = charsetC;
                            if (jC == -9223372036854775807L) {
                                k.w("SsaParser", "Skipping invalid timing: ".concat(strI));
                                j2 = j3;
                                aVar = aVarA;
                                oVar = oVar;
                            } else {
                                j2 = j3;
                                long jC2 = c(strArrSplit[aVarA.f4882b]);
                                if (jC2 == -9223372036854775807L) {
                                    k.w("SsaParser", "Skipping invalid timing: ".concat(strI));
                                    aVar = aVarA;
                                    oVar = oVar;
                                } else {
                                    LinkedHashMap linkedHashMap = bVar.m;
                                    e eVar = (linkedHashMap == null || (i13 = aVarA.f4883c) == -1) ? null : (e) linkedHashMap.get(strArrSplit[i13].trim());
                                    String str = strArrSplit[aVarA.f4884d];
                                    Matcher matcher = d.f4903a.matcher(str);
                                    int i17 = -1;
                                    PointF pointF = null;
                                    while (matcher.find()) {
                                        a aVar2 = aVarA;
                                        String strGroup = matcher.group(1);
                                        strGroup.getClass();
                                        try {
                                            PointF pointFA = d.a(strGroup);
                                            if (pointFA != null) {
                                                pointF = pointFA;
                                            }
                                        } catch (RuntimeException unused) {
                                        }
                                        try {
                                            Matcher matcher2 = d.f4906d.matcher(strGroup);
                                            if (matcher2.find()) {
                                                String strGroup2 = matcher2.group(1);
                                                strGroup2.getClass();
                                                iA = e.a(strGroup2);
                                            } else {
                                                iA = -1;
                                            }
                                            if (iA != -1) {
                                                i17 = iA;
                                            }
                                        } catch (RuntimeException unused2) {
                                        }
                                        aVarA = aVar2;
                                    }
                                    aVar = aVarA;
                                    String strReplace = d.f4903a.matcher(str).replaceAll("").replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                    float f8 = bVar.f4890n;
                                    float f9 = bVar.f4891o;
                                    SpannableString spannableString = new SpannableString(strReplace);
                                    if (eVar != null) {
                                        boolean z3 = eVar.f4913g;
                                        Integer num = eVar.f4910d;
                                        Integer num2 = eVar.f4909c;
                                        if (num2 != null) {
                                            i8 = 33;
                                            i9 = 0;
                                            spannableString.setSpan(new ForegroundColorSpan(num2.intValue()), 0, spannableString.length(), 33);
                                        } else {
                                            i8 = 33;
                                            i9 = 0;
                                        }
                                        if (eVar.f4916j == 3 && num != null) {
                                            spannableString.setSpan(new BackgroundColorSpan(num.intValue()), i9, spannableString.length(), i8);
                                        }
                                        float f10 = eVar.f4911e;
                                        if (f10 == -3.4028235E38f || f9 == -3.4028235E38f) {
                                            f6 = -3.4028235E38f;
                                            i10 = Integer.MIN_VALUE;
                                        } else {
                                            f6 = f10 / f9;
                                            i10 = 1;
                                        }
                                        boolean z4 = eVar.f4912f;
                                        if (z4 && z3) {
                                            f7 = f6;
                                            i11 = i10;
                                            i12 = 33;
                                            i4 = 0;
                                            spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
                                        } else {
                                            f7 = f6;
                                            i11 = i10;
                                            i12 = 33;
                                            i4 = 0;
                                            if (z4) {
                                                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                                            } else if (z3 != 0) {
                                                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                                            }
                                        }
                                        if (eVar.f4914h) {
                                            spannableString.setSpan(new UnderlineSpan(), i4, spannableString.length(), i12);
                                        }
                                        if (eVar.f4915i) {
                                            spannableString.setSpan(new StrikethroughSpan(), i4, spannableString.length(), i12);
                                        }
                                        f2 = f7;
                                        i5 = i11;
                                    } else {
                                        oVar = oVar;
                                        f8 = f8;
                                        i4 = 0;
                                        f2 = -3.4028235E38f;
                                        i5 = Integer.MIN_VALUE;
                                    }
                                    if (i17 == -1) {
                                        i17 = eVar != null ? eVar.f4908b : -1;
                                    }
                                    switch (i17) {
                                        case 0:
                                        default:
                                            z.k(i17, "Unknown alignment: ", "SsaParser");
                                        case -1:
                                            alignment = null;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            alignment = Layout.Alignment.ALIGN_NORMAL;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            alignment = Layout.Alignment.ALIGN_CENTER;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                            break;
                                    }
                                    int i18 = Integer.MIN_VALUE;
                                    switch (i17) {
                                        case 0:
                                        default:
                                            z.k(i17, "Unknown alignment: ", "SsaParser");
                                        case -1:
                                            i4 = Integer.MIN_VALUE;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            i4 = 1;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            i4 = 2;
                                            break;
                                    }
                                    switch (i17) {
                                        case 0:
                                        default:
                                            z.k(i17, "Unknown alignment: ", "SsaParser");
                                        case -1:
                                            break;
                                        case 1:
                                        case 2:
                                        case 3:
                                            i18 = 2;
                                            break;
                                        case 4:
                                        case 5:
                                        case 6:
                                            i18 = 1;
                                            break;
                                        case 7:
                                        case 8:
                                        case 9:
                                            i18 = 0;
                                            break;
                                    }
                                    if (pointF == 0 || f9 == -3.4028235E38f || f8 == -3.4028235E38f) {
                                        float f11 = 0.5f;
                                        if (i4 != 0) {
                                            i7 = 1;
                                            if (i4 != 1) {
                                                i6 = 2;
                                                f3 = i4 != 2 ? -3.4028235E38f : 0.95f;
                                            } else {
                                                i6 = 2;
                                                f3 = 0.5f;
                                            }
                                        } else {
                                            i6 = 2;
                                            i7 = 1;
                                            f3 = 0.05f;
                                        }
                                        if (i18 == 0) {
                                            f11 = 0.05f;
                                        } else if (i18 != i7) {
                                            f11 = i18 != i6 ? -3.4028235E38f : 0.95f;
                                        }
                                        f4 = f11;
                                        f5 = f3;
                                    } else {
                                        float f12 = pointF.x / f8;
                                        f4 = pointF.y / f9;
                                        f5 = f12;
                                    }
                                    p041q.b bVar2 = new p041q.b(spannableString, alignment, null, null, f4, 0, i18, f5, i4, i5, f2, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f);
                                    int iA2 = a(jC2, arrayList2, arrayList);
                                    for (int iA3 = a(jC, arrayList2, arrayList); iA3 < iA2; iA3++) {
                                        ((List) arrayList.get(iA3)).add(bVar2);
                                    }
                                }
                            }
                        }
                    }
                    charset = charsetC;
                    j2 = j3;
                    aVar = aVarA;
                    oVar = oVar;
                } else {
                    charset = charsetC;
                    j2 = j3;
                    aVar = aVarA;
                    oVar = oVar;
                }
                bVar = this;
                charsetC = charset;
                j3 = j2;
                aVarA = aVar;
                oVar = oVar;
            }
        }
    }

    @Override // p042q0.l
    public final int h() {
        return 1;
    }
}
