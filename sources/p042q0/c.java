package p042q0;

import D.b;
import E.w;
import java.util.List;
import p045r0.h;
import p050u.g;

/* JADX INFO: loaded from: classes.dex */
public final class c extends g implements d {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public d f4416n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f4417o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f4418p = 1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Object f4419q;

    public /* synthetic */ c() {
    }

    @Override // p042q0.d
    public final int a(long j2) {
        d dVar = this.f4416n;
        dVar.getClass();
        return dVar.a(j2 - this.f4417o);
    }

    @Override // p042q0.d
    public final long d(int i2) {
        d dVar = this.f4416n;
        dVar.getClass();
        return dVar.d(i2) + this.f4417o;
    }

    @Override // p042q0.d
    public final List e(long j2) {
        d dVar = this.f4416n;
        dVar.getClass();
        return dVar.e(j2 - this.f4417o);
    }

    @Override // p042q0.d
    public final int f() {
        d dVar = this.f4416n;
        dVar.getClass();
        return dVar.f();
    }

    @Override // p050u.g
    public final void h() {
        this.f4657k = 0;
        this.f4879l = 0L;
        this.m = false;
        this.f4416n = null;
    }

    @Override // p050u.g
    public final void i() {
        switch (this.f4418p) {
            case 0:
                ((b) this.f4419q).k(this);
                break;
            default:
                h hVar = (h) ((w) this.f4419q).f606k;
                hVar.getClass();
                h();
                hVar.f4638b.add(this);
                break;
        }
    }

    public c(b bVar) {
        this.f4419q = bVar;
    }
}
