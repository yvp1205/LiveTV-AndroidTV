package j0;

import T.K;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p037o.A;
import p037o.B;
import p044r.o;
import p044r.t;

/* JADX INFO: loaded from: classes.dex */
public final class c extends p000a.a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final o f3392o = new o();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final K f3393p = new K();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public t f3394q;

    /* JADX WARN: Code duplicated, block: B:14:0x001a  */
    @Override // p000a.a
    public final B p(p006c0.a aVar, ByteBuffer byteBuffer) {
        int i2;
        A fVar;
        long j2;
        long j3;
        long j4;
        boolean z2;
        boolean z3;
        boolean z4;
        int iA;
        int iU;
        int iU2;
        long jW;
        boolean z5;
        long j5;
        long j6;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        int i3;
        int i4;
        int iU3;
        long j7;
        boolean z10;
        long j8;
        o oVar = this.f3392o;
        K k2 = this.f3393p;
        t tVar = this.f3394q;
        if (tVar != null) {
            long j9 = aVar.f2821s;
            synchronized (tVar) {
                j8 = tVar.f4539b;
            }
            if (j9 != j8) {
                t tVar2 = new t(aVar.f4876p);
                this.f3394q = tVar2;
                tVar2.a(aVar.f4876p - aVar.f2821s);
            }
        } else {
            t tVar3 = new t(aVar.f4876p);
            this.f3394q = tVar3;
            tVar3.a(aVar.f4876p - aVar.f2821s);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        oVar.E(bArrArray, iLimit);
        k2.p(bArrArray, iLimit);
        k2.t(39);
        boolean z11 = true;
        long jI = (((long) k2.i(1)) << 32) | ((long) k2.i(32));
        k2.t(20);
        int i5 = k2.i(12);
        int i6 = k2.i(8);
        oVar.H(14);
        if (i6 == 0) {
            i2 = 0;
            fVar = new f();
        } else if (i6 != 255) {
            long j10 = 1;
            long jW2 = -9223372036854775807L;
            if (i6 == 4) {
                int iU4 = oVar.u();
                ArrayList arrayList = new ArrayList(iU4);
                int i7 = 0;
                while (i7 < iU4) {
                    long jW3 = oVar.w();
                    boolean z12 = (oVar.u() & 128) != 0 ? z11 : false;
                    ArrayList arrayList2 = new ArrayList();
                    if (z12) {
                        j2 = j10;
                        j3 = -9223372036854775807L;
                        j4 = -9223372036854775807L;
                        z2 = false;
                        z3 = false;
                        z4 = false;
                        iA = 0;
                        iU = 0;
                        iU2 = 0;
                    } else {
                        int iU5 = oVar.u();
                        boolean z13 = (iU5 & 128) != 0 ? z11 : false;
                        boolean z14 = (iU5 & 64) != 0 ? z11 : false;
                        boolean z15 = (iU5 & 32) != 0 ? z11 : false;
                        long jW4 = z14 ? oVar.w() : -9223372036854775807L;
                        if (!z14) {
                            int iU6 = oVar.u();
                            ArrayList arrayList3 = new ArrayList(iU6);
                            int i8 = 0;
                            while (i8 < iU6) {
                                arrayList3.add(new g(oVar.w(), oVar.u()));
                                i8++;
                                j10 = j10;
                            }
                            arrayList2 = arrayList3;
                        }
                        j2 = j10;
                        if (z15) {
                            long jU = oVar.u();
                            z5 = (jU & 128) != 0;
                            jW = ((((jU & j2) << 32) | oVar.w()) * 1000) / 90;
                        } else {
                            jW = -9223372036854775807L;
                            z5 = false;
                        }
                        j4 = jW;
                        z4 = z5;
                        iA = oVar.A();
                        z2 = z13;
                        z3 = z14;
                        j3 = jW4;
                        iU = oVar.u();
                        iU2 = oVar.u();
                    }
                    arrayList.add(new h(jW3, z12, z2, z3, arrayList2, j3, z4, j4, iA, iU, iU2));
                    i7++;
                    j10 = j2;
                    z11 = true;
                }
                fVar = new i(arrayList);
            } else if (i6 == 5) {
                t tVar4 = this.f3394q;
                long jW5 = oVar.w();
                boolean z16 = (oVar.u() & 128) != 0;
                List list = Collections.EMPTY_LIST;
                if (z16) {
                    j5 = -9223372036854775807L;
                    j6 = -9223372036854775807L;
                    z6 = false;
                    z7 = false;
                    z8 = false;
                    z9 = false;
                    i3 = 0;
                    i4 = 0;
                    iU3 = 0;
                } else {
                    int iU7 = oVar.u();
                    boolean z17 = (iU7 & 128) != 0;
                    boolean z18 = (iU7 & 64) != 0;
                    boolean z19 = (iU7 & 32) != 0;
                    boolean z20 = (iU7 & 16) != 0;
                    long jD = (!z18 || z20) ? -9223372036854775807L : j.d(jI, oVar);
                    if (z18) {
                        j7 = 90;
                    } else {
                        int iU8 = oVar.u();
                        ArrayList arrayList4 = new ArrayList(iU8);
                        j7 = 90;
                        for (int i9 = 0; i9 < iU8; i9++) {
                            int iU9 = oVar.u();
                            long jD2 = !z20 ? j.d(jI, oVar) : -9223372036854775807L;
                            arrayList4.add(new d(iU9, jD2, tVar4.b(jD2)));
                        }
                        list = arrayList4;
                    }
                    if (z19) {
                        long jU2 = oVar.u();
                        z10 = (jU2 & 128) != 0;
                        jW2 = ((((jU2 & 1) << 32) | oVar.w()) * 1000) / j7;
                    } else {
                        z10 = false;
                    }
                    int iA2 = oVar.A();
                    int iU10 = oVar.u();
                    iU3 = oVar.u();
                    z9 = z10;
                    z6 = z17;
                    i3 = iA2;
                    i4 = iU10;
                    j6 = jW2;
                    long j11 = jD;
                    z8 = z20;
                    z7 = z18;
                    j5 = j11;
                }
                fVar = new e(jW5, z16, z6, z7, z8, j5, tVar4.b(j5), list, z9, j6, i3, i4, iU3);
            } else if (i6 != 6) {
                fVar = null;
            } else {
                t tVar5 = this.f3394q;
                long jD3 = j.d(jI, oVar);
                fVar = new j(jD3, tVar5.b(jD3));
            }
            i2 = 0;
        } else {
            long jW6 = oVar.w();
            int i10 = i5 - 4;
            byte[] bArr = new byte[i10];
            i2 = 0;
            oVar.f(bArr, 0, i10);
            fVar = new a(jW6, bArr, jI);
        }
        if (fVar == null) {
            return new B(new A[i2]);
        }
        A[] aArr = new A[1];
        aArr[i2] = fVar;
        return new B(aArr);
    }
}
