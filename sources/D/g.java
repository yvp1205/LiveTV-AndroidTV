package D;

import H.C;
import H.F;
import S0.I;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.regex.Matcher;
import p037o.D;
import p044r.k;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f451c;

    public static byte[] b(byte b2, DataInputStream dataInputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = {b2, dataInputStream.readByte()};
        byteArrayOutputStream.write(bArr);
        while (true) {
            if (bArr[0] == 13 && bArr[1] == 10) {
                return byteArrayOutputStream.toByteArray();
            }
            bArr[0] = bArr[1];
            byte b3 = dataInputStream.readByte();
            bArr[1] = b3;
            byteArrayOutputStream.write(b3);
        }
    }

    public I a(byte[] bArr) {
        long j2;
        ArrayList arrayList = (ArrayList) this.f451c;
        k.c(bArr.length >= 2 && bArr[bArr.length - 2] == 13 && bArr[bArr.length - 1] == 10);
        String str = new String(bArr, 0, bArr.length - 2, C.f661p);
        arrayList.add(str);
        int i2 = this.f449a;
        if (i2 == 1) {
            if (!F.f672a.matcher(str).matches() && !F.f673b.matcher(str).matches()) {
                return null;
            }
            this.f449a = 2;
            return null;
        }
        if (i2 != 2) {
            throw new IllegalStateException();
        }
        try {
            Matcher matcher = F.f674c.matcher(str);
            if (matcher.find()) {
                String strGroup = matcher.group(1);
                strGroup.getClass();
                j2 = Long.parseLong(strGroup);
            } else {
                j2 = -1;
            }
            if (j2 != -1) {
                this.f450b = j2;
            }
            if (!str.isEmpty()) {
                return null;
            }
            if (this.f450b > 0) {
                this.f449a = 3;
                return null;
            }
            I iJ = I.j(arrayList);
            arrayList.clear();
            this.f449a = 1;
            this.f450b = 0L;
            return iJ;
        } catch (NumberFormatException e2) {
            throw D.b(str, e2);
        }
    }
}
