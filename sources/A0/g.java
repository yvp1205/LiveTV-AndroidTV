package A0;

import T.p;
import p044r.k;
import p044r.o;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f44a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f45b;

    public /* synthetic */ g(int i2, long j2, boolean z2) {
        this.f44a = i2;
        this.f45b = j2;
    }

    public static g b(p pVar, o oVar) {
        pVar.B(oVar.f4528a, 0, 8);
        oVar.G(0);
        return new g(oVar.h(), oVar.l(), false);
    }

    public boolean a() {
        int i2 = this.f44a;
        return i2 == 0 || i2 == 1;
    }

    public g(long j2, int i2) {
        k.c(j2 >= 0);
        this.f44a = i2;
        this.f45b = j2;
    }
}
