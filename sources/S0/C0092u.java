package S0;

import java.util.Map;

/* JADX INFO: renamed from: S0.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0092u extends AbstractC0085m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f2241j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2242k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0093v f2243l;

    public C0092u(C0093v c0093v, int i2) {
        this.f2243l = c0093v;
        Object obj = C0093v.f2244s;
        this.f2241j = c0093v.j()[i2];
        this.f2242k = i2;
    }

    public final void a() {
        int i2 = this.f2242k;
        Object obj = this.f2241j;
        C0093v c0093v = this.f2243l;
        if (i2 != -1 && i2 < c0093v.size()) {
            if (p000a.a.w(obj, c0093v.j()[this.f2242k])) {
                return;
            }
        }
        Object obj2 = C0093v.f2244s;
        this.f2242k = c0093v.e(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f2241j;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        C0093v c0093v = this.f2243l;
        Map mapC = c0093v.c();
        if (mapC != null) {
            return mapC.get(this.f2241j);
        }
        a();
        int i2 = this.f2242k;
        if (i2 == -1) {
            return null;
        }
        return c0093v.k()[i2];
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        C0093v c0093v = this.f2243l;
        Map mapC = c0093v.c();
        Object obj2 = this.f2241j;
        if (mapC != null) {
            return mapC.put(obj2, obj);
        }
        a();
        int i2 = this.f2242k;
        if (i2 == -1) {
            c0093v.put(obj2, obj);
            return null;
        }
        Object obj3 = c0093v.k()[i2];
        c0093v.k()[this.f2242k] = obj;
        return obj3;
    }
}
