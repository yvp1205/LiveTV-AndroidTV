package p059z;

import S0.I;
import java.math.RoundingMode;
import java.util.Collections;
import java.util.List;
import p037o.C0136n;
import p044r.k;
import p044r.w;
import p057y.h;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0136n f5891j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final I f5892k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f5893l;
    public final List m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final j f5894n;

    public m(C0136n c0136n, List list, s sVar, List list2) {
        k.c(!list.isEmpty());
        this.f5891j = c0136n;
        this.f5892k = I.j(list);
        this.m = list2 == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list2);
        this.f5894n = sVar.a(this);
        long j2 = sVar.f5911c;
        long j3 = sVar.f5910b;
        int i2 = w.f4543a;
        this.f5893l = w.R(j2, 1000000L, j3, RoundingMode.DOWN);
    }

    public abstract String c();

    public abstract h d();

    public abstract j e();
}
