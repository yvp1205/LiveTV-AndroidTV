package p003b0;

import H.E;
import S0.F;
import S0.G;
import S0.I;
import S0.Z;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p037o.D;
import p044r.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f2761a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f2762b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f2763c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    public static E a(String str) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!k.q(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw D.a(null, "Couldn't find xmp metadata");
        }
        G g2 = I.f2152k;
        Z zB = Z.f2178n;
        long j2 = -9223372036854775807L;
        loop0: do {
            xmlPullParserNewPullParser.next();
            if (k.q(xmlPullParserNewPullParser, "rdf:Description")) {
                int i2 = 0;
                for (int i3 = 0; i3 < 4; i3++) {
                    String strM = k.m(xmlPullParserNewPullParser, f2761a[i3]);
                    if (strM != null) {
                        if (Integer.parseInt(strM) != 1) {
                            break loop0;
                        }
                        int i4 = 0;
                        while (true) {
                            if (i4 < 4) {
                                String strM2 = k.m(xmlPullParserNewPullParser, f2762b[i4]);
                                if (strM2 != null) {
                                    j2 = Long.parseLong(strM2);
                                    if (j2 != -1) {
                                        break;
                                    }
                                    break;
                                }
                                i4++;
                            }
                            j2 = -9223372036854775807L;
                            break;
                        }
                        while (true) {
                            if (i2 >= 2) {
                                G g3 = I.f2152k;
                                zB = Z.f2178n;
                                break;
                            }
                            String strM3 = k.m(xmlPullParserNewPullParser, f2763c[i2]);
                            if (strM3 != null) {
                                zB = I.o(new b(0L, 0L, "image/jpeg"), new b(Long.parseLong(strM3), 0L, "video/mp4"));
                                break;
                            }
                            i2++;
                        }
                    }
                }
                return null;
            }
            if (k.q(xmlPullParserNewPullParser, "Container:Directory")) {
                zB = b(xmlPullParserNewPullParser, "Container", "Item");
            } else if (k.q(xmlPullParserNewPullParser, "GContainer:Directory")) {
                zB = b(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!k.p(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (zB.isEmpty()) {
            break loop0;
        }
        return new E(j2, zB);
        return null;
    }

    public static Z b(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        F fI = I.i();
        String strConcat = str.concat(":Item");
        String strConcat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (k.q(xmlPullParser, strConcat)) {
                String strConcat3 = str2.concat(":Mime");
                String strConcat4 = str2.concat(":Semantic");
                String strConcat5 = str2.concat(":Length");
                String strConcat6 = str2.concat(":Padding");
                String strM = k.m(xmlPullParser, strConcat3);
                String strM2 = k.m(xmlPullParser, strConcat4);
                String strM3 = k.m(xmlPullParser, strConcat5);
                String strM4 = k.m(xmlPullParser, strConcat6);
                if (strM == null || strM2 == null) {
                    return Z.f2178n;
                }
                fI.a(new b(strM3 != null ? Long.parseLong(strM3) : 0L, strM4 != null ? Long.parseLong(strM4) : 0L, strM));
            }
        } while (!k.p(xmlPullParser, strConcat2));
        return fI.f();
    }
}
