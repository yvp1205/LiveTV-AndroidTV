package R0;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class i implements h, Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final transient Object f2129j = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h f2130k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile transient boolean f2131l;
    public transient Object m;

    public i(h hVar) {
        this.f2130k = hVar;
    }

    @Override // R0.h
    public final Object get() {
        if (!this.f2131l) {
            synchronized (this.f2129j) {
                try {
                    if (!this.f2131l) {
                        Object obj = this.f2130k.get();
                        this.m = obj;
                        this.f2131l = true;
                        return obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.m;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (this.f2131l) {
            obj = "<supplier that returned " + this.m + ">";
        } else {
            obj = this.f2130k;
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
