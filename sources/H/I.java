package H;

import S0.Z;
import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri f690c;

    public I(int i2, long j2, Uri uri) {
        this.f688a = j2;
        this.f689b = i2;
        this.f690c = uri;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    public static Z a(Uri uri, String str) {
        byte b2;
        S0.r.d("initialCapacity", 4);
        Object[] objArrCopyOf = new Object[4];
        int i2 = p044r.w.f4543a;
        int i3 = -1;
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            String str2 = strArrSplit[i4];
            String[] strArrSplit2 = str2.split(";", i3);
            int length2 = strArrSplit2.length;
            int i6 = i3;
            int i7 = i4;
            long j2 = -9223372036854775807L;
            int i8 = 0;
            Uri uriB = null;
            while (i8 < length2) {
                String str3 = strArrSplit2[i8];
                try {
                    String[] strArrSplit3 = str3.split("=", 2);
                    String str4 = strArrSplit3[0];
                    String str5 = strArrSplit3[1];
                    int iHashCode = str4.hashCode();
                    String[] strArr = strArrSplit;
                    if (iHashCode != 113759) {
                        if (iHashCode != 116079) {
                            if (iHashCode == 1524180539 && str4.equals("rtptime")) {
                                b2 = 2;
                            } else {
                                b2 = -1;
                            }
                        } else if (str4.equals("url")) {
                            b2 = 0;
                        } else {
                            b2 = -1;
                        }
                    } else if (str4.equals("seq")) {
                        b2 = 1;
                    } else {
                        b2 = -1;
                    }
                    if (b2 == 0) {
                        uriB = b(uri, str5);
                    } else if (b2 == 1) {
                        i6 = Integer.parseInt(str5);
                    } else {
                        if (b2 != 2) {
                            throw p037o.D.b(str4, null);
                        }
                        j2 = Long.parseLong(str5);
                    }
                    i8++;
                    strArrSplit = strArr;
                } catch (Exception e2) {
                    throw p037o.D.b(str3, e2);
                }
            }
            String[] strArr2 = strArrSplit;
            if (uriB != null && uriB.getScheme() != null) {
                i3 = -1;
                if (i6 != -1 || j2 != -9223372036854775807L) {
                    I i9 = new I(i6, j2, uriB);
                    int i10 = i5 + 1;
                    int iE = S0.C.e(objArrCopyOf.length, i10);
                    if (iE > objArrCopyOf.length) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, iE);
                    }
                    objArrCopyOf[i5] = i9;
                    i5 = i10;
                    strArrSplit = strArr2;
                    i4 = i7 + 1;
                }
            }
            throw p037o.D.b(str2, null);
        }
        return S0.I.h(i5, objArrCopyOf);
    }

    public static Uri b(Uri uri, String str) {
        String scheme = uri.getScheme();
        scheme.getClass();
        p044r.k.c(scheme.equals("rtsp"));
        Uri uri2 = Uri.parse(str);
        if (uri2.isAbsolute()) {
            return uri2;
        }
        Uri uri3 = Uri.parse("rtsp://" + str);
        String string = uri.toString();
        String host = uri3.getHost();
        host.getClass();
        if (host.equals(uri.getHost())) {
            return uri3;
        }
        return string.endsWith("/") ? p044r.k.u(string, str) : p044r.k.u(string.concat("/"), str);
    }
}
