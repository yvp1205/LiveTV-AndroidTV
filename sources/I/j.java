package I;

import H.C0014j;
import H.C0018n;
import T.I;
import T.q;
import android.util.Log;
import java.util.Locale;
import p044r.o;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class j implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0018n f960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public I f961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f962c = -9223372036854775807L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f963d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f964e = -1;

    public j(C0018n c0018n) {
        this.f960a = c0018n;
    }

    @Override // I.i
    public final void a(long j2, long j3) {
        this.f962c = j2;
        this.f963d = j3;
    }

    @Override // I.i
    public final void b(long j2) {
        this.f962c = j2;
    }

    @Override // I.i
    public final void c(o oVar, long j2, int i2, boolean z2) {
        int iA;
        this.f961b.getClass();
        int i3 = this.f964e;
        if (i3 != -1 && i2 != (iA = C0014j.a(i3))) {
            int i4 = w.f4543a;
            Locale locale = Locale.US;
            Log.w("RtpPcmReader", "Received RTP packet with unexpected sequence number. Expected: " + iA + "; received: " + i2 + ".");
        }
        long jT = p000a.a.T(this.f963d, j2, this.f962c, this.f960a.f795b);
        int iA2 = oVar.a();
        this.f961b.c(oVar, iA2, 0);
        this.f961b.d(jT, 1, iA2, 0, null);
        this.f964e = i2;
    }

    @Override // I.i
    public final void d(q qVar, int i2) {
        I iE = qVar.E(i2, 1);
        this.f961b = iE;
        iE.a(this.f960a.f796c);
    }
}
