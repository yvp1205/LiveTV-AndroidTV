package p043q1;

import B.z;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f4480a;

    public void a(int i2, int i3, long j2, int i4) {
        HashMap map = new HashMap();
        map.put("event", "initialized");
        z.l(i2, map, "width", i3, "height");
        map.put("duration", Long.valueOf(j2));
        if (i4 != 0) {
            map.put("rotationCorrection", Integer.valueOf(i4));
        }
        this.f4480a.c(map);
    }
}
