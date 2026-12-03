package R0;

import R.m;

/* JADX INFO: loaded from: classes.dex */
public final class j implements h {
    public static final m m = new m(1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f2132j = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile h f2133k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f2134l;

    public j(h hVar) {
        this.f2133k = hVar;
    }

    @Override // R0.h
    public final Object get() {
        h hVar = this.f2133k;
        m mVar = m;
        if (hVar != mVar) {
            synchronized (this.f2132j) {
                try {
                    if (this.f2133k != mVar) {
                        Object obj = this.f2133k.get();
                        this.f2134l = obj;
                        this.f2133k = mVar;
                        return obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f2134l;
    }

    public final String toString() {
        Object obj = this.f2133k;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == m) {
            obj = "<supplier that returned " + this.f2134l + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
