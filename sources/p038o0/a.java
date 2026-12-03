package p038o0;

import T.B;
import T.C;
import T.D;
import java.math.BigInteger;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class a implements C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f4231a;

    public a(b bVar) {
        this.f4231a = bVar;
    }

    @Override // T.C
    public final boolean f() {
        return true;
    }

    @Override // T.C
    public final B h(long j2) {
        b bVar = this.f4231a;
        long j3 = (((long) bVar.m.f4270i) * j2) / 1000000;
        long j4 = bVar.f4233k;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(j3);
        long j5 = bVar.f4234l;
        D d2 = new D(j2, w.j((bigIntegerValueOf.multiply(BigInteger.valueOf(j5 - j4)).divide(BigInteger.valueOf(bVar.f4236o)).longValue() + j4) - 30000, bVar.f4233k, j5 - 1));
        return new B(d2, d2);
    }

    @Override // T.C
    public final long k() {
        b bVar = this.f4231a;
        return (bVar.f4236o * 1000000) / ((long) bVar.m.f4270i);
    }
}
