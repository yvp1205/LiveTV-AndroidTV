package K;

import T.AbstractC0099b;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import p037o.C;
import p037o.C0135m;
import p037o.C0136n;
import p037o.D;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class g extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0136n f1054e;

    public static ArrayList m(String str) {
        byte[][] bArr;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            byte[] bArrR = w.r(str);
            byte[] bArr2 = p044r.a.f4489a;
            if (bArrR.length > 4) {
                int i2 = 0;
                while (true) {
                    byte[] bArr3 = p044r.a.f4489a;
                    if (i2 >= 4) {
                        ArrayList arrayList2 = new ArrayList();
                        int i3 = 0;
                        do {
                            arrayList2.add(Integer.valueOf(i3));
                            i3 += 4;
                            int length = bArrR.length - 4;
                            while (true) {
                                if (i3 > length) {
                                    i3 = -1;
                                    break;
                                }
                                if (bArrR.length - i3 > 4) {
                                    int i4 = 0;
                                    while (true) {
                                        byte[] bArr4 = p044r.a.f4489a;
                                        if (i4 >= 4) {
                                            break;
                                        }
                                        if (bArrR[i3 + i4] != bArr4[i4]) {
                                            break;
                                        }
                                        i4++;
                                    }
                                }
                                i3++;
                            }
                        } while (i3 != -1);
                        byte[][] bArr5 = new byte[arrayList2.size()][];
                        int i5 = 0;
                        while (i5 < arrayList2.size()) {
                            int iIntValue = ((Integer) arrayList2.get(i5)).intValue();
                            int iIntValue2 = (i5 < arrayList2.size() + (-1) ? ((Integer) arrayList2.get(i5 + 1)).intValue() : bArrR.length) - iIntValue;
                            byte[] bArr6 = new byte[iIntValue2];
                            System.arraycopy(bArrR, iIntValue, bArr6, 0, iIntValue2);
                            bArr5[i5] = bArr6;
                            i5++;
                        }
                        bArr = bArr5;
                        break;
                    }
                    if (bArrR[i2] != bArr3[i2]) {
                        bArr = null;
                        break;
                    }
                    i2++;
                }
            } else {
                bArr = null;
                break;
            }
            if (bArr == null) {
                arrayList.add(bArrR);
                return arrayList;
            }
            Collections.addAll(arrayList, bArr);
        }
        return arrayList;
    }

    @Override // K.d
    public final Object b() {
        return this.f1054e;
    }

    @Override // K.d
    public final void j(XmlPullParser xmlPullParser) throws D {
        String str;
        C0135m c0135m = new C0135m();
        String attributeValue = xmlPullParser.getAttributeValue(null, "FourCC");
        int i2 = 0;
        if (attributeValue == null) {
            throw new e("FourCC", 0);
        }
        if (attributeValue.equalsIgnoreCase("H264") || attributeValue.equalsIgnoreCase("X264") || attributeValue.equalsIgnoreCase("AVC1") || attributeValue.equalsIgnoreCase("DAVC")) {
            str = "video/avc";
        } else if (attributeValue.equalsIgnoreCase("AAC") || attributeValue.equalsIgnoreCase("AACL") || attributeValue.equalsIgnoreCase("AACH") || attributeValue.equalsIgnoreCase("AACP")) {
            str = "audio/mp4a-latm";
        } else if (attributeValue.equalsIgnoreCase("TTML") || attributeValue.equalsIgnoreCase("DFXP")) {
            str = "application/ttml+xml";
        } else if (attributeValue.equalsIgnoreCase("ac-3") || attributeValue.equalsIgnoreCase("dac3")) {
            str = "audio/ac3";
        } else if (attributeValue.equalsIgnoreCase("ec-3") || attributeValue.equalsIgnoreCase("dec3")) {
            str = "audio/eac3";
        } else if (attributeValue.equalsIgnoreCase("dtsc")) {
            str = "audio/vnd.dts";
        } else if (attributeValue.equalsIgnoreCase("dtsh") || attributeValue.equalsIgnoreCase("dtsl")) {
            str = "audio/vnd.dts.hd";
        } else if (attributeValue.equalsIgnoreCase("dtse")) {
            str = "audio/vnd.dts.hd;profile=lbr";
        } else {
            str = attributeValue.equalsIgnoreCase("opus") ? "audio/opus" : null;
        }
        int iIntValue = ((Integer) c("Type")).intValue();
        if (iIntValue == 2) {
            ArrayList arrayListM = m(xmlPullParser.getAttributeValue(null, "CodecPrivateData"));
            c0135m.f4100l = C.m("video/mp4");
            c0135m.f4107t = d.i(xmlPullParser, "MaxWidth");
            c0135m.f4108u = d.i(xmlPullParser, "MaxHeight");
            c0135m.f4103p = arrayListM;
        } else if (iIntValue == 1) {
            if (str == null) {
                str = "audio/mp4a-latm";
            }
            int i3 = d.i(xmlPullParser, "Channels");
            int i4 = d.i(xmlPullParser, "SamplingRate");
            ArrayList arrayListM2 = m(xmlPullParser.getAttributeValue(null, "CodecPrivateData"));
            boolean zIsEmpty = arrayListM2.isEmpty();
            List listSingletonList = arrayListM2;
            if (zIsEmpty) {
                listSingletonList = arrayListM2;
                if ("audio/mp4a-latm".equals(str)) {
                    listSingletonList = Collections.singletonList(AbstractC0099b.a(i4, i3));
                }
            }
            c0135m.f4100l = C.m("audio/mp4");
            c0135m.f4079B = i3;
            c0135m.f4080C = i4;
            c0135m.f4103p = listSingletonList;
        } else if (iIntValue == 3) {
            String str2 = (String) c("Subtype");
            if (str2 != null) {
                if (str2.equals("CAPT")) {
                    i2 = 64;
                } else if (str2.equals("DESC")) {
                    i2 = 1024;
                }
            }
            c0135m.f4100l = C.m("application/mp4");
            c0135m.f4094f = i2;
        } else {
            c0135m.f4100l = C.m("application/mp4");
        }
        c0135m.f4089a = xmlPullParser.getAttributeValue(null, "Index");
        c0135m.f4090b = (String) c("Name");
        c0135m.m = C.m(str);
        c0135m.f4096h = d.i(xmlPullParser, "Bitrate");
        c0135m.f4092d = (String) c("Language");
        this.f1054e = new C0136n(c0135m);
    }
}
