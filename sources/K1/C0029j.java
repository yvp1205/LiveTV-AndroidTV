package K1;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: K1.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0029j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D1.l f1152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Throwable f1154d;

    public C0029j(Object obj, D1.l lVar, Object obj2, Throwable th) {
        this.f1151a = obj;
        this.f1152b = lVar;
        this.f1153c = obj2;
        this.f1154d = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0029j)) {
            return false;
        }
        C0029j c0029j = (C0029j) obj;
        return E1.h.a(this.f1151a, c0029j.f1151a) && E1.h.a(this.f1152b, c0029j.f1152b) && E1.h.a(this.f1153c, c0029j.f1153c) && E1.h.a(this.f1154d, c0029j.f1154d);
    }

    public final int hashCode() {
        Object obj = this.f1151a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 961;
        D1.l lVar = this.f1152b;
        int iHashCode2 = (iHashCode + (lVar == null ? 0 : lVar.hashCode())) * 31;
        Object obj2 = this.f1153c;
        int iHashCode3 = (iHashCode2 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f1154d;
        return iHashCode3 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f1151a + ", cancelHandler=null, onCancellation=" + this.f1152b + ", idempotentResume=" + this.f1153c + ", cancelCause=" + this.f1154d + ')';
    }

    public /* synthetic */ C0029j(Object obj, D1.l lVar, CancellationException cancellationException, int i2) {
        this(obj, (i2 & 4) != 0 ? null : lVar, (Object) null, (i2 & 16) != 0 ? null : cancellationException);
    }
}
