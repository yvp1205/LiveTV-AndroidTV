package E;

import S0.F;
import S0.I;
import S0.Z;
import T.K;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import java.util.List;
import java.util.Objects;
import p037o.C0128f;
import p037o.C0136n;
import p052v.C0156h;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MediaCodecInfo.CodecCapabilities f532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f534f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f535g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f536h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f537i;

    public q(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z2, boolean z3, boolean z4, boolean z5) {
        str.getClass();
        this.f529a = str;
        this.f530b = str2;
        this.f531c = str3;
        this.f532d = codecCapabilities;
        this.f535g = z2;
        this.f533e = z3;
        this.f534f = z4;
        this.f536h = z5;
        this.f537i = p037o.C.l(str2);
    }

    public static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i2, int i3, double d2) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        Point point = new Point(p044r.w.f(i2, widthAlignment) * widthAlignment, p044r.w.f(i3, heightAlignment) * heightAlignment);
        int i4 = point.x;
        int i5 = point.y;
        return (d2 == -1.0d || d2 < 1.0d) ? videoCapabilities.isSizeSupported(i4, i5) : videoCapabilities.areSizeAndRateSupported(i4, i5, Math.floor(d2));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    public static q h(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z2, boolean z3) {
        boolean z4;
        if (codecCapabilities == null || !codecCapabilities.isFeatureSupported("adaptive-playback")) {
            z4 = false;
        } else {
            if (p044r.w.f4543a <= 22) {
                String str4 = p044r.w.f4546d;
                if (("ODROID-XU3".equals(str4) || "Nexus 10".equals(str4)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str))) {
                    z4 = false;
                }
            }
            z4 = true;
        }
        if (codecCapabilities != null) {
            codecCapabilities.isFeatureSupported("tunneled-playback");
        }
        return new q(str, str2, str3, codecCapabilities, z2, z4, z3 || (codecCapabilities != null && codecCapabilities.isFeatureSupported("secure-playback")), p044r.w.f4543a >= 35 && codecCapabilities != null && codecCapabilities.isFeatureSupported("detached-surface"));
    }

    public final C0156h b(C0136n c0136n, C0136n c0136n2) {
        C0136n c0136n3;
        C0136n c0136n4;
        String str = c0136n.f4139n;
        C0128f c0128f = c0136n.f4115B;
        String str2 = c0136n2.f4139n;
        C0128f c0128f2 = c0136n2.f4115B;
        int i2 = p044r.w.f4543a;
        int i3 = !Objects.equals(str, str2) ? 8 : 0;
        if (this.f537i) {
            if (c0136n.f4149x != c0136n2.f4149x) {
                i3 |= 1024;
            }
            if (!this.f533e && (c0136n.f4146u != c0136n2.f4146u || c0136n.f4147v != c0136n2.f4147v)) {
                i3 |= 512;
            }
            if ((!C0128f.e(c0128f) || !C0128f.e(c0128f2)) && !Objects.equals(c0128f, c0128f2)) {
                i3 |= 2048;
            }
            if (p044r.w.f4546d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.f529a) && !c0136n.b(c0136n2)) {
                i3 |= 2;
            }
            if (i3 == 0) {
                return new C0156h(this.f529a, c0136n, c0136n2, c0136n.b(c0136n2) ? 3 : 2, 0);
            }
            c0136n3 = c0136n;
            c0136n4 = c0136n2;
        } else {
            c0136n3 = c0136n;
            c0136n4 = c0136n2;
            if (c0136n3.f4116C != c0136n4.f4116C) {
                i3 |= 4096;
            }
            if (c0136n3.f4117D != c0136n4.f4117D) {
                i3 |= 8192;
            }
            if (c0136n3.f4118E != c0136n4.f4118E) {
                i3 |= 16384;
            }
            String str3 = this.f530b;
            if (i3 == 0 && "audio/mp4a-latm".equals(str3)) {
                Pair pairD = D.d(c0136n3);
                Pair pairD2 = D.d(c0136n4);
                if (pairD != null && pairD2 != null) {
                    int iIntValue = ((Integer) pairD.first).intValue();
                    int iIntValue2 = ((Integer) pairD2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new C0156h(this.f529a, c0136n3, c0136n4, 3, 0);
                    }
                }
            }
            if (!c0136n3.b(c0136n4)) {
                i3 |= 32;
            }
            if ("audio/opus".equals(str3)) {
                i3 |= 2;
            }
            if (i3 == 0) {
                return new C0156h(this.f529a, c0136n3, c0136n4, 1, 0);
            }
        }
        return new C0156h(this.f529a, c0136n3, c0136n4, 0, i3);
    }

    public final boolean c(C0136n c0136n, boolean z2) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        Pair pair;
        String strB;
        int i2;
        Pair pairD = D.d(c0136n);
        String str = c0136n.f4139n;
        int i3 = 4;
        String str2 = this.f531c;
        if (str != null && str.equals("video/mv-hevc")) {
            String strM = p037o.C.m(str2);
            if (strM.equals("video/mv-hevc")) {
                return true;
            }
            if (strM.equals("video/hevc")) {
                List list = c0136n.f4142q;
                int i4 = 0;
                loop0: while (true) {
                    if (i4 >= list.size()) {
                        pair = null;
                        strB = null;
                        break;
                    }
                    byte[] bArr = (byte[]) list.get(i4);
                    int length = bArr.length;
                    int i5 = 3;
                    if (length > 3) {
                        boolean[] zArr = new boolean[3];
                        F fI = I.i();
                        int i6 = 0;
                        while (i6 < bArr.length) {
                            int iB = p046s.o.b(bArr, i6, bArr.length, zArr);
                            if (iB != bArr.length) {
                                fI.a(Integer.valueOf(iB));
                            }
                            i6 = iB + 3;
                        }
                        Z zF = fI.f();
                        int i7 = 0;
                        while (i7 < zF.m) {
                            if (((Integer) zF.get(i7)).intValue() + i5 < length) {
                                K k2 = new K(bArr, ((Integer) zF.get(i7)).intValue() + i5, length);
                                io.flutter.plugin.editing.l lVarD = p046s.o.d(k2);
                                if (lVarD.f3110a == 33 && lVarD.f3111b == 0) {
                                    k2.t(4);
                                    int i8 = k2.i(3);
                                    k2.s();
                                    pair = null;
                                    p046s.h hVarE = p046s.o.e(k2, true, i8, null);
                                    strB = p044r.a.b(hVarE.f4665a, hVarE.f4666b, hVarE.f4667c, hVarE.f4668d, hVarE.f4669e, hVarE.f4670f);
                                    break loop0;
                                }
                                i2 = 3;
                            } else {
                                i2 = i5;
                            }
                            i7++;
                            i5 = i2;
                        }
                    }
                    i4++;
                }
                if (strB == null) {
                    pairD = pair;
                } else {
                    String strTrim = strB.trim();
                    int i9 = p044r.w.f4543a;
                    pairD = p044r.a.c(strB, strTrim.split("\\.", -1), c0136n.f4115B);
                }
            }
        }
        if (pairD == null) {
            return true;
        }
        int iIntValue = ((Integer) pairD.first).intValue();
        int iIntValue2 = ((Integer) pairD.second).intValue();
        boolean zEquals = "video/dolby-vision".equals(str);
        String str3 = this.f530b;
        if (zEquals) {
            if ("video/avc".equals(str3)) {
                iIntValue = 8;
            } else if ("video/hevc".equals(str3)) {
                iIntValue = 2;
            }
            iIntValue2 = 0;
        }
        if (!this.f537i && iIntValue != 42) {
            return true;
        }
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f532d;
        if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
        }
        if (p044r.w.f4543a <= 23 && "video/x-vnd.on2.vp9".equals(str3) && codecProfileLevelArr.length == 0) {
            int iIntValue3 = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
            if (iIntValue3 >= 180000000) {
                i3 = 1024;
            } else if (iIntValue3 >= 120000000) {
                i3 = 512;
            } else if (iIntValue3 >= 60000000) {
                i3 = 256;
            } else if (iIntValue3 >= 30000000) {
                i3 = 128;
            } else if (iIntValue3 >= 18000000) {
                i3 = 64;
            } else if (iIntValue3 >= 12000000) {
                i3 = 32;
            } else if (iIntValue3 >= 7200000) {
                i3 = 16;
            } else if (iIntValue3 >= 3600000) {
                i3 = 8;
            } else if (iIntValue3 < 1800000) {
                i3 = iIntValue3 >= 800000 ? 2 : 1;
            }
            MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
            codecProfileLevel.profile = 1;
            codecProfileLevel.level = i3;
            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel2 : codecProfileLevelArr) {
            if (codecProfileLevel2.profile == iIntValue && (codecProfileLevel2.level >= iIntValue2 || !z2)) {
                if (!"video/hevc".equals(str3) || 2 != iIntValue) {
                    return true;
                }
                String str4 = p044r.w.f4544b;
                if (!"sailfish".equals(str4) && !"marlin".equals(str4)) {
                    return true;
                }
            }
        }
        g("codec.profileLevel, " + c0136n.f4137k + ", " + str2);
        return false;
    }

    public final boolean d(C0136n c0136n) {
        int i2;
        int i3;
        String str = c0136n.f4139n;
        String str2 = this.f530b;
        if ((!str2.equals(str) && !str2.equals(D.b(c0136n))) || !c(c0136n, true)) {
            return false;
        }
        if (this.f537i) {
            int i4 = c0136n.f4146u;
            if (i4 > 0 && (i3 = c0136n.f4147v) > 0) {
                return f(i4, i3, c0136n.f4148w);
            }
        } else {
            int i5 = c0136n.f4117D;
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.f532d;
            if (i5 != -1) {
                if (codecCapabilities == null) {
                    g("sampleRate.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities == null) {
                    g("sampleRate.aCaps");
                    return false;
                }
                if (!audioCapabilities.isSampleRateSupported(i5)) {
                    g("sampleRate.support, " + i5);
                    return false;
                }
            }
            int i6 = c0136n.f4116C;
            if (i6 != -1) {
                if (codecCapabilities == null) {
                    g("channelCount.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities2 == null) {
                    g("channelCount.aCaps");
                    return false;
                }
                int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                if (maxInputChannelCount <= 1 && ((p044r.w.f4543a < 26 || maxInputChannelCount <= 0) && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2))) {
                    if ("audio/ac3".equals(str2)) {
                        i2 = 6;
                    } else {
                        i2 = "audio/eac3".equals(str2) ? 16 : 30;
                    }
                    p044r.k.w("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + this.f529a + ", [" + maxInputChannelCount + " to " + i2 + "]");
                    maxInputChannelCount = i2;
                }
                if (maxInputChannelCount < i6) {
                    g("channelCount.support, " + i6);
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean e(C0136n c0136n) {
        if (this.f537i) {
            return this.f533e;
        }
        Pair pairD = D.d(c0136n);
        return pairD != null && ((Integer) pairD.first).intValue() == 42;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:49:0x008b  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00b8  */
    public final boolean f(int i2, int i3, double d2) {
        String str;
        char c2;
        Boolean bool;
        List supportedPerformancePoints;
        boolean z2;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f532d;
        if (codecCapabilities == null) {
            g("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            g("sizeAndRate.vCaps");
            return false;
        }
        int i4 = p044r.w.f4543a;
        if (i4 >= 29) {
            if (i4 < 29 || (((bool = p000a.a.f2553j) != null && bool.booleanValue()) || (supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints()) == null || supportedPerformancePoints.isEmpty())) {
                c2 = 0;
            } else {
                r.m();
                MediaCodecInfo.VideoCapabilities.PerformancePoint performancePointF = r.f(i2, i3, (int) d2);
                int i5 = 0;
                while (true) {
                    if (i5 >= supportedPerformancePoints.size()) {
                        c2 = 1;
                        break;
                    }
                    if (r.g(supportedPerformancePoints.get(i5)).covers(performancePointF)) {
                        c2 = 2;
                        break;
                    }
                    i5++;
                }
                if (c2 == 1 && p000a.a.f2553j == null) {
                    if (i4 >= 35) {
                        z2 = false;
                    } else {
                        int iY = p000a.a.y(false);
                        int iY2 = p000a.a.y(true);
                        if (iY != 0 && (iY2 != 0 ? iY == 2 && iY2 == 2 : iY == 2)) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                    }
                    p000a.a.f2553j = Boolean.valueOf(z2);
                    if (z2) {
                        c2 = 0;
                    }
                }
            }
            if (c2 != 2) {
                if (c2 == 1) {
                    g("sizeAndRate.cover, " + i2 + "x" + i3 + "@" + d2);
                    return false;
                }
                if (!a(videoCapabilities, i2, i3, d2)) {
                    if (i2 < i3) {
                        str = this.f529a;
                        if ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str)) {
                            p044r.k.j("MediaCodecInfo", "AssumedSupport [" + ("sizeAndRate.rotated, " + i2 + "x" + i3 + "@" + d2) + "] [" + str + ", " + this.f530b + "] [" + p044r.w.f4547e + "]");
                            return true;
                        }
                        p044r.k.j("MediaCodecInfo", "AssumedSupport [" + ("sizeAndRate.rotated, " + i2 + "x" + i3 + "@" + d2) + "] [" + str + ", " + this.f530b + "] [" + p044r.w.f4547e + "]");
                        return true;
                    }
                    g("sizeAndRate.support, " + i2 + "x" + i3 + "@" + d2);
                    return false;
                }
            }
        } else if (!a(videoCapabilities, i2, i3, d2)) {
            if (i2 < i3) {
                str = this.f529a;
                if (("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(p044r.w.f4544b)) && a(videoCapabilities, i3, i2, d2)) {
                    p044r.k.j("MediaCodecInfo", "AssumedSupport [" + ("sizeAndRate.rotated, " + i2 + "x" + i3 + "@" + d2) + "] [" + str + ", " + this.f530b + "] [" + p044r.w.f4547e + "]");
                    return true;
                }
            }
            g("sizeAndRate.support, " + i2 + "x" + i3 + "@" + d2);
            return false;
        }
        return true;
    }

    public final void g(String str) {
        p044r.k.j("MediaCodecInfo", "NoSupport [" + str + "] [" + this.f529a + ", " + this.f530b + "] [" + p044r.w.f4547e + "]");
    }

    public final String toString() {
        return this.f529a;
    }
}
