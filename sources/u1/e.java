package u1;

import E1.h;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public D1.a f4920j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile Object f4921k = f.f4923a;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f4922l = this;

    public e(D1.a aVar) {
        this.f4920j = aVar;
    }

    public final Object a() {
        Object objC;
        Object obj = this.f4921k;
        f fVar = f.f4923a;
        if (obj != fVar) {
            return obj;
        }
        synchronized (this.f4922l) {
            objC = this.f4921k;
            if (objC == fVar) {
                D1.a aVar = this.f4920j;
                h.b(aVar);
                objC = aVar.c();
                this.f4921k = objC;
                this.f4920j = null;
            }
        }
        return objC;
    }

    public final String toString() {
        return this.f4921k != f.f4923a ? String.valueOf(a()) : "Lazy value not initialized yet.";
    }
}
