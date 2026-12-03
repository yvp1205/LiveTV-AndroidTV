package p055x;

import java.nio.ByteBuffer;
import p040p.b;
import p040p.c;
import p040p.e;

/* JADX INFO: loaded from: classes.dex */
public final class o extends e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f5544i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f5545j;

    @Override // p040p.d
    public final void f(ByteBuffer byteBuffer) {
        int[] iArr = this.f5545j;
        iArr.getClass();
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferK = k(((iLimit - iPosition) / this.f4296b.f4294d) * this.f4297c.f4294d);
        while (iPosition < iLimit) {
            for (int i2 : iArr) {
                byteBufferK.putShort(byteBuffer.getShort((i2 * 2) + iPosition));
            }
            iPosition += this.f4296b.f4294d;
        }
        byteBuffer.position(iLimit);
        byteBufferK.flip();
    }

    @Override // p040p.e
    public final b g(b bVar) throws c {
        int[] iArr = this.f5544i;
        if (iArr == null) {
            return b.f4290e;
        }
        int i2 = bVar.f4293c;
        int i3 = bVar.f4292b;
        if (i2 != 2) {
            throw new c(bVar);
        }
        boolean z2 = i3 != iArr.length;
        int i4 = 0;
        while (i4 < iArr.length) {
            int i5 = iArr[i4];
            if (i5 >= i3) {
                throw new c(bVar);
            }
            z2 |= i5 != i4;
            i4++;
        }
        return z2 ? new b(bVar.f4291a, iArr.length, 2) : b.f4290e;
    }

    @Override // p040p.e
    public final void h() {
        this.f5545j = this.f5544i;
    }

    @Override // p040p.e
    public final void j() {
        this.f5545j = null;
        this.f5544i = null;
    }
}
