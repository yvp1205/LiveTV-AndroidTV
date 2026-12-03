package N0;

import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import android.view.Window;
import android.view.WindowManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import v1.m;

/* JADX INFO: loaded from: classes.dex */
public final class l implements L0.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile l f1632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ReentrantLock f1633d = new ReentrantLock();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f1634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f1635b = new CopyOnWriteArrayList();

    public l(j jVar) {
        this.f1634a = jVar;
        if (jVar != null) {
            jVar.d(new A.c(this, 17));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // L0.a
    public final void a(Context context, C0.d dVar, K0.i iVar) {
        Object next;
        WindowManager.LayoutParams attributes;
        u1.g gVar = null;
        iBinder = null;
        IBinder iBinder = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        m mVar = m.f5305j;
        if (activity != null) {
            ReentrantLock reentrantLock = f1633d;
            reentrantLock.lock();
            try {
                a aVar = this.f1634a;
                if (aVar == null) {
                    iVar.accept(new K0.l(mVar));
                    reentrantLock.unlock();
                    return;
                }
                CopyOnWriteArrayList copyOnWriteArrayList = this.f1635b;
                boolean z2 = false;
                if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        if (((k) it.next()).f1629a.equals(activity)) {
                            z2 = true;
                            break;
                        }
                    }
                }
                k kVar = new k(activity, dVar, iVar);
                copyOnWriteArrayList.add(kVar);
                if (z2) {
                    Iterator it2 = copyOnWriteArrayList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!activity.equals(((k) next).f1629a));
                    k kVar2 = (k) next;
                    K0.l lVar = kVar2 != null ? kVar2.f1631c : null;
                    if (lVar != null) {
                        kVar.f1631c = lVar;
                        kVar.f1630b.accept(lVar);
                    }
                } else {
                    j jVar = (j) aVar;
                    Window window = activity.getWindow();
                    if (window != null && (attributes = window.getAttributes()) != null) {
                        iBinder = attributes.token;
                    }
                    if (iBinder != null) {
                        jVar.c(iBinder, activity);
                    } else {
                        activity.getWindow().getDecorView().addOnAttachStateChangeListener(new i(jVar, activity));
                    }
                }
                reentrantLock.unlock();
                gVar = u1.g.f4924a;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        if (gVar == null) {
            iVar.accept(new K0.l(mVar));
        }
    }

    @Override // L0.a
    public final void b(K0.i iVar) {
        synchronized (f1633d) {
            try {
                if (this.f1634a == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (k kVar : this.f1635b) {
                    if (kVar.f1630b == iVar) {
                        arrayList.add(kVar);
                    }
                }
                this.f1635b.removeAll(arrayList);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    Activity activity = ((k) obj).f1629a;
                    CopyOnWriteArrayList copyOnWriteArrayList = this.f1635b;
                    if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                        Iterator it = copyOnWriteArrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((k) it.next()).f1629a.equals(activity)) {
                                }
                            }
                        }
                    }
                    a aVar = this.f1634a;
                    if (aVar != null) {
                        ((j) aVar).b(activity);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
