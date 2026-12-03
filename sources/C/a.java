package C;

import E.B;
import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.List;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class a implements s {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ c f247j;

    public a(c cVar) {
        this.f247j = cVar;
    }

    @Override // C.s
    public final void a() {
        this.f247j.f263n.remove(this);
    }

    @Override // C.s
    public final boolean c(Uri uri, B b2, boolean z2) {
        b bVar;
        c cVar = this.f247j;
        HashMap map = cVar.m;
        if (cVar.f270u == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            m mVar = cVar.f268s;
            int i2 = w.f4543a;
            List list = mVar.f328e;
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                b bVar2 = (b) map.get(((l) list.get(i4)).f320a);
                if (bVar2 != null && jElapsedRealtime < bVar2.f254q) {
                    i3++;
                }
            }
            P.i iVar = new P.i(1, 0, cVar.f268s.f328e.size(), i3);
            cVar.f262l.getClass();
            A0.g gVarF = B.k.F(iVar, b2);
            if (gVarF != null && gVarF.f44a == 2 && (bVar = (b) map.get(uri)) != null) {
                b.a(bVar, gVarF.f45b);
            }
        }
        return false;
    }
}
