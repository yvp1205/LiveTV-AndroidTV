package p044r;

import C0.a;
import M.d;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.concurrent.CopyOnWriteArraySet;
import p037o.C0134l;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f4507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f4508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f4509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArraySet f4510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayDeque f4511e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayDeque f4512f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f4513g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4514h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f4515i;

    public j(Looper looper, q qVar, h hVar) {
        this(new CopyOnWriteArraySet(), looper, qVar, hVar, true);
    }

    public final void a(Object obj) {
        obj.getClass();
        synchronized (this.f4513g) {
            try {
                if (this.f4514h) {
                    return;
                }
                this.f4510d.add(new i(obj));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        f();
        ArrayDeque arrayDeque = this.f4512f;
        if (arrayDeque.isEmpty()) {
            return;
        }
        s sVar = this.f4508b;
        if (!sVar.f4537a.hasMessages(1)) {
            sVar.getClass();
            r rVarB = s.b();
            Message messageObtainMessage = sVar.f4537a.obtainMessage(1);
            rVarB.f4535a = messageObtainMessage;
            Handler handler = sVar.f4537a;
            messageObtainMessage.getClass();
            handler.sendMessageAtFrontOfQueue(messageObtainMessage);
            rVarB.a();
        }
        ArrayDeque arrayDeque2 = this.f4511e;
        boolean zIsEmpty = arrayDeque2.isEmpty();
        arrayDeque2.addAll(arrayDeque);
        arrayDeque.clear();
        if (zIsEmpty) {
            while (!arrayDeque2.isEmpty()) {
                ((Runnable) arrayDeque2.peekFirst()).run();
                arrayDeque2.removeFirst();
            }
        }
    }

    public final void c(int i2, g gVar) {
        f();
        this.f4512f.add(new a(new CopyOnWriteArraySet(this.f4510d), i2, gVar, 1));
    }

    public final void d() {
        f();
        synchronized (this.f4513g) {
            this.f4514h = true;
        }
        for (i iVar : this.f4510d) {
            h hVar = this.f4509c;
            iVar.f4506d = true;
            if (iVar.f4505c) {
                iVar.f4505c = false;
                hVar.a(iVar.f4503a, iVar.f4504b.b());
            }
        }
        this.f4510d.clear();
    }

    public final void e(int i2, g gVar) {
        c(i2, gVar);
        b();
    }

    public final void f() {
        if (this.f4515i) {
            k.g(Thread.currentThread() == this.f4508b.f4537a.getLooper().getThread());
        }
    }

    public j(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, q qVar, h hVar, boolean z2) {
        this.f4507a = qVar;
        this.f4510d = copyOnWriteArraySet;
        this.f4509c = hVar;
        this.f4513g = new Object();
        this.f4511e = new ArrayDeque();
        this.f4512f = new ArrayDeque();
        this.f4508b = qVar.a(looper, new Handler.Callback() { // from class: r.f
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                j jVar = this.f4502j;
                for (i iVar : jVar.f4510d) {
                    h hVar2 = jVar.f4509c;
                    if (!iVar.f4506d && iVar.f4505c) {
                        C0134l c0134lB = iVar.f4504b.b();
                        iVar.f4504b = new d();
                        iVar.f4505c = false;
                        hVar2.a(iVar.f4503a, c0134lB);
                    }
                    if (jVar.f4508b.f4537a.hasMessages(1)) {
                        break;
                    }
                }
                return true;
            }
        });
        this.f4515i = z2;
    }
}
