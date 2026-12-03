package p052v;

import java.util.Arrays;
import p044r.k;

/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f4991e;

    public G(int i2) {
        this.f4987a = i2;
        byte[] bArr = new byte[131];
        this.f4991e = bArr;
        bArr[2] = 1;
    }

    public void a(byte[] bArr, int i2, int i3) {
        if (this.f4988b) {
            int i4 = i3 - i2;
            byte[] bArr2 = (byte[]) this.f4991e;
            int length = bArr2.length;
            int i5 = this.f4990d;
            if (length < i5 + i4) {
                this.f4991e = Arrays.copyOf(bArr2, (i5 + i4) * 2);
            }
            System.arraycopy(bArr, i2, (byte[]) this.f4991e, this.f4990d, i4);
            this.f4990d += i4;
        }
    }

    public boolean b(int i2) {
        if (!this.f4988b) {
            return false;
        }
        this.f4990d -= i2;
        this.f4988b = false;
        this.f4989c = true;
        return true;
    }

    public void c(int i2) {
        this.f4988b |= i2 > 0;
        this.f4987a += i2;
    }

    public void d() {
        this.f4988b = false;
        this.f4989c = false;
    }

    public void e(int i2) {
        k.g(!this.f4988b);
        boolean z2 = i2 == this.f4987a;
        this.f4988b = z2;
        if (z2) {
            this.f4990d = 3;
            this.f4989c = false;
        }
    }

    public G(b0 b0Var) {
        this.f4991e = b0Var;
    }
}
