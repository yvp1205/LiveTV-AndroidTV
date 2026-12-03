package p030l0;

import T.p;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long[] f3648d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f3649a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3651c;

    public static long a(int i2, boolean z2, byte[] bArr) {
        long j2 = ((long) bArr[0]) & 255;
        if (z2) {
            j2 &= ~f3648d[i2 - 1];
        }
        for (int i3 = 1; i3 < i2; i3++) {
            j2 = (j2 << 8) | (((long) bArr[i3]) & 255);
        }
        return j2;
    }

    public final long b(p pVar, boolean z2, boolean z3, int i2) {
        int i3;
        int i4 = this.f3650b;
        byte[] bArr = this.f3649a;
        if (i4 == 0) {
            if (!pVar.g(bArr, 0, 1, z2)) {
                return -1L;
            }
            int i5 = bArr[0] & 255;
            int i6 = 0;
            while (true) {
                if (i6 >= 8) {
                    i3 = -1;
                    break;
                }
                if ((f3648d[i6] & ((long) i5)) != 0) {
                    i3 = i6 + 1;
                    break;
                }
                i6++;
            }
            this.f3651c = i3;
            if (i3 == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f3650b = 1;
        }
        int i7 = this.f3651c;
        if (i7 > i2) {
            this.f3650b = 0;
            return -2L;
        }
        if (i7 != 1) {
            pVar.readFully(bArr, 1, i7 - 1);
        }
        this.f3650b = 0;
        return a(this.f3651c, z3, bArr);
    }
}
