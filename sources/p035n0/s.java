package p035n0;

import T.H;
import p044r.k;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f3914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final H f3916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f3918e;

    public s(boolean z2, String str, int i2, byte[] bArr, int i3, int i4, byte[] bArr2) {
        byte b2 = 0;
        int i5 = 1;
        k.c((i2 == 0) ^ (bArr2 == null));
        this.f3914a = z2;
        this.f3915b = str;
        this.f3917d = i2;
        this.f3918e = bArr2;
        if (str != null) {
            switch (str.hashCode()) {
                case 3046605:
                    if (!str.equals("cbc1")) {
                        b2 = -1;
                    }
                    break;
                case 3046671:
                    b2 = !str.equals("cbcs") ? (byte) -1 : (byte) 1;
                    break;
                case 3049879:
                    b2 = !str.equals("cenc") ? (byte) -1 : (byte) 2;
                    break;
                case 3049895:
                    b2 = !str.equals("cens") ? (byte) -1 : (byte) 3;
                    break;
                default:
                    b2 = -1;
                    break;
            }
            switch (b2) {
                case 0:
                case 1:
                    i5 = 2;
                    break;
                case 2:
                case 3:
                    break;
                default:
                    k.w("TrackEncryptionBox", "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
                    break;
            }
        }
        this.f3916c = new H(i5, i3, i4, bArr);
    }
}
