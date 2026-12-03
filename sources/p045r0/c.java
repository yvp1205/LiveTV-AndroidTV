package p045r0;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p012e1.b;
import p044r.k;
import p044r.o;

/* JADX INFO: loaded from: classes.dex */
public final class c extends h {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4578i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4579j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f4580k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public List f4583o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public List f4584p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4585q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4586r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f4587s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f4588t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public byte f4589u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public byte f4590v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f4592x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f4593y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f4576z = {11, 1, 3, 12, 14, 5, 7, 9};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final int[] f4569A = {0, 4, 8, 12, 16, 20, 24, 28};

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final int[] f4570B = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final int[] f4571C = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final int[] f4572D = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final int[] f4573E = {193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final int[] f4574F = {195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final boolean[] f4575G = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o f4577h = new o();
    public final ArrayList m = new ArrayList();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public b f4582n = new b(0, 4);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f4591w = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f4581l = 16000000;

    public c(String str, int i2) {
        this.f4578i = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i2 == 1) {
            this.f4580k = 0;
            this.f4579j = 0;
        } else if (i2 == 2) {
            this.f4580k = 1;
            this.f4579j = 0;
        } else if (i2 == 3) {
            this.f4580k = 0;
            this.f4579j = 1;
        } else if (i2 != 4) {
            k.w("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.f4580k = 0;
            this.f4579j = 0;
        } else {
            this.f4580k = 1;
            this.f4579j = 1;
        }
        l(0);
        k();
        this.f4592x = true;
        this.f4593y = -9223372036854775807L;
    }

    @Override // p045r0.h
    public final b f() {
        List list = this.f4583o;
        this.f4584p = list;
        list.getClass();
        return new b(list, 27);
    }

    @Override // p045r0.h, p050u.c
    public final void flush() {
        super.flush();
        this.f4583o = null;
        this.f4584p = null;
        l(0);
        this.f4586r = 4;
        this.f4582n.f4568h = 4;
        k();
        this.f4587s = false;
        this.f4588t = false;
        this.f4589u = (byte) 0;
        this.f4590v = (byte) 0;
        this.f4591w = 0;
        this.f4592x = true;
        this.f4593y = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x019a  */
    /* JADX WARN: Code duplicated, block: B:123:0x01a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x01ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:131:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:133:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:134:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:137:0x01c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:140:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:141:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:142:0x01da  */
    /* JADX WARN: Code duplicated, block: B:143:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:148:0x0207 A[LOOP:1: B:146:0x0201->B:148:0x0207, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:149:0x020b  */
    /* JADX WARN: Code duplicated, block: B:151:0x0211 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:152:0x0213  */
    /* JADX WARN: Code duplicated, block: B:153:0x0218  */
    /* JADX WARN: Code duplicated, block: B:154:0x021f  */
    /* JADX WARN: Code duplicated, block: B:155:0x022a  */
    /* JADX WARN: Code duplicated, block: B:156:0x0235  */
    /* JADX WARN: Code duplicated, block: B:157:0x0240  */
    /* JADX WARN: Code duplicated, block: B:158:0x0245  */
    /* JADX WARN: Code duplicated, block: B:159:0x024a  */
    /* JADX WARN: Code duplicated, block: B:161:0x025b  */
    /* JADX WARN: Code duplicated, block: B:179:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x007e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x0014 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x0014 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0014 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    /* JADX WARN: Code duplicated, block: B:49:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x0096  */
    /* JADX WARN: Code duplicated, block: B:52:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a6 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:64:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00de  */
    /* JADX WARN: Code duplicated, block: B:83:0x0100 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0102  */
    /* JADX WARN: Code duplicated, block: B:91:0x012a  */
    /* JADX WARN: Code duplicated, block: B:93:0x012e  */
    @Override // p045r0.h
    public final void g(g gVar) {
        boolean z2;
        int i2;
        int[] iArr;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList;
        int iMin;
        ByteBuffer byteBuffer = gVar.f4874n;
        byteBuffer.getClass();
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        o oVar = this.f4577h;
        oVar.E(bArrArray, iLimit);
        boolean z3 = false;
        while (true) {
            int iA = oVar.a();
            int i6 = this.f4578i;
            if (iA < i6) {
                if (z3) {
                    int i7 = this.f4585q;
                    if (i7 == 1 || i7 == 3) {
                        this.f4583o = j();
                        this.f4593y = this.f4641e;
                        return;
                    }
                    return;
                }
                return;
            }
            int iU = i6 == 2 ? -4 : oVar.u();
            int iU2 = oVar.u();
            int iU3 = oVar.u();
            if ((iU & 2) == 0 && (iU & 1) == this.f4579j) {
                byte b2 = (byte) (iU2 & 127);
                byte b3 = (byte) (iU3 & 127);
                if (b2 != 0 || b3 != 0) {
                    boolean z4 = this.f4587s;
                    if ((iU & 4) == 4) {
                        boolean[] zArr = f4575G;
                        if (zArr[iU2] && zArr[iU3]) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    this.f4587s = z2;
                    if (!z2 || (b2 & 240) != 16) {
                        this.f4588t = false;
                        if (!z2) {
                            if (1 > b2 && b2 <= 15) {
                                this.f4592x = false;
                            } else if ((b2 & 246) == 20) {
                                if (b3 == 32 && b3 != 47) {
                                    switch (b3) {
                                        default:
                                            switch (b3) {
                                                case 42:
                                                case 43:
                                                    this.f4592x = false;
                                                    break;
                                            }
                                        case 37:
                                        case 38:
                                        case 39:
                                            this.f4592x = true;
                                            break;
                                    }
                                } else {
                                    this.f4592x = true;
                                }
                            }
                            if (this.f4592x) {
                                i2 = b2 & 224;
                                if (i2 == 0) {
                                    this.f4591w = (b2 >> 3) & 1;
                                }
                                if (this.f4591w != this.f4580k) {
                                    if (i2 == 0) {
                                        i3 = b2 & 247;
                                        if (i3 == 17 || (b3 & 240) != 48) {
                                            i4 = b2 & 246;
                                            if (i4 != 18 && (b3 & 224) == 32) {
                                                this.f4582n.b();
                                                this.f4582n.a((char) ((b2 & 1) == 0 ? f4573E[b3 & 31] : f4574F[b3 & 31]));
                                            } else if (i3 != 17 && (b3 & 240) == 32) {
                                                this.f4582n.a(' ');
                                                boolean z5 = (b3 & 1) == 1;
                                                b bVar = this.f4582n;
                                                bVar.f4561a.add(new a((b3 >> 1) & 7, bVar.f4563c.length(), z5));
                                            } else if ((b2 & 240) != 16 && (b3 & 192) == 64) {
                                                int i8 = f4576z[b2 & 7];
                                                if ((b3 & 32) != 0) {
                                                    i8++;
                                                }
                                                b bVar2 = this.f4582n;
                                                if (i8 != bVar2.f4564d) {
                                                    if (this.f4585q != 1 && !bVar2.e()) {
                                                        b bVar3 = new b(this.f4585q, this.f4586r);
                                                        this.f4582n = bVar3;
                                                        this.m.add(bVar3);
                                                    }
                                                    this.f4582n.f4564d = i8;
                                                }
                                                boolean z6 = (b3 & 16) == 16;
                                                boolean z7 = (b3 & 1) == 1;
                                                int i9 = (b3 >> 1) & 7;
                                                b bVar4 = this.f4582n;
                                                bVar4.f4561a.add(new a(z6 ? 8 : i9, bVar4.f4563c.length(), z7));
                                                if (z6) {
                                                    this.f4582n.f4565e = f4569A[i9];
                                                }
                                            } else if (i3 != 23 && b3 >= 33 && b3 <= 35) {
                                                this.f4582n.f4566f = b3 - 32;
                                            } else if (i4 == 20 && (b3 & 240) == 32) {
                                                if (b3 == 32) {
                                                    l(2);
                                                } else if (b3 != 41) {
                                                    switch (b3) {
                                                        case 37:
                                                            l(1);
                                                            this.f4586r = 2;
                                                            this.f4582n.f4568h = 2;
                                                            break;
                                                        case 38:
                                                            l(1);
                                                            this.f4586r = 3;
                                                            this.f4582n.f4568h = 3;
                                                            break;
                                                        case 39:
                                                            l(1);
                                                            this.f4586r = 4;
                                                            this.f4582n.f4568h = 4;
                                                            break;
                                                        default:
                                                            i5 = this.f4585q;
                                                            if (i5 != 0) {
                                                                if (b3 != 33) {
                                                                    switch (b3) {
                                                                        case 44:
                                                                            this.f4583o = Collections.EMPTY_LIST;
                                                                            if (i5 != 1 || i5 == 3) {
                                                                                k();
                                                                            }
                                                                            break;
                                                                        case 45:
                                                                            if (i5 == 1 && !this.f4582n.e()) {
                                                                                b bVar5 = this.f4582n;
                                                                                arrayList = bVar5.f4562b;
                                                                                arrayList.add(bVar5.d());
                                                                                bVar5.f4563c.setLength(0);
                                                                                bVar5.f4561a.clear();
                                                                                iMin = Math.min(bVar5.f4568h, bVar5.f4564d);
                                                                                while (arrayList.size() >= iMin) {
                                                                                    arrayList.remove(0);
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            k();
                                                                            break;
                                                                        case 47:
                                                                            this.f4583o = j();
                                                                            k();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.f4582n.b();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    l(3);
                                                }
                                            }
                                        } else {
                                            this.f4582n.a((char) f4572D[b3 & 15]);
                                        }
                                    } else {
                                        b bVar6 = this.f4582n;
                                        iArr = f4571C;
                                        bVar6.a((char) iArr[(b2 & 127) - 32]);
                                        if ((b3 & 224) != 0) {
                                            this.f4582n.a((char) iArr[(b3 & 127) - 32]);
                                        }
                                    }
                                    z3 = true;
                                }
                            }
                        } else if (z4) {
                            k();
                            z3 = true;
                        }
                    } else if (this.f4588t && this.f4589u == b2 && this.f4590v == b3) {
                        this.f4588t = false;
                    } else {
                        this.f4588t = true;
                        this.f4589u = b2;
                        this.f4590v = b3;
                        if (!z2) {
                            if (1 > b2) {
                                if ((b2 & 246) == 20) {
                                    if (b3 == 32) {
                                        this.f4592x = true;
                                    } else {
                                        this.f4592x = true;
                                    }
                                }
                            } else if ((b2 & 246) == 20) {
                                if (b3 == 32) {
                                    this.f4592x = true;
                                } else {
                                    this.f4592x = true;
                                }
                            }
                            if (this.f4592x) {
                                i2 = b2 & 224;
                                if (i2 == 0) {
                                    this.f4591w = (b2 >> 3) & 1;
                                }
                                if (this.f4591w != this.f4580k) {
                                    if (i2 == 0) {
                                        i3 = b2 & 247;
                                        if (i3 == 17) {
                                            i4 = b2 & 246;
                                            if (i4 != 18) {
                                                if (i3 != 17) {
                                                    if ((b2 & 240) != 16) {
                                                        if (i3 != 23) {
                                                            if (i4 == 20) {
                                                                if (b3 == 32) {
                                                                    l(2);
                                                                } else if (b3 != 41) {
                                                                    switch (b3) {
                                                                        case 37:
                                                                            l(1);
                                                                            this.f4586r = 2;
                                                                            this.f4582n.f4568h = 2;
                                                                            break;
                                                                        case 38:
                                                                            l(1);
                                                                            this.f4586r = 3;
                                                                            this.f4582n.f4568h = 3;
                                                                            break;
                                                                        case 39:
                                                                            l(1);
                                                                            this.f4586r = 4;
                                                                            this.f4582n.f4568h = 4;
                                                                            break;
                                                                        default:
                                                                            i5 = this.f4585q;
                                                                            if (i5 != 0) {
                                                                                if (b3 != 33) {
                                                                                    switch (b3) {
                                                                                        case 44:
                                                                                            this.f4583o = Collections.EMPTY_LIST;
                                                                                            if (i5 != 1) {
                                                                                                k();
                                                                                            } else {
                                                                                                k();
                                                                                            }
                                                                                            break;
                                                                                        case 45:
                                                                                            if (i5 == 1) {
                                                                                                b bVar7 = this.f4582n;
                                                                                                arrayList = bVar7.f4562b;
                                                                                                arrayList.add(bVar7.d());
                                                                                                bVar7.f4563c.setLength(0);
                                                                                                bVar7.f4561a.clear();
                                                                                                iMin = Math.min(bVar7.f4568h, bVar7.f4564d);
                                                                                                while (arrayList.size() >= iMin) {
                                                                                                    arrayList.remove(0);
                                                                                                }
                                                                                            }
                                                                                            break;
                                                                                        case 46:
                                                                                            k();
                                                                                            break;
                                                                                        case 47:
                                                                                            this.f4583o = j();
                                                                                            k();
                                                                                            break;
                                                                                    }
                                                                                } else {
                                                                                    this.f4582n.b();
                                                                                    break;
                                                                                }
                                                                            }
                                                                            break;
                                                                    }
                                                                } else {
                                                                    l(3);
                                                                }
                                                            }
                                                        } else if (i4 == 20) {
                                                            if (b3 == 32) {
                                                                l(2);
                                                            } else if (b3 != 41) {
                                                                switch (b3) {
                                                                    case 37:
                                                                        l(1);
                                                                        this.f4586r = 2;
                                                                        this.f4582n.f4568h = 2;
                                                                        break;
                                                                    case 38:
                                                                        l(1);
                                                                        this.f4586r = 3;
                                                                        this.f4582n.f4568h = 3;
                                                                        break;
                                                                    case 39:
                                                                        l(1);
                                                                        this.f4586r = 4;
                                                                        this.f4582n.f4568h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.f4585q;
                                                                        if (i5 != 0) {
                                                                            if (b3 != 33) {
                                                                                switch (b3) {
                                                                                    case 44:
                                                                                        this.f4583o = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            b bVar8 = this.f4582n;
                                                                                            arrayList = bVar8.f4562b;
                                                                                            arrayList.add(bVar8.d());
                                                                                            bVar8.f4563c.setLength(0);
                                                                                            bVar8.f4561a.clear();
                                                                                            iMin = Math.min(bVar8.f4568h, bVar8.f4564d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f4583o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f4582n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i3 != 23) {
                                                        if (i4 == 20) {
                                                            if (b3 == 32) {
                                                                l(2);
                                                            } else if (b3 != 41) {
                                                                switch (b3) {
                                                                    case 37:
                                                                        l(1);
                                                                        this.f4586r = 2;
                                                                        this.f4582n.f4568h = 2;
                                                                        break;
                                                                    case 38:
                                                                        l(1);
                                                                        this.f4586r = 3;
                                                                        this.f4582n.f4568h = 3;
                                                                        break;
                                                                    case 39:
                                                                        l(1);
                                                                        this.f4586r = 4;
                                                                        this.f4582n.f4568h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.f4585q;
                                                                        if (i5 != 0) {
                                                                            if (b3 != 33) {
                                                                                switch (b3) {
                                                                                    case 44:
                                                                                        this.f4583o = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            b bVar9 = this.f4582n;
                                                                                            arrayList = bVar9.f4562b;
                                                                                            arrayList.add(bVar9.d());
                                                                                            bVar9.f4563c.setLength(0);
                                                                                            bVar9.f4561a.clear();
                                                                                            iMin = Math.min(bVar9.f4568h, bVar9.f4564d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f4583o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f4582n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i4 == 20) {
                                                        if (b3 == 32) {
                                                            l(2);
                                                        } else if (b3 != 41) {
                                                            switch (b3) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f4586r = 2;
                                                                    this.f4582n.f4568h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f4586r = 3;
                                                                    this.f4582n.f4568h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f4586r = 4;
                                                                    this.f4582n.f4568h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.f4585q;
                                                                    if (i5 != 0) {
                                                                        if (b3 != 33) {
                                                                            switch (b3) {
                                                                                case 44:
                                                                                    this.f4583o = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        b bVar10 = this.f4582n;
                                                                                        arrayList = bVar10.f4562b;
                                                                                        arrayList.add(bVar10.d());
                                                                                        bVar10.f4563c.setLength(0);
                                                                                        bVar10.f4561a.clear();
                                                                                        iMin = Math.min(bVar10.f4568h, bVar10.f4564d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f4583o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f4582n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if ((b2 & 240) != 16) {
                                                    if (i3 != 23) {
                                                        if (i4 == 20) {
                                                            if (b3 == 32) {
                                                                l(2);
                                                            } else if (b3 != 41) {
                                                                switch (b3) {
                                                                    case 37:
                                                                        l(1);
                                                                        this.f4586r = 2;
                                                                        this.f4582n.f4568h = 2;
                                                                        break;
                                                                    case 38:
                                                                        l(1);
                                                                        this.f4586r = 3;
                                                                        this.f4582n.f4568h = 3;
                                                                        break;
                                                                    case 39:
                                                                        l(1);
                                                                        this.f4586r = 4;
                                                                        this.f4582n.f4568h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.f4585q;
                                                                        if (i5 != 0) {
                                                                            if (b3 != 33) {
                                                                                switch (b3) {
                                                                                    case 44:
                                                                                        this.f4583o = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            b bVar11 = this.f4582n;
                                                                                            arrayList = bVar11.f4562b;
                                                                                            arrayList.add(bVar11.d());
                                                                                            bVar11.f4563c.setLength(0);
                                                                                            bVar11.f4561a.clear();
                                                                                            iMin = Math.min(bVar11.f4568h, bVar11.f4564d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f4583o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f4582n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i4 == 20) {
                                                        if (b3 == 32) {
                                                            l(2);
                                                        } else if (b3 != 41) {
                                                            switch (b3) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f4586r = 2;
                                                                    this.f4582n.f4568h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f4586r = 3;
                                                                    this.f4582n.f4568h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f4586r = 4;
                                                                    this.f4582n.f4568h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.f4585q;
                                                                    if (i5 != 0) {
                                                                        if (b3 != 33) {
                                                                            switch (b3) {
                                                                                case 44:
                                                                                    this.f4583o = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        b bVar12 = this.f4582n;
                                                                                        arrayList = bVar12.f4562b;
                                                                                        arrayList.add(bVar12.d());
                                                                                        bVar12.f4563c.setLength(0);
                                                                                        bVar12.f4561a.clear();
                                                                                        iMin = Math.min(bVar12.f4568h, bVar12.f4564d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f4583o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f4582n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i3 != 23) {
                                                    if (i4 == 20) {
                                                        if (b3 == 32) {
                                                            l(2);
                                                        } else if (b3 != 41) {
                                                            switch (b3) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f4586r = 2;
                                                                    this.f4582n.f4568h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f4586r = 3;
                                                                    this.f4582n.f4568h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f4586r = 4;
                                                                    this.f4582n.f4568h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.f4585q;
                                                                    if (i5 != 0) {
                                                                        if (b3 != 33) {
                                                                            switch (b3) {
                                                                                case 44:
                                                                                    this.f4583o = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        b bVar13 = this.f4582n;
                                                                                        arrayList = bVar13.f4562b;
                                                                                        arrayList.add(bVar13.d());
                                                                                        bVar13.f4563c.setLength(0);
                                                                                        bVar13.f4561a.clear();
                                                                                        iMin = Math.min(bVar13.f4568h, bVar13.f4564d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f4583o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f4582n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i4 == 20) {
                                                    if (b3 == 32) {
                                                        l(2);
                                                    } else if (b3 != 41) {
                                                        switch (b3) {
                                                            case 37:
                                                                l(1);
                                                                this.f4586r = 2;
                                                                this.f4582n.f4568h = 2;
                                                                break;
                                                            case 38:
                                                                l(1);
                                                                this.f4586r = 3;
                                                                this.f4582n.f4568h = 3;
                                                                break;
                                                            case 39:
                                                                l(1);
                                                                this.f4586r = 4;
                                                                this.f4582n.f4568h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.f4585q;
                                                                if (i5 != 0) {
                                                                    if (b3 != 33) {
                                                                        switch (b3) {
                                                                            case 44:
                                                                                this.f4583o = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    b bVar14 = this.f4582n;
                                                                                    arrayList = bVar14.f4562b;
                                                                                    arrayList.add(bVar14.d());
                                                                                    bVar14.f4563c.setLength(0);
                                                                                    bVar14.f4561a.clear();
                                                                                    iMin = Math.min(bVar14.f4568h, bVar14.f4564d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.f4583o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f4582n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if (i3 != 17) {
                                                if ((b2 & 240) != 16) {
                                                    if (i3 != 23) {
                                                        if (i4 == 20) {
                                                            if (b3 == 32) {
                                                                l(2);
                                                            } else if (b3 != 41) {
                                                                switch (b3) {
                                                                    case 37:
                                                                        l(1);
                                                                        this.f4586r = 2;
                                                                        this.f4582n.f4568h = 2;
                                                                        break;
                                                                    case 38:
                                                                        l(1);
                                                                        this.f4586r = 3;
                                                                        this.f4582n.f4568h = 3;
                                                                        break;
                                                                    case 39:
                                                                        l(1);
                                                                        this.f4586r = 4;
                                                                        this.f4582n.f4568h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.f4585q;
                                                                        if (i5 != 0) {
                                                                            if (b3 != 33) {
                                                                                switch (b3) {
                                                                                    case 44:
                                                                                        this.f4583o = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            b bVar15 = this.f4582n;
                                                                                            arrayList = bVar15.f4562b;
                                                                                            arrayList.add(bVar15.d());
                                                                                            bVar15.f4563c.setLength(0);
                                                                                            bVar15.f4561a.clear();
                                                                                            iMin = Math.min(bVar15.f4568h, bVar15.f4564d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f4583o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f4582n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i4 == 20) {
                                                        if (b3 == 32) {
                                                            l(2);
                                                        } else if (b3 != 41) {
                                                            switch (b3) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f4586r = 2;
                                                                    this.f4582n.f4568h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f4586r = 3;
                                                                    this.f4582n.f4568h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f4586r = 4;
                                                                    this.f4582n.f4568h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.f4585q;
                                                                    if (i5 != 0) {
                                                                        if (b3 != 33) {
                                                                            switch (b3) {
                                                                                case 44:
                                                                                    this.f4583o = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        b bVar16 = this.f4582n;
                                                                                        arrayList = bVar16.f4562b;
                                                                                        arrayList.add(bVar16.d());
                                                                                        bVar16.f4563c.setLength(0);
                                                                                        bVar16.f4561a.clear();
                                                                                        iMin = Math.min(bVar16.f4568h, bVar16.f4564d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f4583o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f4582n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i3 != 23) {
                                                    if (i4 == 20) {
                                                        if (b3 == 32) {
                                                            l(2);
                                                        } else if (b3 != 41) {
                                                            switch (b3) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f4586r = 2;
                                                                    this.f4582n.f4568h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f4586r = 3;
                                                                    this.f4582n.f4568h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f4586r = 4;
                                                                    this.f4582n.f4568h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.f4585q;
                                                                    if (i5 != 0) {
                                                                        if (b3 != 33) {
                                                                            switch (b3) {
                                                                                case 44:
                                                                                    this.f4583o = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        b bVar17 = this.f4582n;
                                                                                        arrayList = bVar17.f4562b;
                                                                                        arrayList.add(bVar17.d());
                                                                                        bVar17.f4563c.setLength(0);
                                                                                        bVar17.f4561a.clear();
                                                                                        iMin = Math.min(bVar17.f4568h, bVar17.f4564d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f4583o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f4582n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i4 == 20) {
                                                    if (b3 == 32) {
                                                        l(2);
                                                    } else if (b3 != 41) {
                                                        switch (b3) {
                                                            case 37:
                                                                l(1);
                                                                this.f4586r = 2;
                                                                this.f4582n.f4568h = 2;
                                                                break;
                                                            case 38:
                                                                l(1);
                                                                this.f4586r = 3;
                                                                this.f4582n.f4568h = 3;
                                                                break;
                                                            case 39:
                                                                l(1);
                                                                this.f4586r = 4;
                                                                this.f4582n.f4568h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.f4585q;
                                                                if (i5 != 0) {
                                                                    if (b3 != 33) {
                                                                        switch (b3) {
                                                                            case 44:
                                                                                this.f4583o = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    b bVar18 = this.f4582n;
                                                                                    arrayList = bVar18.f4562b;
                                                                                    arrayList.add(bVar18.d());
                                                                                    bVar18.f4563c.setLength(0);
                                                                                    bVar18.f4561a.clear();
                                                                                    iMin = Math.min(bVar18.f4568h, bVar18.f4564d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.f4583o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f4582n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if ((b2 & 240) != 16) {
                                                if (i3 != 23) {
                                                    if (i4 == 20) {
                                                        if (b3 == 32) {
                                                            l(2);
                                                        } else if (b3 != 41) {
                                                            switch (b3) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f4586r = 2;
                                                                    this.f4582n.f4568h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f4586r = 3;
                                                                    this.f4582n.f4568h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f4586r = 4;
                                                                    this.f4582n.f4568h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.f4585q;
                                                                    if (i5 != 0) {
                                                                        if (b3 != 33) {
                                                                            switch (b3) {
                                                                                case 44:
                                                                                    this.f4583o = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        b bVar19 = this.f4582n;
                                                                                        arrayList = bVar19.f4562b;
                                                                                        arrayList.add(bVar19.d());
                                                                                        bVar19.f4563c.setLength(0);
                                                                                        bVar19.f4561a.clear();
                                                                                        iMin = Math.min(bVar19.f4568h, bVar19.f4564d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f4583o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f4582n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i4 == 20) {
                                                    if (b3 == 32) {
                                                        l(2);
                                                    } else if (b3 != 41) {
                                                        switch (b3) {
                                                            case 37:
                                                                l(1);
                                                                this.f4586r = 2;
                                                                this.f4582n.f4568h = 2;
                                                                break;
                                                            case 38:
                                                                l(1);
                                                                this.f4586r = 3;
                                                                this.f4582n.f4568h = 3;
                                                                break;
                                                            case 39:
                                                                l(1);
                                                                this.f4586r = 4;
                                                                this.f4582n.f4568h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.f4585q;
                                                                if (i5 != 0) {
                                                                    if (b3 != 33) {
                                                                        switch (b3) {
                                                                            case 44:
                                                                                this.f4583o = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    b bVar110 = this.f4582n;
                                                                                    arrayList = bVar110.f4562b;
                                                                                    arrayList.add(bVar110.d());
                                                                                    bVar110.f4563c.setLength(0);
                                                                                    bVar110.f4561a.clear();
                                                                                    iMin = Math.min(bVar110.f4568h, bVar110.f4564d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.f4583o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f4582n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if (i3 != 23) {
                                                if (i4 == 20) {
                                                    if (b3 == 32) {
                                                        l(2);
                                                    } else if (b3 != 41) {
                                                        switch (b3) {
                                                            case 37:
                                                                l(1);
                                                                this.f4586r = 2;
                                                                this.f4582n.f4568h = 2;
                                                                break;
                                                            case 38:
                                                                l(1);
                                                                this.f4586r = 3;
                                                                this.f4582n.f4568h = 3;
                                                                break;
                                                            case 39:
                                                                l(1);
                                                                this.f4586r = 4;
                                                                this.f4582n.f4568h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.f4585q;
                                                                if (i5 != 0) {
                                                                    if (b3 != 33) {
                                                                        switch (b3) {
                                                                            case 44:
                                                                                this.f4583o = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    b bVar111 = this.f4582n;
                                                                                    arrayList = bVar111.f4562b;
                                                                                    arrayList.add(bVar111.d());
                                                                                    bVar111.f4563c.setLength(0);
                                                                                    bVar111.f4561a.clear();
                                                                                    iMin = Math.min(bVar111.f4568h, bVar111.f4564d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.f4583o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f4582n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if (i4 == 20) {
                                                if (b3 == 32) {
                                                    l(2);
                                                } else if (b3 != 41) {
                                                    switch (b3) {
                                                        case 37:
                                                            l(1);
                                                            this.f4586r = 2;
                                                            this.f4582n.f4568h = 2;
                                                            break;
                                                        case 38:
                                                            l(1);
                                                            this.f4586r = 3;
                                                            this.f4582n.f4568h = 3;
                                                            break;
                                                        case 39:
                                                            l(1);
                                                            this.f4586r = 4;
                                                            this.f4582n.f4568h = 4;
                                                            break;
                                                        default:
                                                            i5 = this.f4585q;
                                                            if (i5 != 0) {
                                                                if (b3 != 33) {
                                                                    switch (b3) {
                                                                        case 44:
                                                                            this.f4583o = Collections.EMPTY_LIST;
                                                                            if (i5 != 1) {
                                                                                k();
                                                                            } else {
                                                                                k();
                                                                            }
                                                                            break;
                                                                        case 45:
                                                                            if (i5 == 1) {
                                                                                b bVar112 = this.f4582n;
                                                                                arrayList = bVar112.f4562b;
                                                                                arrayList.add(bVar112.d());
                                                                                bVar112.f4563c.setLength(0);
                                                                                bVar112.f4561a.clear();
                                                                                iMin = Math.min(bVar112.f4568h, bVar112.f4564d);
                                                                                while (arrayList.size() >= iMin) {
                                                                                    arrayList.remove(0);
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            k();
                                                                            break;
                                                                        case 47:
                                                                            this.f4583o = j();
                                                                            k();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.f4582n.b();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    l(3);
                                                }
                                            }
                                        } else {
                                            i4 = b2 & 246;
                                            if (i4 != 18) {
                                                if (i3 != 17) {
                                                    if ((b2 & 240) != 16) {
                                                        if (i3 != 23) {
                                                            if (i4 == 20) {
                                                                if (b3 == 32) {
                                                                    l(2);
                                                                } else if (b3 != 41) {
                                                                    switch (b3) {
                                                                        case 37:
                                                                            l(1);
                                                                            this.f4586r = 2;
                                                                            this.f4582n.f4568h = 2;
                                                                            break;
                                                                        case 38:
                                                                            l(1);
                                                                            this.f4586r = 3;
                                                                            this.f4582n.f4568h = 3;
                                                                            break;
                                                                        case 39:
                                                                            l(1);
                                                                            this.f4586r = 4;
                                                                            this.f4582n.f4568h = 4;
                                                                            break;
                                                                        default:
                                                                            i5 = this.f4585q;
                                                                            if (i5 != 0) {
                                                                                if (b3 != 33) {
                                                                                    switch (b3) {
                                                                                        case 44:
                                                                                            this.f4583o = Collections.EMPTY_LIST;
                                                                                            if (i5 != 1) {
                                                                                                k();
                                                                                            } else {
                                                                                                k();
                                                                                            }
                                                                                            break;
                                                                                        case 45:
                                                                                            if (i5 == 1) {
                                                                                                b bVar113 = this.f4582n;
                                                                                                arrayList = bVar113.f4562b;
                                                                                                arrayList.add(bVar113.d());
                                                                                                bVar113.f4563c.setLength(0);
                                                                                                bVar113.f4561a.clear();
                                                                                                iMin = Math.min(bVar113.f4568h, bVar113.f4564d);
                                                                                                while (arrayList.size() >= iMin) {
                                                                                                    arrayList.remove(0);
                                                                                                }
                                                                                            }
                                                                                            break;
                                                                                        case 46:
                                                                                            k();
                                                                                            break;
                                                                                        case 47:
                                                                                            this.f4583o = j();
                                                                                            k();
                                                                                            break;
                                                                                    }
                                                                                } else {
                                                                                    this.f4582n.b();
                                                                                    break;
                                                                                }
                                                                            }
                                                                            break;
                                                                    }
                                                                } else {
                                                                    l(3);
                                                                }
                                                            }
                                                        } else if (i4 == 20) {
                                                            if (b3 == 32) {
                                                                l(2);
                                                            } else if (b3 != 41) {
                                                                switch (b3) {
                                                                    case 37:
                                                                        l(1);
                                                                        this.f4586r = 2;
                                                                        this.f4582n.f4568h = 2;
                                                                        break;
                                                                    case 38:
                                                                        l(1);
                                                                        this.f4586r = 3;
                                                                        this.f4582n.f4568h = 3;
                                                                        break;
                                                                    case 39:
                                                                        l(1);
                                                                        this.f4586r = 4;
                                                                        this.f4582n.f4568h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.f4585q;
                                                                        if (i5 != 0) {
                                                                            if (b3 != 33) {
                                                                                switch (b3) {
                                                                                    case 44:
                                                                                        this.f4583o = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            b bVar114 = this.f4582n;
                                                                                            arrayList = bVar114.f4562b;
                                                                                            arrayList.add(bVar114.d());
                                                                                            bVar114.f4563c.setLength(0);
                                                                                            bVar114.f4561a.clear();
                                                                                            iMin = Math.min(bVar114.f4568h, bVar114.f4564d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f4583o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f4582n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i3 != 23) {
                                                        if (i4 == 20) {
                                                            if (b3 == 32) {
                                                                l(2);
                                                            } else if (b3 != 41) {
                                                                switch (b3) {
                                                                    case 37:
                                                                        l(1);
                                                                        this.f4586r = 2;
                                                                        this.f4582n.f4568h = 2;
                                                                        break;
                                                                    case 38:
                                                                        l(1);
                                                                        this.f4586r = 3;
                                                                        this.f4582n.f4568h = 3;
                                                                        break;
                                                                    case 39:
                                                                        l(1);
                                                                        this.f4586r = 4;
                                                                        this.f4582n.f4568h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.f4585q;
                                                                        if (i5 != 0) {
                                                                            if (b3 != 33) {
                                                                                switch (b3) {
                                                                                    case 44:
                                                                                        this.f4583o = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            b bVar115 = this.f4582n;
                                                                                            arrayList = bVar115.f4562b;
                                                                                            arrayList.add(bVar115.d());
                                                                                            bVar115.f4563c.setLength(0);
                                                                                            bVar115.f4561a.clear();
                                                                                            iMin = Math.min(bVar115.f4568h, bVar115.f4564d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f4583o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f4582n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i4 == 20) {
                                                        if (b3 == 32) {
                                                            l(2);
                                                        } else if (b3 != 41) {
                                                            switch (b3) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f4586r = 2;
                                                                    this.f4582n.f4568h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f4586r = 3;
                                                                    this.f4582n.f4568h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f4586r = 4;
                                                                    this.f4582n.f4568h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.f4585q;
                                                                    if (i5 != 0) {
                                                                        if (b3 != 33) {
                                                                            switch (b3) {
                                                                                case 44:
                                                                                    this.f4583o = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        b bVar116 = this.f4582n;
                                                                                        arrayList = bVar116.f4562b;
                                                                                        arrayList.add(bVar116.d());
                                                                                        bVar116.f4563c.setLength(0);
                                                                                        bVar116.f4561a.clear();
                                                                                        iMin = Math.min(bVar116.f4568h, bVar116.f4564d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f4583o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f4582n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if ((b2 & 240) != 16) {
                                                    if (i3 != 23) {
                                                        if (i4 == 20) {
                                                            if (b3 == 32) {
                                                                l(2);
                                                            } else if (b3 != 41) {
                                                                switch (b3) {
                                                                    case 37:
                                                                        l(1);
                                                                        this.f4586r = 2;
                                                                        this.f4582n.f4568h = 2;
                                                                        break;
                                                                    case 38:
                                                                        l(1);
                                                                        this.f4586r = 3;
                                                                        this.f4582n.f4568h = 3;
                                                                        break;
                                                                    case 39:
                                                                        l(1);
                                                                        this.f4586r = 4;
                                                                        this.f4582n.f4568h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.f4585q;
                                                                        if (i5 != 0) {
                                                                            if (b3 != 33) {
                                                                                switch (b3) {
                                                                                    case 44:
                                                                                        this.f4583o = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            b bVar117 = this.f4582n;
                                                                                            arrayList = bVar117.f4562b;
                                                                                            arrayList.add(bVar117.d());
                                                                                            bVar117.f4563c.setLength(0);
                                                                                            bVar117.f4561a.clear();
                                                                                            iMin = Math.min(bVar117.f4568h, bVar117.f4564d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f4583o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f4582n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i4 == 20) {
                                                        if (b3 == 32) {
                                                            l(2);
                                                        } else if (b3 != 41) {
                                                            switch (b3) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f4586r = 2;
                                                                    this.f4582n.f4568h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f4586r = 3;
                                                                    this.f4582n.f4568h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f4586r = 4;
                                                                    this.f4582n.f4568h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.f4585q;
                                                                    if (i5 != 0) {
                                                                        if (b3 != 33) {
                                                                            switch (b3) {
                                                                                case 44:
                                                                                    this.f4583o = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        b bVar118 = this.f4582n;
                                                                                        arrayList = bVar118.f4562b;
                                                                                        arrayList.add(bVar118.d());
                                                                                        bVar118.f4563c.setLength(0);
                                                                                        bVar118.f4561a.clear();
                                                                                        iMin = Math.min(bVar118.f4568h, bVar118.f4564d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f4583o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f4582n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i3 != 23) {
                                                    if (i4 == 20) {
                                                        if (b3 == 32) {
                                                            l(2);
                                                        } else if (b3 != 41) {
                                                            switch (b3) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f4586r = 2;
                                                                    this.f4582n.f4568h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f4586r = 3;
                                                                    this.f4582n.f4568h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f4586r = 4;
                                                                    this.f4582n.f4568h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.f4585q;
                                                                    if (i5 != 0) {
                                                                        if (b3 != 33) {
                                                                            switch (b3) {
                                                                                case 44:
                                                                                    this.f4583o = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        b bVar119 = this.f4582n;
                                                                                        arrayList = bVar119.f4562b;
                                                                                        arrayList.add(bVar119.d());
                                                                                        bVar119.f4563c.setLength(0);
                                                                                        bVar119.f4561a.clear();
                                                                                        iMin = Math.min(bVar119.f4568h, bVar119.f4564d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f4583o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f4582n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i4 == 20) {
                                                    if (b3 == 32) {
                                                        l(2);
                                                    } else if (b3 != 41) {
                                                        switch (b3) {
                                                            case 37:
                                                                l(1);
                                                                this.f4586r = 2;
                                                                this.f4582n.f4568h = 2;
                                                                break;
                                                            case 38:
                                                                l(1);
                                                                this.f4586r = 3;
                                                                this.f4582n.f4568h = 3;
                                                                break;
                                                            case 39:
                                                                l(1);
                                                                this.f4586r = 4;
                                                                this.f4582n.f4568h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.f4585q;
                                                                if (i5 != 0) {
                                                                    if (b3 != 33) {
                                                                        switch (b3) {
                                                                            case 44:
                                                                                this.f4583o = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    b bVar1110 = this.f4582n;
                                                                                    arrayList = bVar1110.f4562b;
                                                                                    arrayList.add(bVar1110.d());
                                                                                    bVar1110.f4563c.setLength(0);
                                                                                    bVar1110.f4561a.clear();
                                                                                    iMin = Math.min(bVar1110.f4568h, bVar1110.f4564d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.f4583o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f4582n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if (i3 != 17) {
                                                if ((b2 & 240) != 16) {
                                                    if (i3 != 23) {
                                                        if (i4 == 20) {
                                                            if (b3 == 32) {
                                                                l(2);
                                                            } else if (b3 != 41) {
                                                                switch (b3) {
                                                                    case 37:
                                                                        l(1);
                                                                        this.f4586r = 2;
                                                                        this.f4582n.f4568h = 2;
                                                                        break;
                                                                    case 38:
                                                                        l(1);
                                                                        this.f4586r = 3;
                                                                        this.f4582n.f4568h = 3;
                                                                        break;
                                                                    case 39:
                                                                        l(1);
                                                                        this.f4586r = 4;
                                                                        this.f4582n.f4568h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.f4585q;
                                                                        if (i5 != 0) {
                                                                            if (b3 != 33) {
                                                                                switch (b3) {
                                                                                    case 44:
                                                                                        this.f4583o = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            b bVar1111 = this.f4582n;
                                                                                            arrayList = bVar1111.f4562b;
                                                                                            arrayList.add(bVar1111.d());
                                                                                            bVar1111.f4563c.setLength(0);
                                                                                            bVar1111.f4561a.clear();
                                                                                            iMin = Math.min(bVar1111.f4568h, bVar1111.f4564d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f4583o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f4582n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i4 == 20) {
                                                        if (b3 == 32) {
                                                            l(2);
                                                        } else if (b3 != 41) {
                                                            switch (b3) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f4586r = 2;
                                                                    this.f4582n.f4568h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f4586r = 3;
                                                                    this.f4582n.f4568h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f4586r = 4;
                                                                    this.f4582n.f4568h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.f4585q;
                                                                    if (i5 != 0) {
                                                                        if (b3 != 33) {
                                                                            switch (b3) {
                                                                                case 44:
                                                                                    this.f4583o = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        b bVar1112 = this.f4582n;
                                                                                        arrayList = bVar1112.f4562b;
                                                                                        arrayList.add(bVar1112.d());
                                                                                        bVar1112.f4563c.setLength(0);
                                                                                        bVar1112.f4561a.clear();
                                                                                        iMin = Math.min(bVar1112.f4568h, bVar1112.f4564d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f4583o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f4582n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i3 != 23) {
                                                    if (i4 == 20) {
                                                        if (b3 == 32) {
                                                            l(2);
                                                        } else if (b3 != 41) {
                                                            switch (b3) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f4586r = 2;
                                                                    this.f4582n.f4568h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f4586r = 3;
                                                                    this.f4582n.f4568h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f4586r = 4;
                                                                    this.f4582n.f4568h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.f4585q;
                                                                    if (i5 != 0) {
                                                                        if (b3 != 33) {
                                                                            switch (b3) {
                                                                                case 44:
                                                                                    this.f4583o = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        b bVar1113 = this.f4582n;
                                                                                        arrayList = bVar1113.f4562b;
                                                                                        arrayList.add(bVar1113.d());
                                                                                        bVar1113.f4563c.setLength(0);
                                                                                        bVar1113.f4561a.clear();
                                                                                        iMin = Math.min(bVar1113.f4568h, bVar1113.f4564d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f4583o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f4582n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i4 == 20) {
                                                    if (b3 == 32) {
                                                        l(2);
                                                    } else if (b3 != 41) {
                                                        switch (b3) {
                                                            case 37:
                                                                l(1);
                                                                this.f4586r = 2;
                                                                this.f4582n.f4568h = 2;
                                                                break;
                                                            case 38:
                                                                l(1);
                                                                this.f4586r = 3;
                                                                this.f4582n.f4568h = 3;
                                                                break;
                                                            case 39:
                                                                l(1);
                                                                this.f4586r = 4;
                                                                this.f4582n.f4568h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.f4585q;
                                                                if (i5 != 0) {
                                                                    if (b3 != 33) {
                                                                        switch (b3) {
                                                                            case 44:
                                                                                this.f4583o = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    b bVar1114 = this.f4582n;
                                                                                    arrayList = bVar1114.f4562b;
                                                                                    arrayList.add(bVar1114.d());
                                                                                    bVar1114.f4563c.setLength(0);
                                                                                    bVar1114.f4561a.clear();
                                                                                    iMin = Math.min(bVar1114.f4568h, bVar1114.f4564d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.f4583o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f4582n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if ((b2 & 240) != 16) {
                                                if (i3 != 23) {
                                                    if (i4 == 20) {
                                                        if (b3 == 32) {
                                                            l(2);
                                                        } else if (b3 != 41) {
                                                            switch (b3) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f4586r = 2;
                                                                    this.f4582n.f4568h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f4586r = 3;
                                                                    this.f4582n.f4568h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f4586r = 4;
                                                                    this.f4582n.f4568h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.f4585q;
                                                                    if (i5 != 0) {
                                                                        if (b3 != 33) {
                                                                            switch (b3) {
                                                                                case 44:
                                                                                    this.f4583o = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        b bVar1115 = this.f4582n;
                                                                                        arrayList = bVar1115.f4562b;
                                                                                        arrayList.add(bVar1115.d());
                                                                                        bVar1115.f4563c.setLength(0);
                                                                                        bVar1115.f4561a.clear();
                                                                                        iMin = Math.min(bVar1115.f4568h, bVar1115.f4564d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f4583o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f4582n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i4 == 20) {
                                                    if (b3 == 32) {
                                                        l(2);
                                                    } else if (b3 != 41) {
                                                        switch (b3) {
                                                            case 37:
                                                                l(1);
                                                                this.f4586r = 2;
                                                                this.f4582n.f4568h = 2;
                                                                break;
                                                            case 38:
                                                                l(1);
                                                                this.f4586r = 3;
                                                                this.f4582n.f4568h = 3;
                                                                break;
                                                            case 39:
                                                                l(1);
                                                                this.f4586r = 4;
                                                                this.f4582n.f4568h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.f4585q;
                                                                if (i5 != 0) {
                                                                    if (b3 != 33) {
                                                                        switch (b3) {
                                                                            case 44:
                                                                                this.f4583o = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    b bVar1116 = this.f4582n;
                                                                                    arrayList = bVar1116.f4562b;
                                                                                    arrayList.add(bVar1116.d());
                                                                                    bVar1116.f4563c.setLength(0);
                                                                                    bVar1116.f4561a.clear();
                                                                                    iMin = Math.min(bVar1116.f4568h, bVar1116.f4564d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.f4583o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f4582n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if (i3 != 23) {
                                                if (i4 == 20) {
                                                    if (b3 == 32) {
                                                        l(2);
                                                    } else if (b3 != 41) {
                                                        switch (b3) {
                                                            case 37:
                                                                l(1);
                                                                this.f4586r = 2;
                                                                this.f4582n.f4568h = 2;
                                                                break;
                                                            case 38:
                                                                l(1);
                                                                this.f4586r = 3;
                                                                this.f4582n.f4568h = 3;
                                                                break;
                                                            case 39:
                                                                l(1);
                                                                this.f4586r = 4;
                                                                this.f4582n.f4568h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.f4585q;
                                                                if (i5 != 0) {
                                                                    if (b3 != 33) {
                                                                        switch (b3) {
                                                                            case 44:
                                                                                this.f4583o = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    b bVar1117 = this.f4582n;
                                                                                    arrayList = bVar1117.f4562b;
                                                                                    arrayList.add(bVar1117.d());
                                                                                    bVar1117.f4563c.setLength(0);
                                                                                    bVar1117.f4561a.clear();
                                                                                    iMin = Math.min(bVar1117.f4568h, bVar1117.f4564d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.f4583o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f4582n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if (i4 == 20) {
                                                if (b3 == 32) {
                                                    l(2);
                                                } else if (b3 != 41) {
                                                    switch (b3) {
                                                        case 37:
                                                            l(1);
                                                            this.f4586r = 2;
                                                            this.f4582n.f4568h = 2;
                                                            break;
                                                        case 38:
                                                            l(1);
                                                            this.f4586r = 3;
                                                            this.f4582n.f4568h = 3;
                                                            break;
                                                        case 39:
                                                            l(1);
                                                            this.f4586r = 4;
                                                            this.f4582n.f4568h = 4;
                                                            break;
                                                        default:
                                                            i5 = this.f4585q;
                                                            if (i5 != 0) {
                                                                if (b3 != 33) {
                                                                    switch (b3) {
                                                                        case 44:
                                                                            this.f4583o = Collections.EMPTY_LIST;
                                                                            if (i5 != 1) {
                                                                                k();
                                                                            } else {
                                                                                k();
                                                                            }
                                                                            break;
                                                                        case 45:
                                                                            if (i5 == 1) {
                                                                                b bVar1118 = this.f4582n;
                                                                                arrayList = bVar1118.f4562b;
                                                                                arrayList.add(bVar1118.d());
                                                                                bVar1118.f4563c.setLength(0);
                                                                                bVar1118.f4561a.clear();
                                                                                iMin = Math.min(bVar1118.f4568h, bVar1118.f4564d);
                                                                                while (arrayList.size() >= iMin) {
                                                                                    arrayList.remove(0);
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            k();
                                                                            break;
                                                                        case 47:
                                                                            this.f4583o = j();
                                                                            k();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.f4582n.b();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    l(3);
                                                }
                                            }
                                        }
                                    } else {
                                        b bVar20 = this.f4582n;
                                        iArr = f4571C;
                                        bVar20.a((char) iArr[(b2 & 127) - 32]);
                                        if ((b3 & 224) != 0) {
                                            this.f4582n.a((char) iArr[(b3 & 127) - 32]);
                                        }
                                    }
                                    z3 = true;
                                }
                            }
                        } else if (z4) {
                            k();
                            z3 = true;
                        }
                    }
                }
            }
        }
    }

    @Override // p045r0.h, p050u.c
    /* JADX INFO: renamed from: h */
    public final p042q0.c d() {
        p042q0.c cVar;
        p042q0.c cVarD = super.d();
        if (cVarD != null) {
            return cVarD;
        }
        long j2 = this.f4581l;
        if (j2 == -9223372036854775807L) {
            return null;
        }
        long j3 = this.f4593y;
        if (j3 == -9223372036854775807L || this.f4641e - j3 < j2 || (cVar = (p042q0.c) this.f4638b.pollFirst()) == null) {
            return null;
        }
        this.f4583o = Collections.EMPTY_LIST;
        this.f4593y = -9223372036854775807L;
        b bVarF = f();
        long j4 = this.f4641e;
        cVar.f4879l = j4;
        cVar.f4416n = bVarF;
        cVar.f4417o = j4;
        return cVar;
    }

    @Override // p045r0.h
    public final boolean i() {
        return this.f4583o != this.f4584p;
    }

    public final ArrayList j() {
        ArrayList arrayList = this.m;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        int iMin = 2;
        for (int i2 = 0; i2 < size; i2++) {
            p041q.b bVarC = ((b) arrayList.get(i2)).c(Integer.MIN_VALUE);
            arrayList2.add(bVarC);
            if (bVarC != null) {
                iMin = Math.min(iMin, bVarC.f4382i);
            }
        }
        ArrayList arrayList3 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            p041q.b bVarC2 = (p041q.b) arrayList2.get(i3);
            if (bVarC2 != null) {
                if (bVarC2.f4382i != iMin) {
                    bVarC2 = ((b) arrayList.get(i3)).c(iMin);
                    bVarC2.getClass();
                }
                arrayList3.add(bVarC2);
            }
        }
        return arrayList3;
    }

    public final void k() {
        b bVar = this.f4582n;
        bVar.f4567g = this.f4585q;
        bVar.f4561a.clear();
        bVar.f4562b.clear();
        bVar.f4563c.setLength(0);
        bVar.f4564d = 15;
        bVar.f4565e = 0;
        bVar.f4566f = 0;
        ArrayList arrayList = this.m;
        arrayList.clear();
        arrayList.add(this.f4582n);
    }

    public final void l(int i2) {
        int i3 = this.f4585q;
        if (i3 == i2) {
            return;
        }
        this.f4585q = i2;
        if (i2 != 3) {
            k();
            if (i3 == 3 || i2 == 1 || i2 == 0) {
                this.f4583o = Collections.EMPTY_LIST;
                return;
            }
            return;
        }
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.m;
            if (i4 >= arrayList.size()) {
                return;
            }
            ((b) arrayList.get(i4)).f4567g = i2;
            i4++;
        }
    }

    @Override // p045r0.h, p050u.c
    public final void release() {
    }
}
