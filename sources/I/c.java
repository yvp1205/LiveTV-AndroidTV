package I;

import H.C0014j;
import H.C0018n;
import T.I;
import T.q;
import java.util.Locale;
import p044r.o;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class c implements i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f907h = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f908i = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0018n f909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public I f912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f914f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f915g;

    public c(C0018n c0018n) {
        this.f909a = c0018n;
        String str = c0018n.f796c.f4139n;
        str.getClass();
        this.f910b = "audio/amr-wb".equals(str);
        this.f911c = c0018n.f795b;
        this.f913e = -9223372036854775807L;
        this.f915g = -1;
        this.f914f = 0L;
    }

    @Override // I.i
    public final void a(long j2, long j3) {
        this.f913e = j2;
        this.f914f = j3;
    }

    @Override // I.i
    public final void b(long j2) {
        this.f913e = j2;
    }

    @Override // I.i
    public final void c(o oVar, long j2, int i2, boolean z2) {
        int iA;
        p044r.k.h(this.f912d);
        int i3 = this.f915g;
        if (i3 != -1 && i2 != (iA = C0014j.a(i3))) {
            int i4 = w.f4543a;
            Locale locale = Locale.US;
            p044r.k.w("RtpAmrReader", "Received RTP packet with unexpected sequence number. Expected: " + iA + "; received: " + i2 + ".");
        }
        oVar.H(1);
        int iE = (oVar.e() >> 3) & 15;
        boolean z3 = (iE >= 0 && iE <= 8) || iE == 15;
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        boolean z4 = this.f910b;
        sb.append(z4 ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(iE);
        p044r.k.b(sb.toString(), z3);
        int i5 = z4 ? f908i[iE] : f907h[iE];
        int iA2 = oVar.a();
        p044r.k.b("compound payload not supported currently", iA2 == i5);
        this.f912d.c(oVar, iA2, 0);
        this.f912d.d(p000a.a.T(this.f914f, j2, this.f913e, this.f911c), 1, iA2, 0, null);
        this.f915g = i2;
    }

    @Override // I.i
    public final void d(q qVar, int i2) {
        I iE = qVar.E(i2, 1);
        this.f912d = iE;
        iE.a(this.f909a.f796c);
    }
}
