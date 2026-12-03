package S0;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends M {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Object[] f2206r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final f0 f2207s;
    public final transient Object[] m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final transient int f2208n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final transient Object[] f2209o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final transient int f2210p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final transient int f2211q;

    static {
        Object[] objArr = new Object[0];
        f2206r = objArr;
        f2207s = new f0(0, 0, 0, objArr, objArr);
    }

    public f0(int i2, int i3, int i4, Object[] objArr, Object[] objArr2) {
        this.m = objArr;
        this.f2208n = i2;
        this.f2209o = objArr2;
        this.f2210p = i3;
        this.f2211q = i4;
    }

    @Override // S0.D
    public final int b(int i2, Object[] objArr) {
        Object[] objArr2 = this.m;
        int i3 = this.f2211q;
        System.arraycopy(objArr2, 0, objArr, i2, i3);
        return i2 + i3;
    }

    @Override // S0.D
    public final Object[] c() {
        return this.m;
    }

    @Override // S0.D, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f2209o;
            if (objArr.length != 0) {
                int iR = r.r(obj);
                while (true) {
                    int i2 = iR & this.f2210p;
                    Object obj2 = objArr[i2];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iR = i2 + 1;
                }
            }
        }
        return false;
    }

    @Override // S0.D
    public final int d() {
        return this.f2211q;
    }

    @Override // S0.D
    public final int e() {
        return 0;
    }

    @Override // S0.D
    public final boolean f() {
        return false;
    }

    @Override // S0.D
    /* JADX INFO: renamed from: g */
    public final n0 iterator() {
        return a().listIterator(0);
    }

    @Override // S0.M, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f2208n;
    }

    @Override // S0.M
    public final I k() {
        return I.h(this.f2211q, this.m);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f2211q;
    }
}
