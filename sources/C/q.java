package C;

import B.x;
import S0.I;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p037o.AbstractC0127e;
import p037o.B;
import p037o.C;
import p037o.C0132j;
import p037o.C0133k;
import p037o.C0135m;
import p037o.C0136n;
import p037o.D;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class q implements P.r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final m f390j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final j f391k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Pattern f376l = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");
    public static final Pattern m = Pattern.compile("VIDEO=\"(.+?)\"");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Pattern f377n = Pattern.compile("AUDIO=\"(.+?)\"");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Pattern f378o = Pattern.compile("SUBTITLES=\"(.+?)\"");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Pattern f379p = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Pattern f380q = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Pattern f381r = Pattern.compile("CHANNELS=\"(.+?)\"");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Pattern f382s = Pattern.compile("CODECS=\"(.+?)\"");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Pattern f383t = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Pattern f384u = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Pattern f385v = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Pattern f386w = Pattern.compile("DURATION=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Pattern f387x = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Pattern f388y = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final Pattern f389z = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final Pattern f341A = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final Pattern f342B = a("CAN-SKIP-DATERANGES");

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final Pattern f343C = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final Pattern f344D = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final Pattern f345E = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final Pattern f346F = a("CAN-BLOCK-RELOAD");

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final Pattern f347G = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final Pattern f348H = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final Pattern f349I = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final Pattern f350J = Pattern.compile("LAST-MSN=(\\d+)\\b");

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final Pattern f351K = Pattern.compile("LAST-PART=(\\d+)\\b");

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final Pattern f352L = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final Pattern f353M = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final Pattern f354N = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final Pattern f355O = Pattern.compile("BYTERANGE-START=(\\d+)\\b");

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final Pattern f356P = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final Pattern f357Q = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final Pattern f358R = Pattern.compile("KEYFORMAT=\"(.+?)\"");

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final Pattern f359S = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final Pattern f360T = Pattern.compile("URI=\"(.+?)\"");

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final Pattern f361U = Pattern.compile("IV=([^,.*]+)");

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final Pattern f362V = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
    public static final Pattern W = Pattern.compile("TYPE=(PART|MAP)");

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final Pattern f363X = Pattern.compile("LANGUAGE=\"(.+?)\"");

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final Pattern f364Y = Pattern.compile("NAME=\"(.+?)\"");

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final Pattern f365Z = Pattern.compile("GROUP-ID=\"(.+?)\"");
    public static final Pattern a0 = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final Pattern f366b0 = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final Pattern f367c0 = a("AUTOSELECT");

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final Pattern f368d0 = a("DEFAULT");

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final Pattern f369e0 = a("FORCED");

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final Pattern f370f0 = a("INDEPENDENT");

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final Pattern f371g0 = a("GAP");

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final Pattern f372h0 = a("PRECISE");

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final Pattern f373i0 = Pattern.compile("VALUE=\"(.+?)\"");

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final Pattern f374j0 = Pattern.compile("IMPORT=\"(.+?)\"");

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final Pattern f375k0 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    public q(m mVar, j jVar) {
        this.f390j = mVar;
        this.f391k = jVar;
    }

    public static Pattern a(String str) {
        return Pattern.compile(str.concat("=(NO|YES)"));
    }

    public static C0133k b(String str, C0132j[] c0132jArr) {
        C0132j[] c0132jArr2 = new C0132j[c0132jArr.length];
        for (int i2 = 0; i2 < c0132jArr.length; i2++) {
            C0132j c0132j = c0132jArr[i2];
            c0132jArr2[i2] = new C0132j(c0132j.f4071k, c0132j.f4072l, c0132j.m, null);
        }
        return new C0133k(str, true, c0132jArr2);
    }

    public static C0132j c(String str, String str2, HashMap map) throws D {
        String strI = i(str, f359S, "1", map);
        boolean zEquals = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2);
        Pattern pattern = f360T;
        if (zEquals) {
            String strJ = j(str, pattern, map);
            return new C0132j(AbstractC0127e.f4059d, null, "video/mp4", Base64.decode(strJ.substring(strJ.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            UUID uuid = AbstractC0127e.f4059d;
            int i2 = w.f4543a;
            return new C0132j(uuid, null, "hls", str.getBytes(StandardCharsets.UTF_8));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(strI)) {
            return null;
        }
        String strJ2 = j(str, pattern, map);
        byte[] bArrDecode = Base64.decode(strJ2.substring(strJ2.indexOf(44)), 0);
        UUID uuid2 = AbstractC0127e.f4060e;
        return new C0132j(uuid2, null, "video/mp4", p035n0.q.a(uuid2, null, bArrDecode));
    }

    /* JADX WARN: Code duplicated, block: B:275:0x078e  */
    /* JADX WARN: Code duplicated, block: B:277:0x07ab  */
    /* JADX WARN: Code duplicated, block: B:280:0x07c5  */
    /* JADX WARN: Code duplicated, block: B:281:0x07c8  */
    /* JADX WARN: Multi-variable type inference failed */
    public static j d(m mVar, j jVar, p pVar, String str) throws D, o {
        ArrayList arrayList;
        String str2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i2;
        C0133k c0133k;
        long j2;
        C0133k c0133k2;
        g gVar;
        C0133k c0133k3;
        String str3;
        C0133k c0133kB;
        g gVar2;
        long j3;
        long j4;
        int i3;
        m mVar2 = mVar;
        jVar = jVar;
        boolean z2 = mVar2.f337c;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        i iVar = new i(-9223372036854775807L, false, -9223372036854775807L, -9223372036854775807L, false);
        TreeMap treeMap = new TreeMap();
        boolean z3 = z2;
        String strI = "";
        long j5 = -9223372036854775807L;
        long j6 = 0;
        long J2 = 0;
        long j7 = 0;
        long j8 = 0;
        long j9 = 0;
        long jLongValue = 0;
        long j10 = 0;
        long j11 = -1;
        boolean zF = false;
        e eVar = null;
        int i4 = 0;
        C0133k c0133k4 = null;
        g gVar3 = null;
        C0133k c0133k5 = null;
        int i5 = 0;
        String strJ = null;
        String strI2 = null;
        boolean z4 = false;
        int i6 = 0;
        boolean z5 = false;
        int i7 = 0;
        String str4 = null;
        boolean z6 = false;
        boolean z7 = false;
        long j12 = -9223372036854775807L;
        long j13 = -9223372036854775807L;
        long j14 = 0;
        int i8 = 1;
        while (pVar.o()) {
            String strQ = pVar.q();
            if (strQ.startsWith("#EXT")) {
                arrayList7.add(strQ);
            }
            if (strQ.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String strJ2 = j(strQ, f389z, map);
                if ("VOD".equals(strJ2)) {
                    i4 = 1;
                } else if ("EVENT".equals(strJ2)) {
                    i4 = 2;
                }
            } else if (strQ.equals("#EXT-X-I-FRAMES-ONLY")) {
                z6 = true;
            } else {
                if (strQ.startsWith("#EXT-X-START")) {
                    double d2 = Double.parseDouble(j(strQ, f352L, Collections.EMPTY_MAP));
                    arrayList = arrayList7;
                    iVar = iVar;
                    zF = f(strQ, f372h0);
                    j5 = (long) (d2 * 1000000.0d);
                } else {
                    arrayList = arrayList7;
                    iVar = iVar;
                    if (strQ.startsWith("#EXT-X-SERVER-CONTROL")) {
                        double dG = g(strQ, f341A);
                        long j15 = dG == -9.223372036854776E18d ? -9223372036854775807L : (long) (dG * 1000000.0d);
                        boolean zF2 = f(strQ, f342B);
                        double dG2 = g(strQ, f344D);
                        long j16 = dG2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dG2 * 1000000.0d);
                        double dG3 = g(strQ, f345E);
                        iVar = new i(j15, zF2, j16, dG3 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dG3 * 1000000.0d), f(strQ, f346F));
                    } else if (strQ.startsWith("#EXT-X-PART-INF")) {
                        j13 = (long) (Double.parseDouble(j(strQ, f387x, Collections.EMPTY_MAP)) * 1000000.0d);
                    } else {
                        boolean zStartsWith = strQ.startsWith("#EXT-X-MAP");
                        Pattern pattern = f354N;
                        zF = zF;
                        Pattern pattern2 = f360T;
                        if (zStartsWith) {
                            String strJ3 = j(strQ, pattern2, map);
                            String strI3 = i(strQ, pattern, null, map);
                            if (strI3 != null) {
                                int i9 = w.f4543a;
                                String[] strArrSplit = strI3.split("@", -1);
                                j11 = Long.parseLong(strArrSplit[i6]);
                                if (strArrSplit.length > 1) {
                                    j8 = Long.parseLong(strArrSplit[1]);
                                }
                            }
                            long j17 = j11;
                            if (j17 == -1) {
                                j8 = 0;
                            }
                            if (strJ != null && strI2 == null) {
                                throw D.b("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.", null);
                            }
                            String str5 = strJ;
                            g gVar4 = new g(strJ3, j8, j17, str5, strI2);
                            strJ = str5;
                            String str6 = strI2;
                            if (j17 != -1) {
                                j8 += j17;
                            }
                            arrayList7 = arrayList;
                            gVar3 = gVar4;
                            j11 = -1;
                            iVar = iVar;
                            zF = zF;
                            strI2 = str6;
                        } else {
                            arrayList7 = arrayList;
                            strI2 = strI2;
                            ArrayList arrayList8 = arrayList5;
                            ArrayList arrayList9 = arrayList6;
                            if (strQ.startsWith("#EXT-X-TARGETDURATION")) {
                                j12 = ((long) Integer.parseInt(j(strQ, f385v, Collections.EMPTY_MAP))) * 1000000;
                            } else if (strQ.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                                j7 = Long.parseLong(j(strQ, f347G, Collections.EMPTY_MAP));
                                j14 = j7;
                            } else if (strQ.startsWith("#EXT-X-VERSION")) {
                                i8 = Integer.parseInt(j(strQ, f388y, Collections.EMPTY_MAP));
                            } else {
                                if (strQ.startsWith("#EXT-X-DEFINE")) {
                                    String strI4 = i(strQ, f374j0, null, map);
                                    if (strI4 != null) {
                                        String str7 = (String) mVar2.f333j.get(strI4);
                                        if (str7 != null) {
                                            map.put(strI4, str7);
                                        }
                                    } else {
                                        map.put(j(strQ, f364Y, map), j(strQ, f373i0, map));
                                    }
                                    str2 = str4;
                                } else if (strQ.startsWith("#EXTINF")) {
                                    jLongValue = new BigDecimal(j(strQ, f348H, Collections.EMPTY_MAP)).multiply(new BigDecimal(1000000L)).longValue();
                                    strI = i(strQ, f349I, "", map);
                                } else if (strQ.startsWith("#EXT-X-SKIP")) {
                                    int i10 = Integer.parseInt(j(strQ, f343C, Collections.EMPTY_MAP));
                                    p044r.k.g((jVar == null || !arrayList4.isEmpty()) ? i6 : 1);
                                    int i11 = w.f4543a;
                                    long j18 = jVar.f306k;
                                    I i12 = jVar.f312r;
                                    int i13 = (int) (j14 - j18);
                                    int i14 = i10 + i13;
                                    if (i13 < 0 || i14 > i12.size()) {
                                        throw new o();
                                    }
                                    long j19 = j9;
                                    strI2 = strI2;
                                    while (i13 < i14) {
                                        g gVar5 = (g) i12.get(i13);
                                        if (j14 != jVar.f306k) {
                                            int i15 = (jVar.f305j - i7) + gVar5.m;
                                            I i16 = gVar5.f283v;
                                            ArrayList arrayList10 = new ArrayList();
                                            int i17 = i6;
                                            long j20 = j19;
                                            while (i17 < i16.size()) {
                                                e eVar2 = (e) i16.get(i17);
                                                arrayList10.add(new e(eVar2.f284j, eVar2.f285k, eVar2.f286l, i15, j20, eVar2.f288o, eVar2.f289p, eVar2.f290q, eVar2.f291r, eVar2.f292s, eVar2.f293t, eVar2.f277u, eVar2.f278v));
                                                j20 += eVar2.f286l;
                                                i17++;
                                                i14 = i14;
                                            }
                                            i3 = i14;
                                            gVar5 = new g(gVar5.f284j, gVar5.f285k, gVar5.f282u, gVar5.f286l, i15, j19, gVar5.f288o, gVar5.f289p, gVar5.f290q, gVar5.f291r, gVar5.f292s, gVar5.f293t, arrayList10);
                                        } else {
                                            i3 = i14;
                                        }
                                        arrayList4.add(gVar5);
                                        long j21 = gVar5.f286l;
                                        String str8 = gVar5.f290q;
                                        j19 += j21;
                                        long j22 = gVar5.f292s;
                                        if (j22 != -1) {
                                            j8 = gVar5.f291r + j22;
                                        }
                                        int i18 = gVar5.m;
                                        g gVar6 = gVar5.f285k;
                                        C0133k c0133k6 = gVar5.f288o;
                                        String str9 = gVar5.f289p;
                                        if (str8 == null || !str8.equals(Long.toHexString(j7))) {
                                            strI2 = str8;
                                        }
                                        j7++;
                                        i13++;
                                        i5 = i18;
                                        gVar3 = gVar6;
                                        strJ = str9;
                                        c0133k4 = c0133k6;
                                        i14 = i3;
                                        j6 = j19;
                                        jVar = jVar;
                                    }
                                    mVar2 = mVar;
                                    jVar = jVar;
                                    iVar = iVar;
                                    zF = zF;
                                    arrayList7 = arrayList7;
                                    arrayList6 = arrayList9;
                                    arrayList5 = arrayList8;
                                    j9 = j19;
                                } else if (strQ.startsWith("#EXT-X-KEY")) {
                                    String strJ4 = j(strQ, f357Q, map);
                                    String strI5 = i(strQ, f358R, "identity", map);
                                    if ("NONE".equals(strJ4)) {
                                        treeMap.clear();
                                        c0133k4 = null;
                                        strJ = null;
                                        strI2 = null;
                                    } else {
                                        strI2 = i(strQ, f361U, null, map);
                                        if (!"identity".equals(strI5)) {
                                            String str10 = str4;
                                            str4 = str10 == null ? ("SAMPLE-AES-CENC".equals(strJ4) || "SAMPLE-AES-CTR".equals(strJ4)) ? "cenc" : "cbcs" : str10;
                                            C0132j c0132jC = c(strQ, strI5, map);
                                            if (c0132jC != null) {
                                                treeMap.put(strI5, c0132jC);
                                                c0133k4 = null;
                                            }
                                            strJ = null;
                                        } else if ("AES-128".equals(strJ4)) {
                                            strJ = j(strQ, pattern2, map);
                                            strI2 = strI2;
                                        }
                                        strJ = null;
                                    }
                                    mVar2 = mVar;
                                    jVar = jVar;
                                    arrayList7 = arrayList7;
                                    arrayList6 = arrayList9;
                                    arrayList5 = arrayList8;
                                } else {
                                    str2 = str4;
                                    if (strQ.startsWith("#EXT-X-BYTERANGE")) {
                                        String strJ5 = j(strQ, f353M, map);
                                        int i19 = w.f4543a;
                                        String[] strArrSplit2 = strJ5.split("@", -1);
                                        j11 = Long.parseLong(strArrSplit2[i6]);
                                        if (strArrSplit2.length > 1) {
                                            j8 = Long.parseLong(strArrSplit2[1]);
                                        }
                                    } else if (strQ.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                        i7 = Integer.parseInt(strQ.substring(strQ.indexOf(58) + 1));
                                        mVar2 = mVar;
                                        jVar = jVar;
                                        str4 = str2;
                                        iVar = iVar;
                                        zF = zF;
                                        strI2 = strI2;
                                        arrayList7 = arrayList7;
                                        arrayList6 = arrayList9;
                                        arrayList5 = arrayList8;
                                        z5 = true;
                                    } else if (strQ.equals("#EXT-X-DISCONTINUITY")) {
                                        i5++;
                                    } else if (strQ.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                        if (J2 == 0) {
                                            J2 = w.J(w.M(strQ.substring(strQ.indexOf(58) + 1))) - j9;
                                        }
                                    } else if (strQ.equals("#EXT-X-GAP")) {
                                        mVar2 = mVar;
                                        jVar = jVar;
                                        str4 = str2;
                                        iVar = iVar;
                                        zF = zF;
                                        strI2 = strI2;
                                        arrayList7 = arrayList7;
                                        arrayList6 = arrayList9;
                                        arrayList5 = arrayList8;
                                        z7 = true;
                                    } else if (strQ.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                        mVar2 = mVar;
                                        jVar = jVar;
                                        str4 = str2;
                                        iVar = iVar;
                                        zF = zF;
                                        strI2 = strI2;
                                        arrayList7 = arrayList7;
                                        arrayList6 = arrayList9;
                                        arrayList5 = arrayList8;
                                        z3 = true;
                                    } else if (strQ.equals("#EXT-X-ENDLIST")) {
                                        mVar2 = mVar;
                                        jVar = jVar;
                                        str4 = str2;
                                        iVar = iVar;
                                        zF = zF;
                                        strI2 = strI2;
                                        arrayList7 = arrayList7;
                                        arrayList6 = arrayList9;
                                        arrayList5 = arrayList8;
                                        z4 = true;
                                    } else {
                                        if (strQ.startsWith("#EXT-X-RENDITION-REPORT")) {
                                            long jH = h(strQ, f350J);
                                            Matcher matcher = f351K.matcher(strQ);
                                            if (matcher.find()) {
                                                String strGroup = matcher.group(1);
                                                strGroup.getClass();
                                                i2 = Integer.parseInt(strGroup);
                                            } else {
                                                i2 = -1;
                                            }
                                            f fVar = new f(i2, jH, Uri.parse(p044r.k.t(str, j(strQ, pattern2, map))));
                                            arrayList2 = arrayList9;
                                            arrayList2.add(fVar);
                                        } else {
                                            arrayList2 = arrayList9;
                                            if (!strQ.startsWith("#EXT-X-PRELOAD-HINT")) {
                                                C0133k c0133kB2 = c0133k5;
                                                g gVar7 = gVar3;
                                                if (strQ.startsWith("#EXT-X-PART")) {
                                                    String hexString = strJ == null ? null : strI2 != null ? strI2 : Long.toHexString(j7);
                                                    String strJ6 = j(strQ, pattern2, map);
                                                    long j23 = (long) (Double.parseDouble(j(strQ, f386w, Collections.EMPTY_MAP)) * 1000000.0d);
                                                    boolean zF3 = f(strQ, f370f0) | (z3 && arrayList8.isEmpty());
                                                    boolean zF4 = f(strQ, f371g0);
                                                    String strI6 = i(strQ, pattern, null, map);
                                                    if (strI6 != null) {
                                                        int i20 = w.f4543a;
                                                        String[] strArrSplit3 = strI6.split("@", -1);
                                                        long j24 = Long.parseLong(strArrSplit3[0]);
                                                        if (strArrSplit3.length > 1) {
                                                            j10 = Long.parseLong(strArrSplit3[1]);
                                                        }
                                                        j2 = j24;
                                                    } else {
                                                        j2 = -1;
                                                    }
                                                    long j25 = j2 == -1 ? 0L : j10;
                                                    if (c0133k4 != null || treeMap.isEmpty()) {
                                                        c0133k2 = c0133k4;
                                                    } else {
                                                        C0132j[] c0132jArr = (C0132j[]) treeMap.values().toArray(new C0132j[0]);
                                                        C0133k c0133k7 = new C0133k(str2, true, c0132jArr);
                                                        if (c0133kB2 == null) {
                                                            c0133kB2 = b(str2, c0132jArr);
                                                        }
                                                        c0133k2 = c0133k7;
                                                    }
                                                    long j26 = j6;
                                                    arrayList8.add(new e(strJ6, gVar7, j23, i5, j26, c0133k2, strJ, hexString, j25, j2, zF4, zF3, false));
                                                    j6 = j26 + j23;
                                                    if (j2 != -1) {
                                                        j25 += j2;
                                                    }
                                                    j10 = j25;
                                                    c0133k5 = c0133kB2;
                                                    gVar3 = gVar7;
                                                    arrayList5 = arrayList8;
                                                    str4 = str2;
                                                    c0133k4 = c0133k2;
                                                    i6 = 0;
                                                    arrayList6 = arrayList2;
                                                    mVar2 = mVar;
                                                } else {
                                                    gVar3 = gVar7;
                                                    j6 = j6;
                                                    arrayList3 = arrayList8;
                                                    if (strQ.startsWith("#")) {
                                                        c0133k5 = c0133kB2;
                                                        strJ = strJ;
                                                        j11 = j11;
                                                        z7 = z7;
                                                        strI = strI;
                                                        gVar3 = gVar3;
                                                        arrayList5 = arrayList3;
                                                        str4 = str2;
                                                        strI = strI;
                                                        j6 = j6;
                                                        strJ = strJ;
                                                        j11 = j11;
                                                        z7 = z7;
                                                        i6 = 0;
                                                        arrayList6 = arrayList2;
                                                        mVar2 = mVar;
                                                    } else {
                                                        String hexString2 = strJ == null ? null : strI2 != null ? strI2 : Long.toHexString(j7);
                                                        long j27 = j7 + 1;
                                                        String strK = k(strQ, map);
                                                        g gVar8 = (g) map2.get(strK);
                                                        if (j11 == -1) {
                                                            gVar = gVar8;
                                                            j8 = 0;
                                                        } else {
                                                            if (z6 && gVar3 == null && gVar8 == null) {
                                                                gVar8 = new g(strK, 0L, j8, null, null);
                                                                map2.put(strK, gVar8);
                                                            }
                                                            gVar = gVar8;
                                                        }
                                                        if (c0133k4 != null || treeMap.isEmpty()) {
                                                            c0133k3 = c0133kB2;
                                                            str3 = strK;
                                                        } else {
                                                            c0133k3 = c0133kB2;
                                                            str3 = strK;
                                                            C0132j[] c0132jArr2 = (C0132j[]) treeMap.values().toArray(new C0132j[0]);
                                                            C0133k c0133k8 = new C0133k(str2, true, c0132jArr2);
                                                            if (c0133k3 == null) {
                                                                c0133kB = b(str2, c0132jArr2);
                                                                c0133k4 = c0133k8;
                                                            } else {
                                                                c0133k4 = c0133k8;
                                                            }
                                                            if (gVar3 != null) {
                                                                gVar2 = gVar3;
                                                            } else {
                                                                gVar2 = gVar;
                                                            }
                                                            int i21 = i5;
                                                            String str11 = strJ;
                                                            j3 = j11;
                                                            j4 = j8;
                                                            long j28 = j9;
                                                            long j29 = jLongValue;
                                                            C0133k c0133k9 = c0133k4;
                                                            i5 = i21;
                                                            arrayList4.add(new g(str3, gVar2, strI, j29, i21, j28, c0133k9, str11, hexString2, j4, j3, z7, arrayList3));
                                                            j6 = j28 + j29;
                                                            ArrayList arrayList11 = new ArrayList();
                                                            if (j11 != -1) {
                                                                j8 = j4 + j3;
                                                            } else {
                                                                j8 = j4;
                                                            }
                                                            arrayList6 = arrayList2;
                                                            c0133k5 = c0133kB;
                                                            gVar3 = gVar3;
                                                            j7 = j27;
                                                            str4 = str2;
                                                            strI = "";
                                                            j9 = j6;
                                                            c0133k4 = c0133k9;
                                                            strJ = str11;
                                                            jLongValue = 0;
                                                            j11 = -1;
                                                            iVar = iVar;
                                                            strI2 = strI2;
                                                            arrayList7 = arrayList7;
                                                            i6 = 0;
                                                            z7 = false;
                                                            mVar2 = mVar;
                                                            jVar = jVar;
                                                            arrayList5 = arrayList11;
                                                            zF = zF;
                                                        }
                                                        c0133kB = c0133k3;
                                                        if (gVar3 != null) {
                                                            gVar2 = gVar3;
                                                        } else {
                                                            gVar2 = gVar;
                                                        }
                                                        int i22 = i5;
                                                        String str12 = strJ;
                                                        j3 = j11;
                                                        j4 = j8;
                                                        long j210 = j9;
                                                        long j211 = jLongValue;
                                                        C0133k c0133k10 = c0133k4;
                                                        i5 = i22;
                                                        arrayList4.add(new g(str3, gVar2, strI, j211, i22, j210, c0133k10, str12, hexString2, j4, j3, z7, arrayList3));
                                                        j6 = j210 + j211;
                                                        ArrayList arrayList12 = new ArrayList();
                                                        if (j11 != -1) {
                                                            j8 = j4 + j3;
                                                        } else {
                                                            j8 = j4;
                                                        }
                                                        arrayList6 = arrayList2;
                                                        c0133k5 = c0133kB;
                                                        gVar3 = gVar3;
                                                        j7 = j27;
                                                        str4 = str2;
                                                        strI = "";
                                                        j9 = j6;
                                                        c0133k4 = c0133k10;
                                                        strJ = str12;
                                                        jLongValue = 0;
                                                        j11 = -1;
                                                        iVar = iVar;
                                                        strI2 = strI2;
                                                        arrayList7 = arrayList7;
                                                        i6 = 0;
                                                        z7 = false;
                                                        mVar2 = mVar;
                                                        jVar = jVar;
                                                        arrayList5 = arrayList12;
                                                        zF = zF;
                                                    }
                                                }
                                            } else if (eVar == null && "PART".equals(j(strQ, W, map))) {
                                                C0133k c0133kB3 = c0133k5;
                                                g gVar9 = gVar3;
                                                String strJ7 = j(strQ, pattern2, map);
                                                long jH2 = h(strQ, f355O);
                                                long jH3 = h(strQ, f356P);
                                                String hexString3 = strJ == null ? null : strI2 != null ? strI2 : Long.toHexString(j7);
                                                if (c0133k4 != null || treeMap.isEmpty()) {
                                                    c0133k = c0133k4;
                                                } else {
                                                    C0132j[] c0132jArr3 = (C0132j[]) treeMap.values().toArray(new C0132j[i6]);
                                                    C0133k c0133k11 = new C0133k(str2, true, c0132jArr3);
                                                    if (c0133kB3 == null) {
                                                        c0133kB3 = b(str2, c0132jArr3);
                                                    }
                                                    c0133k = c0133k11;
                                                }
                                                if (jH2 == -1 || jH3 != -1) {
                                                    long j30 = j6;
                                                    j6 = j30;
                                                    eVar = new e(strJ7, gVar9, 0L, i5, j30, c0133k, strJ, hexString3, jH2 != -1 ? jH2 : 0L, jH3, false, false, true);
                                                }
                                                arrayList6 = arrayList2;
                                                str4 = str2;
                                                gVar3 = gVar9;
                                                c0133k4 = c0133k;
                                                iVar = iVar;
                                                zF = zF;
                                                strI2 = strI2;
                                                arrayList7 = arrayList7;
                                                arrayList5 = arrayList8;
                                                i6 = 0;
                                                mVar2 = mVar;
                                                c0133k5 = c0133kB3;
                                                jVar = jVar;
                                            }
                                        }
                                        gVar3 = gVar3;
                                        j6 = j6;
                                        strJ = strJ;
                                        j11 = j11;
                                        arrayList3 = arrayList8;
                                        gVar3 = gVar3;
                                        arrayList5 = arrayList3;
                                        str4 = str2;
                                        strI = strI;
                                        j6 = j6;
                                        strJ = strJ;
                                        j11 = j11;
                                        z7 = z7;
                                        i6 = 0;
                                        arrayList6 = arrayList2;
                                        mVar2 = mVar;
                                    }
                                    mVar2 = mVar;
                                    jVar = jVar;
                                    str4 = str2;
                                }
                                arrayList2 = arrayList9;
                                arrayList3 = arrayList8;
                                gVar3 = gVar3;
                                arrayList5 = arrayList3;
                                str4 = str2;
                                strI = strI;
                                j6 = j6;
                                strJ = strJ;
                                j11 = j11;
                                z7 = z7;
                                i6 = 0;
                                arrayList6 = arrayList2;
                                mVar2 = mVar;
                            }
                            strI2 = strI2;
                            arrayList7 = arrayList7;
                            arrayList6 = arrayList9;
                            arrayList5 = arrayList8;
                        }
                    }
                }
                arrayList7 = arrayList;
                iVar = iVar;
            }
        }
        boolean z8 = zF;
        ArrayList arrayList13 = arrayList6;
        ArrayList arrayList14 = arrayList7;
        i iVar2 = iVar;
        ArrayList arrayList15 = arrayList5;
        HashMap map3 = new HashMap();
        for (int i23 = 0; i23 < arrayList13.size(); i23++) {
            f fVar2 = (f) arrayList13.get(i23);
            long size = fVar2.f280b;
            if (size == -1) {
                size = (j14 + ((long) arrayList4.size())) - (arrayList15.isEmpty() ? 1L : 0L);
            }
            int size2 = fVar2.f281c;
            if (size2 == -1 && j13 != -9223372036854775807L) {
                size2 = (arrayList15.isEmpty() ? ((g) S0.r.j(arrayList4)).f283v : arrayList15).size() - 1;
            }
            Uri uri = fVar2.f279a;
            map3.put(uri, new f(size2, size, uri));
        }
        if (eVar != null) {
            arrayList15.add(eVar);
        }
        return new j(i4, str, arrayList14, j5, z8, J2, z5, i7, j14, i8, j12, j13, z3, z4, J2 != 0, c0133k5, arrayList4, arrayList15, iVar2, map3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:114:0x038a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v6 */
    public static m e(p pVar, String str) throws IOException {
        int i2;
        int i3;
        ArrayList arrayList;
        l lVar;
        String strD;
        int i4;
        String str2;
        l lVar2;
        String strD2;
        l lVar3;
        int i5;
        int i6;
        int i7;
        Uri uriU;
        int i8;
        String str3 = str;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            boolean zO = pVar.o();
            Pattern pattern = f360T;
            ArrayList arrayList10 = arrayList6;
            Pattern pattern2 = f364Y;
            boolean z4 = z2;
            if (!zO) {
                ArrayList arrayList11 = arrayList3;
                ArrayList arrayList12 = arrayList4;
                ArrayList arrayList13 = arrayList5;
                ArrayList arrayList14 = arrayList9;
                ArrayList arrayList15 = arrayList8;
                boolean z5 = z3;
                ArrayList arrayList16 = new ArrayList();
                HashSet hashSet = new HashSet();
                for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                    l lVar4 = (l) arrayList2.get(i9);
                    Uri uri = lVar4.f320a;
                    C0136n c0136n = lVar4.f321b;
                    if (hashSet.add(uri)) {
                        p044r.k.g(c0136n.f4138l == null);
                        ArrayList arrayList17 = (ArrayList) map.get(lVar4.f320a);
                        arrayList17.getClass();
                        B b2 = new B(new x(null, null, arrayList17));
                        C0135m c0135mA = c0136n.a();
                        c0135mA.f4099k = b2;
                        arrayList16.add(new l(lVar4.f320a, new C0136n(c0135mA), lVar4.f322c, lVar4.f323d, lVar4.f324e, lVar4.f325f));
                    }
                }
                int i10 = 0;
                C0136n c0136n2 = null;
                List arrayList18 = null;
                while (i10 < arrayList7.size()) {
                    String str4 = (String) arrayList7.get(i10);
                    String strJ = j(str4, f365Z, map2);
                    String strJ2 = j(str4, pattern2, map2);
                    C0135m c0135m = new C0135m();
                    c0135m.f4089a = strJ + ":" + strJ2;
                    c0135m.f4090b = strJ2;
                    c0135m.f4100l = C.m("application/x-mpegURL");
                    boolean zF = f(str4, f368d0);
                    ?? r14 = zF;
                    if (f(str4, f369e0)) {
                        r14 = (zF ? 1 : 0) | 2;
                    }
                    int i11 = r14;
                    if (f(str4, f367c0)) {
                        i11 = (r14 == true ? 1 : 0) | 4;
                    }
                    c0135m.f4093e = i11;
                    String strI = i(str4, a0, null, map2);
                    if (TextUtils.isEmpty(strI)) {
                        i2 = i10;
                        i3 = 0;
                    } else {
                        int i12 = w.f4543a;
                        i2 = i10;
                        String[] strArrSplit = strI.split(",", -1);
                        i3 = w.k(strArrSplit, "public.accessibility.describes-video") ? 512 : 0;
                        if (w.k(strArrSplit, "public.accessibility.transcribes-spoken-dialog")) {
                            i3 |= 4096;
                        }
                        if (w.k(strArrSplit, "public.accessibility.describes-music-and-sound")) {
                            i3 |= 1024;
                        }
                        if (w.k(strArrSplit, "public.easy-to-read")) {
                            i3 |= 8192;
                        }
                    }
                    c0135m.f4094f = i3;
                    c0135m.f4092d = i(str4, f363X, null, map2);
                    String strI2 = i(str4, pattern, null, map2);
                    Uri uriU2 = strI2 == null ? null : p044r.k.u(str3, strI2);
                    ArrayList arrayList19 = arrayList7;
                    B b3 = new B(new x(strJ, strJ2, Collections.EMPTY_LIST));
                    switch (j(str4, f362V, map2)) {
                        case "SUBTITLES":
                            arrayList = arrayList12;
                            int i13 = 0;
                            while (true) {
                                if (i13 < arrayList2.size()) {
                                    lVar = (l) arrayList2.get(i13);
                                    if (!strJ.equals(lVar.f324e)) {
                                        i13++;
                                    }
                                } else {
                                    lVar = null;
                                }
                            }
                            if (lVar != null) {
                                String strT = w.t(lVar.f321b.f4137k, 3);
                                c0135m.f4098j = strT;
                                strD = C.d(strT);
                            } else {
                                strD = null;
                            }
                            if (strD == null) {
                                strD = "text/vtt";
                            }
                            c0135m.m = C.m(strD);
                            c0135m.f4099k = b3;
                            if (uriU2 != null) {
                                arrayList13 = arrayList13;
                                arrayList13.add(new k(uriU2, new C0136n(c0135m), strJ2));
                                break;
                            } else {
                                arrayList13 = arrayList13;
                                p044r.k.w("HlsPlaylistParser", "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                                break;
                            }
                            break;
                        case "CLOSED-CAPTIONS":
                            arrayList = arrayList12;
                            String strJ3 = j(str4, f366b0, map2);
                            if (strJ3.startsWith("CC")) {
                                i4 = Integer.parseInt(strJ3.substring(2));
                                str2 = "application/cea-608";
                            } else {
                                i4 = Integer.parseInt(strJ3.substring(7));
                                str2 = "application/cea-708";
                            }
                            if (arrayList18 == null) {
                                arrayList18 = new ArrayList();
                            }
                            c0135m.m = C.m(str2);
                            c0135m.f4084G = i4;
                            arrayList18.add(new C0136n(c0135m));
                            break;
                        case "AUDIO":
                            ArrayList arrayList20 = arrayList11;
                            int i14 = 0;
                            while (true) {
                                if (i14 < arrayList2.size()) {
                                    lVar2 = (l) arrayList2.get(i14);
                                    int i15 = i14;
                                    if (!strJ.equals(lVar2.f323d)) {
                                        i14 = i15 + 1;
                                    }
                                } else {
                                    lVar2 = null;
                                }
                            }
                            if (lVar2 != null) {
                                String strT2 = w.t(lVar2.f321b.f4137k, 1);
                                c0135m.f4098j = strT2;
                                strD2 = C.d(strT2);
                            } else {
                                strD2 = null;
                            }
                            arrayList11 = arrayList20;
                            String strI3 = i(str4, f381r, null, map2);
                            if (strI3 != null) {
                                int i16 = w.f4543a;
                                c0135m.f4079B = Integer.parseInt(strI3.split("/", 2)[0]);
                                if ("audio/eac3".equals(strD2) && strI3.endsWith("/JOC")) {
                                    c0135m.f4098j = "ec+3";
                                    strD2 = "audio/eac3-joc";
                                }
                            }
                            c0135m.m = C.m(strD2);
                            if (uriU2 != null) {
                                c0135m.f4099k = b3;
                                arrayList = arrayList12;
                                arrayList.add(new k(uriU2, new C0136n(c0135m), strJ2));
                            } else {
                                arrayList = arrayList12;
                                if (lVar2 != null) {
                                    c0136n2 = new C0136n(c0135m);
                                }
                            }
                            break;
                        case "VIDEO":
                            int i17 = 0;
                            while (true) {
                                if (i17 < arrayList2.size()) {
                                    lVar3 = (l) arrayList2.get(i17);
                                    if (!strJ.equals(lVar3.f322c)) {
                                        i17++;
                                    }
                                } else {
                                    lVar3 = null;
                                }
                            }
                            if (lVar3 != null) {
                                C0136n c0136n3 = lVar3.f321b;
                                String strT3 = w.t(c0136n3.f4137k, 2);
                                c0135m.f4098j = strT3;
                                c0135m.m = C.m(C.d(strT3));
                                c0135m.f4107t = c0136n3.f4146u;
                                c0135m.f4108u = c0136n3.f4147v;
                                c0135m.f4109v = c0136n3.f4148w;
                            }
                            if (uriU2 != null) {
                                c0135m.f4099k = b3;
                                arrayList11.add(new k(uriU2, new C0136n(c0135m), strJ2));
                                break;
                            }
                        default:
                            arrayList = arrayList12;
                            break;
                    }
                    i10 = i2 + 1;
                    str3 = str;
                    arrayList12 = arrayList;
                    arrayList13 = arrayList13;
                    arrayList7 = arrayList19;
                }
                ArrayList arrayList21 = arrayList13;
                ArrayList arrayList22 = arrayList12;
                if (z4) {
                    arrayList18 = Collections.EMPTY_LIST;
                }
                return new m(str, arrayList14, arrayList16, arrayList11, arrayList22, arrayList21, arrayList10, c0136n2, arrayList18, z5, map2, arrayList15);
            }
            String strQ = pVar.q();
            if (strQ.startsWith("#EXT")) {
                arrayList9.add(strQ);
            }
            boolean zStartsWith = strQ.startsWith("#EXT-X-I-FRAME-STREAM-INF");
            ArrayList arrayList23 = arrayList9;
            if (strQ.startsWith("#EXT-X-DEFINE")) {
                map2.put(j(strQ, pattern2, map2), j(strQ, f373i0, map2));
            } else {
                if (strQ.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                    arrayList5 = arrayList5;
                    arrayList8 = arrayList8;
                    z2 = z4;
                    z3 = true;
                } else if (strQ.startsWith("#EXT-X-MEDIA")) {
                    arrayList7.add(strQ);
                } else if (strQ.startsWith("#EXT-X-SESSION-KEY")) {
                    C0132j c0132jC = c(strQ, i(strQ, f358R, "identity", map2), map2);
                    if (c0132jC != null) {
                        String strJ4 = j(strQ, f357Q, map2);
                        arrayList8.add(new C0133k(("SAMPLE-AES-CENC".equals(strJ4) || "SAMPLE-AES-CTR".equals(strJ4)) ? "cenc" : "cbcs", true, c0132jC));
                    }
                } else if (strQ.startsWith("#EXT-X-STREAM-INF") || zStartsWith) {
                    boolean zContains = z4 | strQ.contains("CLOSED-CAPTIONS=NONE");
                    int i18 = zStartsWith ? 16384 : 0;
                    int i19 = Integer.parseInt(j(strQ, f380q, Collections.EMPTY_MAP));
                    Matcher matcher = f376l.matcher(strQ);
                    if (matcher.find()) {
                        String strGroup = matcher.group(1);
                        strGroup.getClass();
                        i5 = Integer.parseInt(strGroup);
                    } else {
                        i5 = -1;
                    }
                    boolean z6 = z3;
                    String strI4 = i(strQ, f382s, null, map2);
                    String strI5 = i(strQ, f383t, null, map2);
                    if (strI5 != null) {
                        int i20 = w.f4543a;
                        String[] strArrSplit2 = strI5.split("x", -1);
                        int i21 = Integer.parseInt(strArrSplit2[0]);
                        i7 = Integer.parseInt(strArrSplit2[1]);
                        if (i21 <= 0 || i7 <= 0) {
                            i7 = -1;
                            i8 = -1;
                        } else {
                            i8 = i21;
                        }
                        i6 = i8;
                    } else {
                        i6 = -1;
                        i7 = -1;
                    }
                    String strI6 = i(strQ, f384u, null, map2);
                    float f2 = strI6 != null ? Float.parseFloat(strI6) : -1.0f;
                    String strI7 = i(strQ, m, null, map2);
                    String strI8 = i(strQ, f377n, null, map2);
                    String strI9 = i(strQ, f378o, null, map2);
                    String strI10 = i(strQ, f379p, null, map2);
                    if (zStartsWith) {
                        uriU = p044r.k.u(str3, j(strQ, pattern, map2));
                    } else {
                        if (!pVar.o()) {
                            throw D.b("#EXT-X-STREAM-INF must be followed by another line", null);
                        }
                        uriU = p044r.k.u(str3, k(pVar.q(), map2));
                    }
                    Uri uri2 = uriU;
                    C0135m c0135m2 = new C0135m();
                    c0135m2.f4089a = Integer.toString(arrayList2.size());
                    c0135m2.f4100l = C.m("application/x-mpegURL");
                    c0135m2.f4098j = strI4;
                    c0135m2.f4096h = i5;
                    c0135m2.f4097i = i19;
                    c0135m2.f4107t = i6;
                    c0135m2.f4108u = i7;
                    c0135m2.f4109v = f2;
                    c0135m2.f4094f = i18;
                    arrayList2.add(new l(uri2, new C0136n(c0135m2), strI7, strI8, strI9, strI10));
                    ArrayList arrayList24 = (ArrayList) map.get(uri2);
                    if (arrayList24 == null) {
                        arrayList24 = new ArrayList();
                        map.put(uri2, arrayList24);
                    }
                    arrayList24.add(new B.w(i5, i19, strI7, strI8, strI9, strI10));
                    z2 = zContains;
                    z3 = z6;
                }
                arrayList6 = arrayList10;
                arrayList9 = arrayList23;
                arrayList8 = arrayList8;
                arrayList5 = arrayList5;
                arrayList4 = arrayList4;
                arrayList3 = arrayList3;
            }
            arrayList5 = arrayList5;
            arrayList8 = arrayList8;
            z2 = z4;
            arrayList6 = arrayList10;
            arrayList9 = arrayList23;
            arrayList8 = arrayList8;
            arrayList5 = arrayList5;
            arrayList4 = arrayList4;
            arrayList3 = arrayList3;
        }
    }

    public static boolean f(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return "YES".equals(matcher.group(1));
        }
        return false;
    }

    public static double g(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return -9.223372036854776E18d;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        return Double.parseDouble(strGroup);
    }

    public static long h(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return -1L;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        return Long.parseLong(strGroup);
    }

    public static String i(String str, Pattern pattern, String str2, Map map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = matcher.group(1);
            str2.getClass();
        }
        return (map.isEmpty() || str2 == null) ? str2 : k(str2, map);
    }

    public static String j(String str, Pattern pattern, Map map) throws D {
        String strI = i(str, pattern, null, map);
        if (strI != null) {
            return strI;
        }
        throw D.b("Couldn't match " + pattern.pattern() + " in " + str, null);
    }

    public static String k(String str, Map map) {
        Matcher matcher = f375k0.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (map.containsKey(strGroup)) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement((String) map.get(strGroup)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003f A[Catch: all -> 0x0096, TryCatch #0 {all -> 0x0096, blocks: (B:3:0x000f, B:5:0x0018, B:7:0x0020, B:10:0x0029, B:32:0x0069, B:34:0x006f, B:37:0x007a, B:39:0x0082, B:44:0x0098, B:46:0x00a0, B:48:0x00a8, B:50:0x00b0, B:52:0x00b8, B:54:0x00c0, B:56:0x00c8, B:58:0x00d0, B:61:0x00d9, B:62:0x00dd, B:67:0x00ff, B:68:0x0105, B:13:0x0030, B:15:0x0036, B:19:0x003f, B:22:0x0048, B:24:0x0051, B:26:0x0057, B:28:0x005d, B:29:0x0062), top: B:71:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0048 A[Catch: all -> 0x0096, LOOP:2: B:17:0x003c->B:22:0x0048, LOOP_END, TryCatch #0 {all -> 0x0096, blocks: (B:3:0x000f, B:5:0x0018, B:7:0x0020, B:10:0x0029, B:32:0x0069, B:34:0x006f, B:37:0x007a, B:39:0x0082, B:44:0x0098, B:46:0x00a0, B:48:0x00a8, B:50:0x00b0, B:52:0x00b8, B:54:0x00c0, B:56:0x00c8, B:58:0x00d0, B:61:0x00d9, B:62:0x00dd, B:67:0x00ff, B:68:0x0105, B:13:0x0030, B:15:0x0036, B:19:0x003f, B:22:0x0048, B:24:0x0051, B:26:0x0057, B:28:0x005d, B:29:0x0062), top: B:71:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:90:0x004f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0047 A[SYNTHETIC] */
    @Override // P.r
    public final Object q(Uri uri, p048t.j jVar) throws D {
        int i2;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(jVar));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            int i3 = bufferedReader.read();
            boolean zH = false;
            if (i3 == 239) {
                if (bufferedReader.read() == 187 && bufferedReader.read() == 191) {
                    i3 = bufferedReader.read();
                    while (i3 != -1) {
                        i3 = bufferedReader.read();
                    }
                    i2 = 0;
                    while (true) {
                        if (i2 < 7) {
                            while (i3 != -1) {
                                i3 = bufferedReader.read();
                            }
                            zH = w.H(i3);
                            break;
                        }
                        if (i3 != "#EXTM3U".charAt(i2)) {
                            break;
                            break;
                        }
                        i3 = bufferedReader.read();
                        i2++;
                    }
                }
            } else {
                while (i3 != -1 && Character.isWhitespace(i3)) {
                    i3 = bufferedReader.read();
                }
                i2 = 0;
                while (true) {
                    if (i2 < 7) {
                        while (i3 != -1 && Character.isWhitespace(i3) && !w.H(i3)) {
                            i3 = bufferedReader.read();
                        }
                        zH = w.H(i3);
                        break;
                    }
                    if (i3 != "#EXTM3U".charAt(i2)) {
                        break;
                    }
                    i3 = bufferedReader.read();
                    i2++;
                }
            }
            if (!zH) {
                throw D.b("Input does not start with the #EXTM3U header.", null);
            }
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    w.g(bufferedReader);
                    throw D.b("Failed to parse the playlist, could not identify any tags.", null);
                }
                String strTrim = line.trim();
                if (!strTrim.isEmpty()) {
                    if (strTrim.startsWith("#EXT-X-STREAM-INF")) {
                        arrayDeque.add(strTrim);
                        m mVarE = e(new p(arrayDeque, bufferedReader), uri.toString());
                        w.g(bufferedReader);
                        return mVarE;
                    }
                    if (!strTrim.startsWith("#EXT-X-TARGETDURATION") && !strTrim.startsWith("#EXT-X-MEDIA-SEQUENCE") && !strTrim.startsWith("#EXTINF") && !strTrim.startsWith("#EXT-X-KEY") && !strTrim.startsWith("#EXT-X-BYTERANGE") && !strTrim.equals("#EXT-X-DISCONTINUITY") && !strTrim.equals("#EXT-X-DISCONTINUITY-SEQUENCE") && !strTrim.equals("#EXT-X-ENDLIST")) {
                        arrayDeque.add(strTrim);
                    }
                    arrayDeque.add(strTrim);
                    j jVarD = d(this.f390j, this.f391k, new p(arrayDeque, bufferedReader), uri.toString());
                    w.g(bufferedReader);
                    return jVarD;
                }
            }
        } catch (Throwable th) {
            w.g(bufferedReader);
            throw th;
        }
    }
}
