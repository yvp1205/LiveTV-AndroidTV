package p013f;

import p012e1.d;

/* JADX INFO: loaded from: classes.dex */
public final class e extends d {
    @Override // p012e1.d
    public final boolean f(g gVar, c cVar, c cVar2) {
        synchronized (gVar) {
            try {
                if (gVar.f2909k != cVar) {
                    return false;
                }
                gVar.f2909k = cVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p012e1.d
    public final boolean g(g gVar, Object obj, Object obj2) {
        synchronized (gVar) {
            try {
                if (gVar.f2908j != obj) {
                    return false;
                }
                gVar.f2908j = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p012e1.d
    public final boolean h(g gVar, f fVar, f fVar2) {
        synchronized (gVar) {
            try {
                if (gVar.f2910l != fVar) {
                    return false;
                }
                gVar.f2910l = fVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p012e1.d
    public final void w(f fVar, f fVar2) {
        fVar.f2904b = fVar2;
    }

    @Override // p012e1.d
    public final void x(f fVar, Thread thread) {
        fVar.f2903a = thread;
    }
}
