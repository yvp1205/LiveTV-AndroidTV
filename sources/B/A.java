package B;

import T.C0109l;
import T.I;
import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p037o.C;
import p037o.C0135m;
import p037o.D;

/* JADX INFO: loaded from: classes.dex */
public final class A implements T.o {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Pattern f52i = Pattern.compile("LOCAL:([^,]+)");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Pattern f53j = Pattern.compile("MPEGTS:(-?\\d+)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f54a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p044r.t f55b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p042q0.j f57d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f58e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public T.q f59f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f61h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p044r.o f56c = new p044r.o();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f60g = new byte[1024];

    public A(String str, p044r.t tVar, p042q0.j jVar, boolean z2) {
        this.f54a = str;
        this.f55b = tVar;
        this.f57d = jVar;
        this.f58e = z2;
    }

    @Override // T.o
    public final void a(long j2, long j3) {
        throw new IllegalStateException();
    }

    public final I b(long j2) {
        I iE = this.f59f.E(0, 3);
        C0135m c0135m = new C0135m();
        c0135m.m = C.m("text/vtt");
        c0135m.f4092d = this.f54a;
        c0135m.f4105r = j2;
        z.p(c0135m, iE);
        this.f59f.k();
        return iE;
    }

    @Override // T.o
    public final void c(T.q qVar) {
        if (this.f58e) {
            qVar = new C.p(qVar, this.f57d);
        }
        this.f59f = qVar;
        qVar.s(new T.t(-9223372036854775807L));
    }

    @Override // T.o
    public final boolean g(T.p pVar) {
        C0109l c0109l = (C0109l) pVar;
        c0109l.x(this.f60g, 0, 6, false);
        byte[] bArr = this.f60g;
        p044r.o oVar = this.f56c;
        oVar.E(bArr, 6);
        if (p058y0.i.a(oVar)) {
            return true;
        }
        c0109l.x(this.f60g, 6, 3, false);
        oVar.E(this.f60g, 9);
        return p058y0.i.a(oVar);
    }

    @Override // T.o
    public final int i(T.p pVar, T.s sVar) throws D {
        String strI;
        this.f59f.getClass();
        int length = (int) pVar.getLength();
        int i2 = this.f61h;
        byte[] bArr = this.f60g;
        if (i2 == bArr.length) {
            this.f60g = Arrays.copyOf(bArr, ((length != -1 ? length : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f60g;
        int i3 = this.f61h;
        int i4 = pVar.read(bArr2, i3, bArr2.length - i3);
        if (i4 != -1) {
            int i5 = this.f61h + i4;
            this.f61h = i5;
            if (length == -1 || i5 != length) {
                return 0;
            }
        }
        p044r.o oVar = new p044r.o(this.f60g);
        p058y0.i.d(oVar);
        String strI2 = oVar.i(StandardCharsets.UTF_8);
        long jR = 0;
        long jC = 0;
        while (true) {
            Matcher matcher = null;
            if (TextUtils.isEmpty(strI2)) {
                while (true) {
                    String strI3 = oVar.i(StandardCharsets.UTF_8);
                    if (strI3 == null) {
                        break;
                    }
                    if (p058y0.i.f5829a.matcher(strI3).matches()) {
                        do {
                            strI = oVar.i(StandardCharsets.UTF_8);
                            if (strI == null) {
                                break;
                            }
                        } while (!strI.isEmpty());
                    } else {
                        Matcher matcher2 = p058y0.h.f5825a.matcher(strI3);
                        if (matcher2.matches()) {
                            matcher = matcher2;
                            break;
                        }
                    }
                }
                if (matcher == null) {
                    b(0L);
                    return -1;
                }
                String strGroup = matcher.group(1);
                strGroup.getClass();
                long jC2 = p058y0.i.c(strGroup);
                int i6 = p044r.w.f4543a;
                long jB = this.f55b.b(p044r.w.R((jR + jC2) - jC, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                I iB = b(jB - jC2);
                byte[] bArr3 = this.f60g;
                int i7 = this.f61h;
                p044r.o oVar2 = this.f56c;
                oVar2.E(bArr3, i7);
                iB.c(oVar2, this.f61h, 0);
                iB.d(jB, 1, this.f61h, 0, null);
                return -1;
            }
            if (strI2.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher3 = f52i.matcher(strI2);
                if (!matcher3.find()) {
                    throw D.a(null, "X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(strI2));
                }
                Matcher matcher4 = f53j.matcher(strI2);
                if (!matcher4.find()) {
                    throw D.a(null, "X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(strI2));
                }
                String strGroup2 = matcher3.group(1);
                strGroup2.getClass();
                jC = p058y0.i.c(strGroup2);
                String strGroup3 = matcher4.group(1);
                strGroup3.getClass();
                long j2 = Long.parseLong(strGroup3);
                int i8 = p044r.w.f4543a;
                jR = p044r.w.R(j2, 1000000L, 90000L, RoundingMode.DOWN);
            }
            strI2 = oVar.i(StandardCharsets.UTF_8);
        }
    }

    @Override // T.o
    public final void release() {
    }
}
