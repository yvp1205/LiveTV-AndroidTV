package p060z0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f6037f = {0, 0, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f6042e;

    public final void a(byte[] bArr, int i2, int i3) {
        if (this.f6038a) {
            int i4 = i3 - i2;
            byte[] bArr2 = this.f6042e;
            int length = bArr2.length;
            int i5 = this.f6040c + i4;
            if (length < i5) {
                this.f6042e = Arrays.copyOf(bArr2, i5 * 2);
            }
            System.arraycopy(bArr, i2, this.f6042e, this.f6040c, i4);
            this.f6040c += i4;
        }
    }
}
