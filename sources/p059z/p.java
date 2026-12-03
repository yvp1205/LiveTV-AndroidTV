package p059z;

import U0.a;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;
import p037o.C0136n;

/* JADX INFO: loaded from: classes.dex */
public final class p extends n {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C.p f5902j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C.p f5903k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f5904l;

    public p(j jVar, long j2, long j3, long j4, long j5, long j6, List list, long j7, C.p pVar, C.p pVar2, long j8, long j9) {
        super(jVar, j2, j3, j4, j6, list, j7, j8, j9);
        this.f5902j = pVar;
        this.f5903k = pVar2;
        this.f5904l = j5;
    }

    @Override // p059z.s
    public final j a(m mVar) {
        C.p pVar = this.f5902j;
        if (pVar == null) {
            return this.f5909a;
        }
        C0136n c0136n = mVar.f5891j;
        return new j(0L, -1L, pVar.h(c0136n.f4127a, 0L, c0136n.f4136j, 0L));
    }

    @Override // p059z.n
    public final long d(long j2) {
        List list = this.f5897f;
        if (list != null) {
            return list.size();
        }
        long j3 = this.f5904l;
        if (j3 != -1) {
            return (j3 - this.f5895d) + 1;
        }
        if (j2 == -9223372036854775807L) {
            return -1L;
        }
        BigInteger bigIntegerMultiply = BigInteger.valueOf(j2).multiply(BigInteger.valueOf(this.f5910b));
        BigInteger bigIntegerMultiply2 = BigInteger.valueOf(this.f5896e).multiply(BigInteger.valueOf(1000000L));
        RoundingMode roundingMode = RoundingMode.CEILING;
        int i2 = a.f2438a;
        return new BigDecimal(bigIntegerMultiply).divide(new BigDecimal(bigIntegerMultiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override // p059z.n
    public final j h(k kVar, long j2) {
        long j3 = this.f5895d;
        List list = this.f5897f;
        long j4 = list != null ? ((q) list.get((int) (j2 - j3))).f5905a : (j2 - j3) * this.f5896e;
        C0136n c0136n = kVar.f5891j;
        return new j(0L, -1L, this.f5903k.h(c0136n.f4127a, j2, c0136n.f4136j, j4));
    }
}
