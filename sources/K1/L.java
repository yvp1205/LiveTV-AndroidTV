package K1;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class L extends CancellationException {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final transient T f1122j;

    public L(String str, Throwable th, T t2) {
        super(str);
        this.f1122j = t2;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof L)) {
            return false;
        }
        L l2 = (L) obj;
        return E1.h.a(l2.getMessage(), getMessage()) && E1.h.a(l2.f1122j, this.f1122j) && E1.h.a(l2.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        E1.h.b(message);
        int iHashCode = (this.f1122j.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.f1122j;
    }
}
