package E;

import L.c0;
import T.AbstractC0099b;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Trace;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import p037o.AbstractC0127e;
import p037o.C0135m;
import p037o.C0136n;
import p052v.AbstractC0154f;
import p052v.C0155g;
import p052v.C0156h;
import p052v.C0161m;
import p052v.E;

/* JADX INFO: loaded from: classes.dex */
public abstract class v extends AbstractC0154f {

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public static final byte[] f546K0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final m f547A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public long f548A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final k f549B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public boolean f550B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final float f551C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public boolean f552C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final p050u.f f553D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public boolean f554D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final p050u.f f555E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public boolean f556E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final p050u.f f557F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public C0161m f558F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final i f559G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public C0155g f560G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final MediaCodec.BufferInfo f561H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public u f562H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final ArrayDeque f563I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public long f564I0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final p055x.z f565J;
    public boolean J0;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public C0136n f566K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public C0136n f567L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public A.c f568M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public A.c f569N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public E f570O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public MediaCrypto f571P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final long f572Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public float f573R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public float f574S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public n f575T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public C0136n f576U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public MediaFormat f577V;
    public boolean W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public float f578X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public ArrayDeque f579Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public t f580Z;
    public q a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f581b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f582c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f583d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f584e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f585f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f586g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f587h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public long f588i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f589j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f590k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f591l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public ByteBuffer f592m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f593n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f594o0;
    public boolean p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public boolean f595q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f596r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f597s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f598t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f599u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f600v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public boolean f601w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public boolean f602x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f603y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public long f604z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(int i2, m mVar, float f2) {
        super(i2);
        k kVar = k.f521k;
        this.f547A = mVar;
        this.f549B = kVar;
        this.f551C = f2;
        this.f553D = new p050u.f(0);
        this.f555E = new p050u.f(0);
        this.f557F = new p050u.f(2);
        i iVar = new i(2);
        iVar.f518u = 32;
        this.f559G = iVar;
        this.f561H = new MediaCodec.BufferInfo();
        this.f573R = 1.0f;
        this.f574S = 1.0f;
        this.f572Q = -9223372036854775807L;
        this.f563I = new ArrayDeque();
        this.f562H0 = u.f541e;
        iVar.j(0);
        iVar.f4874n.order(ByteOrder.nativeOrder());
        p055x.z zVar = new p055x.z();
        zVar.f5647a = p040p.d.f4295a;
        zVar.f5649c = 0;
        zVar.f5648b = 2;
        this.f565J = zVar;
        this.f578X = -1.0f;
        this.f581b0 = 0;
        this.f598t0 = 0;
        this.f590k0 = -1;
        this.f591l0 = -1;
        this.f589j0 = -9223372036854775807L;
        this.f604z0 = -9223372036854775807L;
        this.f548A0 = -9223372036854775807L;
        this.f564I0 = -9223372036854775807L;
        this.f588i0 = -9223372036854775807L;
        this.f599u0 = 0;
        this.f600v0 = 0;
        this.f560G0 = new C0155g();
    }

    @Override // p052v.AbstractC0154f
    public void A(float f2, float f3) throws C0161m {
        this.f573R = f2;
        this.f574S = f3;
        u0(this.f576U);
    }

    @Override // p052v.AbstractC0154f
    public final int B(C0136n c0136n) throws C0161m {
        try {
            return t0(this.f549B, c0136n);
        } catch (z e2) {
            throw g(e2, c0136n, false, 4002);
        }
    }

