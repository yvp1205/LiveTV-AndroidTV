package L;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: L.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0064u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicLong f1436b = new AtomicLong();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1437a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0064u(p048t.k kVar) {
        this(0L);
        Uri uri = kVar.f4805a;
        Map map = Collections.EMPTY_MAP;
    }

    public C0064u(long j2) {
        this.f1437a = j2;
    }
}
