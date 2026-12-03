package p040p;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class g implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f4326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f4327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f4328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f4329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b f4330g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f4331h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4332i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f f4333j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ByteBuffer f4334k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ShortBuffer f4335l;
    public ByteBuffer m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f4336n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f4337o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4338p;

    @Override // p040p.d
    public final boolean a() {
        if (this.f4329f.f4291a != -1) {
            return Math.abs(this.f4326c - 1.0f) >= 1.0E-4f || Math.abs(this.f4327d - 1.0f) >= 1.0E-4f || this.f4329f.f4291a != this.f4328e.f4291a;
        }
        return false;
    }

    @Override // p040p.d
    public final b b(b bVar) throws c {
        if (bVar.f4293c != 2) {
            throw new c(bVar);
        }
        int i2 = this.f4325b;
        if (i2 == -1) {
            i2 = bVar.f4291a;
        }
        this.f4328e = bVar;
        b bVar2 = new b(i2, bVar.f4292b, 2);
        this.f4329f = bVar2;
        this.f4332i = true;
        return bVar2;
    }

    @Override // p040p.d
    public final ByteBuffer c() {
        f fVar = this.f4333j;
        if (fVar != null) {
            int i2 = fVar.f4304b;
            int i3 = fVar.m * i2 * 2;
            if (i3 > 0) {
                if (this.f4334k.capacity() < i3) {
                    ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i3).order(ByteOrder.nativeOrder());
                    this.f4334k = byteBufferOrder;
                    this.f4335l = byteBufferOrder.asShortBuffer();
                } else {
                    this.f4334k.clear();
                    this.f4335l.clear();
                }
                ShortBuffer shortBuffer = this.f4335l;
                int iMin = Math.min(shortBuffer.remaining() / i2, fVar.m);
                int i4 = iMin * i2;
                shortBuffer.put(fVar.f4314l, 0, i4);
                int i5 = fVar.m - iMin;
                fVar.m = i5;
                short[] sArr = fVar.f4314l;
                System.arraycopy(sArr, i4, sArr, 0, i5 * i2);
                this.f4337o += (long) i3;
                this.f4334k.limit(i3);
                this.m = this.f4334k;
            }
        }
        ByteBuffer byteBuffer = this.m;
        this.m = d.f4295a;
        return byteBuffer;
    }

    @Override // p040p.d
    public final void d() {
        f fVar = this.f4333j;
        if (fVar != null) {
            int i2 = fVar.f4313k;
            float f2 = fVar.f4305c;
            float f3 = fVar.f4306d;
            double d2 = f2 / f3;
            double d3 = fVar.f4307e * f3;
            int i3 = fVar.f4319r;
            int i4 = fVar.m + ((int) ((((((((double) (i2 - i3)) / d2) + ((double) i3)) + fVar.f4324w) + ((double) fVar.f4316o)) / d3) + 0.5d));
            fVar.f4324w = 0.0d;
            short[] sArr = fVar.f4312j;
            int i5 = fVar.f4310h * 2;
            fVar.f4312j = fVar.c(sArr, i2, i5 + i2);
            int i6 = 0;
            while (true) {
                int i7 = fVar.f4304b;
                if (i6 >= i5 * i7) {
                    break;
                }
                fVar.f4312j[(i7 * i2) + i6] = 0;
                i6++;
            }
            fVar.f4313k = i5 + fVar.f4313k;
            fVar.f();
            if (fVar.m > i4) {
                fVar.m = i4;
            }
            fVar.f4313k = 0;
            fVar.f4319r = 0;
            fVar.f4316o = 0;
        }
        this.f4338p = true;
    }

    @Override // p040p.d
    public final boolean e() {
        if (!this.f4338p) {
            return false;
        }
        f fVar = this.f4333j;
        return fVar == null || (fVar.m * fVar.f4304b) * 2 == 0;
    }

    @Override // p040p.d
    public final void f(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            f fVar = this.f4333j;
            fVar.getClass();
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.f4336n += (long) iRemaining;
            int iRemaining2 = shortBufferAsShortBuffer.remaining();
            int i2 = fVar.f4304b;
            int i3 = iRemaining2 / i2;
            short[] sArrC = fVar.c(fVar.f4312j, fVar.f4313k, i3);
            fVar.f4312j = sArrC;
            shortBufferAsShortBuffer.get(sArrC, fVar.f4313k * i2, ((i3 * i2) * 2) / 2);
            fVar.f4313k += i3;
            fVar.f();
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // p040p.d
    public final void flush() {
        if (a()) {
            b bVar = this.f4328e;
            this.f4330g = bVar;
            b bVar2 = this.f4329f;
            this.f4331h = bVar2;
            if (this.f4332i) {
                this.f4333j = new f(bVar.f4291a, bVar.f4292b, this.f4326c, this.f4327d, bVar2.f4291a);
            } else {
                f fVar = this.f4333j;
                if (fVar != null) {
                    fVar.f4313k = 0;
                    fVar.m = 0;
                    fVar.f4316o = 0;
                    fVar.f4317p = 0;
                    fVar.f4318q = 0;
                    fVar.f4319r = 0;
                    fVar.f4320s = 0;
                    fVar.f4321t = 0;
                    fVar.f4322u = 0;
                    fVar.f4323v = 0;
                    fVar.f4324w = 0.0d;
                }
            }
        }
        this.m = d.f4295a;
        this.f4336n = 0L;
        this.f4337o = 0L;
        this.f4338p = false;
    }

    @Override // p040p.d
    public final void reset() {
        this.f4326c = 1.0f;
        this.f4327d = 1.0f;
        b bVar = b.f4290e;
        this.f4328e = bVar;
        this.f4329f = bVar;
        this.f4330g = bVar;
        this.f4331h = bVar;
        ByteBuffer byteBuffer = d.f4295a;
        this.f4334k = byteBuffer;
        this.f4335l = byteBuffer.asShortBuffer();
        this.m = byteBuffer;
        this.f4325b = -1;
        this.f4332i = false;
        this.f4333j = null;
        this.f4336n = 0L;
        this.f4337o = 0L;
        this.f4338p = false;
    }
}
