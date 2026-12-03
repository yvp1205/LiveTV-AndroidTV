package K;

import android.util.Base64;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParser;
import p035n0.q;
import p035n0.s;

/* JADX INFO: loaded from: classes.dex */
public final class f extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1051e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public UUID f1052f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f1053g;

    @Override // K.d
    public final Object b() {
        UUID uuid = this.f1052f;
        byte[] bArrA = q.a(uuid, null, this.f1053g);
        byte[] bArr = this.f1053g;
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < bArr.length; i2 += 2) {
            sb.append((char) bArr[i2]);
        }
        String string = sb.toString();
        byte[] bArrDecode = Base64.decode(string.substring(string.indexOf("<KID>") + 5, string.indexOf("</KID>")), 0);
        byte b2 = bArrDecode[0];
        bArrDecode[0] = bArrDecode[3];
        bArrDecode[3] = b2;
        byte b3 = bArrDecode[1];
        bArrDecode[1] = bArrDecode[2];
        bArrDecode[2] = b3;
        byte b4 = bArrDecode[4];
        bArrDecode[4] = bArrDecode[5];
        bArrDecode[5] = b4;
        byte b5 = bArrDecode[6];
        bArrDecode[6] = bArrDecode[7];
        bArrDecode[7] = b5;
        return new a(uuid, bArrA, new s[]{new s(true, null, 8, bArrDecode, 0, 0, null)});
    }

    @Override // K.d
    public final boolean d(String str) {
        return "ProtectionHeader".equals(str);
    }

    @Override // K.d
    public final void f(XmlPullParser xmlPullParser) {
        if ("ProtectionHeader".equals(xmlPullParser.getName())) {
            this.f1051e = false;
        }
    }

    @Override // K.d
    public final void j(XmlPullParser xmlPullParser) {
        if ("ProtectionHeader".equals(xmlPullParser.getName())) {
            this.f1051e = true;
            String attributeValue = xmlPullParser.getAttributeValue(null, "SystemID");
            if (attributeValue.charAt(0) == '{' && attributeValue.charAt(attributeValue.length() - 1) == '}') {
                attributeValue = attributeValue.substring(1, attributeValue.length() - 1);
            }
            this.f1052f = UUID.fromString(attributeValue);
        }
    }

    @Override // K.d
    public final void k(XmlPullParser xmlPullParser) {
        if (this.f1051e) {
            this.f1053g = Base64.decode(xmlPullParser.getText(), 0);
        }
    }
}
