package p054w0;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Pair;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import p012e1.d;
import p041q.a;
import p041q.e;
import p041q.f;
import p041q.g;
import p044r.k;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f5387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f5388f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String[] f5389g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f5390h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f5391i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f5392j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f5393k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f5394l;
    public ArrayList m;

    public c(String str, String str2, long j2, long j3, g gVar, String[] strArr, String str3, String str4, c cVar) {
        this.f5383a = str;
        this.f5384b = str2;
        this.f5391i = str4;
        this.f5388f = gVar;
        this.f5389g = strArr;
        this.f5385c = str2 != null;
        this.f5386d = j2;
        this.f5387e = j3;
        str3.getClass();
        this.f5390h = str3;
        this.f5392j = cVar;
        this.f5393k = new HashMap();
        this.f5394l = new HashMap();
    }

    public static c a(String str) {
        return new c(null, str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    public static SpannableStringBuilder e(String str, TreeMap treeMap) {
        if (!treeMap.containsKey(str)) {
            a aVar = new a();
            aVar.f4339a = new SpannableStringBuilder();
            treeMap.put(str, aVar);
        }
        CharSequence charSequence = ((a) treeMap.get(str)).f4339a;
        charSequence.getClass();
        return (SpannableStringBuilder) charSequence;
    }

    public final c b(int i2) {
        ArrayList arrayList = this.m;
        if (arrayList != null) {
            return (c) arrayList.get(i2);
        }
        throw new IndexOutOfBoundsException();
    }

    public final int c() {
        ArrayList arrayList = this.m;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final void d(TreeSet treeSet, boolean z2) {
        String str = this.f5383a;
        boolean zEquals = "p".equals(str);
        boolean zEquals2 = "div".equals(str);
        if (z2 || zEquals || (zEquals2 && this.f5391i != null)) {
            long j2 = this.f5386d;
            if (j2 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j2));
            }
            long j3 = this.f5387e;
            if (j3 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j3));
            }
        }
        if (this.m == null) {
            return;
        }
        for (int i2 = 0; i2 < this.m.size(); i2++) {
            ((c) this.m.get(i2)).d(treeSet, z2 || zEquals);
        }
    }

    public final boolean f(long j2) {
        long j3 = this.f5386d;
        long j4 = this.f5387e;
        if (j3 == -9223372036854775807L && j4 == -9223372036854775807L) {
            return true;
        }
        if (j3 <= j2 && j4 == -9223372036854775807L) {
            return true;
        }
        if (j3 != -9223372036854775807L || j2 >= j4) {
            return j3 <= j2 && j2 < j4;
        }
        return true;
    }

    public final void g(long j2, String str, ArrayList arrayList) {
        String str2;
        String str3 = this.f5390h;
        if (!"".equals(str3)) {
            str = str3;
        }
        if (f(j2) && "div".equals(this.f5383a) && (str2 = this.f5391i) != null) {
            arrayList.add(new Pair(str, str2));
            return;
        }
        for (int i2 = 0; i2 < c(); i2++) {
            b(i2).g(j2, str, arrayList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:143:0x020b  */
    /* JADX WARN: Code duplicated, block: B:146:0x0219  */
    /* JADX WARN: Code duplicated, block: B:148:0x021c  */
    /* JADX WARN: Code duplicated, block: B:150:0x021f  */
    /* JADX WARN: Code duplicated, block: B:151:0x0225  */
    /* JADX WARN: Code duplicated, block: B:153:0x0238  */
    /* JADX WARN: Code duplicated, block: B:165:0x026a  */
    /* JADX WARN: Code duplicated, block: B:168:0x0282  */
    /* JADX WARN: Code duplicated, block: B:169:0x0291  */
    /* JADX WARN: Code duplicated, block: B:172:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:174:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:177:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:180:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:193:0x02ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x02ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bb  */
    public final void h(long j2, Map map, HashMap map2, String str, TreeMap treeMap) {
        Iterator it;
        int i2;
        c cVar;
        int i3;
        g gVarD;
        int i4;
        float f2;
        float f3;
        float f4;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        RelativeSizeSpan[] relativeSizeSpanArr;
        int length;
        float sizeChange;
        int i5;
        RelativeSizeSpan relativeSizeSpan;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        Map map3 = map;
        if (f(j2)) {
            String str2 = this.f5390h;
            String str3 = "".equals(str2) ? str : str2;
            Iterator it2 = this.f5394l.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                String str4 = (String) entry.getKey();
                HashMap map4 = this.f5393k;
                int iIntValue = map4.containsKey(str4) ? ((Integer) map4.get(str4)).intValue() : 0;
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (iIntValue != iIntValue2) {
                    a aVar = (a) treeMap.get(str4);
                    aVar.getClass();
                    f fVar = (f) map2.get(str3);
                    fVar.getClass();
                    int i11 = fVar.f5415j;
                    g gVarD2 = d.D(this.f5388f, this.f5389g, map3);
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) aVar.f4339a;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                        aVar.f4339a = spannableStringBuilder;
                    }
                    if (gVarD2 != null) {
                        int i12 = gVarD2.f5423h;
                        int i13 = 1;
                        if (((i12 == -1 && gVarD2.f5424i == -1) ? -1 : (i12 == 1 ? (char) 1 : (char) 0) | (gVarD2.f5424i == 1 ? (char) 2 : (char) 0)) != -1) {
                            int i14 = gVarD2.f5423h;
                            if (i14 != -1) {
                                if (i14 == i13) {
                                    i8 = i13;
                                } else {
                                    i8 = 0;
                                }
                                if (gVarD2.f5424i == i13) {
                                    i9 = 2;
                                } else {
                                    i9 = 0;
                                }
                                i10 = i8 | i9;
                            } else if (gVarD2.f5424i == -1) {
                                i10 = -1;
                                i13 = 1;
                            } else {
                                i13 = 1;
                                if (i14 == i13) {
                                    i8 = i13;
                                } else {
                                    i8 = 0;
                                }
                                if (gVarD2.f5424i == i13) {
                                    i9 = 2;
                                } else {
                                    i9 = 0;
                                }
                                i10 = i8 | i9;
                            }
                            StyleSpan styleSpan = new StyleSpan(i10);
                            i2 = 33;
                            spannableStringBuilder.setSpan(styleSpan, iIntValue, iIntValue2, 33);
                        } else {
                            i2 = 33;
                        }
                        if (gVarD2.f5421f == i13) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), iIntValue, iIntValue2, i2);
                        }
                        if (gVarD2.f5422g == i13) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), iIntValue, iIntValue2, i2);
                        }
                        if (gVarD2.f5418c) {
                            if (!gVarD2.f5418c) {
                                throw new IllegalStateException("Font color has not been defined.");
                            }
                            d.a(spannableStringBuilder, new ForegroundColorSpan(gVarD2.f5417b), iIntValue, iIntValue2);
                        }
                        if (gVarD2.f5420e) {
                            if (!gVarD2.f5420e) {
                                throw new IllegalStateException("Background color has not been defined.");
                            }
                            d.a(spannableStringBuilder, new BackgroundColorSpan(gVarD2.f5419d), iIntValue, iIntValue2);
                        }
                        if (gVarD2.f5416a != null) {
                            d.a(spannableStringBuilder, new TypefaceSpan(gVarD2.f5416a), iIntValue, iIntValue2);
                        }
                        b bVar = gVarD2.f5432r;
                        if (bVar != null) {
                            int i15 = bVar.f5380a;
                            if (i15 == -1) {
                                i15 = (i11 == 2 || i11 == 1) ? 3 : 1;
                                i7 = 1;
                            } else {
                                i7 = bVar.f5381b;
                            }
                            int i16 = bVar.f5382c;
                            if (i16 == -2) {
                                i16 = 1;
                            }
                            d.a(spannableStringBuilder, new g(i15, i7, i16), iIntValue, iIntValue2);
                        }
                        int i17 = gVarD2.m;
                        if (i17 == 2) {
                            c cVar2 = this.f5392j;
                            while (true) {
                                if (cVar2 == null) {
                                    cVar2 = null;
                                    break;
                                }
                                g gVarD3 = d.D(cVar2.f5388f, cVar2.f5389g, map3);
                                if (gVarD3 != null && gVarD3.m == 1) {
                                    break;
                                } else {
                                    cVar2 = cVar2.f5392j;
                                }
                            }
                            if (cVar2 != null) {
                                ArrayDeque arrayDeque = new ArrayDeque();
                                arrayDeque.push(cVar2);
                                while (true) {
                                    if (arrayDeque.isEmpty()) {
                                        cVar = null;
                                        break;
                                    }
                                    c cVar3 = (c) arrayDeque.pop();
                                    g gVarD4 = d.D(cVar3.f5388f, cVar3.f5389g, map3);
                                    if (gVarD4 != null && gVarD4.m == 3) {
                                        cVar = cVar3;
                                        break;
                                    }
                                    for (int iC = cVar3.c() - 1; iC >= 0; iC--) {
                                        arrayDeque.push(cVar3.b(iC));
                                    }
                                }
                                if (cVar != null) {
                                    if (cVar.c() == 1) {
                                        i3 = 0;
                                        if (cVar.b(0).f5384b != null) {
                                            String str5 = cVar.b(0).f5384b;
                                            int i18 = w.f4543a;
                                            g gVarD5 = d.D(cVar.f5388f, cVar.f5389g, map3);
                                            int i19 = gVarD5 != null ? gVarD5.f5428n : -1;
                                            if (i19 == -1 && (gVarD = d.D(cVar2.f5388f, cVar2.f5389g, map3)) != null) {
                                                i19 = gVarD.f5428n;
                                            }
                                            spannableStringBuilder.setSpan(new f(str5, i19), iIntValue, iIntValue2, 33);
                                        }
                                    } else {
                                        i3 = 0;
                                    }
                                    k.o("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                                }
                            }
                            if (gVarD2.f5431q == 1) {
                                d.a(spannableStringBuilder, new e(), iIntValue, iIntValue2);
                            }
                            i4 = gVarD2.f5425j;
                            f2 = 100.0f;
                            if (i4 != 1) {
                                it = it2;
                                f3 = 100.0f;
                                d.a(spannableStringBuilder, new AbsoluteSizeSpan((int) gVarD2.f5426k, true), iIntValue, iIntValue2);
                            } else if (i4 != 2) {
                                it = it2;
                                f3 = 100.0f;
                                d.a(spannableStringBuilder, new RelativeSizeSpan(gVarD2.f5426k), iIntValue, iIntValue2);
                            } else if (i4 != 3) {
                                it = it2;
                                f3 = 100.0f;
                            } else {
                                float f5 = gVarD2.f5426k / 100.0f;
                                relativeSizeSpanArr = (RelativeSizeSpan[]) spannableStringBuilder.getSpans(iIntValue, iIntValue2, RelativeSizeSpan.class);
                                length = relativeSizeSpanArr.length;
                                int i20 = i3;
                                sizeChange = f5;
                                i5 = i20;
                                while (i5 < length) {
                                    float f6 = f2;
                                    relativeSizeSpan = relativeSizeSpanArr[i5];
                                    Iterator it3 = it2;
                                    if (spannableStringBuilder.getSpanStart(relativeSizeSpan) <= iIntValue && spannableStringBuilder.getSpanEnd(relativeSizeSpan) >= iIntValue2) {
                                        sizeChange = relativeSizeSpan.getSizeChange() * sizeChange;
                                    }
                                    if (spannableStringBuilder.getSpanStart(relativeSizeSpan) == iIntValue || spannableStringBuilder.getSpanEnd(relativeSizeSpan) != iIntValue2) {
                                        i6 = i5;
                                    } else {
                                        i6 = i5;
                                        if (spannableStringBuilder.getSpanFlags(relativeSizeSpan) == 33) {
                                            spannableStringBuilder.removeSpan(relativeSizeSpan);
                                        }
                                    }
                                    i5 = i6 + 1;
                                    f2 = f6;
                                    it2 = it3;
                                }
                                it = it2;
                                f3 = f2;
                                spannableStringBuilder.setSpan(new RelativeSizeSpan(sizeChange), iIntValue, iIntValue2, 33);
                            }
                            if ("p".equals(this.f5383a)) {
                                f4 = gVarD2.f5433s;
                                if (f4 != Float.MAX_VALUE) {
                                    aVar.f4354q = (f4 * (-90.0f)) / f3;
                                }
                                alignment = gVarD2.f5429o;
                                if (alignment != null) {
                                    aVar.f4341c = alignment;
                                }
                                alignment2 = gVarD2.f5430p;
                                if (alignment2 != null) {
                                    aVar.f4342d = alignment2;
                                }
                            }
                        } else if (i17 == 3 || i17 == 4) {
                            spannableStringBuilder.setSpan(new a(), iIntValue, iIntValue2, 33);
                        }
                        i3 = 0;
                        if (gVarD2.f5431q == 1) {
                            d.a(spannableStringBuilder, new e(), iIntValue, iIntValue2);
                        }
                        i4 = gVarD2.f5425j;
                        f2 = 100.0f;
                        if (i4 != 1) {
                            it = it2;
                            f3 = 100.0f;
                            d.a(spannableStringBuilder, new AbsoluteSizeSpan((int) gVarD2.f5426k, true), iIntValue, iIntValue2);
                        } else if (i4 != 2) {
                            it = it2;
                            f3 = 100.0f;
                            d.a(spannableStringBuilder, new RelativeSizeSpan(gVarD2.f5426k), iIntValue, iIntValue2);
                        } else if (i4 != 3) {
                            it = it2;
                            f3 = 100.0f;
                        } else {
                            float f7 = gVarD2.f5426k / 100.0f;
                            relativeSizeSpanArr = (RelativeSizeSpan[]) spannableStringBuilder.getSpans(iIntValue, iIntValue2, RelativeSizeSpan.class);
                            length = relativeSizeSpanArr.length;
                            int i21 = i3;
                            sizeChange = f7;
                            i5 = i21;
                            while (i5 < length) {
                                float f8 = f2;
                                relativeSizeSpan = relativeSizeSpanArr[i5];
                                Iterator it4 = it2;
                                if (spannableStringBuilder.getSpanStart(relativeSizeSpan) <= iIntValue) {
                                    sizeChange = relativeSizeSpan.getSizeChange() * sizeChange;
                                }
                                if (spannableStringBuilder.getSpanStart(relativeSizeSpan) == iIntValue) {
                                    i6 = i5;
                                } else {
                                    i6 = i5;
                                }
                                i5 = i6 + 1;
                                f2 = f8;
                                it2 = it4;
                            }
                            it = it2;
                            f3 = f2;
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(sizeChange), iIntValue, iIntValue2, 33);
                        }
                        if ("p".equals(this.f5383a)) {
                            f4 = gVarD2.f5433s;
                            if (f4 != Float.MAX_VALUE) {
                                aVar.f4354q = (f4 * (-90.0f)) / f3;
                            }
                            alignment = gVarD2.f5429o;
                            if (alignment != null) {
                                aVar.f4341c = alignment;
                            }
                            alignment2 = gVarD2.f5430p;
                            if (alignment2 != null) {
                                aVar.f4342d = alignment2;
                            }
                        }
                    }
                    it2 = it;
                }
                it = it2;
                it2 = it;
            }
            int i22 = 0;
            while (i22 < c()) {
                b(i22).h(j2, map3, map2, str3, treeMap);
                i22++;
                map3 = map;
            }
        }
    }

    public final void i(long j2, boolean z2, String str, TreeMap treeMap) {
        HashMap map = this.f5393k;
        map.clear();
        HashMap map2 = this.f5394l;
        map2.clear();
        String str2 = this.f5383a;
        if ("metadata".equals(str2)) {
            return;
        }
        String str3 = this.f5390h;
        String str4 = "".equals(str3) ? str : str3;
        if (this.f5385c && z2) {
            SpannableStringBuilder spannableStringBuilderE = e(str4, treeMap);
            String str5 = this.f5384b;
            str5.getClass();
            spannableStringBuilderE.append((CharSequence) str5);
            return;
        }
        if ("br".equals(str2) && z2) {
            e(str4, treeMap).append('\n');
            return;
        }
        if (f(j2)) {
            for (Map.Entry entry : treeMap.entrySet()) {
                String str6 = (String) entry.getKey();
                CharSequence charSequence = ((a) entry.getValue()).f4339a;
                charSequence.getClass();
                map.put(str6, Integer.valueOf(charSequence.length()));
            }
            boolean zEquals = "p".equals(str2);
            for (int i2 = 0; i2 < c(); i2++) {
                b(i2).i(j2, z2 || zEquals, str4, treeMap);
            }
            if (zEquals) {
                SpannableStringBuilder spannableStringBuilderE2 = e(str4, treeMap);
                int length = spannableStringBuilderE2.length() - 1;
                while (length >= 0 && spannableStringBuilderE2.charAt(length) == ' ') {
                    length--;
                }
                if (length >= 0 && spannableStringBuilderE2.charAt(length) != '\n') {
                    spannableStringBuilderE2.append('\n');
                }
            }
            for (Map.Entry entry2 : treeMap.entrySet()) {
                String str7 = (String) entry2.getKey();
                CharSequence charSequence2 = ((a) entry2.getValue()).f4339a;
                charSequence2.getClass();
                map2.put(str7, Integer.valueOf(charSequence2.length()));
            }
        }
    }
}
