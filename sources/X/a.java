package X;

import T.E;
import T.o;
import T.p;
import T.q;
import T.s;

/* JADX INFO: loaded from: classes.dex */
public final class a implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f2492b;

    public a(int i2, byte b2) {
        this.f2491a = i2;
        switch (i2) {
            case 1:
                this.f2492b = new E(35152, 2, "image/png");
                break;
            default:
                this.f2492b = new E(16973, 2, "image/bmp");
                break;
        }
    }

    @Override // T.o
    public final void a(long j2, long j3) {
        switch (this.f2491a) {
            case 0:
                ((E) this.f2492b).a(j2, j3);
                break;
            case 1:
                ((E) this.f2492b).a(j2, j3);
                break;
            default:
                this.f2492b.a(j2, j3);
                break;
        }
    }

    @Override // T.o
    public final void c(q qVar) {
        switch (this.f2491a) {
            case 0:
                ((E) this.f2492b).c(qVar);
                break;
            case 1:
                ((E) this.f2492b).c(qVar);
                break;
            default:
                this.f2492b.c(qVar);
                break;
        }
    }

    @Override // T.o
    public final boolean g(p pVar) {
        switch (this.f2491a) {
            case 0:
                return ((E) this.f2492b).g(pVar);
            case 1:
                return ((E) this.f2492b).g(pVar);
            default:
                return this.f2492b.g(pVar);
        }
    }

    @Override // T.o
    public final int i(p pVar, s sVar) {
        switch (this.f2491a) {
            case 0:
                return ((E) this.f2492b).i(pVar, sVar);
            case 1:
                return ((E) this.f2492b).i(pVar, sVar);
            default:
                return this.f2492b.i(pVar, sVar);
        }
    }

    @Override // T.o
    public final void release() {
        switch (this.f2491a) {
            case 0:
            case 1:
                break;
            default:
                this.f2492b.release();
                break;
        }
    }

    public a(int i2) {
        this.f2491a = 2;
        if ((i2 & 1) != 0) {
            this.f2492b = new E(65496, 2, "image/jpeg");
        } else {
            this.f2492b = new p003b0.a();
        }
    }

    private final void b() {
    }

    private final void d() {
    }
}
