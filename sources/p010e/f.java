package p010e;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f2876d;

    public f() {
        int iHighestOneBit = Integer.bitCount(8) != 1 ? Integer.highestOneBit(7) << 1 : 8;
        this.f2875c = iHighestOneBit - 1;
        this.f2876d = new int[iHighestOneBit];
    }

    public void a(int i2) {
        int[] iArr = (int[]) this.f2876d;
        int i3 = this.f2874b;
        iArr[i3] = i2;
        int i4 = this.f2875c & (i3 + 1);
        this.f2874b = i4;
        int i5 = this.f2873a;
        if (i4 == i5) {
            int length = iArr.length;
            int i6 = length - i5;
            int i7 = length << 1;
            if (i7 < 0) {
                throw new RuntimeException("Max array capacity exceeded");
            }
            int[] iArr2 = new int[i7];
            System.arraycopy(iArr, i5, iArr2, 0, i6);
            System.arraycopy((int[]) this.f2876d, 0, iArr2, i6, this.f2873a);
            this.f2876d = iArr2;
            this.f2873a = 0;
            this.f2874b = length;
            this.f2875c = i7 - 1;
        }
    }

    public long b() {
        int i2 = this.f2874b;
        if (i2 == 0) {
            throw new NoSuchElementException();
        }
        long[] jArr = (long[]) this.f2876d;
        int i3 = this.f2873a;
        long j2 = jArr[i3];
        this.f2873a = this.f2875c & (i3 + 1);
        this.f2874b = i2 - 1;
        return j2;
    }
}
