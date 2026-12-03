package p058y0;

import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p012e1.d;
import p041q.e;
import p041q.f;
import p044r.k;
import p044r.o;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f5825a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f5826b = Pattern.compile("(\\S+?):(\\S+)");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map f5827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map f5828d;

    static {
        HashMap map = new HashMap();
        map.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f5827c = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f5828d = Collections.unmodifiableMap(map2);
    }

    public static void a(String str, e eVar, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        int i2;
        int i3;
        int i4;
        int i5 = eVar.f5809b;
        int length = spannableStringBuilder.length();
        String str2 = eVar.f5808a;
        str2.getClass();
        int i6 = -1;
        switch (str2) {
            case "":
            case "lang":
                break;
            case "b":
                spannableStringBuilder.setSpan(new StyleSpan(1), i5, length, 33);
                break;
            case "c":
                for (String str3 : eVar.f5811d) {
                    Map map = f5827c;
                    if (map.containsKey(str3)) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str3)).intValue()), i5, length, 33);
                    } else {
                        Map map2 = f5828d;
                        if (map2.containsKey(str3)) {
                            spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str3)).intValue()), i5, length, 33);
                        }
                    }
                }
                break;
            case "i":
                spannableStringBuilder.setSpan(new StyleSpan(2), i5, length, 33);
                break;
            case "u":
                spannableStringBuilder.setSpan(new UnderlineSpan(), i5, length, 33);
                break;
            case "v":
                spannableStringBuilder.setSpan(new p041q.h(eVar.f5810c), i5, length, 33);
                break;
            case "ruby":
                int iC = c(list2, str, eVar);
                ArrayList arrayList = new ArrayList(list.size());
                arrayList.addAll(list);
                Collections.sort(arrayList, d.f5805c);
                int i7 = eVar.f5809b;
                int i8 = 0;
                int length2 = 0;
                while (i8 < arrayList.size()) {
                    if ("rt".equals(((d) arrayList.get(i8)).f5806a.f5808a)) {
                        d dVar = (d) arrayList.get(i8);
                        int iC2 = c(list2, str, dVar.f5806a);
                        if (iC2 == i6) {
                            iC2 = iC != i6 ? iC : 1;
                        }
                        int i9 = dVar.f5806a.f5809b - length2;
                        int i10 = dVar.f5807b - length2;
                        CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i9, i10);
                        spannableStringBuilder.delete(i9, i10);
                        spannableStringBuilder.setSpan(new f(charSequenceSubSequence.toString(), iC2), i7, i9, 33);
                        length2 = charSequenceSubSequence.length() + length2;
                        i7 = i9;
                    }
                    i8++;
                    i6 = -1;
                }
                break;
            default:
                return;
        }
        ArrayList arrayListB = b(list2, str, eVar);
        for (int i11 = 0; i11 < arrayListB.size(); i11++) {
            b bVar = ((f) arrayListB.get(i11)).f5813k;
            int i12 = bVar.f5797l;
            if (i12 == -1 && bVar.m == -1) {
                i2 = -1;
            } else {
                i2 = (bVar.m == 1 ? (char) 2 : (char) 0) | (i12 == 1 ? (char) 1 : (char) 0);
            }
            if (i2 != -1) {
                int i13 = bVar.f5797l;
                if (i13 == -1 && bVar.m == -1) {
                    i4 = -1;
                    i3 = 1;
                } else {
                    i3 = 1;
                    i4 = (i13 == 1 ? 1 : 0) | (bVar.m == 1 ? 2 : 0);
                }
                d.a(spannableStringBuilder, new StyleSpan(i4), i5, length);
            } else {
                i3 = 1;
            }
            if (bVar.f5795j == i3) {
                spannableStringBuilder.setSpan(new StrikethroughSpan(), i5, length, 33);
            }
            if (bVar.f5796k == i3) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i5, length, 33);
            }
            if (bVar.f5792g) {
                if (!bVar.f5792g) {
                    throw new IllegalStateException("Font color not defined");
                }
                d.a(spannableStringBuilder, new ForegroundColorSpan(bVar.f5791f), i5, length);
            }
            if (bVar.f5794i) {
                if (!bVar.f5794i) {
                    throw new IllegalStateException("Background color not defined.");
                }
                d.a(spannableStringBuilder, new BackgroundColorSpan(bVar.f5793h), i5, length);
            }
            if (bVar.f5790e != null) {
                d.a(spannableStringBuilder, new TypefaceSpan(bVar.f5790e), i5, length);
            }
            int i14 = bVar.f5798n;
            if (i14 == 1) {
                d.a(spannableStringBuilder, new AbsoluteSizeSpan((int) bVar.f5799o, true), i5, length);
            } else if (i14 == 2) {
                d.a(spannableStringBuilder, new RelativeSizeSpan(bVar.f5799o), i5, length);
            } else if (i14 == 3) {
                d.a(spannableStringBuilder, new RelativeSizeSpan(bVar.f5799o / 100.0f), i5, length);
            }
            if (bVar.f5801q) {
                spannableStringBuilder.setSpan(new e(), i5, length, 33);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5, types: [int] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    public static ArrayList b(List list, String str, e eVar) {
        ?? size;
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            b bVar = (b) list.get(i2);
            String str2 = eVar.f5808a;
            Set set = eVar.f5811d;
            String str3 = eVar.f5810c;
            if (bVar.f5786a.isEmpty() && bVar.f5787b.isEmpty() && bVar.f5788c.isEmpty() && bVar.f5789d.isEmpty()) {
                size = TextUtils.isEmpty(str2);
            } else {
                int iA = b.a(b.a(b.a(0, 1073741824, bVar.f5786a, str), 2, bVar.f5787b, str2), 4, bVar.f5789d, str3);
                size = (iA == -1 || !set.containsAll(bVar.f5788c)) ? 0 : iA + (bVar.f5788c.size() * 4);
            }
            if (size > 0) {
                arrayList.add(new f(size, bVar));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static int c(List list, String str, e eVar) {
        ArrayList arrayListB = b(list, str, eVar);
        for (int i2 = 0; i2 < arrayListB.size(); i2++) {
            int i3 = ((f) arrayListB.get(i2)).f5813k.f5800p;
            if (i3 != -1) {
                return i3;
            }
        }
        return -1;
    }

    public static c d(String str, Matcher matcher, o oVar, ArrayList arrayList) {
        g gVar = new g();
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            gVar.f5814a = i.c(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            gVar.f5815b = i.c(strGroup2);
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            e(strGroup3, gVar);
            StringBuilder sb = new StringBuilder();
            oVar.getClass();
            String strI = oVar.i(StandardCharsets.UTF_8);
            while (!TextUtils.isEmpty(strI)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(strI.trim());
                strI = oVar.i(StandardCharsets.UTF_8);
            }
            gVar.f5816c = f(str, sb.toString(), arrayList);
            return new c(gVar.a().a(), gVar.f5814a, gVar.f5815b);
        } catch (NumberFormatException unused) {
            k.w("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void e(String str, g gVar) {
        int i2;
        int i3;
        int i4;
        Matcher matcher = f5826b.matcher(str);
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            try {
                if ("line".equals(strGroup)) {
                    g(strGroup2, gVar);
                } else {
                    if ("align".equals(strGroup)) {
                        switch (strGroup2) {
                            case "center":
                            case "middle":
                                i2 = 2;
                                break;
                            case "end":
                                i2 = 3;
                                break;
                            case "left":
                                i2 = 4;
                                break;
                            case "right":
                                i2 = 5;
                                break;
                            case "start":
                                i2 = 1;
                                break;
                            default:
                                k.w("WebvttCueParser", "Invalid alignment value: ".concat(strGroup2));
                                i2 = 2;
                                break;
                        }
                        gVar.f5817d = i2;
                    } else if ("position".equals(strGroup)) {
                        int iIndexOf = strGroup2.indexOf(44);
                        if (iIndexOf != -1) {
                            String strSubstring = strGroup2.substring(iIndexOf + 1);
                            strSubstring.getClass();
                            switch (strSubstring) {
                                case "line-left":
                                case "start":
                                    i3 = 0;
                                    break;
                                case "center":
                                case "middle":
                                    i3 = 1;
                                    break;
                                case "line-right":
                                case "end":
                                    i3 = 2;
                                    break;
                                default:
                                    k.w("WebvttCueParser", "Invalid anchor value: ".concat(strSubstring));
                                    i3 = Integer.MIN_VALUE;
                                    break;
                            }
                            gVar.f5822i = i3;
                            strGroup2 = strGroup2.substring(0, iIndexOf);
                        }
                        gVar.f5821h = i.b(strGroup2);
                    } else if ("size".equals(strGroup)) {
                        gVar.f5823j = i.b(strGroup2);
                    } else if ("vertical".equals(strGroup)) {
                        if (strGroup2.equals("lr")) {
                            i4 = 2;
                        } else if (strGroup2.equals("rl")) {
                            i4 = 1;
                        } else {
                            k.w("WebvttCueParser", "Invalid 'vertical' value: ".concat(strGroup2));
                            i4 = Integer.MIN_VALUE;
                        }
                        gVar.f5824k = i4;
                    } else {
                        k.w("WebvttCueParser", "Unknown cue setting " + strGroup + ":" + strGroup2);
                    }
                }
            } catch (NumberFormatException unused) {
                k.w("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    public static SpannedString f(String str, String str2, List list) {
        char c2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            String strTrim = "";
            if (i2 >= str2.length()) {
                while (!arrayDeque.isEmpty()) {
                    a(str, (e) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
                }
                a(str, new e("", 0, "", Collections.EMPTY_SET), Collections.EMPTY_LIST, spannableStringBuilder, list);
                return SpannedString.valueOf(spannableStringBuilder);
            }
            char cCharAt = str2.charAt(i2);
            if (cCharAt == '&') {
                i2++;
                int iIndexOf = str2.indexOf(59, i2);
                int iIndexOf2 = str2.indexOf(32, i2);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    String strSubstring = str2.substring(i2, iIndexOf);
                    strSubstring.getClass();
                    switch (strSubstring) {
                        case "gt":
                            spannableStringBuilder.append('>');
                            break;
                        case "lt":
                            spannableStringBuilder.append('<');
                            break;
                        case "amp":
                            spannableStringBuilder.append('&');
                            break;
                        case "nbsp":
                            spannableStringBuilder.append(' ');
                            break;
                        default:
                            k.w("WebvttCueParser", "ignoring unsupported entity: '&" + strSubstring + ";'");
                            break;
                    }
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i2 = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
                i2++;
            } else {
                int length = i2 + 1;
                if (length < str2.length()) {
                    boolean z2 = str2.charAt(length) == '/';
                    int iIndexOf3 = str2.indexOf(62, length);
                    length = iIndexOf3 == -1 ? str2.length() : iIndexOf3 + 1;
                    int i3 = length - 2;
                    boolean z3 = str2.charAt(i3) == '/';
                    int i4 = i2 + (z2 ? 2 : 1);
                    if (!z3) {
                        i3 = length - 1;
                    }
                    String strSubstring2 = str2.substring(i4, i3);
                    if (!strSubstring2.trim().isEmpty()) {
                        String strTrim2 = strSubstring2.trim();
                        k.c(!strTrim2.isEmpty());
                        int i5 = w.f4543a;
                        String str3 = strTrim2.split("[ \\.]", 2)[0];
                        str3.getClass();
                        switch (str3) {
                            case "b":
                            case "c":
                            case "i":
                            case "u":
                            case "v":
                            case "rt":
                            case "lang":
                            case "ruby":
                                if (!z2) {
                                    if (!z3) {
                                        int length2 = spannableStringBuilder.length();
                                        String strTrim3 = strSubstring2.trim();
                                        k.c(!strTrim3.isEmpty());
                                        int iIndexOf4 = strTrim3.indexOf(" ");
                                        if (iIndexOf4 == -1) {
                                            c2 = 0;
                                        } else {
                                            strTrim = strTrim3.substring(iIndexOf4).trim();
                                            c2 = 0;
                                            strTrim3 = strTrim3.substring(0, iIndexOf4);
                                        }
                                        String[] strArrSplit = strTrim3.split("\\.", -1);
                                        String str4 = strArrSplit[c2];
                                        HashSet hashSet = new HashSet();
                                        for (int i6 = 1; i6 < strArrSplit.length; i6++) {
                                            hashSet.add(strArrSplit[i6]);
                                        }
                                        arrayDeque.push(new e(str4, length2, strTrim, hashSet));
                                    }
                                    break;
                                } else {
                                    while (!arrayDeque.isEmpty()) {
                                        e eVar = (e) arrayDeque.pop();
                                        a(str, eVar, arrayList, spannableStringBuilder, list);
                                        if (arrayDeque.isEmpty()) {
                                            arrayList.clear();
                                        } else {
                                            arrayList.add(new d(eVar, spannableStringBuilder.length()));
                                        }
                                        if (eVar.f5808a.equals(str3)) {
                                            break;
                                        }
                                    }
                                    break;
                                }
                                break;
                        }
                    }
                }
                i2 = length;
            }
        }
    }

    public static void g(String str, g gVar) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            String strSubstring = str.substring(iIndexOf + 1);
            strSubstring.getClass();
            int i2 = 2;
            switch (strSubstring) {
                case "center":
                case "middle":
                    i2 = 1;
                    break;
                case "end":
                    break;
                case "start":
                    i2 = 0;
                    break;
                default:
                    k.w("WebvttCueParser", "Invalid anchor value: ".concat(strSubstring));
                    i2 = Integer.MIN_VALUE;
                    break;
            }
            gVar.f5820g = i2;
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            gVar.f5818e = i.b(str);
            gVar.f5819f = 0;
        } else {
            gVar.f5818e = Integer.parseInt(str);
            gVar.f5819f = 1;
        }
    }
}
