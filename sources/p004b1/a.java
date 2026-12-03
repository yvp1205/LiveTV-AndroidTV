package p004b1;

import android.util.SparseArray;
import io.flutter.plugin.platform.q;
import io.flutter.plugin.platform.r;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f2764a;

    public a(c cVar) {
        this.f2764a = cVar;
    }

    @Override // p004b1.b
    public final void b() {
        c cVar = this.f2764a;
        Iterator it = cVar.f2787v.iterator();
        while (it.hasNext()) {
            ((b) it.next()).b();
        }
        r rVar = cVar.f2784s;
        SparseArray sparseArray = rVar.f3211u;
        while (sparseArray.size() > 0) {
            rVar.f3200F.I(sparseArray.keyAt(0));
        }
        q qVar = cVar.f2785t;
        SparseArray sparseArray2 = qVar.f3185r;
        while (sparseArray2.size() > 0) {
            qVar.f3193z.I(sparseArray2.keyAt(0));
        }
        cVar.f2777k.f3472b = null;
    }

    @Override // p004b1.b
    public final void a() {
    }
}
