package p004b1;

import p001a1.AbstractActivityC0114e;
import p037o.F;
import p044r.q;
import p052v.J;
import p052v.N;
import p052v.i0;

/* JADX INFO: loaded from: classes.dex */
public final class g implements N {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2808j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2809k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f2810l;
    public Object m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Object f2811n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Object f2812o;

    public g(J j2, q qVar) {
        this.m = j2;
        this.f2810l = new i0(qVar);
        this.f2808j = true;
    }

    @Override // p052v.N
    public boolean a() {
        if (this.f2808j) {
            ((i0) this.f2810l).getClass();
            return false;
        }
        N n2 = (N) this.f2812o;
        n2.getClass();
        return n2.a();
    }

    @Override // p052v.N
    public void c(F f2) {
        N n2 = (N) this.f2812o;
        if (n2 != null) {
            n2.c(f2);
            f2 = ((N) this.f2812o).d();
        }
        ((i0) this.f2810l).c(f2);
    }

    @Override // p052v.N
    public F d() {
        N n2 = (N) this.f2812o;
        return n2 != null ? n2.d() : ((i0) this.f2810l).f5239n;
    }

    @Override // p052v.N
    public long e() {
        if (this.f2808j) {
            return ((i0) this.f2810l).e();
        }
        N n2 = (N) this.f2812o;
        n2.getClass();
        return n2.e();
    }

    public g(AbstractActivityC0114e abstractActivityC0114e) {
        this.f2808j = true;
        this.f2809k = false;
        this.f2810l = abstractActivityC0114e;
    }
}
