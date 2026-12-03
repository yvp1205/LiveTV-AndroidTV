package p030l0;

import T.p;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f3532a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f3533b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f3534c = new e();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p012e1.b f3535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f3538g;

    public final long a(p pVar, int i2) {
        byte[] bArr = this.f3532a;
        pVar.readFully(bArr, 0, i2);
        long j2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j2 = (j2 << 8) | ((long) (bArr[i3] & 255));
        }
        return j2;
    }
}
