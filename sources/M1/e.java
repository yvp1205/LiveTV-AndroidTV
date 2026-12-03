package M1;

import K1.AbstractC0038t;
import K1.C0024e;
import K1.C0030k;
import K1.InterfaceC0023d;
import K1.W;
import P1.AbstractC0070a;
import P1.x;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f1562a = new k(-1, null, null, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f1563b = AbstractC0070a.i(32, 12, "kotlinx.coroutines.bufferedChannel.segmentSize");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f1564c = AbstractC0070a.i(10000, 12, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final x f1565d = new x("BUFFERED", 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final x f1566e = new x("SHOULD_BUFFER", 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final x f1567f = new x("S_RESUMING_BY_RCV", 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final x f1568g = new x("RESUMING_BY_EB", 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final x f1569h = new x("POISONED", 0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final x f1570i = new x("DONE_RCV", 0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final x f1571j = new x("INTERRUPTED_SEND", 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final x f1572k = new x("INTERRUPTED_RCV", 0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final x f1573l = new x("CHANNEL_CLOSED", 0);
    public static final x m = new x("SUSPEND", 0);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final x f1574n = new x("SUSPEND_NO_WAITER", 0);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final x f1575o = new x("FAILED", 0);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final x f1576p = new x("NO_RECEIVE_RESULT", 0);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final x f1577q = new x("CLOSE_HANDLER_CLOSED", 0);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final x f1578r = new x("CLOSE_HANDLER_INVOKED", 0);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final x f1579s = new x("NO_CLOSE_CAUSE", 0);

    public static final boolean a(InterfaceC0023d interfaceC0023d, Object obj, P1.q qVar) {
        C0024e c0024e = (C0024e) interfaceC0023d;
        c0024e.getClass();
        x xVar = AbstractC0038t.f1165a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0024e.f1145p;
        loop0: while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(c0024e);
            if (!(obj2 instanceof W)) {
                xVar = null;
                break;
            }
            int i2 = c0024e.f1177l;
            if (!(obj instanceof C0030k) && i2 != 1) {
            }
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(c0024e, obj2, obj)) {
                    if (!c0024e.q()) {
                        c0024e.l();
                        break loop0;
                    }
                    break loop0;
                }
            } while (atomicReferenceFieldUpdater.get(c0024e) == obj2);
        }
        if (xVar == null) {
            return false;
        }
        c0024e.m(c0024e.f1177l);
        return true;
    }
}
