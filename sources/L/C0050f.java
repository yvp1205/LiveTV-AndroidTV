package L;

import java.io.IOException;

/* JADX INFO: renamed from: L.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0050f extends IOException {
    public C0050f(int i2) {
        this(i2, -9223372036854775807L, -9223372036854775807L);
    }

    public C0050f(int i2, long j2, long j3) {
        String str;
        StringBuilder sb = new StringBuilder("Illegal clipping: ");
        if (i2 != 0) {
            if (i2 == 1) {
                str = "not seekable to start";
            } else if (i2 != 2) {
                str = "unknown";
            } else {
                p044r.k.g((j2 == -9223372036854775807L || j3 == -9223372036854775807L) ? false : true);
                str = "start exceeds end. Start time: " + j2 + ", End time: " + j3;
            }
        } else {
            str = "invalid period count";
        }
        sb.append(str);
        super(sb.toString());
    }
}
