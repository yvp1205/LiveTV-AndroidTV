package T;

import java.util.ArrayList;

/* JADX INFO: renamed from: T.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0102e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2337e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2338f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2339g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2340h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2341i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f2342j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f2343k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f2344l;

    public C0102e(ArrayList arrayList, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, float f2, String str) {
        this.f2333a = arrayList;
        this.f2334b = i2;
        this.f2335c = i3;
        this.f2336d = i4;
        this.f2337e = i5;
        this.f2338f = i6;
        this.f2339g = i7;
        this.f2340h = i8;
        this.f2341i = i9;
        this.f2342j = i10;
        this.f2343k = f2;
        this.f2344l = str;
    }

    public static C0102e a(p044r.o oVar) throws p037o.D {
        String strA;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        float f2;
        int i8;
        int i9;
        try {
            oVar.H(4);
            int iU = (oVar.u() & 3) + 1;
            if (iU == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iU2 = oVar.u() & 31;
            for (int i10 = 0; i10 < iU2; i10++) {
                int iA = oVar.A();
                int i11 = oVar.f4529b;
                oVar.H(iA);
                byte[] bArr = oVar.f4528a;
                byte[] bArr2 = new byte[iA + 4];
                System.arraycopy(p044r.a.f4489a, 0, bArr2, 0, 4);
                System.arraycopy(bArr, i11, bArr2, 4, iA);
                arrayList.add(bArr2);
            }
            int iU3 = oVar.u();
            for (int i12 = 0; i12 < iU3; i12++) {
                int iA2 = oVar.A();
                int i13 = oVar.f4529b;
                oVar.H(iA2);
                byte[] bArr3 = oVar.f4528a;
                byte[] bArr4 = new byte[iA2 + 4];
                System.arraycopy(p044r.a.f4489a, 0, bArr4, 0, 4);
                System.arraycopy(bArr3, i13, bArr4, 4, iA2);
                arrayList.add(bArr4);
            }
            if (iU2 > 0) {
                p046s.n nVarI = p046s.o.i((byte[]) arrayList.get(0), iU, ((byte[]) arrayList.get(0)).length);
                int i14 = nVarI.f4697e;
                int i15 = nVarI.f4698f;
                int i16 = nVarI.f4700h + 8;
                int i17 = nVarI.f4701i + 8;
                int i18 = nVarI.f4707p;
                int i19 = nVarI.f4708q;
                int i20 = nVarI.f4709r;
                int i21 = nVarI.f4710s;
                float f3 = nVarI.f4699g;
                strA = p044r.a.a(nVarI.f4693a, nVarI.f4694b, nVarI.f4695c);
                i5 = i19;
                i6 = i20;
                i7 = i21;
                f2 = f3;
                i3 = i15;
                i4 = i16;
                i8 = i17;
                i9 = i18;
                i2 = i14;
            } else {
                strA = null;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                i6 = -1;
                i7 = 16;
                f2 = 1.0f;
                i8 = -1;
                i9 = -1;
            }
            return new C0102e(arrayList, iU, i2, i3, i4, i8, i9, i5, i6, i7, f2, strA);
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw p037o.D.a(e2, "Error parsing AVC config");
        }
    }
}
