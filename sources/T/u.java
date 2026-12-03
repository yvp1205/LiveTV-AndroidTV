package T;

import java.util.Collections;
import p037o.C0135m;
import p037o.C0136n;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2394h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2395i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f2396j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C.d f2397k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p037o.B f2398l;

    public u(byte[] bArr, int i2) {
        K k2 = new K(bArr, bArr.length);
        k2.q(i2 * 8);
        this.f2387a = k2.i(16);
        this.f2388b = k2.i(16);
        this.f2389c = k2.i(24);
        this.f2390d = k2.i(24);
        int i3 = k2.i(20);
        this.f2391e = i3;
        this.f2392f = d(i3);
        this.f2393g = k2.i(3) + 1;
        int i4 = k2.i(5) + 1;
        this.f2394h = i4;
        this.f2395i = a(i4);
        this.f2396j = k2.k(36);
        this.f2397k = null;
        this.f2398l = null;
    }

    public static int a(int i2) {
        if (i2 == 8) {
            return 1;
        }
        if (i2 == 12) {
            return 2;
        }
        if (i2 == 16) {
            return 4;
        }
        if (i2 != 20) {
            return i2 != 24 ? -1 : 6;
        }
        return 5;
    }

    public static int d(int i2) {
        switch (i2) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public final long b() {
        long j2 = this.f2396j;
        if (j2 == 0) {
            return -9223372036854775807L;
        }
        return (j2 * 1000000) / ((long) this.f2391e);
    }

    public final C0136n c(byte[] bArr, p037o.B b2) {
        bArr[4] = -128;
        int i2 = this.f2390d;
        if (i2 <= 0) {
            i2 = -1;
        }
        p037o.B b3 = this.f2398l;
        if (b3 != null) {
            b2 = b3.e(b2);
        }
        C0135m c0135m = new C0135m();
        c0135m.m = p037o.C.m("audio/flac");
        c0135m.f4101n = i2;
        c0135m.f4079B = this.f2393g;
        c0135m.f4080C = this.f2391e;
        c0135m.f4081D = p044r.w.y(this.f2394h);
        c0135m.f4103p = Collections.singletonList(bArr);
        c0135m.f4099k = b2;
        return new C0136n(c0135m);
    }

    public u(int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j2, C.d dVar, p037o.B b2) {
        this.f2387a = i2;
        this.f2388b = i3;
        this.f2389c = i4;
        this.f2390d = i5;
        this.f2391e = i6;
        this.f2392f = d(i6);
        this.f2393g = i7;
        this.f2394h = i8;
        this.f2395i = a(i8);
        this.f2396j = j2;
        this.f2397k = dVar;
        this.f2398l = b2;
    }
}