    @Override // p052v.AbstractC0154f
    public final int C() {
        return 8;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0311  */
    /* JADX WARN: Code duplicated, block: B:122:0x0319 A[LOOP:0: B:25:0x008e->B:122:0x0319, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:141:0x0317 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r24v0, types: [E.v, v.f] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [int] */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v22, types: [int] */
    /* JADX WARN: Type inference failed for: r5v34, types: [java.util.List] */
    public final boolean D(long j2, long j3) throws C0161m {
        i iVar;
        ?? r4;
        p044r.k.g(!this.f552C0);
        i iVar2 = this.f559G;
        if (iVar2.m()) {
            ByteBuffer byteBuffer = iVar2.f4874n;
            int i2 = this.f591l0;
            int i3 = iVar2.f517t;
            long j4 = iVar2.f4876p;
            boolean zU = U(this.f5184u, iVar2.f516s);
            boolean zG = iVar2.g(4);
            C0136n c0136n = this.f567L;
            c0136n.getClass();
            iVar = iVar2;
            if (i0(j2, j3, null, byteBuffer, i2, 0, i3, j4, zU, zG, c0136n)) {
                d0(iVar.f516s);
                iVar.h();
            }
        }
        iVar = iVar2;
        if (this.f550B0) {
            this.f552C0 = true;
            return false;
        }
        ?? r2 = 0;
        boolean z2 = this.f595q0;
        p050u.f fVar = this.f557F;
        if (z2) {
            p044r.k.g(iVar.l(fVar));
            this.f595q0 = false;
        }
        if (this.f596r0) {
            if (iVar.m()) {
                return true;
            }
            G();
            this.f596r0 = false;
            V();
            if (!this.p0) {
                return false;
            }
        }
        p044r.k.g(!this.f550B0);
        p031l1.n nVar = this.f5176l;
        nVar.j();
        fVar.h();
        while (true) {
            fVar.h();
            int iW = w(nVar, fVar, r2);
            if (iW == -5) {
                a0(nVar);
            } else if (iW != -4) {
                if (iW != -3) {
                    throw new IllegalStateException();
                }
                if (k()) {
                    this.f548A0 = this.f604z0;
                }
            } else if (fVar.g(4)) {
                this.f550B0 = true;
                this.f548A0 = this.f604z0;
            } else {
                this.f604z0 = Math.max(this.f604z0, fVar.f4876p);
                if (k() || this.f555E.g(536870912)) {
                    this.f548A0 = this.f604z0;
                }
                byte[] bArr = null;
                if (this.f554D0) {
                    C0136n c0136n2 = this.f566K;
                    c0136n2.getClass();
                    this.f567L = c0136n2;
                    if (Objects.equals(c0136n2.f4139n, "audio/opus") && !this.f567L.f4142q.isEmpty()) {
                        byte[] bArr2 = (byte[]) this.f567L.f4142q.get(r2);
                        int i4 = (bArr2[10] & 255) | ((bArr2[11] & 255) << 8);
                        C0136n c0136n3 = this.f567L;
                        c0136n3.getClass();
                        C0135m c0135mA = c0136n3.a();
                        c0135mA.f4082E = i4;
                        this.f567L = new C0136n(c0135mA);
                    }
                    b0(this.f567L, null);
                    this.f554D0 = r2;
                }
                fVar.k();
                C0136n c0136n4 = this.f567L;
                if (c0136n4 != null && Objects.equals(c0136n4.f4139n, "audio/opus")) {
                    if (fVar.g(268435456)) {
                        fVar.f4873l = this.f567L;
                        S(fVar);
                    }
                    if (this.f5184u - fVar.f4876p <= 80000) {
                        C0136n c0136n5 = this.f567L;
                        c0136n5.getClass();
                        ?? r5 = c0136n5.f4142q;
                        p055x.z zVar = this.f565J;
                        zVar.getClass();
                        fVar.f4874n.getClass();
                        if (fVar.f4874n.limit() - fVar.f4874n.position() != 0) {
                            if (zVar.f5648b == 2 && (r5.size() == 1 || r5.size() == 3)) {
                                bArr = (byte[]) r5.get(r2);
                            }
                            ByteBuffer byteBuffer2 = fVar.f4874n;
                            int iPosition = byteBuffer2.position();
                            int iLimit = byteBuffer2.limit();
                            int i5 = iLimit - iPosition;
                            int i6 = (i5 + 255) / 255;
                            int i7 = i6 + 27 + i5;
                            if (zVar.f5648b == 2) {
                                int length = bArr != null ? bArr.length + 28 : 47;
                                i7 = (length == true ? 1 : 0) + 44 + i7;
                                r4 = length;
                            } else {
                                r4 = r2;
                            }
                            int i8 = i7;
                            if (zVar.f5647a.capacity() < i8) {
                                zVar.f5647a = ByteBuffer.allocate(i8).order(ByteOrder.LITTLE_ENDIAN);
                            } else {
                                zVar.f5647a.clear();
                            }
                            ByteBuffer byteBuffer3 = zVar.f5647a;
                            if (zVar.f5648b == 2) {
                                if (bArr != null) {
                                    p055x.z.a(byteBuffer3, 0L, 0, 1, true);
                                    long length2 = bArr.length;
                                    p000a.a.c((length2 >> 8) == 0, "out of range: %s", length2);
                                    byteBuffer3.put((byte) length2);
                                    byteBuffer3.put(bArr);
                                    byteBuffer3.putInt(22, p044r.w.l(byteBuffer3.arrayOffset(), bArr.length + 28, 0, byteBuffer3.array()));
                                    byteBuffer3.position(bArr.length + 28);
                                } else {
                                    byteBuffer3.put(p055x.z.f5645d);
                                }
                                byteBuffer3.put(p055x.z.f5646e);
                            } else {
                                iLimit = iLimit;
                            }
                            int iL = zVar.f5649c + ((int) ((AbstractC0099b.l(byteBuffer2.get(0), byteBuffer2.limit() > 1 ? byteBuffer2.get(1) : (byte) 0) * 48000) / 1000000));
                            zVar.f5649c = iL;
                            p055x.z.a(byteBuffer3, iL, zVar.f5648b, i6, false);
                            for (int i9 = 0; i9 < i6; i9++) {
                                if (i5 >= 255) {
                                    byteBuffer3.put((byte) -1);
                                    i5 -= 255;
                                } else {
                                    byteBuffer3.put((byte) i5);
                                    i5 = 0;
                                }
                            }
                            int i10 = iLimit;
                            while (iPosition < i10) {
                                byteBuffer3.put(byteBuffer2.get(iPosition));
                                iPosition++;
                            }
                            byteBuffer2.position(byteBuffer2.limit());
                            byteBuffer3.flip();
                            if (zVar.f5648b == 2) {
                                byteBuffer3.putInt(r4 + 66, p044r.w.l(byteBuffer3.arrayOffset() + r4 + 44, byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                            } else {
                                byteBuffer3.putInt(22, p044r.w.l(byteBuffer3.arrayOffset(), byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                            }
                            zVar.f5648b++;
                            zVar.f5647a = byteBuffer3;
                            fVar.h();
                            fVar.j(zVar.f5647a.remaining());
                            fVar.f4874n.put(zVar.f5647a);
                            fVar.k();
                        }
                    }
                }
                if (iVar.m()) {
                    long j5 = this.f5184u;
                    if (U(j5, iVar.f516s) == U(j5, fVar.f4876p)) {
                        if (!iVar.l(fVar)) {
                            r2 = 0;
                        }
                    }
                } else if (!iVar.l(fVar)) {
                    r2 = 0;
                }
                this.f595q0 = true;
            }
            if (iVar.m()) {
                iVar.k();
            }
            return iVar.m() || this.f550B0 || this.f596r0;
        }
    }

    public abstract C0156h E(q qVar, C0136n c0136n, C0136n c0136n2);

    public p F(IllegalStateException illegalStateException, q qVar) {
        return new p(illegalStateException, qVar);
    }

    public final void G() {
        this.f596r0 = false;
        this.f559G.h();
        this.f557F.h();
        this.f595q0 = false;
        this.p0 = false;
        p055x.z zVar = this.f565J;
        zVar.getClass();
        zVar.f5647a = p040p.d.f4295a;
        zVar.f5649c = 0;
        zVar.f5648b = 2;
    }

    public final boolean H() throws C0161m {
        if (!this.f601w0) {
            v0();
            return true;
        }
        this.f599u0 = 1;
        if (this.f583d0) {
            this.f600v0 = 3;
            return false;
        }
        this.f600v0 = 2;
        return true;
    }

    public final boolean I(long j2, long j3) throws C0161m {
        boolean z2;
        MediaCodec.BufferInfo bufferInfo;
        boolean zI0;
        int iD;
        n nVar = this.f575T;
        nVar.getClass();
        int i2 = this.f591l0;
        MediaCodec.BufferInfo bufferInfo2 = this.f561H;
        if (i2 < 0) {
            if (this.f584e0 && this.f602x0) {
                try {
                    iD = nVar.d(bufferInfo2);
                } catch (IllegalStateException unused) {
                    h0();
                    if (this.f552C0) {
                        k0();
                    }
                }
            } else {
                iD = nVar.d(bufferInfo2);
            }
            if (iD < 0) {
                if (iD == -2) {
                    this.f603y0 = true;
                    n nVar2 = this.f575T;
                    nVar2.getClass();
                    MediaFormat mediaFormatX = nVar2.x();
                    if (this.f581b0 != 0 && mediaFormatX.getInteger("width") == 32 && mediaFormatX.getInteger("height") == 32) {
                        this.f586g0 = true;
                        return true;
                    }
                    this.f577V = mediaFormatX;
                    this.W = true;
                    return true;
                }
                if (this.f587h0 && (this.f550B0 || this.f599u0 == 2)) {
                    h0();
                }
                long j4 = this.f588i0;
                if (j4 != -9223372036854775807L) {
                    long j5 = j4 + 100;
                    this.f5179p.getClass();
                    if (j5 < System.currentTimeMillis()) {
                        h0();
                        return false;
                    }
                }
                return false;
            }
            if (this.f586g0) {
                this.f586g0 = false;
                nVar.f(iD);
                return true;
            }
            if (bufferInfo2.size == 0 && (bufferInfo2.flags & 4) != 0) {
                h0();
                return false;
            }
            this.f591l0 = iD;
            ByteBuffer byteBufferD = nVar.D(iD);
            this.f592m0 = byteBufferD;
            if (byteBufferD != null) {
                byteBufferD.position(bufferInfo2.offset);
                this.f592m0.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            long j6 = bufferInfo2.presentationTimeUs;
            this.f593n0 = j6 < this.f5184u;
            long j7 = this.f548A0;
            this.f594o0 = j7 != -9223372036854775807L && j7 <= j6;
            w0(j6);
        }
        if (this.f584e0 && this.f602x0) {
            try {
                ByteBuffer byteBuffer = this.f592m0;
                int i3 = this.f591l0;
                int i4 = bufferInfo2.flags;
                long j8 = bufferInfo2.presentationTimeUs;
                boolean z3 = this.f593n0;
                boolean z4 = this.f594o0;
                C0136n c0136n = this.f567L;
                c0136n.getClass();
                z2 = false;
                bufferInfo = bufferInfo2;
                try {
                    zI0 = i0(j2, j3, nVar, byteBuffer, i3, i4, 1, j8, z3, z4, c0136n);
                } catch (IllegalStateException unused2) {
                    h0();
                    if (!this.f552C0) {
                        return z2;
                    }
                    k0();
                    return z2;
                }
            } catch (IllegalStateException unused3) {
                z2 = false;
            }
        } else {
            z2 = false;
            bufferInfo = bufferInfo2;
            ByteBuffer byteBuffer2 = this.f592m0;
            int i5 = this.f591l0;
            int i6 = bufferInfo.flags;
            long j9 = bufferInfo.presentationTimeUs;
            boolean z5 = this.f593n0;
            boolean z6 = this.f594o0;
            C0136n c0136n2 = this.f567L;
            c0136n2.getClass();
            zI0 = i0(j2, j3, nVar, byteBuffer2, i5, i6, 1, j9, z5, z6, c0136n2);
        }
        if (!zI0) {
            return z2;
        }
        d0(bufferInfo.presentationTimeUs);
        boolean z7 = (bufferInfo.flags & 4) != 0 ? true : z2;
        if (!z7 && this.f602x0 && this.f594o0) {
            this.f5179p.getClass();
            this.f588i0 = System.currentTimeMillis();
        }
        this.f591l0 = -1;
        this.f592m0 = null;
        if (!z7) {
            return r15;
        }
        h0();
        return z2;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x019b  */
    /* JADX WARN: Code duplicated, block: B:102:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:111:0x008f A[EDGE_INSN: B:111:0x008f->B:33:0x008f BREAK  A[LOOP:0: B:30:0x006d->B:32:0x007a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0030  */
    /* JADX WARN: Code duplicated, block: B:20:0x0035  */
    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    /* JADX WARN: Code duplicated, block: B:25:0x004b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0068  */
    /* JADX WARN: Code duplicated, block: B:29:0x006c  */
    /* JADX WARN: Code duplicated, block: B:32:0x007a A[LOOP:0: B:30:0x006d->B:32:0x007a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00db  */
    /* JADX WARN: Code duplicated, block: B:58:0x00df  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:73:0x010f  */
    /* JADX WARN: Code duplicated, block: B:75:0x011a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0122  */
    /* JADX WARN: Code duplicated, block: B:79:0x0126  */
    /* JADX WARN: Code duplicated, block: B:80:0x012a  */
    /* JADX WARN: Code duplicated, block: B:82:0x012e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0143  */
    /* JADX WARN: Code duplicated, block: B:88:0x014b  */
    /* JADX WARN: Code duplicated, block: B:89:0x015c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0180  */
    /* JADX WARN: Code duplicated, block: B:98:0x018f  */
    public final boolean J() throws C0161m {
        int iPosition;
        p031l1.n nVar;
        int iW;
        boolean zG;
        long j2;
        int iN;
        ArrayDeque arrayDeque;
        p050u.b bVar;
        int i2;
        C0136n c0136n;
        n nVar2 = this.f575T;
        if (nVar2 != null && this.f599u0 != 2 && !this.f550B0) {
            int i3 = this.f590k0;
            p050u.f fVar = this.f555E;
            if (i3 < 0) {
                int iH = nVar2.H();
                this.f590k0 = iH;
                if (iH >= 0) {
                    fVar.f4874n = nVar2.A(iH);
                    fVar.h();
                    if (this.f599u0 == 1) {
                        if (!this.f587h0) {
                            this.f602x0 = true;
                            nVar2.c(this.f590k0, 0, 0L, 4);
                            this.f590k0 = -1;
                            fVar.f4874n = null;
                        }
                        this.f599u0 = 2;
                        return false;
                    }
                    if (this.f585f0) {
                        this.f585f0 = false;
                        ByteBuffer byteBuffer = fVar.f4874n;
                        byteBuffer.getClass();
                        byteBuffer.put(f546K0);
                        nVar2.c(this.f590k0, 38, 0L, 0);
                        this.f590k0 = -1;
                        fVar.f4874n = null;
                        this.f601w0 = true;
                        return true;
                    }
                    if (this.f598t0 == 1) {
                        i2 = 0;
                        while (true) {
                            c0136n = this.f576U;
                            c0136n.getClass();
                            if (i2 < c0136n.f4142q.size()) {
                                break;
                            }
                            byte[] bArr = (byte[]) this.f576U.f4142q.get(i2);
                            ByteBuffer byteBuffer2 = fVar.f4874n;
                            byteBuffer2.getClass();
                            byteBuffer2.put(bArr);
                            i2++;
                        }
                        this.f598t0 = 2;
                    }
                    ByteBuffer byteBuffer3 = fVar.f4874n;
                    byteBuffer3.getClass();
                    iPosition = byteBuffer3.position();
                    nVar = this.f5176l;
                    nVar.j();
                    try {
                        iW = w(nVar, fVar, 0);
                        if (iW == -3) {
                            if (k()) {
                                this.f548A0 = this.f604z0;
                                return false;
                            }
                        } else {
                            if (iW == -5) {
                                if (this.f598t0 == 2) {
                                    fVar.h();
                                    this.f598t0 = 1;
                                }
                                a0(nVar);
                                return true;
                            }
                            if (fVar.g(4)) {
                                if (this.f601w0 && !fVar.g(1)) {
                                    fVar.h();
                                    if (this.f598t0 == 2) {
                                        this.f598t0 = 1;
                                    }
                                    return true;
                                }
                                if (r0(fVar)) {
                                    fVar.h();
                                    this.f560G0.f5203d++;
                                    return true;
                                }
                                zG = fVar.g(1073741824);
                                if (zG) {
                                    bVar = fVar.m;
                                    if (iPosition == 0) {
                                        bVar.getClass();
                                    } else {
                                        if (bVar.f4866d == null) {
                                            int[] iArr = new int[1];
                                            bVar.f4866d = iArr;
                                            bVar.f4871i.numBytesOfClearData = iArr;
                                        }
                                        int[] iArr2 = bVar.f4866d;
                                        iArr2[0] = iArr2[0] + iPosition;
                                    }
                                }
                                j2 = fVar.f4876p;
                                if (this.f554D0) {
                                    arrayDeque = this.f563I;
                                    if (arrayDeque.isEmpty()) {
                                        p035n0.d dVar = this.f562H0.f545d;
                                        C0136n c0136n2 = this.f566K;
                                        c0136n2.getClass();
                                        dVar.a(j2, c0136n2);
                                    } else {
                                        p035n0.d dVar2 = ((u) arrayDeque.peekLast()).f545d;
                                        C0136n c0136n3 = this.f566K;
                                        c0136n3.getClass();
                                        dVar2.a(j2, c0136n3);
                                    }
                                    this.f554D0 = false;
                                }
                                this.f604z0 = Math.max(this.f604z0, j2);
                                if (k() || fVar.g(536870912)) {
                                    this.f548A0 = this.f604z0;
                                }
                                fVar.k();
                                if (fVar.g(268435456)) {
                                    S(fVar);
                                }
                                f0(fVar);
                                iN = N(fVar);
                                if (zG) {
                                    nVar2.b(this.f590k0, fVar.m, j2, iN);
                                } else {
                                    int i4 = this.f590k0;
                                    ByteBuffer byteBuffer4 = fVar.f4874n;
                                    byteBuffer4.getClass();
                                    nVar2.c(i4, byteBuffer4.limit(), j2, iN);
                                }
                                this.f590k0 = -1;
                                fVar.f4874n = null;
                                this.f601w0 = true;
                                this.f598t0 = 0;
                                this.f560G0.f5202c++;
                                return true;
                            }
                            this.f548A0 = this.f604z0;
                            if (this.f598t0 == 2) {
                                fVar.h();
                                this.f598t0 = 1;
                            }
                            this.f550B0 = true;
                            if (!this.f601w0) {
                                h0();
                                return false;
                            }
                            if (!this.f587h0) {
                                this.f602x0 = true;
                                nVar2.c(this.f590k0, 0, 0L, 4);
                                this.f590k0 = -1;
                                fVar.f4874n = null;
                                return false;
                            }
                        }
                    } catch (p050u.e e2) {
                        X(e2);
                        j0(0);
                        K();
                        return true;
                    }
                }
            } else {
                if (this.f599u0 == 1) {
                    if (!this.f587h0) {
                        this.f602x0 = true;
                        nVar2.c(this.f590k0, 0, 0L, 4);
                        this.f590k0 = -1;
                        fVar.f4874n = null;
                    }
                    this.f599u0 = 2;
                    return false;
                }
                if (this.f585f0) {
                    this.f585f0 = false;
                    ByteBuffer byteBuffer5 = fVar.f4874n;
                    byteBuffer5.getClass();
                    byteBuffer5.put(f546K0);
                    nVar2.c(this.f590k0, 38, 0L, 0);
                    this.f590k0 = -1;
                    fVar.f4874n = null;
                    this.f601w0 = true;
                    return true;
                }
                if (this.f598t0 == 1) {
                    i2 = 0;
                    while (true) {
                        c0136n = this.f576U;
                        c0136n.getClass();
                        if (i2 < c0136n.f4142q.size()) {
                            break;
                            break;
                        }
                        byte[] bArr2 = (byte[]) this.f576U.f4142q.get(i2);
                        ByteBuffer byteBuffer6 = fVar.f4874n;
                        byteBuffer6.getClass();
                        byteBuffer6.put(bArr2);
                        i2++;
                    }
                    this.f598t0 = 2;
                }
                ByteBuffer byteBuffer7 = fVar.f4874n;
                byteBuffer7.getClass();
                iPosition = byteBuffer7.position();
                nVar = this.f5176l;
                nVar.j();
                iW = w(nVar, fVar, 0);
                if (iW == -3) {
                    if (k()) {
                        this.f548A0 = this.f604z0;
                        return false;
                    }
                } else {
                    if (iW == -5) {
                        if (this.f598t0 == 2) {
                            fVar.h();
                            this.f598t0 = 1;
                        }
                        a0(nVar);
                        return true;
                    }
                    if (fVar.g(4)) {
                        if (this.f601w0) {
                        }
                        if (r0(fVar)) {
                            fVar.h();
                            this.f560G0.f5203d++;
                            return true;
                        }
                        zG = fVar.g(1073741824);
                        if (zG) {
                            bVar = fVar.m;
                            if (iPosition == 0) {
                                bVar.getClass();
                            } else {
                                if (bVar.f4866d == null) {
                                    int[] iArr3 = new int[1];
                                    bVar.f4866d = iArr3;
                                    bVar.f4871i.numBytesOfClearData = iArr3;
                                }
                                int[] iArr4 = bVar.f4866d;
                                iArr4[0] = iArr4[0] + iPosition;
                            }
                        }
                        j2 = fVar.f4876p;
                        if (this.f554D0) {
                            arrayDeque = this.f563I;
                            if (arrayDeque.isEmpty()) {
                                p035n0.d dVar3 = ((u) arrayDeque.peekLast()).f545d;
                                C0136n c0136n4 = this.f566K;
                                c0136n4.getClass();
                                dVar3.a(j2, c0136n4);
                            } else {
                                p035n0.d dVar4 = this.f562H0.f545d;
                                C0136n c0136n5 = this.f566K;
                                c0136n5.getClass();
                                dVar4.a(j2, c0136n5);
                            }
                            this.f554D0 = false;
                        }
                        this.f604z0 = Math.max(this.f604z0, j2);
                        if (k()) {
                            this.f548A0 = this.f604z0;
                        } else {
                            this.f548A0 = this.f604z0;
                        }
                        fVar.k();
                        if (fVar.g(268435456)) {
                            S(fVar);
                        }
                        f0(fVar);
                        iN = N(fVar);
                        if (zG) {
                            nVar2.b(this.f590k0, fVar.m, j2, iN);
                        } else {
                            int i5 = this.f590k0;
                            ByteBuffer byteBuffer8 = fVar.f4874n;
                            byteBuffer8.getClass();
                            nVar2.c(i5, byteBuffer8.limit(), j2, iN);
                        }
                        this.f590k0 = -1;
                        fVar.f4874n = null;
                        this.f601w0 = true;
                        this.f598t0 = 0;
                        this.f560G0.f5202c++;
                        return true;
                    }
                    this.f548A0 = this.f604z0;
                    if (this.f598t0 == 2) {
                        fVar.h();
                        this.f598t0 = 1;
                    }
                    this.f550B0 = true;
                    if (!this.f601w0) {
                        h0();
                        return false;
                    }
                    if (!this.f587h0) {
                        this.f602x0 = true;
                        nVar2.c(this.f590k0, 0, 0L, 4);
                        this.f590k0 = -1;
                        fVar.f4874n = null;
                        return false;
                    }
                }
            }
        }
        return false;
    }

    public final void K() {
        try {
            n nVar = this.f575T;
            p044r.k.h(nVar);
            nVar.flush();
        } finally {
            m0();
        }
    }

    public final boolean L() {
        if (this.f575T == null) {
            return false;
        }
        int i2 = this.f600v0;
        if (i2 == 3 || ((this.f582c0 && !this.f603y0) || (this.f583d0 && this.f602x0))) {
            k0();
            return true;
        }
        if (i2 == 2) {
            int i3 = p044r.w.f4543a;
            p044r.k.g(i3 >= 23);
            if (i3 >= 23) {
                try {
                    v0();
                } catch (C0161m e2) {
                    p044r.k.x("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e2);
                    k0();
                    return true;
                }
            }
        }
        K();
        return false;
    }

    public final List M(boolean z2) {
        C0136n c0136n = this.f566K;
        c0136n.getClass();
        k kVar = this.f549B;
        ArrayList arrayListQ = Q(kVar, c0136n, z2);
        if (!arrayListQ.isEmpty() || !z2) {
            return arrayListQ;
        }
        ArrayList arrayListQ2 = Q(kVar, c0136n, false);
        if (!arrayListQ2.isEmpty()) {
            p044r.k.w("MediaCodecRenderer", "Drm session requires secure decoder for " + c0136n.f4139n + ", but no secure decoder available. Trying to proceed with " + arrayListQ2 + ".");
        }
        return arrayListQ2;
    }

    public int N(p050u.f fVar) {
        return 0;
    }

    public boolean O() {
        return false;
    }

    public abstract float P(float f2, C0136n[] c0136nArr);

    public abstract ArrayList Q(k kVar, C0136n c0136n, boolean z2);

    public abstract l R(q qVar, C0136n c0136n, MediaCrypto mediaCrypto, float f2);

    public abstract void S(p050u.f fVar);

    /* JADX WARN: Code duplicated, block: B:32:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:47:0x0128  */
    public final void T(q qVar, MediaCrypto mediaCrypto) {
        float fP;
        int i2;
        C0136n c0136n = this.f566K;
        c0136n.getClass();
        String str = qVar.f529a;
        int i3 = p044r.w.f4543a;
        if (i3 < 23) {
            fP = -1.0f;
        } else {
            float f2 = this.f574S;
            C0136n[] c0136nArr = this.f5182s;
            c0136nArr.getClass();
            fP = P(f2, c0136nArr);
        }
        float f3 = fP > this.f551C ? fP : -1.0f;
        g0(c0136n);
        this.f5179p.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        l lVarR = R(qVar, c0136n, mediaCrypto, f3);
        if (i3 >= 31) {
            w.j jVar = this.f5178o;
            jVar.getClass();
            w.i iVar = jVar.f5373b;
            iVar.getClass();
            LogSessionId logSessionId = iVar.f5371a;
            LogSessionId unused = LogSessionId.LOG_SESSION_ID_NONE;
            if (!logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                ((MediaFormat) lVarR.f523b).setString("log-session-id", logSessionId.getStringId());
            }
        }
        try {
            Trace.beginSection("createCodec:" + str);
            n nVarL = this.f547A.L(lVarR);
            this.f575T = nVarL;
            nVarL.u(new A.c(this, 9));
            Trace.endSection();
            this.f5179p.getClass();
            float f4 = f3;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!qVar.d(c0136n)) {
                String strC = C0136n.c(c0136n);
                Locale locale = Locale.US;
                p044r.k.w("MediaCodecRenderer", "Format exceeds selected codec's capabilities [" + strC + ", " + str + "]");
            }
            this.a0 = qVar;
            this.f578X = f4;
            this.f576U = c0136n;
            if (i3 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
                String str2 = p044r.w.f4546d;
                if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                    i2 = 2;
                } else if (i3 < 24) {
                    i2 = 0;
                } else {
                    i2 = 0;
                }
            } else if (i3 < 24 || !("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str))) {
                i2 = 0;
            } else {
                String str3 = p044r.w.f4544b;
                if ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
            }
            this.f581b0 = i2;
            this.f582c0 = i3 == 29 && "c2.android.aac.decoder".equals(str);
            this.f583d0 = i3 <= 23 && "OMX.google.vorbis.decoder".equals(str);
            this.f584e0 = i3 == 21 && "OMX.google.aac.decoder".equals(str);
            String str4 = qVar.f529a;
            this.f587h0 = (i3 <= 25 && "OMX.rk.video_decoder.avc".equals(str4)) || (i3 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str4) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str4) || "OMX.bcm.vdec.avc.tunnel".equals(str4) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str4) || "OMX.bcm.vdec.hevc.tunnel".equals(str4) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str4))) || (("Amazon".equals(p044r.w.f4545c) && "AFTS".equals(p044r.w.f4546d) && qVar.f534f) || O());
            this.f575T.getClass();
            if (this.f5180q == 2) {
                this.f5179p.getClass();
                this.f589j0 = SystemClock.elapsedRealtime() + 1000;
            }
            this.f560G0.f5200a++;
            Y(jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime, str);
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final boolean U(long j2, long j3) {
        if (j3 >= j2) {
            return false;
        }
        C0136n c0136n = this.f567L;
        return c0136n == null || !Objects.equals(c0136n.f4139n, "audio/opus") || j2 - j3 > 80000;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0086  */
    /* JADX WARN: Code duplicated, block: B:43:0x008d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0091  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ab A[Catch: t -> 0x00bb, TryCatch #0 {t -> 0x00bb, blocks: (B:51:0x00a7, B:53:0x00ab, B:55:0x00b2, B:60:0x00bd, B:64:0x00ca), top: B:74:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00c9  */
    public final void V() throws C0161m {
        C0136n c0136n;
        A.c cVar;
        if (this.f575T != null || this.p0 || (c0136n = this.f566K) == null) {
            return;
        }
        String str = c0136n.f4139n;
        boolean z2 = true;
        if (this.f569N == null && s0(c0136n)) {
            G();
            boolean zEquals = "audio/mp4a-latm".equals(str);
            i iVar = this.f559G;
            if (zEquals || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                iVar.getClass();
                iVar.f518u = 32;
            } else {
                iVar.getClass();
                iVar.f518u = 1;
            }
            this.p0 = true;
            return;
        }
        o0(this.f569N);
        if (this.f568M == null) {
            try {
                cVar = this.f568M;
                if (cVar == null && (cVar.D() == 3 || this.f568M.D() == 4)) {
                    A.c cVar2 = this.f568M;
                    p044r.k.h(str);
                    if (!cVar2.K(str)) {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                W(this.f571P, z2);
            } catch (t e2) {
                throw g(e2, c0136n, false, 4001);
            }
        } else {
            p044r.k.g(this.f571P == null);
            A.c cVar3 = this.f568M;
            p050u.a aVarZ = cVar3.z();
            if (A.k.f9a && (aVarZ instanceof A.k)) {
                int iD = cVar3.D();
                if (iD == 1) {
                    A.d dVarA = cVar3.A();
                    dVarA.getClass();
                    throw g(dVarA, this.f566K, false, dVarA.f2j);
                }
                if (iD == 4) {
                    if (aVarZ == null) {
                        if (cVar3.A() != null) {
                        }
                    } else if (aVarZ instanceof A.k) {
                        this.f571P = new MediaCrypto(null, null);
                    }
                    cVar = this.f568M;
                    if (cVar == null) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    W(this.f571P, z2);
                }
            } else {
                if (aVarZ == null) {
                    if (cVar3.A() != null) {
                    }
                } else if (aVarZ instanceof A.k) {
                    try {
                        this.f571P = new MediaCrypto(null, null);
                    } catch (MediaCryptoException e3) {
                        throw g(e3, this.f566K, false, 6006);
                    }
                }
                cVar = this.f568M;
                if (cVar == null) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                W(this.f571P, z2);
            }
        }
        MediaCrypto mediaCrypto = this.f571P;
        if (mediaCrypto == null || this.f575T != null) {
            return;
        }
        mediaCrypto.release();
        this.f571P = null;
    }

    public final void W(MediaCrypto mediaCrypto, boolean z2) throws t {
        C0136n c0136n = this.f566K;
        c0136n.getClass();
        if (this.f579Y == null) {
            try {
                List listM = M(z2);
                this.f579Y = new ArrayDeque();
                ArrayList arrayList = (ArrayList) listM;
                if (!arrayList.isEmpty()) {
                    this.f579Y.add((q) arrayList.get(0));
                }
                this.f580Z = null;
            } catch (z e2) {
                throw new t(c0136n, e2, z2, -49998);
            }
        }
        if (this.f579Y.isEmpty()) {
            throw new t(c0136n, null, z2, -49999);
        }
        ArrayDeque arrayDeque = this.f579Y;
        arrayDeque.getClass();
        while (this.f575T == null) {
            q qVar = (q) arrayDeque.peekFirst();
            qVar.getClass();
            if (!q0(qVar)) {
                return;
            }
            try {
                T(qVar, mediaCrypto);
            } catch (Exception e3) {
                p044r.k.x("MediaCodecRenderer", "Failed to initialize decoder: " + qVar, e3);
                arrayDeque.removeFirst();
                t tVar = new t("Decoder init failed: " + qVar.f529a + ", " + c0136n, e3, c0136n.f4139n, z2, qVar, e3 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e3).getDiagnosticInfo() : null);
                X(tVar);
                t tVar2 = this.f580Z;
                if (tVar2 == null) {
                    this.f580Z = tVar;
                } else {
                    this.f580Z = new t(tVar2.getMessage(), tVar2.getCause(), tVar2.f538j, tVar2.f539k, tVar2.f540l, tVar2.m);
                }
                if (arrayDeque.isEmpty()) {
                    throw this.f580Z;
                }
            }
        }
        this.f579Y = null;
    }

    public abstract void X(Exception exc);

    public abstract void Y(long j2, long j3, String str);

    public abstract void Z(String str);

    /* JADX WARN: Code duplicated, block: B:87:0x011f  */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e3, code lost:
    
        if (r4.K(r2) != false) goto L134;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0156h a0(p031l1.n nVar) throws C0161m {
        C0136n c0136n;
        int i2;
        p050u.a aVarZ;
        p050u.a aVarZ2;
        boolean z2 = true;
        this.f554D0 = true;
        C0136n c0136n2 = (C0136n) nVar.f3666k;
        c0136n2.getClass();
        String str = c0136n2.f4139n;
        if (str == null) {
            throw g(new IllegalArgumentException("Sample MIME type is null."), c0136n2, false, 4005);
        }
        if (!str.equals("video/av01") || c0136n2.f4142q.isEmpty()) {
            c0136n = c0136n2;
        } else {
            C0135m c0135mA = c0136n2.a();
            c0135mA.f4103p = null;
            c0136n = new C0136n(c0135mA);
        }
        A.c cVar = (A.c) nVar.f3665j;
        A.c cVar2 = this.f569N;
        if (cVar2 != cVar) {
            if (cVar != null) {
                cVar.p(null);
            }
            if (cVar2 != null) {
                cVar2.J(null);
            }
        }
        this.f569N = cVar;
        this.f566K = c0136n;
        if (this.p0) {
            this.f596r0 = true;
            return null;
        }
        n nVar2 = this.f575T;
        if (nVar2 == null) {
            this.f579Y = null;
            V();
            return null;
        }
        q qVar = this.a0;
        qVar.getClass();
        C0136n c0136n3 = this.f576U;
        c0136n3.getClass();
        A.c cVar3 = this.f568M;
        A.c cVar4 = this.f569N;
        if (cVar3 != cVar4) {
            if (cVar4 != null && cVar3 != null && (aVarZ = cVar4.z()) != null && (aVarZ2 = cVar3.z()) != null && aVarZ.getClass().equals(aVarZ2.getClass())) {
                if (aVarZ instanceof A.k) {
                    if (cVar4.C().equals(cVar3.C()) && p044r.w.f4543a >= 23) {
                        UUID uuid = AbstractC0127e.f4060e;
                        if (!uuid.equals(cVar3.C()) && !uuid.equals(cVar4.C())) {
                            if (!qVar.f534f) {
                                if (cVar4.D() != 2) {
                                    if (cVar4.D() == 3 || cVar4.D() == 4) {
                                        String str2 = c0136n.f4139n;
                                        str2.getClass();
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (this.f601w0) {
                this.f599u0 = 1;
                this.f600v0 = 3;
            } else {
                k0();
                V();
            }
            return new C0156h(qVar.f529a, c0136n3, c0136n, 0, 128);
        }
        boolean z3 = this.f569N != this.f568M;
        p044r.k.g(!z3 || p044r.w.f4543a >= 23);
        C0156h c0156hE = E(qVar, c0136n3, c0136n);
        int i3 = c0156hE.f5218d;
        if (i3 != 0) {
            i2 = 16;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        throw new IllegalStateException();
                    }
                    if (u0(c0136n)) {
                        this.f576U = c0136n;
                        if (z3 && !H()) {
                            i2 = 2;
                        }
                    }
                } else if (u0(c0136n)) {
                    this.f597s0 = true;
                    this.f598t0 = 1;
                    int i4 = this.f581b0;
                    if (i4 != 2 && (i4 != 1 || c0136n.f4146u != c0136n3.f4146u || c0136n.f4147v != c0136n3.f4147v)) {
                        z2 = false;
                    }
                    this.f585f0 = z2;
                    this.f576U = c0136n;
                    if (z3 && !H()) {
                        i2 = 2;
                    }
                }
            } else if (u0(c0136n)) {
                this.f576U = c0136n;
                if (z3) {
                    if (!H()) {
                        i2 = 2;
                    }
                } else if (this.f601w0) {
                    this.f599u0 = 1;
                    if (this.f583d0) {
                        this.f600v0 = 3;
                        i2 = 2;
                    } else {
                        this.f600v0 = 1;
                    }
                }
            }
            return (i3 != 0 || (this.f575T == nVar2 && this.f600v0 != 3)) ? c0156hE : new C0156h(qVar.f529a, c0136n3, c0136n, 0, i2);
        }
        if (this.f601w0) {
            this.f599u0 = 1;
            this.f600v0 = 3;
        } else {
            k0();
            V();
        }
        i2 = 0;
        if (i3 != 0) {
        }
    }

    public abstract void b0(C0136n c0136n, MediaFormat mediaFormat);

    public void d0(long j2) {
        this.f564I0 = j2;
        while (true) {
            ArrayDeque arrayDeque = this.f563I;
            if (arrayDeque.isEmpty() || j2 < ((u) arrayDeque.peek()).f542a) {
                return;
            }
            u uVar = (u) arrayDeque.poll();
            uVar.getClass();
            p0(uVar);
            e0();
        }
    }

    public abstract void e0();

    public final void h0() throws C0161m {
        int i2 = this.f600v0;
        if (i2 == 1) {
            K();
            return;
        }
        if (i2 == 2) {
            K();
            v0();
        } else if (i2 != 3) {
            this.f552C0 = true;
            l0();
        } else {
            k0();
            V();
        }
    }

    public abstract boolean i0(long j2, long j3, n nVar, ByteBuffer byteBuffer, int i2, int i3, int i4, long j4, boolean z2, boolean z3, C0136n c0136n);

    public final boolean j0(int i2) throws C0161m {
        p031l1.n nVar = this.f5176l;
        nVar.j();
        p050u.f fVar = this.f553D;
        fVar.h();
        int iW = w(nVar, fVar, i2 | 4);
        if (iW == -5) {
            a0(nVar);
            return true;
        }
        if (iW != -4 || !fVar.g(4)) {
            return false;
        }
        this.f550B0 = true;
        h0();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k0() {
        try {
            n nVar = this.f575T;
            if (nVar != null) {
                nVar.release();
                this.f560G0.f5201b++;
                q qVar = this.a0;
                qVar.getClass();
                Z(qVar.f529a);
            }
            this.f575T = null;
            try {
                MediaCrypto mediaCrypto = this.f571P;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.f571P = null;
                o0(null);
                n0();
            }
        } catch (Throwable th) {
            this.f575T = null;
            try {
                MediaCrypto mediaCrypto2 = this.f571P;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
                this.f571P = null;
                o0(null);
                n0();
            }
        }
    }

    public void m0() {
        this.f590k0 = -1;
        this.f555E.f4874n = null;
        this.f591l0 = -1;
        this.f592m0 = null;
        this.f589j0 = -9223372036854775807L;
        this.f602x0 = false;
        this.f588i0 = -9223372036854775807L;
        this.f601w0 = false;
        this.f585f0 = false;
        this.f586g0 = false;
        this.f593n0 = false;
        this.f594o0 = false;
        this.f604z0 = -9223372036854775807L;
        this.f548A0 = -9223372036854775807L;
        this.f564I0 = -9223372036854775807L;
        this.f599u0 = 0;
        this.f600v0 = 0;
        this.f598t0 = this.f597s0 ? 1 : 0;
    }

    @Override // p052v.AbstractC0154f
    public boolean n() {
        boolean zJ;
        if (this.f566K != null) {
            if (k()) {
                zJ = this.f5186w;
            } else {
                c0 c0Var = this.f5181r;
                c0Var.getClass();
                zJ = c0Var.j();
            }
            if (!zJ) {
                if (!(this.f591l0 >= 0)) {
                    if (this.f589j0 != -9223372036854775807L) {
                        this.f5179p.getClass();
                        if (SystemClock.elapsedRealtime() < this.f589j0) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void n0() {
        m0();
        this.f558F0 = null;
        this.f579Y = null;
        this.a0 = null;
        this.f576U = null;
        this.f577V = null;
        this.W = false;
        this.f603y0 = false;
        this.f578X = -1.0f;
        this.f581b0 = 0;
        this.f582c0 = false;
        this.f583d0 = false;
        this.f584e0 = false;
        this.f587h0 = false;
        this.f597s0 = false;
        this.f598t0 = 0;
    }

    @Override // p052v.AbstractC0154f
    public void o() {
        this.f566K = null;
        p0(u.f541e);
        this.f563I.clear();
        L();
    }

    public final void o0(A.c cVar) {
        A.c cVar2 = this.f568M;
        if (cVar2 != cVar) {
            if (cVar != null) {
                cVar.p(null);
            }
            if (cVar2 != null) {
                cVar2.J(null);
            }
        }
        this.f568M = cVar;
    }

    public final void p0(u uVar) {
        this.f562H0 = uVar;
        if (uVar.f544c != -9223372036854775807L) {
            this.J0 = true;
            c0();
        }
    }

    @Override // p052v.AbstractC0154f
    public void q(long j2, boolean z2) throws C0161m {
        this.f550B0 = false;
        this.f552C0 = false;
        this.f556E0 = false;
        if (this.p0) {
            this.f559G.h();
            this.f557F.h();
            this.f595q0 = false;
            p055x.z zVar = this.f565J;
            zVar.getClass();
            zVar.f5647a = p040p.d.f4295a;
            zVar.f5649c = 0;
            zVar.f5648b = 2;
        } else if (L()) {
            V();
        }
        if (this.f562H0.f545d.g() > 0) {
            this.f554D0 = true;
        }
        this.f562H0.f545d.b();
        this.f563I.clear();
    }

    public boolean q0(q qVar) {
        return true;
    }

    public boolean r0(p050u.f fVar) {
        return false;
    }

    public boolean s0(C0136n c0136n) {
        return false;
    }

    public abstract int t0(k kVar, C0136n c0136n);

    public final boolean u0(C0136n c0136n) throws C0161m {
        if (p044r.w.f4543a >= 23 && this.f575T != null && this.f600v0 != 3 && this.f5180q != 0) {
            float f2 = this.f574S;
            c0136n.getClass();
            C0136n[] c0136nArr = this.f5182s;
            c0136nArr.getClass();
            float fP = P(f2, c0136nArr);
            float f3 = this.f578X;
            if (f3 != fP) {
                if (fP == -1.0f) {
                    if (this.f601w0) {
                        this.f599u0 = 1;
                        this.f600v0 = 3;
                        return false;
                    }
                    k0();
                    V();
                    return false;
                }
                if (f3 != -1.0f || fP > this.f551C) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", fP);
                    n nVar = this.f575T;
                    nVar.getClass();
                    nVar.a(bundle);
                    this.f578X = fP;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        if (r4 >= r0) goto L14;
     */
    @Override // p052v.AbstractC0154f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void v(C0136n[] c0136nArr, long j2, long j3, L.C c2) {
        if (this.f562H0.f544c == -9223372036854775807L) {
            p0(new u(-9223372036854775807L, j2, j3));
            return;
        }
        ArrayDeque arrayDeque = this.f563I;
        if (arrayDeque.isEmpty()) {
            long j4 = this.f604z0;
            if (j4 != -9223372036854775807L) {
                long j5 = this.f564I0;
                if (j5 != -9223372036854775807L) {
                }
            }
            p0(new u(-9223372036854775807L, j2, j3));
            if (this.f562H0.f544c != -9223372036854775807L) {
                e0();
                return;
            }
            return;
        }
        arrayDeque.add(new u(this.f604z0, j2, j3));
    }

    public final void v0() throws C0161m {
        A.c cVar = this.f569N;
        cVar.getClass();
        p050u.a aVarZ = cVar.z();
        if (aVarZ instanceof A.k) {
            try {
                MediaCrypto mediaCrypto = this.f571P;
                mediaCrypto.getClass();
                ((A.k) aVarZ).getClass();
                mediaCrypto.setMediaDrmSession(null);
            } catch (MediaCryptoException e2) {
                throw g(e2, this.f566K, false, 6006);
            }
        }
        o0(this.f569N);
        this.f599u0 = 0;
        this.f600v0 = 0;
    }

    public final void w0(long j2) {
        C0136n c0136n = (C0136n) this.f562H0.f545d.e(j2);
        if (c0136n == null && this.J0 && this.f577V != null) {
            c0136n = (C0136n) this.f562H0.f545d.d();
        }
        if (c0136n != null) {
            this.f567L = c0136n;
        } else if (!this.W || this.f567L == null) {
            return;
        }
        C0136n c0136n2 = this.f567L;
        c0136n2.getClass();
        b0(c0136n2, this.f577V);
        this.W = false;
        this.J0 = false;
    }

    @Override // p052v.AbstractC0154f
    public void x(long j2, long j3) throws C0161m {
        boolean z2;
        boolean z3;
        boolean z4 = false;
        if (this.f556E0) {
            this.f556E0 = false;
            h0();
        }
        C0161m c0161m = this.f558F0;
        if (c0161m != null) {
            this.f558F0 = null;
            throw c0161m;
        }
        try {
            if (this.f552C0) {
                l0();
                return;
            }
            if (this.f566K != null || j0(2)) {
                V();
                if (this.p0) {
                    Trace.beginSection("bypassRender");
                    while (D(j2, j3)) {
                    }
                    Trace.endSection();
                } else if (this.f575T != null) {
                    this.f5179p.getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    Trace.beginSection("drainAndFeed");
                    while (I(j2, j3)) {
                        long j4 = this.f572Q;
                        if (j4 != -9223372036854775807L) {
                            this.f5179p.getClass();
                            z3 = SystemClock.elapsedRealtime() - jElapsedRealtime < j4;
                        }
                        if (!z3) {
                            break;
                        }
                    }
                    while (J()) {
                        long j5 = this.f572Q;
                        if (j5 != -9223372036854775807L) {
                            this.f5179p.getClass();
                            z2 = SystemClock.elapsedRealtime() - jElapsedRealtime < j5;
                        }
                        if (!z2) {
                            break;
                        }
                    }
                    Trace.endSection();
                } else {
                    C0155g c0155g = this.f560G0;
                    int i2 = c0155g.f5203d;
                    c0 c0Var = this.f5181r;
                    c0Var.getClass();
                    c0155g.f5203d = i2 + c0Var.s(j2 - this.f5183t);
                    j0(1);
                }
                synchronized (this.f560G0) {
                }
            }
        } catch (MediaCodec.CryptoException e2) {
            throw g(e2, this.f566K, false, p044r.w.u(e2.getErrorCode()));
        } catch (IllegalStateException e3) {
            boolean z5 = e3 instanceof MediaCodec.CodecException;
            if (!z5) {
                StackTraceElement[] stackTrace = e3.getStackTrace();
                if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                    throw e3;
                }
            }
            X(e3);
            if (z5 && ((MediaCodec.CodecException) e3).isRecoverable()) {
                z4 = true;
            }
            if (z4) {
                k0();
            }
            p pVarF = F(e3, this.a0);
            throw g(pVarF, this.f566K, z4, pVarF.f528j == 1101 ? 4006 : 4003);
        }
    }

    public void c0() {
    }

    public void l0() {
    }

    public void f0(p050u.f fVar) {
    }

    public void g0(C0136n c0136n) {
    }
}
