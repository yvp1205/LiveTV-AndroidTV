package w1;

import D1.p;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class j implements i, Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final j f5439j = new j();

    @Override // w1.i
    public final g d(h hVar) {
        E1.h.e(hVar, "key");
        return null;
    }

    @Override // w1.i
    public final i e(h hVar) {
        E1.h.e(hVar, "key");
        return this;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // w1.i
    public final i i(i iVar) {
        E1.h.e(iVar, "context");
        return iVar;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // w1.i
    public final Object c(Object obj, p pVar) {
        return obj;
    }
}
