package T;

/* JADX INFO: loaded from: classes.dex */
public class t implements C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2386c;

    public /* synthetic */ t(Object obj, long j2, int i2) {
        this.f2384a = i2;
        this.f2386c = obj;
        this.f2385b = j2;
    }

    @Override // T.C
    public final boolean f() {
        switch (this.f2384a) {
            case 0:
                return true;
            case 1:
                return false;
            default:
                return true;
        }
    }

    @Override // T.C
    public final B h(long j2) {
        switch (this.f2384a) {
            case 0:
                u uVar = (u) this.f2386c;
                p044r.k.h(uVar.f2397k);
                C.d dVar = uVar.f2397k;
                long[] jArr = (long[]) dVar.f275k;
                long[] jArr2 = (long[]) dVar.f276l;
                int iE = p044r.w.e(jArr, p044r.w.j((((long) uVar.f2391e) * j2) / 1000000, 0L, uVar.f2396j - 1), false);
                long j3 = iE == -1 ? 0L : jArr[iE];
                long j4 = iE != -1 ? jArr2[iE] : 0L;
                int i2 = uVar.f2391e;
                long j5 = (j3 * 1000000) / ((long) i2);
                long j6 = this.f2385b;
                D d2 = new D(j5, j4 + j6);
                if (j5 == j2 || iE == jArr.length - 1) {
                    return new B(d2, d2);
                }
                int i3 = iE + 1;
                return new B(d2, new D((jArr[i3] * 1000000) / ((long) i2), j6 + jArr2[i3]));
            case 1:
                return (B) this.f2386c;
            default:
                V.b bVar = (V.b) this.f2386c;
                B b2 = bVar.f2451i[0].b(j2);
                int i4 = 1;
                while (true) {
                    V.e[] eVarArr = bVar.f2451i;
                    if (i4 >= eVarArr.length) {
                        return b2;
                    }
                    B b3 = eVarArr[i4].b(j2);
                    if (b3.f2265a.f2269b < b2.f2265a.f2269b) {
                        b2 = b3;
                    }
                    i4++;
                }
                break;
        }
    }

    @Override // T.C
    public final long k() {
        switch (this.f2384a) {
            case 0:
                return ((u) this.f2386c).b();
            case 1:
                return this.f2385b;
            default:
                return this.f2385b;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t(long j2) {
        this(j2, 0L);
        this.f2384a = 1;
    }

    public t(long j2, long j3) {
        this.f2384a = 1;
        this.f2385b = j2;
        D d2 = j3 == 0 ? D.f2267c : new D(0L, j3);
        this.f2386c = new B(d2, d2);
    }
}
