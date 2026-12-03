package K0;

import android.content.Context;
import java.math.BigInteger;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ g f1094a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u1.e f1095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f1096c;

    static {
        E1.l.a(h.class).b();
        f1095b = new u1.e(f.f1093k);
        f1096c = a.f1076a;
    }

    public static b a(Context context) {
        E1.h.e(context, "context");
        L0.a aVar = (L0.a) f1095b.a();
        if (aVar == null) {
            N0.l lVar = N0.l.f1632c;
            if (N0.l.f1632c == null) {
                ReentrantLock reentrantLock = N0.l.f1633d;
                reentrantLock.lock();
                try {
                    if (N0.l.f1632c == null) {
                        N0.j jVar = null;
                        try {
                            H0.h hVarB = N0.h.b();
                            if (hVarB != null) {
                                H0.h hVar = H0.h.f886o;
                                E1.h.e(hVar, "other");
                                Object objA = hVarB.f890n.a();
                                E1.h.d(objA, "<get-bigInteger>(...)");
                                Object objA2 = hVar.f890n.a();
                                E1.h.d(objA2, "<get-bigInteger>(...)");
                                if (((BigInteger) objA).compareTo((BigInteger) objA2) >= 0) {
                                    N0.j jVar2 = new N0.j(context);
                                    if (jVar2.e()) {
                                        jVar = jVar2;
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        N0.l.f1632c = new N0.l(jVar);
                    }
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            aVar = N0.l.f1632c;
            E1.h.b(aVar);
        }
        int i2 = p.f1110b;
        b bVar = new b(aVar);
        f1096c.getClass();
        return bVar;
    }
}
