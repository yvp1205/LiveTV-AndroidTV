package p047s0;

import S0.G;
import S0.I;
import S0.Z;
import T.K;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.List;
import p035n0.e;
import p041q.b;
import p042q0.a;
import p042q0.k;
import p042q0.l;
import p044r.c;
import p044r.o;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class h implements l {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final byte[] f4760q = {0, 7, 8, 15};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final byte[] f4761r = {0, 119, -120, -1};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final byte[] f4762s = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Paint f4763j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Paint f4764k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Canvas f4765l;
    public final b m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final a f4766n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final g f4767o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Bitmap f4768p;

    public h(List list) {
        o oVar = new o((byte[]) list.get(0));
        int iA = oVar.A();
        int iA2 = oVar.A();
        Paint paint = new Paint();
        this.f4763j = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f4764k = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f4765l = new Canvas();
        this.m = new b(719, 575, 0, 719, 0, 575);
        this.f4766n = new a(0, new int[]{0, -1, -16777216, -8421505}, b(), c());
        this.f4767o = new g(iA, iA2);
    }

    public static byte[] a(int i2, int i3, K k2) {
        byte[] bArr = new byte[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            bArr[i4] = (byte) k2.i(i3);
        }
        return bArr;
    }

    public static int[] b() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i2 = 1; i2 < 16; i2++) {
            if (i2 < 8) {
                iArr[i2] = e(255, (i2 & 1) != 0 ? 255 : 0, (i2 & 2) != 0 ? 255 : 0, (i2 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i2] = e(255, (i2 & 1) != 0 ? 127 : 0, (i2 & 2) != 0 ? 127 : 0, (i2 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    public static int[] c() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            if (i2 < 8) {
                iArr[i2] = e(63, (i2 & 1) != 0 ? 255 : 0, (i2 & 2) != 0 ? 255 : 0, (i2 & 4) == 0 ? 0 : 255);
            } else {
                int i3 = i2 & 136;
                if (i3 == 0) {
                    iArr[i2] = e(255, ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0), ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0), ((i2 & 4) == 0 ? 0 : 85) + ((i2 & 64) == 0 ? 0 : 170));
                } else if (i3 == 8) {
                    iArr[i2] = e(127, ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0), ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0), ((i2 & 4) == 0 ? 0 : 85) + ((i2 & 64) == 0 ? 0 : 170));
                } else if (i3 == 128) {
                    iArr[i2] = e(255, ((i2 & 1) != 0 ? 43 : 0) + 127 + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + 127 + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + 127 + ((i2 & 64) == 0 ? 0 : 85));
                } else if (i3 == 136) {
                    iArr[i2] = e(255, ((i2 & 1) != 0 ? 43 : 0) + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ((i2 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int e(int i2, int i3, int i4, int i5) {
        return (i2 << 24) | (i3 << 16) | (i4 << 8) | i5;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:119:0x0203 A[LOOP:3: B:87:0x0156->B:119:0x0203, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:133:0x01ff A[SYNTHETIC] */
    public static void g(byte[] bArr, int[] iArr, int i2, int i3, int i4, Paint paint, Canvas canvas) {
        byte[] bArr2;
        char c2;
        char c3;
        int i5;
        int i6;
        boolean z2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z3;
        int i12;
        K k2 = new K(bArr, bArr.length);
        int i13 = i3;
        int i14 = i4;
        byte[] bArrA = null;
        byte[] bArrA2 = null;
        byte[] bArrA3 = null;
        while (k2.b() != 0) {
            int i15 = 8;
            int i16 = k2.i(8);
            if (i16 != 240) {
                int i17 = 3;
                int i18 = 2;
                int i19 = 4;
                switch (i16) {
                    case 16:
                        if (i2 == 3) {
                            bArr2 = bArrA == null ? f4761r : bArrA;
                        } else if (i2 == 2) {
                            bArr2 = bArrA3 == null ? f4760q : bArrA3;
                        } else {
                            bArr2 = null;
                        }
                        boolean z4 = false;
                        while (true) {
                            int i20 = k2.i(2);
                            if (i20 != 0) {
                                i5 = i20;
                                i6 = 1;
                            } else {
                                if (k2.h()) {
                                    int i21 = k2.i(3) + 3;
                                    i5 = k2.i(2);
                                    i6 = i21;
                                } else {
                                    if (k2.h()) {
                                        i6 = 1;
                                        c2 = '\b';
                                        c3 = 4;
                                    } else {
                                        int i22 = k2.i(2);
                                        if (i22 == 0) {
                                            c2 = '\b';
                                            c3 = 4;
                                            z4 = true;
                                        } else if (i22 == 1) {
                                            c2 = '\b';
                                            c3 = 4;
                                            i6 = 2;
                                        } else if (i22 == 2) {
                                            c2 = '\b';
                                            c3 = 4;
                                            i6 = k2.i(4) + 12;
                                            i5 = k2.i(2);
                                            z4 = z4;
                                        } else if (i22 != 3) {
                                            z4 = z4;
                                            c2 = '\b';
                                            c3 = 4;
                                        } else {
                                            c2 = '\b';
                                            int i23 = k2.i(8) + 29;
                                            i5 = k2.i(2);
                                            z4 = z4;
                                            i6 = i23;
                                            c3 = 4;
                                        }
                                        i5 = 0;
                                        i6 = 0;
                                    }
                                    i5 = 0;
                                }
                                if (i6 == 0 && paint != null) {
                                    if (bArr2 != 0) {
                                        i5 = bArr2[i5];
                                    }
                                    paint.setColor(iArr[i5]);
                                    canvas.drawRect(i13, i14, i13 + i6, i14 + 1, paint);
                                }
                                i13 += i6;
                                if (z4) {
                                    k2.c();
                                } else {
                                    paint = paint;
                                    z4 = z4;
                                }
                            }
                            c2 = '\b';
                            c3 = 4;
                            if (i6 == 0) {
                            }
                            i13 += i6;
                            if (z4) {
                                k2.c();
                            } else {
                                paint = paint;
                                z4 = z4;
                            }
                            break;
                        }
                        break;
                    case 17:
                        byte[] bArr3 = i2 == 3 ? bArrA2 == null ? f4762s : bArrA2 : null;
                        boolean z5 = false;
                        while (true) {
                            int i24 = k2.i(i19);
                            if (i24 != 0) {
                                z2 = z5;
                                i9 = i24;
                                i7 = 1;
                            } else if (k2.h()) {
                                if (k2.h()) {
                                    int i25 = k2.i(i18);
                                    if (i25 == 0) {
                                        z2 = z5;
                                        i7 = 1;
                                    } else if (i25 != 1) {
                                        if (i25 == i18) {
                                            i7 = k2.i(i19) + 9;
                                            i8 = k2.i(i19);
                                        } else if (i25 != i17) {
                                            z2 = z5;
                                            i7 = 0;
                                        } else {
                                            i7 = k2.i(i15) + 25;
                                            i8 = k2.i(i19);
                                        }
                                        i9 = i8;
                                    } else {
                                        z2 = z5;
                                        i7 = i18;
                                    }
                                    i9 = 0;
                                } else {
                                    i7 = k2.i(i18) + 4;
                                    i9 = k2.i(i19);
                                }
                                z2 = z5;
                            } else {
                                int i26 = k2.i(i17);
                                if (i26 != 0) {
                                    i7 = i26 + 2;
                                    z2 = z5;
                                } else {
                                    z2 = true;
                                    i7 = 0;
                                }
                                i9 = 0;
                            }
                            if (i7 == 0 || paint == 0) {
                                i10 = i17;
                                i11 = i18;
                            } else {
                                if (bArr3 != 0) {
                                    i9 = bArr3[i9];
                                }
                                paint.setColor(iArr[i9]);
                                i10 = i17;
                                i11 = 2;
                                canvas.drawRect(i13, i14, i13 + i7, i14 + 1, paint);
                            }
                            i13 += i7;
                            if (z2) {
                                k2.c();
                            } else {
                                z5 = z2;
                                i17 = i10;
                                i18 = i11;
                                i19 = 4;
                                i15 = 8;
                            }
                            break;
                        }
                        break;
                    case 18:
                        boolean z6 = false;
                        while (true) {
                            int i27 = k2.i(8);
                            if (i27 != 0) {
                                z3 = z6;
                                i12 = 1;
                            } else if (k2.h()) {
                                z3 = z6;
                                i12 = k2.i(7);
                                i27 = k2.i(8);
                            } else {
                                int i28 = k2.i(7);
                                if (i28 != 0) {
                                    z3 = z6;
                                    i12 = i28;
                                    i27 = 0;
                                } else {
                                    z3 = true;
                                    i27 = 0;
                                    i12 = 0;
                                }
                            }
                            if (i12 != 0 && paint != 0) {
                                paint.setColor(iArr[i27]);
                                canvas.drawRect(i13, i14, i13 + i12, i14 + 1, paint);
                            }
                            i13 += i12;
                            if (!z3) {
                                z6 = z3;
                            }
                            break;
                        }
                        break;
                    default:
                        switch (i16) {
                            case 32:
                                bArrA3 = a(4, 4, k2);
                                break;
                            case 33:
                                bArrA = a(4, 8, k2);
                                break;
                            case 34:
                                bArrA2 = a(16, 8, k2);
                                break;
                        }
                        break;
                }
            } else {
                i14 += 2;
                i13 = i3;
            }
        }
    }

    public static a i(K k2, int i2) {
        int[] iArr;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = 8;
        int i9 = k2.i(8);
        k2.t(8);
        int i10 = 2;
        int i11 = i2 - 2;
        int i12 = 0;
        int[] iArr2 = {0, -1, -16777216, -8421505};
        int[] iArrB = b();
        int[] iArrC = c();
        while (i11 > 0) {
            int i13 = k2.i(i8);
            int i14 = k2.i(i8);
            if ((i14 & 128) != 0) {
                iArr = iArr2;
            } else {
                iArr = (i14 & 64) != 0 ? iArrB : iArrC;
            }
            if ((i14 & 1) != 0) {
                i6 = k2.i(i8);
                i7 = k2.i(i8);
                i3 = k2.i(i8);
                i5 = k2.i(i8);
                i4 = i11 - 6;
            } else {
                int i15 = k2.i(6) << i10;
                int i16 = k2.i(4) << 4;
                i3 = k2.i(4) << 4;
                i4 = i11 - 4;
                i5 = k2.i(i10) << 6;
                i6 = i15;
                i7 = i16;
            }
            if (i6 == 0) {
                i7 = i12;
                i3 = i7;
                i5 = 255;
            }
            double d2 = i6;
            double d3 = i7 - 128;
            double d4 = i3 - 128;
            iArr[i13] = e((byte) (255 - (i5 & 255)), w.i((int) ((1.402d * d3) + d2), 0, 255), w.i((int) ((d2 - (0.34414d * d4)) - (d3 * 0.71414d)), 0, 255), w.i((int) ((d4 * 1.772d) + d2), 0, 255));
            i11 = i4;
            i12 = 0;
            i9 = i9;
            iArrC = iArrC;
            i8 = 8;
            i10 = 2;
        }
        return new a(i9, iArr2, iArrB, iArrC);
    }

    public static c j(K k2) {
        byte[] bArr;
        int i2 = k2.i(16);
        k2.t(4);
        int i3 = k2.i(2);
        boolean zH = k2.h();
        k2.t(1);
        byte[] bArr2 = w.f4548f;
        if (i3 != 1) {
            if (i3 == 0) {
                int i4 = k2.i(16);
                int i5 = k2.i(16);
                if (i4 > 0) {
                    bArr2 = new byte[i4];
                    k2.l(bArr2, i4);
                }
                if (i5 > 0) {
                    bArr = new byte[i5];
                    k2.l(bArr, i5);
                }
            }
            return new c(i2, zH, bArr2, bArr);
        }
        k2.t(k2.i(8) * 16);
        bArr = bArr2;
        return new c(i2, zH, bArr2, bArr);
    }

    @Override // p042q0.l
    public final void f(byte[] bArr, int i2, int i3, k kVar, c cVar) {
        g gVar;
        boolean z2;
        a aVar;
        char c2;
        char c3;
        char c4;
        int i4;
        int i5;
        e eVar;
        int i6;
        int i7;
        e eVar2;
        int i8;
        int i9;
        int i10;
        int i11;
        K k2 = new K(bArr, i2 + i3);
        k2.q(i2);
        while (true) {
            int iB = k2.b();
            gVar = this.f4767o;
            z2 = true;
            if (iB >= 48 && k2.i(8) == 15) {
                int i12 = k2.i(8);
                int i13 = k2.i(16);
                int i14 = k2.i(16);
                int iF = k2.f() + i14;
                if (i14 * 8 > k2.b()) {
                    p044r.k.w("DvbParser", "Data field length exceeds limit");
                    k2.t(k2.b());
                } else {
                    switch (i12) {
                        case 16:
                            if (i13 == gVar.f4751a) {
                                e eVar3 = gVar.f4759i;
                                k2.i(8);
                                int i15 = k2.i(4);
                                int i16 = k2.i(2);
                                k2.t(2);
                                int i17 = i14 - 2;
                                SparseArray sparseArray = new SparseArray();
                                while (i17 > 0) {
                                    int i18 = k2.i(8);
                                    k2.t(8);
                                    i17 -= 6;
                                    sparseArray.put(i18, new d(k2.i(16), k2.i(16)));
                                }
                                e eVar4 = new e(i15, i16, sparseArray);
                                if (i16 != 0) {
                                    gVar.f4759i = eVar4;
                                    gVar.f4753c.clear();
                                    gVar.f4754d.clear();
                                    gVar.f4755e.clear();
                                } else if (eVar3 != null && eVar3.f3792a != i15) {
                                    gVar.f4759i = eVar4;
                                }
                            }
                            break;
                        case 17:
                            e eVar5 = gVar.f4759i;
                            SparseArray sparseArray2 = gVar.f4753c;
                            if (i13 == gVar.f4751a && eVar5 != null) {
                                int i19 = k2.i(8);
                                k2.t(4);
                                boolean zH = k2.h();
                                k2.t(3);
                                int i20 = k2.i(16);
                                int i21 = k2.i(16);
                                k2.i(3);
                                int i22 = k2.i(3);
                                k2.t(2);
                                int i23 = k2.i(8);
                                int i24 = k2.i(8);
                                int i25 = k2.i(4);
                                int i26 = k2.i(2);
                                k2.t(2);
                                int i27 = i14 - 10;
                                SparseArray sparseArray3 = new SparseArray();
                                while (i27 > 0) {
                                    int i28 = k2.i(16);
                                    int i29 = k2.i(2);
                                    k2.i(2);
                                    int i30 = k2.i(12);
                                    k2.t(4);
                                    int i31 = k2.i(12);
                                    int i32 = i27 - 6;
                                    if (i29 == 1 || i29 == 2) {
                                        k2.i(8);
                                        k2.i(8);
                                        i27 -= 8;
                                    } else {
                                        i27 = i32;
                                    }
                                    sparseArray3.put(i28, new f(i30, i31));
                                }
                                e eVar6 = new e(i19, zH, i20, i21, i22, i23, i24, i25, i26, sparseArray3);
                                if (eVar5.f3793b == 0 && (eVar2 = (e) sparseArray2.get(i19)) != null) {
                                    SparseArray sparseArray4 = eVar2.f4748j;
                                    for (int i33 = 0; i33 < sparseArray4.size(); i33++) {
                                        eVar6.f4748j.put(sparseArray4.keyAt(i33), (f) sparseArray4.valueAt(i33));
                                    }
                                }
                                sparseArray2.put(eVar6.f4739a, eVar6);
                            }
                            break;
                        case 18:
                            if (i13 == gVar.f4751a) {
                                a aVarI = i(k2, i14);
                                gVar.f4754d.put(aVarI.f4723a, aVarI);
                            } else if (i13 == gVar.f4752b) {
                                a aVarI2 = i(k2, i14);
                                gVar.f4756f.put(aVarI2.f4723a, aVarI2);
                            }
                            break;
                        case 19:
                            if (i13 == gVar.f4751a) {
                                c cVarJ = j(k2);
                                gVar.f4755e.put(cVarJ.f4733a, cVarJ);
                            } else if (i13 == gVar.f4752b) {
                                c cVarJ2 = j(k2);
                                gVar.f4757g.put(cVarJ2.f4733a, cVarJ2);
                            }
                            break;
                        case 20:
                            if (i13 == gVar.f4751a) {
                                k2.t(4);
                                boolean zH2 = k2.h();
                                k2.t(3);
                                int i34 = k2.i(16);
                                int i35 = k2.i(16);
                                if (zH2) {
                                    int i36 = k2.i(16);
                                    i8 = k2.i(16);
                                    i11 = k2.i(16);
                                    i9 = k2.i(16);
                                    i10 = i36;
                                } else {
                                    i8 = i34;
                                    i9 = i35;
                                    i10 = 0;
                                    i11 = 0;
                                }
                                gVar.f4758h = new b(i34, i35, i10, i8, i11, i9);
                            }
                            break;
                    }
                    k2.u(iF - k2.f());
                }
            }
        }
        e eVar7 = gVar.f4759i;
        if (eVar7 == null) {
            G g2 = I.f2152k;
            aVar = new a(Z.f2178n, -9223372036854775807L, -9223372036854775807L);
        } else {
            b bVar = gVar.f4758h;
            if (bVar == null) {
                bVar = this.m;
            }
            Bitmap bitmap = this.f4768p;
            Canvas canvas = this.f4765l;
            if (bitmap == null || bVar.f4727a + 1 != bitmap.getWidth() || bVar.f4728b + 1 != this.f4768p.getHeight()) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bVar.f4727a + 1, bVar.f4728b + 1, Bitmap.Config.ARGB_8888);
                this.f4768p = bitmapCreateBitmap;
                canvas.setBitmap(bitmapCreateBitmap);
            }
            ArrayList arrayList = new ArrayList();
            SparseArray sparseArray5 = (SparseArray) eVar7.f3794c;
            int i37 = 0;
            while (i37 < sparseArray5.size()) {
                canvas.save();
                d dVar = (d) sparseArray5.valueAt(i37);
                e eVar8 = (e) gVar.f4753c.get(sparseArray5.keyAt(i37));
                int i38 = dVar.f4737a + bVar.f4729c;
                int i39 = dVar.f4738b + bVar.f4731e;
                int i40 = eVar8.f4741c;
                int i41 = eVar8.f4744f;
                int i42 = eVar8.f4742d;
                boolean z3 = z2;
                int i43 = i38 + i40;
                int i44 = i39 + i42;
                SparseArray sparseArray6 = sparseArray5;
                canvas.clipRect(i38, i39, Math.min(i43, bVar.f4730d), Math.min(i44, bVar.f4732f));
                a aVar2 = (a) gVar.f4754d.get(i41);
                if (aVar2 == null && (aVar2 = (a) gVar.f4756f.get(i41)) == null) {
                    aVar2 = this.f4766n;
                }
                SparseArray sparseArray7 = eVar8.f4748j;
                int i45 = i37;
                int i46 = 0;
                while (i46 < sparseArray7.size()) {
                    int iKeyAt = sparseArray7.keyAt(i46);
                    SparseArray sparseArray8 = sparseArray7;
                    f fVar = (f) sparseArray7.valueAt(i46);
                    int i47 = i39;
                    c cVar2 = (c) gVar.f4755e.get(iKeyAt);
                    if (cVar2 == null) {
                        cVar2 = (c) gVar.f4757g.get(iKeyAt);
                    }
                    c cVar3 = cVar2;
                    if (cVar3 != null) {
                        Paint paint = cVar3.f4734b ? null : this.f4763j;
                        int i48 = i38;
                        int i49 = eVar8.f4743e;
                        int i50 = i48 + fVar.f4749a;
                        int i51 = i47 + fVar.f4750b;
                        int i52 = i42;
                        Paint paint2 = paint;
                        i6 = i48;
                        i5 = i47;
                        e eVar9 = eVar8;
                        int[] iArr = i49 == 3 ? aVar2.f4726d : i49 == 2 ? aVar2.f4725c : aVar2.f4724b;
                        eVar = eVar9;
                        i7 = i52;
                        g(cVar3.f4735c, iArr, i49, i50, i51, paint2, canvas);
                        g(cVar3.f4736d, iArr, i49, i50, i51 + 1, paint2, canvas);
                    } else {
                        i5 = i47;
                        eVar = eVar8;
                        i6 = i38;
                        i7 = i42;
                    }
                    i46++;
                    i40 = i40;
                    i39 = i5;
                    eVar8 = eVar;
                    i38 = i6;
                    arrayList = arrayList;
                    sparseArray7 = sparseArray8;
                    bVar = bVar;
                    gVar = gVar;
                    i42 = i7;
                }
                b bVar2 = bVar;
                ArrayList arrayList2 = arrayList;
                g gVar2 = gVar;
                int i53 = i39;
                e eVar10 = eVar8;
                int i54 = i38;
                int i55 = i40;
                int i56 = i42;
                if (eVar10.f4740b) {
                    int i57 = eVar10.f4743e;
                    if (i57 == 3) {
                        i4 = aVar2.f4726d[eVar10.f4745g];
                        c4 = 2;
                    } else {
                        c4 = 2;
                        i4 = i57 == 2 ? aVar2.f4725c[eVar10.f4746h] : aVar2.f4724b[eVar10.f4747i];
                    }
                    Paint paint3 = this.f4764k;
                    paint3.setColor(i4);
                    c2 = c4;
                    c3 = 3;
                    canvas.drawRect(i54, i53, i43, i44, paint3);
                } else {
                    c2 = 2;
                    c3 = 3;
                }
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.f4768p, i54, i53, i55, i56);
                float f2 = bVar2.f4727a;
                float f3 = bVar2.f4728b;
                arrayList2.add(new b(null, null, null, bitmapCreateBitmap2, i53 / f3, 0, 0, i54 / f2, 0, Integer.MIN_VALUE, -3.4028235E38f, i55 / f2, i56 / f3, false, -16777216, Integer.MIN_VALUE, 0.0f));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                i37 = i45 + 1;
                z2 = z3;
                bVar = bVar2;
                arrayList = arrayList2;
                gVar = gVar2;
                sparseArray5 = sparseArray6;
            }
            aVar = new a(arrayList, -9223372036854775807L, -9223372036854775807L);
        }
        cVar.accept(aVar);
    }

    @Override // p042q0.l
    public final int h() {
        return 2;
    }

    @Override // p042q0.l
    public final void reset() {
        g gVar = this.f4767o;
        gVar.f4753c.clear();
        gVar.f4754d.clear();
        gVar.f4755e.clear();
        gVar.f4756f.clear();
        gVar.f4757g.clear();
        gVar.f4758h = null;
        gVar.f4759i = null;
    }
}
