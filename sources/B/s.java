package B;

import T.H;
import T.I;
import java.io.EOFException;
import java.util.Arrays;
import java.util.Objects;
import p037o.C;
import p037o.C0135m;
import p037o.C0136n;
import p037o.InterfaceC0129g;

/* JADX INFO: loaded from: classes.dex */
public final class s implements I {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0136n f177f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0136n f178g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0136n f180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0136n f181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f183e;

    static {
        C0135m c0135m = new C0135m();
        c0135m.m = C.m("application/id3");
        f177f = new C0136n(c0135m);
        C0135m c0135m2 = new C0135m();
        c0135m2.m = C.m("application/x-emsg");
        f178g = new C0136n(c0135m2);
    }

    public s(I i2, int i3) {
        this.f179a = i2;
        if (i3 == 1) {
            this.f180b = f177f;
        } else {
            if (i3 != 3) {
                throw new IllegalArgumentException(z.h("Unknown metadataType: ", i3));
            }
            this.f180b = f178g;
        }
        this.f182d = new byte[0];
        this.f183e = 0;
    }

    @Override // T.I
    public final void a(C0136n c0136n) {
        this.f181c = c0136n;
        this.f179a.a(this.f180b);
    }

    @Override // T.I
    public final int b(InterfaceC0129g interfaceC0129g, int i2, boolean z2) throws EOFException {
        int i3 = this.f183e + i2;
        byte[] bArr = this.f182d;
        if (bArr.length < i3) {
            this.f182d = Arrays.copyOf(bArr, (i3 / 2) + i3);
        }
        int i4 = interfaceC0129g.read(this.f182d, this.f183e, i2);
        if (i4 != -1) {
            this.f183e += i4;
            return i4;
        }
        if (z2) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // T.I
    public final void c(p044r.o oVar, int i2, int i3) {
        int i4 = this.f183e + i2;
        byte[] bArr = this.f182d;
        if (bArr.length < i4) {
            this.f182d = Arrays.copyOf(bArr, (i4 / 2) + i4);
        }
        oVar.f(this.f182d, this.f183e, i2);
        this.f183e += i2;
    }

    @Override // T.I
    public final void d(long j2, int i2, int i3, int i4, H h2) {
        this.f181c.getClass();
        int i5 = this.f183e - i4;
        p044r.o oVar = new p044r.o(Arrays.copyOfRange(this.f182d, i5 - i3, i5));
        byte[] bArr = this.f182d;
        System.arraycopy(bArr, i5, bArr, 0, i4);
        this.f183e = i4;
        String str = this.f181c.f4139n;
        C0136n c0136n = this.f180b;
        String str2 = c0136n.f4139n;
        String str3 = c0136n.f4139n;
        if (!Objects.equals(str, str2)) {
            if (!"application/x-emsg".equals(this.f181c.f4139n)) {
                p044r.k.w("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.f181c.f4139n);
                return;
            }
            p011e0.a aVarY = p008d0.b.Y(oVar);
            C0136n c0136nA = aVarY.a();
            if (c0136nA == null || !Objects.equals(str3, c0136nA.f4139n)) {
                p044r.k.w("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + aVarY.a());
                return;
            }
            byte[] bArrB = aVarY.b();
            bArrB.getClass();
            oVar = new p044r.o(bArrB);
        }
        int iA = oVar.a();
        I i6 = this.f179a;
        i6.c(oVar, iA, 0);
        i6.d(j2, i2, iA, 0, h2);
    }
}
