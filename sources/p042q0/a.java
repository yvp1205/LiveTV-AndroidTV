package p042q0;

import S0.I;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f4409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f4412d;

    public a(List list, long j2, long j3) {
        this.f4409a = I.j(list);
        this.f4410b = j2;
        this.f4411c = j3;
        long j4 = -9223372036854775807L;
        if (j2 != -9223372036854775807L && j3 != -9223372036854775807L) {
            j4 = j2 + j3;
        }
        this.f4412d = j4;
    }
}
