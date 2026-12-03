package E;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class i extends p050u.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f516s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f517t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f518u;

    @Override // p050u.f
    public final void h() {
        super.h();
        this.f517t = 0;
    }

    public final boolean l(p050u.f fVar) {
        ByteBuffer byteBuffer;
        p044r.k.c(!fVar.g(1073741824));
        p044r.k.c(!fVar.g(268435456));
        p044r.k.c(!fVar.g(4));
        if (m()) {
            if (this.f517t >= this.f518u) {
                return false;
            }
            ByteBuffer byteBuffer2 = fVar.f4874n;
            if (byteBuffer2 != null && (byteBuffer = this.f4874n) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i2 = this.f517t;
        this.f517t = i2 + 1;
        if (i2 == 0) {
            this.f4876p = fVar.f4876p;
            if (fVar.g(1)) {
                this.f4657k = 1;
            }
        }
        ByteBuffer byteBuffer3 = fVar.f4874n;
        if (byteBuffer3 != null) {
            j(byteBuffer3.remaining());
            this.f4874n.put(byteBuffer3);
        }
        this.f516s = fVar.f4876p;
        return true;
    }

    public final boolean m() {
        return this.f517t > 0;
    }
}
