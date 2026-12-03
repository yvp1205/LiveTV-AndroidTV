package H;

import S0.Z;
import S0.e0;
import T.AbstractC0099b;
import T.C0098a;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import p037o.C0128f;
import p037o.C0135m;
import p037o.C0136n;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0018n f867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f868b;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x019c  */
    /* JADX WARN: Code duplicated, block: B:102:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:103:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:105:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:108:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:109:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:111:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:112:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:115:0x01f1 A[LOOP:2: B:114:0x01ef->B:115:0x01f1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:120:0x021d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0223  */
    /* JADX WARN: Code duplicated, block: B:123:0x0227  */
    /* JADX WARN: Code duplicated, block: B:125:0x022d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0231  */
    /* JADX WARN: Code duplicated, block: B:128:0x0237  */
    /* JADX WARN: Code duplicated, block: B:129:0x023b  */
    /* JADX WARN: Code duplicated, block: B:131:0x0241  */
    /* JADX WARN: Code duplicated, block: B:132:0x0245  */
    /* JADX WARN: Code duplicated, block: B:134:0x024b  */
    /* JADX WARN: Code duplicated, block: B:135:0x024d  */
    /* JADX WARN: Code duplicated, block: B:137:0x0253  */
    /* JADX WARN: Code duplicated, block: B:138:0x0256  */
    /* JADX WARN: Code duplicated, block: B:140:0x025c  */
    /* JADX WARN: Code duplicated, block: B:141:0x025e  */
    /* JADX WARN: Code duplicated, block: B:143:0x0264  */
    /* JADX WARN: Code duplicated, block: B:144:0x0266  */
    /* JADX WARN: Code duplicated, block: B:146:0x026c  */
    /* JADX WARN: Code duplicated, block: B:147:0x026f  */
    /* JADX WARN: Code duplicated, block: B:149:0x0275  */
    /* JADX WARN: Code duplicated, block: B:150:0x0278  */
    /* JADX WARN: Code duplicated, block: B:152:0x0280  */
    /* JADX WARN: Code duplicated, block: B:153:0x0282  */
    /* JADX WARN: Code duplicated, block: B:155:0x028a  */
    /* JADX WARN: Code duplicated, block: B:156:0x028c  */
    /* JADX WARN: Code duplicated, block: B:158:0x0294  */
    /* JADX WARN: Code duplicated, block: B:159:0x0297  */
    /* JADX WARN: Code duplicated, block: B:161:0x029f  */
    /* JADX WARN: Code duplicated, block: B:162:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:165:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:168:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:170:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:174:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:177:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:178:0x02df  */
    /* JADX WARN: Code duplicated, block: B:181:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:182:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:183:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:185:0x0307  */
    /* JADX WARN: Code duplicated, block: B:187:0x0316  */
    /* JADX WARN: Code duplicated, block: B:188:0x0319  */
    /* JADX WARN: Code duplicated, block: B:192:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:195:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:197:0x0401  */
    /* JADX WARN: Code duplicated, block: B:198:0x0403  */
    /* JADX WARN: Code duplicated, block: B:201:0x0459  */
    /* JADX WARN: Code duplicated, block: B:202:0x0463  */
    /* JADX WARN: Code duplicated, block: B:203:0x0471  */
    /* JADX WARN: Code duplicated, block: B:204:0x0479  */
    /* JADX WARN: Code duplicated, block: B:206:0x048e  */
    /* JADX WARN: Code duplicated, block: B:209:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:211:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:219:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:222:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:225:0x0500  */
    /* JADX WARN: Code duplicated, block: B:227:0x050d  */
    /* JADX WARN: Code duplicated, block: B:230:0x0518  */
    /* JADX WARN: Code duplicated, block: B:231:0x051a  */
    /* JADX WARN: Code duplicated, block: B:234:0x053a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:235:0x053c  */
    /* JADX WARN: Code duplicated, block: B:236:0x053e  */
    /* JADX WARN: Code duplicated, block: B:239:0x0549 A[LOOP:1: B:238:0x0547->B:239:0x0549, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:242:0x0595  */
    /* JADX WARN: Code duplicated, block: B:245:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:247:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:249:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:250:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:253:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:254:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:256:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:258:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:259:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:261:0x0600  */
    /* JADX WARN: Code duplicated, block: B:263:0x060b  */
    /* JADX WARN: Code duplicated, block: B:264:0x060e  */
    /* JADX WARN: Code duplicated, block: B:267:0x0623  */
    /* JADX WARN: Code duplicated, block: B:269:0x062b  */
    /* JADX WARN: Code duplicated, block: B:272:0x063b  */
    /* JADX WARN: Code duplicated, block: B:275:0x0649  */
    /* JADX WARN: Code duplicated, block: B:277:0x0653  */
    /* JADX WARN: Code duplicated, block: B:278:0x0655  */
    /* JADX WARN: Code duplicated, block: B:281:0x0670  */
    /* JADX WARN: Code duplicated, block: B:282:0x0672  */
    /* JADX WARN: Code duplicated, block: B:285:0x067e  */
    /* JADX WARN: Code duplicated, block: B:286:0x0680  */
    /* JADX WARN: Code duplicated, block: B:289:0x0691  */
    /* JADX WARN: Code duplicated, block: B:290:0x0693  */
    /* JADX WARN: Code duplicated, block: B:293:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:294:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:301:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:303:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:306:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:310:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:313:0x06e5  */
    /* JADX WARN: Code duplicated, block: B:316:0x0707  */
    /* JADX WARN: Code duplicated, block: B:320:0x0731  */
    /* JADX WARN: Code duplicated, block: B:322:0x073f  */
    /* JADX WARN: Code duplicated, block: B:323:0x0748  */
    /* JADX WARN: Code duplicated, block: B:325:0x0754  */
    /* JADX WARN: Code duplicated, block: B:326:0x075d  */
    /* JADX WARN: Code duplicated, block: B:330:0x0768  */
    /* JADX WARN: Code duplicated, block: B:335:0x04c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:337:0x04b6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x003f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0194  */
    /* JADX WARN: Code duplicated, block: B:99:0x0199  */
    public z(r rVar, C0007c c0007c, Uri uri) {
        byte b2;
        String str;
        int i2;
        String str2;
        int i3;
        String str3;
        String[] strArrSplit;
        boolean z2;
        int i4;
        String[] strArrSplit2;
        p pVar;
        int length;
        char c2;
        e0 e0VarB;
        int i5;
        String str4;
        boolean z3;
        boolean z4;
        String str5;
        boolean z5;
        boolean z6;
        String str6;
        boolean z7;
        T.K k2;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        String str7;
        byte[] bArrR;
        p044r.o oVar;
        int i6;
        int i7;
        boolean z15;
        T.K k3;
        boolean z16;
        int i8;
        boolean z17;
        int i9;
        int i10;
        String[] strArrSplit3;
        boolean z18;
        p046s.n nVarI;
        String str8;
        p046s.h hVar;
        int i11;
        boolean z19;
        boolean z20;
        int i12;
        String str9;
        Uri uriBuild;
        int i13;
        e0 e0Var = c0007c.f746i;
        p044r.k.b("missing attribute control", e0Var.containsKey("control"));
        C0135m c0135m = new C0135m();
        int i14 = c0007c.f742e;
        C0006b c0006b = c0007c.f747j;
        if (i14 > 0) {
            c0135m.f4096h = i14;
        }
        int i15 = c0006b.f734a;
        String str10 = c0006b.f735b;
        String strU = p000a.a.U(str10);
        strU.getClass();
        switch (strU) {
            case "MPEG4-GENERIC":
                b2 = 0;
                break;
            case "L8":
                b2 = 1;
                break;
            case "AC3":
                b2 = 2;
                break;
            case "AMR":
                b2 = 3;
                break;
            case "L16":
                b2 = 4;
                break;
            case "VP8":
                b2 = 5;
                break;
            case "VP9":
                b2 = 6;
                break;
            case "H264":
                b2 = 7;
                break;
            case "H265":
                b2 = 8;
                break;
            case "OPUS":
                b2 = 9;
                break;
            case "PCMA":
                b2 = 10;
                break;
            case "PCMU":
                b2 = 11;
                break;
            case "MP4A-LATM":
                b2 = 12;
                break;
            case "AMR-WB":
                b2 = 13;
                break;
            case "MP4V-ES":
                b2 = 14;
                break;
            case "H263-1998":
                b2 = 15;
                break;
            case "H263-2000":
                b2 = 16;
                break;
            default:
                b2 = -1;
                break;
        }
        boolean z21 = true;
        switch (b2) {
            case 0:
            case 12:
                str = "audio/mp4a-latm";
                c0135m.m = p037o.C.m(str);
                i2 = c0006b.f736c;
                if ("audio".equals(c0007c.f738a)) {
                    i13 = c0006b.f737d;
                    if (i13 != -1) {
                        str2 = str;
                    } else {
                        str2 = str;
                        if (str2.equals("audio/ac3")) {
                            i13 = 6;
                        } else {
                            i13 = 1;
                        }
                    }
                    c0135m.f4080C = i2;
                    c0135m.f4079B = i13;
                    i3 = i13;
                } else {
                    str2 = str;
                    i3 = -1;
                }
                str3 = (String) e0Var.get("fmtp");
                if (str3 == null) {
                    e0VarB = e0.f2199p;
                } else {
                    int i16 = p044r.w.f4543a;
                    strArrSplit = str3.split(" ", 2);
                    if (strArrSplit.length == 2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    p044r.k.b(str3, z2);
                    i4 = 0;
                    strArrSplit2 = strArrSplit[1].split(";\\s?", 0);
                    pVar = new p(4);
                    length = strArrSplit2.length;
                    c2 = 0;
                    while (i4 < length) {
                        String[] strArr = strArrSplit2;
                        String[] strArrSplit4 = strArr[i4].split("=", 2);
                        pVar.f(strArrSplit4[c2], strArrSplit4[1]);
                        i4++;
                        strArrSplit2 = strArr;
                        length = length;
                        c2 = 0;
                    }
                    e0VarB = pVar.b();
                }
                switch (str2) {
                    case "audio/mp4a-latm":
                        i5 = i3;
                        str4 = str10;
                        i2 = i2;
                        if (i5 != -1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        p044r.k.c(z3);
                        p044r.k.b("missing attribute fmtp", !e0VarB.isEmpty());
                        if (str4.equals("MP4A-LATM")) {
                            if (e0VarB.containsKey("cpresent") || !((String) e0VarB.get("cpresent")).equals("0")) {
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            p044r.k.b("Only supports cpresent=0 in AAC audio.", z6);
                            str6 = (String) e0VarB.get("config");
                            if (str6 != null) {
                                throw new NullPointerException("AAC audio stream must include config fmtp parameter");
                            }
                            if (str6.length() % 2 == 0) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            p044r.k.b("Malformat MPEG4 config: ".concat(str6), z7);
                            byte[] bArrR2 = p044r.w.r(str6);
                            k2 = new T.K(bArrR2, bArrR2.length);
                            z21 = true;
                            if (k2.i(1) == 0) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            p044r.k.b("Only supports audio mux version 0.", z8);
                            if (k2.i(1) == 1) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            p044r.k.b("Only supports allStreamsSameTimeFraming.", z9);
                            k2.t(6);
                            if (k2.i(4) == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            p044r.k.b("Only supports one program.", z10);
                            if (k2.i(3) == 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            p044r.k.b("Only supports one numLayer.", z11);
                            z4 = false;
                            try {
                                C0098a c0098aP = AbstractC0099b.p(k2, false);
                                c0135m.f4080C = c0098aP.f2295b;
                                c0135m.f4079B = c0098aP.f2296c;
                                c0135m.f4098j = c0098aP.f2294a;
                            } catch (p037o.D e2) {
                                throw new IllegalArgumentException(e2);
                            }
                        } else {
                            z4 = false;
                            z21 = true;
                        }
                        str5 = (String) e0VarB.get("profile-level-id");
                        if (str5 == null && str4.equals("MP4A-LATM")) {
                            str5 = "30";
                        }
                        if (str5 != null || str5.isEmpty()) {
                            z5 = z4;
                        } else {
                            z5 = z21;
                        }
                        p044r.k.b("missing profile-level-id param", z5);
                        c0135m.f4098j = "mp4a.40." + str5;
                        c0135m.f4103p = S0.I.n(AbstractC0099b.a(i2, i5));
                        p044r.k.c(i2 > 0 ? z21 : z4);
                        this.f867a = new C0018n(new C0136n(c0135m), i15, i2, e0VarB, str4);
                        str9 = (String) e0Var.get("control");
                        uriBuild = Uri.parse(str9);
                        if (!uriBuild.isAbsolute()) {
                            if (!TextUtils.isEmpty(rVar.b("Content-Base"))) {
                                uriBuild = Uri.parse(rVar.b("Content-Base"));
                            } else if (TextUtils.isEmpty(rVar.b("Content-Location"))) {
                                uriBuild = uri;
                            } else {
                                uriBuild = Uri.parse(rVar.b("Content-Location"));
                            }
                            if (!str9.equals("*")) {
                                uriBuild = uriBuild.buildUpon().appendEncodedPath(str9).build();
                            }
                        }
                        this.f868b = uriBuild;
                        return;
                    case "audio/3gpp":
                    case "audio/amr-wb":
                        z21 = true;
                        str4 = str10;
                        if (i3 == 1) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        p044r.k.b("Multi channel AMR is not currently supported.", z12);
                        p044r.k.b("fmtp parameters must include octet-align.", !e0VarB.isEmpty());
                        p044r.k.b("Only octet aligned mode is currently supported.", e0VarB.containsKey("octet-align"));
                        p044r.k.b("Interleaving mode is not currently supported.", !e0VarB.containsKey("interleaving"));
                        z4 = false;
                        p044r.k.c(i2 > 0 ? z21 : z4);
                        this.f867a = new C0018n(new C0136n(c0135m), i15, i2, e0VarB, str4);
                        str9 = (String) e0Var.get("control");
                        uriBuild = Uri.parse(str9);
                        if (!uriBuild.isAbsolute()) {
                            if (!TextUtils.isEmpty(rVar.b("Content-Base"))) {
                                uriBuild = Uri.parse(rVar.b("Content-Base"));
                            } else if (TextUtils.isEmpty(rVar.b("Content-Location"))) {
                                uriBuild = Uri.parse(rVar.b("Content-Location"));
                            } else {
                                uriBuild = uri;
                            }
                            if (!str9.equals("*")) {
                                uriBuild = uriBuild.buildUpon().appendEncodedPath(str9).build();
                            }
                        }
                        this.f868b = uriBuild;
                        return;
                    case "audio/opus":
                        str4 = str10;
                        if (i3 != -1) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        p044r.k.c(z13);
                        i2 = i2;
                        if (i2 == 48000) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        p044r.k.b("Invalid OPUS clock rate.", z14);
                        z4 = false;
                        z21 = true;
                        p044r.k.c(i2 > 0 ? z21 : z4);
                        this.f867a = new C0018n(new C0136n(c0135m), i15, i2, e0VarB, str4);
                        str9 = (String) e0Var.get("control");
                        uriBuild = Uri.parse(str9);
                        if (!uriBuild.isAbsolute()) {
                            if (!TextUtils.isEmpty(rVar.b("Content-Base"))) {
                                uriBuild = Uri.parse(rVar.b("Content-Base"));
                            } else if (TextUtils.isEmpty(rVar.b("Content-Location"))) {
                                uriBuild = Uri.parse(rVar.b("Content-Location"));
                            } else {
                                uriBuild = uri;
                            }
                            if (!str9.equals("*")) {
                                uriBuild = uriBuild.buildUpon().appendEncodedPath(str9).build();
                            }
                        }
                        this.f868b = uriBuild;
                        return;
                    case "video/mp4v-es":
                        str4 = str10;
                        p044r.k.c(!e0VarB.isEmpty());
                        str7 = (String) e0VarB.get("config");
                        if (str7 != null) {
                            bArrR = p044r.w.r(str7);
                            c0135m.f4103p = S0.I.n(bArrR);
                            byte[] bArr = p044r.a.f4489a;
                            oVar = new p044r.o(bArrR);
                            i6 = 0;
                            while (true) {
                                i7 = i6 + 3;
                                if (i7 >= bArrR.length) {
                                    z15 = false;
                                } else if (oVar.x() == 1 || (bArrR[i7] & 240) != 32) {
                                    oVar.G(oVar.f4529b - 2);
                                    i6++;
                                } else {
                                    z15 = true;
                                }
                            }
                            p044r.k.b("Invalid input: VOL not found.", z15);
                            k3 = new T.K(bArrR, bArrR.length);
                            k3.t((i6 + 4) * 8);
                            k3.t(1);
                            k3.t(8);
                            if (k3.h()) {
                                k3.t(4);
                                k3.t(3);
                            }
                            if (k3.i(4) == 15) {
                                k3.t(8);
                                k3.t(8);
                            }
                            if (k3.h()) {
                                k3.t(2);
                                k3.t(1);
                                if (k3.h()) {
                                    k3.t(79);
                                }
                            }
                            if (k3.i(2) == 0) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            p044r.k.b("Only supports rectangular video object layer shape.", z16);
                            p044r.k.c(k3.h());
                            i8 = k3.i(16);
                            p044r.k.c(k3.h());
                            if (k3.h()) {
                                if (i8 > 0) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                p044r.k.c(z17);
                                i10 = 0;
                                for (i9 = i8 - 1; i9 > 0; i9 >>= 1) {
                                    i10++;
                                }
                                k3.t(i10);
                            }
                            p044r.k.c(k3.h());
                            int i17 = k3.i(13);
                            p044r.k.c(k3.h());
                            int i18 = k3.i(13);
                            p044r.k.c(k3.h());
                            k3.t(1);
                            Pair pairCreate = Pair.create(Integer.valueOf(i17), Integer.valueOf(i18));
                            c0135m.f4107t = ((Integer) pairCreate.first).intValue();
                            c0135m.f4108u = ((Integer) pairCreate.second).intValue();
                        } else {
                            c0135m.f4107t = 352;
                            c0135m.f4108u = 288;
                        }
                        String str11 = (String) e0VarB.get("profile-level-id");
                        c0135m.f4098j = "mp4v.".concat(str11 == null ? "1" : str11);
                        i2 = i2;
                        z4 = false;
                        z21 = true;
                        p044r.k.c(i2 > 0 ? z21 : z4);
                        this.f867a = new C0018n(new C0136n(c0135m), i15, i2, e0VarB, str4);
                        str9 = (String) e0Var.get("control");
                        uriBuild = Uri.parse(str9);
                        if (!uriBuild.isAbsolute()) {
                            if (!TextUtils.isEmpty(rVar.b("Content-Base"))) {
                                uriBuild = Uri.parse(rVar.b("Content-Base"));
                            } else if (TextUtils.isEmpty(rVar.b("Content-Location"))) {
                                uriBuild = Uri.parse(rVar.b("Content-Location"));
                            } else {
                                uriBuild = uri;
                            }
                            if (!str9.equals("*")) {
                                uriBuild = uriBuild.buildUpon().appendEncodedPath(str9).build();
                            }
                        }
                        this.f868b = uriBuild;
                        return;
                    case "video/3gpp":
                        str4 = str10;
                        c0135m.f4107t = 352;
                        c0135m.f4108u = 288;
                        i2 = i2;
                        z4 = false;
                        z21 = true;
                        p044r.k.c(i2 > 0 ? z21 : z4);
                        this.f867a = new C0018n(new C0136n(c0135m), i15, i2, e0VarB, str4);
                        str9 = (String) e0Var.get("control");
                        uriBuild = Uri.parse(str9);
                        if (!uriBuild.isAbsolute()) {
                            if (!TextUtils.isEmpty(rVar.b("Content-Base"))) {
                                uriBuild = Uri.parse(rVar.b("Content-Base"));
                            } else if (TextUtils.isEmpty(rVar.b("Content-Location"))) {
                                uriBuild = Uri.parse(rVar.b("Content-Location"));
                            } else {
                                uriBuild = uri;
                            }
                            if (!str9.equals("*")) {
                                uriBuild = uriBuild.buildUpon().appendEncodedPath(str9).build();
                            }
                        }
                        this.f868b = uriBuild;
                        return;
                    case "video/avc":
                        str4 = str10;
                        p044r.k.b("missing attribute fmtp", !e0VarB.isEmpty());
                        p044r.k.b("missing sprop parameter", e0VarB.containsKey("sprop-parameter-sets"));
                        String str12 = (String) e0VarB.get("sprop-parameter-sets");
                        str12.getClass();
                        int i19 = p044r.w.f4543a;
                        strArrSplit3 = str12.split(",", -1);
                        if (strArrSplit3.length == 2) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        p044r.k.b("empty sprop value", z18);
                        Z zO = S0.I.o(a(strArrSplit3[0]), a(strArrSplit3[1]));
                        c0135m.f4103p = zO;
                        byte[] bArr2 = (byte[]) zO.get(0);
                        nVarI = p046s.o.i(bArr2, 4, bArr2.length);
                        c0135m.f4111x = nVarI.f4699g;
                        c0135m.f4108u = nVarI.f4698f;
                        c0135m.f4107t = nVarI.f4697e;
                        c0135m.f4078A = new C0128f(nVarI.f4707p, nVarI.f4708q, nVarI.f4709r, nVarI.f4700h + 8, nVarI.f4701i + 8, null);
                        str8 = (String) e0VarB.get("profile-level-id");
                        if (str8 != null) {
                            c0135m.f4098j = "avc1.".concat(str8);
                        } else {
                            c0135m.f4098j = p044r.a.a(nVarI.f4693a, nVarI.f4694b, nVarI.f4695c);
                        }
                        i2 = i2;
                        z4 = false;
                        z21 = true;
                        p044r.k.c(i2 > 0 ? z21 : z4);
                        this.f867a = new C0018n(new C0136n(c0135m), i15, i2, e0VarB, str4);
                        str9 = (String) e0Var.get("control");
                        uriBuild = Uri.parse(str9);
                        if (!uriBuild.isAbsolute()) {
                            if (!TextUtils.isEmpty(rVar.b("Content-Base"))) {
                                uriBuild = Uri.parse(rVar.b("Content-Base"));
                            } else if (TextUtils.isEmpty(rVar.b("Content-Location"))) {
                                uriBuild = Uri.parse(rVar.b("Content-Location"));
                            } else {
                                uriBuild = uri;
                            }
                            if (!str9.equals("*")) {
                                uriBuild = uriBuild.buildUpon().appendEncodedPath(str9).build();
                            }
                        }
                        this.f868b = uriBuild;
                        return;
                    case "video/hevc":
                        str4 = str10;
                        p044r.k.b("missing attribute fmtp", !e0VarB.isEmpty());
                        if (e0VarB.containsKey("sprop-max-don-diff")) {
                            String str13 = (String) e0VarB.get("sprop-max-don-diff");
                            str13.getClass();
                            i11 = Integer.parseInt(str13);
                            if (i11 == 0) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            p044r.k.b("non-zero sprop-max-don-diff " + i11 + " is not supported", z19);
                        }
                        p044r.k.b("missing sprop-vps parameter", e0VarB.containsKey("sprop-vps"));
                        String str14 = (String) e0VarB.get("sprop-vps");
                        str14.getClass();
                        p044r.k.b("missing sprop-sps parameter", e0VarB.containsKey("sprop-sps"));
                        String str15 = (String) e0VarB.get("sprop-sps");
                        str15.getClass();
                        p044r.k.b("missing sprop-pps parameter", e0VarB.containsKey("sprop-pps"));
                        String str16 = (String) e0VarB.get("sprop-pps");
                        str16.getClass();
                        Object[] objArr = {a(str14), a(str15), a(str16)};
                        S0.r.b(3, objArr);
                        Z zH = S0.I.h(3, objArr);
                        c0135m.f4103p = zH;
                        byte[] bArr3 = (byte[]) zH.get(1);
                        p046s.k kVarG = p046s.o.g(bArr3, 4, bArr3.length, null);
                        c0135m.f4111x = kVarG.f4683f;
                        c0135m.f4108u = kVarG.f4682e;
                        c0135m.f4107t = kVarG.f4681d;
                        c0135m.f4078A = new C0128f(kVarG.f4685h, kVarG.f4686i, kVarG.f4687j, kVarG.f4679b + 8, kVarG.f4680c + 8, null);
                        hVar = kVarG.f4678a;
                        if (hVar != null) {
                            c0135m.f4098j = p044r.a.b(hVar.f4665a, hVar.f4666b, hVar.f4667c, hVar.f4668d, hVar.f4669e, hVar.f4670f);
                        }
                        i2 = i2;
                        z4 = false;
                        z21 = true;
                        p044r.k.c(i2 > 0 ? z21 : z4);
                        this.f867a = new C0018n(new C0136n(c0135m), i15, i2, e0VarB, str4);
                        str9 = (String) e0Var.get("control");
                        uriBuild = Uri.parse(str9);
                        if (!uriBuild.isAbsolute()) {
                            if (!TextUtils.isEmpty(rVar.b("Content-Base"))) {
                                uriBuild = Uri.parse(rVar.b("Content-Base"));
                            } else if (TextUtils.isEmpty(rVar.b("Content-Location"))) {
                                uriBuild = Uri.parse(rVar.b("Content-Location"));
                            } else {
                                uriBuild = uri;
                            }
                            if (!str9.equals("*")) {
                                uriBuild = uriBuild.buildUpon().appendEncodedPath(str9).build();
                            }
                        }
                        this.f868b = uriBuild;
                        return;
                    case "video/x-vnd.on2.vp8":
                        str4 = str10;
                        c0135m.f4107t = 320;
                        c0135m.f4108u = 240;
                        z4 = false;
                        p044r.k.c(i2 > 0 ? z21 : z4);
                        this.f867a = new C0018n(new C0136n(c0135m), i15, i2, e0VarB, str4);
                        str9 = (String) e0Var.get("control");
                        uriBuild = Uri.parse(str9);
                        if (!uriBuild.isAbsolute()) {
                            if (!TextUtils.isEmpty(rVar.b("Content-Base"))) {
                                uriBuild = Uri.parse(rVar.b("Content-Base"));
                            } else if (TextUtils.isEmpty(rVar.b("Content-Location"))) {
                                uriBuild = Uri.parse(rVar.b("Content-Location"));
                            } else {
                                uriBuild = uri;
                            }
                            if (!str9.equals("*")) {
                                uriBuild = uriBuild.buildUpon().appendEncodedPath(str9).build();
                            }
                        }
                        this.f868b = uriBuild;
                        return;
                    case "video/x-vnd.on2.vp9":
                        str4 = str10;
                        c0135m.f4107t = 320;
                        c0135m.f4108u = 240;
                        z4 = false;
                        p044r.k.c(i2 > 0 ? z21 : z4);
                        this.f867a = new C0018n(new C0136n(c0135m), i15, i2, e0VarB, str4);
                        str9 = (String) e0Var.get("control");
                        uriBuild = Uri.parse(str9);
                        if (!uriBuild.isAbsolute()) {
                            if (!TextUtils.isEmpty(rVar.b("Content-Base"))) {
                                uriBuild = Uri.parse(rVar.b("Content-Base"));
                            } else if (TextUtils.isEmpty(rVar.b("Content-Location"))) {
                                uriBuild = Uri.parse(rVar.b("Content-Location"));
                            } else {
                                uriBuild = uri;
                            }
                            if (!str9.equals("*")) {
                                uriBuild = uriBuild.buildUpon().appendEncodedPath(str9).build();
                            }
                        }
                        this.f868b = uriBuild;
                        return;
                    case "audio/raw":
                        str4 = str10;
                        if (!str4.equals("L8") || str4.equals("L16")) {
                            z20 = true;
                        } else {
                            z20 = false;
                        }
                        p044r.k.c(z20);
                        if (str4.equals("L8")) {
                            i12 = 3;
                        } else {
                            i12 = 268435456;
                        }
                        c0135m.f4081D = i12;
                        z4 = false;
                        p044r.k.c(i2 > 0 ? z21 : z4);
                        this.f867a = new C0018n(new C0136n(c0135m), i15, i2, e0VarB, str4);
                        str9 = (String) e0Var.get("control");
                        uriBuild = Uri.parse(str9);
                        if (!uriBuild.isAbsolute()) {
                            if (!TextUtils.isEmpty(rVar.b("Content-Base"))) {
                                uriBuild = Uri.parse(rVar.b("Content-Base"));
                            } else if (TextUtils.isEmpty(rVar.b("Content-Location"))) {
                                uriBuild = Uri.parse(rVar.b("Content-Location"));
                            } else {
                                uriBuild = uri;
                            }
                            if (!str9.equals("*")) {
                                uriBuild = uriBuild.buildUpon().appendEncodedPath(str9).build();
                            }
                        }
                        this.f868b = uriBuild;
                        return;
                    case "audio/ac3":
                    case "audio/g711-alaw":
                    case "audio/g711-mlaw":
                    default:
                        str4 = str10;
                        z4 = false;
                        p044r.k.c(i2 > 0 ? z21 : z4);
                        this.f867a = new C0018n(new C0136n(c0135m), i15, i2, e0VarB, str4);
                        str9 = (String) e0Var.get("control");
                        uriBuild = Uri.parse(str9);
                        if (!uriBuild.isAbsolute()) {
                            if (!TextUtils.isEmpty(rVar.b("Content-Base"))) {
                                uriBuild = Uri.parse(rVar.b("Content-Base"));
                            } else if (TextUtils.isEmpty(rVar.b("Content-Location"))) {
                                uriBuild = Uri.parse(rVar.b("Content-Location"));
                            } else {
                                uriBuild = uri;
                            }
                            if (!str9.equals("*")) {
                                uriBuild = uriBuild.buildUpon().appendEncodedPath(str9).build();
                            }
                        }
                        this.f868b = uriBuild;
                        return;
                }
            case 1:
            case 4:
                str = "audio/raw";
                c0135m.m = p037o.C.m(str);
                i2 = c0006b.f736c;
                if ("audio".equals(c0007c.f738a)) {
                    i13 = c0006b.f737d;
                    if (i13 != -1) {
                        str2 = str;
                    } else {
                        str2 = str;
                        if (str2.equals("audio/ac3")) {
                            i13 = 6;
                        } else {
                            i13 = 1;
                        }
                    }
                    c0135m.f4080C = i2;
                    c0135m.f4079B = i13;
                    i3 = i13;
                } else {
                    str2 = str;
                    i3 = -1;
                }
                str3 = (String) e0Var.get("fmtp");
                if (str3 == null) {
                    e0VarB = e0.f2199p;
                } else {
                    int i110 = p044r.w.f4543a;
                    strArrSplit = str3.split(" ", 2);
                    if (strArrSplit.length == 2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    p044r.k.b(str3, z2);
                    i4 = 0;
                    strArrSplit2 = strArrSplit[1].split(";\\s?", 0);
                    pVar = new p(4);
                    length = strArrSplit2.length;
                    c2 = 0;
                    while (i4 < length) {
                        String[] strArr2 = strArrSplit2;
                        String[] strArrSplit5 = strArr2[i4].split("=", 2);
                        pVar.f(strArrSplit5[c2], strArrSplit5[1]);
                        i4++;
                        strArrSplit2 = strArr2;
                        length = length;
                        c2 = 0;
                    }
                    e0VarB = pVar.b();
                }
                switch (str2) {
                    case -1664118616:
                        if (!str2.equals("video/3gpp")) {
                        }
                        break;
                    case -1662541442:
                        if (!str2.equals("video/hevc")) {
                        }
                        break;
                    case -1606874997:
                        if (!str2.equals("audio/amr-wb")) {
                        }
                        break;
                    case -53558318:
                        if (!str2.equals("audio/mp4a-latm")) {
                        }
                        break;
                    case 187078296:
                        if (!str2.equals("audio/ac3")) {
                        }
                        break;
                    case 187094639:
                        if (!str2.equals("audio/raw")) {
                        }
                        break;
                    case 1187890754:
                        if (!str2.equals("video/mp4v-es")) {
                        }
                        break;
                    case 1331836730:
                        if (!str2.equals("video/avc")) {
                        }
                        break;
                    case 1503095341:
                        if (!str2.equals("audio/3gpp")) {
                        }
                        break;
                    case 1504891608:
                        if (!str2.equals("audio/opus")) {
                        }
                        break;
                    case 1599127256:
                        if (!str2.equals("video/x-vnd.on2.vp8")) {
                        }
                        break;
                    case 1599127257:
                        if (!str2.equals("video/x-vnd.on2.vp9")) {
                        }
                        break;
                    case 1903231877:
                        if (!str2.equals("audio/g711-alaw")) {
                        }
                        break;
                    case 1903589369:
                        if (!str2.equals("audio/g711-mlaw")) {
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
                    	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:267)
                    	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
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
                    Method dump skipped, instruction units count: 2104
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: H.z.<init>(H.r, H.c, android.net.Uri):void");
            }

            public static byte[] a(String str) {
                byte[] bArrDecode = Base64.decode(str, 0);
                byte[] bArr = new byte[bArrDecode.length + 4];
                System.arraycopy(p046s.o.f4711a, 0, bArr, 0, 4);
                System.arraycopy(bArrDecode, 0, bArr, 4, bArrDecode.length);
                return bArr;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj != null && z.class == obj.getClass()) {
                    z zVar = (z) obj;
                    if (this.f867a.equals(zVar.f867a) && this.f868b.equals(zVar.f868b)) {
                        return true;
                    }
                }
                return false;
            }

            public final int hashCode() {
                return this.f868b.hashCode() + ((this.f867a.hashCode() + 217) * 31);
            }
        }
