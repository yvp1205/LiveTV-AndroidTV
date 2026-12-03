package p008d0;

import T.K;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import p000a.a;
import p037o.B;
import p044r.o;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f2854o;

    public static p011e0.a Y(o oVar) {
        String strP = oVar.p();
        strP.getClass();
        String strP2 = oVar.p();
        strP2.getClass();
        return new p011e0.a(strP, strP2, oVar.o(), oVar.o(), Arrays.copyOfRange(oVar.f4528a, oVar.f4529b, oVar.f4530c));
    }

    @Override // p000a.a
    public final B p(p006c0.a aVar, ByteBuffer byteBuffer) {
        switch (this.f2854o) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                K k2 = new K(byteBuffer.array(), byteBuffer.limit());
                int i2 = 12;
                k2.t(12);
                int iF = (k2.f() + k2.i(12)) - 4;
                k2.t(44);
                k2.u(k2.i(12));
                k2.t(16);
                ArrayList arrayList = new ArrayList();
                while (k2.f() < iF) {
                    k2.t(48);
                    int i3 = k2.i(8);
                    k2.t(4);
                    int iF2 = k2.f() + k2.i(i2);
                    String str = null;
                    String str2 = null;
                    while (k2.f() < iF2) {
                        int i4 = k2.i(8);
                        int i5 = k2.i(8);
                        int iF3 = k2.f() + i5;
                        if (i4 == 2) {
                            int i6 = k2.i(16);
                            k2.t(8);
                            if (i6 == 3) {
                                while (k2.f() < iF3) {
                                    int i7 = k2.i(8);
                                    Charset charset = StandardCharsets.US_ASCII;
                                    byte[] bArr = new byte[i7];
                                    k2.l(bArr, i7);
                                    String str3 = new String(bArr, charset);
                                    int i8 = k2.i(8);
                                    for (int i9 = 0; i9 < i8; i9++) {
                                        k2.u(k2.i(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (i4 == 21) {
                            Charset charset2 = StandardCharsets.US_ASCII;
                            byte[] bArr2 = new byte[i5];
                            k2.l(bArr2, i5);
                            str2 = new String(bArr2, charset2);
                        }
                        k2.q(iF3 * 8);
                    }
                    k2.q(iF2 * 8);
                    if (str != null && str2 != null) {
                        arrayList.add(new a(str.concat(str2), i3));
                    }
                    i2 = 12;
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new B(arrayList);
            default:
                return new B(Y(new o(byteBuffer.array(), byteBuffer.limit())));
        }
    }
}
