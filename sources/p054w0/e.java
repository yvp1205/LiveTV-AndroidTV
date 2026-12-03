package p054w0;

import B.z;
import S0.M;
import S0.N;
import S0.f0;
import S0.h0;
import S0.l0;
import S0.r;
import android.text.Layout;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p000a.a;
import p042q0.d;
import p042q0.f;
import p042q0.l;
import p044r.b;
import p044r.c;
import p044r.k;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class e implements l {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Pattern f5398k = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Pattern f5399l = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    public static final Pattern m = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Pattern f5400n = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Pattern f5401o = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Pattern f5402p = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Pattern f5403q = Pattern.compile("^(\\d+) (\\d+)$");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final d f5404r = new d(30.0f, 1, 1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final XmlPullParserFactory f5405j;

    public e() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f5405j = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e2) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e2);
        }
    }

    public static g a(g gVar) {
        return gVar == null ? new g() : gVar;
    }

    public static boolean b(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals("information");
    }

    public static int c(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return 15;
        }
        Matcher matcher = f5403q.matcher(attributeValue);
        if (!matcher.matches()) {
            k.w("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
        boolean z2 = true;
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            int i2 = Integer.parseInt(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            int i3 = Integer.parseInt(strGroup2);
            if (i2 == 0 || i3 == 0) {
                z2 = false;
            }
            k.b("Invalid cell resolution " + i2 + " " + i3, z2);
            return i3;
        } catch (NumberFormatException unused) {
            k.w("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
    }

    public static void e(String str, g gVar) throws f {
        Matcher matcher;
        int i2 = w.f4543a;
        String[] strArrSplit = str.split("\\s+", -1);
        int length = strArrSplit.length;
        Pattern pattern = m;
        if (length == 1) {
            matcher = pattern.matcher(str);
        } else {
            if (strArrSplit.length != 2) {
                throw new f("Invalid number of entries for fontSize: " + strArrSplit.length + ".");
            }
            matcher = pattern.matcher(strArrSplit[1]);
            k.w("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new f("Invalid expression for fontSize: '" + str + "'.");
        }
        String strGroup = matcher.group(3);
        strGroup.getClass();
        switch (strGroup) {
            case "%":
                gVar.f5425j = 3;
                break;
            case "em":
                gVar.f5425j = 2;
                break;
            case "px":
                gVar.f5425j = 1;
                break;
            default:
                throw new f("Invalid unit for fontSize: '" + strGroup + "'.");
        }
        String strGroup2 = matcher.group(1);
        strGroup2.getClass();
        gVar.f5426k = Float.parseFloat(strGroup2);
    }

    public static d g(XmlPullParser xmlPullParser) {
        float f2;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i2 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            int i3 = w.f4543a;
            String[] strArrSplit = attributeValue2.split(" ", -1);
            k.b("frameRateMultiplier doesn't have 2 parts", strArrSplit.length == 2);
            f2 = Integer.parseInt(strArrSplit[0]) / Integer.parseInt(strArrSplit[1]);
        } else {
            f2 = 1.0f;
        }
        d dVar = f5404r;
        int i4 = dVar.f5396b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i4 = Integer.parseInt(attributeValue3);
        }
        int i5 = dVar.f5397c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i5 = Integer.parseInt(attributeValue4);
        }
        return new d(i2 * f2, i4, i5);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:105:0x00f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x012f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:45:0x011e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0124 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0126  */
    /* JADX WARN: Code duplicated, block: B:53:0x0159  */
    /* JADX WARN: Code duplicated, block: B:55:0x0168  */
    /* JADX WARN: Code duplicated, block: B:58:0x0171  */
    /* JADX WARN: Code duplicated, block: B:59:0x0176  */
    /* JADX WARN: Code duplicated, block: B:60:0x017f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0191  */
    /* JADX WARN: Code duplicated, block: B:65:0x019f  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:81:0x01cc A[PHI: r14
  0x01cc: PHI (r14v2 int) = (r14v1 int), (r14v0 int) binds: [B:82:0x01cf, B:78:0x01c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:82:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f4  */
    public static void i(XmlPullParser xmlPullParser, HashMap map, int i2, io.flutter.plugin.editing.l lVar, HashMap map2, HashMap map3) throws XmlPullParserException, IOException {
        String strM;
        float f2;
        float f3;
        String strM2;
        Matcher matcher;
        Matcher matcher2;
        float f4;
        float f5;
        String strM3;
        float f6;
        int i3;
        String strM4;
        int i4;
        f fVar;
        String strS;
        String strS2;
        String[] strArrSplit;
        do {
            xmlPullParser.next();
            if (k.q(xmlPullParser, "style")) {
                String strM5 = k.m(xmlPullParser, "style");
                g gVarK = k(xmlPullParser, new g());
                if (strM5 != null) {
                    String strTrim = strM5.trim();
                    if (strTrim.isEmpty()) {
                        strArrSplit = new String[0];
                    } else {
                        int i5 = w.f4543a;
                        strArrSplit = strTrim.split("\\s+", -1);
                    }
                    for (String str : strArrSplit) {
                        gVarK.a((g) map.get(str));
                    }
                }
                String str2 = gVarK.f5427l;
                if (str2 != null) {
                    map.put(str2, gVarK);
                }
            } else if (k.q(xmlPullParser, "region")) {
                String strM6 = k.m(xmlPullParser, "id");
                if (strM6 != null) {
                    String strM7 = k.m(xmlPullParser, "origin");
                    if (strM7 != null) {
                        Pattern pattern = f5401o;
                        Matcher matcher3 = pattern.matcher(strM7);
                        Pattern pattern2 = f5402p;
                        Matcher matcher4 = pattern2.matcher(strM7);
                        int i6 = 2;
                        if (matcher3.matches()) {
                            try {
                                String strGroup = matcher3.group(1);
                                strGroup.getClass();
                                f2 = Float.parseFloat(strGroup) / 100.0f;
                                String strGroup2 = matcher3.group(2);
                                strGroup2.getClass();
                                f3 = Float.parseFloat(strGroup2) / 100.0f;
                                strM2 = k.m(xmlPullParser, "extent");
                                if (strM2 != null) {
                                    matcher = pattern.matcher(strM2);
                                    matcher2 = pattern2.matcher(strM2);
                                    if (matcher.matches()) {
                                        try {
                                            String strGroup3 = matcher.group(1);
                                            strGroup3.getClass();
                                            f4 = Float.parseFloat(strGroup3) / 100.0f;
                                            String strGroup4 = matcher.group(2);
                                            strGroup4.getClass();
                                            f5 = Float.parseFloat(strGroup4) / 100.0f;
                                        } catch (NumberFormatException unused) {
                                            k.w("TtmlParser", "Ignoring region with malformed extent: ".concat(strM7));
                                            fVar = null;
                                        }
                                    } else if (matcher2.matches()) {
                                        k.w("TtmlParser", "Ignoring region with unsupported extent: ".concat(strM7));
                                    } else if (lVar == null) {
                                        k.w("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strM7));
                                    } else {
                                        try {
                                            String strGroup5 = matcher2.group(1);
                                            strGroup5.getClass();
                                            int i7 = Integer.parseInt(strGroup5);
                                            String strGroup6 = matcher2.group(2);
                                            strGroup6.getClass();
                                            int i8 = Integer.parseInt(strGroup6);
                                            f4 = i7 / lVar.f3110a;
                                            f5 = i8 / lVar.f3111b;
                                        } catch (NumberFormatException unused2) {
                                            k.w("TtmlParser", "Ignoring region with malformed extent: ".concat(strM7));
                                            fVar = null;
                                        }
                                    }
                                    float f7 = f4;
                                    strM3 = k.m(xmlPullParser, "displayAlign");
                                    if (strM3 != null) {
                                        strS2 = a.S(strM3);
                                        strS2.getClass();
                                        if (!strS2.equals("center")) {
                                            f6 = f3 + (f5 / 2.0f);
                                            i3 = 1;
                                        } else if (strS2.equals("after")) {
                                            f6 = f3 + f5;
                                            i3 = 2;
                                        } else {
                                            f6 = f3;
                                            i3 = 0;
                                        }
                                    } else {
                                        f6 = f3;
                                        i3 = 0;
                                    }
                                    float f8 = 1.0f / i2;
                                    strM4 = k.m(xmlPullParser, "writingMode");
                                    if (strM4 != null) {
                                        strS = a.S(strM4);
                                        strS.getClass();
                                        switch (strS) {
                                            case "tb":
                                            case "tblr":
                                                i4 = i6;
                                                break;
                                            case "tbrl":
                                                i4 = 1;
                                                break;
                                            default:
                                                i6 = Integer.MIN_VALUE;
                                                i4 = i6;
                                                break;
                                        }
                                    } else {
                                        i6 = Integer.MIN_VALUE;
                                        i4 = i6;
                                    }
                                    fVar = new f(strM6, f2, f6, 0, i3, f7, f5, 1, f8, i4);
                                } else {
                                    k.w("TtmlParser", "Ignoring region without an extent");
                                }
                            } catch (NumberFormatException unused3) {
                                k.w("TtmlParser", "Ignoring region with malformed origin: ".concat(strM7));
                            }
                        } else if (!matcher4.matches()) {
                            k.w("TtmlParser", "Ignoring region with unsupported origin: ".concat(strM7));
                        } else if (lVar == null) {
                            k.w("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strM7));
                        } else {
                            try {
                                String strGroup7 = matcher4.group(1);
                                strGroup7.getClass();
                                int i9 = Integer.parseInt(strGroup7);
                                String strGroup8 = matcher4.group(2);
                                strGroup8.getClass();
                                int i10 = Integer.parseInt(strGroup8);
                                float f9 = i9 / lVar.f3110a;
                                f3 = i10 / lVar.f3111b;
                                f2 = f9;
                                strM2 = k.m(xmlPullParser, "extent");
                                if (strM2 != null) {
                                    matcher = pattern.matcher(strM2);
                                    matcher2 = pattern2.matcher(strM2);
                                    if (matcher.matches()) {
                                        String strGroup9 = matcher.group(1);
                                        strGroup9.getClass();
                                        f4 = Float.parseFloat(strGroup9) / 100.0f;
                                        String strGroup10 = matcher.group(2);
                                        strGroup10.getClass();
                                        f5 = Float.parseFloat(strGroup10) / 100.0f;
                                    } else if (matcher2.matches()) {
                                        k.w("TtmlParser", "Ignoring region with unsupported extent: ".concat(strM7));
                                    } else if (lVar == null) {
                                        k.w("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strM7));
                                    } else {
                                        String strGroup11 = matcher2.group(1);
                                        strGroup11.getClass();
                                        int i11 = Integer.parseInt(strGroup11);
                                        String strGroup12 = matcher2.group(2);
                                        strGroup12.getClass();
                                        int i12 = Integer.parseInt(strGroup12);
                                        f4 = i11 / lVar.f3110a;
                                        f5 = i12 / lVar.f3111b;
                                    }
                                    float f10 = f4;
                                    strM3 = k.m(xmlPullParser, "displayAlign");
                                    if (strM3 != null) {
                                        strS2 = a.S(strM3);
                                        strS2.getClass();
                                        if (!strS2.equals("center")) {
                                            f6 = f3 + (f5 / 2.0f);
                                            i3 = 1;
                                        } else if (strS2.equals("after")) {
                                            f6 = f3;
                                            i3 = 0;
                                        } else {
                                            f6 = f3 + f5;
                                            i3 = 2;
                                        }
                                    } else {
                                        f6 = f3;
                                        i3 = 0;
                                    }
                                    float f11 = 1.0f / i2;
                                    strM4 = k.m(xmlPullParser, "writingMode");
                                    if (strM4 != null) {
                                        strS = a.S(strM4);
                                        strS.getClass();
                                        switch (strS) {
                                            case 3694:
                                                if (!strS.equals("tb")) {
                                                }
                                                break;
                                            case 3553396:
                                                if (!strS.equals("tblr")) {
                                                }
                                                break;
                                            case 3553576:
                                                if (!strS.equals("tbrl")) {
                                                }
                                                break;
                                            default:
                                                break;
                                        }
                                        /*  JADX ERROR: Method code generation error
                                            java.lang.NullPointerException: Switch insn not found in header
                                            	at java.base/java.util.Objects.requireNonNull(Unknown Source)
                                            	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                                            	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                                            	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:216)
                                            	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                                            	at java.base/java.util.ArrayList.forEach(Unknown Source)
                                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                                            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                                            */
                                        /*
                                            Method dump skipped, instruction units count: 626
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: p054w0.e.i(org.xmlpull.v1.XmlPullParser, java.util.HashMap, int, io.flutter.plugin.editing.l, java.util.HashMap, java.util.HashMap):void");
                                    }

                                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                                    /* JADX WARN: Code duplicated, block: B:6:0x003c  */
                                    public static c j(XmlPullParser xmlPullParser, c cVar, HashMap map, d dVar) throws f {
                                        long j2;
                                        String[] strArrSplit;
                                        int attributeCount = xmlPullParser.getAttributeCount();
                                        String[] strArr = null;
                                        g gVarK = k(xmlPullParser, null);
                                        String strSubstring = null;
                                        String str = "";
                                        long jL = -9223372036854775807L;
                                        long jL2 = -9223372036854775807L;
                                        long jL3 = -9223372036854775807L;
                                        for (int i2 = 0; i2 < attributeCount; i2++) {
                                            String attributeName = xmlPullParser.getAttributeName(i2);
                                            String attributeValue = xmlPullParser.getAttributeValue(i2);
                                            attributeName.getClass();
                                            switch (attributeName) {
                                                case "region":
                                                    if (map.containsKey(attributeValue)) {
                                                        str = attributeValue;
                                                        continue;
                                                    }
                                                    break;
                                                case "dur":
                                                    jL3 = l(attributeValue, dVar);
                                                    break;
                                                case "end":
                                                    jL2 = l(attributeValue, dVar);
                                                    break;
                                                case "begin":
                                                    jL = l(attributeValue, dVar);
                                                    break;
                                                case "style":
                                                    String strTrim = attributeValue.trim();
                                                    if (strTrim.isEmpty()) {
                                                        strArrSplit = new String[0];
                                                    } else {
                                                        int i3 = w.f4543a;
                                                        strArrSplit = strTrim.split("\\s+", -1);
                                                    }
                                                    if (strArrSplit.length > 0) {
                                                        strArr = strArrSplit;
                                                        break;
                                                    }
                                                    break;
                                                case "backgroundImage":
                                                    if (attributeValue.startsWith("#")) {
                                                        strSubstring = attributeValue.substring(1);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                        if (cVar != null) {
                                            long j3 = cVar.f5386d;
                                            if (j3 != -9223372036854775807L) {
                                                if (jL != -9223372036854775807L) {
                                                    jL += j3;
                                                }
                                                if (jL2 != -9223372036854775807L) {
                                                    jL2 += j3;
                                                }
                                            }
                                        }
                                        if (jL2 != -9223372036854775807L) {
                                            j2 = jL2;
                                        } else {
                                            if (jL3 != -9223372036854775807L) {
                                                jL2 = jL + jL3;
                                            } else if (cVar != null) {
                                                long j4 = cVar.f5387e;
                                                if (j4 != -9223372036854775807L) {
                                                    j2 = j4;
                                                }
                                            }
                                            j2 = jL2;
                                        }
                                        return new c(xmlPullParser.getName(), null, jL, j2, gVarK, strArr, str, strSubstring, cVar);
                                    }

                                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                                    /* JADX WARN: Code duplicated, block: B:112:0x0189  */
                                    /* JADX WARN: Code duplicated, block: B:139:0x01f9  */
                                    /* JADX WARN: Code duplicated, block: B:176:0x0298  */
                                    /* JADX WARN: Code duplicated, block: B:178:0x029d  */
                                    /* JADX WARN: Code duplicated, block: B:184:0x02ad  */
                                    /* JADX WARN: Code duplicated, block: B:186:0x02b5  */
                                    /* JADX WARN: Code duplicated, block: B:187:0x02b7  */
                                    /* JADX WARN: Code duplicated, block: B:189:0x02bd  */
                                    /* JADX WARN: Code duplicated, block: B:190:0x02bf  */
                                    /* JADX WARN: Code duplicated, block: B:192:0x02c2  */
                                    /* JADX WARN: Code duplicated, block: B:194:0x02c5  */
                                    /* JADX WARN: Code duplicated, block: B:195:0x02c7  */
                                    /* JADX WARN: Code duplicated, block: B:196:0x02c9  */
                                    /* JADX WARN: Code duplicated, block: B:6:0x001e  */
                                    /* JADX WARN: Code duplicated, block: B:72:0x0103  */
                                    public static g k(XmlPullParser xmlPullParser, g gVar) {
                                        byte b2;
                                        byte b3;
                                        String str;
                                        int iHashCode;
                                        byte b4;
                                        int i2;
                                        b bVar;
                                        int attributeCount = xmlPullParser.getAttributeCount();
                                        g gVarA = gVar;
                                        for (int i3 = 0; i3 < attributeCount; i3++) {
                                            String attributeValue = xmlPullParser.getAttributeValue(i3);
                                            String attributeName = xmlPullParser.getAttributeName(i3);
                                            attributeName.getClass();
                                            switch (attributeName) {
                                                case "fontStyle":
                                                    b2 = 0;
                                                    break;
                                                case "fontFamily":
                                                    b2 = 1;
                                                    break;
                                                case "textAlign":
                                                    b2 = 2;
                                                    break;
                                                case "textDecoration":
                                                    b2 = 3;
                                                    break;
                                                case "fontWeight":
                                                    b2 = 4;
                                                    break;
                                                case "id":
                                                    b2 = 5;
                                                    break;
                                                case "ruby":
                                                    b2 = 6;
                                                    break;
                                                case "color":
                                                    b2 = 7;
                                                    break;
                                                case "shear":
                                                    b2 = 8;
                                                    break;
                                                case "textCombine":
                                                    b2 = 9;
                                                    break;
                                                case "fontSize":
                                                    b2 = 10;
                                                    break;
                                                case "textEmphasis":
                                                    b2 = 11;
                                                    break;
                                                case "rubyPosition":
                                                    b2 = 12;
                                                    break;
                                                case "backgroundColor":
                                                    b2 = 13;
                                                    break;
                                                case "multiRowAlign":
                                                    b2 = 14;
                                                    break;
                                                default:
                                                    b2 = -1;
                                                    break;
                                            }
                                            Layout.Alignment alignment = null;
                                            switch (b2) {
                                                case 0:
                                                    gVarA = a(gVarA);
                                                    gVarA.f5424i = "italic".equalsIgnoreCase(attributeValue) ? 1 : 0;
                                                    break;
                                                case 1:
                                                    gVarA = a(gVarA);
                                                    gVarA.f5416a = attributeValue;
                                                    break;
                                                case 2:
                                                    gVarA = a(gVarA);
                                                    String strS = a.S(attributeValue);
                                                    strS.getClass();
                                                    switch (strS) {
                                                        case "center":
                                                            alignment = Layout.Alignment.ALIGN_CENTER;
                                                            break;
                                                        case "end":
                                                        case "right":
                                                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                                            break;
                                                        case "left":
                                                        case "start":
                                                            alignment = Layout.Alignment.ALIGN_NORMAL;
                                                            break;
                                                    }
                                                    gVarA.f5429o = alignment;
                                                    break;
                                                case 3:
                                                    String strS2 = a.S(attributeValue);
                                                    strS2.getClass();
                                                    switch (strS2) {
                                                        case "nounderline":
                                                            gVarA = a(gVarA);
                                                            gVarA.f5422g = 0;
                                                            break;
                                                        case "underline":
                                                            gVarA = a(gVarA);
                                                            gVarA.f5422g = 1;
                                                            break;
                                                        case "nolinethrough":
                                                            gVarA = a(gVarA);
                                                            gVarA.f5421f = 0;
                                                            break;
                                                        case "linethrough":
                                                            gVarA = a(gVarA);
                                                            gVarA.f5421f = 1;
                                                            break;
                                                    }
                                                    break;
                                                case 4:
                                                    gVarA = a(gVarA);
                                                    gVarA.f5423h = "bold".equalsIgnoreCase(attributeValue) ? 1 : 0;
                                                    break;
                                                case 5:
                                                    if ("style".equals(xmlPullParser.getName())) {
                                                        gVarA = a(gVarA);
                                                        gVarA.f5427l = attributeValue;
                                                    }
                                                    break;
                                                case 6:
                                                    String strS3 = a.S(attributeValue);
                                                    strS3.getClass();
                                                    switch (strS3) {
                                                        case "baseContainer":
                                                        case "base":
                                                            gVarA = a(gVarA);
                                                            gVarA.m = 2;
                                                            break;
                                                        case "container":
                                                            gVarA = a(gVarA);
                                                            gVarA.m = 1;
                                                            break;
                                                        case "delimiter":
                                                            gVarA = a(gVarA);
                                                            gVarA.m = 4;
                                                            break;
                                                        case "textContainer":
                                                        case "text":
                                                            gVarA = a(gVarA);
                                                            gVarA.m = 3;
                                                            break;
                                                    }
                                                    break;
                                                case 7:
                                                    gVarA = a(gVarA);
                                                    try {
                                                        gVarA.f5417b = b.a(attributeValue, false);
                                                        gVarA.f5418c = true;
                                                    } catch (IllegalArgumentException unused) {
                                                        z.o("Failed parsing color value: ", attributeValue, "TtmlParser");
                                                    }
                                                    break;
                                                case 8:
                                                    g gVarA2 = a(gVarA);
                                                    Matcher matcher = f5400n.matcher(attributeValue);
                                                    float fMin = Float.MAX_VALUE;
                                                    if (matcher.matches()) {
                                                        try {
                                                            String strGroup = matcher.group(1);
                                                            strGroup.getClass();
                                                            fMin = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(strGroup)));
                                                        } catch (NumberFormatException e2) {
                                                            k.x("TtmlParser", "Failed to parse shear: " + attributeValue, e2);
                                                        }
                                                    } else {
                                                        z.o("Invalid value for shear: ", attributeValue, "TtmlParser");
                                                    }
                                                    gVarA2.f5433s = fMin;
                                                    gVarA = gVarA2;
                                                    break;
                                                case 9:
                                                    String strS4 = a.S(attributeValue);
                                                    strS4.getClass();
                                                    if (strS4.equals("all")) {
                                                        gVarA = a(gVarA);
                                                        gVarA.f5431q = 1;
                                                    } else if (strS4.equals("none")) {
                                                        gVarA = a(gVarA);
                                                        gVarA.f5431q = 0;
                                                    }
                                                    break;
                                                case 10:
                                                    try {
                                                        gVarA = a(gVarA);
                                                        e(attributeValue, gVarA);
                                                    } catch (f unused2) {
                                                        z.o("Failed parsing fontSize value: ", attributeValue, "TtmlParser");
                                                    }
                                                    break;
                                                case 11:
                                                    gVarA = a(gVarA);
                                                    Pattern pattern = b.f5375d;
                                                    if (attributeValue == null) {
                                                        bVar = null;
                                                    } else {
                                                        String strS5 = a.S(attributeValue.trim());
                                                        if (strS5.isEmpty()) {
                                                            bVar = null;
                                                        } else {
                                                            String[] strArrSplit = TextUtils.split(strS5, b.f5375d);
                                                            int length = strArrSplit.length;
                                                            M mI = length != 0 ? length != 1 ? M.i(strArrSplit.length, (Object[]) strArrSplit.clone()) : new l0(strArrSplit[0]) : f0.f2207s;
                                                            String str2 = (String) r.i(r.l(b.f5379h, mI), "outside");
                                                            int iHashCode2 = str2.hashCode();
                                                            if (iHashCode2 != -1392885889) {
                                                                if (iHashCode2 != -1106037339) {
                                                                    if (iHashCode2 == 92734940 && str2.equals("after")) {
                                                                        b3 = 0;
                                                                    } else {
                                                                        b3 = -1;
                                                                    }
                                                                } else if (str2.equals("outside")) {
                                                                    b3 = 1;
                                                                } else {
                                                                    b3 = -1;
                                                                }
                                                            } else if (str2.equals("before")) {
                                                                b3 = 2;
                                                            } else {
                                                                b3 = -1;
                                                            }
                                                            int i4 = b3 != 0 ? b3 != 1 ? 1 : -2 : 2;
                                                            h0 h0VarL = r.l(b.f5376e, mI);
                                                            if (h0VarL.isEmpty()) {
                                                                h0 h0VarL2 = r.l(b.f5378g, mI);
                                                                h0 h0VarL3 = r.l(b.f5377f, mI);
                                                                if (h0VarL2.isEmpty() && h0VarL3.isEmpty()) {
                                                                    bVar = new b(-1, 0, i4);
                                                                } else {
                                                                    String str3 = (String) r.i(h0VarL2, "filled");
                                                                    int iHashCode3 = str3.hashCode();
                                                                    if (iHashCode3 != -1274499742) {
                                                                        int i5 = (iHashCode3 == 3417674 && str3.equals("open")) ? 2 : 1;
                                                                        str = (String) r.i(h0VarL3, "circle");
                                                                        iHashCode = str.hashCode();
                                                                        if (iHashCode != -1360216880) {
                                                                            if (iHashCode != -905816648) {
                                                                                if (iHashCode != 99657 && str.equals("dot")) {
                                                                                    b4 = 0;
                                                                                } else {
                                                                                    b4 = -1;
                                                                                }
                                                                            } else if (str.equals("sesame")) {
                                                                                b4 = 1;
                                                                            } else {
                                                                                b4 = -1;
                                                                            }
                                                                        } else if (str.equals("circle")) {
                                                                            b4 = 2;
                                                                        } else {
                                                                            b4 = -1;
                                                                        }
                                                                        if (b4 != 0) {
                                                                            i2 = 2;
                                                                        } else if (b4 != 1) {
                                                                            i2 = 1;
                                                                        } else {
                                                                            i2 = 3;
                                                                        }
                                                                        bVar = new b(i2, i5, i4);
                                                                    } else {
                                                                        str3.equals("filled");
                                                                    }
                                                                    str = (String) r.i(h0VarL3, "circle");
                                                                    iHashCode = str.hashCode();
                                                                    if (iHashCode != -1360216880) {
                                                                        if (iHashCode != -905816648) {
                                                                            if (iHashCode != 99657) {
                                                                                b4 = -1;
                                                                            } else {
                                                                                b4 = 0;
                                                                            }
                                                                        } else if (str.equals("sesame")) {
                                                                            b4 = 1;
                                                                        } else {
                                                                            b4 = -1;
                                                                        }
                                                                    } else if (str.equals("circle")) {
                                                                        b4 = 2;
                                                                    } else {
                                                                        b4 = -1;
                                                                    }
                                                                    if (b4 != 0) {
                                                                        i2 = 2;
                                                                    } else if (b4 != 1) {
                                                                        i2 = 1;
                                                                    } else {
                                                                        i2 = 3;
                                                                    }
                                                                    bVar = new b(i2, i5, i4);
                                                                }
                                                            } else {
                                                                String str4 = (String) new N(h0VarL).next();
                                                                int iHashCode4 = str4.hashCode();
                                                                if (iHashCode4 != 3005871) {
                                                                    int i6 = (iHashCode4 == 3387192 && str4.equals("none")) ? 0 : -1;
                                                                    bVar = new b(i6, 0, i4);
                                                                } else {
                                                                    str4.equals("auto");
                                                                }
                                                                bVar = new b(i6, 0, i4);
                                                            }
                                                        }
                                                    }
                                                    gVarA.f5432r = bVar;
                                                    break;
                                                case 12:
                                                    String strS6 = a.S(attributeValue);
                                                    strS6.getClass();
                                                    if (strS6.equals("before")) {
                                                        gVarA = a(gVarA);
                                                        gVarA.f5428n = 1;
                                                    } else if (strS6.equals("after")) {
                                                        gVarA = a(gVarA);
                                                        gVarA.f5428n = 2;
                                                    }
                                                    break;
                                                case 13:
                                                    gVarA = a(gVarA);
                                                    try {
                                                        gVarA.f5419d = b.a(attributeValue, false);
                                                        gVarA.f5420e = true;
                                                    } catch (IllegalArgumentException unused3) {
                                                        z.o("Failed parsing background value: ", attributeValue, "TtmlParser");
                                                    }
                                                    break;
                                                case 14:
                                                    gVarA = a(gVarA);
                                                    String strS7 = a.S(attributeValue);
                                                    strS7.getClass();
                                                    switch (strS7) {
                                                        case "center":
                                                            alignment = Layout.Alignment.ALIGN_CENTER;
                                                            break;
                                                        case "end":
                                                        case "right":
                                                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                                            break;
                                                        case "left":
                                                        case "start":
                                                            alignment = Layout.Alignment.ALIGN_NORMAL;
                                                            break;
                                                    }
                                                    gVarA.f5430p = alignment;
                                                    break;
                                            }
                                        }
                                        return gVarA;
                                    }

                                    public static long l(String str, d dVar) throws f {
                                        double d2;
                                        double d3;
                                        Matcher matcher = f5398k.matcher(str);
                                        if (matcher.matches()) {
                                            String strGroup = matcher.group(1);
                                            strGroup.getClass();
                                            double d4 = Long.parseLong(strGroup) * 3600;
                                            String strGroup2 = matcher.group(2);
                                            strGroup2.getClass();
                                            double d5 = d4 + (Long.parseLong(strGroup2) * 60);
                                            String strGroup3 = matcher.group(3);
                                            strGroup3.getClass();
                                            double d6 = d5 + Long.parseLong(strGroup3);
                                            String strGroup4 = matcher.group(4);
                                            double d7 = d6 + (strGroup4 != null ? Double.parseDouble(strGroup4) : 0.0d);
                                            String strGroup5 = matcher.group(5);
                                            double d8 = d7 + (strGroup5 != null ? Long.parseLong(strGroup5) / dVar.f5395a : 0.0d);
                                            String strGroup6 = matcher.group(6);
                                            return (long) ((d8 + (strGroup6 != null ? (Long.parseLong(strGroup6) / ((double) dVar.f5396b)) / ((double) dVar.f5395a) : 0.0d)) * 1000000.0d);
                                        }
                                        Matcher matcher2 = f5399l.matcher(str);
                                        if (!matcher2.matches()) {
                                            throw new f(z.i("Malformed time expression: ", str));
                                        }
                                        String strGroup7 = matcher2.group(1);
                                        strGroup7.getClass();
                                        double d9 = Double.parseDouble(strGroup7);
                                        String strGroup8 = matcher2.group(2);
                                        strGroup8.getClass();
                                        switch (strGroup8) {
                                            case "f":
                                                d2 = dVar.f5395a;
                                                d9 /= d2;
                                                return (long) (d9 * 1000000.0d);
                                            case "h":
                                                d3 = 3600.0d;
                                                break;
                                            case "m":
                                                d3 = 60.0d;
                                                break;
                                            case "t":
                                                d2 = dVar.f5397c;
                                                d9 /= d2;
                                                return (long) (d9 * 1000000.0d);
                                            case "ms":
                                                d2 = 1000.0d;
                                                d9 /= d2;
                                                return (long) (d9 * 1000000.0d);
                                            default:
                                                return (long) (d9 * 1000000.0d);
                                        }
                                        d9 *= d3;
                                        return (long) (d9 * 1000000.0d);
                                    }

                                    public static io.flutter.plugin.editing.l m(XmlPullParser xmlPullParser) {
                                        String strM = k.m(xmlPullParser, "extent");
                                        if (strM == null) {
                                            return null;
                                        }
                                        Matcher matcher = f5402p.matcher(strM);
                                        if (!matcher.matches()) {
                                            k.w("TtmlParser", "Ignoring non-pixel tts extent: ".concat(strM));
                                            return null;
                                        }
                                        try {
                                            String strGroup = matcher.group(1);
                                            strGroup.getClass();
                                            int i2 = Integer.parseInt(strGroup);
                                            String strGroup2 = matcher.group(2);
                                            strGroup2.getClass();
                                            return new io.flutter.plugin.editing.l(i2, Integer.parseInt(strGroup2));
                                        } catch (NumberFormatException unused) {
                                            k.w("TtmlParser", "Ignoring malformed tts extent: ".concat(strM));
                                            return null;
                                        }
                                    }

                                    @Override // p042q0.l
                                    public final d d(byte[] bArr, int i2, int i3) {
                                        try {
                                            XmlPullParser xmlPullParserNewPullParser = this.f5405j.newPullParser();
                                            HashMap map = new HashMap();
                                            HashMap map2 = new HashMap();
                                            HashMap map3 = new HashMap();
                                            map2.put("", new f("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
                                            io.flutter.plugin.editing.l lVarM = null;
                                            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i2, i3), null);
                                            ArrayDeque arrayDeque = new ArrayDeque();
                                            d dVarG = f5404r;
                                            int i4 = 0;
                                            int iC = 15;
                                            p043q1.r rVar = null;
                                            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                                                c cVar = (c) arrayDeque.peek();
                                                if (i4 == 0) {
                                                    String name = xmlPullParserNewPullParser.getName();
                                                    if (eventType == 2) {
                                                        if ("tt".equals(name)) {
                                                            dVarG = g(xmlPullParserNewPullParser);
                                                            iC = c(xmlPullParserNewPullParser);
                                                            lVarM = m(xmlPullParserNewPullParser);
                                                        }
                                                        d dVar = dVarG;
                                                        io.flutter.plugin.editing.l lVar = lVarM;
                                                        int i5 = iC;
                                                        if (b(name)) {
                                                            if ("head".equals(name)) {
                                                                i(xmlPullParserNewPullParser, map, i5, lVar, map2, map3);
                                                            } else {
                                                                try {
                                                                    c cVarJ = j(xmlPullParserNewPullParser, cVar, map2, dVar);
                                                                    arrayDeque.push(cVarJ);
                                                                    if (cVar != null) {
                                                                        if (cVar.m == null) {
                                                                            cVar.m = new ArrayList();
                                                                        }
                                                                        cVar.m.add(cVarJ);
                                                                    }
                                                                } catch (f e2) {
                                                                    k.x("TtmlParser", "Suppressing parser error", e2);
                                                                    i4++;
                                                                }
                                                            }
                                                            iC = i5;
                                                            lVarM = lVar;
                                                            dVarG = dVar;
                                                        } else {
                                                            k.o("TtmlParser", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                                                        }
                                                        i4++;
                                                        iC = i5;
                                                        lVarM = lVar;
                                                        dVarG = dVar;
                                                    } else if (eventType == 4) {
                                                        cVar.getClass();
                                                        c cVarA = c.a(xmlPullParserNewPullParser.getText());
                                                        if (cVar.m == null) {
                                                            cVar.m = new ArrayList();
                                                        }
                                                        cVar.m.add(cVarA);
                                                    } else if (eventType == 3) {
                                                        if (xmlPullParserNewPullParser.getName().equals("tt")) {
                                                            c cVar2 = (c) arrayDeque.peek();
                                                            cVar2.getClass();
                                                            rVar = new p043q1.r(cVar2, map, map2, map3);
                                                        }
                                                        arrayDeque.pop();
                                                    }
                                                } else if (eventType == 2) {
                                                    i4++;
                                                } else if (eventType == 3) {
                                                    i4--;
                                                }
                                                xmlPullParserNewPullParser.next();
                                            }
                                            rVar.getClass();
                                            return rVar;
                                        } catch (IOException e3) {
                                            throw new IllegalStateException("Unexpected error when reading input.", e3);
                                        } catch (XmlPullParserException e4) {
                                            throw new IllegalStateException("Unable to decode source", e4);
                                        }
                                    }

                                    @Override // p042q0.l
                                    public final void f(byte[] bArr, int i2, int i3, p042q0.k kVar, c cVar) {
                                        p012e1.d.L(d(bArr, i2, i3), kVar, cVar);
                                    }

                                    @Override // p042q0.l
                                    public final int h() {
                                        return 1;
                                    }
                                }
