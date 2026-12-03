package B0;

import T.C0109l;
import T.E;
import T.o;
import T.p;
import T.q;
import T.s;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes.dex */
public final class a implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p044r.o f244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E f245c;

    public a(int i2) {
        this.f243a = i2;
        switch (i2) {
            case 1:
                this.f244b = new p044r.o(4);
                this.f245c = new E(-1, -1, "image/avif");
                break;
            case 2:
                this.f244b = new p044r.o(4);
                this.f245c = new E(-1, -1, "image/heif");
                break;
            default:
                this.f244b = new p044r.o(4);
                this.f245c = new E(-1, -1, "image/webp");
                break;
        }
    }

    @Override // T.o
    public final void a(long j2, long j3) {
        switch (this.f243a) {
            case 0:
                this.f245c.a(j2, j3);
                break;
            case 1:
                this.f245c.a(j2, j3);
                break;
            default:
                this.f245c.a(j2, j3);
                break;
        }
    }

    @Override // T.o
    public final void c(q qVar) {
        switch (this.f243a) {
            case 0:
                this.f245c.c(qVar);
                break;
            case 1:
                this.f245c.c(qVar);
                break;
            default:
                this.f245c.c(qVar);
                break;
        }
    }

    @Override // T.o
    public final boolean g(p pVar) throws EOFException, InterruptedIOException {
        switch (this.f243a) {
            case 0:
                p044r.o oVar = this.f244b;
                oVar.D(4);
                C0109l c0109l = (C0109l) pVar;
                c0109l.x(oVar.f4528a, 0, 4, false);
                if (oVar.w() != 1380533830) {
                    return false;
                }
                c0109l.a(4, false);
                oVar.D(4);
                c0109l.x(oVar.f4528a, 0, 4, false);
                return oVar.w() == 1464156752;
            case 1:
                C0109l c0109l2 = (C0109l) pVar;
                c0109l2.a(4, false);
                p044r.o oVar2 = this.f244b;
                oVar2.D(4);
                c0109l2.x(oVar2.f4528a, 0, 4, false);
                if (oVar2.w() != 1718909296) {
                    return false;
                }
                oVar2.D(4);
                c0109l2.x(oVar2.f4528a, 0, 4, false);
                return oVar2.w() == ((long) 1635150182);
            default:
                C0109l c0109l3 = (C0109l) pVar;
                c0109l3.a(4, false);
                p044r.o oVar3 = this.f244b;
                oVar3.D(4);
                c0109l3.x(oVar3.f4528a, 0, 4, false);
                if (oVar3.w() != 1718909296) {
                    return false;
                }
                oVar3.D(4);
                c0109l3.x(oVar3.f4528a, 0, 4, false);
                return oVar3.w() == ((long) 1751476579);
        }
    }

    @Override // T.o
    public final int i(p pVar, s sVar) {
        switch (this.f243a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f245c.i(pVar, sVar);
    }

    @Override // T.o
    public final void release() {
        int i2 = this.f243a;
    }

    private final void b() {
    }

    private final void d() {
    }

    private final void f() {
    }
}
