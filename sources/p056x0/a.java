package p056x0;

import S0.G;
import S0.I;
import S0.Z;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import p041q.b;
import p042q0.k;
import p042q0.l;
import p044r.c;
import p044r.o;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class a implements l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final o f5650j = new o();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f5651k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f5652l;
    public final int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f5653n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f5654o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f5655p;

    public a(List list) {
        if (list.size() != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.f5652l = 0;
            this.m = -1;
            this.f5653n = "sans-serif";
            this.f5651k = false;
            this.f5654o = 0.85f;
            this.f5655p = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.f5652l = bArr[24];
        this.m = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f5653n = "Serif".equals(new String(bArr, 43, bArr.length - 43, StandardCharsets.UTF_8)) ? "serif" : "sans-serif";
        int i2 = bArr[25] * 20;
        this.f5655p = i2;
        boolean z2 = (bArr[0] & 32) != 0;
        this.f5651k = z2;
        if (z2) {
            this.f5654o = w.h(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i2, 0.0f, 0.95f);
        } else {
            this.f5654o = 0.85f;
        }
    }

    public static void a(SpannableStringBuilder spannableStringBuilder, int i2, int i3, int i4, int i5, int i6) {
        if (i2 != i3) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i2 >>> 8) | ((i2 & 255) << 24)), i4, i5, i6 | 33);
        }
    }

    public static void b(SpannableStringBuilder spannableStringBuilder, int i2, int i3, int i4, int i5, int i6) {
        if (i2 != i3) {
            int i7 = i6 | 33;
            boolean z2 = (i2 & 1) != 0;
            boolean z3 = (i2 & 2) != 0;
            if (z2) {
                if (z3) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i4, i5, i7);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i4, i5, i7);
                }
            } else if (z3) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i4, i5, i7);
            }
            boolean z4 = (i2 & 4) != 0;
            if (z4) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i4, i5, i7);
            }
            if (z4 || z2 || z3) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i4, i5, i7);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p042q0.l
    public final void f(byte[] bArr, int i2, int i3, k kVar, c cVar) {
        String strS;
        int i4;
        o oVar = this.f5650j;
        oVar.E(bArr, i2 + i3);
        oVar.G(i2);
        int i5 = 1;
        int i6 = 0;
        int i7 = 2;
        p044r.k.c(oVar.a() >= 2);
        int iA = oVar.A();
        if (iA == 0) {
            strS = "";
        } else {
            int i8 = oVar.f4529b;
            Charset charsetC = oVar.C();
            int i9 = iA - (oVar.f4529b - i8);
            if (charsetC == null) {
                charsetC = StandardCharsets.UTF_8;
            }
            strS = oVar.s(i9, charsetC);
        }
        if (strS.isEmpty()) {
            G g2 = I.f2152k;
            cVar.accept(new p042q0.a(Z.f2178n, -9223372036854775807L, -9223372036854775807L));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strS);
        b(spannableStringBuilder, this.f5652l, 0, 0, spannableStringBuilder.length(), 16711680);
        a(spannableStringBuilder, this.m, -1, 0, spannableStringBuilder.length(), 16711680);
        int length = spannableStringBuilder.length();
        String str = this.f5653n;
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length, 16711713);
        }
        float fH = this.f5654o;
        while (oVar.a() >= 8) {
            int i10 = oVar.f4529b;
            int iH = oVar.h();
            int iH2 = oVar.h();
            if (iH2 == 1937013100) {
                p044r.k.c(oVar.a() >= i7 ? i5 : i6);
                int iA2 = oVar.A();
                int i11 = i6;
                while (i11 < iA2) {
                    p044r.k.c(oVar.a() >= 12 ? i5 : i6);
                    int iA3 = oVar.A();
                    int iA4 = oVar.A();
                    oVar.H(i7);
                    int i12 = i11;
                    int iU = oVar.u();
                    oVar.H(i5);
                    int iH3 = oVar.h();
                    if (iA4 > spannableStringBuilder.length()) {
                        p044r.k.w("Tx3gParser", "Truncating styl end (" + iA4 + ") to cueText.length() (" + spannableStringBuilder.length() + ").");
                        iA4 = spannableStringBuilder.length();
                    }
                    if (iA3 >= iA4) {
                        p044r.k.w("Tx3gParser", "Ignoring styl with start (" + iA3 + ") >= end (" + iA4 + ").");
                    } else {
                        int i13 = iA4;
                        b(spannableStringBuilder, iU, this.f5652l, iA3, i13, 0);
                        a(spannableStringBuilder, iH3, this.m, iA3, i13, 0);
                    }
                    i11 = i12 + 1;
                    i5 = 1;
                    i6 = 0;
                    i7 = 2;
                }
                i4 = i7;
            } else if (iH2 == 1952608120 && this.f5651k) {
                i4 = 2;
                p044r.k.c(oVar.a() >= 2);
                fH = w.h(oVar.A() / this.f5655p, 0.0f, 0.95f);
            } else {
                i4 = 2;
            }
            oVar.G(i10 + iH);
            i7 = i4;
            i5 = 1;
            i6 = 0;
        }
        cVar.accept(new p042q0.a(I.n(new b(spannableStringBuilder, null, null, null, fH, 0, 0, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f)), -9223372036854775807L, -9223372036854775807L));
    }

    @Override // p042q0.l
    public final int h() {
        return 2;
    }
}
