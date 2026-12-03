package T;

import L.T;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f2403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2407e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2408f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2409g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2410h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f2411i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f2412j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f2413k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final T f2414l;

    public x(List list, int i2, int i3, int i4, int i5, int i6, int i7, int i8, float f2, int i9, String str, T t2) {
        this.f2403a = list;
        this.f2404b = i2;
        this.f2405c = i3;
        this.f2406d = i4;
        this.f2407e = i5;
        this.f2408f = i6;
        this.f2409g = i7;
        this.f2410h = i8;
        this.f2411i = f2;
        this.f2412j = i9;
        this.f2413k = str;
        this.f2414l = t2;
    }

    public static x a(p044r.o oVar, boolean z2, T t2) throws p037o.D {
        boolean z3;
        Q1.i iVarF;
        int i2 = 4;
        try {
            if (z2) {
                oVar.H(4);
            } else {
                oVar.H(21);
            }
            int iU = oVar.u() & 3;
            int iU2 = oVar.u();
            int i3 = oVar.f4529b;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (true) {
                z3 = true;
                if (i5 >= iU2) {
                    break;
                }
                oVar.H(1);
                int iA = oVar.A();
                for (int i7 = 0; i7 < iA; i7++) {
                    int iA2 = oVar.A();
                    i6 += iA2 + 4;
                    oVar.H(iA2);
                }
                i5++;
            }
            oVar.G(i3);
            byte[] bArr = new byte[i6];
            T t3 = t2;
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            float f2 = 1.0f;
            String strB = null;
            int i15 = 0;
            int i16 = 0;
            while (i15 < iU2) {
                int iU3 = oVar.u() & 63;
                int iA3 = oVar.A();
                int i17 = i4;
                T tH = t3;
                while (i17 < iA3) {
                    boolean z4 = z3;
                    int iA4 = oVar.A();
                    int i18 = iU;
                    System.arraycopy(p046s.o.f4711a, i4, bArr, i16, i2);
                    int i19 = i16 + 4;
                    System.arraycopy(oVar.f4528a, oVar.f4529b, bArr, i19, iA4);
                    if (iU3 == 32 && i17 == 0) {
                        tH = p046s.o.h(bArr, i19, i19 + iA4);
                    } else {
                        if (iU3 == 33 && i17 == 0) {
                            p046s.k kVarG = p046s.o.g(bArr, i19, i19 + iA4, tH);
                            i8 = kVarG.f4679b + 8;
                            i9 = kVarG.f4680c + 8;
                            int i20 = kVarG.f4685h;
                            int i21 = kVarG.f4686i;
                            i10 = i20;
                            int i22 = kVarG.f4687j;
                            float f3 = kVarG.f4683f;
                            int i23 = kVarG.f4684g;
                            p046s.h hVar = kVarG.f4678a;
                            if (hVar != null) {
                                strB = p044r.a.b(hVar.f4665a, hVar.f4666b, hVar.f4667c, hVar.f4668d, hVar.f4669e, hVar.f4670f);
                            }
                            i14 = i23;
                            f2 = f3;
                            i12 = i22;
                            i11 = i21;
                        } else if (iU3 == 39 && i17 == 0 && (iVarF = p046s.o.f(bArr, i19, i19 + iA4)) != null && tH != null) {
                            i4 = 0;
                            i13 = iVarF.f1949a == ((p046s.g) ((S0.I) tH.f1237j).get(0)).f4664b ? 4 : 5;
                        }
                        i4 = 0;
                    }
                    i16 = i19 + iA4;
                    oVar.H(iA4);
                    i17++;
                    z3 = z4;
                    iU = i18;
                    i2 = 4;
                }
                i15++;
                t3 = tH;
                i2 = 4;
            }
            return new x(i6 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), iU + 1, i8, i9, i10, i11, i12, i13, f2, i14, strB, t3);
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw p037o.D.a(e2, "Error parsing".concat(z2 ? "L-HEVC config" : "HEVC config"));
        }
    }
}
