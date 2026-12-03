package Q1;

import P1.AbstractC0070a;
import P1.y;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f1951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f1952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f1953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f1954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f1955e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f1956f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i f1957g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i f1958h;

    static {
        String property;
        int i2 = y.f1915a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f1951a = property;
        f1952b = AbstractC0070a.h("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i3 = y.f1915a;
        if (i3 < 2) {
            i3 = 2;
        }
        f1953c = AbstractC0070a.i(i3, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        f1954d = AbstractC0070a.i(2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        f1955e = TimeUnit.SECONDS.toNanos(AbstractC0070a.h("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f1956f = f.f1945a;
        f1957g = new i(0);
        f1958h = new i(1);
    }
}
