package E;

import L.b0;
import L.c0;
import T.C0109l;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p037o.C0135m;
import p037o.C0136n;
import p060z0.C0178b;
import p060z0.C0181e;
import p060z0.C0182f;
import p060z0.F;

/* JADX INFO: loaded from: classes.dex */
public final class B implements A, c0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f476j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f477k;

    public /* synthetic */ B(int i2, Object obj) {
        this.f476j = i2;
        this.f477k = obj;
    }

    @Override // L.c0
    public void a() throws B.y {
        B.y yVar = ((H.v) this.f477k).f851u;
        if (yVar != null) {
            throw yVar;
        }
    }

    public void b(long j2) {
        int i2 = this.f476j;
        long[] jArr = (long[]) this.f477k;
        if (i2 == jArr.length) {
            this.f477k = Arrays.copyOf(jArr, i2 * 2);
        }
        long[] jArr2 = (long[]) this.f477k;
        int i3 = this.f476j;
        this.f476j = i3 + 1;
        jArr2[i3] = j2;
    }

    public void c(long[] jArr) {
        int length = this.f476j + jArr.length;
        long[] jArr2 = (long[]) this.f477k;
        if (length > jArr2.length) {
            this.f477k = Arrays.copyOf(jArr2, Math.max(jArr2.length * 2, length));
        }
        System.arraycopy(jArr, 0, (long[]) this.f477k, this.f476j, jArr.length);
        this.f476j = length;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x005d  */
    public F d(int i2, p044r.n nVar) {
        String str = (String) nVar.f4522b;
        if (i2 != 2) {
            if (i2 == 3 || i2 == 4) {
                return new p060z0.w(new p060z0.t(str, nVar.e()));
            }
            if (i2 == 21) {
                return new p060z0.w(new p060z0.g());
            }
            if (i2 == 27) {
                if (h(4)) {
                    return null;
                }
                return new p060z0.w(new p060z0.p(new C.p(g(nVar)), h(1), h(8)));
            }
            if (i2 == 36) {
                return new p060z0.w(new p060z0.r(new C.p(g(nVar))));
            }
            if (i2 == 45) {
                return new p060z0.w(new p060z0.u());
            }
            if (i2 == 89) {
                return new p060z0.w(new p060z0.g((List) nVar.f4523c));
            }
            if (i2 == 172) {
                return new p060z0.w(new C0178b(nVar.e(), 1, str));
            }
            if (i2 == 257) {
                return new p060z0.B(new C.p("application/vnd.dvb.ait"));
            }
            if (i2 != 138) {
                if (i2 == 139) {
                    return new p060z0.w(new C0182f(nVar.e(), 5408, str));
                }
                switch (i2) {
                    case 15:
                        if (h(2)) {
                            return null;
                        }
                        return new p060z0.w(new C0181e(nVar.e(), str, false));
                    case 16:
                        return new p060z0.w(new p060z0.m(new p031l1.n(g(nVar))));
                    case 17:
                        if (h(2)) {
                            return null;
                        }
                        return new p060z0.w(new p060z0.s(str, nVar.e()));
                    default:
                        switch (i2) {
                            case 128:
                                break;
                            case 129:
                                return new p060z0.w(new C0178b(nVar.e(), 0, str));
                            case 130:
                                if (!h(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i2) {
                                    case 134:
                                        if (h(16)) {
                                            return null;
                                        }
                                        return new p060z0.B(new C.p("application/x-scte35"));
                                    case 135:
                                        return new p060z0.w(new C0178b(nVar.e(), 0, str));
                                    case 136:
                                        break;
                                    default:
                                        return null;
                                }
                                break;
                        }
                        break;
                }
            }
            return new p060z0.w(new C0182f(nVar.e(), 4096, str));
        }
        return new p060z0.w(new p060z0.j(new p031l1.n(g(nVar))));
    }

    @Override // E.A
    public MediaCodecInfo e(int i2) {
        if (((MediaCodecInfo[]) this.f477k) == null) {
            this.f477k = new MediaCodecList(this.f476j).getCodecInfos();
        }
        return ((MediaCodecInfo[]) this.f477k)[i2];
    }

    public long f(int i2) {
        if (i2 >= 0 && i2 < this.f476j) {
            return ((long[]) this.f477k)[i2];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i2 + ", size is " + this.f476j);
    }

    public List g(p044r.n nVar) {
        String str;
        int i2;
        List listSingletonList;
        List list = (List) this.f477k;
        if (h(32)) {
            return list;
        }
        p044r.o oVar = new p044r.o((byte[]) nVar.f4524d);
        while (oVar.a() > 0) {
            int iU = oVar.u();
            int iU2 = oVar.f4529b + oVar.u();
            if (iU == 134) {
                ArrayList arrayList = new ArrayList();
                int iU3 = oVar.u() & 31;
                for (int i3 = 0; i3 < iU3; i3++) {
                    String strS = oVar.s(3, StandardCharsets.UTF_8);
                    int iU4 = oVar.u();
                    boolean z2 = (iU4 & 128) != 0;
                    if (z2) {
                        i2 = iU4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i2 = 1;
                    }
                    byte bU = (byte) oVar.u();
                    oVar.H(1);
                    if (z2) {
                        boolean z3 = (bU & 64) != 0;
                        byte[] bArr = p044r.a.f4489a;
                        listSingletonList = Collections.singletonList(z3 ? new byte[]{1} : new byte[]{0});
                    } else {
                        listSingletonList = null;
                    }
                    C0135m c0135m = new C0135m();
                    c0135m.m = p037o.C.m(str);
                    c0135m.f4092d = strS;
                    c0135m.f4084G = i2;
                    c0135m.f4103p = listSingletonList;
                    arrayList.add(new C0136n(c0135m));
                }
                list = arrayList;
            }
            oVar.G(iU2);
        }
        return list;
    }

    public boolean h(int i2) {
        return (i2 & this.f476j) != 0;
    }

    public long i(C0109l c0109l) {
        p044r.o oVar = (p044r.o) this.f477k;
        int i2 = 0;
        c0109l.x(oVar.f4528a, 0, 1, false);
        int i3 = oVar.f4528a[0] & 255;
        if (i3 == 0) {
            return Long.MIN_VALUE;
        }
        int i4 = 128;
        int i5 = 0;
        while ((i3 & i4) == 0) {
            i4 >>= 1;
            i5++;
        }
        int i6 = i3 & (~i4);
        c0109l.x(oVar.f4528a, 1, i5, false);
        while (i2 < i5) {
            i2++;
            i6 = (oVar.f4528a[i2] & 255) + (i6 << 8);
        }
        this.f476j = i5 + 1 + this.f476j;
        return i6;
    }

    @Override // L.c0
    public boolean j() {
        H.v vVar = (H.v) this.f477k;
        int i2 = this.f476j;
        if (vVar.f856z) {
            return false;
        }
        H.u uVar = (H.u) vVar.f844n.get(i2);
        return uVar.f832c.r(uVar.f833d);
    }

    @Override // L.c0
    public int k(p031l1.n nVar, p050u.f fVar, int i2) {
        H.v vVar = (H.v) this.f477k;
        int i3 = this.f476j;
        if (vVar.f856z) {
            return -3;
        }
        H.u uVar = (H.u) vVar.f844n.get(i3);
        return uVar.f832c.w(nVar, fVar, i2, uVar.f833d);
    }

    @Override // E.A
    public boolean q(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    @Override // E.A
    public int r() {
        if (((MediaCodecInfo[]) this.f477k) == null) {
            this.f477k = new MediaCodecList(this.f476j).getCodecInfos();
        }
        return ((MediaCodecInfo[]) this.f477k).length;
    }

    @Override // L.c0
    public int s(long j2) {
        H.v vVar = (H.v) this.f477k;
        int i2 = this.f476j;
        if (vVar.f856z) {
            return -3;
        }
        H.u uVar = (H.u) vVar.f844n.get(i2);
        b0 b0Var = uVar.f832c;
        int iP = b0Var.p(j2, uVar.f833d);
        b0Var.B(iP);
        return iP;
    }

    @Override // E.A
    public boolean x(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    @Override // E.A
    public boolean y() {
        return true;
    }

    public /* synthetic */ B(Object obj, int i2) {
        this.f477k = obj;
        this.f476j = i2;
    }

    public B(int i2) {
        this.f477k = new long[i2];
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public B(int i2, boolean z2) {
        this(32);
        switch (i2) {
            case 5:
                break;
            default:
                this.f477k = new p044r.o(8);
                break;
        }
    }
}
