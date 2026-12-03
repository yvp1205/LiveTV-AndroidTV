package M0;

import E1.l;
import K0.i;
import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import u1.g;
import v1.m;

/* JADX INFO: loaded from: classes.dex */
public final class c implements L0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowLayoutComponent f1535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G0.b f1536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ReentrantLock f1537c = new ReentrantLock();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f1538d = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f1539e = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f1540f = new LinkedHashMap();

    public c(WindowLayoutComponent windowLayoutComponent, G0.b bVar) {
        this.f1535a = windowLayoutComponent;
        this.f1536b = bVar;
    }

    @Override // L0.a
    public final void a(Context context, C0.d dVar, i iVar) {
        g gVar;
        LinkedHashMap linkedHashMap = this.f1538d;
        ReentrantLock reentrantLock = this.f1537c;
        reentrantLock.lock();
        try {
            f fVar = (f) linkedHashMap.get(context);
            LinkedHashMap linkedHashMap2 = this.f1539e;
            if (fVar != null) {
                fVar.b(iVar);
                linkedHashMap2.put(iVar, context);
                gVar = g.f4924a;
            } else {
                gVar = null;
            }
            if (gVar == null) {
                f fVar2 = new f(context);
                linkedHashMap.put(context, fVar2);
                linkedHashMap2.put(iVar, context);
                fVar2.b(iVar);
                if (!(context instanceof Activity)) {
                    fVar2.accept(new WindowLayoutInfo(m.f5305j));
                } else {
                    this.f1540f.put(fVar2, this.f1536b.a(this.f1535a, l.a(WindowLayoutInfo.class), (Activity) context, new b(1, fVar2, f.class, "accept", "accept(Landroidx/window/extensions/layout/WindowLayoutInfo;)V", 0)));
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // L0.a
    public final void b(i iVar) {
        LinkedHashMap linkedHashMap = this.f1538d;
        LinkedHashMap linkedHashMap2 = this.f1539e;
        ReentrantLock reentrantLock = this.f1537c;
        reentrantLock.lock();
        try {
            Context context = (Context) linkedHashMap2.get(iVar);
            if (context == null) {
                reentrantLock.unlock();
                return;
            }
            f fVar = (f) linkedHashMap.get(context);
            if (fVar == null) {
                reentrantLock.unlock();
                return;
            }
            LinkedHashSet linkedHashSet = fVar.f1548d;
            ReentrantLock reentrantLock2 = fVar.f1546b;
            reentrantLock2.lock();
            try {
                linkedHashSet.remove(iVar);
                reentrantLock2.unlock();
                linkedHashMap2.remove(iVar);
                if (linkedHashSet.isEmpty()) {
                    linkedHashMap.remove(context);
                    H0.d dVar = (H0.d) this.f1540f.remove(fVar);
                    if (dVar != null) {
                        dVar.f876a.invoke(dVar.f877b, dVar.f878c);
                    }
                }
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock2.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
