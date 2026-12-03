package p031l1;

import B.z;
import C.p;
import T.AbstractC0099b;
import T.I;
import T.InterfaceC0107j;
import T.K;
import T.q;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import c1.f;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p012e1.d;
import p037o.C0135m;
import p037o.C0136n;
import p037o.D;
import p038o0.e;
import p038o0.j;
import p042q0.k;
import p042q0.l;
import p044r.c;
import p044r.o;
import p044r.t;
import p044r.w;
import p048t.g;
import p048t.h;
import p058y0.a;
import p058y0.b;
import p058y0.i;
import p060z0.A;
import p060z0.B;
import p060z0.C;
import p060z0.E;

/* JADX INFO: loaded from: classes.dex */
public final class n implements d, g, l, InterfaceC0107j, A {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static p001a1.A f3664l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f3665j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f3666k;

    public n(Object obj, String str) {
        this.f3665j = str;
        this.f3666k = obj;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:39:0x00e7
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // T.InterfaceC0107j
    public T.C0106i a(T.p r17, long r18) {
        /*
            Method dump skipped, instruction units count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p031l1.n.a(T.p, long):T.i");
    }

    @Override // p060z0.A
    public void c(o oVar) {
        C c2 = (C) this.f3666k;
        SparseArray sparseArray = c2.f5925h;
        K k2 = (K) this.f3665j;
        if (oVar.u() == 0 && (oVar.u() & 128) != 0) {
            oVar.H(6);
            int iA = oVar.a() / 4;
            for (int i2 = 0; i2 < iA; i2++) {
                oVar.f(k2.f2289b, 0, 4);
                k2.q(0);
                int i3 = k2.i(16);
                k2.t(3);
                if (i3 == 0) {
                    k2.t(13);
                } else {
                    int i4 = k2.i(13);
                    if (sparseArray.get(i4) == null) {
                        sparseArray.put(i4, new B(new j(c2, i4)));
                        c2.f5930n++;
                    }
                }
            }
            if (c2.f5918a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override // p048t.g
    public h e() {
        return new p048t.l((Context) this.f3665j, ((e) this.f3666k).e());
    }

    /* JADX WARN: Code duplicated, block: B:129:0x0252  */
    /* JADX WARN: Code duplicated, block: B:130:0x025d  */
    /* JADX WARN: Code duplicated, block: B:132:0x0266  */
    /* JADX WARN: Code duplicated, block: B:133:0x0270  */
    /* JADX WARN: Code duplicated, block: B:135:0x0278  */
    /* JADX WARN: Code duplicated, block: B:137:0x0280  */
    /* JADX WARN: Code duplicated, block: B:138:0x0284  */
    /* JADX WARN: Code duplicated, block: B:140:0x028c  */
    /* JADX WARN: Code duplicated, block: B:141:0x0291  */
    /* JADX WARN: Code duplicated, block: B:143:0x0299  */
    /* JADX WARN: Code duplicated, block: B:149:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:151:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:153:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:155:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:156:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:158:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:159:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:161:0x02de  */
    /* JADX WARN: Code duplicated, block: B:163:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:164:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:166:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:168:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:169:0x0300  */
    /* JADX WARN: Code duplicated, block: B:171:0x0308  */
    /* JADX WARN: Code duplicated, block: B:173:0x0318  */
    /* JADX WARN: Code duplicated, block: B:174:0x0331  */
    /* JADX WARN: Code duplicated, block: B:177:0x0342  */
    /* JADX WARN: Code duplicated, block: B:180:0x034b  */
    /* JADX WARN: Code duplicated, block: B:181:0x034d  */
    /* JADX WARN: Code duplicated, block: B:184:0x0356  */
    /* JADX WARN: Code duplicated, block: B:185:0x0358  */
    /* JADX WARN: Code duplicated, block: B:188:0x0361  */
    /* JADX WARN: Code duplicated, block: B:192:0x036b  */
    /* JADX WARN: Code duplicated, block: B:193:0x036f  */
    /* JADX WARN: Code duplicated, block: B:194:0x0374  */
    /* JADX WARN: Code duplicated, block: B:239:0x0365 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x0385 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x0385 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:0x0385 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x0385 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:278:0x0385 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ae  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:173:0x0318, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v15 */
    @Override // p042q0.l
    public void f(byte[] bArr, int i2, int i3, k kVar, c cVar) {
        p058y0.c cVarD;
        String strTrim;
        String string;
        Matcher matcher;
        String strGroup;
        byte b2;
        int i4;
        boolean z2;
        n nVar = this;
        o oVar = (o) nVar.f3665j;
        oVar.E(bArr, i2 + i3);
        oVar.G(i2);
        ArrayList arrayList = new ArrayList();
        try {
            i.d(oVar);
            while (!TextUtils.isEmpty(oVar.i(StandardCharsets.UTF_8))) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                boolean z3 = false;
                int i5 = -1;
                int i6 = 0;
                byte b3 = -1;
                while (true) {
                    int i7 = 1;
                    if (b3 == -1) {
                        i6 = oVar.f4529b;
                        String strI = oVar.i(StandardCharsets.UTF_8);
                        if (strI == null) {
                            b3 = 0;
                        } else if ("STYLE".equals(strI)) {
                            b3 = 2;
                        } else {
                            b3 = strI.startsWith("NOTE") ? (byte) 1 : (byte) 3;
                        }
                    } else {
                        oVar.G(i6);
                        if (b3 == 0) {
                            p pVar = new p();
                            pVar.f338j = Collections.unmodifiableList(new ArrayList(arrayList2));
                            pVar.f339k = new long[arrayList2.size() * 2];
                            for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                                p058y0.c cVar2 = (p058y0.c) arrayList2.get(i8);
                                int i9 = i8 * 2;
                                long[] jArr = (long[]) pVar.f339k;
                                jArr[i9] = cVar2.f5803b;
                                jArr[i9 + 1] = cVar2.f5804c;
                            }
                            long[] jArr2 = (long[]) pVar.f339k;
                            long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
                            pVar.f340l = jArrCopyOf;
                            Arrays.sort(jArrCopyOf);
                            d.L(pVar, kVar, cVar);
                            return;
                        }
                        if (b3 == 1) {
                            while (!TextUtils.isEmpty(oVar.i(StandardCharsets.UTF_8))) {
                            }
                        } else {
                            String str = null;
                            if (b3 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    throw new IllegalArgumentException("A style block was found after the first cue.");
                                }
                                oVar.i(StandardCharsets.UTF_8);
                                a aVar = (a) nVar.f3666k;
                                o oVar2 = aVar.f5784a;
                                StringBuilder sb = aVar.f5785b;
                                sb.setLength(0);
                                int i10 = oVar.f4529b;
                                while (!TextUtils.isEmpty(oVar.i(StandardCharsets.UTF_8))) {
                                }
                                oVar2.E(oVar.f4528a, oVar.f4529b);
                                oVar2.G(i10);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    a.c(oVar2);
                                    if (oVar2.a() >= 5 && "::cue".equals(oVar2.s(5, StandardCharsets.UTF_8))) {
                                        int i11 = oVar2.f4529b;
                                        String strB = a.b(oVar2, sb);
                                        if (strB == null) {
                                            strTrim = str;
                                        } else if ("{".equals(strB)) {
                                            oVar2.G(i11);
                                            strTrim = "";
                                        } else {
                                            if ("(".equals(strB)) {
                                                int i12 = oVar2.f4529b;
                                                int i13 = oVar2.f4530c;
                                                int i14 = z3 ? 1 : 0;
                                                while (i12 < i13 && i14 == 0) {
                                                    int i15 = i12 + 1;
                                                    i14 = ((char) oVar2.f4528a[i12]) == ')' ? i7 : z3 ? 1 : 0;
                                                    i12 = i15;
                                                }
                                                strTrim = oVar2.s((i12 - 1) - oVar2.f4529b, StandardCharsets.UTF_8).trim();
                                            } else {
                                                strTrim = str;
                                            }
                                            if (!")".equals(a.b(oVar2, sb))) {
                                                strTrim = str;
                                            }
                                        }
                                    } else {
                                        strTrim = str;
                                    }
                                    if (strTrim != null && "{".equals(a.b(oVar2, sb))) {
                                        b bVar = new b();
                                        bVar.f5786a = "";
                                        bVar.f5787b = "";
                                        bVar.f5788c = Collections.EMPTY_SET;
                                        bVar.f5789d = "";
                                        bVar.f5790e = str;
                                        bVar.f5792g = z3;
                                        bVar.f5794i = z3;
                                        bVar.f5795j = i5;
                                        bVar.f5796k = i5;
                                        bVar.f5797l = i5;
                                        bVar.m = i5;
                                        bVar.f5798n = i5;
                                        bVar.f5800p = i5;
                                        bVar.f5801q = z3;
                                        if (!"".equals(strTrim)) {
                                            int iIndexOf = strTrim.indexOf(91);
                                            if (iIndexOf != i5) {
                                                Matcher matcher2 = a.f5782c.matcher(strTrim.substring(iIndexOf));
                                                if (matcher2.matches()) {
                                                    String strGroup2 = matcher2.group(i7);
                                                    strGroup2.getClass();
                                                    bVar.f5789d = strGroup2;
                                                }
                                                strTrim = strTrim.substring(z3 ? 1 : 0, iIndexOf);
                                            }
                                            int i16 = w.f4543a;
                                            String[] strArrSplit = strTrim.split("\\.", i5);
                                            String str2 = strArrSplit[z3 ? 1 : 0];
                                            int iIndexOf2 = str2.indexOf(35);
                                            if (iIndexOf2 != i5) {
                                                bVar.f5787b = str2.substring(z3 ? 1 : 0, iIndexOf2);
                                                bVar.f5786a = str2.substring(iIndexOf2 + 1);
                                            } else {
                                                bVar.f5787b = str2;
                                            }
                                            if (strArrSplit.length > i7) {
                                                int length = strArrSplit.length;
                                                p044r.k.c(length <= strArrSplit.length ? i7 : z3 ? 1 : 0);
                                                bVar.f5788c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(strArrSplit, i7, length)));
                                            }
                                        }
                                        ?? r7 = z3 ? 1 : 0;
                                        String strB2 = null;
                                        while (r7 == 0) {
                                            int i17 = oVar2.f4529b;
                                            strB2 = a.b(oVar2, sb);
                                            ?? r14 = (strB2 == null || "}".equals(strB2)) ? i7 : z3;
                                            if (r14 == 0) {
                                                oVar2.G(i17);
                                                a.c(oVar2);
                                                String strA = a.a(oVar2, sb);
                                                if (!"".equals(strA) && ":".equals(a.b(oVar2, sb))) {
                                                    a.c(oVar2);
                                                    StringBuilder sb2 = new StringBuilder();
                                                    boolean z4 = false;
                                                    while (true) {
                                                        if (z4) {
                                                            string = sb2.toString();
                                                        } else {
                                                            int i18 = oVar2.f4529b;
                                                            boolean z5 = z4;
                                                            String strB3 = a.b(oVar2, sb);
                                                            if (strB3 == null) {
                                                                string = null;
                                                            } else if ("}".equals(strB3) || ";".equals(strB3)) {
                                                                oVar2.G(i18);
                                                                z4 = true;
                                                            } else {
                                                                sb2.append(strB3);
                                                                z4 = z5;
                                                            }
                                                        }
                                                    }
                                                    if (string != null && !"".equals(string)) {
                                                        int i19 = oVar2.f4529b;
                                                        String strB4 = a.b(oVar2, sb);
                                                        if (";".equals(strB4)) {
                                                            if ("color".equals(strA)) {
                                                                bVar.f5791f = p044r.b.a(string, true);
                                                                bVar.f5792g = true;
                                                            } else if ("background-color".equals(strA)) {
                                                                bVar.f5793h = p044r.b.a(string, true);
                                                                bVar.f5794i = true;
                                                            } else if ("ruby-position".equals(strA)) {
                                                                if ("over".equals(string)) {
                                                                    bVar.f5800p = 1;
                                                                } else if ("under".equals(string)) {
                                                                    bVar.f5800p = 2;
                                                                }
                                                            } else if ("text-combine-upright".equals(strA)) {
                                                                if ("all".equals(string)) {
                                                                    z2 = true;
                                                                } else {
                                                                    z2 = true;
                                                                }
                                                                bVar.f5801q = z2;
                                                            } else if ("text-decoration".equals(strA)) {
                                                                if ("underline".equals(string)) {
                                                                    bVar.f5796k = 1;
                                                                }
                                                            } else if ("font-family".equals(strA)) {
                                                                bVar.f5790e = p000a.a.S(string);
                                                            } else if ("font-weight".equals(strA)) {
                                                                if ("bold".equals(string)) {
                                                                    bVar.f5797l = 1;
                                                                }
                                                            } else if ("font-style".equals(strA)) {
                                                                if ("italic".equals(string)) {
                                                                    bVar.m = 1;
                                                                }
                                                            } else if ("font-size".equals(strA)) {
                                                                matcher = a.f5783d.matcher(p000a.a.S(string));
                                                                if (matcher.matches()) {
                                                                    strGroup = matcher.group(2);
                                                                    strGroup.getClass();
                                                                    switch (strGroup.hashCode()) {
                                                                        case 37:
                                                                            if (!strGroup.equals("%")) {
                                                                                b2 = 0;
                                                                            }
                                                                            switch (b2) {
                                                                                case 0:
                                                                                    i4 = 1;
                                                                                    bVar.f5798n = 3;
                                                                                    break;
                                                                                case 1:
                                                                                    i4 = 1;
                                                                                    bVar.f5798n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i4 = 1;
                                                                                    bVar.f5798n = 1;
                                                                                    break;
                                                                                default:
                                                                                    throw new IllegalStateException();
                                                                            }
                                                                            String strGroup3 = matcher.group(i4);
                                                                            strGroup3.getClass();
                                                                            bVar.f5799o = Float.parseFloat(strGroup3);
                                                                            break;
                                                                        case 3240:
                                                                            if (!strGroup.equals("em")) {
                                                                                b2 = 1;
                                                                            }
                                                                            switch (b2) {
                                                                                case 0:
                                                                                    i4 = 1;
                                                                                    bVar.f5798n = 3;
                                                                                    break;
                                                                                case 1:
                                                                                    i4 = 1;
                                                                                    bVar.f5798n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i4 = 1;
                                                                                    bVar.f5798n = 1;
                                                                                    break;
                                                                                default:
                                                                                    throw new IllegalStateException();
                                                                            }
                                                                            String strGroup4 = matcher.group(i4);
                                                                            strGroup4.getClass();
                                                                            bVar.f5799o = Float.parseFloat(strGroup4);
                                                                            break;
                                                                        case 3592:
                                                                            if (!strGroup.equals("px")) {
                                                                                b2 = 2;
                                                                            }
                                                                            switch (b2) {
                                                                                case 0:
                                                                                    i4 = 1;
                                                                                    bVar.f5798n = 3;
                                                                                    break;
                                                                                case 1:
                                                                                    i4 = 1;
                                                                                    bVar.f5798n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i4 = 1;
                                                                                    bVar.f5798n = 1;
                                                                                    break;
                                                                                default:
                                                                                    throw new IllegalStateException();
                                                                            }
                                                                            String strGroup5 = matcher.group(i4);
                                                                            strGroup5.getClass();
                                                                            bVar.f5799o = Float.parseFloat(strGroup5);
                                                                            break;
                                                                    }
                                                                    b2 = -1;
                                                                    switch (b2) {
                                                                        case 0:
                                                                            i4 = 1;
                                                                            bVar.f5798n = 3;
                                                                            break;
                                                                        case 1:
                                                                            i4 = 1;
                                                                            bVar.f5798n = 2;
                                                                            break;
                                                                        case 2:
                                                                            i4 = 1;
                                                                            bVar.f5798n = 1;
                                                                            break;
                                                                        default:
                                                                            throw new IllegalStateException();
                                                                    }
                                                                    String strGroup6 = matcher.group(i4);
                                                                    strGroup6.getClass();
                                                                    bVar.f5799o = Float.parseFloat(strGroup6);
                                                                } else {
                                                                    p044r.k.w("WebvttCssParser", "Invalid font-size: '" + string + "'.");
                                                                }
                                                            } else {
                                                                continue;
                                                            }
                                                        } else if ("}".equals(strB4)) {
                                                            oVar2.G(i19);
                                                            if ("color".equals(strA)) {
                                                                bVar.f5791f = p044r.b.a(string, true);
                                                                bVar.f5792g = true;
                                                            } else if ("background-color".equals(strA)) {
                                                                bVar.f5793h = p044r.b.a(string, true);
                                                                bVar.f5794i = true;
                                                            } else if ("ruby-position".equals(strA)) {
                                                                if ("over".equals(string)) {
                                                                    bVar.f5800p = 1;
                                                                } else if ("under".equals(string)) {
                                                                    bVar.f5800p = 2;
                                                                }
                                                            } else if ("text-combine-upright".equals(strA)) {
                                                                if ("all".equals(string) || string.startsWith("digits")) {
                                                                    z2 = true;
                                                                } else {
                                                                    z2 = false;
                                                                }
                                                                bVar.f5801q = z2;
                                                            } else if ("text-decoration".equals(strA)) {
                                                                if ("underline".equals(string)) {
                                                                    bVar.f5796k = 1;
                                                                }
                                                            } else if ("font-family".equals(strA)) {
                                                                bVar.f5790e = p000a.a.S(string);
                                                            } else if ("font-weight".equals(strA)) {
                                                                if ("bold".equals(string)) {
                                                                    bVar.f5797l = 1;
                                                                }
                                                            } else if ("font-style".equals(strA)) {
                                                                if ("italic".equals(string)) {
                                                                    bVar.m = 1;
                                                                }
                                                            } else if ("font-size".equals(strA)) {
                                                                matcher = a.f5783d.matcher(p000a.a.S(string));
                                                                if (matcher.matches()) {
                                                                    p044r.k.w("WebvttCssParser", "Invalid font-size: '" + string + "'.");
                                                                } else {
                                                                    strGroup = matcher.group(2);
                                                                    strGroup.getClass();
                                                                    switch (strGroup.hashCode()) {
                                                                        case 37:
                                                                            if (!strGroup.equals("%")) {
                                                                                b2 = 0;
                                                                            }
                                                                            switch (b2) {
                                                                                case 0:
                                                                                    i4 = 1;
                                                                                    bVar.f5798n = 3;
                                                                                    break;
                                                                                case 1:
                                                                                    i4 = 1;
                                                                                    bVar.f5798n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i4 = 1;
                                                                                    bVar.f5798n = 1;
                                                                                    break;
                                                                                default:
                                                                                    throw new IllegalStateException();
                                                                            }
                                                                            String strGroup7 = matcher.group(i4);
                                                                            strGroup7.getClass();
                                                                            bVar.f5799o = Float.parseFloat(strGroup7);
                                                                            break;
                                                                        case 3240:
                                                                            if (!strGroup.equals("em")) {
                                                                                b2 = 1;
                                                                            }
                                                                            switch (b2) {
                                                                                case 0:
                                                                                    i4 = 1;
                                                                                    bVar.f5798n = 3;
                                                                                    break;
                                                                                case 1:
                                                                                    i4 = 1;
                                                                                    bVar.f5798n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i4 = 1;
                                                                                    bVar.f5798n = 1;
                                                                                    break;
                                                                                default:
                                                                                    throw new IllegalStateException();
                                                                            }
                                                                            String strGroup8 = matcher.group(i4);
                                                                            strGroup8.getClass();
                                                                            bVar.f5799o = Float.parseFloat(strGroup8);
                                                                            break;
                                                                        case 3592:
                                                                            if (!strGroup.equals("px")) {
                                                                                b2 = 2;
                                                                            }
                                                                            switch (b2) {
                                                                                case 0:
                                                                                    i4 = 1;
                                                                                    bVar.f5798n = 3;
                                                                                    break;
                                                                                case 1:
                                                                                    i4 = 1;
                                                                                    bVar.f5798n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i4 = 1;
                                                                                    bVar.f5798n = 1;
                                                                                    break;
                                                                                default:
                                                                                    throw new IllegalStateException();
                                                                            }
                                                                            String strGroup9 = matcher.group(i4);
                                                                            strGroup9.getClass();
                                                                            bVar.f5799o = Float.parseFloat(strGroup9);
                                                                            break;
                                                                    }
                                                                    b2 = -1;
                                                                    switch (b2) {
                                                                        case 0:
                                                                            i4 = 1;
                                                                            bVar.f5798n = 3;
                                                                            break;
                                                                        case 1:
                                                                            i4 = 1;
                                                                            bVar.f5798n = 2;
                                                                            break;
                                                                        case 2:
                                                                            i4 = 1;
                                                                            bVar.f5798n = 1;
                                                                            break;
                                                                        default:
                                                                            throw new IllegalStateException();
                                                                    }
                                                                    String strGroup10 = matcher.group(i4);
                                                                    strGroup10.getClass();
                                                                    bVar.f5799o = Float.parseFloat(strGroup10);
                                                                }
                                                            } else {
                                                                continue;
                                                            }
                                                        } else {
                                                            continue;
                                                        }
                                                    }
                                                }
                                            }
                                            r7 = r14;
                                            z3 = false;
                                            i7 = 1;
                                        }
                                        if ("}".equals(strB2)) {
                                            arrayList3.add(bVar);
                                        }
                                        z3 = false;
                                        i5 = -1;
                                        str = null;
                                        i7 = 1;
                                    }
                                }
                                arrayList.addAll(arrayList3);
                            } else if (b3 == 3) {
                                Pattern pattern = p058y0.h.f5825a;
                                Charset charset = StandardCharsets.UTF_8;
                                String strI2 = oVar.i(charset);
                                if (strI2 == null) {
                                    cVarD = null;
                                } else {
                                    Pattern pattern2 = p058y0.h.f5825a;
                                    Matcher matcher3 = pattern2.matcher(strI2);
                                    if (matcher3.matches()) {
                                        cVarD = p058y0.h.d(null, matcher3, oVar, arrayList);
                                    } else {
                                        cVarD = null;
                                        String strI3 = oVar.i(charset);
                                        if (strI3 != null) {
                                            Matcher matcher4 = pattern2.matcher(strI3);
                                            if (matcher4.matches()) {
                                                cVarD = p058y0.h.d(strI2.trim(), matcher4, oVar, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (cVarD != null) {
                                    arrayList2.add(cVarD);
                                }
                            }
                            nVar = this;
                        }
                    }
                }
            }
        } catch (D e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    @Override // p031l1.d
    public void g(ByteBuffer byteBuffer, f fVar) {
        i iVar = (i) this.f3666k;
        p pVar = iVar.f3659c;
        try {
            ((o) this.f3665j).j(pVar.e(byteBuffer), new p028k1.k(1, this, fVar));
        } catch (RuntimeException e2) {
            Log.e("MethodChannel#".concat(iVar.f3658b), "Failed to handle method call", e2);
            fVar.a(pVar.b(e2.getMessage(), Log.getStackTraceString(e2)));
        }
    }

    @Override // p042q0.l
    public int h() {
        return 1;
    }

    @Override // T.InterfaceC0107j
    public void i() {
        o oVar = (o) this.f3666k;
        byte[] bArr = w.f4548f;
        oVar.getClass();
        oVar.E(bArr, bArr.length);
    }

    public void j() {
        this.f3665j = null;
        this.f3666k = null;
    }

    public void k(long j2, o oVar) {
        if (oVar.a() < 9) {
            return;
        }
        int iH = oVar.h();
        int iH2 = oVar.h();
        int iU = oVar.u();
        if (iH == 434 && iH2 == 1195456820 && iU == 3) {
            AbstractC0099b.g(j2, oVar, (I[]) this.f3666k);
        }
    }

    public void l(q qVar, E e2) {
        I[] iArr = (I[]) this.f3666k;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            e2.a();
            e2.b();
            I iE = qVar.E(e2.f5942d, 3);
            C0136n c0136n = (C0136n) ((List) this.f3665j).get(i2);
            String str = c0136n.f4139n;
            p044r.k.b("Invalid closed caption MIME type provided: " + str, "application/cea-608".equals(str) || "application/cea-708".equals(str));
            C0135m c0135m = new C0135m();
            e2.b();
            c0135m.f4089a = e2.f5943e;
            c0135m.m = p037o.C.m(str);
            c0135m.f4093e = c0136n.f4131e;
            c0135m.f4092d = c0136n.f4130d;
            c0135m.f4084G = c0136n.f4121H;
            c0135m.f4103p = c0136n.f4142q;
            z.p(c0135m, iE);
            iArr[i2] = iE;
        }
    }

    public synchronized Map m() {
        try {
            if (((Map) this.f3666k) == null) {
                this.f3666k = Collections.unmodifiableMap(new HashMap((HashMap) this.f3665j));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (Map) this.f3666k;
    }

    public n(List list) {
        this.f3665j = list;
        this.f3666k = new I[list.size()];
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n(Context context, int i2) {
        this(context, new e(1));
        switch (i2) {
            case 8:
                this.f3665j = context;
                break;
            default:
                break;
        }
    }

    public n(int i2) {
        switch (i2) {
            case 9:
                this.f3665j = new o();
                this.f3666k = new a();
                break;
            default:
                this.f3665j = new HashMap();
                break;
        }
    }

    public n(Context context, e eVar) {
        this.f3665j = context.getApplicationContext();
        this.f3666k = eVar;
    }

    @Override // p060z0.A
    public void b(t tVar, q qVar, E e2) {
    }
}
