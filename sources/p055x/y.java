package p055x;

import A.c;
import B.r;
import C.p;
import E.D;
import E.j;
import E.k;
import E.l;
import E.m;
import E.q;
import E.v;
import E.x;
import S0.I;
import S0.Z;
import W0.a;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p012e1.b;
import p031l1.n;
import p037o.C;
import p037o.C0125c;
import p037o.C0126d;
import p037o.C0135m;
import p037o.C0136n;
import p037o.F;
import p040p.g;
import p044r.w;
import p050u.f;
import p052v.A;
import p052v.AbstractC0154f;
import p052v.C0155g;
import p052v.C0156h;
import p052v.C0161m;
import p052v.E;
import p052v.N;
import p052v.g0;

/* JADX INFO: loaded from: classes.dex */
public final class y extends v implements N {

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public final Context f5632L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public final R.y f5633M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public final v f5634N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final p f5635O0;
    public int P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public boolean f5636Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public boolean f5637R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public C0136n f5638S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public C0136n f5639T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public long f5640U0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public boolean f5641V0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public boolean f5642W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public boolean f5643X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public int f5644Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(Context context, m mVar, Handler handler, A a2, v vVar) {
        super(1, mVar, 44100.0f);
        p pVar = w.f4543a >= 35 ? new p(1) : null;
        this.f5632L0 = context.getApplicationContext();
        this.f5634N0 = vVar;
        this.f5635O0 = pVar;
        this.f5644Y0 = -1000;
        this.f5633M0 = new R.y(handler, a2);
        vVar.f5620r = new x(this);
    }

    @Override // E.v
    public final C0156h E(q qVar, C0136n c0136n, C0136n c0136n2) {
        C0156h c0156hB = qVar.b(c0136n, c0136n2);
        int i2 = c0156hB.f5219e;
        if (this.f569N == null && s0(c0136n2)) {
            i2 |= 32768;
        }
        if (y0(qVar, c0136n2) > this.P0) {
            i2 |= 64;
        }
        int i3 = i2;
        return new C0156h(qVar.f529a, c0136n, c0136n2, i3 != 0 ? 0 : c0156hB.f5218d, i3);
    }

