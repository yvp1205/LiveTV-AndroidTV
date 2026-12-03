package E;

import S0.F;
import S0.I;
import S0.Z;
import android.media.MediaCodecInfo;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import p037o.C0128f;
import p037o.C0136n;

/* JADX INFO: loaded from: classes.dex */
public abstract class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f478a = new HashMap();

    public static void a(String str, ArrayList arrayList) {
        if ("audio/raw".equals(str)) {
            if (p044r.w.f4543a < 26 && p044r.w.f4544b.equals("R9") && arrayList.size() == 1 && ((q) arrayList.get(0)).f529a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                arrayList.add(q.h("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, false));
            }
            Collections.sort(arrayList, new x(new k()));
        }
        if (p044r.w.f4543a >= 32 || arrayList.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((q) arrayList.get(0)).f529a)) {
            return;
        }
        arrayList.add((q) arrayList.remove(0));
    }

    public static String b(C0136n c0136n) {
        Pair pairD;
        String str = c0136n.f4139n;
        String str2 = c0136n.f4139n;
        if ("audio/eac3-joc".equals(str)) {
            return "audio/eac3";
        }
        if ("video/dolby-vision".equals(str2) && (pairD = d(c0136n)) != null) {
            int iIntValue = ((Integer) pairD.first).intValue();
            if (iIntValue == 16 || iIntValue == 256) {
                return "video/hevc";
            }
            if (iIntValue == 512) {
                return "video/avc";
            }
            if (iIntValue == 1024) {
                return "video/av01";
            }
        }
        if ("video/mv-hevc".equals(str2)) {
            return "video/hevc";
        }
        return null;
    }

    public static String c(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("video/mv-hevc")) {
            if ("c2.qti.mvhevc.decoder".equals(str)) {
                return "video/x-mvhevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0199  */
    /* JADX WARN: Code duplicated, block: B:101:0x019d  */
    /* JADX WARN: Code duplicated, block: B:104:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:108:0x01af  */
    /* JADX WARN: Code duplicated, block: B:109:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:112:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:113:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:116:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:117:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:120:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:121:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:124:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:125:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:128:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:129:0x01df  */
    /* JADX WARN: Code duplicated, block: B:132:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:133:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:136:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:137:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:140:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:143:0x0202  */
    /* JADX WARN: Code duplicated, block: B:144:0x0207  */
    /* JADX WARN: Code duplicated, block: B:145:0x020c  */
    /* JADX WARN: Code duplicated, block: B:146:0x020f  */
    /* JADX WARN: Code duplicated, block: B:147:0x0212  */
    /* JADX WARN: Code duplicated, block: B:148:0x0215  */
    /* JADX WARN: Code duplicated, block: B:149:0x0218  */
    /* JADX WARN: Code duplicated, block: B:150:0x021b  */
    /* JADX WARN: Code duplicated, block: B:151:0x021e  */
    /* JADX WARN: Code duplicated, block: B:152:0x0220  */
    /* JADX WARN: Code duplicated, block: B:153:0x0223  */
    /* JADX WARN: Code duplicated, block: B:154:0x0226  */
    /* JADX WARN: Code duplicated, block: B:156:0x022a  */
    /* JADX WARN: Code duplicated, block: B:158:0x0230  */
    /* JADX WARN: Code duplicated, block: B:162:0x0248  */
    /* JADX WARN: Code duplicated, block: B:81:0x015e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0164  */
    /* JADX WARN: Code duplicated, block: B:85:0x0168  */
    /* JADX WARN: Code duplicated, block: B:86:0x016c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0173  */
    /* JADX WARN: Code duplicated, block: B:89:0x0176  */
    /* JADX WARN: Code duplicated, block: B:92:0x017f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0183  */
    /* JADX WARN: Code duplicated, block: B:96:0x018c  */
    /* JADX WARN: Code duplicated, block: B:97:0x0190  */
    public static Pair d(C0136n c0136n) {
        byte b2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        Integer num;
        byte b3;
        Integer num2;
        String str;
        byte[] bArr = p044r.a.f4489a;
        Integer num3 = 1;
        String str2 = c0136n.f4137k;
        C0128f c0128f = c0136n.f4115B;
        if (str2 == null) {
            return null;
        }
        String[] strArrSplit = str2.split("\\.");
        int i11 = 16;
        if (!"video/dolby-vision".equals(c0136n.f4139n)) {
            String str3 = strArrSplit[0];
            str3.getClass();
            switch (str3) {
                case "av01":
                    b2 = 0;
                    break;
                case "avc1":
                    b2 = 1;
                    break;
                case "avc2":
                    b2 = 2;
                    break;
                case "hev1":
                    b2 = 3;
                    break;
                case "hvc1":
                    b2 = 4;
                    break;
                case "mp4a":
                    b2 = 5;
                    break;
                case "s263":
                    b2 = 6;
                    break;
                case "vp09":
                    b2 = 7;
                    break;
                default:
                    b2 = -1;
                    break;
            }
            int i12 = 16384;
            switch (b2) {
                case 0:
                    if (strArrSplit.length < 4) {
                        B.z.o("Ignoring malformed AV1 codec string: ", str2, "CodecSpecificDataUtil");
                        return null;
                    }
                    try {
                        int i13 = Integer.parseInt(strArrSplit[1]);
                        int i14 = Integer.parseInt(strArrSplit[2].substring(0, 2));
                        int i15 = Integer.parseInt(strArrSplit[3]);
                        if (i13 != 0) {
                            B.z.k(i13, "Unknown AV1 profile: ", "CodecSpecificDataUtil");
                            return null;
                        }
                        if (i15 != 8 && i15 != 10) {
                            B.z.k(i15, "Unknown AV1 bit depth: ", "CodecSpecificDataUtil");
                            return null;
                        }
                        int i16 = i15 == 8 ? 1 : (c0128f == null || !(c0128f.f4065d != null || (i2 = c0128f.f4064c) == 7 || i2 == 6)) ? 2 : 4096;
                        switch (i14) {
                            case 0:
                                i12 = 1;
                                i3 = -1;
                                break;
                            case 1:
                                i12 = 2;
                                i3 = -1;
                                break;
                            case 2:
                                i12 = 4;
                                i3 = -1;
                                break;
                            case 3:
                                i12 = 8;
                                i3 = -1;
                                break;
                            case 4:
                                i12 = 16;
                                i3 = -1;
                                break;
                            case 5:
                                i12 = 32;
                                i3 = -1;
                                break;
                            case 6:
                                i12 = 64;
                                i3 = -1;
                                break;
                            case 7:
                                i12 = 128;
                                i3 = -1;
                                break;
                            case 8:
                                i12 = 256;
                                i3 = -1;
                                break;
                            case 9:
                                i12 = 512;
                                i3 = -1;
                                break;
                            case 10:
                                i12 = 1024;
                                i3 = -1;
                                break;
                            case 11:
                                i12 = 2048;
                                i3 = -1;
                                break;
                            case 12:
                                i12 = 4096;
                                i3 = -1;
                                break;
                            case 13:
                                i12 = 8192;
                                i3 = -1;
                                break;
                            case 14:
                                i3 = -1;
                                break;
                            case 15:
                                i12 = 32768;
                                i3 = -1;
                                break;
                            case 16:
                                i12 = 65536;
                                i3 = -1;
                                break;
                            case 17:
                                i12 = 131072;
                                i3 = -1;
                                break;
                            case 18:
                                i12 = 262144;
                                i3 = -1;
                                break;
                            case 19:
                                i12 = 524288;
                                i3 = -1;
                                break;
                            case 20:
                                i12 = 1048576;
                                i3 = -1;
                                break;
                            case 21:
                                i12 = 2097152;
                                i3 = -1;
                                break;
                            case 22:
                                i12 = 4194304;
                                i3 = -1;
                                break;
                            case 23:
                                i12 = 8388608;
                                i3 = -1;
                                break;
                            default:
                                i3 = -1;
                                i12 = -1;
                                break;
                        }
                        if (i12 != i3) {
                            return new Pair(Integer.valueOf(i16), Integer.valueOf(i12));
                        }
                        B.z.k(i14, "Unknown AV1 level: ", "CodecSpecificDataUtil");
                        return null;
                    } catch (NumberFormatException unused) {
                        B.z.o("Ignoring malformed AV1 codec string: ", str2, "CodecSpecificDataUtil");
                    }
                    break;
                case 1:
                case 2:
                    if (strArrSplit.length < 2) {
                        B.z.o("Ignoring malformed AVC codec string: ", str2, "CodecSpecificDataUtil");
                        return null;
                    }
                    try {
                        if (strArrSplit[1].length() == 6) {
                            i4 = Integer.parseInt(strArrSplit[1].substring(0, 2), 16);
                            i5 = Integer.parseInt(strArrSplit[1].substring(4), 16);
                        } else {
                            if (strArrSplit.length < 3) {
                                p044r.k.w("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: " + str2);
                                return null;
                            }
                            i4 = Integer.parseInt(strArrSplit[1]);
                            i5 = Integer.parseInt(strArrSplit[2]);
                        }
                        if (i4 == 66) {
                            i6 = 1;
                        } else if (i4 == 77) {
                            i6 = 2;
                        } else if (i4 == 88) {
                            i6 = 4;
                        } else if (i4 == 100) {
                            i6 = 8;
                        } else if (i4 == 110) {
                            i6 = 16;
                        } else if (i4 != 122) {
                            i6 = i4 != 244 ? -1 : 64;
                        } else {
                            i6 = 32;
                        }
                        if (i6 == -1) {
                            B.z.k(i4, "Unknown AVC profile: ", "CodecSpecificDataUtil");
                            return null;
                        }
                        switch (i5) {
                            case 10:
                                i7 = -1;
                                i12 = 1;
                                break;
                            case 11:
                                i7 = -1;
                                i12 = 4;
                                break;
                            case 12:
                                i7 = -1;
                                i12 = 8;
                                break;
                            case 13:
                                i12 = 16;
                                i7 = -1;
                                break;
                            default:
                                switch (i5) {
                                    case 20:
                                        i12 = 32;
                                        i7 = -1;
                                        break;
                                    case 21:
                                        i12 = 64;
                                        i7 = -1;
                                        break;
                                    case 22:
                                        i12 = 128;
                                        i7 = -1;
                                        break;
                                    default:
                                        switch (i5) {
                                            case 30:
                                                i12 = 256;
                                                i7 = -1;
                                                break;
                                            case 31:
                                                i12 = 512;
                                                i7 = -1;
                                                break;
                                            case 32:
                                                i12 = 1024;
                                                i7 = -1;
                                                break;
                                            default:
                                                switch (i5) {
                                                    case 40:
                                                        i12 = 2048;
                                                        i7 = -1;
                                                        break;
                                                    case 41:
                                                        i12 = 4096;
                                                        i7 = -1;
                                                        break;
                                                    case 42:
                                                        i12 = 8192;
                                                        i7 = -1;
                                                        break;
                                                    default:
                                                        switch (i5) {
                                                            case 50:
                                                                i7 = -1;
                                                                break;
                                                            case 51:
                                                                i12 = 32768;
                                                                i7 = -1;
                                                                break;
                                                            case 52:
                                                                i12 = 65536;
                                                                i7 = -1;
                                                                break;
                                                            default:
                                                                i7 = -1;
                                                                i12 = -1;
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        if (i12 != i7) {
                            return new Pair(Integer.valueOf(i6), Integer.valueOf(i12));
                        }
                        B.z.k(i5, "Unknown AVC level: ", "CodecSpecificDataUtil");
                        return null;
                    } catch (NumberFormatException unused2) {
                        B.z.o("Ignoring malformed AVC codec string: ", str2, "CodecSpecificDataUtil");
                    }
                    break;
                case 3:
                case 4:
                    return p044r.a.c(str2, strArrSplit, c0128f);
                case 5:
                    if (strArrSplit.length != 3) {
                        B.z.o("Ignoring malformed MP4A codec string: ", str2, "CodecSpecificDataUtil");
                        return null;
                    }
                    try {
                        if ("audio/mp4a-latm".equals(p037o.C.e(Integer.parseInt(strArrSplit[1], 16)))) {
                            int i17 = Integer.parseInt(strArrSplit[2]);
                            int i18 = 17;
                            if (i17 == 17) {
                                i8 = -1;
                            } else {
                                if (i17 != 20) {
                                    i18 = 23;
                                    if (i17 != 23) {
                                        i18 = 29;
                                        if (i17 != 29) {
                                            i18 = 39;
                                            if (i17 != 39) {
                                                i18 = 42;
                                                if (i17 != 42) {
                                                    switch (i17) {
                                                        case 1:
                                                            i8 = -1;
                                                            i18 = 1;
                                                            break;
                                                        case 2:
                                                            i8 = -1;
                                                            i18 = 2;
                                                            break;
                                                        case 3:
                                                            i8 = -1;
                                                            i18 = 3;
                                                            break;
                                                        case 4:
                                                            i8 = -1;
                                                            i18 = 4;
                                                            break;
                                                        case 5:
                                                            i8 = -1;
                                                            i18 = 5;
                                                            break;
                                                        case 6:
                                                            i8 = -1;
                                                            i18 = 6;
                                                            break;
                                                        default:
                                                            i8 = -1;
                                                            i18 = -1;
                                                            break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    i18 = 20;
                                }
                                i8 = -1;
                            }
                            if (i18 != i8) {
                                return new Pair(Integer.valueOf(i18), 0);
                            }
                        }
                    } catch (NumberFormatException unused3) {
                        B.z.o("Ignoring malformed MP4A codec string: ", str2, "CodecSpecificDataUtil");
                    }
                    break;
                case 6:
                    Pair pair = new Pair(num3, num3);
                    if (strArrSplit.length < 3) {
                        B.z.o("Ignoring malformed H263 codec string: ", str2, "CodecSpecificDataUtil");
                        return pair;
                    }
                    try {
                        return new Pair(Integer.valueOf(Integer.parseInt(strArrSplit[1])), Integer.valueOf(Integer.parseInt(strArrSplit[2])));
                    } catch (NumberFormatException unused4) {
                        B.z.o("Ignoring malformed H263 codec string: ", str2, "CodecSpecificDataUtil");
                        return pair;
                    }
                case 7:
                    if (strArrSplit.length < 3) {
                        B.z.o("Ignoring malformed VP9 codec string: ", str2, "CodecSpecificDataUtil");
                        return null;
                    }
                    try {
                        int i19 = Integer.parseInt(strArrSplit[1]);
                        int i20 = Integer.parseInt(strArrSplit[2]);
                        if (i19 == 0) {
                            i9 = 1;
                        } else if (i19 == 1) {
                            i9 = 2;
                        } else if (i19 != 2) {
                            i9 = i19 != 3 ? -1 : 8;
                        } else {
                            i9 = 4;
                        }
                        if (i9 == -1) {
                            B.z.k(i19, "Unknown VP9 profile: ", "CodecSpecificDataUtil");
                            return null;
                        }
                        if (i20 == 10) {
                            i10 = -1;
                            i11 = 1;
                        } else if (i20 == 11) {
                            i10 = -1;
                            i11 = 2;
                        } else if (i20 == 20) {
                            i10 = -1;
                            i11 = 4;
                        } else if (i20 == 21) {
                            i10 = -1;
                            i11 = 8;
                        } else if (i20 == 30) {
                            i10 = -1;
                        } else {
                            if (i20 == 31) {
                                i11 = 32;
                            } else if (i20 == 40) {
                                i11 = 64;
                            } else if (i20 == 41) {
                                i11 = 128;
                            } else if (i20 == 50) {
                                i11 = 256;
                            } else if (i20 != 51) {
                                switch (i20) {
                                    case 60:
                                        i11 = 2048;
                                        break;
                                    case 61:
                                        i11 = 4096;
                                        break;
                                    case 62:
                                        i11 = 8192;
                                        break;
                                    default:
                                        i10 = -1;
                                        i11 = -1;
                                        break;
                                }
                            } else {
                                i11 = 512;
                            }
                            i10 = -1;
                        }
                        if (i11 != i10) {
                            return new Pair(Integer.valueOf(i9), Integer.valueOf(i11));
                        }
                        B.z.k(i20, "Unknown VP9 level: ", "CodecSpecificDataUtil");
                        return null;
                    } catch (NumberFormatException unused5) {
                        B.z.o("Ignoring malformed VP9 codec string: ", str2, "CodecSpecificDataUtil");
                    }
                    break;
                default:
                    return null;
            }
            return null;
        }
        if (strArrSplit.length < 3) {
            B.z.o("Ignoring malformed Dolby Vision codec string: ", str2, "CodecSpecificDataUtil");
            return null;
        }
        Matcher matcher = p044r.a.f4491c.matcher(strArrSplit[1]);
        if (!matcher.matches()) {
            B.z.o("Ignoring malformed Dolby Vision codec string: ", str2, "CodecSpecificDataUtil");
            return null;
        }
        String strGroup = matcher.group(1);
        if (strGroup != null) {
            switch (strGroup.hashCode()) {
                case 1536:
                    num = 8;
                    b3 = !strGroup.equals("00") ? (byte) -1 : (byte) 0;
                    break;
                case 1537:
                    if (!strGroup.equals("01")) {
                        num = 8;
                    } else {
                        num = 8;
                        b3 = 1;
                    }
                    break;
                case 1538:
                    if (!strGroup.equals("02")) {
                        num = 8;
                    } else {
                        num = 8;
                        b3 = 2;
                    }
                    break;
                case 1539:
                    if (!strGroup.equals("03")) {
                        num = 8;
                    } else {
                        num = 8;
                        b3 = 3;
                    }
                    break;
                case 1540:
                    if (!strGroup.equals("04")) {
                        num = 8;
                    } else {
                        num = 8;
                        b3 = 4;
                    }
                    break;
                case 1541:
                    if (!strGroup.equals("05")) {
                        num = 8;
                    } else {
                        num = 8;
                        b3 = 5;
                    }
                    break;
                case 1542:
                    if (!strGroup.equals("06")) {
                        num = 8;
                    } else {
                        num = 8;
                        b3 = 6;
                    }
                    break;
                case 1543:
                    if (!strGroup.equals("07")) {
                        num = 8;
                    } else {
                        num = 8;
                        b3 = 7;
                    }
                    break;
                case 1544:
                    if (!strGroup.equals("08")) {
                        num = 8;
                    } else {
                        num = 8;
                        b3 = 8;
                    }
                    break;
                case 1545:
                    if (!strGroup.equals("09")) {
                        num = 8;
                    } else {
                        num = 8;
                        b3 = 9;
                    }
                    break;
                case 1567:
                    if (!strGroup.equals("10")) {
                        num = 8;
                    } else {
                        num = 8;
                        b3 = 10;
                    }
                    break;
                default:
                    num = 8;
                    break;
            }
            switch (b3) {
                case 0:
                    num2 = num3;
                    break;
                case 1:
                    num2 = 2;
                    break;
                case 2:
                    num2 = 4;
                    break;
                case 3:
                    num2 = num;
                    break;
                case 4:
                    num2 = 16;
                    break;
                case 5:
                    num2 = 32;
                    break;
                case 6:
                    num2 = 64;
                    break;
                case 7:
                    num2 = 128;
                    break;
                case 8:
                    num2 = 256;
                    break;
                case 9:
                    num2 = 512;
                    break;
                case 10:
                    num2 = 1024;
                    break;
            }
            if (num2 == null) {
                B.z.o("Unknown Dolby Vision profile string: ", strGroup, "CodecSpecificDataUtil");
                return null;
            }
            str = strArrSplit[2];
            if (str == null) {
                switch (str) {
                    case "01":
                        break;
                    case "02":
                        num3 = 2;
                        break;
                    case "03":
                        num3 = 4;
                        break;
                    case "04":
                        num3 = num;
                        break;
                    case "05":
                        num3 = 16;
                        break;
                    case "06":
                        num3 = 32;
                        break;
                    case "07":
                        num3 = 64;
                        break;
                    case "08":
                        num3 = 128;
                        break;
                    case "09":
                        num3 = 256;
                        break;
                    case "10":
                        num3 = 512;
                        break;
                    case "11":
                        num3 = 1024;
                        break;
                    case "12":
                        num3 = 2048;
                        break;
                    case "13":
                        num3 = 4096;
                        break;
                    default:
                        num3 = null;
                        break;
                }
            } else {
                num3 = null;
            }
            if (num3 == null) {
                return new Pair(num2, num3);
            }
            B.z.o("Unknown Dolby Vision level string: ", str, "CodecSpecificDataUtil");
            return null;
        }
        num = 8;
        num2 = null;
        if (num2 == null) {
            B.z.o("Unknown Dolby Vision profile string: ", strGroup, "CodecSpecificDataUtil");
            return null;
        }
        str = strArrSplit[2];
        if (str == null) {
            switch (str) {
                case 1537:
                    if (str.equals("01")) {
                    }
                    break;
                case 1538:
                    if (str.equals("02")) {
                    }
                    break;
                case 1539:
                    if (str.equals("03")) {
                    }
                    break;
                case 1540:
                    if (str.equals("04")) {
                    }
                    break;
                case 1541:
                    if (str.equals("05")) {
                    }
                    break;
                case 1542:
                    if (str.equals("06")) {
                    }
                    break;
                case 1543:
                    if (str.equals("07")) {
                    }
                    break;
                case 1544:
                    if (str.equals("08")) {
                    }
                    break;
                case 1545:
                    if (str.equals("09")) {
                    }
                    break;
                case 1567:
                    if (str.equals("10")) {
                    }
                    break;
                case 1568:
                    if (str.equals("11")) {
                    }
                    break;
                case 1569:
                    if (str.equals("12")) {
                    }
                    break;
                case 1570:
                    if (str.equals("13")) {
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
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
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
                Method dump skipped, instruction units count: 1766
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: E.D.d(o.n):android.util.Pair");
        }

        public static synchronized List e(String str, boolean z2, boolean z3) {
            try {
                y yVar = new y(str, z2, z3);
                HashMap map = f478a;
                List list = (List) map.get(yVar);
                if (list != null) {
                    return list;
                }
                B b2 = new B();
                b2.f476j = (z2 || z3) ? 1 : 0;
                ArrayList arrayListF = f(yVar, b2);
                if (z2 && arrayListF.isEmpty() && p044r.w.f4543a <= 23) {
                    arrayListF = f(yVar, new B.k(6));
                    if (!arrayListF.isEmpty()) {
                        p044r.k.w("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + ((q) arrayListF.get(0)).f529a);
                    }
                }
                a(str, arrayListF);
                I iJ = I.j(arrayListF);
                map.put(yVar, iJ);
                return iJ;
            } catch (Throwable th) {
                throw th;
            }
        }

        public static ArrayList f(y yVar, A a2) throws z {
            String strC;
            String str;
            String str2;
            y yVar2 = yVar;
            boolean z2 = yVar2.f609b;
            try {
                ArrayList arrayList = new ArrayList();
                String str3 = yVar2.f608a;
                int iR = a2.r();
                boolean zY = a2.y();
                int i2 = 0;
                while (i2 < iR) {
                    MediaCodecInfo mediaCodecInfoE = a2.e(i2);
                    int i3 = p044r.w.f4543a;
                    if (i3 < 29 || !mediaCodecInfoE.isAlias()) {
                        String name = mediaCodecInfoE.getName();
                        if (h(mediaCodecInfoE, name, zY, str3) && (strC = c(mediaCodecInfoE, name, str3)) != null) {
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoE.getCapabilitiesForType(strC);
                                boolean zX = a2.x("tunneled-playback", strC, capabilitiesForType);
                                boolean zQ = a2.q("tunneled-playback", capabilitiesForType);
                                boolean z3 = yVar2.f610c;
                                if ((z3 || !zQ) && (!z3 || zX)) {
                                    boolean zX2 = a2.x("secure-playback", strC, capabilitiesForType);
                                    boolean zQ2 = a2.q("secure-playback", capabilitiesForType);
                                    if ((z2 || !zQ2) && (!z2 || zX2)) {
                                        boolean zIsHardwareAccelerated = i3 >= 29 ? mediaCodecInfoE.isHardwareAccelerated() : !i(mediaCodecInfoE, str3);
                                        i(mediaCodecInfoE, str3);
                                        if (i3 >= 29) {
                                            mediaCodecInfoE.isVendor();
                                        } else {
                                            String strS = p000a.a.S(mediaCodecInfoE.getName());
                                            if (!strS.startsWith("omx.google.") && !strS.startsWith("c2.android.")) {
                                                strS.startsWith("c2.google.");
                                            }
                                        }
                                        if (!(zY && z2 == zX2) && (zY || z2)) {
                                            boolean z4 = zIsHardwareAccelerated;
                                            str2 = name;
                                            if (!zY && zX2) {
                                                str = strC;
                                                try {
                                                    arrayList.add(q.h(str2 + ".secure", str3, str, capabilitiesForType, z4, true));
                                                    break;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    if (p044r.w.f4543a <= 23 || arrayList.isEmpty()) {
                                                        p044r.k.k("MediaCodecUtil", "Failed to query codec " + str2 + " (" + str + ")");
                                                        throw e;
                                                    }
                                                    p044r.k.k("MediaCodecUtil", "Skipping codec " + str2 + " (failed to query capabilities)");
                                                    i2++;
                                                    yVar2 = yVar;
                                                }
                                            }
                                        } else {
                                            str = strC;
                                            try {
                                                q qVarH = q.h(name, str3, str, capabilitiesForType, zIsHardwareAccelerated, false);
                                                str2 = name;
                                                try {
                                                    arrayList.add(qVarH);
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    str = str;
                                                    if (p044r.w.f4543a <= 23) {
                                                    }
                                                    p044r.k.k("MediaCodecUtil", "Failed to query codec " + str2 + " (" + str + ")");
                                                    throw e;
                                                }
                                            } catch (Exception e4) {
                                                e = e4;
                                                str2 = name;
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e5) {
                                e = e5;
                                str = strC;
                                str2 = name;
                            }
                        }
                    }
                    i2++;
                    yVar2 = yVar;
                }
                return arrayList;
            } catch (Exception e6) {
                throw new z("Failed to query underlying media codecs", e6);
            }
        }

        public static Z g(k kVar, C0136n c0136n, boolean z2, boolean z3) {
            Iterable iterableE;
            String str = c0136n.f4139n;
            kVar.getClass();
            List listE = e(str, z2, z3);
            String strB = b(c0136n);
            if (strB == null) {
                iterableE = Z.f2178n;
            } else {
                kVar.getClass();
                iterableE = e(strB, z2, z3);
            }
            F fI = I.i();
            fI.c(listE);
            fI.c(iterableE);
            return fI.f();
        }

        public static boolean h(MediaCodecInfo mediaCodecInfo, String str, boolean z2, String str2) {
            if (mediaCodecInfo.isEncoder()) {
                return false;
            }
            if (!z2 && str.endsWith(".secure")) {
                return false;
            }
            int i2 = p044r.w.f4543a;
            if (i2 < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(p044r.w.f4545c))) {
                String str3 = p044r.w.f4544b;
                if (str3.startsWith("zeroflte") || str3.startsWith("zerolte") || str3.startsWith("zenlte") || "SC-05G".equals(str3) || "marinelteatt".equals(str3) || "404SC".equals(str3) || "SC-04G".equals(str3) || "SCV31".equals(str3)) {
                    return false;
                }
            }
            return (i2 <= 23 && "audio/eac3-joc".equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
        }

        public static boolean i(MediaCodecInfo mediaCodecInfo, String str) {
            if (p044r.w.f4543a >= 29) {
                return mediaCodecInfo.isSoftwareOnly();
            }
            if (p037o.C.i(str)) {
                return true;
            }
            String strS = p000a.a.S(mediaCodecInfo.getName());
            if (strS.startsWith("arc.")) {
                return false;
            }
            if (strS.startsWith("omx.google.") || strS.startsWith("omx.ffmpeg.")) {
                return true;
            }
            if ((strS.startsWith("omx.sec.") && strS.contains(".sw.")) || strS.equals("omx.qcom.video.decoder.hevcswvdec") || strS.startsWith("c2.android.") || strS.startsWith("c2.google.")) {
                return true;
            }
            return (strS.startsWith("omx.") || strS.startsWith("c2.")) ? false : true;
        }
    }
