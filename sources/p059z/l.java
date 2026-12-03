package p059z;

import S0.I;
import android.net.Uri;
import java.util.ArrayList;
import p037o.C0136n;
import p055x.x;
import p057y.h;

/* JADX INFO: loaded from: classes.dex */
public final class l extends m {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final j f5889o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final x f5890p;

    public l(C0136n c0136n, I i2, r rVar, ArrayList arrayList) {
        super(c0136n, i2, rVar, arrayList);
        Uri.parse(((b) i2.get(0)).f5842a);
        long j2 = rVar.f5908e;
        j jVar = j2 <= 0 ? null : new j(rVar.f5907d, j2, null);
        this.f5889o = jVar;
        this.f5890p = jVar == null ? new x(new j(0L, -1L, null)) : null;
    }

    @Override // p059z.m
    public final String c() {
        return null;
    }

    @Override // p059z.m
    public final h d() {
        return this.f5890p;
    }

    @Override // p059z.m
    public final j e() {
        return this.f5889o;
    }
}
