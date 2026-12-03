package K1;

/* JADX INFO: renamed from: K1.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0035p extends w1.a implements w1.f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0034o f1162k = new C0034o(w1.e.f5438j, C0033n.f1159k);

    public AbstractC0035p() {
        super(w1.e.f5438j);
    }

    @Override // w1.a, w1.i
    public final w1.g d(w1.h hVar) {
        w1.g gVarA;
        E1.h.e(hVar, "key");
        if (hVar instanceof C0034o) {
            C0034o c0034o = (C0034o) hVar;
            w1.h hVar2 = this.f5434j;
            if ((hVar2 == c0034o || c0034o.f1161k == hVar2) && (gVarA = c0034o.a(this)) != null) {
                return gVarA;
            }
        } else if (w1.e.f5438j == hVar) {
            return this;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0019, code lost:
    
        if (r3.a(r2) == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x001e, code lost:
    
        if (w1.e.f5438j == r3) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0022, code lost:
    
        return w1.j.f5439j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0023, code lost:
    
        return r2;
     */
    @Override // w1.a, w1.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final w1.i e(w1.h hVar) {
        E1.h.e(hVar, "key");
        if (hVar instanceof C0034o) {
            C0034o c0034o = (C0034o) hVar;
            w1.h hVar2 = this.f5434j;
            if (hVar2 != c0034o) {
                if (c0034o.f1161k != hVar2) {
                    return this;
                }
            }
        }
    }

    public abstract void f(w1.i iVar, Runnable runnable);

    public boolean g() {
        return !(this instanceof b0);
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0038t.a(this);
    }
}