    @Override // E.v
    public final float P(float f2, C0136n[] c0136nArr) {
        int iMax = -1;
        for (C0136n c0136n : c0136nArr) {
            int i2 = c0136n.f4117D;
            if (i2 != -1) {
                iMax = Math.max(iMax, i2);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    @Override // E.v
    public final ArrayList Q(k kVar, C0136n c0136n, boolean z2) {
        Z zG;
        int i2 = 0;
        if (c0136n.f4139n == null) {
            zG = Z.f2178n;
        } else if (this.f5634N0.i(c0136n) != 0) {
            List listE = D.e("audio/raw", false, false);
            q qVar = listE.isEmpty() ? null : (q) listE.get(0);
            if (qVar != null) {
                zG = I.n(qVar);
            } else {
                zG = D.g(kVar, c0136n, z2, false);
            }
        } else {
            zG = D.g(kVar, c0136n, z2, false);
        }
        HashMap map = D.f478a;
        ArrayList arrayList = new ArrayList(zG);
        Collections.sort(arrayList, new x(new E.w(c0136n, i2)));
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d7  */
    @Override // E.v
    public final l R(q qVar, C0136n c0136n, MediaCrypto mediaCrypto, float f2) {
        boolean z2;
        C0136n[] c0136nArr = this.f5182s;
        c0136nArr.getClass();
        int iY0 = y0(qVar, c0136n);
        String str = qVar.f529a;
        if (c0136nArr.length != 1) {
            for (C0136n c0136n2 : c0136nArr) {
                if (qVar.b(c0136n, c0136n2).f5218d != 0) {
                    iY0 = Math.max(iY0, y0(qVar, c0136n2));
                }
            }
        }
        this.P0 = iY0;
        int i2 = w.f4543a;
        if (i2 < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(w.f4545c)) {
            String str2 = w.f4544b;
            if (str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte")) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        this.f5636Q0 = z2;
        this.f5637R0 = str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
        String str3 = qVar.f531c;
        int i3 = this.P0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str3);
        int i4 = c0136n.f4116C;
        String str4 = c0136n.f4139n;
        mediaFormat.setInteger("channel-count", i4);
        int i5 = c0136n.f4117D;
        mediaFormat.setInteger("sample-rate", i5);
        p044r.k.v(mediaFormat, c0136n.f4142q);
        p044r.k.r(mediaFormat, "max-input-size", i3);
        if (i2 >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f2 != -1.0f) {
                if (i2 == 23) {
                    String str5 = w.f4546d;
                    if (!"ZTE B2017G".equals(str5) && !"AXON 7 mini".equals(str5)) {
                        mediaFormat.setFloat("operating-rate", f2);
                    }
                } else {
                    mediaFormat.setFloat("operating-rate", f2);
                }
            }
        }
        if (i2 <= 28 && "audio/ac4".equals(str4)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i2 >= 24) {
            int i6 = c0136n.f4116C;
            C0135m c0135m = new C0135m();
            c0135m.m = C.m("audio/raw");
            c0135m.f4079B = i6;
            c0135m.f4080C = i5;
            c0135m.f4081D = 4;
            if (this.f5634N0.i(new C0136n(c0135m)) == 2) {
                mediaFormat.setInteger("pcm-encoding", 4);
            }
        }
        if (i2 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i2 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f5644Y0));
        }
        this.f5639T0 = (!"audio/raw".equals(qVar.f530b) || "audio/raw".equals(str4)) ? null : c0136n;
        return new l(qVar, mediaFormat, c0136n, null, mediaCrypto, this.f5635O0);
    }

    @Override // E.v
    public final void S(f fVar) {
        C0136n c0136n;
        p pVar;
        if (w.f4543a < 29 || (c0136n = fVar.f4873l) == null || !Objects.equals(c0136n.f4139n, "audio/opus") || !this.p0) {
            return;
        }
        ByteBuffer byteBuffer = fVar.f4877q;
        byteBuffer.getClass();
        C0136n c0136n2 = fVar.f4873l;
        c0136n2.getClass();
        int i2 = c0136n2.f4119F;
        if (byteBuffer.remaining() == 8) {
            int i3 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            v vVar = this.f5634N0;
            AudioTrack audioTrack = vVar.f5624v;
            if (audioTrack == null || !v.p(audioTrack) || (pVar = vVar.f5622t) == null || !pVar.f5556k) {
                return;
            }
            vVar.f5624v.setOffloadDelayPadding(i2, i3);
        }
    }

    @Override // E.v
    public final void X(Exception exc) {
        p044r.k.l("MediaCodecAudioRenderer", "Audio codec error", exc);
        R.y yVar = this.f5633M0;
        Handler handler = yVar.f2117a;
        if (handler != null) {
            handler.post(new g(yVar, exc, 3));
        }
    }

    @Override // E.v
    public final void Y(long j2, long j3, String str) {
        R.y yVar = this.f5633M0;
        Handler handler = yVar.f2117a;
        if (handler != null) {
            handler.post(new g(yVar, str, j2, j3));
        }
    }

    @Override // E.v
    public final void Z(String str) {
        R.y yVar = this.f5633M0;
        Handler handler = yVar.f2117a;
        if (handler != null) {
            handler.post(new g(yVar, str, 7));
        }
    }

    @Override // p052v.N
    public final boolean a() {
        boolean z2 = this.f5643X0;
        this.f5643X0 = false;
        return z2;
    }

    @Override // E.v
    public final C0156h a0(n nVar) throws C0161m {
        C0136n c0136n = (C0136n) nVar.f3666k;
        c0136n.getClass();
        this.f5638S0 = c0136n;
        C0156h c0156hA0 = super.a0(nVar);
        R.y yVar = this.f5633M0;
        Handler handler = yVar.f2117a;
        if (handler != null) {
            handler.post(new g(yVar, c0136n, c0156hA0));
        }
        return c0156hA0;
    }

    @Override // p052v.AbstractC0154f, p052v.d0
    public final void b(int i2, Object obj) {
        b bVar;
        p pVar;
        v vVar = this.f5634N0;
        if (i2 == 2) {
            obj.getClass();
            float fFloatValue = ((Float) obj).floatValue();
            if (vVar.f5585O != fFloatValue) {
                vVar.f5585O = fFloatValue;
                if (vVar.o()) {
                    vVar.f5624v.setVolume(vVar.f5585O);
                    return;
                }
                return;
            }
            return;
        }
        if (i2 == 3) {
            C0125c c0125c = (C0125c) obj;
            c0125c.getClass();
            if (vVar.f5628z.equals(c0125c)) {
                return;
            }
            vVar.f5628z = c0125c;
            if (vVar.a0) {
                return;
            }
            e eVar = vVar.f5626x;
            if (eVar != null) {
                eVar.f5481i = c0125c;
                eVar.a(C0175b.c(eVar.f5473a, c0125c, eVar.f5480h));
            }
            vVar.g();
            return;
        }
        if (i2 == 6) {
            C0126d c0126d = (C0126d) obj;
            c0126d.getClass();
            if (vVar.f5594Y.equals(c0126d)) {
                return;
            }
            if (vVar.f5624v != null) {
                vVar.f5594Y.getClass();
            }
            vVar.f5594Y = c0126d;
            return;
        }
        if (i2 == 12) {
            if (w.f4543a >= 23) {
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                if (audioDeviceInfo == null) {
                    bVar = null;
                } else {
                    vVar.getClass();
                    bVar = new b(audioDeviceInfo, 28);
                }
                vVar.f5595Z = bVar;
                e eVar2 = vVar.f5626x;
                if (eVar2 != null) {
                    eVar2.b(audioDeviceInfo);
                }
                AudioTrack audioTrack = vVar.f5624v;
                if (audioTrack != null) {
                    b bVar2 = vVar.f5595Z;
                    audioTrack.setPreferredDevice(bVar2 != null ? (AudioDeviceInfo) bVar2.f2888k : null);
                    return;
                }
                return;
            }
            return;
        }
        if (i2 == 16) {
            obj.getClass();
            this.f5644Y0 = ((Integer) obj).intValue();
            E.n nVar = this.f575T;
            if (nVar != null && w.f4543a >= 35) {
                Bundle bundle = new Bundle();
                bundle.putInt("importance", Math.max(0, -this.f5644Y0));
                nVar.a(bundle);
                return;
            }
            return;
        }
        if (i2 == 9) {
            obj.getClass();
            vVar.f5574D = ((Boolean) obj).booleanValue();
            q qVar = new q(vVar.x() ? F.f3951d : vVar.f5573C, -9223372036854775807L, -9223372036854775807L);
            if (vVar.o()) {
                vVar.f5571A = qVar;
                return;
            } else {
                vVar.f5572B = qVar;
                return;
            }
        }
        if (i2 != 10) {
            if (i2 == 11) {
                this.f570O = (E) obj;
                return;
            }
            return;
        }
        obj.getClass();
        int iIntValue = ((Integer) obj).intValue();
        if (vVar.f5593X != iIntValue) {
            vVar.f5593X = iIntValue;
            vVar.W = iIntValue != 0;
            vVar.g();
        }
        if (w.f4543a < 35 || (pVar = this.f5635O0) == null) {
            return;
        }
        LoudnessCodecController loudnessCodecController = (LoudnessCodecController) pVar.f340l;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
            pVar.f340l = null;
        }
        LoudnessCodecController loudnessCodecControllerCreate = LoudnessCodecController.create(iIntValue, a.f2489j, new j(pVar));
        pVar.f340l = loudnessCodecControllerCreate;
        Iterator it = ((HashSet) pVar.f338j).iterator();
        while (it.hasNext()) {
            if (!loudnessCodecControllerCreate.addMediaCodec((MediaCodec) it.next())) {
                it.remove();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0102 A[Catch: i -> 0x0100, TryCatch #0 {i -> 0x0100, blocks: (B:44:0x00d7, B:47:0x00df, B:49:0x00e3, B:51:0x00ec, B:55:0x00fa, B:58:0x0102, B:62:0x0109, B:63:0x010e), top: B:67:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0107  */
    /* JADX WARN: Code duplicated, block: B:61:0x0108  */
    @Override // E.v
    public final void b0(C0136n c0136n, MediaFormat mediaFormat) throws C0161m {
        int iY;
        C0136n c0136n2 = this.f5639T0;
        boolean z2 = true;
        int[] iArr = null;
        if (c0136n2 != null) {
            c0136n = c0136n2;
        } else if (this.f575T != null) {
            mediaFormat.getClass();
            String str = c0136n.f4139n;
            int i2 = c0136n.f4116C;
            if ("audio/raw".equals(str)) {
                iY = c0136n.f4118E;
            } else if (w.f4543a < 24 || !mediaFormat.containsKey("pcm-encoding")) {
                iY = mediaFormat.containsKey("v-bits-per-sample") ? w.y(mediaFormat.getInteger("v-bits-per-sample")) : 2;
            } else {
                iY = mediaFormat.getInteger("pcm-encoding");
            }
            C0135m c0135m = new C0135m();
            c0135m.m = C.m("audio/raw");
            c0135m.f4081D = iY;
            c0135m.f4082E = c0136n.f4119F;
            c0135m.f4083F = c0136n.f4120G;
            c0135m.f4099k = c0136n.f4138l;
            c0135m.f4089a = c0136n.f4127a;
            c0135m.f4090b = c0136n.f4128b;
            c0135m.f4091c = I.j(c0136n.f4129c);
            c0135m.f4092d = c0136n.f4130d;
            c0135m.f4093e = c0136n.f4131e;
            c0135m.f4094f = c0136n.f4132f;
            c0135m.f4079B = mediaFormat.getInteger("channel-count");
            c0135m.f4080C = mediaFormat.getInteger("sample-rate");
            c0136n = new C0136n(c0135m);
            boolean z3 = this.f5636Q0;
            int i3 = c0136n.f4116C;
            if (z3 && i3 == 6 && i2 < 6) {
                iArr = new int[i2];
                for (int i4 = 0; i4 < i2; i4++) {
                    iArr[i4] = i4;
                }
            } else if (this.f5637R0) {
                if (i3 == 3) {
                    iArr = new int[]{0, 2, 1};
                } else if (i3 == 5) {
                    iArr = new int[]{0, 2, 1, 3, 4};
                } else if (i3 == 6) {
                    iArr = new int[]{0, 2, 1, 5, 3, 4};
                } else if (i3 == 7) {
                    iArr = new int[]{0, 2, 1, 6, 5, 3, 4};
                } else if (i3 == 8) {
                    iArr = new int[]{0, 2, 1, 7, 5, 6, 3, 4};
                }
            }
        }
        try {
            int i5 = w.f4543a;
            v vVar = this.f5634N0;
            if (i5 >= 29) {
                if (this.p0) {
                    g0 g0Var = this.m;
                    g0Var.getClass();
                    if (g0Var.f5213a != 0) {
                        g0 g0Var2 = this.m;
                        g0Var2.getClass();
                        int i6 = g0Var2.f5213a;
                        vVar.getClass();
                        if (i5 < 29) {
                            z2 = false;
                        }
                        p044r.k.g(z2);
                        vVar.f5613j = i6;
                    } else {
                        vVar.getClass();
                        if (i5 >= 29) {
                            z2 = false;
                        }
                        p044r.k.g(z2);
                        vVar.f5613j = 0;
                    }
                } else {
                    vVar.getClass();
                    if (i5 >= 29) {
                        z2 = false;
                    }
                    p044r.k.g(z2);
                    vVar.f5613j = 0;
                }
            }
            vVar.d(c0136n, iArr);
        } catch (i e2) {
            throw g(e2, e2.f5491j, false, 5001);
        }
    }

    @Override // p052v.N
    public final void c(F f2) {
        v vVar = this.f5634N0;
        vVar.getClass();
        vVar.f5573C = new F(w.h(f2.f3952a, 0.1f, 8.0f), w.h(f2.f3953b, 0.1f, 8.0f));
        if (vVar.x()) {
            vVar.v();
            return;
        }
        q qVar = new q(f2, -9223372036854775807L, -9223372036854775807L);
        if (vVar.o()) {
            vVar.f5571A = qVar;
        } else {
            vVar.f5572B = qVar;
        }
    }

    @Override // E.v
    public final void c0() {
        this.f5634N0.getClass();
    }

    @Override // p052v.N
    public final F d() {
        return this.f5634N0.f5573C;
    }

    @Override // p052v.N
    public final long e() {
        if (this.f5180q == 2) {
            z0();
        }
        return this.f5640U0;
    }

    @Override // E.v
    public final void e0() {
        this.f5634N0.f5582L = true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    @Override // E.v
    public final boolean i0(long j2, long j3, E.n nVar, ByteBuffer byteBuffer, int i2, int i3, int i4, long j4, boolean z2, boolean z3, C0136n c0136n) throws C0161m {
        int i5;
        int i6;
        byteBuffer.getClass();
        if (this.f5639T0 != null && (i3 & 2) != 0) {
            nVar.getClass();
            nVar.f(i2);
            return true;
        }
        v vVar = this.f5634N0;
        if (z2) {
            if (nVar != null) {
                nVar.f(i2);
            }
            this.f560G0.f5205f += i4;
            vVar.f5582L = true;
            return true;
        }
        try {
            if (!vVar.l(j4, byteBuffer, i4)) {
                return false;
            }
            if (nVar != null) {
                nVar.f(i2);
            }
            this.f560G0.f5204e += i4;
            return true;
        } catch (j e2) {
            C0136n c0136n2 = this.f5638S0;
            if (this.p0) {
                g0 g0Var = this.m;
                g0Var.getClass();
                if (g0Var.f5213a != 0) {
                    i6 = 5004;
                } else {
                    i6 = 5001;
                }
            } else {
                i6 = 5001;
            }
            throw g(e2, c0136n2, e2.f5493k, i6);
        } catch (k e3) {
            if (this.p0) {
                g0 g0Var2 = this.m;
                g0Var2.getClass();
                if (g0Var2.f5213a != 0) {
                    i5 = 5003;
                } else {
                    i5 = 5002;
                }
            } else {
                i5 = 5002;
            }
            throw g(e3, c0136n, e3.f5495k, i5);
        }
    }

    @Override // p052v.AbstractC0154f
    public final String j() {
        return "MediaCodecAudioRenderer";
    }

    @Override // p052v.AbstractC0154f
    public final boolean l() {
        if (!this.f552C0) {
            return false;
        }
        v vVar = this.f5634N0;
        if (vVar.o()) {
            return vVar.f5589S && !vVar.m();
        }
        return true;
    }

    @Override // E.v
    public final void l0() throws C0161m {
        try {
            v vVar = this.f5634N0;
            if (!vVar.f5589S && vVar.o() && vVar.f()) {
                vVar.s();
                vVar.f5589S = true;
            }
        } catch (k e2) {
            throw g(e2, e2.f5496l, e2.f5495k, this.p0 ? 5003 : 5002);
        }
    }

    @Override // E.v, p052v.AbstractC0154f
    public final boolean n() {
        return this.f5634N0.m() || super.n();
    }

    @Override // E.v, p052v.AbstractC0154f
    public final void o() {
        R.y yVar = this.f5633M0;
        this.f5642W0 = true;
        this.f5638S0 = null;
        try {
            this.f5634N0.g();
            try {
                super.o();
            } finally {
                yVar.a(this.f560G0);
            }
        } catch (Throwable th) {
            try {
                super.o();
                throw th;
            } finally {
                yVar.a(this.f560G0);
            }
        }
    }

    @Override // p052v.AbstractC0154f
    public final void p(boolean z2, boolean z3) {
        C0155g c0155g = new C0155g();
        this.f560G0 = c0155g;
        R.y yVar = this.f5633M0;
        Handler handler = yVar.f2117a;
        if (handler != null) {
            handler.post(new g(yVar, c0155g, 0));
        }
        g0 g0Var = this.m;
        g0Var.getClass();
        boolean z4 = g0Var.f5214b;
        v vVar = this.f5634N0;
        if (z4) {
            p044r.k.g(vVar.W);
            if (!vVar.a0) {
                vVar.a0 = true;
                vVar.g();
            }
        } else if (vVar.a0) {
            vVar.a0 = false;
            vVar.g();
        }
        w.j jVar = this.f5178o;
        jVar.getClass();
        vVar.f5619q = jVar;
        p044r.q qVar = this.f5179p;
        qVar.getClass();
        vVar.f5607g.f5518I = qVar;
    }

    @Override // E.v, p052v.AbstractC0154f
    public final void q(long j2, boolean z2) throws C0161m {
        super.q(j2, z2);
        this.f5634N0.g();
        this.f5640U0 = j2;
        this.f5643X0 = false;
        this.f5641V0 = true;
    }

    @Override // p052v.AbstractC0154f
    public final void r() {
        p pVar;
        C0176c c0176c;
        e eVar = this.f5634N0.f5626x;
        if (eVar != null) {
            Context context = eVar.f5473a;
            if (eVar.f5482j) {
                eVar.f5479g = null;
                if (w.f4543a >= 23 && (c0176c = eVar.f5476d) != null) {
                    AudioManager audioManager = (AudioManager) context.getSystemService("audio");
                    audioManager.getClass();
                    audioManager.unregisterAudioDeviceCallback(c0176c);
                }
                context.unregisterReceiver(eVar.f5477e);
                d dVar = eVar.f5478f;
                if (dVar != null) {
                    dVar.f5470a.unregisterContentObserver(dVar);
                }
                eVar.f5482j = false;
            }
        }
        if (w.f4543a < 35 || (pVar = this.f5635O0) == null) {
            return;
        }
        ((HashSet) pVar.f338j).clear();
        LoudnessCodecController loudnessCodecController = (LoudnessCodecController) pVar.f340l;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
        }
    }

    @Override // p052v.AbstractC0154f
    public final void s() {
        v vVar = this.f5634N0;
        this.f5643X0 = false;
        try {
            try {
                G();
                k0();
                c cVar = this.f569N;
                if (cVar != null) {
                    cVar.J(null);
                }
                this.f569N = null;
                if (this.f5642W0) {
                    this.f5642W0 = false;
                    vVar.u();
                }
            } catch (Throwable th) {
                c cVar2 = this.f569N;
                if (cVar2 != null) {
                    cVar2.J(null);
                }
                this.f569N = null;
                throw th;
            }
        } catch (Throwable th2) {
            if (this.f5642W0) {
                this.f5642W0 = false;
                vVar.u();
            }
            throw th2;
        }
    }

    @Override // E.v
    public final boolean s0(C0136n c0136n) {
        g0 g0Var = this.m;
        g0Var.getClass();
        if (g0Var.f5213a != 0) {
            int iX0 = x0(c0136n);
            if ((iX0 & 512) != 0) {
                g0 g0Var2 = this.m;
                g0Var2.getClass();
                if (g0Var2.f5213a == 2 || (iX0 & 1024) != 0 || (c0136n.f4119F == 0 && c0136n.f4120G == 0)) {
                    return true;
                }
            }
        }
        return this.f5634N0.i(c0136n) != 0;
    }

    @Override // p052v.AbstractC0154f
    public final void t() {
        this.f5634N0.r();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0059  */
    /* JADX WARN: Code duplicated, block: B:47:0x00af  */
    @Override // E.v
    public final int t0(k kVar, C0136n c0136n) {
        int iX0;
        Z zG;
        boolean z2;
        boolean z3;
        int iF = AbstractC0154f.f(1, 0, 0, 0);
        String str = c0136n.f4139n;
        String str2 = c0136n.f4139n;
        if (!C.i(str)) {
            return AbstractC0154f.f(0, 0, 0, 0);
        }
        int i2 = c0136n.f4125L;
        boolean z4 = i2 != 0;
        boolean z5 = i2 == 0 || i2 == 2;
        int i3 = 8;
        v vVar = this.f5634N0;
        if (z5) {
            if (z4) {
                List listE = D.e("audio/raw", false, false);
                if ((listE.isEmpty() ? null : (q) listE.get(0)) == null) {
                    iX0 = 0;
                }
            }
            iX0 = x0(c0136n);
            if (vVar.i(c0136n) != 0) {
                return AbstractC0154f.f(4, 8, 32, iX0);
            }
        } else {
            iX0 = 0;
        }
        if ("audio/raw".equals(str2) && vVar.i(c0136n) == 0) {
            return iF;
        }
        int i4 = c0136n.f4116C;
        int i5 = c0136n.f4117D;
        C0135m c0135m = new C0135m();
        c0135m.m = C.m("audio/raw");
        c0135m.f4079B = i4;
        c0135m.f4080C = i5;
        c0135m.f4081D = 2;
        if (vVar.i(new C0136n(c0135m)) == 0) {
            return iF;
        }
        if (str2 == null) {
            zG = Z.f2178n;
        } else if (vVar.i(c0136n) != 0) {
            List listE2 = D.e("audio/raw", false, false);
            q qVar = listE2.isEmpty() ? null : (q) listE2.get(0);
            if (qVar != null) {
                zG = I.n(qVar);
            } else {
                zG = D.g(kVar, c0136n, false, false);
            }
        } else {
            zG = D.g(kVar, c0136n, false, false);
        }
        if (zG.isEmpty()) {
            return iF;
        }
        if (!z5) {
            return AbstractC0154f.f(2, 0, 0, 0);
        }
        q qVar2 = (q) zG.get(0);
        boolean zD = qVar2.d(c0136n);
        if (!zD) {
            int i6 = 1;
            while (true) {
                if (i6 >= zG.m) {
                    z2 = zD;
                    z3 = true;
                    break;
                }
                q qVar3 = (q) zG.get(i6);
                if (qVar3.d(c0136n)) {
                    z3 = false;
                    qVar2 = qVar3;
                    z2 = true;
                    break;
                }
                i6++;
            }
        } else {
            z2 = zD;
            z3 = true;
            break;
        }
        int i7 = z2 ? 4 : 3;
        if (z2 && qVar2.e(c0136n)) {
            i3 = 16;
        }
        return (qVar2.f535g ? 64 : 0) | i7 | i3 | 32 | (z3 ? 128 : 0) | iX0;
    }

    @Override // p052v.AbstractC0154f
    public final void u() {
        z0();
        v vVar = this.f5634N0;
        vVar.f5592V = false;
        if (vVar.o()) {
            n nVar = vVar.f5607g;
            nVar.d();
            if (nVar.f5541x == -9223372036854775807L) {
                m mVar = nVar.f5523e;
                mVar.getClass();
                mVar.a();
            } else {
                nVar.f5543z = nVar.b();
                if (!v.p(vVar.f5624v)) {
                    return;
                }
            }
            vVar.f5624v.pause();
        }
    }

    public final int x0(C0136n c0136n) {
        f fVarH = this.f5634N0.h(c0136n);
        if (!fVarH.f5484a) {
            return 0;
        }
        int i2 = fVarH.f5485b ? 1536 : 512;
        return fVarH.f5486c ? i2 | 2048 : i2;
    }

    public final int y0(q qVar, C0136n c0136n) {
        int i2;
        if (!"OMX.google.raw.decoder".equals(qVar.f529a) || (i2 = w.f4543a) >= 24 || (i2 == 23 && w.I(this.f5632L0))) {
            return c0136n.f4140o;
        }
        return -1;
    }

    public final void z0() {
        long j2;
        long jMax;
        long j3;
        boolean zL = l();
        v vVar = this.f5634N0;
        p pVar = vVar.f5597b;
        if (!vVar.o() || vVar.f5583M) {
            j2 = Long.MIN_VALUE;
            jMax = Long.MIN_VALUE;
        } else {
            long jMin = Math.min(vVar.f5607g.a(zL), w.P(vVar.k(), vVar.f5622t.f5550e));
            ArrayDeque arrayDeque = vVar.f5609h;
            while (!arrayDeque.isEmpty() && jMin >= ((q) arrayDeque.getFirst()).f5560c) {
                vVar.f5572B = (q) arrayDeque.remove();
            }
            q qVar = vVar.f5572B;
            long jR = jMin - qVar.f5560c;
            long jW = w.w(jR, qVar.f5558a.f3952a);
            if (arrayDeque.isEmpty()) {
                g gVar = (g) pVar.f340l;
                if (!gVar.a()) {
                    j2 = Long.MIN_VALUE;
                } else if (gVar.f4337o >= 1024) {
                    long j4 = gVar.f4336n;
                    p040p.f fVar = gVar.f4333j;
                    fVar.getClass();
                    long j5 = j4 - ((long) ((fVar.f4313k * fVar.f4304b) * 2));
                    int i2 = gVar.f4331h.f4291a;
                    int i3 = gVar.f4330g.f4291a;
                    if (i2 == i3) {
                        jR = w.R(jR, j5, gVar.f4337o, RoundingMode.DOWN);
                        j2 = Long.MIN_VALUE;
                    } else {
                        j2 = Long.MIN_VALUE;
                        jR = w.R(jR, j5 * ((long) i2), gVar.f4337o * ((long) i3), RoundingMode.DOWN);
                    }
                } else {
                    j2 = Long.MIN_VALUE;
                    jR = (long) (((double) gVar.f4326c) * jR);
                }
                q qVar2 = vVar.f5572B;
                j3 = qVar2.f5559b + jR;
                qVar2.f5561d = jR - jW;
            } else {
                j2 = Long.MIN_VALUE;
                q qVar3 = vVar.f5572B;
                j3 = qVar3.f5559b + jW + qVar3.f5561d;
            }
            long j6 = ((A) pVar.f339k).f5447q;
            jMax = w.P(j6, vVar.f5622t.f5550e) + j3;
            long j7 = vVar.f5608g0;
            if (j6 > j7) {
                long jP = w.P(j6 - j7, vVar.f5622t.f5550e);
                vVar.f5608g0 = j6;
                vVar.f5610h0 += jP;
                if (vVar.f5612i0 == null) {
                    vVar.f5612i0 = new Handler(Looper.myLooper());
                }
                vVar.f5612i0.removeCallbacksAndMessages(null);
                vVar.f5612i0.postDelayed(new r(vVar, 10), 100L);
            }
        }
        if (jMax != j2) {
            if (!this.f5641V0) {
                jMax = Math.max(this.f5640U0, jMax);
            }
            this.f5640U0 = jMax;
            this.f5641V0 = false;
        }
    }

    @Override // p052v.AbstractC0154f
    public final N i() {
        return this;
    }
}
