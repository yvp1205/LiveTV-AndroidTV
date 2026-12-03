package K1;

import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public final class F extends E implements InterfaceC0041w {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Executor f1117l;

    public F(Executor executor) {
        Method method;
        this.f1117l = executor;
        Method method2 = P1.c.f1879a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = P1.c.f1879a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.f1117l;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof F) && ((F) obj).f1117l == this.f1117l;
    }

    @Override // K1.AbstractC0035p
    public final void f(w1.i iVar, Runnable runnable) {
        try {
            this.f1117l.execute(runnable);
        } catch (RejectedExecutionException e2) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e2);
            K k2 = (K) iVar.d(C0036q.f1164k);
            if (k2 != null) {
                k2.b(cancellationException);
            }
            AbstractC0043y.f1179b.f(iVar, runnable);
        }
    }

    public final int hashCode() {
        return System.identityHashCode(this.f1117l);
    }

    @Override // K1.AbstractC0035p
    public final String toString() {
        return this.f1117l.toString();
    }
}
