package N1;

import M1.l;
import M1.q;
import M1.s;
import P1.w;
import P1.x;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f1656a = new x("NONE", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x f1657b = new x("PENDING", 0);

    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x006b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0076 A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:13:0x002f, B:24:0x005a, B:28:0x006e, B:30:0x0076, B:32:0x007c, B:34:0x0082, B:37:0x0093, B:39:0x009b, B:40:0x00a2, B:41:0x00a4, B:42:0x00a5, B:43:0x00ac, B:20:0x0049, B:23:0x0050), top: B:60:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x007c A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:13:0x002f, B:24:0x005a, B:28:0x006e, B:30:0x0076, B:32:0x007c, B:34:0x0082, B:37:0x0093, B:39:0x009b, B:40:0x00a2, B:41:0x00a4, B:42:0x00a5, B:43:0x00ac, B:20:0x0049, B:23:0x0050), top: B:60:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0082 A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:13:0x002f, B:24:0x005a, B:28:0x006e, B:30:0x0076, B:32:0x007c, B:34:0x0082, B:37:0x0093, B:39:0x009b, B:40:0x00a2, B:41:0x00a4, B:42:0x00a5, B:43:0x00ac, B:20:0x0049, B:23:0x0050), top: B:60:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0093 A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:13:0x002f, B:24:0x005a, B:28:0x006e, B:30:0x0076, B:32:0x007c, B:34:0x0082, B:37:0x0093, B:39:0x009b, B:40:0x00a2, B:41:0x00a4, B:42:0x00a5, B:43:0x00ac, B:20:0x0049, B:23:0x0050), top: B:60:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x009b A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:13:0x002f, B:24:0x005a, B:28:0x006e, B:30:0x0076, B:32:0x007c, B:34:0x0082, B:37:0x0093, B:39:0x009b, B:40:0x00a2, B:41:0x00a4, B:42:0x00a5, B:43:0x00ac, B:20:0x0049, B:23:0x0050), top: B:60:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a5 A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:13:0x002f, B:24:0x005a, B:28:0x006e, B:30:0x0076, B:32:0x007c, B:34:0x0082, B:37:0x0093, B:39:0x009b, B:40:0x00a2, B:41:0x00a4, B:42:0x00a5, B:43:0x00ac, B:20:0x0049, B:23:0x0050), top: B:60:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00af  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0090, code lost:
    
        if (r1.n(r11, r0) == r5) goto L36;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0090 -> B:14:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(d dVar, q qVar, boolean z2, y1.b bVar) throws Throwable {
        e eVar;
        M1.a aVar;
        s sVar;
        M1.a aVar2;
        d dVar2;
        Object obj;
        x xVar;
        Throwable thK;
        s sVar2;
        s sVar3;
        if (bVar instanceof e) {
            eVar = (e) bVar;
            int i2 = eVar.f1647r;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eVar.f1647r = i2 - Integer.MIN_VALUE;
            } else {
                eVar = new e(bVar);
            }
        } else {
            eVar = new e(bVar);
        }
        Object objB = eVar.f1646q;
        int i3 = eVar.f1647r;
        x1.a aVar3 = x1.a.f5656j;
        try {
            if (i3 == 0) {
                p012e1.d.K(objB);
                M1.c cVar = qVar.m;
                cVar.getClass();
                aVar = new M1.a(cVar);
                sVar2 = qVar;
                eVar.m = dVar;
                eVar.f1643n = sVar2;
                eVar.f1644o = aVar;
                eVar.f1645p = z2;
                eVar.f1647r = 1;
                objB = aVar.b(eVar);
                if (objB == aVar3) {
                    M1.a aVar4 = aVar;
                    dVar2 = dVar;
                    aVar2 = aVar4;
                    sVar = sVar2;
                    if (!((Boolean) objB).booleanValue()) {
                        if (z2) {
                            sVar.b(null);
                        }
                        return u1.g.f4924a;
                    }
                    obj = aVar2.f1549j;
                    xVar = M1.e.f1576p;
                    if (obj == xVar) {
                        throw new IllegalStateException("`hasNext()` has not been invoked");
                    }
                    aVar2.f1549j = xVar;
                    if (obj == M1.e.f1573l) {
                        thK = aVar2.f1551l.k();
                        if (thK == null) {
                            thK = new l("Channel was closed");
                        }
                        int i4 = w.f1912a;
                        throw thK;
                    }
                    eVar.m = dVar2;
                    eVar.f1643n = sVar;
                    eVar.f1644o = aVar2;
                    eVar.f1645p = z2;
                    eVar.f1647r = 2;
                    sVar3 = sVar;
                }
                return aVar3;
            }
            if (i3 == 1) {
                z2 = eVar.f1645p;
                aVar2 = eVar.f1644o;
                s sVar4 = eVar.f1643n;
                dVar2 = eVar.m;
                p012e1.d.K(objB);
                sVar = sVar4;
                if (!((Boolean) objB).booleanValue()) {
                    if (z2) {
                        sVar.b(null);
                    }
                    return u1.g.f4924a;
                }
                obj = aVar2.f1549j;
                xVar = M1.e.f1576p;
                if (obj == xVar) {
                    throw new IllegalStateException("`hasNext()` has not been invoked");
                }
                aVar2.f1549j = xVar;
                if (obj == M1.e.f1573l) {
                    thK = aVar2.f1551l.k();
                    if (thK == null) {
                        thK = new l("Channel was closed");
                    }
                    int i5 = w.f1912a;
                    throw thK;
                }
                eVar.m = dVar2;
                eVar.f1643n = sVar;
                eVar.f1644o = aVar2;
                eVar.f1645p = z2;
                eVar.f1647r = 2;
                sVar3 = sVar;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z2 = eVar.f1645p;
                aVar2 = eVar.f1644o;
                s sVar5 = eVar.f1643n;
                dVar2 = eVar.m;
                p012e1.d.K(objB);
                sVar3 = sVar5;
            }
            d dVar3 = dVar2;
            aVar = aVar2;
            dVar = dVar3;
            sVar2 = sVar3;
            eVar.m = dVar;
            eVar.f1643n = sVar2;
            eVar.f1644o = aVar;
            eVar.f1645p = z2;
            eVar.f1647r = 1;
            objB = aVar.b(eVar);
            if (objB == aVar3) {
                M1.a aVar5 = aVar;
                dVar2 = dVar;
                aVar2 = aVar5;
                sVar = sVar2;
                if (!((Boolean) objB).booleanValue()) {
                    if (z2) {
                        sVar.b(null);
                    }
                    return u1.g.f4924a;
                }
                obj = aVar2.f1549j;
                xVar = M1.e.f1576p;
                if (obj == xVar) {
                    throw new IllegalStateException("`hasNext()` has not been invoked");
                }
                aVar2.f1549j = xVar;
                if (obj == M1.e.f1573l) {
                    thK = aVar2.f1551l.k();
                    if (thK == null) {
                        thK = new l("Channel was closed");
                    }
                    int i6 = w.f1912a;
                    throw thK;
                }
                eVar.m = dVar2;
                eVar.f1643n = sVar;
                eVar.f1644o = aVar2;
                eVar.f1645p = z2;
                eVar.f1647r = 2;
                sVar3 = sVar;
            }
            return aVar3;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (z2) {
                    CancellationException cancellationException = th instanceof CancellationException ? th : null;
                    if (cancellationException == null) {
                        cancellationException = new CancellationException("Channel was consumed, consumer had failed");
                        cancellationException.initCause(th);
                    }
                    qVar.b(cancellationException);
                }
                throw th2;
            }
        }
    }
}
