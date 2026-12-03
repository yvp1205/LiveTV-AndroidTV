package p060z0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f6016e = {0, 0, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f6020d;

    public final void a(byte[] bArr, int i2, int i3) {
        if (this.f6017a) {
            int i4 = i3 - i2;
            byte[] bArr2 = this.f6020d;
            int length = bArr2.length;
            int i5 = this.f6018b + i4;
            if (length < i5) {
                this.f6020d = Arrays.copyOf(bArr2, i5 * 2);
            }
            System.arraycopy(bArr, i2, this.f6020d, this.f6018b, i4);
            this.f6018b += i4;
        }
    }
}
