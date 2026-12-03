package M0;

import E1.h;
import K0.i;
import K0.l;
import android.content.Context;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class f implements p026k.a, Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1545a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f1547c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ReentrantLock f1546b = new ReentrantLock();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f1548d = new LinkedHashSet();

    public f(Context context) {
        this.f1545a = context;
    }

    @Override // p026k.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void accept(WindowLayoutInfo windowLayoutInfo) {
        h.e(windowLayoutInfo, "value");
        ReentrantLock reentrantLock = this.f1546b;
        reentrantLock.lock();
        try {
            this.f1547c = e.c(this.f1545a, windowLayoutInfo);
            Iterator it = this.f1548d.iterator();
            while (it.hasNext()) {
                ((p026k.a) it.next()).accept(this.f1547c);
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void b(i iVar) {
        ReentrantLock reentrantLock = this.f1546b;
        reentrantLock.lock();
        try {
            l lVar = this.f1547c;
            if (lVar != null) {
                iVar.accept(lVar);
            }
            this.f1548d.add(iVar);
        } finally {
            reentrantLock.unlock();
        }
    }
}
