package c1;

import android.os.Build;
import android.os.Handler;
import android.os.Trace;
import android.util.Log;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class g implements p031l1.f, h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final FlutterJNI f2843j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f2844k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f2845l;
    public final Object m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final AtomicBoolean f2846n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final HashMap f2847o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2848p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final A.c f2849q;

    public g(FlutterJNI flutterJNI) {
        C.d.X().getClass();
        this.f2844k = new HashMap();
        this.f2845l = new HashMap();
        this.m = new Object();
        this.f2846n = new AtomicBoolean(false);
        this.f2847o = new HashMap();
        this.f2848p = 1;
        this.f2849q = new A.c(29);
        new WeakHashMap();
        this.f2843j = flutterJNI;
    }

    public final void a(final String str, final e eVar, final ByteBuffer byteBuffer, final int i2, final long j2) {
        A.c cVar = eVar != null ? eVar.f2839b : null;
        String strA = t1.a.a("PlatformChannel ScheduleHandler on " + str);
        if (Build.VERSION.SDK_INT >= 29) {
            E0.a.a(p000a.a.V(strA), i2);
        } else {
            String strV = p000a.a.V(strA);
            try {
                if (p000a.a.m == null) {
                    p000a.a.m = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
                }
                p000a.a.m.invoke(null, Long.valueOf(p000a.a.f2554k), strV, Integer.valueOf(i2));
            } catch (Exception e2) {
                p000a.a.F("asyncTraceBegin", e2);
            }
        }
        Runnable runnable = new Runnable() { // from class: c1.c
            @Override // java.lang.Runnable
            public final void run() {
                long j3 = j2;
                FlutterJNI flutterJNI = this.f2830j.f2843j;
                StringBuilder sb = new StringBuilder("PlatformChannel ScheduleHandler on ");
                String str2 = str;
                sb.append(str2);
                String strA2 = t1.a.a(sb.toString());
                int i3 = Build.VERSION.SDK_INT;
                int i4 = i2;
                if (i3 >= 29) {
                    E0.a.b(p000a.a.V(strA2), i4);
                } else {
                    String strV2 = p000a.a.V(strA2);
                    try {
                        if (p000a.a.f2556n == null) {
                            p000a.a.f2556n = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
                        }
                        p000a.a.f2556n.invoke(null, Long.valueOf(p000a.a.f2554k), strV2, Integer.valueOf(i4));
                    } catch (Exception e3) {
                        p000a.a.F("asyncTraceEnd", e3);
                    }
                }
                try {
                    t1.a.b("DartMessenger#handleMessageFromDart on " + str2);
                    e eVar2 = eVar;
                    ByteBuffer byteBuffer2 = byteBuffer;
                    try {
                        if (eVar2 != null) {
                            try {
                                try {
                                    eVar2.f2838a.g(byteBuffer2, new f(flutterJNI, i4));
                                } catch (Exception e4) {
                                    Log.e("DartMessenger", "Uncaught exception in binary message listener", e4);
                                    flutterJNI.invokePlatformMessageEmptyResponseCallback(i4);
                                }
                            } catch (Error e5) {
                                Thread threadCurrentThread = Thread.currentThread();
                                if (threadCurrentThread.getUncaughtExceptionHandler() == null) {
                                    throw e5;
                                }
                                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, e5);
                            }
                        } else {
                            flutterJNI.invokePlatformMessageEmptyResponseCallback(i4);
                        }
                        if (byteBuffer2 != null && byteBuffer2.isDirect()) {
                            byteBuffer2.limit(0);
                        }
                        Trace.endSection();
                        flutterJNI.cleanupMessageData(j3);
                    } catch (Throwable th) {
                        try {
                            Trace.endSection();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    flutterJNI.cleanupMessageData(j3);
                    throw th3;
                }
            }
        };
        if (cVar == null) {
            cVar = this.f2849q;
        }
        ((Handler) cVar.f1k).post(runnable);
    }

    public final void b(String str, p031l1.d dVar) {
        if (dVar == null) {
            synchronized (this.m) {
                this.f2844k.remove(str);
            }
            return;
        }
        synchronized (this.m) {
            try {
                this.f2844k.put(str, new e(dVar, null));
                List<d> list = (List) this.f2845l.remove(str);
                if (list == null) {
                    return;
                }
                for (d dVar2 : list) {
                    a(str, (e) this.f2844k.get(str), dVar2.f2835a, dVar2.f2836b, dVar2.f2837c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p031l1.f
    public final void e(String str, p031l1.d dVar) {
        b(str, dVar);
    }

    @Override // p031l1.f
    public final void g(String str, ByteBuffer byteBuffer, p031l1.e eVar) {
        t1.a.b("DartMessenger#send on " + str);
        try {
            int i2 = this.f2848p;
            this.f2848p = i2 + 1;
            if (eVar != null) {
                this.f2847o.put(Integer.valueOf(i2), eVar);
            }
            FlutterJNI flutterJNI = this.f2843j;
            if (byteBuffer == null) {
                flutterJNI.dispatchEmptyPlatformMessage(str, i2);
            } else {
                flutterJNI.dispatchPlatformMessage(str, byteBuffer, byteBuffer.position(), i2);
            }
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // p031l1.f
    public final void j(String str, ByteBuffer byteBuffer) {
        g(str, byteBuffer, null);
    }
}
