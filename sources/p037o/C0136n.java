package p037o;

import A0.a;
import B.z;
import P1.x;
import S0.I;
import S0.r;
import U0.c;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import p044r.k;
import p044r.w;

/* JADX INFO: renamed from: o.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0136n {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final int f4114A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final C0128f f4115B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int f4116C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final int f4117D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final int f4118E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final int f4119F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final int f4120G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final int f4121H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final int f4122I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final int f4123J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final int f4124K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final int f4125L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f4126M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I f4129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4131e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4132f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4133g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4134h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4135i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4136j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f4137k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final B f4138l;
    public final String m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f4139n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f4140o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f4141p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final List f4142q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C0133k f4143r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f4144s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f4145t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f4146u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f4147v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final float f4148w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f4149x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final float f4150y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final byte[] f4151z;

    static {
        new C0135m().a();
        w.E(0);
        w.E(1);
        w.E(2);
        w.E(3);
        w.E(4);
        z.j(5, 6, 7, 8, 9);
        z.j(10, 11, 12, 13, 14);
        z.j(15, 16, 17, 18, 19);
        z.j(20, 21, 22, 23, 24);
        z.j(25, 26, 27, 28, 29);
        w.E(30);
        w.E(31);
        w.E(32);
        w.E(33);
    }

    public C0136n(C0135m c0135m) {
        boolean z2;
        String str;
        this.f4127a = c0135m.f4089a;
        String strK = w.K(c0135m.f4092d);
        this.f4130d = strK;
        if (c0135m.f4091c.isEmpty() && c0135m.f4090b != null) {
            this.f4129c = I.n(new C0137o(strK, c0135m.f4090b));
            this.f4128b = c0135m.f4090b;
        } else if (c0135m.f4091c.isEmpty() || c0135m.f4090b != null) {
            if (!c0135m.f4091c.isEmpty() || c0135m.f4090b != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= c0135m.f4091c.size()) {
                        z2 = false;
                        break;
                    } else {
                        if (((C0137o) c0135m.f4091c.get(i2)).f4153b.equals(c0135m.f4090b)) {
                            z2 = true;
                            break;
                        }
                        i2++;
                    }
                }
            } else {
                z2 = true;
                break;
            }
            k.g(z2);
            this.f4129c = c0135m.f4091c;
            this.f4128b = c0135m.f4090b;
        } else {
            I i3 = c0135m.f4091c;
            this.f4129c = i3;
            int size = i3.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    str = ((C0137o) i3.get(0)).f4153b;
                    break;
                }
                Object obj = i3.get(i4);
                i4++;
                C0137o c0137o = (C0137o) obj;
                if (TextUtils.equals(c0137o.f4152a, strK)) {
                    str = c0137o.f4153b;
                    break;
                }
            }
            this.f4128b = str;
        }
        this.f4131e = c0135m.f4093e;
        k.f("Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set", c0135m.f4095g == 0 || (c0135m.f4094f & 32768) != 0);
        this.f4132f = c0135m.f4094f;
        this.f4133g = c0135m.f4095g;
        int i5 = c0135m.f4096h;
        this.f4134h = i5;
        int i6 = c0135m.f4097i;
        this.f4135i = i6;
        this.f4136j = i6 != -1 ? i6 : i5;
        this.f4137k = c0135m.f4098j;
        this.f4138l = c0135m.f4099k;
        this.m = c0135m.f4100l;
        this.f4139n = c0135m.m;
        this.f4140o = c0135m.f4101n;
        this.f4141p = c0135m.f4102o;
        List list = c0135m.f4103p;
        this.f4142q = list == null ? Collections.EMPTY_LIST : list;
        C0133k c0133k = c0135m.f4104q;
        this.f4143r = c0133k;
        this.f4144s = c0135m.f4105r;
        this.f4145t = c0135m.f4106s;
        this.f4146u = c0135m.f4107t;
        this.f4147v = c0135m.f4108u;
        this.f4148w = c0135m.f4109v;
        int i7 = c0135m.f4110w;
        this.f4149x = i7 == -1 ? 0 : i7;
        float f2 = c0135m.f4111x;
        this.f4150y = f2 == -1.0f ? 1.0f : f2;
        this.f4151z = c0135m.f4112y;
        this.f4114A = c0135m.f4113z;
        this.f4115B = c0135m.f4078A;
        this.f4116C = c0135m.f4079B;
        this.f4117D = c0135m.f4080C;
        this.f4118E = c0135m.f4081D;
        int i8 = c0135m.f4082E;
        this.f4119F = i8 == -1 ? 0 : i8;
        int i9 = c0135m.f4083F;
        this.f4120G = i9 != -1 ? i9 : 0;
        this.f4121H = c0135m.f4084G;
        this.f4122I = c0135m.f4085H;
        this.f4123J = c0135m.f4086I;
        this.f4124K = c0135m.f4087J;
        int i10 = c0135m.f4088K;
        if (i10 != 0 || c0133k == null) {
            this.f4125L = i10;
        } else {
            this.f4125L = 1;
        }
    }

    public static String c(C0136n c0136n) {
        int i2;
        String str;
        String str2;
        String str3;
        if (c0136n == null) {
            return "null";
        }
        int i3 = c0136n.f4131e;
        I i4 = c0136n.f4129c;
        String str4 = c0136n.f4130d;
        int i5 = c0136n.f4117D;
        int i6 = c0136n.f4116C;
        float f2 = c0136n.f4148w;
        C0128f c0128f = c0136n.f4115B;
        float f3 = c0136n.f4150y;
        int i7 = c0136n.f4147v;
        int i8 = c0136n.f4146u;
        C0133k c0133k = c0136n.f4143r;
        String str5 = c0136n.f4137k;
        int i9 = c0136n.f4136j;
        String str6 = c0136n.m;
        int i10 = c0136n.f4132f;
        x xVar = new x(String.valueOf(','));
        StringBuilder sb = new StringBuilder();
        sb.append("id=");
        sb.append(c0136n.f4127a);
        sb.append(", mimeType=");
        sb.append(c0136n.f4139n);
        if (str6 != null) {
            sb.append(", container=");
            sb.append(str6);
        }
        int i11 = -1;
        if (i9 != -1) {
            sb.append(", bitrate=");
            sb.append(i9);
        }
        if (str5 != null) {
            sb.append(", codecs=");
            sb.append(str5);
        }
        if (c0133k != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i12 = 0;
            while (i12 < c0133k.m) {
                UUID uuid = c0133k.f4074j[i12].f4071k;
                if (uuid.equals(AbstractC0127e.f4057b)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(AbstractC0127e.f4058c)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(AbstractC0127e.f4060e)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(AbstractC0127e.f4059d)) {
                    linkedHashSet.add("widevine");
                } else {
                    if (uuid.equals(AbstractC0127e.f4056a)) {
                        linkedHashSet.add("universal");
                    } else {
                        linkedHashSet.add("unknown (" + uuid + ")");
                    }
                    i12++;
                    c0133k = c0133k;
                }
                i12++;
                c0133k = c0133k;
            }
            sb.append(", drm=[");
            xVar.a(sb, linkedHashSet.iterator());
            sb.append(']');
            i11 = -1;
        }
        if (i8 != i11 && i7 != i11) {
            sb.append(", res=");
            sb.append(i8);
            sb.append("x");
            sb.append(i7);
        }
        double d2 = f3;
        int i13 = c.f2440a;
        if (Math.copySign(d2 - 1.0d, 1.0d) > 0.001d && d2 != 1.0d && (!Double.isNaN(d2) || !Double.isNaN(1.0d))) {
            sb.append(", par=");
            Object[] objArr = {Float.valueOf(f3)};
            int i14 = w.f4543a;
            sb.append(String.format(Locale.US, "%.3f", objArr));
        }
        if (c0128f != null) {
            int i15 = c0128f.f4067f;
            int i16 = c0128f.f4066e;
            if ((i16 != -1 && i15 != -1) || c0128f.d()) {
                sb.append(", color=");
                if (c0128f.d()) {
                    String strB = C0128f.b(c0128f.f4062a);
                    String strA = C0128f.a(c0128f.f4063b);
                    String strC = C0128f.c(c0128f.f4064c);
                    Locale locale = Locale.US;
                    str2 = strB + "/" + strA + "/" + strC;
                } else {
                    str2 = "NA/NA/NA";
                }
                if (i16 == -1 || i15 == -1) {
                    str3 = "NA/NA";
                } else {
                    str3 = i16 + "/" + i15;
                }
                sb.append(str2 + "/" + str3);
            }
        }
        if (f2 != -1.0f) {
            sb.append(", fps=");
            sb.append(f2);
        }
        if (i6 != -1) {
            sb.append(", channels=");
            sb.append(i6);
        }
        if (i5 != -1) {
            sb.append(", sample_rate=");
            sb.append(i5);
        }
        if (str4 != null) {
            sb.append(", language=");
            sb.append(str4);
        }
        if (!i4.isEmpty()) {
            sb.append(", labels=[");
            xVar.a(sb, r.u(i4, new a(23)).iterator());
            sb.append("]");
        }
        if (i3 != 0) {
            sb.append(", selectionFlags=[");
            int i17 = w.f4543a;
            ArrayList arrayList = new ArrayList();
            if ((i3 & 4) != 0) {
                arrayList.add("auto");
            }
            if ((i3 & 1) != 0) {
                arrayList.add("default");
            }
            if ((i3 & 2) != 0) {
                arrayList.add("forced");
            }
            xVar.a(sb, arrayList.iterator());
            sb.append("]");
        }
        if (i10 != 0) {
            sb.append(", roleFlags=[");
            int i18 = w.f4543a;
            ArrayList arrayList2 = new ArrayList();
            if ((i10 & 1) != 0) {
                arrayList2.add("main");
            }
            if ((i10 & 2) != 0) {
                arrayList2.add("alt");
            }
            if ((i10 & 4) != 0) {
                arrayList2.add("supplementary");
            }
            if ((i10 & 8) != 0) {
                arrayList2.add("commentary");
            }
            if ((i10 & 16) != 0) {
                arrayList2.add("dub");
            }
            if ((i10 & 32) != 0) {
                arrayList2.add("emergency");
            }
            if ((i10 & 64) != 0) {
                arrayList2.add("caption");
            }
            i2 = i10;
            if ((i2 & 128) != 0) {
                arrayList2.add("subtitle");
            }
            if ((i2 & 256) != 0) {
                arrayList2.add("sign");
            }
            if ((i2 & 512) != 0) {
                arrayList2.add("describes-video");
            }
            if ((i2 & 1024) != 0) {
                arrayList2.add("describes-music");
            }
            if ((i2 & 2048) != 0) {
                arrayList2.add("enhanced-intelligibility");
            }
            if ((i2 & 4096) != 0) {
                arrayList2.add("transcribes-dialog");
            }
            if ((i2 & 8192) != 0) {
                arrayList2.add("easy-read");
            }
            if ((i2 & 16384) != 0) {
                arrayList2.add("trick-play");
            }
            if ((i2 & 32768) != 0) {
                arrayList2.add("auxiliary");
            }
            xVar.a(sb, arrayList2.iterator());
            sb.append("]");
        } else {
            i2 = i10;
        }
        if ((i2 & 32768) != 0) {
            sb.append(", auxiliaryTrackType=");
            int i19 = c0136n.f4133g;
            int i20 = w.f4543a;
            if (i19 == 0) {
                str = "undefined";
            } else if (i19 == 1) {
                str = "original";
            } else if (i19 == 2) {
                str = "depth-linear";
            } else if (i19 == 3) {
                str = "depth-inverse";
            } else {
                if (i19 != 4) {
                    throw new IllegalStateException("Unsupported auxiliary track type");
                }
                str = "depth metadata";
            }
            sb.append(str);
        }
        return sb.toString();
    }

    public final C0135m a() {
        C0135m c0135m = new C0135m();
        c0135m.f4089a = this.f4127a;
        c0135m.f4090b = this.f4128b;
        c0135m.f4091c = this.f4129c;
        c0135m.f4092d = this.f4130d;
        c0135m.f4093e = this.f4131e;
        c0135m.f4094f = this.f4132f;
        c0135m.f4096h = this.f4134h;
        c0135m.f4097i = this.f4135i;
        c0135m.f4098j = this.f4137k;
        c0135m.f4099k = this.f4138l;
        c0135m.f4100l = this.m;
        c0135m.m = this.f4139n;
        c0135m.f4101n = this.f4140o;
        c0135m.f4102o = this.f4141p;
        c0135m.f4103p = this.f4142q;
        c0135m.f4104q = this.f4143r;
        c0135m.f4105r = this.f4144s;
        c0135m.f4106s = this.f4145t;
        c0135m.f4107t = this.f4146u;
        c0135m.f4108u = this.f4147v;
        c0135m.f4109v = this.f4148w;
        c0135m.f4110w = this.f4149x;
        c0135m.f4111x = this.f4150y;
        c0135m.f4112y = this.f4151z;
        c0135m.f4113z = this.f4114A;
        c0135m.f4078A = this.f4115B;
        c0135m.f4079B = this.f4116C;
        c0135m.f4080C = this.f4117D;
        c0135m.f4081D = this.f4118E;
        c0135m.f4082E = this.f4119F;
        c0135m.f4083F = this.f4120G;
        c0135m.f4084G = this.f4121H;
        c0135m.f4085H = this.f4122I;
        c0135m.f4086I = this.f4123J;
        c0135m.f4087J = this.f4124K;
        c0135m.f4088K = this.f4125L;
        return c0135m;
    }

    public final boolean b(C0136n c0136n) {
        List list = this.f4142q;
        if (list.size() != c0136n.f4142q.size()) {
            return false;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (!Arrays.equals((byte[]) list.get(i2), (byte[]) c0136n.f4142q.get(i2))) {
                return false;
            }
        }
        return true;
    }

    public final C0136n d(C0136n c0136n) {
        String str;
        String str2;
        int i2;
        int i3;
        if (this == c0136n) {
            return this;
        }
        int iH = C.h(this.f4139n);
        String str3 = c0136n.f4127a;
        B bE = c0136n.f4138l;
        I i4 = c0136n.f4129c;
        int i5 = c0136n.f4123J;
        int i6 = c0136n.f4124K;
        String str4 = c0136n.f4128b;
        if (str4 == null) {
            str4 = this.f4128b;
        }
        if (i4.isEmpty()) {
            i4 = this.f4129c;
        }
        if ((iH != 3 && iH != 1) || (str = c0136n.f4130d) == null) {
            str = this.f4130d;
        }
        int i7 = this.f4134h;
        if (i7 == -1) {
            i7 = c0136n.f4134h;
        }
        int i8 = this.f4135i;
        if (i8 == -1) {
            i8 = c0136n.f4135i;
        }
        String str5 = this.f4137k;
        if (str5 == null) {
            String strT = w.t(c0136n.f4137k, iH);
            if (w.T(strT).length == 1) {
                str5 = strT;
            }
        }
        B b2 = this.f4138l;
        if (b2 != null) {
            bE = b2.e(bE);
        }
        float f2 = this.f4148w;
        if (f2 == -1.0f && iH == 2) {
            f2 = c0136n.f4148w;
        }
        int i9 = this.f4131e | c0136n.f4131e;
        int i10 = this.f4132f | c0136n.f4132f;
        C0133k c0133k = c0136n.f4143r;
        ArrayList arrayList = new ArrayList();
        I i11 = i4;
        if (c0133k != null) {
            String str6 = c0133k.f4076l;
            C0132j[] c0132jArr = c0133k.f4074j;
            int length = c0132jArr.length;
            int i12 = 0;
            while (i12 < length) {
                int i13 = i12;
                C0132j c0132j = c0132jArr[i13];
                int i14 = length;
                if (c0132j.f4073n != null) {
                    arrayList.add(c0132j);
                }
                i12 = i13 + 1;
                length = i14;
            }
            str2 = str6;
        } else {
            str2 = null;
        }
        C0133k c0133k2 = this.f4143r;
        if (c0133k2 != null) {
            if (str2 == null) {
                str2 = c0133k2.f4076l;
            }
            int size = arrayList.size();
            C0132j[] c0132jArr2 = c0133k2.f4074j;
            String str7 = str2;
            int length2 = c0132jArr2.length;
            int i15 = 0;
            while (i15 < length2) {
                int i16 = i15;
                C0132j c0132j2 = c0132jArr2[i16];
                int i17 = length2;
                if (c0132j2.f4073n != null) {
                    UUID uuid = c0132j2.f4071k;
                    i3 = i6;
                    int i18 = 0;
                    while (true) {
                        if (i18 >= size) {
                            i2 = size;
                            arrayList.add(c0132j2);
                            break;
                        }
                        i2 = size;
                        if (((C0132j) arrayList.get(i18)).f4071k.equals(uuid)) {
                            break;
                        }
                        i18++;
                        size = i2;
                    }
                } else {
                    i2 = size;
                    i3 = i6;
                }
                i15 = i16 + 1;
                length2 = i17;
                i6 = i3;
                size = i2;
            }
            str2 = str7;
        }
        int i19 = i6;
        C0133k c0133k3 = arrayList.isEmpty() ? null : new C0133k(str2, arrayList);
        C0135m c0135mA = a();
        c0135mA.f4089a = str3;
        c0135mA.f4090b = str4;
        c0135mA.f4091c = I.j(i11);
        c0135mA.f4092d = str;
        c0135mA.f4093e = i9;
        c0135mA.f4094f = i10;
        c0135mA.f4096h = i7;
        c0135mA.f4097i = i8;
        c0135mA.f4098j = str5;
        c0135mA.f4099k = bE;
        c0135mA.f4104q = c0133k3;
        c0135mA.f4109v = f2;
        c0135mA.f4086I = i5;
        c0135mA.f4087J = i19;
        return new C0136n(c0135mA);
    }

    public final boolean equals(Object obj) {
        int i2;
        if (this == obj) {
            return true;
        }
        if (obj == null || C0136n.class != obj.getClass()) {
            return false;
        }
        C0136n c0136n = (C0136n) obj;
        int i3 = this.f4126M;
        return (i3 == 0 || (i2 = c0136n.f4126M) == 0 || i3 == i2) && this.f4131e == c0136n.f4131e && this.f4132f == c0136n.f4132f && this.f4133g == c0136n.f4133g && this.f4134h == c0136n.f4134h && this.f4135i == c0136n.f4135i && this.f4140o == c0136n.f4140o && this.f4144s == c0136n.f4144s && this.f4146u == c0136n.f4146u && this.f4147v == c0136n.f4147v && this.f4149x == c0136n.f4149x && this.f4114A == c0136n.f4114A && this.f4116C == c0136n.f4116C && this.f4117D == c0136n.f4117D && this.f4118E == c0136n.f4118E && this.f4119F == c0136n.f4119F && this.f4120G == c0136n.f4120G && this.f4121H == c0136n.f4121H && this.f4123J == c0136n.f4123J && this.f4124K == c0136n.f4124K && this.f4125L == c0136n.f4125L && Float.compare(this.f4148w, c0136n.f4148w) == 0 && Float.compare(this.f4150y, c0136n.f4150y) == 0 && Objects.equals(this.f4127a, c0136n.f4127a) && Objects.equals(this.f4128b, c0136n.f4128b) && this.f4129c.equals(c0136n.f4129c) && Objects.equals(this.f4137k, c0136n.f4137k) && Objects.equals(this.m, c0136n.m) && Objects.equals(this.f4139n, c0136n.f4139n) && Objects.equals(this.f4130d, c0136n.f4130d) && Arrays.equals(this.f4151z, c0136n.f4151z) && Objects.equals(this.f4138l, c0136n.f4138l) && Objects.equals(this.f4115B, c0136n.f4115B) && Objects.equals(this.f4143r, c0136n.f4143r) && b(c0136n);
    }

    public final int hashCode() {
        if (this.f4126M == 0) {
            String str = this.f4127a;
            int iHashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f4128b;
            int iHashCode2 = (this.f4129c.hashCode() + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
            String str3 = this.f4130d;
            int iHashCode3 = (((((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f4131e) * 31) + this.f4132f) * 31) + this.f4133g) * 31) + this.f4134h) * 31) + this.f4135i) * 31;
            String str4 = this.f4137k;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            B b2 = this.f4138l;
            int iHashCode5 = (iHashCode4 + (b2 == null ? 0 : b2.hashCode())) * 961;
            String str5 = this.m;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f4139n;
            this.f4126M = ((((((((((((((((((((Float.floatToIntBits(this.f4150y) + ((((Float.floatToIntBits(this.f4148w) + ((((((((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.f4140o) * 31) + ((int) this.f4144s)) * 31) + this.f4146u) * 31) + this.f4147v) * 31)) * 31) + this.f4149x) * 31)) * 31) + this.f4114A) * 31) + this.f4116C) * 31) + this.f4117D) * 31) + this.f4118E) * 31) + this.f4119F) * 31) + this.f4120G) * 31) + this.f4121H) * 31) + this.f4123J) * 31) + this.f4124K) * 31) + this.f4125L;
        }
        return this.f4126M;
    }

    public final String toString() {
        return "Format(" + this.f4127a + ", " + this.f4128b + ", " + this.m + ", " + this.f4139n + ", " + this.f4137k + ", " + this.f4136j + ", " + this.f4130d + ", [" + this.f4146u + ", " + this.f4147v + ", " + this.f4148w + ", " + this.f4115B + "], [" + this.f4116C + ", " + this.f4117D + "])";
    }
}
