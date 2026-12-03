package I;

import B.z;
import H.C0014j;
import H.C0018n;
import T.AbstractC0099b;
import T.I;
import T.q;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Locale;
import p037o.C0135m;
import p044r.o;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class h implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0018n f953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public I f954b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f956d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f958f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f959g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f955c = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f957e = -1;

    public h(C0018n c0018n) {
        this.f953a = c0018n;
    }

    @Override // I.i
    public final void a(long j2, long j3) {
        this.f955c = j2;
        this.f956d = j3;
    }

    @Override // I.i
    public final void b(long j2) {
        this.f955c = j2;
    }

    @Override // I.i
    public final void c(o oVar, long j2, int i2, boolean z2) {
        p044r.k.h(this.f954b);
        if (!this.f958f) {
            int i3 = oVar.f4529b;
            p044r.k.b("ID Header has insufficient data", oVar.f4530c > 18);
            p044r.k.b("ID Header missing", oVar.s(8, StandardCharsets.UTF_8).equals("OpusHead"));
            p044r.k.b("version number must always be 1", oVar.u() == 1);
            oVar.G(i3);
            ArrayList arrayListC = AbstractC0099b.c(oVar.f4528a);
            C0135m c0135mA = this.f953a.f796c.a();
            c0135mA.f4103p = arrayListC;
            z.p(c0135mA, this.f954b);
            this.f958f = true;
        } else if (this.f959g) {
            int iA = C0014j.a(this.f957e);
            if (i2 != iA) {
                int i4 = w.f4543a;
                Locale locale = Locale.US;
                p044r.k.w("RtpOpusReader", "Received RTP packet with unexpected sequence number. Expected: " + iA + "; received: " + i2 + ".");
            }
            int iA2 = oVar.a();
            this.f954b.c(oVar, iA2, 0);
            this.f954b.d(p000a.a.T(this.f956d, j2, this.f955c, 48000), 1, iA2, 0, null);
        } else {
            p044r.k.b("Comment Header has insufficient data", oVar.f4530c >= 8);
            p044r.k.b("Comment Header should follow ID Header", oVar.s(8, StandardCharsets.UTF_8).equals("OpusTags"));
            this.f959g = true;
        }
        this.f957e = i2;
    }

    @Override // I.i
    public final void d(q qVar, int i2) {
        I iE = qVar.E(i2, 1);
        this.f954b = iE;
        iE.a(this.f953a.f796c);
    }
}
