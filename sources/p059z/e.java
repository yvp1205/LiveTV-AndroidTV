package p059z;

import C.p;
import H.D;
import P.r;
import S0.G;
import S0.I;
import S0.Z;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.util.Xml;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;
import p000a.a;
import p012e1.b;
import p035n0.q;
import p037o.AbstractC0127e;
import p037o.C;
import p037o.C0132j;
import p037o.C0133k;
import p037o.C0135m;
import p037o.C0136n;
import p037o.C0137o;
import p044r.k;
import p044r.w;
import p048t.j;

/* JADX INFO: loaded from: classes.dex */
public final class e extends DefaultHandler implements r {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Pattern f5864k = Pattern.compile("(\\d+)(?:/(\\d+))?");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Pattern f5865l = Pattern.compile("CC([1-4])=.*");
    public static final Pattern m = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f5866n = {-1, 1, 2, 3, 4, 5, 6, 8, 2, 3, 4, 7, 8, 24, 8, 12, 10, 12, 14, 12, 14};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final XmlPullParserFactory f5867j;

    public e() {
        try {
            this.f5867j = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e2) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e2);
        }
    }

    public static long a(ArrayList arrayList, long j2, long j3, int i2, long j4) {
        int i3;
        if (i2 >= 0) {
            i3 = i2 + 1;
        } else {
            int i4 = w.f4543a;
            i3 = (int) ((((j4 - j2) + j3) - 1) / j3);
        }
        for (int i5 = 0; i5 < i3; i5++) {
            arrayList.add(new q(j2, j3));
            j2 += j3;
        }
        return j2;
    }

    public static void b(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (xmlPullParser.getEventType() == 2) {
            int i2 = 1;
            while (i2 != 0) {
                xmlPullParser.next();
                if (xmlPullParser.getEventType() == 2) {
                    i2++;
                } else if (xmlPullParser.getEventType() == 3) {
                    i2--;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0087 A[PHI: r0
  0x0087: PHI (r0v19 int) = (r0v5 int), (r0v22 int) binds: [B:96:0x0118, B:43:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a7  */
    public static int c(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int iBitCount;
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue == null) {
            attributeValue = null;
        }
        attributeValue.getClass();
        int i2 = 6;
        byte b2 = 4;
        int i3 = -1;
        switch (attributeValue) {
            case "urn:dts:dash:audio_channel_configuration:2012":
            case "tag:dts.com,2014:dash:audio_channel_configuration:2012":
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "value");
                iBitCount = attributeValue2 == null ? -1 : Integer.parseInt(attributeValue2);
                if (iBitCount > 0 && iBitCount < 33) {
                    i3 = iBitCount;
                    break;
                }
                break;
            case "urn:mpeg:dash:23003:3:audio_channel_configuration:2011":
                String attributeValue3 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue3 != null) {
                    i3 = Integer.parseInt(attributeValue3);
                    break;
                }
                break;
            case "tag:dolby.com,2014:dash:audio_channel_configuration:2011":
            case "urn:dolby:dash:audio_channel_configuration:2011":
                String attributeValue4 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue4 != null) {
                    String strS = a.S(attributeValue4);
                    strS.getClass();
                    switch (strS.hashCode()) {
                        case 1596796:
                            b2 = !strS.equals("4000") ? (byte) -1 : (byte) 0;
                            break;
                        case 2937391:
                            b2 = !strS.equals("a000") ? (byte) -1 : (byte) 1;
                            break;
                        case 3094034:
                            b2 = !strS.equals("f800") ? (byte) -1 : (byte) 2;
                            break;
                        case 3094035:
                            b2 = !strS.equals("f801") ? (byte) -1 : (byte) 3;
                            break;
                        case 3133436:
                            if (!strS.equals("fa01")) {
                                b2 = -1;
                            }
                            break;
                        default:
                            b2 = -1;
                            break;
                    }
                    switch (b2) {
                        case 0:
                            i2 = 1;
                            break;
                        case 1:
                            i2 = 2;
                            break;
                        case 2:
                            i2 = 5;
                            break;
                        case 3:
                            break;
                        case 4:
                            i2 = 8;
                            break;
                        default:
                            i2 = -1;
                            break;
                    }
                } else {
                    i2 = -1;
                }
                i3 = i2;
                break;
            case "urn:mpeg:mpegB:cicp:ChannelConfiguration":
                String attributeValue5 = xmlPullParser.getAttributeValue(null, "value");
                int i4 = attributeValue5 == null ? -1 : Integer.parseInt(attributeValue5);
                if (i4 >= 0) {
                    int[] iArr = f5866n;
                    if (i4 < iArr.length) {
                        i3 = iArr[i4];
                    }
                    break;
                }
                break;
            case "tag:dts.com,2018:uhd:audio_channel_configuration":
                String attributeValue6 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue6 != null && (iBitCount = Integer.bitCount(Integer.parseInt(attributeValue6, 16))) != 0) {
                    i3 = iBitCount;
                    break;
                }
                break;
        }
        do {
            xmlPullParser.next();
        } while (!k.p(xmlPullParser, "AudioChannelConfiguration"));
        return i3;
    }

    public static long d(XmlPullParser xmlPullParser, long j2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "availabilityTimeOffset");
        if (attributeValue == null) {
            return j2;
        }
        if ("INF".equals(attributeValue)) {
            return Long.MAX_VALUE;
        }
        return (long) (Float.parseFloat(attributeValue) * 1000000.0f);
    }

    public static ArrayList e(XmlPullParser xmlPullParser, ArrayList arrayList, boolean z2) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, "dvb:priority");
        int i2 = attributeValue != null ? Integer.parseInt(attributeValue) : z2 ? 1 : Integer.MIN_VALUE;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "dvb:weight");
        int i3 = attributeValue2 != null ? Integer.parseInt(attributeValue2) : 1;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "serviceLocation");
        String text = "";
        do {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 4) {
                text = xmlPullParser.getText();
            } else {
                b(xmlPullParser);
            }
        } while (!k.p(xmlPullParser, "BaseURL"));
        if (text != null && k.n(text)[0] != -1) {
            if (attributeValue3 == null) {
                attributeValue3 = text;
            }
            return S0.r.n(new b(i2, i3, text, attributeValue3));
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            b bVar = (b) arrayList.get(i4);
            String strT = k.t(bVar.f5842a, text);
            String str = attributeValue3 == null ? strT : attributeValue3;
            if (z2) {
                i2 = bVar.f5844c;
                i3 = bVar.f5845d;
                str = bVar.f5843b;
            }
            arrayList2.add(new b(i2, i3, strT, str));
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:81:0x013d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x013f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0162  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v4, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static Pair f(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String attributeValue;
        UUID uuid;
        UUID uuid2;
        ?? text;
        ?? A2;
        UUID uuid3;
        String attributeValue2;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue3 != null) {
            String strS = a.S(attributeValue3);
            strS.getClass();
            switch (strS) {
                case "urn:uuid:e2719d58-a985-b3c9-781a-b030af78d30e":
                    uuid = AbstractC0127e.f4058c;
                    attributeValue = null;
                    uuid2 = null;
                    text = uuid2;
                    A2 = uuid2;
                    break;
                case "urn:uuid:9a04f079-9840-4286-ab92-e65be0885f95":
                    uuid = AbstractC0127e.f4060e;
                    attributeValue = null;
                    uuid2 = null;
                    text = uuid2;
                    A2 = uuid2;
                    break;
                case "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed":
                    uuid = AbstractC0127e.f4059d;
                    attributeValue = null;
                    uuid2 = null;
                    text = uuid2;
                    A2 = uuid2;
                    break;
                case "urn:mpeg:dash:mp4protection:2011":
                    attributeValue = xmlPullParser.getAttributeValue(null, "value");
                    int attributeCount = xmlPullParser.getAttributeCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= attributeCount) {
                            attributeValue2 = null;
                        } else {
                            String attributeName = xmlPullParser.getAttributeName(i2);
                            int iIndexOf = attributeName.indexOf(58);
                            if (iIndexOf != -1) {
                                attributeName = attributeName.substring(iIndexOf + 1);
                            }
                            if (attributeName.equals("default_KID")) {
                                attributeValue2 = xmlPullParser.getAttributeValue(i2);
                            } else {
                                i2++;
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(attributeValue2) && !"00000000-0000-0000-0000-000000000000".equals(attributeValue2)) {
                        String[] strArrSplit = attributeValue2.split("\\s+");
                        UUID[] uuidArr = new UUID[strArrSplit.length];
                        for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                            uuidArr[i3] = UUID.fromString(strArrSplit[i3]);
                        }
                        uuid = AbstractC0127e.f4057b;
                        text = 0;
                        A2 = q.a(uuid, uuidArr, null);
                        break;
                    } else {
                        k.w("MpdParser", "Ignoring <ContentProtection> with schemeIdUri=\"urn:mpeg:dash:mp4protection:2011\" (ClearKey) due to missing required default_KID attribute.");
                        uuid = null;
                        uuid2 = uuid;
                        text = uuid2;
                        A2 = uuid2;
                        break;
                    }
                    break;
                default:
                    attributeValue = null;
                    uuid = null;
                    uuid2 = uuid;
                    text = uuid2;
                    A2 = uuid2;
                    break;
            }
        } else {
            attributeValue = null;
            uuid = null;
            uuid2 = uuid;
            text = uuid2;
            A2 = uuid2;
        }
        do {
            xmlPullParser.next();
            if ((k.q(xmlPullParser, "clearkey:Laurl") || k.q(xmlPullParser, "dashif:Laurl")) && xmlPullParser.next() == 4) {
                A2 = A2;
                text = xmlPullParser.getText();
            } else if (k.q(xmlPullParser, "ms:laurl")) {
                A2 = A2;
                text = xmlPullParser.getAttributeValue(null, "licenseUrl");
            } else if (A2 == 0 && xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                int iIndexOf2 = name.indexOf(58);
                if (iIndexOf2 != -1) {
                    name = name.substring(iIndexOf2 + 1);
                }
                if (name.equals("pssh") && xmlPullParser.next() == 4) {
                    byte[] bArrDecode = Base64.decode(xmlPullParser.getText(), 0);
                    b bVarI = q.i(bArrDecode);
                    UUID uuid4 = bVarI == null ? null : (UUID) bVarI.f2888k;
                    if (uuid4 == null) {
                        k.w("MpdParser", "Skipping malformed cenc:pssh data");
                        uuid = uuid4;
                        A2 = 0;
                        text = text;
                    } else {
                        UUID uuid5 = uuid4;
                        A2 = bArrDecode;
                        uuid = uuid5;
                        text = text;
                    }
                } else if (A2 == 0) {
                    uuid3 = AbstractC0127e.f4060e;
                    if (!uuid3.equals(uuid)) {
                        b(xmlPullParser);
                        A2 = A2;
                        text = text;
                    } else {
                        b(xmlPullParser);
                        A2 = A2;
                        text = text;
                    }
                } else {
                    b(xmlPullParser);
                    A2 = A2;
                    text = text;
                }
            } else if (A2 == 0) {
                uuid3 = AbstractC0127e.f4060e;
                if (!uuid3.equals(uuid) && k.q(xmlPullParser, "mspr:pro") && xmlPullParser.next() == 4) {
                    A2 = q.a(uuid3, null, Base64.decode(xmlPullParser.getText(), 0));
                    text = text;
                } else {
                    b(xmlPullParser);
                    A2 = A2;
                    text = text;
                }
            } else {
                b(xmlPullParser);
                A2 = A2;
                text = text;
            }
        } while (!k.p(xmlPullParser, "ContentProtection"));
        return Pair.create(attributeValue, uuid != null ? new C0132j(uuid, text, "video/mp4", A2) : null);
    }

    public static int g(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "contentType");
        if (TextUtils.isEmpty(attributeValue)) {
            return -1;
        }
        if ("audio".equals(attributeValue)) {
            return 1;
        }
        if ("video".equals(attributeValue)) {
            return 2;
        }
        if ("text".equals(attributeValue)) {
            return 3;
        }
        return "image".equals(attributeValue) ? 4 : -1;
    }

    public static f h(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue == null) {
            attributeValue = "";
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue2 == null) {
            attributeValue2 = null;
        }
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "id");
        String str2 = attributeValue3 != null ? attributeValue3 : null;
        do {
            xmlPullParser.next();
        } while (!k.p(xmlPullParser, str));
        return new f(attributeValue, attributeValue2, str2);
    }

    public static long i(XmlPullParser xmlPullParser, String str, long j2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return j2;
        }
        Matcher matcher = w.f4551i.matcher(attributeValue);
        if (!matcher.matches()) {
            return (long) (Double.parseDouble(attributeValue) * 3600.0d * 1000.0d);
        }
        boolean zIsEmpty = TextUtils.isEmpty(matcher.group(1));
        String strGroup = matcher.group(3);
        double d2 = strGroup != null ? Double.parseDouble(strGroup) * 3.1556908E7d : 0.0d;
        String strGroup2 = matcher.group(5);
        double d3 = d2 + (strGroup2 != null ? Double.parseDouble(strGroup2) * 2629739.0d : 0.0d);
        String strGroup3 = matcher.group(7);
        double d4 = d3 + (strGroup3 != null ? Double.parseDouble(strGroup3) * 86400.0d : 0.0d);
        String strGroup4 = matcher.group(10);
        double d5 = d4 + (strGroup4 != null ? Double.parseDouble(strGroup4) * 3600.0d : 0.0d);
        String strGroup5 = matcher.group(12);
        double d6 = d5 + (strGroup5 != null ? Double.parseDouble(strGroup5) * 60.0d : 0.0d);
        String strGroup6 = matcher.group(14);
        long j3 = (long) ((d6 + (strGroup6 != null ? Double.parseDouble(strGroup6) : 0.0d)) * 1000.0d);
        return !zIsEmpty ? -j3 : j3;
    }

    public static float j(XmlPullParser xmlPullParser, float f2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue != null) {
            Matcher matcher = f5864k.matcher(attributeValue);
            if (matcher.matches()) {
                int i2 = Integer.parseInt(matcher.group(1));
                String strGroup = matcher.group(2);
                return !TextUtils.isEmpty(strGroup) ? i2 / Integer.parseInt(strGroup) : i2;
            }
        }
        return f2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:290:0x08a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:291:0x08a7  */
    /* JADX WARN: Code duplicated, block: B:292:0x08a9  */
    /* JADX WARN: Code duplicated, block: B:294:0x08b2  */
    /* JADX WARN: Code duplicated, block: B:301:0x08c8  */
    /* JADX WARN: Code duplicated, block: B:303:0x08ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:305:0x08d1  */
    /* JADX WARN: Code duplicated, block: B:307:0x08da  */
    /* JADX WARN: Code duplicated, block: B:313:0x08ec  */
    /* JADX WARN: Code duplicated, block: B:318:0x08f9  */
    /* JADX WARN: Code duplicated, block: B:321:0x0907  */
    /* JADX WARN: Code duplicated, block: B:323:0x0913  */
    /* JADX WARN: Code duplicated, block: B:324:0x0916  */
    /* JADX WARN: Code duplicated, block: B:327:0x091f  */
    /* JADX WARN: Code duplicated, block: B:330:0x092b  */
    /* JADX WARN: Code duplicated, block: B:345:0x0969  */
    /* JADX WARN: Code duplicated, block: B:349:0x0977  */
    /* JADX WARN: Code duplicated, block: B:351:0x0989  */
    /* JADX WARN: Code duplicated, block: B:353:0x098d  */
    /* JADX WARN: Code duplicated, block: B:354:0x0990  */
    /* JADX WARN: Code duplicated, block: B:365:0x09b5  */
    /* JADX WARN: Code duplicated, block: B:367:0x09c5  */
    /* JADX WARN: Code duplicated, block: B:372:0x09d9  */
    /* JADX WARN: Code duplicated, block: B:374:0x09f1  */
    /* JADX WARN: Code duplicated, block: B:376:0x09fb  */
    /* JADX WARN: Code duplicated, block: B:378:0x0a05 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:379:0x0a07  */
    /* JADX WARN: Code duplicated, block: B:380:0x0a0a  */
    /* JADX WARN: Code duplicated, block: B:382:0x0a11  */
    /* JADX WARN: Code duplicated, block: B:383:0x0a13  */
    /* JADX WARN: Code duplicated, block: B:386:0x0a1c  */
    /* JADX WARN: Code duplicated, block: B:387:0x0a1e  */
    /* JADX WARN: Code duplicated, block: B:390:0x0a27  */
    /* JADX WARN: Code duplicated, block: B:391:0x0a29  */
    /* JADX WARN: Code duplicated, block: B:394:0x0a32  */
    /* JADX WARN: Code duplicated, block: B:395:0x0a34  */
    /* JADX WARN: Code duplicated, block: B:398:0x0a3d  */
    /* JADX WARN: Code duplicated, block: B:399:0x0a3f  */
    /* JADX WARN: Code duplicated, block: B:402:0x0a48  */
    /* JADX WARN: Code duplicated, block: B:405:0x0a4e  */
    /* JADX WARN: Code duplicated, block: B:406:0x0a50  */
    /* JADX WARN: Code duplicated, block: B:407:0x0a53  */
    /* JADX WARN: Code duplicated, block: B:408:0x0a55  */
    /* JADX WARN: Code duplicated, block: B:409:0x0a58  */
    /* JADX WARN: Code duplicated, block: B:414:0x0a7b  */
    /* JADX WARN: Code duplicated, block: B:416:0x0a8b  */
    /* JADX WARN: Code duplicated, block: B:418:0x0a95  */
    /* JADX WARN: Code duplicated, block: B:429:0x0aeb  */
    /* JADX WARN: Code duplicated, block: B:430:0x0af4  */
    /* JADX WARN: Code duplicated, block: B:433:0x0af9  */
    /* JADX WARN: Code duplicated, block: B:434:0x0b02  */
    /* JADX WARN: Code duplicated, block: B:437:0x0b0b  */
    /* JADX WARN: Code duplicated, block: B:438:0x0b19  */
    /* JADX WARN: Code duplicated, block: B:440:0x0b23  */
    /* JADX WARN: Code duplicated, block: B:441:0x0b2b  */
    /* JADX WARN: Code duplicated, block: B:443:0x0b31  */
    /* JADX WARN: Code duplicated, block: B:445:0x0b3b  */
    /* JADX WARN: Code duplicated, block: B:448:0x0b43  */
    /* JADX WARN: Code duplicated, block: B:450:0x0b55 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:456:0x0b79  */
    /* JADX WARN: Code duplicated, block: B:458:0x0b81  */
    /* JADX WARN: Code duplicated, block: B:461:0x0b89  */
    /* JADX WARN: Code duplicated, block: B:463:0x0b9b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:469:0x0bbf  */
    /* JADX WARN: Code duplicated, block: B:471:0x0bc3  */
    /* JADX WARN: Code duplicated, block: B:473:0x0bc9  */
    /* JADX WARN: Code duplicated, block: B:476:0x0bd4  */
    /* JADX WARN: Code duplicated, block: B:477:0x0bd7  */
    /* JADX WARN: Code duplicated, block: B:480:0x0bf0  */
    /* JADX WARN: Code duplicated, block: B:482:0x0bf9  */
    /* JADX WARN: Code duplicated, block: B:485:0x0c0e  */
    /* JADX WARN: Code duplicated, block: B:487:0x0c12  */
    /* JADX WARN: Code duplicated, block: B:489:0x0c15 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:490:0x0c17  */
    /* JADX WARN: Code duplicated, block: B:491:0x0c19  */
    /* JADX WARN: Code duplicated, block: B:495:0x0c3f A[LOOP:11: B:244:0x0672->B:495:0x0c3f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:529:0x0e0f  */
    /* JADX WARN: Code duplicated, block: B:534:0x0e28  */
    /* JADX WARN: Code duplicated, block: B:537:0x0e32  */
    /* JADX WARN: Code duplicated, block: B:540:0x0e41  */
    /* JADX WARN: Code duplicated, block: B:543:0x0e4d  */
    /* JADX WARN: Code duplicated, block: B:552:0x0e76  */
    /* JADX WARN: Code duplicated, block: B:555:0x0e7e  */
    /* JADX WARN: Code duplicated, block: B:560:0x0ea5  */
    /* JADX WARN: Code duplicated, block: B:564:0x0eb8  */
    /* JADX WARN: Code duplicated, block: B:567:0x0ec3  */
    /* JADX WARN: Code duplicated, block: B:570:0x0ecb  */
    /* JADX WARN: Code duplicated, block: B:587:0x0f09  */
    /* JADX WARN: Code duplicated, block: B:590:0x0f27  */
    /* JADX WARN: Code duplicated, block: B:591:0x0f2f  */
    /* JADX WARN: Code duplicated, block: B:593:0x0f33  */
    /* JADX WARN: Code duplicated, block: B:599:0x0f7e A[LOOP:5: B:159:0x0402->B:599:0x0f7e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:710:0x1332  */
    /* JADX WARN: Code duplicated, block: B:712:0x1336  */
    /* JADX WARN: Code duplicated, block: B:714:0x133a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:716:0x133d  */
    /* JADX WARN: Code duplicated, block: B:720:0x134b  */
    /* JADX WARN: Code duplicated, block: B:722:0x135b  */
    /* JADX WARN: Code duplicated, block: B:724:0x1362 A[LOOP:1: B:45:0x00cd->B:724:0x1362, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:726:0x0aa7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:730:0x0f49 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:732:0x132e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:736:0x0dfe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:741:0x0e6c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:747:0x0efe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:755:0x089f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:757:0x095c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:763:0x09a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:766:0x09cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:769:0x0a5b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:771:0x0ac5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:774:0x0ac2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:776:0x0bbf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:778:0x0b76 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:781:0x0bbf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:783:0x0bbc A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:785:0x08a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:789:0x08a7 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static c k(XmlPullParser xmlPullParser, Uri uri) throws XmlPullParserException, IOException {
        boolean z2;
        boolean z3;
        int i2;
        long j2;
        long j3;
        boolean z4;
        long j4;
        String str;
        ArrayList arrayList;
        String str2;
        ArrayList arrayList2;
        String str3;
        String str4;
        long j5;
        long j6;
        ByteArrayOutputStream byteArrayOutputStream;
        String str5;
        String str6;
        long j7;
        ByteArrayOutputStream byteArrayOutputStream2;
        ArrayList arrayList3;
        int i3;
        String str7;
        ArrayList arrayList4;
        long j8;
        String str8;
        long j9;
        ArrayList arrayList5;
        long j10;
        String str9;
        String text;
        String str10;
        int i4;
        float f2;
        int i5;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        long j11;
        String str16;
        long j12;
        ArrayList arrayList6;
        long j13;
        ArrayList arrayList7;
        s sVarR;
        int i6;
        String str17;
        String strD;
        String str18;
        String[] strArrT;
        int length;
        int i7;
        String strD2;
        ArrayList arrayList8;
        String str19;
        int i8;
        int i9;
        ArrayList arrayList9;
        int i10;
        int iM;
        int i11;
        int i12;
        ArrayList arrayList10;
        int i13;
        Pair pairCreate;
        C0135m c0135m;
        int iIntValue;
        int iIntValue2;
        int i14;
        int i15;
        String str20;
        int i16;
        int i17;
        String str21;
        s rVar;
        ArrayList arrayList11;
        int iH;
        int i18;
        boolean z5;
        f fVar;
        String str22;
        String[] strArrSplit;
        f fVar2;
        String str23;
        String str24;
        int i19;
        int iM2;
        f fVar3;
        f fVar4;
        String str25;
        int i20;
        int i21;
        String str26;
        String[] strArrT2;
        int length2;
        int i22;
        ArrayList arrayList12;
        int i23;
        C0135m c0135mA;
        String str27;
        String str28;
        ArrayList arrayList13;
        String str29;
        long j14;
        ArrayList arrayList14;
        C0136n c0136n;
        I i24;
        s sVar;
        m kVar;
        int i25;
        String str30;
        int i26;
        C0132j c0132j;
        int size;
        C0132j c0132j2;
        int i27;
        C0132j c0132j3;
        C0132j c0132j4;
        int i28 = 0;
        String[] strArrSplit2 = new String[0];
        String str31 = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "profiles");
        if (attributeValue != null) {
            strArrSplit2 = attributeValue.split(",");
        }
        int length3 = strArrSplit2.length;
        int i29 = 0;
        while (true) {
            z2 = true;
            if (i29 >= length3) {
                z3 = false;
                break;
            }
            if (strArrSplit2[i29].startsWith("urn:dvb:dash:profile:dvb-dash:")) {
                z3 = true;
                break;
            }
            i29++;
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "availabilityStartTime");
        long j15 = -9223372036854775807L;
        long jM = attributeValue2 == null ? -9223372036854775807L : w.M(attributeValue2);
        long jI = i(xmlPullParser, "mediaPresentationDuration", -9223372036854775807L);
        long jI2 = i(xmlPullParser, "minBufferTime", -9223372036854775807L);
        boolean zEquals = "dynamic".equals(xmlPullParser.getAttributeValue(null, "type"));
        long jI3 = zEquals ? i(xmlPullParser, "minimumUpdatePeriod", -9223372036854775807L) : -9223372036854775807L;
        long jI4 = zEquals ? i(xmlPullParser, "timeShiftBufferDepth", -9223372036854775807L) : -9223372036854775807L;
        long jI5 = zEquals ? i(xmlPullParser, "suggestedPresentationDelay", -9223372036854775807L) : -9223372036854775807L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "publishTime");
        long jM2 = attributeValue3 == null ? -9223372036854775807L : w.M(attributeValue3);
        long jD = zEquals ? 0L : -9223372036854775807L;
        ArrayList arrayListN = S0.r.n(new b(z3 ? 1 : Integer.MIN_VALUE, 1, uri.toString(), uri.toString()));
        ArrayList arrayList15 = new ArrayList();
        ArrayList arrayList16 = new ArrayList();
        long j16 = zEquals ? -9223372036854775807L : 0L;
        boolean z6 = false;
        boolean z7 = false;
        i iVar = null;
        D d2 = null;
        Uri uriU = null;
        p037o.r rVar2 = null;
        while (true) {
            xmlPullParser.next();
            String str32 = "BaseURL";
            if (k.q(xmlPullParser, "BaseURL")) {
                if (!z6) {
                    jD = d(xmlPullParser, jD);
                    z6 = z2;
                }
                arrayList16.addAll(e(xmlPullParser, arrayListN, z3));
                arrayListN = arrayListN;
                j16 = j16;
                z3 = z3;
                i2 = i28;
                z4 = z2;
                arrayList15 = arrayList15;
                j2 = j15;
            } else {
                i2 = i28;
                j2 = j15;
                String str33 = "lang";
                if (k.q(xmlPullParser, "ProgramInformation")) {
                    String attributeValue4 = xmlPullParser.getAttributeValue(str31, "moreInformationURL");
                    String str34 = attributeValue4 == null ? str31 : attributeValue4;
                    String attributeValue5 = xmlPullParser.getAttributeValue(str31, "lang");
                    String str35 = attributeValue5 == null ? str31 : attributeValue5;
                    String strNextText = str31;
                    String strNextText2 = strNextText;
                    String strNextText3 = strNextText2;
                    while (true) {
                        xmlPullParser.next();
                        if (k.q(xmlPullParser, "Title")) {
                            strNextText = xmlPullParser.nextText();
                        } else if (k.q(xmlPullParser, "Source")) {
                            strNextText2 = xmlPullParser.nextText();
                        } else if (k.q(xmlPullParser, "Copyright")) {
                            strNextText3 = xmlPullParser.nextText();
                        } else {
                            b(xmlPullParser);
                        }
                        String str36 = strNextText;
                        String str37 = strNextText2;
                        String str38 = strNextText3;
                        if (k.p(xmlPullParser, "ProgramInformation")) {
                            iVar = new i(str36, str37, str38, str34, str35);
                        } else {
                            strNextText = str36;
                            strNextText2 = str37;
                            strNextText3 = str38;
                        }
                    }
                } else {
                    String str39 = "schemeIdUri";
                    if (k.q(xmlPullParser, "UTCTiming")) {
                        arrayListN = arrayListN;
                        j16 = j16;
                        d2 = new D(1, xmlPullParser.getAttributeValue(str31, "schemeIdUri"), xmlPullParser.getAttributeValue(str31, "value"));
                        z3 = z3;
                        z4 = true;
                        arrayList15 = arrayList15;
                        j2 = j2;
                    } else if (k.q(xmlPullParser, "Location")) {
                        uriU = k.u(uri.toString(), xmlPullParser.nextText());
                    } else if (k.q(xmlPullParser, "ServiceDescription")) {
                        long j17 = j2;
                        long j18 = j17;
                        long j19 = j18;
                        float f3 = -3.4028235E38f;
                        float f4 = -3.4028235E38f;
                        while (true) {
                            xmlPullParser.next();
                            if (k.q(xmlPullParser, "Latency")) {
                                arrayListN = arrayListN;
                                String attributeValue6 = xmlPullParser.getAttributeValue(null, "target");
                                j17 = attributeValue6 == null ? j2 : Long.parseLong(attributeValue6);
                                String attributeValue7 = xmlPullParser.getAttributeValue(null, "min");
                                j18 = attributeValue7 == null ? j2 : Long.parseLong(attributeValue7);
                                String attributeValue8 = xmlPullParser.getAttributeValue(null, "max");
                                j19 = attributeValue8 == null ? j2 : Long.parseLong(attributeValue8);
                            } else {
                                arrayListN = arrayListN;
                                if (k.q(xmlPullParser, "PlaybackRate")) {
                                    String attributeValue9 = xmlPullParser.getAttributeValue(null, "min");
                                    f3 = attributeValue9 == null ? -3.4028235E38f : Float.parseFloat(attributeValue9);
                                    String attributeValue10 = xmlPullParser.getAttributeValue(null, "max");
                                    f4 = attributeValue10 == null ? -3.4028235E38f : Float.parseFloat(attributeValue10);
                                }
                            }
                            long j20 = j17;
                            long j21 = jD;
                            long j22 = j18;
                            long j23 = jI4;
                            long j24 = j19;
                            if (k.p(xmlPullParser, "ServiceDescription")) {
                                p037o.r rVar3 = new p037o.r();
                                rVar3.f4155a = j20;
                                rVar3.f4156b = j22;
                                rVar3.f4157c = j24;
                                rVar3.f4158d = f3;
                                rVar3.f4159e = f4;
                                z3 = z3;
                                j3 = j23;
                                rVar2 = rVar3;
                                j16 = j16;
                                arrayList15 = arrayList15;
                                j2 = j2;
                                jD = j21;
                                z4 = true;
                                arrayList16 = arrayList16;
                            } else {
                                j19 = j24;
                                jI4 = j23;
                                arrayListN = arrayListN;
                                j18 = j22;
                                jD = j21;
                                j17 = j20;
                            }
                        }
                    } else {
                        arrayListN = arrayListN;
                        long j25 = jD;
                        long j26 = jI4;
                        if (!k.q(xmlPullParser, "Period") || z7) {
                            z3 = z3;
                            j3 = j26;
                            j16 = j16;
                            arrayList15 = arrayList15;
                            j2 = j2;
                            z4 = true;
                            arrayList16 = arrayList16;
                            b(xmlPullParser);
                        } else {
                            ArrayList arrayList17 = !arrayList16.isEmpty() ? arrayList16 : arrayListN;
                            String str40 = "id";
                            String attributeValue11 = xmlPullParser.getAttributeValue(null, "id");
                            long jI6 = i(xmlPullParser, "start", j16);
                            String str41 = "duration";
                            long j27 = jM != j2 ? jM + jI6 : j2;
                            long jI7 = i(xmlPullParser, "duration", j2);
                            ArrayList arrayList18 = new ArrayList();
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = new ArrayList();
                            long j28 = j2;
                            String str42 = "value";
                            Object obj = "Period";
                            int i30 = i2;
                            long jD2 = j25;
                            s sVarR2 = null;
                            while (true) {
                                xmlPullParser.next();
                                if (k.q(xmlPullParser, str32)) {
                                    if (i30 == 0) {
                                        jD2 = d(xmlPullParser, jD2);
                                        i30 = 1;
                                    }
                                    arrayList20.addAll(e(xmlPullParser, arrayList17, z3));
                                    arrayList16 = arrayList16;
                                    j6 = jI7;
                                    arrayList = arrayList17;
                                    str2 = str33;
                                    str4 = str40;
                                    j16 = j16;
                                    str32 = str32;
                                    str3 = str41;
                                    arrayList2 = arrayList20;
                                    j4 = jD2;
                                    str = str39;
                                    arrayList15 = arrayList15;
                                    j5 = j27;
                                    j2 = -9223372036854775807L;
                                    z4 = true;
                                    z3 = z3;
                                    j3 = j26;
                                } else {
                                    j4 = jD2;
                                    str = str39;
                                    if (k.q(xmlPullParser, "AdaptationSet")) {
                                        if (arrayList20.isEmpty()) {
                                            arrayList3 = arrayList17;
                                            arrayList = arrayList3;
                                        } else {
                                            arrayList = arrayList17;
                                            arrayList3 = arrayList20;
                                        }
                                        String attributeValue12 = xmlPullParser.getAttributeValue(null, str40);
                                        long j29 = attributeValue12 == null ? -1L : Long.parseLong(attributeValue12);
                                        int iG = g(xmlPullParser);
                                        String str43 = "SegmentTemplate";
                                        String str44 = "mimeType";
                                        String attributeValue13 = xmlPullParser.getAttributeValue(null, "mimeType");
                                        String str45 = "AdaptationSet";
                                        String attributeValue14 = xmlPullParser.getAttributeValue(null, "codecs");
                                        arrayList16 = arrayList16;
                                        String attributeValue15 = xmlPullParser.getAttributeValue(null, "width");
                                        int i31 = attributeValue15 == null ? -1 : Integer.parseInt(attributeValue15);
                                        j16 = j16;
                                        String attributeValue16 = xmlPullParser.getAttributeValue(null, "height");
                                        int i32 = attributeValue16 == null ? -1 : Integer.parseInt(attributeValue16);
                                        float fJ = j(xmlPullParser, -1.0f);
                                        String str46 = str41;
                                        String attributeValue17 = xmlPullParser.getAttributeValue(null, "audioSamplingRate");
                                        int i33 = attributeValue17 == null ? -1 : Integer.parseInt(attributeValue17);
                                        String attributeValue18 = xmlPullParser.getAttributeValue(null, str33);
                                        arrayList2 = arrayList20;
                                        String attributeValue19 = xmlPullParser.getAttributeValue(null, "label");
                                        ArrayList arrayList21 = new ArrayList();
                                        ArrayList arrayList22 = new ArrayList();
                                        String str47 = attributeValue19;
                                        ArrayList arrayList23 = new ArrayList();
                                        ArrayList arrayList24 = new ArrayList();
                                        String str48 = "SegmentList";
                                        ArrayList arrayList25 = new ArrayList();
                                        String str49 = "SegmentBase";
                                        ArrayList arrayList26 = new ArrayList();
                                        String str50 = "audioSamplingRate";
                                        ArrayList arrayList27 = new ArrayList();
                                        float f5 = fJ;
                                        ArrayList arrayList28 = new ArrayList();
                                        ArrayList arrayList29 = new ArrayList();
                                        String str51 = str40;
                                        String str52 = "codecs";
                                        String str53 = "width";
                                        int i34 = i2;
                                        s sVarR3 = sVarR2;
                                        long j30 = j28;
                                        long jD3 = j4;
                                        String str54 = attributeValue18;
                                        int iC = -1;
                                        String str55 = "height";
                                        int i35 = iG;
                                        String str56 = null;
                                        while (true) {
                                            xmlPullParser.next();
                                            if (k.q(xmlPullParser, str32)) {
                                                if (i34 == 0) {
                                                    jD3 = d(xmlPullParser, jD3);
                                                    i34 = 1;
                                                }
                                                jD3 = jD3;
                                                arrayList29.addAll(e(xmlPullParser, arrayList3, z3));
                                            } else {
                                                jD3 = jD3;
                                                if (k.q(xmlPullParser, "ContentProtection")) {
                                                    Pair pairF = f(xmlPullParser);
                                                    Object obj2 = pairF.first;
                                                    if (obj2 != null) {
                                                        str56 = (String) obj2;
                                                    }
                                                    Object obj3 = pairF.second;
                                                    if (obj3 != null) {
                                                        arrayList22.add((C0132j) obj3);
                                                    }
                                                } else if (k.q(xmlPullParser, "ContentComponent")) {
                                                    String attributeValue20 = xmlPullParser.getAttributeValue(null, str33);
                                                    if (str54 == null) {
                                                        str54 = attributeValue20;
                                                    } else if (attributeValue20 != null) {
                                                        k.g(str54.equals(attributeValue20));
                                                    }
                                                    int iG2 = g(xmlPullParser);
                                                    if (i35 == -1) {
                                                        i35 = iG2;
                                                    } else if (iG2 != -1) {
                                                        k.g(i35 == iG2 ? 1 : i2);
                                                    }
                                                    String str57 = str45;
                                                    i35 = i35;
                                                    str10 = str57;
                                                    str54 = str54;
                                                    jD3 = jD3;
                                                    arrayList29 = arrayList29;
                                                    arrayList4 = arrayList27;
                                                    j8 = j27;
                                                    str8 = str50;
                                                    str9 = str33;
                                                    long j31 = j26;
                                                    arrayList3 = arrayList3;
                                                    z3 = z3;
                                                    j6 = jI7;
                                                    arrayList16 = arrayList16;
                                                    arrayList5 = arrayList24;
                                                    arrayList15 = arrayList15;
                                                    j9 = j31;
                                                } else {
                                                    if (k.q(xmlPullParser, "Role")) {
                                                        arrayList25.add(h(xmlPullParser, "Role"));
                                                        i3 = i35;
                                                    } else {
                                                        String str58 = "AudioChannelConfiguration";
                                                        if (k.q(xmlPullParser, "AudioChannelConfiguration")) {
                                                            str10 = str45;
                                                            iC = c(xmlPullParser);
                                                            str54 = str54;
                                                            jD3 = jD3;
                                                            arrayList29 = arrayList29;
                                                            arrayList4 = arrayList27;
                                                            j8 = j27;
                                                            str8 = str50;
                                                            str9 = str33;
                                                            long j32 = j26;
                                                            arrayList3 = arrayList3;
                                                            z3 = z3;
                                                            j6 = jI7;
                                                            arrayList16 = arrayList16;
                                                            arrayList5 = arrayList24;
                                                            arrayList15 = arrayList15;
                                                            j9 = j32;
                                                        } else {
                                                            i3 = i35;
                                                            if (k.q(xmlPullParser, "Accessibility")) {
                                                                arrayList24.add(h(xmlPullParser, "Accessibility"));
                                                            } else if (k.q(xmlPullParser, "EssentialProperty")) {
                                                                arrayList26.add(h(xmlPullParser, "EssentialProperty"));
                                                            } else {
                                                                arrayList25 = arrayList25;
                                                                if (k.q(xmlPullParser, "SupplementalProperty")) {
                                                                    arrayList27.add(h(xmlPullParser, "SupplementalProperty"));
                                                                    arrayList26 = arrayList26;
                                                                    str44 = str44;
                                                                    arrayList18 = arrayList18;
                                                                    arrayList19 = arrayList19;
                                                                    str43 = str43;
                                                                    str45 = str45;
                                                                    str46 = str46;
                                                                    arrayList21 = arrayList21;
                                                                    str47 = str47;
                                                                    arrayList23 = arrayList23;
                                                                    str48 = str48;
                                                                    str49 = str49;
                                                                    f5 = f5;
                                                                    arrayList28 = arrayList28;
                                                                    str53 = str53;
                                                                    str51 = str51;
                                                                    arrayList29 = arrayList29;
                                                                    arrayList4 = arrayList27;
                                                                    j8 = j27;
                                                                    str8 = str50;
                                                                    j10 = j30;
                                                                    str9 = str33;
                                                                    long j33 = j26;
                                                                    arrayList3 = arrayList3;
                                                                    z3 = z3;
                                                                    j6 = jI7;
                                                                    arrayList16 = arrayList16;
                                                                    arrayList5 = arrayList24;
                                                                    arrayList15 = arrayList15;
                                                                    j9 = j33;
                                                                    j30 = j10;
                                                                    i35 = i3;
                                                                    str10 = str45;
                                                                } else {
                                                                    String str59 = "SupplementalProperty";
                                                                    String str60 = "Representation";
                                                                    String str61 = "InbandEventStream";
                                                                    if (k.q(xmlPullParser, "Representation")) {
                                                                        ArrayList arrayList30 = !arrayList29.isEmpty() ? arrayList29 : arrayList3;
                                                                        String str62 = str33;
                                                                        String str63 = "ContentProtection";
                                                                        String str64 = str51;
                                                                        String str65 = "EssentialProperty";
                                                                        String attributeValue21 = xmlPullParser.getAttributeValue(null, str64);
                                                                        str51 = str64;
                                                                        String attributeValue22 = xmlPullParser.getAttributeValue(null, "bandwidth");
                                                                        int i36 = attributeValue22 == null ? -1 : Integer.parseInt(attributeValue22);
                                                                        String attributeValue23 = xmlPullParser.getAttributeValue(null, str44);
                                                                        String str66 = str52;
                                                                        int i37 = i36;
                                                                        String str67 = attributeValue23 == null ? attributeValue13 : attributeValue23;
                                                                        String attributeValue24 = xmlPullParser.getAttributeValue(null, str66);
                                                                        str52 = str66;
                                                                        str53 = str53;
                                                                        String str68 = attributeValue24 == null ? attributeValue14 : attributeValue24;
                                                                        String attributeValue25 = xmlPullParser.getAttributeValue(null, str53);
                                                                        if (attributeValue25 == null) {
                                                                            str55 = str55;
                                                                            i4 = i31;
                                                                        } else {
                                                                            str55 = str55;
                                                                            i4 = Integer.parseInt(attributeValue25);
                                                                        }
                                                                        String attributeValue26 = xmlPullParser.getAttributeValue(null, str55);
                                                                        if (attributeValue26 == null) {
                                                                            f2 = f5;
                                                                            i5 = i32;
                                                                        } else {
                                                                            f2 = f5;
                                                                            i5 = Integer.parseInt(attributeValue26);
                                                                        }
                                                                        int i38 = i4;
                                                                        float fJ2 = j(xmlPullParser, f2);
                                                                        f5 = f2;
                                                                        String str69 = str50;
                                                                        String attributeValue27 = xmlPullParser.getAttributeValue(null, str69);
                                                                        int i39 = attributeValue27 == null ? i33 : Integer.parseInt(attributeValue27);
                                                                        ArrayList arrayList31 = new ArrayList();
                                                                        ArrayList arrayList32 = new ArrayList();
                                                                        ArrayList arrayList33 = new ArrayList(arrayList26);
                                                                        arrayList26 = arrayList26;
                                                                        ArrayList arrayList34 = new ArrayList(arrayList27);
                                                                        ArrayList arrayList35 = new ArrayList();
                                                                        int i40 = i39;
                                                                        str8 = str69;
                                                                        String str70 = str54;
                                                                        arrayList22 = arrayList22;
                                                                        int i41 = i2;
                                                                        s sVarO = sVarR3;
                                                                        long j34 = j30;
                                                                        int iC2 = iC;
                                                                        long jD4 = jD3;
                                                                        String str71 = null;
                                                                        while (true) {
                                                                            xmlPullParser.next();
                                                                            if (k.q(xmlPullParser, str32)) {
                                                                                if (i41 == 0) {
                                                                                    jD4 = d(xmlPullParser, jD4);
                                                                                    i41 = 1;
                                                                                }
                                                                                str11 = attributeValue21;
                                                                                arrayList35.addAll(e(xmlPullParser, arrayList30, z3));
                                                                            } else {
                                                                                str11 = attributeValue21;
                                                                                if (k.q(xmlPullParser, str58)) {
                                                                                    iC2 = c(xmlPullParser);
                                                                                } else {
                                                                                    String str72 = str49;
                                                                                    if (k.q(xmlPullParser, str72)) {
                                                                                        str49 = str72;
                                                                                        sVarO = o(xmlPullParser, (r) sVarO);
                                                                                    } else {
                                                                                        String str73 = str48;
                                                                                        if (k.q(xmlPullParser, str73)) {
                                                                                            long jD5 = d(xmlPullParser, j34);
                                                                                            str12 = str73;
                                                                                            long j35 = j27;
                                                                                            str13 = str72;
                                                                                            str14 = str65;
                                                                                            str15 = str11;
                                                                                            long j36 = j26;
                                                                                            long j37 = jI7;
                                                                                            str16 = str63;
                                                                                            j11 = j37;
                                                                                            j13 = jD5;
                                                                                            j12 = jD4;
                                                                                            j8 = j35;
                                                                                            arrayList4 = arrayList27;
                                                                                            str7 = str43;
                                                                                            str61 = str61;
                                                                                            str60 = str60;
                                                                                            sVarR = p(xmlPullParser, (o) sVarO, j35, j37, jD4, jD5, j36);
                                                                                            arrayList7 = arrayList34;
                                                                                            i6 = iC2;
                                                                                            z3 = z3;
                                                                                            str17 = str71;
                                                                                            j9 = j36;
                                                                                            arrayList6 = arrayList31;
                                                                                        } else {
                                                                                            str12 = str73;
                                                                                            long j38 = jD4;
                                                                                            String str74 = str43;
                                                                                            str13 = str72;
                                                                                            str14 = str65;
                                                                                            str15 = str11;
                                                                                            j8 = j27;
                                                                                            long j39 = j26;
                                                                                            ArrayList arrayList36 = arrayList27;
                                                                                            j11 = jI7;
                                                                                            str16 = str63;
                                                                                            if (k.q(xmlPullParser, str74)) {
                                                                                                j9 = j39;
                                                                                                long jD6 = d(xmlPullParser, j34);
                                                                                                str7 = str74;
                                                                                                z3 = z3;
                                                                                                j12 = j38;
                                                                                                arrayList4 = arrayList36;
                                                                                                j13 = jD6;
                                                                                                sVarR = r(xmlPullParser, (p) sVarO, arrayList36, j8, j11, j12, jD6, j9);
                                                                                                arrayList6 = arrayList31;
                                                                                            } else {
                                                                                                str7 = str74;
                                                                                                arrayList4 = arrayList36;
                                                                                                j12 = j38;
                                                                                                z3 = z3;
                                                                                                j9 = j39;
                                                                                                if (k.q(xmlPullParser, str16)) {
                                                                                                    Pair pairF2 = f(xmlPullParser);
                                                                                                    Object obj4 = pairF2.first;
                                                                                                    if (obj4 != null) {
                                                                                                        str71 = (String) obj4;
                                                                                                    }
                                                                                                    Object obj5 = pairF2.second;
                                                                                                    if (obj5 != null) {
                                                                                                        arrayList6 = arrayList31;
                                                                                                        arrayList6.add((C0132j) obj5);
                                                                                                    } else {
                                                                                                        arrayList6 = arrayList31;
                                                                                                    }
                                                                                                    j13 = j34;
                                                                                                    sVarR = sVarO;
                                                                                                } else {
                                                                                                    str61 = str61;
                                                                                                    arrayList6 = arrayList31;
                                                                                                    if (k.q(xmlPullParser, str61)) {
                                                                                                        j13 = j34;
                                                                                                        arrayList32.add(h(xmlPullParser, str61));
                                                                                                    } else {
                                                                                                        j13 = j34;
                                                                                                        ArrayList arrayList37 = arrayList32;
                                                                                                        if (k.q(xmlPullParser, str14)) {
                                                                                                            arrayList33.add(h(xmlPullParser, str14));
                                                                                                            arrayList32 = arrayList37;
                                                                                                        } else {
                                                                                                            String str75 = str59;
                                                                                                            if (k.q(xmlPullParser, str75)) {
                                                                                                                arrayList32 = arrayList37;
                                                                                                                f fVarH = h(xmlPullParser, str75);
                                                                                                                str59 = str75;
                                                                                                                arrayList7 = arrayList34;
                                                                                                                arrayList7.add(fVarH);
                                                                                                            } else {
                                                                                                                str59 = str75;
                                                                                                                arrayList32 = arrayList37;
                                                                                                                arrayList7 = arrayList34;
                                                                                                                b(xmlPullParser);
                                                                                                            }
                                                                                                        }
                                                                                                        j8 = j8;
                                                                                                        str60 = str60;
                                                                                                        sVarR = sVarO;
                                                                                                    }
                                                                                                    arrayList7 = arrayList34;
                                                                                                    j8 = j8;
                                                                                                    str60 = str60;
                                                                                                    sVarR = sVarO;
                                                                                                }
                                                                                                i6 = iC2;
                                                                                                str17 = str71;
                                                                                            }
                                                                                            arrayList7 = arrayList34;
                                                                                            i6 = iC2;
                                                                                            str17 = str71;
                                                                                        }
                                                                                    }
                                                                                    if (k.p(xmlPullParser, str60)) {
                                                                                        if (C.i(str67)) {
                                                                                            if (str68 == null) {
                                                                                                strD2 = null;
                                                                                            } else {
                                                                                                strArrT2 = w.T(str68);
                                                                                                length2 = strArrT2.length;
                                                                                                i22 = i2;
                                                                                                while (true) {
                                                                                                    if (i22 >= length2) {
                                                                                                        strD2 = null;
                                                                                                    } else {
                                                                                                        strD2 = C.d(strArrT2[i22]);
                                                                                                        if (strD2 != null || !C.i(strD2)) {
                                                                                                            i22++;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            strD = strD2;
                                                                                            str18 = str67;
                                                                                        } else if (C.l(str67)) {
                                                                                            if (str68 == null) {
                                                                                                strD2 = null;
                                                                                            } else {
                                                                                                strArrT = w.T(str68);
                                                                                                length = strArrT.length;
                                                                                                i7 = i2;
                                                                                                while (true) {
                                                                                                    if (i7 >= length) {
                                                                                                        strD2 = null;
                                                                                                    } else {
                                                                                                        strD2 = C.d(strArrT[i7]);
                                                                                                        if (strD2 != null || !C.l(strD2)) {
                                                                                                            i7++;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            strD = strD2;
                                                                                            str18 = str67;
                                                                                        } else if (C.k(str67) && !C.j(str67)) {
                                                                                            str18 = str67;
                                                                                            if ("application/mp4".equals(str18)) {
                                                                                                strD = C.d(str68);
                                                                                                if ("text/vtt".equals(strD)) {
                                                                                                    strD = "application/x-mp4-vtt";
                                                                                                }
                                                                                            } else {
                                                                                                strD = null;
                                                                                            }
                                                                                        } else {
                                                                                            strD = str67;
                                                                                            str18 = strD;
                                                                                        }
                                                                                        if ("audio/eac3".equals(strD)) {
                                                                                            i21 = i2;
                                                                                            while (true) {
                                                                                                str19 = "ec+3";
                                                                                                if (i21 < arrayList7.size()) {
                                                                                                    f fVar5 = (f) arrayList7.get(i21);
                                                                                                    str26 = fVar5.f5868a;
                                                                                                    String str76 = fVar5.f5869b;
                                                                                                    arrayList8 = arrayList7;
                                                                                                    if (("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str26) || !"JOC".equals(str76)) && !("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(str26) && "ec+3".equals(str76))) {
                                                                                                        i21++;
                                                                                                        arrayList7 = arrayList8;
                                                                                                    } else {
                                                                                                        strD = "audio/eac3-joc";
                                                                                                    }
                                                                                                } else {
                                                                                                    arrayList8 = arrayList7;
                                                                                                    strD = "audio/eac3";
                                                                                                }
                                                                                            }
                                                                                            if (!"audio/eac3-joc".equals(strD)) {
                                                                                            }
                                                                                            i8 = i2;
                                                                                            i9 = i8;
                                                                                            while (i8 < arrayList25.size()) {
                                                                                                ArrayList arrayList38 = arrayList25;
                                                                                                fVar4 = (f) arrayList38.get(i8);
                                                                                                int i42 = i8;
                                                                                                if (!a.x("urn:mpeg:dash:role:2011", fVar4.f5868a)) {
                                                                                                    str25 = fVar4.f5869b;
                                                                                                    if (str25 == null && (str25.equals("forced_subtitle") || str25.equals("forced-subtitle"))) {
                                                                                                        i20 = 2;
                                                                                                    } else {
                                                                                                        i20 = i2;
                                                                                                    }
                                                                                                    i9 |= i20;
                                                                                                }
                                                                                                i8 = i42 + 1;
                                                                                                arrayList25 = arrayList38;
                                                                                            }
                                                                                            arrayList9 = arrayList25;
                                                                                            String str77 = str18;
                                                                                            i10 = i2;
                                                                                            iM = i10;
                                                                                            while (i10 < arrayList9.size()) {
                                                                                                fVar3 = (f) arrayList9.get(i10);
                                                                                                int i43 = i10;
                                                                                                if (a.x("urn:mpeg:dash:role:2011", fVar3.f5868a)) {
                                                                                                    iM |= m(fVar3.f5869b);
                                                                                                }
                                                                                                i10 = i43 + 1;
                                                                                            }
                                                                                            i11 = i2;
                                                                                            i12 = i11;
                                                                                            while (i11 < arrayList24.size()) {
                                                                                                ArrayList arrayList39 = arrayList24;
                                                                                                int i44 = i11;
                                                                                                fVar2 = (f) arrayList39.get(i11);
                                                                                                long j40 = j11;
                                                                                                str23 = fVar2.f5868a;
                                                                                                str24 = fVar2.f5869b;
                                                                                                if (a.x("urn:mpeg:dash:role:2011", str23)) {
                                                                                                    iM2 = m(str24);
                                                                                                } else {
                                                                                                    if (!a.x("urn:tva:metadata:cs:AudioPurposeCS:2007", fVar2.f5868a)) {
                                                                                                        if (str24 == null) {
                                                                                                            switch (str24.hashCode()) {
                                                                                                                case 49:
                                                                                                                    if (str24.equals("1")) {
                                                                                                                        i19 = i2;
                                                                                                                    } else {
                                                                                                                        i19 = -1;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case 50:
                                                                                                                    if (str24.equals("2")) {
                                                                                                                        i19 = 1;
                                                                                                                    } else {
                                                                                                                        i19 = -1;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case 51:
                                                                                                                    if (str24.equals("3")) {
                                                                                                                        i19 = 2;
                                                                                                                    } else {
                                                                                                                        i19 = -1;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case 52:
                                                                                                                    if (str24.equals("4")) {
                                                                                                                        i19 = 3;
                                                                                                                    } else {
                                                                                                                        i19 = -1;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case 53:
                                                                                                                default:
                                                                                                                    i19 = -1;
                                                                                                                    break;
                                                                                                                case 54:
                                                                                                                    if (str24.equals("6")) {
                                                                                                                        i19 = 4;
                                                                                                                    } else {
                                                                                                                        i19 = -1;
                                                                                                                    }
                                                                                                                    break;
                                                                                                            }
                                                                                                            switch (i19) {
                                                                                                                case 0:
                                                                                                                    iM2 = 512;
                                                                                                                    break;
                                                                                                                case 1:
                                                                                                                    iM2 = 2048;
                                                                                                                    break;
                                                                                                                case 2:
                                                                                                                    iM2 = 4;
                                                                                                                    break;
                                                                                                                case 3:
                                                                                                                    iM2 = 8;
                                                                                                                    break;
                                                                                                                case 4:
                                                                                                                    iM2 = 1;
                                                                                                                    break;
                                                                                                                default:
                                                                                                                    iM2 = i2;
                                                                                                                    break;
                                                                                                            }
                                                                                                        } else {
                                                                                                            iM2 = i2;
                                                                                                        }
                                                                                                    }
                                                                                                    i11 = i44 + 1;
                                                                                                    arrayList24 = arrayList39;
                                                                                                    j11 = j40;
                                                                                                }
                                                                                                i12 |= iM2;
                                                                                                i11 = i44 + 1;
                                                                                                arrayList24 = arrayList39;
                                                                                                j11 = j40;
                                                                                            }
                                                                                            long j41 = j11;
                                                                                            arrayList10 = arrayList24;
                                                                                            int iN = iM | i12 | n(arrayList33) | n(arrayList8);
                                                                                            i13 = i2;
                                                                                            while (true) {
                                                                                                if (i13 < arrayList33.size()) {
                                                                                                    fVar = (f) arrayList33.get(i13);
                                                                                                    if ((a.x("http://dashif.org/thumbnail_tile", fVar.f5868a) || a.x("http://dashif.org/guidelines/thumbnail_tile", fVar.f5868a)) && (str22 = fVar.f5869b) != null) {
                                                                                                        int i45 = w.f4543a;
                                                                                                        strArrSplit = str22.split("x", -1);
                                                                                                        if (strArrSplit.length != 2) {
                                                                                                            continue;
                                                                                                        } else {
                                                                                                            try {
                                                                                                                pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i2])), Integer.valueOf(Integer.parseInt(strArrSplit[1])));
                                                                                                            } catch (NumberFormatException unused) {
                                                                                                                continue;
                                                                                                                i13++;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    i13++;
                                                                                                } else {
                                                                                                    pairCreate = null;
                                                                                                }
                                                                                            }
                                                                                            c0135m = new C0135m();
                                                                                            c0135m.f4089a = str15;
                                                                                            c0135m.f4100l = C.m(str77);
                                                                                            c0135m.m = C.m(strD);
                                                                                            c0135m.f4098j = str19;
                                                                                            c0135m.f4097i = i37;
                                                                                            c0135m.f4093e = i9;
                                                                                            c0135m.f4094f = iN;
                                                                                            String str78 = str70;
                                                                                            c0135m.f4092d = str78;
                                                                                            if (pairCreate != null) {
                                                                                                iIntValue = ((Integer) pairCreate.first).intValue();
                                                                                            } else {
                                                                                                iIntValue = -1;
                                                                                            }
                                                                                            c0135m.f4086I = iIntValue;
                                                                                            if (pairCreate != null) {
                                                                                                iIntValue2 = ((Integer) pairCreate.second).intValue();
                                                                                            } else {
                                                                                                iIntValue2 = -1;
                                                                                            }
                                                                                            c0135m.f4087J = iIntValue2;
                                                                                            if (C.l(strD)) {
                                                                                                c0135m.f4107t = i38;
                                                                                                c0135m.f4108u = i5;
                                                                                                c0135m.f4109v = fJ2;
                                                                                            } else {
                                                                                                i14 = i5;
                                                                                                if (C.i(strD)) {
                                                                                                    c0135m.f4079B = i6;
                                                                                                    c0135m.f4080C = i40;
                                                                                                } else if (C.k(strD)) {
                                                                                                    if ("application/cea-608".equals(strD)) {
                                                                                                        i17 = i2;
                                                                                                        while (true) {
                                                                                                            if (i17 < arrayList10.size()) {
                                                                                                                f fVar6 = (f) arrayList10.get(i17);
                                                                                                                str21 = fVar6.f5868a;
                                                                                                                String str79 = fVar6.f5869b;
                                                                                                                if (!"urn:scte:dash:cc:cea-608:2015".equals(str21) && str79 != null) {
                                                                                                                    Matcher matcher = f5865l.matcher(str79);
                                                                                                                    if (matcher.matches()) {
                                                                                                                        i16 = Integer.parseInt(matcher.group(1));
                                                                                                                    } else {
                                                                                                                        k.w("MpdParser", "Unable to parse CEA-608 channel number from: ".concat(str79));
                                                                                                                    }
                                                                                                                }
                                                                                                                i17++;
                                                                                                            } else {
                                                                                                                i16 = -1;
                                                                                                            }
                                                                                                        }
                                                                                                    } else if ("application/cea-708".equals(strD)) {
                                                                                                        i15 = i2;
                                                                                                        while (true) {
                                                                                                            if (i15 < arrayList10.size()) {
                                                                                                                f fVar7 = (f) arrayList10.get(i15);
                                                                                                                str20 = fVar7.f5868a;
                                                                                                                String str80 = fVar7.f5869b;
                                                                                                                if (!"urn:scte:dash:cc:cea-708:2015".equals(str20) && str80 != null) {
                                                                                                                    Matcher matcher2 = m.matcher(str80);
                                                                                                                    if (matcher2.matches()) {
                                                                                                                        i16 = Integer.parseInt(matcher2.group(1));
                                                                                                                    } else {
                                                                                                                        k.w("MpdParser", "Unable to parse CEA-708 service block number from: ".concat(str80));
                                                                                                                    }
                                                                                                                }
                                                                                                                i15++;
                                                                                                            } else {
                                                                                                                i16 = -1;
                                                                                                            }
                                                                                                        }
                                                                                                    } else {
                                                                                                        i16 = -1;
                                                                                                    }
                                                                                                    c0135m.f4084G = i16;
                                                                                                } else if (C.j(strD)) {
                                                                                                    c0135m.f4107t = i38;
                                                                                                    c0135m.f4108u = i14;
                                                                                                }
                                                                                            }
                                                                                            C0136n c0136n2 = new C0136n(c0135m);
                                                                                            if (sVarR != null) {
                                                                                                rVar = sVarR;
                                                                                            } else {
                                                                                                rVar = new r(null, 1L, 0L, 0L, 0L);
                                                                                            }
                                                                                            if (arrayList35.isEmpty()) {
                                                                                                arrayList11 = arrayList30;
                                                                                            } else {
                                                                                                arrayList11 = arrayList35;
                                                                                            }
                                                                                            d dVar = new d(c0136n2, arrayList11, rVar, str17, arrayList6, arrayList32, arrayList33, arrayList8);
                                                                                            iH = C.h(c0136n2.f4139n);
                                                                                            i18 = i3;
                                                                                            if (i18 == -1) {
                                                                                                i18 = iH;
                                                                                            } else if (iH != -1) {
                                                                                                if (i18 == iH) {
                                                                                                    z5 = 1;
                                                                                                } else {
                                                                                                    z5 = i2;
                                                                                                }
                                                                                                k.g(z5);
                                                                                            }
                                                                                            ArrayList arrayList40 = arrayList28;
                                                                                            arrayList40.add(dVar);
                                                                                            str54 = str78;
                                                                                            arrayList5 = arrayList10;
                                                                                            arrayList25 = arrayList9;
                                                                                            arrayList28 = arrayList40;
                                                                                            i35 = i18;
                                                                                            j6 = j41;
                                                                                            arrayList23 = arrayList23;
                                                                                            str9 = str62;
                                                                                            str49 = str13;
                                                                                            str48 = str12;
                                                                                        } else {
                                                                                            arrayList8 = arrayList7;
                                                                                        }
                                                                                        str19 = str68;
                                                                                        i8 = i2;
                                                                                        i9 = i8;
                                                                                        while (i8 < arrayList25.size()) {
                                                                                            ArrayList arrayList310 = arrayList25;
                                                                                            fVar4 = (f) arrayList310.get(i8);
                                                                                            int i46 = i8;
                                                                                            if (!a.x("urn:mpeg:dash:role:2011", fVar4.f5868a)) {
                                                                                                str25 = fVar4.f5869b;
                                                                                                if (str25 == null) {
                                                                                                    i20 = i2;
                                                                                                } else {
                                                                                                    i20 = 2;
                                                                                                }
                                                                                                i9 |= i20;
                                                                                            }
                                                                                            i8 = i46 + 1;
                                                                                            arrayList25 = arrayList310;
                                                                                        }
                                                                                        arrayList9 = arrayList25;
                                                                                        String str710 = str18;
                                                                                        i10 = i2;
                                                                                        iM = i10;
                                                                                        while (i10 < arrayList9.size()) {
                                                                                            fVar3 = (f) arrayList9.get(i10);
                                                                                            int i47 = i10;
                                                                                            if (a.x("urn:mpeg:dash:role:2011", fVar3.f5868a)) {
                                                                                                iM |= m(fVar3.f5869b);
                                                                                            }
                                                                                            i10 = i47 + 1;
                                                                                        }
                                                                                        i11 = i2;
                                                                                        i12 = i11;
                                                                                        while (i11 < arrayList24.size()) {
                                                                                            ArrayList arrayList311 = arrayList24;
                                                                                            int i48 = i11;
                                                                                            fVar2 = (f) arrayList311.get(i11);
                                                                                            long j42 = j11;
                                                                                            str23 = fVar2.f5868a;
                                                                                            str24 = fVar2.f5869b;
                                                                                            if (a.x("urn:mpeg:dash:role:2011", str23)) {
                                                                                                iM2 = m(str24);
                                                                                            } else {
                                                                                                if (!a.x("urn:tva:metadata:cs:AudioPurposeCS:2007", fVar2.f5868a)) {
                                                                                                    if (str24 == null) {
                                                                                                        switch (str24.hashCode()) {
                                                                                                            case 49:
                                                                                                                if (str24.equals("1")) {
                                                                                                                    i19 = -1;
                                                                                                                } else {
                                                                                                                    i19 = i2;
                                                                                                                }
                                                                                                                break;
                                                                                                            case 50:
                                                                                                                if (str24.equals("2")) {
                                                                                                                    i19 = -1;
                                                                                                                } else {
                                                                                                                    i19 = 1;
                                                                                                                }
                                                                                                                break;
                                                                                                            case 51:
                                                                                                                if (str24.equals("3")) {
                                                                                                                    i19 = -1;
                                                                                                                } else {
                                                                                                                    i19 = 2;
                                                                                                                }
                                                                                                                break;
                                                                                                            case 52:
                                                                                                                if (str24.equals("4")) {
                                                                                                                    i19 = -1;
                                                                                                                } else {
                                                                                                                    i19 = 3;
                                                                                                                }
                                                                                                                break;
                                                                                                            case 53:
                                                                                                            default:
                                                                                                                i19 = -1;
                                                                                                                break;
                                                                                                            case 54:
                                                                                                                if (str24.equals("6")) {
                                                                                                                    i19 = -1;
                                                                                                                } else {
                                                                                                                    i19 = 4;
                                                                                                                }
                                                                                                                break;
                                                                                                        }
                                                                                                        switch (i19) {
                                                                                                            case 0:
                                                                                                                iM2 = 512;
                                                                                                                break;
                                                                                                            case 1:
                                                                                                                iM2 = 2048;
                                                                                                                break;
                                                                                                            case 2:
                                                                                                                iM2 = 4;
                                                                                                                break;
                                                                                                            case 3:
                                                                                                                iM2 = 8;
                                                                                                                break;
                                                                                                            case 4:
                                                                                                                iM2 = 1;
                                                                                                                break;
                                                                                                            default:
                                                                                                                iM2 = i2;
                                                                                                                break;
                                                                                                        }
                                                                                                    } else {
                                                                                                        iM2 = i2;
                                                                                                    }
                                                                                                }
                                                                                                i11 = i48 + 1;
                                                                                                arrayList24 = arrayList311;
                                                                                                j11 = j42;
                                                                                            }
                                                                                            i12 |= iM2;
                                                                                            i11 = i48 + 1;
                                                                                            arrayList24 = arrayList311;
                                                                                            j11 = j42;
                                                                                        }
                                                                                        long j43 = j11;
                                                                                        arrayList10 = arrayList24;
                                                                                        int iN2 = iM | i12 | n(arrayList33) | n(arrayList8);
                                                                                        i13 = i2;
                                                                                        while (true) {
                                                                                            if (i13 < arrayList33.size()) {
                                                                                                fVar = (f) arrayList33.get(i13);
                                                                                                if (a.x("http://dashif.org/thumbnail_tile", fVar.f5868a)) {
                                                                                                    int i49 = w.f4543a;
                                                                                                    strArrSplit = str22.split("x", -1);
                                                                                                    if (strArrSplit.length != 2) {
                                                                                                        continue;
                                                                                                    } else {
                                                                                                        pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i2])), Integer.valueOf(Integer.parseInt(strArrSplit[1])));
                                                                                                    }
                                                                                                } else {
                                                                                                    int i410 = w.f4543a;
                                                                                                    strArrSplit = str22.split("x", -1);
                                                                                                    if (strArrSplit.length != 2) {
                                                                                                        continue;
                                                                                                    } else {
                                                                                                        pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i2])), Integer.valueOf(Integer.parseInt(strArrSplit[1])));
                                                                                                    }
                                                                                                }
                                                                                                i13++;
                                                                                            } else {
                                                                                                pairCreate = null;
                                                                                            }
                                                                                        }
                                                                                        c0135m = new C0135m();
                                                                                        c0135m.f4089a = str15;
                                                                                        c0135m.f4100l = C.m(str710);
                                                                                        c0135m.m = C.m(strD);
                                                                                        c0135m.f4098j = str19;
                                                                                        c0135m.f4097i = i37;
                                                                                        c0135m.f4093e = i9;
                                                                                        c0135m.f4094f = iN2;
                                                                                        String str711 = str70;
                                                                                        c0135m.f4092d = str711;
                                                                                        if (pairCreate != null) {
                                                                                            iIntValue = ((Integer) pairCreate.first).intValue();
                                                                                        } else {
                                                                                            iIntValue = -1;
                                                                                        }
                                                                                        c0135m.f4086I = iIntValue;
                                                                                        if (pairCreate != null) {
                                                                                            iIntValue2 = ((Integer) pairCreate.second).intValue();
                                                                                        } else {
                                                                                            iIntValue2 = -1;
                                                                                        }
                                                                                        c0135m.f4087J = iIntValue2;
                                                                                        if (C.l(strD)) {
                                                                                            c0135m.f4107t = i38;
                                                                                            c0135m.f4108u = i5;
                                                                                            c0135m.f4109v = fJ2;
                                                                                        } else {
                                                                                            i14 = i5;
                                                                                            if (C.i(strD)) {
                                                                                                c0135m.f4079B = i6;
                                                                                                c0135m.f4080C = i40;
                                                                                            } else if (C.k(strD)) {
                                                                                                if ("application/cea-608".equals(strD)) {
                                                                                                    i17 = i2;
                                                                                                    while (true) {
                                                                                                        if (i17 < arrayList10.size()) {
                                                                                                            f fVar8 = (f) arrayList10.get(i17);
                                                                                                            str21 = fVar8.f5868a;
                                                                                                            String str712 = fVar8.f5869b;
                                                                                                            if (!"urn:scte:dash:cc:cea-608:2015".equals(str21)) {
                                                                                                            }
                                                                                                            i17++;
                                                                                                        } else {
                                                                                                            i16 = -1;
                                                                                                        }
                                                                                                    }
                                                                                                } else if ("application/cea-708".equals(strD)) {
                                                                                                    i15 = i2;
                                                                                                    while (true) {
                                                                                                        if (i15 < arrayList10.size()) {
                                                                                                            f fVar9 = (f) arrayList10.get(i15);
                                                                                                            str20 = fVar9.f5868a;
                                                                                                            String str81 = fVar9.f5869b;
                                                                                                            if (!"urn:scte:dash:cc:cea-708:2015".equals(str20)) {
                                                                                                            }
                                                                                                            i15++;
                                                                                                        } else {
                                                                                                            i16 = -1;
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    i16 = -1;
                                                                                                }
                                                                                                c0135m.f4084G = i16;
                                                                                            } else if (C.j(strD)) {
                                                                                                c0135m.f4107t = i38;
                                                                                                c0135m.f4108u = i14;
                                                                                            }
                                                                                        }
                                                                                        C0136n c0136n3 = new C0136n(c0135m);
                                                                                        if (sVarR != null) {
                                                                                            rVar = sVarR;
                                                                                        } else {
                                                                                            rVar = new r(null, 1L, 0L, 0L, 0L);
                                                                                        }
                                                                                        if (arrayList35.isEmpty()) {
                                                                                            arrayList11 = arrayList35;
                                                                                        } else {
                                                                                            arrayList11 = arrayList30;
                                                                                        }
                                                                                        d dVar2 = new d(c0136n3, arrayList11, rVar, str17, arrayList6, arrayList32, arrayList33, arrayList8);
                                                                                        iH = C.h(c0136n3.f4139n);
                                                                                        i18 = i3;
                                                                                        if (i18 == -1) {
                                                                                            i18 = iH;
                                                                                        } else if (iH != -1) {
                                                                                            if (i18 == iH) {
                                                                                                z5 = 1;
                                                                                            } else {
                                                                                                z5 = i2;
                                                                                            }
                                                                                            k.g(z5);
                                                                                        }
                                                                                        ArrayList arrayList41 = arrayList28;
                                                                                        arrayList41.add(dVar2);
                                                                                        str54 = str711;
                                                                                        arrayList5 = arrayList10;
                                                                                        arrayList25 = arrayList9;
                                                                                        arrayList28 = arrayList41;
                                                                                        i35 = i18;
                                                                                        j6 = j43;
                                                                                        arrayList23 = arrayList23;
                                                                                        str9 = str62;
                                                                                        str49 = str13;
                                                                                        str48 = str12;
                                                                                    } else {
                                                                                        long j44 = j11;
                                                                                        arrayList34 = arrayList7;
                                                                                        iC2 = i6;
                                                                                        str60 = str60;
                                                                                        jD4 = j12;
                                                                                        str61 = str61;
                                                                                        arrayList31 = arrayList6;
                                                                                        str65 = str14;
                                                                                        str63 = str16;
                                                                                        arrayList35 = arrayList35;
                                                                                        arrayList15 = arrayList15;
                                                                                        arrayList16 = arrayList16;
                                                                                        arrayList3 = arrayList3;
                                                                                        str8 = str8;
                                                                                        arrayList27 = arrayList4;
                                                                                        j34 = j13;
                                                                                        arrayList29 = arrayList29;
                                                                                        jI7 = j44;
                                                                                        str52 = str52;
                                                                                        str71 = str17;
                                                                                        str32 = str32;
                                                                                        arrayList30 = arrayList30;
                                                                                        arrayList19 = arrayList19;
                                                                                        arrayList22 = arrayList22;
                                                                                        arrayList23 = arrayList23;
                                                                                        arrayList28 = arrayList28;
                                                                                        str70 = str70;
                                                                                        attributeValue21 = str15;
                                                                                        i37 = i37;
                                                                                        i40 = i40;
                                                                                        str62 = str62;
                                                                                        str49 = str13;
                                                                                        str48 = str12;
                                                                                        str45 = str45;
                                                                                        str46 = str46;
                                                                                        str51 = str51;
                                                                                        sVarO = sVarR;
                                                                                        str55 = str55;
                                                                                        str43 = str7;
                                                                                        str53 = str53;
                                                                                        arrayList18 = arrayList18;
                                                                                        long j45 = j9;
                                                                                        arrayList24 = arrayList24;
                                                                                        z3 = z3;
                                                                                        str58 = str58;
                                                                                        j27 = j8;
                                                                                        str47 = str47;
                                                                                        arrayList21 = arrayList21;
                                                                                        j26 = j45;
                                                                                    }
                                                                                }
                                                                            }
                                                                            j13 = j34;
                                                                            str7 = str43;
                                                                            str12 = str48;
                                                                            str13 = str49;
                                                                            str14 = str65;
                                                                            str61 = str61;
                                                                            str60 = str60;
                                                                            sVarR = sVarO;
                                                                            arrayList7 = arrayList34;
                                                                            i6 = iC2;
                                                                            str15 = str11;
                                                                            arrayList4 = arrayList27;
                                                                            j8 = j27;
                                                                            str17 = str71;
                                                                            arrayList6 = arrayList31;
                                                                            j12 = jD4;
                                                                            z3 = z3;
                                                                            j11 = jI7;
                                                                            j9 = j26;
                                                                            str16 = str63;
                                                                            if (k.p(xmlPullParser, str60)) {
                                                                                if (C.i(str67)) {
                                                                                    if (str68 == null) {
                                                                                        strD2 = null;
                                                                                    } else {
                                                                                        strArrT2 = w.T(str68);
                                                                                        length2 = strArrT2.length;
                                                                                        i22 = i2;
                                                                                        while (true) {
                                                                                            if (i22 >= length2) {
                                                                                                strD2 = null;
                                                                                            } else {
                                                                                                strD2 = C.d(strArrT2[i22]);
                                                                                                if (strD2 != null) {
                                                                                                }
                                                                                                i22++;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    strD = strD2;
                                                                                    str18 = str67;
                                                                                } else if (C.l(str67)) {
                                                                                    if (str68 == null) {
                                                                                        strD2 = null;
                                                                                    } else {
                                                                                        strArrT = w.T(str68);
                                                                                        length = strArrT.length;
                                                                                        i7 = i2;
                                                                                        while (true) {
                                                                                            if (i7 >= length) {
                                                                                                strD2 = null;
                                                                                            } else {
                                                                                                strD2 = C.d(strArrT[i7]);
                                                                                                if (strD2 != null) {
                                                                                                }
                                                                                                i7++;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    strD = strD2;
                                                                                    str18 = str67;
                                                                                } else if (C.k(str67)) {
                                                                                    strD = str67;
                                                                                    str18 = strD;
                                                                                } else {
                                                                                    str18 = str67;
                                                                                    if ("application/mp4".equals(str18)) {
                                                                                        strD = C.d(str68);
                                                                                        if ("text/vtt".equals(strD)) {
                                                                                            strD = "application/x-mp4-vtt";
                                                                                        }
                                                                                    } else {
                                                                                        strD = null;
                                                                                    }
                                                                                }
                                                                                if ("audio/eac3".equals(strD)) {
                                                                                    i21 = i2;
                                                                                    while (true) {
                                                                                        str19 = "ec+3";
                                                                                        if (i21 < arrayList7.size()) {
                                                                                            f fVar10 = (f) arrayList7.get(i21);
                                                                                            str26 = fVar10.f5868a;
                                                                                            String str713 = fVar10.f5869b;
                                                                                            arrayList8 = arrayList7;
                                                                                            if ("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str26)) {
                                                                                                i21++;
                                                                                                arrayList7 = arrayList8;
                                                                                            } else {
                                                                                                i21++;
                                                                                                arrayList7 = arrayList8;
                                                                                            }
                                                                                            strD = "audio/eac3-joc";
                                                                                        } else {
                                                                                            arrayList8 = arrayList7;
                                                                                            strD = "audio/eac3";
                                                                                        }
                                                                                    }
                                                                                    if (!"audio/eac3-joc".equals(strD)) {
                                                                                    }
                                                                                    i8 = i2;
                                                                                    i9 = i8;
                                                                                    while (i8 < arrayList25.size()) {
                                                                                        ArrayList arrayList312 = arrayList25;
                                                                                        fVar4 = (f) arrayList312.get(i8);
                                                                                        int i411 = i8;
                                                                                        if (!a.x("urn:mpeg:dash:role:2011", fVar4.f5868a)) {
                                                                                            str25 = fVar4.f5869b;
                                                                                            if (str25 == null) {
                                                                                                i20 = i2;
                                                                                            } else {
                                                                                                i20 = 2;
                                                                                            }
                                                                                            i9 |= i20;
                                                                                        }
                                                                                        i8 = i411 + 1;
                                                                                        arrayList25 = arrayList312;
                                                                                    }
                                                                                    arrayList9 = arrayList25;
                                                                                    String str714 = str18;
                                                                                    i10 = i2;
                                                                                    iM = i10;
                                                                                    while (i10 < arrayList9.size()) {
                                                                                        fVar3 = (f) arrayList9.get(i10);
                                                                                        int i412 = i10;
                                                                                        if (a.x("urn:mpeg:dash:role:2011", fVar3.f5868a)) {
                                                                                            iM |= m(fVar3.f5869b);
                                                                                        }
                                                                                        i10 = i412 + 1;
                                                                                    }
                                                                                    i11 = i2;
                                                                                    i12 = i11;
                                                                                    while (i11 < arrayList24.size()) {
                                                                                        ArrayList arrayList313 = arrayList24;
                                                                                        int i413 = i11;
                                                                                        fVar2 = (f) arrayList313.get(i11);
                                                                                        long j46 = j11;
                                                                                        str23 = fVar2.f5868a;
                                                                                        str24 = fVar2.f5869b;
                                                                                        if (a.x("urn:mpeg:dash:role:2011", str23)) {
                                                                                            iM2 = m(str24);
                                                                                        } else {
                                                                                            if (!a.x("urn:tva:metadata:cs:AudioPurposeCS:2007", fVar2.f5868a)) {
                                                                                                if (str24 == null) {
                                                                                                    switch (str24.hashCode()) {
                                                                                                        case 49:
                                                                                                            if (str24.equals("1")) {
                                                                                                                i19 = -1;
                                                                                                            } else {
                                                                                                                i19 = i2;
                                                                                                            }
                                                                                                            break;
                                                                                                        case 50:
                                                                                                            if (str24.equals("2")) {
                                                                                                                i19 = -1;
                                                                                                            } else {
                                                                                                                i19 = 1;
                                                                                                            }
                                                                                                            break;
                                                                                                        case 51:
                                                                                                            if (str24.equals("3")) {
                                                                                                                i19 = -1;
                                                                                                            } else {
                                                                                                                i19 = 2;
                                                                                                            }
                                                                                                            break;
                                                                                                        case 52:
                                                                                                            if (str24.equals("4")) {
                                                                                                                i19 = -1;
                                                                                                            } else {
                                                                                                                i19 = 3;
                                                                                                            }
                                                                                                            break;
                                                                                                        case 53:
                                                                                                        default:
                                                                                                            i19 = -1;
                                                                                                            break;
                                                                                                        case 54:
                                                                                                            if (str24.equals("6")) {
                                                                                                                i19 = -1;
                                                                                                            } else {
                                                                                                                i19 = 4;
                                                                                                            }
                                                                                                            break;
                                                                                                    }
                                                                                                    switch (i19) {
                                                                                                        case 0:
                                                                                                            iM2 = 512;
                                                                                                            break;
                                                                                                        case 1:
                                                                                                            iM2 = 2048;
                                                                                                            break;
                                                                                                        case 2:
                                                                                                            iM2 = 4;
                                                                                                            break;
                                                                                                        case 3:
                                                                                                            iM2 = 8;
                                                                                                            break;
                                                                                                        case 4:
                                                                                                            iM2 = 1;
                                                                                                            break;
                                                                                                        default:
                                                                                                            iM2 = i2;
                                                                                                            break;
                                                                                                    }
                                                                                                } else {
                                                                                                    iM2 = i2;
                                                                                                }
                                                                                            }
                                                                                            i11 = i413 + 1;
                                                                                            arrayList24 = arrayList313;
                                                                                            j11 = j46;
                                                                                        }
                                                                                        i12 |= iM2;
                                                                                        i11 = i413 + 1;
                                                                                        arrayList24 = arrayList313;
                                                                                        j11 = j46;
                                                                                    }
                                                                                    long j47 = j11;
                                                                                    arrayList10 = arrayList24;
                                                                                    int iN3 = iM | i12 | n(arrayList33) | n(arrayList8);
                                                                                    i13 = i2;
                                                                                    while (true) {
                                                                                        if (i13 < arrayList33.size()) {
                                                                                            fVar = (f) arrayList33.get(i13);
                                                                                            if (a.x("http://dashif.org/thumbnail_tile", fVar.f5868a)) {
                                                                                                int i414 = w.f4543a;
                                                                                                strArrSplit = str22.split("x", -1);
                                                                                                if (strArrSplit.length != 2) {
                                                                                                    continue;
                                                                                                } else {
                                                                                                    pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i2])), Integer.valueOf(Integer.parseInt(strArrSplit[1])));
                                                                                                }
                                                                                            } else {
                                                                                                int i415 = w.f4543a;
                                                                                                strArrSplit = str22.split("x", -1);
                                                                                                if (strArrSplit.length != 2) {
                                                                                                    continue;
                                                                                                } else {
                                                                                                    pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i2])), Integer.valueOf(Integer.parseInt(strArrSplit[1])));
                                                                                                }
                                                                                            }
                                                                                            i13++;
                                                                                        } else {
                                                                                            pairCreate = null;
                                                                                        }
                                                                                    }
                                                                                    c0135m = new C0135m();
                                                                                    c0135m.f4089a = str15;
                                                                                    c0135m.f4100l = C.m(str714);
                                                                                    c0135m.m = C.m(strD);
                                                                                    c0135m.f4098j = str19;
                                                                                    c0135m.f4097i = i37;
                                                                                    c0135m.f4093e = i9;
                                                                                    c0135m.f4094f = iN3;
                                                                                    String str715 = str70;
                                                                                    c0135m.f4092d = str715;
                                                                                    if (pairCreate != null) {
                                                                                        iIntValue = ((Integer) pairCreate.first).intValue();
                                                                                    } else {
                                                                                        iIntValue = -1;
                                                                                    }
                                                                                    c0135m.f4086I = iIntValue;
                                                                                    if (pairCreate != null) {
                                                                                        iIntValue2 = ((Integer) pairCreate.second).intValue();
                                                                                    } else {
                                                                                        iIntValue2 = -1;
                                                                                    }
                                                                                    c0135m.f4087J = iIntValue2;
                                                                                    if (C.l(strD)) {
                                                                                        c0135m.f4107t = i38;
                                                                                        c0135m.f4108u = i5;
                                                                                        c0135m.f4109v = fJ2;
                                                                                    } else {
                                                                                        i14 = i5;
                                                                                        if (C.i(strD)) {
                                                                                            c0135m.f4079B = i6;
                                                                                            c0135m.f4080C = i40;
                                                                                        } else if (C.k(strD)) {
                                                                                            if ("application/cea-608".equals(strD)) {
                                                                                                i17 = i2;
                                                                                                while (true) {
                                                                                                    if (i17 < arrayList10.size()) {
                                                                                                        f fVar11 = (f) arrayList10.get(i17);
                                                                                                        str21 = fVar11.f5868a;
                                                                                                        String str716 = fVar11.f5869b;
                                                                                                        if (!"urn:scte:dash:cc:cea-608:2015".equals(str21)) {
                                                                                                        }
                                                                                                        i17++;
                                                                                                    } else {
                                                                                                        i16 = -1;
                                                                                                    }
                                                                                                }
                                                                                            } else if ("application/cea-708".equals(strD)) {
                                                                                                i15 = i2;
                                                                                                while (true) {
                                                                                                    if (i15 < arrayList10.size()) {
                                                                                                        f fVar12 = (f) arrayList10.get(i15);
                                                                                                        str20 = fVar12.f5868a;
                                                                                                        String str82 = fVar12.f5869b;
                                                                                                        if (!"urn:scte:dash:cc:cea-708:2015".equals(str20)) {
                                                                                                        }
                                                                                                        i15++;
                                                                                                    } else {
                                                                                                        i16 = -1;
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                i16 = -1;
                                                                                            }
                                                                                            c0135m.f4084G = i16;
                                                                                        } else if (C.j(strD)) {
                                                                                            c0135m.f4107t = i38;
                                                                                            c0135m.f4108u = i14;
                                                                                        }
                                                                                    }
                                                                                    C0136n c0136n4 = new C0136n(c0135m);
                                                                                    if (sVarR != null) {
                                                                                        rVar = sVarR;
                                                                                    } else {
                                                                                        rVar = new r(null, 1L, 0L, 0L, 0L);
                                                                                    }
                                                                                    if (arrayList35.isEmpty()) {
                                                                                        arrayList11 = arrayList35;
                                                                                    } else {
                                                                                        arrayList11 = arrayList30;
                                                                                    }
                                                                                    d dVar3 = new d(c0136n4, arrayList11, rVar, str17, arrayList6, arrayList32, arrayList33, arrayList8);
                                                                                    iH = C.h(c0136n4.f4139n);
                                                                                    i18 = i3;
                                                                                    if (i18 == -1) {
                                                                                        i18 = iH;
                                                                                    } else if (iH != -1) {
                                                                                        if (i18 == iH) {
                                                                                            z5 = 1;
                                                                                        } else {
                                                                                            z5 = i2;
                                                                                        }
                                                                                        k.g(z5);
                                                                                    }
                                                                                    ArrayList arrayList42 = arrayList28;
                                                                                    arrayList42.add(dVar3);
                                                                                    str54 = str715;
                                                                                    arrayList5 = arrayList10;
                                                                                    arrayList25 = arrayList9;
                                                                                    arrayList28 = arrayList42;
                                                                                    i35 = i18;
                                                                                    j6 = j47;
                                                                                    arrayList23 = arrayList23;
                                                                                    str9 = str62;
                                                                                    str49 = str13;
                                                                                    str48 = str12;
                                                                                } else {
                                                                                    arrayList8 = arrayList7;
                                                                                }
                                                                                str19 = str68;
                                                                                i8 = i2;
                                                                                i9 = i8;
                                                                                while (i8 < arrayList25.size()) {
                                                                                    ArrayList arrayList314 = arrayList25;
                                                                                    fVar4 = (f) arrayList314.get(i8);
                                                                                    int i416 = i8;
                                                                                    if (!a.x("urn:mpeg:dash:role:2011", fVar4.f5868a)) {
                                                                                        str25 = fVar4.f5869b;
                                                                                        if (str25 == null) {
                                                                                            i20 = i2;
                                                                                        } else {
                                                                                            i20 = 2;
                                                                                        }
                                                                                        i9 |= i20;
                                                                                    }
                                                                                    i8 = i416 + 1;
                                                                                    arrayList25 = arrayList314;
                                                                                }
                                                                                arrayList9 = arrayList25;
                                                                                String str717 = str18;
                                                                                i10 = i2;
                                                                                iM = i10;
                                                                                while (i10 < arrayList9.size()) {
                                                                                    fVar3 = (f) arrayList9.get(i10);
                                                                                    int i417 = i10;
                                                                                    if (a.x("urn:mpeg:dash:role:2011", fVar3.f5868a)) {
                                                                                        iM |= m(fVar3.f5869b);
                                                                                    }
                                                                                    i10 = i417 + 1;
                                                                                }
                                                                                i11 = i2;
                                                                                i12 = i11;
                                                                                while (i11 < arrayList24.size()) {
                                                                                    ArrayList arrayList315 = arrayList24;
                                                                                    int i418 = i11;
                                                                                    fVar2 = (f) arrayList315.get(i11);
                                                                                    long j48 = j11;
                                                                                    str23 = fVar2.f5868a;
                                                                                    str24 = fVar2.f5869b;
                                                                                    if (a.x("urn:mpeg:dash:role:2011", str23)) {
                                                                                        iM2 = m(str24);
                                                                                    } else {
                                                                                        if (!a.x("urn:tva:metadata:cs:AudioPurposeCS:2007", fVar2.f5868a)) {
                                                                                            if (str24 == null) {
                                                                                                switch (str24.hashCode()) {
                                                                                                    case 49:
                                                                                                        if (str24.equals("1")) {
                                                                                                            i19 = -1;
                                                                                                        } else {
                                                                                                            i19 = i2;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 50:
                                                                                                        if (str24.equals("2")) {
                                                                                                            i19 = -1;
                                                                                                        } else {
                                                                                                            i19 = 1;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 51:
                                                                                                        if (str24.equals("3")) {
                                                                                                            i19 = -1;
                                                                                                        } else {
                                                                                                            i19 = 2;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 52:
                                                                                                        if (str24.equals("4")) {
                                                                                                            i19 = -1;
                                                                                                        } else {
                                                                                                            i19 = 3;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 53:
                                                                                                    default:
                                                                                                        i19 = -1;
                                                                                                        break;
                                                                                                    case 54:
                                                                                                        if (str24.equals("6")) {
                                                                                                            i19 = -1;
                                                                                                        } else {
                                                                                                            i19 = 4;
                                                                                                        }
                                                                                                        break;
                                                                                                }
                                                                                                switch (i19) {
                                                                                                    case 0:
                                                                                                        iM2 = 512;
                                                                                                        break;
                                                                                                    case 1:
                                                                                                        iM2 = 2048;
                                                                                                        break;
                                                                                                    case 2:
                                                                                                        iM2 = 4;
                                                                                                        break;
                                                                                                    case 3:
                                                                                                        iM2 = 8;
                                                                                                        break;
                                                                                                    case 4:
                                                                                                        iM2 = 1;
                                                                                                        break;
                                                                                                    default:
                                                                                                        iM2 = i2;
                                                                                                        break;
                                                                                                }
                                                                                            } else {
                                                                                                iM2 = i2;
                                                                                            }
                                                                                        }
                                                                                        i11 = i418 + 1;
                                                                                        arrayList24 = arrayList315;
                                                                                        j11 = j48;
                                                                                    }
                                                                                    i12 |= iM2;
                                                                                    i11 = i418 + 1;
                                                                                    arrayList24 = arrayList315;
                                                                                    j11 = j48;
                                                                                }
                                                                                long j49 = j11;
                                                                                arrayList10 = arrayList24;
                                                                                int iN4 = iM | i12 | n(arrayList33) | n(arrayList8);
                                                                                i13 = i2;
                                                                                while (true) {
                                                                                    if (i13 < arrayList33.size()) {
                                                                                        fVar = (f) arrayList33.get(i13);
                                                                                        if (a.x("http://dashif.org/thumbnail_tile", fVar.f5868a)) {
                                                                                            int i419 = w.f4543a;
                                                                                            strArrSplit = str22.split("x", -1);
                                                                                            if (strArrSplit.length != 2) {
                                                                                                continue;
                                                                                            } else {
                                                                                                pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i2])), Integer.valueOf(Integer.parseInt(strArrSplit[1])));
                                                                                            }
                                                                                        } else {
                                                                                            int i4110 = w.f4543a;
                                                                                            strArrSplit = str22.split("x", -1);
                                                                                            if (strArrSplit.length != 2) {
                                                                                                continue;
                                                                                            } else {
                                                                                                pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i2])), Integer.valueOf(Integer.parseInt(strArrSplit[1])));
                                                                                            }
                                                                                        }
                                                                                        i13++;
                                                                                    } else {
                                                                                        pairCreate = null;
                                                                                    }
                                                                                }
                                                                                c0135m = new C0135m();
                                                                                c0135m.f4089a = str15;
                                                                                c0135m.f4100l = C.m(str717);
                                                                                c0135m.m = C.m(strD);
                                                                                c0135m.f4098j = str19;
                                                                                c0135m.f4097i = i37;
                                                                                c0135m.f4093e = i9;
                                                                                c0135m.f4094f = iN4;
                                                                                String str718 = str70;
                                                                                c0135m.f4092d = str718;
                                                                                if (pairCreate != null) {
                                                                                    iIntValue = ((Integer) pairCreate.first).intValue();
                                                                                } else {
                                                                                    iIntValue = -1;
                                                                                }
                                                                                c0135m.f4086I = iIntValue;
                                                                                if (pairCreate != null) {
                                                                                    iIntValue2 = ((Integer) pairCreate.second).intValue();
                                                                                } else {
                                                                                    iIntValue2 = -1;
                                                                                }
                                                                                c0135m.f4087J = iIntValue2;
                                                                                if (C.l(strD)) {
                                                                                    c0135m.f4107t = i38;
                                                                                    c0135m.f4108u = i5;
                                                                                    c0135m.f4109v = fJ2;
                                                                                } else {
                                                                                    i14 = i5;
                                                                                    if (C.i(strD)) {
                                                                                        c0135m.f4079B = i6;
                                                                                        c0135m.f4080C = i40;
                                                                                    } else if (C.k(strD)) {
                                                                                        if ("application/cea-608".equals(strD)) {
                                                                                            i17 = i2;
                                                                                            while (true) {
                                                                                                if (i17 < arrayList10.size()) {
                                                                                                    f fVar13 = (f) arrayList10.get(i17);
                                                                                                    str21 = fVar13.f5868a;
                                                                                                    String str719 = fVar13.f5869b;
                                                                                                    if (!"urn:scte:dash:cc:cea-608:2015".equals(str21)) {
                                                                                                    }
                                                                                                    i17++;
                                                                                                } else {
                                                                                                    i16 = -1;
                                                                                                }
                                                                                            }
                                                                                        } else if ("application/cea-708".equals(strD)) {
                                                                                            i15 = i2;
                                                                                            while (true) {
                                                                                                if (i15 < arrayList10.size()) {
                                                                                                    f fVar14 = (f) arrayList10.get(i15);
                                                                                                    str20 = fVar14.f5868a;
                                                                                                    String str83 = fVar14.f5869b;
                                                                                                    if (!"urn:scte:dash:cc:cea-708:2015".equals(str20)) {
                                                                                                    }
                                                                                                    i15++;
                                                                                                } else {
                                                                                                    i16 = -1;
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            i16 = -1;
                                                                                        }
                                                                                        c0135m.f4084G = i16;
                                                                                    } else if (C.j(strD)) {
                                                                                        c0135m.f4107t = i38;
                                                                                        c0135m.f4108u = i14;
                                                                                    }
                                                                                }
                                                                                C0136n c0136n5 = new C0136n(c0135m);
                                                                                if (sVarR != null) {
                                                                                    rVar = sVarR;
                                                                                } else {
                                                                                    rVar = new r(null, 1L, 0L, 0L, 0L);
                                                                                }
                                                                                if (arrayList35.isEmpty()) {
                                                                                    arrayList11 = arrayList35;
                                                                                } else {
                                                                                    arrayList11 = arrayList30;
                                                                                }
                                                                                d dVar4 = new d(c0136n5, arrayList11, rVar, str17, arrayList6, arrayList32, arrayList33, arrayList8);
                                                                                iH = C.h(c0136n5.f4139n);
                                                                                i18 = i3;
                                                                                if (i18 == -1) {
                                                                                    i18 = iH;
                                                                                } else if (iH != -1) {
                                                                                    if (i18 == iH) {
                                                                                        z5 = 1;
                                                                                    } else {
                                                                                        z5 = i2;
                                                                                    }
                                                                                    k.g(z5);
                                                                                }
                                                                                ArrayList arrayList43 = arrayList28;
                                                                                arrayList43.add(dVar4);
                                                                                str54 = str718;
                                                                                arrayList5 = arrayList10;
                                                                                arrayList25 = arrayList9;
                                                                                arrayList28 = arrayList43;
                                                                                i35 = i18;
                                                                                j6 = j49;
                                                                                arrayList23 = arrayList23;
                                                                                str9 = str62;
                                                                                str49 = str13;
                                                                                str48 = str12;
                                                                            } else {
                                                                                long j410 = j11;
                                                                                arrayList34 = arrayList7;
                                                                                iC2 = i6;
                                                                                str60 = str60;
                                                                                jD4 = j12;
                                                                                str61 = str61;
                                                                                arrayList31 = arrayList6;
                                                                                str65 = str14;
                                                                                str63 = str16;
                                                                                arrayList35 = arrayList35;
                                                                                arrayList15 = arrayList15;
                                                                                arrayList16 = arrayList16;
                                                                                arrayList3 = arrayList3;
                                                                                str8 = str8;
                                                                                arrayList27 = arrayList4;
                                                                                j34 = j13;
                                                                                arrayList29 = arrayList29;
                                                                                jI7 = j410;
                                                                                str52 = str52;
                                                                                str71 = str17;
                                                                                str32 = str32;
                                                                                arrayList30 = arrayList30;
                                                                                arrayList19 = arrayList19;
                                                                                arrayList22 = arrayList22;
                                                                                arrayList23 = arrayList23;
                                                                                arrayList28 = arrayList28;
                                                                                str70 = str70;
                                                                                attributeValue21 = str15;
                                                                                i37 = i37;
                                                                                i40 = i40;
                                                                                str62 = str62;
                                                                                str49 = str13;
                                                                                str48 = str12;
                                                                                str45 = str45;
                                                                                str46 = str46;
                                                                                str51 = str51;
                                                                                sVarO = sVarR;
                                                                                str55 = str55;
                                                                                str43 = str7;
                                                                                str53 = str53;
                                                                                arrayList18 = arrayList18;
                                                                                long j411 = j9;
                                                                                arrayList24 = arrayList24;
                                                                                z3 = z3;
                                                                                str58 = str58;
                                                                                j27 = j8;
                                                                                str47 = str47;
                                                                                arrayList21 = arrayList21;
                                                                                j26 = j411;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        String str84 = str33;
                                                                        String str85 = str54;
                                                                        arrayList22 = arrayList22;
                                                                        str32 = str32;
                                                                        ArrayList arrayList44 = arrayList24;
                                                                        arrayList26 = arrayList26;
                                                                        str44 = str44;
                                                                        arrayList18 = arrayList18;
                                                                        arrayList19 = arrayList19;
                                                                        str7 = str43;
                                                                        str45 = str45;
                                                                        str46 = str46;
                                                                        arrayList21 = arrayList21;
                                                                        str47 = str47;
                                                                        ArrayList arrayList45 = arrayList23;
                                                                        String str86 = str48;
                                                                        String str87 = str49;
                                                                        f5 = f5;
                                                                        str53 = str53;
                                                                        str51 = str51;
                                                                        arrayList29 = arrayList29;
                                                                        arrayList4 = arrayList27;
                                                                        j8 = j27;
                                                                        str8 = str50;
                                                                        ArrayList arrayList46 = arrayList28;
                                                                        long j50 = jI7;
                                                                        arrayList16 = arrayList16;
                                                                        arrayList15 = arrayList15;
                                                                        long j51 = j26;
                                                                        arrayList3 = arrayList3;
                                                                        z3 = z3;
                                                                        j9 = j51;
                                                                        if (k.q(xmlPullParser, str87)) {
                                                                            sVarR3 = o(xmlPullParser, (r) sVarR3);
                                                                            str54 = str85;
                                                                            arrayList5 = arrayList44;
                                                                            arrayList28 = arrayList46;
                                                                            i35 = i3;
                                                                            j6 = j50;
                                                                            jD3 = jD3;
                                                                            arrayList23 = arrayList45;
                                                                            str9 = str84;
                                                                            str48 = str86;
                                                                            str10 = str45;
                                                                            str43 = str7;
                                                                            str49 = str87;
                                                                        } else {
                                                                            str48 = str86;
                                                                            if (k.q(xmlPullParser, str48)) {
                                                                                long jD7 = d(xmlPullParser, j30);
                                                                                str54 = str85;
                                                                                arrayList5 = arrayList44;
                                                                                arrayList28 = arrayList46;
                                                                                sVarR3 = p(xmlPullParser, (o) sVarR3, j8, j50, jD3, jD7, j9);
                                                                                j9 = j9;
                                                                                j6 = j50;
                                                                                j8 = j8;
                                                                                j30 = jD7;
                                                                                i35 = i3;
                                                                                str49 = str87;
                                                                                arrayList23 = arrayList45;
                                                                                str9 = str84;
                                                                            } else {
                                                                                str54 = str85;
                                                                                arrayList5 = arrayList44;
                                                                                arrayList28 = arrayList46;
                                                                                j6 = j50;
                                                                                j10 = j30;
                                                                                if (k.q(xmlPullParser, str7)) {
                                                                                    long jD8 = d(xmlPullParser, j10);
                                                                                    str43 = str7;
                                                                                    str49 = str87;
                                                                                    sVarR3 = r(xmlPullParser, (p) sVarR3, arrayList4, j8, j6, jD3, jD8, j9);
                                                                                    j8 = j8;
                                                                                    j30 = jD8;
                                                                                    i35 = i3;
                                                                                    arrayList23 = arrayList45;
                                                                                    str9 = str84;
                                                                                } else {
                                                                                    str43 = str7;
                                                                                    i3 = i3;
                                                                                    str49 = str87;
                                                                                    if (k.q(xmlPullParser, "InbandEventStream")) {
                                                                                        arrayList23 = arrayList45;
                                                                                        arrayList23.add(h(xmlPullParser, "InbandEventStream"));
                                                                                        arrayList4 = arrayList4;
                                                                                        j8 = j8;
                                                                                        str9 = str84;
                                                                                    } else {
                                                                                        arrayList23 = arrayList45;
                                                                                        if (k.q(xmlPullParser, "Label")) {
                                                                                            arrayList4 = arrayList4;
                                                                                            j8 = j8;
                                                                                            str9 = str84;
                                                                                            String attributeValue28 = xmlPullParser.getAttributeValue(null, str9);
                                                                                            String str88 = "";
                                                                                            while (true) {
                                                                                                xmlPullParser.next();
                                                                                                String str89 = str88;
                                                                                                if (xmlPullParser.getEventType() == 4) {
                                                                                                    text = xmlPullParser.getText();
                                                                                                } else {
                                                                                                    b(xmlPullParser);
                                                                                                    text = str89;
                                                                                                }
                                                                                                if (k.p(xmlPullParser, "Label")) {
                                                                                                    arrayList21.add(new C0137o(attributeValue28, text));
                                                                                                } else {
                                                                                                    str88 = text;
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            arrayList4 = arrayList4;
                                                                                            j8 = j8;
                                                                                            str9 = str84;
                                                                                            if (xmlPullParser.getEventType() == 2) {
                                                                                                b(xmlPullParser);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    j30 = j10;
                                                                                    i35 = i3;
                                                                                }
                                                                                str10 = str45;
                                                                            }
                                                                        }
                                                                    }
                                                                    str10 = str45;
                                                                    str43 = str7;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    arrayList25 = arrayList25;
                                                    arrayList26 = arrayList26;
                                                    str44 = str44;
                                                    arrayList18 = arrayList18;
                                                    arrayList19 = arrayList19;
                                                    str43 = str43;
                                                    str45 = str45;
                                                    str46 = str46;
                                                    arrayList21 = arrayList21;
                                                    str47 = str47;
                                                    arrayList23 = arrayList23;
                                                    str48 = str48;
                                                    str49 = str49;
                                                    f5 = f5;
                                                    arrayList28 = arrayList28;
                                                    str53 = str53;
                                                    str51 = str51;
                                                    arrayList29 = arrayList29;
                                                    arrayList4 = arrayList27;
                                                    j8 = j27;
                                                    str8 = str50;
                                                    j10 = j30;
                                                    str9 = str33;
                                                    long j310 = j26;
                                                    arrayList3 = arrayList3;
                                                    z3 = z3;
                                                    j6 = jI7;
                                                    arrayList16 = arrayList16;
                                                    arrayList5 = arrayList24;
                                                    arrayList15 = arrayList15;
                                                    j9 = j310;
                                                    j30 = j10;
                                                    i35 = i3;
                                                    str10 = str45;
                                                }
                                                if (k.p(xmlPullParser, str10)) {
                                                    arrayList12 = new ArrayList(arrayList28.size());
                                                    i23 = i2;
                                                    while (i23 < arrayList28.size()) {
                                                        d dVar5 = (d) arrayList28.get(i23);
                                                        c0135mA = dVar5.f5858a.a();
                                                        str27 = str47;
                                                        if (str27 == null && arrayList21.isEmpty()) {
                                                            c0135mA.f4090b = str27;
                                                        } else {
                                                            c0135mA.f4091c = I.j(arrayList21);
                                                        }
                                                        str28 = dVar5.f5861d;
                                                        if (str28 == null) {
                                                            str28 = str56;
                                                        }
                                                        arrayList13 = dVar5.f5862e;
                                                        ArrayList arrayList47 = arrayList22;
                                                        arrayList13.addAll(arrayList47);
                                                        if (arrayList13.isEmpty()) {
                                                            str47 = str27;
                                                            str29 = str9;
                                                            j14 = j9;
                                                        } else {
                                                            i25 = i2;
                                                            while (true) {
                                                                if (i25 < arrayList13.size()) {
                                                                    c0132j4 = (C0132j) arrayList13.get(i25);
                                                                    str47 = str27;
                                                                    if (AbstractC0127e.f4058c.equals(c0132j4.f4071k) || (str30 = c0132j4.f4072l) == null) {
                                                                        i25++;
                                                                        str27 = str47;
                                                                    } else {
                                                                        arrayList13.remove(i25);
                                                                    }
                                                                } else {
                                                                    str47 = str27;
                                                                    str30 = null;
                                                                }
                                                            }
                                                            if (str30 != null) {
                                                                i26 = i2;
                                                                while (i26 < arrayList13.size()) {
                                                                    c0132j = (C0132j) arrayList13.get(i26);
                                                                    String str90 = str9;
                                                                    if (!AbstractC0127e.f4057b.equals(c0132j.f4071k) && c0132j.f4072l == null) {
                                                                        arrayList13.set(i26, new C0132j(AbstractC0127e.f4058c, str30, c0132j.m, c0132j.f4073n));
                                                                    }
                                                                    i26++;
                                                                    j9 = j9;
                                                                    str9 = str90;
                                                                }
                                                            }
                                                            str29 = str9;
                                                            j14 = j9;
                                                            for (size = arrayList13.size() - 1; size >= 0; size--) {
                                                                c0132j2 = (C0132j) arrayList13.get(size);
                                                                if (c0132j2.f4073n != null) {
                                                                    for (i27 = i2; i27 < arrayList13.size(); i27++) {
                                                                        c0132j3 = (C0132j) arrayList13.get(i27);
                                                                        if (c0132j3.f4073n == null && c0132j2.f4073n == null) {
                                                                            UUID uuid = c0132j2.f4071k;
                                                                            c0132j3.getClass();
                                                                            UUID uuid2 = AbstractC0127e.f4056a;
                                                                            UUID uuid3 = c0132j3.f4071k;
                                                                            if (((uuid2.equals(uuid3) || uuid.equals(uuid3)) ? 1 : i2) != 0) {
                                                                                arrayList13.remove(size);
                                                                                break;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            c0135mA.f4104q = new C0133k(str28, arrayList13);
                                                        }
                                                        arrayList14 = dVar5.f5863f;
                                                        arrayList14.addAll(arrayList23);
                                                        c0136n = new C0136n(c0135mA);
                                                        i24 = dVar5.f5859b;
                                                        sVar = dVar5.f5860c;
                                                        if (sVar instanceof r) {
                                                            kVar = new l(c0136n, i24, (r) sVar, arrayList14);
                                                        } else {
                                                            if (sVar instanceof n) {
                                                                throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
                                                            }
                                                            kVar = new k(c0136n, i24, (n) sVar, arrayList14);
                                                        }
                                                        arrayList12.add(kVar);
                                                        i23++;
                                                        arrayList22 = arrayList47;
                                                        j9 = j14;
                                                        j6 = j6;
                                                        str9 = str29;
                                                    }
                                                    str2 = str9;
                                                    z4 = true;
                                                    ArrayList arrayList48 = arrayList18;
                                                    arrayList48.add(new a(j29, i35, arrayList12, arrayList5, arrayList26, arrayList4));
                                                    arrayList18 = arrayList48;
                                                    j3 = j9;
                                                    j5 = j8;
                                                    arrayList19 = arrayList19;
                                                    str3 = str46;
                                                    str4 = str51;
                                                } else {
                                                    long j52 = j9;
                                                    int i50 = i35;
                                                    str45 = str10;
                                                    i35 = i50;
                                                    arrayList23 = arrayList23;
                                                    str33 = str9;
                                                    arrayList28 = arrayList28;
                                                    str49 = str49;
                                                    arrayList15 = arrayList15;
                                                    z3 = z3;
                                                    str50 = str8;
                                                    str53 = str53;
                                                    arrayList27 = arrayList4;
                                                    arrayList24 = arrayList5;
                                                    j27 = j8;
                                                    arrayList29 = arrayList29;
                                                    str44 = str44;
                                                    f5 = f5;
                                                    arrayList26 = arrayList26;
                                                    str32 = str32;
                                                    arrayList18 = arrayList18;
                                                    arrayList19 = arrayList19;
                                                    str47 = str47;
                                                    arrayList21 = arrayList21;
                                                    arrayList22 = arrayList22;
                                                    str46 = str46;
                                                    str51 = str51;
                                                    str43 = str43;
                                                    str48 = str48;
                                                    arrayList16 = arrayList16;
                                                    arrayList25 = arrayList25;
                                                    jI7 = j6;
                                                    arrayList3 = arrayList3;
                                                    j26 = j52;
                                                    str54 = str54;
                                                }
                                            }
                                            str10 = str45;
                                            str54 = str54;
                                            jD3 = jD3;
                                            arrayList29 = arrayList29;
                                            arrayList4 = arrayList27;
                                            j8 = j27;
                                            str8 = str50;
                                            str9 = str33;
                                            long j311 = j26;
                                            arrayList3 = arrayList3;
                                            z3 = z3;
                                            j6 = jI7;
                                            arrayList16 = arrayList16;
                                            arrayList5 = arrayList24;
                                            arrayList15 = arrayList15;
                                            j9 = j311;
                                            if (k.p(xmlPullParser, str10)) {
                                                arrayList12 = new ArrayList(arrayList28.size());
                                                i23 = i2;
                                                while (i23 < arrayList28.size()) {
                                                    d dVar6 = (d) arrayList28.get(i23);
                                                    c0135mA = dVar6.f5858a.a();
                                                    str27 = str47;
                                                    if (str27 == null) {
                                                        c0135mA.f4091c = I.j(arrayList21);
                                                    } else {
                                                        c0135mA.f4091c = I.j(arrayList21);
                                                    }
                                                    str28 = dVar6.f5861d;
                                                    if (str28 == null) {
                                                        str28 = str56;
                                                    }
                                                    arrayList13 = dVar6.f5862e;
                                                    ArrayList arrayList49 = arrayList22;
                                                    arrayList13.addAll(arrayList49);
                                                    if (arrayList13.isEmpty()) {
                                                        i25 = i2;
                                                        while (true) {
                                                            if (i25 < arrayList13.size()) {
                                                                c0132j4 = (C0132j) arrayList13.get(i25);
                                                                str47 = str27;
                                                                if (AbstractC0127e.f4058c.equals(c0132j4.f4071k)) {
                                                                }
                                                                i25++;
                                                                str27 = str47;
                                                            } else {
                                                                str47 = str27;
                                                                str30 = null;
                                                            }
                                                        }
                                                        if (str30 != null) {
                                                            i26 = i2;
                                                            while (i26 < arrayList13.size()) {
                                                                c0132j = (C0132j) arrayList13.get(i26);
                                                                String str91 = str9;
                                                                if (!AbstractC0127e.f4057b.equals(c0132j.f4071k)) {
                                                                }
                                                                i26++;
                                                                j9 = j9;
                                                                str9 = str91;
                                                            }
                                                        }
                                                        str29 = str9;
                                                        j14 = j9;
                                                        while (size >= 0) {
                                                            c0132j2 = (C0132j) arrayList13.get(size);
                                                            if (c0132j2.f4073n != null) {
                                                                while (i27 < arrayList13.size()) {
                                                                    c0132j3 = (C0132j) arrayList13.get(i27);
                                                                    if (c0132j3.f4073n == null) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        c0135mA.f4104q = new C0133k(str28, arrayList13);
                                                    } else {
                                                        str47 = str27;
                                                        str29 = str9;
                                                        j14 = j9;
                                                    }
                                                    arrayList14 = dVar6.f5863f;
                                                    arrayList14.addAll(arrayList23);
                                                    c0136n = new C0136n(c0135mA);
                                                    i24 = dVar6.f5859b;
                                                    sVar = dVar6.f5860c;
                                                    if (sVar instanceof r) {
                                                        kVar = new l(c0136n, i24, (r) sVar, arrayList14);
                                                    } else {
                                                        if (sVar instanceof n) {
                                                            throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
                                                        }
                                                        kVar = new k(c0136n, i24, (n) sVar, arrayList14);
                                                    }
                                                    arrayList12.add(kVar);
                                                    i23++;
                                                    arrayList22 = arrayList49;
                                                    j9 = j14;
                                                    j6 = j6;
                                                    str9 = str29;
                                                }
                                                str2 = str9;
                                                z4 = true;
                                                ArrayList arrayList410 = arrayList18;
                                                arrayList410.add(new a(j29, i35, arrayList12, arrayList5, arrayList26, arrayList4));
                                                arrayList18 = arrayList410;
                                                j3 = j9;
                                                j5 = j8;
                                                arrayList19 = arrayList19;
                                                str3 = str46;
                                                str4 = str51;
                                            } else {
                                                long j53 = j9;
                                                int i51 = i35;
                                                str45 = str10;
                                                i35 = i51;
                                                arrayList23 = arrayList23;
                                                str33 = str9;
                                                arrayList28 = arrayList28;
                                                str49 = str49;
                                                arrayList15 = arrayList15;
                                                z3 = z3;
                                                str50 = str8;
                                                str53 = str53;
                                                arrayList27 = arrayList4;
                                                arrayList24 = arrayList5;
                                                j27 = j8;
                                                arrayList29 = arrayList29;
                                                str44 = str44;
                                                f5 = f5;
                                                arrayList26 = arrayList26;
                                                str32 = str32;
                                                arrayList18 = arrayList18;
                                                arrayList19 = arrayList19;
                                                str47 = str47;
                                                arrayList21 = arrayList21;
                                                arrayList22 = arrayList22;
                                                str46 = str46;
                                                str51 = str51;
                                                str43 = str43;
                                                str48 = str48;
                                                arrayList16 = arrayList16;
                                                arrayList25 = arrayList25;
                                                jI7 = j6;
                                                arrayList3 = arrayList3;
                                                j26 = j53;
                                                str54 = str54;
                                            }
                                        }
                                    } else {
                                        arrayList = arrayList17;
                                        str2 = str33;
                                        String str92 = str40;
                                        j16 = j16;
                                        str32 = str32;
                                        String str93 = str41;
                                        arrayList2 = arrayList20;
                                        long j54 = jI7;
                                        long j55 = j26;
                                        long j56 = j27;
                                        ArrayList arrayList50 = arrayList19;
                                        z4 = true;
                                        arrayList16 = arrayList16;
                                        z3 = z3;
                                        arrayList15 = arrayList15;
                                        ArrayList arrayList51 = arrayList18;
                                        if (k.q(xmlPullParser, "EventStream")) {
                                            String attributeValue29 = xmlPullParser.getAttributeValue(null, str);
                                            String str94 = attributeValue29 == null ? "" : attributeValue29;
                                            str42 = str42;
                                            String attributeValue30 = xmlPullParser.getAttributeValue(null, str42);
                                            String str95 = attributeValue30 == null ? "" : attributeValue30;
                                            String attributeValue31 = xmlPullParser.getAttributeValue(null, "timescale");
                                            long j57 = attributeValue31 == null ? 1L : Long.parseLong(attributeValue31);
                                            String attributeValue32 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
                                            long j58 = attributeValue32 == null ? 0L : Long.parseLong(attributeValue32);
                                            ArrayList arrayList52 = new ArrayList();
                                            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream(512);
                                            while (true) {
                                                xmlPullParser.next();
                                                if (k.q(xmlPullParser, "Event")) {
                                                    str6 = str92;
                                                    String attributeValue33 = xmlPullParser.getAttributeValue(null, str6);
                                                    long j59 = attributeValue33 == null ? 0L : Long.parseLong(attributeValue33);
                                                    str5 = str93;
                                                    String attributeValue34 = xmlPullParser.getAttributeValue(null, str5);
                                                    long j60 = attributeValue34 == null ? -9223372036854775807L : Long.parseLong(attributeValue34);
                                                    String attributeValue35 = xmlPullParser.getAttributeValue(null, "presentationTime");
                                                    long j61 = attributeValue35 == null ? 0L : Long.parseLong(attributeValue35);
                                                    int i52 = w.f4543a;
                                                    RoundingMode roundingMode = RoundingMode.DOWN;
                                                    long jR = w.R(j60, 1000L, j57, roundingMode);
                                                    long jR2 = w.R(j61 - j58, 1000000L, j57, roundingMode);
                                                    String attributeValue36 = xmlPullParser.getAttributeValue(null, "messageData");
                                                    if (attributeValue36 == null) {
                                                        attributeValue36 = null;
                                                    }
                                                    byteArrayOutputStream3.reset();
                                                    XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                                                    xmlSerializerNewSerializer.setOutput(byteArrayOutputStream3, StandardCharsets.UTF_8.name());
                                                    xmlPullParser.nextToken();
                                                    while (!k.p(xmlPullParser, "Event")) {
                                                        switch (xmlPullParser.getEventType()) {
                                                            case 0:
                                                                j58 = j58;
                                                                byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                xmlSerializerNewSerializer.startDocument(null, Boolean.FALSE);
                                                                break;
                                                            case 1:
                                                                j58 = j58;
                                                                byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                xmlSerializerNewSerializer.endDocument();
                                                                break;
                                                            case 2:
                                                                xmlSerializerNewSerializer.startTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                                                                int i53 = i2;
                                                                while (i53 < xmlPullParser.getAttributeCount()) {
                                                                    xmlSerializerNewSerializer.attribute(xmlPullParser.getAttributeNamespace(i53), xmlPullParser.getAttributeName(i53), xmlPullParser.getAttributeValue(i53));
                                                                    i53++;
                                                                    byteArrayOutputStream3 = byteArrayOutputStream3;
                                                                }
                                                                byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                break;
                                                            case 3:
                                                                xmlSerializerNewSerializer.endTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                                                                byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                break;
                                                            case 4:
                                                                xmlSerializerNewSerializer.text(xmlPullParser.getText());
                                                                byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                break;
                                                            case 5:
                                                                xmlSerializerNewSerializer.cdsect(xmlPullParser.getText());
                                                                byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                break;
                                                            case 6:
                                                                xmlSerializerNewSerializer.entityRef(xmlPullParser.getText());
                                                                byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                break;
                                                            case 7:
                                                                xmlSerializerNewSerializer.ignorableWhitespace(xmlPullParser.getText());
                                                                byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                break;
                                                            case 8:
                                                                xmlSerializerNewSerializer.processingInstruction(xmlPullParser.getText());
                                                                byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                break;
                                                            case 9:
                                                                xmlSerializerNewSerializer.comment(xmlPullParser.getText());
                                                                byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                break;
                                                            case 10:
                                                                xmlSerializerNewSerializer.docdecl(xmlPullParser.getText());
                                                                byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                break;
                                                            default:
                                                                byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                break;
                                                        }
                                                        xmlPullParser.nextToken();
                                                        byteArrayOutputStream3 = byteArrayOutputStream2;
                                                        j58 = j58;
                                                    }
                                                    j7 = j58;
                                                    byteArrayOutputStream = byteArrayOutputStream3;
                                                    xmlSerializerNewSerializer.flush();
                                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                                    Long lValueOf = Long.valueOf(jR2);
                                                    if (attributeValue36 != null) {
                                                        byteArray = attributeValue36.getBytes(StandardCharsets.UTF_8);
                                                    }
                                                    arrayList52.add(Pair.create(lValueOf, new p011e0.a(str94, str95, jR, j59, byteArray)));
                                                } else {
                                                    byteArrayOutputStream = byteArrayOutputStream3;
                                                    str5 = str93;
                                                    str6 = str92;
                                                    j7 = j58;
                                                    b(xmlPullParser);
                                                }
                                                if (k.p(xmlPullParser, "EventStream")) {
                                                    long[] jArr = new long[arrayList52.size()];
                                                    p011e0.a[] aVarArr = new p011e0.a[arrayList52.size()];
                                                    for (int i54 = i2; i54 < arrayList52.size(); i54++) {
                                                        Pair pair = (Pair) arrayList52.get(i54);
                                                        jArr[i54] = ((Long) pair.first).longValue();
                                                        aVarArr[i54] = (p011e0.a) pair.second;
                                                    }
                                                    arrayList50.add(new g(str94, str95, jArr, aVarArr));
                                                    arrayList19 = arrayList50;
                                                    str4 = str6;
                                                    arrayList18 = arrayList51;
                                                    str3 = str5;
                                                    str = str;
                                                    j3 = j55;
                                                    j5 = j56;
                                                    j6 = j54;
                                                } else {
                                                    str94 = str94;
                                                    str95 = str95;
                                                    str92 = str6;
                                                    str93 = str5;
                                                    byteArrayOutputStream3 = byteArrayOutputStream;
                                                    str42 = str42;
                                                    j58 = j7;
                                                    j57 = j57;
                                                }
                                            }
                                        } else {
                                            str3 = str93;
                                            if (k.q(xmlPullParser, "SegmentBase")) {
                                                sVarR2 = o(xmlPullParser, null);
                                                arrayList19 = arrayList50;
                                                str4 = str92;
                                                arrayList18 = arrayList51;
                                                str = str;
                                                j3 = j55;
                                                j5 = j56;
                                                j6 = j54;
                                                j2 = -9223372036854775807L;
                                            } else if (k.q(xmlPullParser, "SegmentList")) {
                                                long jD9 = d(xmlPullParser, -9223372036854775807L);
                                                arrayList19 = arrayList50;
                                                str4 = str92;
                                                str = str;
                                                j2 = -9223372036854775807L;
                                                sVarR2 = p(xmlPullParser, null, j56, j54, j4, jD9, j55);
                                                j6 = j54;
                                                j5 = j56;
                                                j28 = jD9;
                                                arrayList18 = arrayList51;
                                                j3 = j55;
                                            } else {
                                                arrayList19 = arrayList50;
                                                str4 = str92;
                                                str = str;
                                                j5 = j56;
                                                j6 = j54;
                                                j2 = -9223372036854775807L;
                                                if (k.q(xmlPullParser, "SegmentTemplate")) {
                                                    long jD10 = d(xmlPullParser, -9223372036854775807L);
                                                    G g2 = I.f2152k;
                                                    arrayList18 = arrayList51;
                                                    j3 = j55;
                                                    sVarR2 = r(xmlPullParser, null, Z.f2178n, j5, j6, j4, jD10, j3);
                                                    j28 = jD10;
                                                } else {
                                                    arrayList18 = arrayList51;
                                                    j3 = j55;
                                                    if (k.q(xmlPullParser, "AssetIdentifier")) {
                                                        h(xmlPullParser, "AssetIdentifier");
                                                    } else {
                                                        b(xmlPullParser);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    j2 = -9223372036854775807L;
                                }
                                if (k.p(xmlPullParser, obj)) {
                                    Pair pairCreate2 = Pair.create(new h(attributeValue11, jI6, arrayList18, arrayList19), Long.valueOf(j6));
                                    h hVar = (h) pairCreate2.first;
                                    if (hVar.f5876b != j2) {
                                        long jLongValue = ((Long) pairCreate2.second).longValue();
                                        long j62 = jLongValue == j2 ? j2 : jLongValue + hVar.f5876b;
                                        arrayList15 = arrayList15;
                                        arrayList15.add(hVar);
                                        j16 = j62;
                                    } else {
                                        if (!zEquals) {
                                            throw p037o.D.b("Unable to determine start of period " + arrayList15.size(), null);
                                        }
                                        z7 = z4;
                                        arrayList15 = arrayList15;
                                    }
                                } else {
                                    z3 = z3;
                                    j26 = j3;
                                    obj = obj;
                                    j27 = j5;
                                    arrayList15 = arrayList15;
                                    str39 = str;
                                    arrayList17 = arrayList;
                                    j16 = j16;
                                    str41 = str3;
                                    arrayList20 = arrayList2;
                                    str40 = str4;
                                    str33 = str2;
                                    str32 = str32;
                                    arrayList16 = arrayList16;
                                    jI7 = j6;
                                    jD2 = j4;
                                }
                            }
                        }
                        jD = j25;
                    }
                    if (k.p(xmlPullParser, "MPD")) {
                        if (jI == j2) {
                            if (j16 != j2) {
                                jI = j16;
                            } else if (!zEquals) {
                                throw p037o.D.b("Unable to determine duration of static manifest.", null);
                            }
                        }
                        if (arrayList15.isEmpty()) {
                            throw p037o.D.b("No periods found.", null);
                        }
                        return new c(jM, jI, jI2, zEquals, jI3, j3, jI5, jM2, iVar, d2, rVar2, uriU, arrayList15);
                    }
                    arrayList15 = arrayList15;
                    jI4 = j3;
                    j15 = j2;
                    i28 = i2;
                    z2 = z4;
                    arrayList16 = arrayList16;
                    z3 = z3;
                    arrayListN = arrayListN;
                    j16 = j16;
                    str31 = null;
                }
                z4 = true;
            }
            j3 = jI4;
            if (k.p(xmlPullParser, "MPD")) {
                if (jI == j2) {
                    if (j16 != j2) {
                        jI = j16;
                    } else if (!zEquals) {
                        throw p037o.D.b("Unable to determine duration of static manifest.", null);
                    }
                }
                if (arrayList15.isEmpty()) {
                    return new c(jM, jI, jI2, zEquals, jI3, j3, jI5, jM2, iVar, d2, rVar2, uriU, arrayList15);
                }
                throw p037o.D.b("No periods found.", null);
            }
            arrayList15 = arrayList15;
            jI4 = j3;
            j15 = j2;
            i28 = i2;
            z2 = z4;
            arrayList16 = arrayList16;
            z3 = z3;
            arrayListN = arrayListN;
            j16 = j16;
            str31 = null;
        }
    }

    public static j l(XmlPullParser xmlPullParser, String str, String str2) {
        long j2;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        long j3 = -1;
        if (attributeValue2 != null) {
            String[] strArrSplit = attributeValue2.split("-");
            j2 = Long.parseLong(strArrSplit[0]);
            if (strArrSplit.length == 2) {
                j3 = (Long.parseLong(strArrSplit[1]) - j2) + 1;
            }
        } else {
            j2 = 0;
        }
        return new j(j2, j3, attributeValue);
    }

    public static int m(String str) {
        if (str != null) {
            switch (str) {
                case "subtitle":
                case "forced_subtitle":
                case "forced-subtitle":
                    return 128;
                case "description":
                    return 512;
                case "enhanced-audio-intelligibility":
                    return 2048;
                case "alternate":
                    return 2;
                case "dub":
                    return 16;
                case "main":
                    return 1;
                case "sign":
                    return 256;
                case "caption":
                    return 64;
                case "commentary":
                    return 8;
                case "emergency":
                    return 32;
                case "supplementary":
                    return 4;
            }
        }
        return 0;
    }

    public static int n(ArrayList arrayList) {
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (a.x("http://dashif.org/guidelines/trickmode", ((f) arrayList.get(i3)).f5868a)) {
                i2 = 16384;
            }
        }
        return i2;
    }

    public static r o(XmlPullParser xmlPullParser, r rVar) throws XmlPullParserException, IOException {
        long j2 = rVar != null ? rVar.f5910b : 1L;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j2 = Long.parseLong(attributeValue);
        }
        long j3 = j2;
        long j4 = rVar != null ? rVar.f5911c : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j4 = Long.parseLong(attributeValue2);
        }
        long j5 = j4;
        long j6 = rVar != null ? rVar.f5907d : 0L;
        long j7 = rVar != null ? rVar.f5908e : 0L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue3 != null) {
            String[] strArrSplit = attributeValue3.split("-");
            j6 = Long.parseLong(strArrSplit[0]);
            j7 = (Long.parseLong(strArrSplit[1]) - j6) + 1;
        }
        long j8 = j7;
        long j9 = j6;
        j jVarL = rVar != null ? rVar.f5909a : null;
        while (true) {
            xmlPullParser.next();
            if (k.q(xmlPullParser, "Initialization")) {
                jVarL = l(xmlPullParser, "sourceURL", "range");
            } else {
                b(xmlPullParser);
            }
            j jVar = jVarL;
            if (k.p(xmlPullParser, "SegmentBase")) {
                return new r(jVar, j3, j5, j9, j8);
            }
            jVarL = jVar;
        }
    }

    public static o p(XmlPullParser xmlPullParser, o oVar, long j2, long j3, long j4, long j5, long j6) throws XmlPullParserException, IOException {
        long j7 = oVar != null ? oVar.f5910b : 1L;
        List arrayList = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j7 = Long.parseLong(attributeValue);
        }
        long j8 = j7;
        long j9 = oVar != null ? oVar.f5911c : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j9 = Long.parseLong(attributeValue2);
        }
        long j10 = j9;
        long j11 = oVar != null ? oVar.f5896e : -9223372036854775807L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "duration");
        if (attributeValue3 != null) {
            j11 = Long.parseLong(attributeValue3);
        }
        long j12 = j11;
        long j13 = oVar != null ? oVar.f5895d : 1L;
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "startNumber");
        if (attributeValue4 != null) {
            j13 = Long.parseLong(attributeValue4);
        }
        long j14 = j13;
        long j15 = j5 == -9223372036854775807L ? j4 : j5;
        long j16 = j15 == Long.MAX_VALUE ? -9223372036854775807L : j15;
        j jVarL = null;
        List listS = null;
        do {
            xmlPullParser.next();
            if (k.q(xmlPullParser, "Initialization")) {
                jVarL = l(xmlPullParser, "sourceURL", "range");
            } else if (k.q(xmlPullParser, "SegmentTimeline")) {
                listS = s(xmlPullParser, j8, j3);
            } else if (k.q(xmlPullParser, "SegmentURL")) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(l(xmlPullParser, "media", "mediaRange"));
            } else {
                b(xmlPullParser);
            }
        } while (!k.p(xmlPullParser, "SegmentList"));
        if (oVar != null) {
            if (jVarL == null) {
                jVarL = oVar.f5909a;
            }
            if (listS == null) {
                listS = oVar.f5897f;
            }
            if (arrayList == null) {
                arrayList = oVar.f5901j;
            }
        }
        return new o(jVarL, j8, j10, j14, j12, listS, j16, arrayList, w.J(j6), w.J(j2));
    }

    public static p r(XmlPullParser xmlPullParser, p pVar, List list, long j2, long j3, long j4, long j5, long j6) throws XmlPullParserException, IOException {
        long j7;
        long j8 = pVar != null ? pVar.f5910b : 1L;
        j jVarL = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j8 = Long.parseLong(attributeValue);
        }
        long j9 = j8;
        long j10 = pVar != null ? pVar.f5911c : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j10 = Long.parseLong(attributeValue2);
        }
        long j11 = j10;
        long j12 = pVar != null ? pVar.f5896e : -9223372036854775807L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "duration");
        if (attributeValue3 != null) {
            j12 = Long.parseLong(attributeValue3);
        }
        long j13 = j12;
        long j14 = pVar != null ? pVar.f5895d : 1L;
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "startNumber");
        if (attributeValue4 != null) {
            j14 = Long.parseLong(attributeValue4);
        }
        long j15 = j14;
        int i2 = 0;
        while (true) {
            if (i2 >= list.size()) {
                j7 = -1;
                break;
            }
            f fVar = (f) list.get(i2);
            if (a.x("http://dashif.org/guidelines/last-segment-number", fVar.f5868a)) {
                j7 = Long.parseLong(fVar.f5869b);
                break;
            }
            i2++;
        }
        long j16 = j7;
        long j17 = j5 == -9223372036854775807L ? j4 : j5;
        long j18 = j17 == Long.MAX_VALUE ? -9223372036854775807L : j17;
        p pVarT = t(xmlPullParser, "media", pVar != null ? pVar.f5903k : null);
        p pVarT2 = t(xmlPullParser, "initialization", pVar != null ? pVar.f5902j : null);
        List listS = null;
        do {
            xmlPullParser.next();
            if (k.q(xmlPullParser, "Initialization")) {
                jVarL = l(xmlPullParser, "sourceURL", "range");
            } else if (k.q(xmlPullParser, "SegmentTimeline")) {
                listS = s(xmlPullParser, j9, j3);
            } else {
                b(xmlPullParser);
            }
        } while (!k.p(xmlPullParser, "SegmentTemplate"));
        if (pVar != null) {
            if (jVarL == null) {
                jVarL = pVar.f5909a;
            }
            if (listS == null) {
                listS = pVar.f5897f;
            }
        }
        return new p(jVarL, j9, j11, j15, j16, j13, listS, j18, pVarT2, pVarT, w.J(j6), w.J(j2));
    }

    public static ArrayList s(XmlPullParser xmlPullParser, long j2, long j3) throws XmlPullParserException, IOException {
        long j4;
        ArrayList arrayList = new ArrayList();
        long jA = 0;
        long j5 = -9223372036854775807L;
        boolean z2 = false;
        int i2 = 0;
        do {
            xmlPullParser.next();
            if (k.q(xmlPullParser, "S")) {
                String attributeValue = xmlPullParser.getAttributeValue(null, "t");
                long j6 = attributeValue == null ? -9223372036854775807L : Long.parseLong(attributeValue);
                if (z2) {
                    int i3 = i2;
                    j4 = j6;
                    jA = a(arrayList, jA, j5, i3, j4);
                } else {
                    j4 = j6;
                }
                if (j4 != -9223372036854775807L) {
                    jA = j4;
                }
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "d");
                j5 = attributeValue2 == null ? -9223372036854775807L : Long.parseLong(attributeValue2);
                String attributeValue3 = xmlPullParser.getAttributeValue(null, "r");
                i2 = attributeValue3 == null ? 0 : Integer.parseInt(attributeValue3);
                z2 = true;
            } else {
                b(xmlPullParser);
            }
        } while (!k.p(xmlPullParser, "SegmentTimeline"));
        if (z2) {
            int i4 = w.f4543a;
            a(arrayList, jA, j5, i2, w.R(j3, j2, 1000L, RoundingMode.DOWN));
        }
        return arrayList;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x00ff. Please report as an issue. */
    public static p t(XmlPullParser xmlPullParser, String str, p pVar) {
        String strSubstring;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return pVar;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        arrayList.add("");
        int length = 0;
        while (length < attributeValue.length()) {
            int iIndexOf = attributeValue.indexOf("$", length);
            if (iIndexOf == -1) {
                arrayList.set(arrayList2.size(), ((String) arrayList.get(arrayList2.size())) + attributeValue.substring(length));
                length = attributeValue.length();
            } else if (iIndexOf != length) {
                arrayList.set(arrayList2.size(), ((String) arrayList.get(arrayList2.size())) + attributeValue.substring(length, iIndexOf));
                length = iIndexOf;
            } else if (attributeValue.startsWith("$$", length)) {
                arrayList.set(arrayList2.size(), ((String) arrayList.get(arrayList2.size())) + "$");
                length += 2;
            } else {
                arrayList3.add("");
                int i2 = length + 1;
                int iIndexOf2 = attributeValue.indexOf("$", i2);
                String strSubstring2 = attributeValue.substring(i2, iIndexOf2);
                if (strSubstring2.equals("RepresentationID")) {
                    arrayList2.add(1);
                } else {
                    int iIndexOf3 = strSubstring2.indexOf("%0");
                    if (iIndexOf3 != -1) {
                        strSubstring = strSubstring2.substring(iIndexOf3);
                        if (!strSubstring.endsWith("d") && !strSubstring.endsWith("x") && !strSubstring.endsWith("X")) {
                            strSubstring = strSubstring.concat("d");
                        }
                        strSubstring2 = strSubstring2.substring(0, iIndexOf3);
                    } else {
                        strSubstring = "%01d";
                    }
                    strSubstring2.getClass();
                    switch (strSubstring2) {
                        case "Number":
                            arrayList2.add(2);
                            break;
                        case "Time":
                            arrayList2.add(4);
                            break;
                        case "Bandwidth":
                            arrayList2.add(3);
                            break;
                        default:
                            throw new IllegalArgumentException("Invalid template: ".concat(attributeValue));
                    }
                    arrayList3.set(arrayList2.size() - 1, strSubstring);
                }
                arrayList.add("");
                length = iIndexOf2 + 1;
            }
        }
        return new p(arrayList, arrayList2, arrayList3);
    }

    @Override // P.r
    public final Object q(Uri uri, j jVar) throws p037o.D {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f5867j.newPullParser();
            xmlPullParserNewPullParser.setInput(jVar, null);
            if (xmlPullParserNewPullParser.next() == 2 && "MPD".equals(xmlPullParserNewPullParser.getName())) {
                return k(xmlPullParserNewPullParser, uri);
            }
            throw p037o.D.b("inputStream does not contain a valid media presentation description", null);
        } catch (XmlPullParserException e2) {
            throw p037o.D.b(null, e2);
        }
    }
}
