package Q1;

import B.z;
import K1.AbstractC0035p;
import K1.E;
import P1.AbstractC0070a;
import P1.y;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class c extends E implements Executor {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final c f1944l = new c();
    public static final AbstractC0035p m;

    static {
        AbstractC0035p jVar = l.f1959l;
        int i2 = y.f1915a;
        if (64 >= i2) {
            i2 = 64;
        }
        int i3 = AbstractC0070a.i(i2, 12, "kotlinx.coroutines.io.parallelism");
        jVar.getClass();
        if (i3 < 1) {
            throw new IllegalArgumentException(z.h("Expected positive parallelism level, but got ", i3).toString());
        }
        if (i3 < k.f1954d) {
            if (i3 < 1) {
                throw new IllegalArgumentException(z.h("Expected positive parallelism level, but got ", i3).toString());
            }
            jVar = new P1.j(jVar, i3);
        }
        m = jVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        f(w1.j.f5439j, runnable);
    }

    @Override // K1.AbstractC0035p
    public final void f(w1.i iVar, Runnable runnable) {
        m.f(iVar, runnable);
    }

    @Override // K1.AbstractC0035p
    public final String toString() {
        return "Dispatchers.IO";
    }
}
