package p045r0;

import B.z;
import T.K;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p012e1.b;
import p044r.a;
import p044r.k;
import p044r.o;

/* JADX INFO: loaded from: classes.dex */
public final class f extends h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o f4627h = new o();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final K f4628i = new K();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4629j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f4630k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e[] f4631l;
    public e m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public List f4632n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public List f4633o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public K f4634p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4635q;

    public f(int i2, List list) {
        this.f4630k = i2 == -1 ? 1 : i2;
        if (list != null) {
            byte[] bArr = a.f4489a;
            if (list.size() == 1 && ((byte[]) list.get(0)).length == 1) {
                byte b2 = ((byte[]) list.get(0))[0];
            }
        }
        this.f4631l = new e[8];
        for (int i3 = 0; i3 < 8; i3++) {
            this.f4631l[i3] = new e();
        }
        this.m = this.f4631l[0];
    }

    @Override // p045r0.h
    public final b f() {
        List list = this.f4632n;
        this.f4633o = list;
        list.getClass();
        return new b(list, 27);
    }

    @Override // p045r0.h, p050u.c
    public final void flush() {
        super.flush();
        this.f4632n = null;
        this.f4633o = null;
        this.f4635q = 0;
        this.m = this.f4631l[0];
        l();
        this.f4634p = null;
    }

    @Override // p045r0.h
    public final void g(g gVar) {
        ByteBuffer byteBuffer = gVar.f4874n;
        byteBuffer.getClass();
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        o oVar = this.f4627h;
        oVar.E(bArrArray, iLimit);
        while (oVar.a() >= 3) {
            int iU = oVar.u();
            int i2 = iU & 3;
            boolean z2 = (iU & 4) == 4;
            byte bU = (byte) oVar.u();
            byte bU2 = (byte) oVar.u();
            if (i2 == 2 || i2 == 3) {
                if (z2) {
                    if (i2 == 3) {
                        j();
                        int i3 = (bU & 192) >> 6;
                        int i4 = this.f4629j;
                        if (i4 != -1 && i3 != (i4 + 1) % 4) {
                            l();
                            k.w("Cea708Decoder", "Sequence number discontinuity. previous=" + this.f4629j + " current=" + i3);
                        }
                        this.f4629j = i3;
                        int i5 = bU & 63;
                        if (i5 == 0) {
                            i5 = 64;
                        }
                        K k2 = new K(i3, i5);
                        this.f4634p = k2;
                        byte[] bArr = k2.f2289b;
                        k2.f2292e = 1;
                        bArr[0] = bU2;
                    } else {
                        k.c(i2 == 2);
                        K k3 = this.f4634p;
                        if (k3 == null) {
                            k.k("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = k3.f2289b;
                            int i6 = k3.f2292e;
                            int i7 = i6 + 1;
                            k3.f2292e = i7;
                            bArr2[i6] = bU;
                            k3.f2292e = i6 + 2;
                            bArr2[i7] = bU2;
                        }
                    }
                    K k4 = this.f4634p;
                    if (k4.f2292e == (k4.f2291d * 2) - 1) {
                        j();
                    }
                }
            }
        }
    }

    @Override // p045r0.h
    public final boolean i() {
        return this.f4632n != this.f4633o;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:227:0x053f  */
    public final void j() {
        char c2;
        boolean z2;
        K k2 = this.f4634p;
        if (k2 == null) {
            return;
        }
        int i2 = 2;
        if (k2.f2292e != (k2.f2291d * 2) - 1) {
            k.j("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.f4634p.f2291d * 2) - 1) + ", but current index is " + this.f4634p.f2292e + " (sequence number " + this.f4634p.f2290c + ");");
        }
        K k3 = this.f4634p;
        byte[] bArr = k3.f2289b;
        int i3 = k3.f2292e;
        K k4 = this.f4628i;
        k4.p(bArr, i3);
        boolean z3 = false;
        while (k4.b() > 0) {
            int i4 = 3;
            int i5 = k4.i(3);
            int i6 = k4.i(5);
            if (i5 == 7) {
                k4.t(i2);
                i5 = k4.i(6);
                if (i5 < 7) {
                    z.k(i5, "Invalid extended service number: ", "Cea708Decoder");
                }
            }
            if (i6 == 0) {
                if (i5 != 0) {
                    k.w("Cea708Decoder", "serviceNumber is non-zero (" + i5 + ") when blockSize is 0");
                }
                if (z3) {
                    this.f4632n = k();
                }
                this.f4634p = null;
            }
            if (i5 != this.f4630k) {
                k4.u(i6);
            } else {
                int iG = (i6 * 8) + k4.g();
                while (k4.g() < iG) {
                    int i7 = k4.i(8);
                    if (i7 != 16) {
                        if (i7 <= 31) {
                            if (i7 != 0) {
                                if (i7 == i4) {
                                    this.f4632n = k();
                                } else if (i7 != 8) {
                                    switch (i7) {
                                        case 12:
                                            l();
                                            break;
                                        case 13:
                                            this.m.a('\n');
                                            break;
                                        case 14:
                                            break;
                                        default:
                                            if (i7 >= 17 && i7 <= 23) {
                                                k.w("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i7);
                                                k4.t(8);
                                            } else if (i7 < 24 || i7 > 31) {
                                                z.k(i7, "Invalid C0 command: ", "Cea708Decoder");
                                            } else {
                                                k.w("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i7);
                                                k4.t(16);
                                            }
                                            break;
                                    }
                                } else {
                                    SpannableStringBuilder spannableStringBuilder = this.m.f4608b;
                                    int length = spannableStringBuilder.length();
                                    if (length > 0) {
                                        spannableStringBuilder.delete(length - 1, length);
                                    }
                                }
                            }
                        } else if (i7 <= 127) {
                            if (i7 == 127) {
                                this.m.a((char) 9835);
                            } else {
                                this.m.a((char) (i7 & 255));
                            }
                            z3 = true;
                        } else {
                            if (i7 <= 159) {
                                e[] eVarArr = this.f4631l;
                                switch (i7) {
                                    case 128:
                                    case 129:
                                    case 130:
                                    case 131:
                                    case 132:
                                    case 133:
                                    case 134:
                                    case 135:
                                        z2 = true;
                                        int i8 = i7 - 128;
                                        if (this.f4635q != i8) {
                                            this.f4635q = i8;
                                            this.m = eVarArr[i8];
                                        }
                                        break;
                                    case 136:
                                        z2 = true;
                                        for (int i9 = 1; i9 <= 8; i9++) {
                                            if (k4.h()) {
                                                e eVar = eVarArr[8 - i9];
                                                eVar.f4607a.clear();
                                                eVar.f4608b.clear();
                                                eVar.f4620o = -1;
                                                eVar.f4621p = -1;
                                                eVar.f4622q = -1;
                                                eVar.f4624s = -1;
                                                eVar.f4626u = 0;
                                            }
                                        }
                                        break;
                                    case 137:
                                        for (int i10 = 1; i10 <= 8; i10++) {
                                            if (k4.h()) {
                                                eVarArr[8 - i10].f4610d = true;
                                            }
                                        }
                                        z2 = true;
                                        break;
                                    case 138:
                                        for (int i11 = 1; i11 <= 8; i11++) {
                                            if (k4.h()) {
                                                eVarArr[8 - i11].f4610d = false;
                                            }
                                        }
                                        z2 = true;
                                        break;
                                    case 139:
                                        for (int i12 = 1; i12 <= 8; i12++) {
                                            if (k4.h()) {
                                                e eVar2 = eVarArr[8 - i12];
                                                eVar2.f4610d = !eVar2.f4610d;
                                            }
                                        }
                                        z2 = true;
                                        break;
                                    case 140:
                                        for (int i13 = 1; i13 <= 8; i13++) {
                                            if (k4.h()) {
                                                eVarArr[8 - i13].d();
                                            }
                                        }
                                        z2 = true;
                                        break;
                                    case 141:
                                        k4.t(8);
                                        z2 = true;
                                        break;
                                    case 142:
                                        z2 = true;
                                        break;
                                    case 143:
                                        l();
                                        z2 = true;
                                        break;
                                    case 144:
                                        int i14 = i2;
                                        if (this.m.f4609c) {
                                            k4.i(4);
                                            k4.i(i14);
                                            k4.i(i14);
                                            boolean zH = k4.h();
                                            boolean zH2 = k4.h();
                                            i4 = 3;
                                            k4.i(3);
                                            k4.i(3);
                                            this.m.e(zH, zH2);
                                            z2 = true;
                                        } else {
                                            k4.t(16);
                                            z2 = true;
                                            i4 = 3;
                                        }
                                        break;
                                    case 145:
                                        if (this.m.f4609c) {
                                            int iC = e.c(k4.i(2), k4.i(2), k4.i(2), k4.i(2));
                                            int iC2 = e.c(k4.i(2), k4.i(2), k4.i(2), k4.i(2));
                                            k4.t(2);
                                            e.c(k4.i(2), k4.i(2), k4.i(2), 0);
                                            this.m.f(iC, iC2);
                                        } else {
                                            k4.t(24);
                                        }
                                        z2 = true;
                                        i4 = 3;
                                        break;
                                    case 146:
                                        if (this.m.f4609c) {
                                            k4.t(4);
                                            int i15 = k4.i(4);
                                            k4.t(2);
                                            k4.i(6);
                                            e eVar3 = this.m;
                                            if (eVar3.f4626u != i15) {
                                                eVar3.a('\n');
                                            }
                                            eVar3.f4626u = i15;
                                        } else {
                                            k4.t(16);
                                        }
                                        z2 = true;
                                        i4 = 3;
                                        break;
                                    case 147:
                                    case 148:
                                    case 149:
                                    case 150:
                                    default:
                                        z.k(i7, "Invalid C1 command: ", "Cea708Decoder");
                                        z2 = true;
                                        break;
                                    case 151:
                                        if (this.m.f4609c) {
                                            int iC3 = e.c(k4.i(2), k4.i(2), k4.i(2), k4.i(2));
                                            k4.i(2);
                                            e.c(k4.i(2), k4.i(2), k4.i(2), 0);
                                            k4.h();
                                            k4.h();
                                            k4.i(2);
                                            k4.i(2);
                                            int i16 = k4.i(2);
                                            k4.t(8);
                                            e eVar4 = this.m;
                                            eVar4.f4619n = iC3;
                                            eVar4.f4617k = i16;
                                        } else {
                                            k4.t(32);
                                        }
                                        z2 = true;
                                        i4 = 3;
                                        break;
                                    case 152:
                                    case 153:
                                    case 154:
                                    case 155:
                                    case 156:
                                    case 157:
                                    case 158:
                                    case 159:
                                        int i17 = i7 - 152;
                                        e eVar5 = eVarArr[i17];
                                        k4.t(i2);
                                        boolean zH3 = k4.h();
                                        k4.t(i2);
                                        int i18 = k4.i(i4);
                                        boolean zH4 = k4.h();
                                        int i19 = k4.i(7);
                                        int i20 = k4.i(8);
                                        int i21 = k4.i(4);
                                        int i22 = k4.i(4);
                                        k4.t(i2);
                                        k4.t(6);
                                        k4.t(i2);
                                        int i23 = k4.i(3);
                                        int i24 = k4.i(3);
                                        ArrayList arrayList = eVar5.f4607a;
                                        eVar5.f4609c = true;
                                        eVar5.f4610d = zH3;
                                        eVar5.f4611e = i18;
                                        eVar5.f4612f = zH4;
                                        eVar5.f4613g = i19;
                                        eVar5.f4614h = i20;
                                        eVar5.f4615i = i21;
                                        int i25 = i22 + 1;
                                        if (eVar5.f4616j != i25) {
                                            eVar5.f4616j = i25;
                                            while (true) {
                                                if (arrayList.size() >= eVar5.f4616j || arrayList.size() >= 15) {
                                                    arrayList.remove(0);
                                                }
                                            }
                                        }
                                        if (i23 != 0 && eVar5.f4618l != i23) {
                                            eVar5.f4618l = i23;
                                            int i26 = i23 - 1;
                                            int i27 = e.f4598B[i26];
                                            boolean z4 = e.f4597A[i26];
                                            int i28 = e.f4605y[i26];
                                            int i29 = e.f4606z[i26];
                                            int i30 = e.f4604x[i26];
                                            eVar5.f4619n = i27;
                                            eVar5.f4617k = i30;
                                        }
                                        if (i24 != 0 && eVar5.m != i24) {
                                            eVar5.m = i24;
                                            int i31 = i24 - 1;
                                            int i32 = e.f4600D[i31];
                                            int i33 = e.f4599C[i31];
                                            eVar5.e(false, false);
                                            eVar5.f(e.f4602v, e.f4601E[i31]);
                                        }
                                        if (this.f4635q != i17) {
                                            this.f4635q = i17;
                                            this.m = eVarArr[i17];
                                        }
                                        z2 = true;
                                        i4 = 3;
                                        break;
                                }
                            } else {
                                z2 = true;
                                if (i7 <= 255) {
                                    this.m.a((char) (i7 & 255));
                                } else {
                                    z.k(i7, "Invalid base command: ", "Cea708Decoder");
                                }
                                i2 = 2;
                                c2 = 7;
                            }
                            z3 = z2;
                            i2 = 2;
                            c2 = 7;
                        }
                        c2 = 7;
                    } else {
                        int i34 = k4.i(8);
                        if (i34 <= 31) {
                            c2 = 7;
                            if (i34 > 7) {
                                if (i34 <= 15) {
                                    k4.t(8);
                                } else if (i34 <= 23) {
                                    k4.t(16);
                                } else if (i34 <= 31) {
                                    k4.t(24);
                                }
                            }
                        } else {
                            c2 = 7;
                            if (i34 <= 127) {
                                if (i34 == 32) {
                                    this.m.a(' ');
                                } else if (i34 == 33) {
                                    this.m.a((char) 160);
                                } else if (i34 == 37) {
                                    this.m.a((char) 8230);
                                } else if (i34 == 42) {
                                    this.m.a((char) 352);
                                } else if (i34 == 44) {
                                    this.m.a((char) 338);
                                } else if (i34 == 63) {
                                    this.m.a((char) 376);
                                } else if (i34 == 57) {
                                    this.m.a((char) 8482);
                                } else if (i34 == 58) {
                                    this.m.a((char) 353);
                                } else if (i34 == 60) {
                                    this.m.a((char) 339);
                                } else if (i34 != 61) {
                                    switch (i34) {
                                        case 48:
                                            this.m.a((char) 9608);
                                            break;
                                        case 49:
                                            this.m.a((char) 8216);
                                            break;
                                        case 50:
                                            this.m.a((char) 8217);
                                            break;
                                        case 51:
                                            this.m.a((char) 8220);
                                            break;
                                        case 52:
                                            this.m.a((char) 8221);
                                            break;
                                        case 53:
                                            this.m.a((char) 8226);
                                            break;
                                        default:
                                            switch (i34) {
                                                case 118:
                                                    this.m.a((char) 8539);
                                                    break;
                                                case 119:
                                                    this.m.a((char) 8540);
                                                    break;
                                                case 120:
                                                    this.m.a((char) 8541);
                                                    break;
                                                case 121:
                                                    this.m.a((char) 8542);
                                                    break;
                                                case 122:
                                                    this.m.a((char) 9474);
                                                    break;
                                                case 123:
                                                    this.m.a((char) 9488);
                                                    break;
                                                case 124:
                                                    this.m.a((char) 9492);
                                                    break;
                                                case 125:
                                                    this.m.a((char) 9472);
                                                    break;
                                                case 126:
                                                    this.m.a((char) 9496);
                                                    break;
                                                case 127:
                                                    this.m.a((char) 9484);
                                                    break;
                                                default:
                                                    z.k(i34, "Invalid G2 character: ", "Cea708Decoder");
                                                    break;
                                            }
                                            break;
                                    }
                                } else {
                                    this.m.a((char) 8480);
                                }
                                i2 = 2;
                                z3 = true;
                            } else if (i34 > 159) {
                                i2 = 2;
                                if (i34 <= 255) {
                                    if (i34 == 160) {
                                        this.m.a((char) 13252);
                                    } else {
                                        z.k(i34, "Invalid G3 character: ", "Cea708Decoder");
                                        this.m.a('_');
                                    }
                                    z3 = true;
                                } else {
                                    z.k(i34, "Invalid extended command: ", "Cea708Decoder");
                                }
                            } else if (i34 <= 135) {
                                k4.t(32);
                            } else if (i34 <= 143) {
                                k4.t(40);
                            } else if (i34 <= 159) {
                                i2 = 2;
                                k4.t(2);
                                k4.t(k4.i(6) * 8);
                            }
                        }
                        i2 = 2;
                    }
                    i2 = i2;
                }
            }
        }
        if (z3) {
            this.f4632n = k();
        }
        this.f4634p = null;
    }

    public final List k() {
        d dVar;
        Layout.Alignment alignment;
        float f2;
        float f3;
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 8; i2++) {
            e[] eVarArr = this.f4631l;
            e eVar = eVarArr[i2];
            if (eVar.f4609c && (!eVar.f4607a.isEmpty() || eVar.f4608b.length() != 0)) {
                e eVar2 = eVarArr[i2];
                if (eVar2.f4610d) {
                    ArrayList arrayList2 = eVar2.f4607a;
                    if (!eVar2.f4609c || (arrayList2.isEmpty() && eVar2.f4608b.length() == 0)) {
                        dVar = null;
                    } else {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            spannableStringBuilder.append((CharSequence) arrayList2.get(i3));
                            spannableStringBuilder.append('\n');
                        }
                        spannableStringBuilder.append((CharSequence) eVar2.b());
                        int i4 = eVar2.f4617k;
                        if (i4 == 0) {
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                        } else if (i4 == 1) {
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                        } else if (i4 != 2) {
                            if (i4 != 3) {
                                throw new IllegalArgumentException("Unexpected justification value: " + eVar2.f4617k);
                            }
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                        } else {
                            alignment = Layout.Alignment.ALIGN_CENTER;
                        }
                        Layout.Alignment alignment2 = alignment;
                        if (eVar2.f4612f) {
                            f2 = eVar2.f4614h / 99.0f;
                            f3 = eVar2.f4613g / 99.0f;
                        } else {
                            f2 = eVar2.f4614h / 209.0f;
                            f3 = eVar2.f4613g / 74.0f;
                        }
                        float f4 = (f2 * 0.9f) + 0.05f;
                        float f5 = (f3 * 0.9f) + 0.05f;
                        int i5 = eVar2.f4615i;
                        int i6 = i5 / 3;
                        int i7 = i6 == 0 ? 0 : i6 == 1 ? 1 : 2;
                        int i8 = i5 % 3;
                        int i9 = i8 == 0 ? 0 : i8 == 1 ? 1 : 2;
                        int i10 = eVar2.f4619n;
                        dVar = new d(spannableStringBuilder, alignment2, f5, i7, f4, i9, i10 != e.f4603w, i10, eVar2.f4611e);
                    }
                    if (dVar != null) {
                        arrayList.add(dVar);
                    }
                } else {
                    continue;
                }
            }
        }
        Collections.sort(arrayList, d.f4594c);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            arrayList3.add(((d) arrayList.get(i11)).f4595a);
        }
        return Collections.unmodifiableList(arrayList3);
    }

    public final void l() {
        for (int i2 = 0; i2 < 8; i2++) {
            this.f4631l[i2].d();
        }
    }
}
