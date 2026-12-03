package p013f;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import p012e1.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class g implements Future {
    public static final boolean m = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Logger f2905n = Logger.getLogger(g.class.getName());

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final d f2906o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Object f2907p;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile Object f2908j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile c f2909k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile f f2910l;

    static {
        d eVar;
        try {
            eVar = new d(AtomicReferenceFieldUpdater.newUpdater(f.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(f.class, f.class, "b"), AtomicReferenceFieldUpdater.newUpdater(g.class, f.class, "l"), AtomicReferenceFieldUpdater.newUpdater(g.class, c.class, "k"), AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "j"));
            th = null;
        } catch (Throwable th) {
            th = th;
            eVar = new e();
        }
        f2906o = eVar;
        if (th != null) {
            f2905n.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f2907p = new Object();
    }

    public static void b(g gVar) {
        f fVar;
        c cVar;
        do {
            fVar = gVar.f2910l;
        } while (!f2906o.h(gVar, fVar, f.f2902c));
        while (fVar != null) {
            Thread thread = fVar.f2903a;
            if (thread != null) {
                fVar.f2903a = null;
                LockSupport.unpark(thread);
            }
            fVar = fVar.f2904b;
        }
        do {
            cVar = gVar.f2909k;
        } while (!f2906o.f(gVar, cVar, c.f2894c));
        c cVar2 = null;
        while (cVar != null) {
            c cVar3 = cVar.f2896b;
            cVar.f2896b = cVar2;
            cVar2 = cVar;
            cVar = cVar3;
        }
        while (cVar2 != null) {
            c cVar4 = cVar2.f2896b;
            Runnable runnable = cVar2.f2895a;
            try {
                throw null;
            } catch (RuntimeException e2) {
                f2905n.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor null", (Throwable) e2);
                cVar2 = cVar4;
            }
        }
    }

    public static Object c(Object obj) throws ExecutionException {
        if (obj instanceof a) {
            Throwable th = ((a) obj).f2893a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof b) {
            ((b) obj).getClass();
            throw new ExecutionException((Throwable) null);
        }
        if (obj == f2907p) {
            return null;
        }
        return obj;
    }

    public static Object d(g gVar) {
        Object obj;
        boolean z2 = false;
        while (true) {
            try {
                obj = gVar.get();
                break;
            } catch (InterruptedException unused) {
                z2 = true;
            } catch (Throwable th) {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public final void a(StringBuilder sb) {
        try {
            Object objD = d(this);
            sb.append("SUCCESS, result=[");
            sb.append(objD == this ? "this future" : String.valueOf(objD));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e3) {
            sb.append("FAILURE, cause=[");
            sb.append(e3.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z2) {
        a aVar;
        Object obj = this.f2908j;
        if (obj != null) {
            return false;
        }
        if (m) {
            aVar = new a(new CancellationException("Future.cancel() was called."), z2);
        } else {
            aVar = z2 ? a.f2891b : a.f2892c;
        }
        if (!f2906o.g(this, obj, aVar)) {
            return false;
        }
        b(this);
        return true;
    }

    public final void e(f fVar) {
        fVar.f2903a = null;
        while (true) {
            f fVar2 = this.f2910l;
            if (fVar2 == f.f2902c) {
                return;
            }
            f fVar3 = null;
            while (fVar2 != null) {
                f fVar4 = fVar2.f2904b;
                if (fVar2.f2903a != null) {
                    fVar3 = fVar2;
                } else if (fVar3 != null) {
                    fVar3.f2904b = fVar4;
                    if (fVar3.f2903a == null) {
                    }
                } else if (!f2906o.h(this, fVar2, fVar4)) {
                }
                fVar2 = fVar4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j2, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        f fVar = f.f2902c;
        long nanos = timeUnit.toNanos(j2);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f2908j;
        if (obj != null) {
            return c(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            f fVar2 = this.f2910l;
            if (fVar2 != fVar) {
                f fVar3 = new f();
                while (true) {
                    d dVar = f2906o;
                    dVar.w(fVar3, fVar2);
                    if (dVar.h(this, fVar2, fVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                e(fVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f2908j;
                            if (obj2 != null) {
                                return c(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        e(fVar3);
                        break;
                    }
                    fVar2 = this.f2910l;
                    if (fVar2 == fVar) {
                    }
                }
            }
            return c(this.f2908j);
        }
        while (nanos > 0) {
            Object obj3 = this.f2908j;
            if (obj3 != null) {
                return c(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String str = "Waited " + j2 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j3 = -nanos;
            long jConvert = timeUnit.convert(j3, TimeUnit.NANOSECONDS);
            long nanos2 = j3 - timeUnit.toNanos(jConvert);
            boolean z2 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + " " + lowerCase;
                if (z2) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z2) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + string);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f2908j instanceof a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f2908j != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f2908j instanceof a) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                if (this instanceof ScheduledFuture) {
                    str = "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
                } else {
                    str = null;
                }
            } catch (RuntimeException e2) {
                str = "Exception thrown from implementation: " + e2.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        f fVar = f.f2902c;
        if (!Thread.interrupted()) {
            Object obj2 = this.f2908j;
            if (obj2 != null) {
                return c(obj2);
            }
            f fVar2 = this.f2910l;
            if (fVar2 != fVar) {
                f fVar3 = new f();
                do {
                    d dVar = f2906o;
                    dVar.w(fVar3, fVar2);
                    if (dVar.h(this, fVar2, fVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f2908j;
                            } else {
                                e(fVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return c(obj);
                    }
                    fVar2 = this.f2910l;
                } while (fVar2 != fVar);
            }
            return c(this.f2908j);
        }
        throw new InterruptedException();
    }
}
