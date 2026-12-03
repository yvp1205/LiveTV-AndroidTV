package T;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class y implements p042q0.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p044r.o f2415j;

    public y(int i2) {
        switch (i2) {
            case 1:
                this.f2415j = new p044r.o();
                break;
            default:
                this.f2415j = new p044r.o(10);
                break;
        }
    }

    @Override // p042q0.l
    public void f(byte[] bArr, int i2, int i3, p042q0.k kVar, p044r.c cVar) {
        p041q.b bVarA;
        p044r.o oVar = this.f2415j;
        oVar.E(bArr, i2 + i3);
        oVar.G(i2);
        ArrayList arrayList = new ArrayList();
        while (oVar.a() > 0) {
            p044r.k.b("Incomplete Mp4Webvtt Top Level box header found.", oVar.a() >= 8);
            int iH = oVar.h();
            if (oVar.h() == 1987343459) {
                int i4 = iH - 8;
                CharSequence charSequenceF = null;
                p041q.a aVarA = null;
                while (i4 > 0) {
                    p044r.k.b("Incomplete vtt cue box header found.", i4 >= 8);
                    int iH2 = oVar.h();
                    int iH3 = oVar.h();
                    int i5 = iH2 - 8;
                    byte[] bArr2 = oVar.f4528a;
                    int i6 = oVar.f4529b;
                    int i7 = p044r.w.f4543a;
                    String str = new String(bArr2, i6, i5, StandardCharsets.UTF_8);
                    oVar.H(i5);
                    i4 = (i4 - 8) - i5;
                    if (iH3 == 1937011815) {
                        p058y0.g gVar = new p058y0.g();
                        p058y0.h.e(str, gVar);
                        aVarA = gVar.a();
                    } else if (iH3 == 1885436268) {
                        charSequenceF = p058y0.h.f(null, str.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequenceF == null) {
                    charSequenceF = "";
                }
                if (aVarA != null) {
                    aVarA.f4339a = charSequenceF;
                    bVarA = aVarA.a();
                } else {
                    Pattern pattern = p058y0.h.f5825a;
                    p058y0.g gVar2 = new p058y0.g();
                    gVar2.f5816c = charSequenceF;
                    bVarA = gVar2.a().a();
                }
                arrayList.add(bVarA);
            } else {
                oVar.H(iH - 8);
            }
        }
        cVar.accept(new p042q0.a(arrayList, -9223372036854775807L, -9223372036854775807L));
    }

    @Override // p042q0.l
    public int h() {
        return 2;
    }
}
