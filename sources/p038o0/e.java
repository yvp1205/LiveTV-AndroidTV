package p038o0;

import T.p;
import java.io.EOFException;
import p031l1.n;
import p044r.k;
import p044r.o;
import p048t.g;
import p048t.h;

/* JADX INFO: loaded from: classes.dex */
public final class e implements g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4248j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4249k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4250l;
    public final Object m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Object f4251n;

    public e(int i2) {
        switch (i2) {
            case 1:
                this.m = new n(5);
                this.f4248j = 8000;
                this.f4249k = 8000;
                break;
            default:
                this.m = new f();
                this.f4251n = new o(new byte[65025], 0);
                this.f4248j = -1;
                break;
        }
    }

    public int a(int i2) {
        int i3;
        int i4 = 0;
        this.f4249k = 0;
        do {
            int i5 = this.f4249k;
            int i6 = i2 + i5;
            f fVar = (f) this.m;
            if (i6 >= fVar.f4254c) {
                break;
            }
            int[] iArr = fVar.f4257f;
            this.f4249k = i5 + 1;
            i3 = iArr[i6];
            i4 += i3;
        } while (i3 == 255);
        return i4;
    }

    public boolean b(p pVar) {
        int i2;
        f fVar = (f) this.m;
        o oVar = (o) this.f4251n;
        k.g(pVar != null);
        if (this.f4250l) {
            this.f4250l = false;
            oVar.D(0);
        }
        while (!this.f4250l) {
            if (this.f4248j < 0) {
                if (fVar.b(pVar, -1L) && fVar.a(pVar, true)) {
                    int iA = fVar.f4255d;
                    if ((fVar.f4252a & 1) == 1 && oVar.f4530c == 0) {
                        iA += a(0);
                        i2 = this.f4249k;
                    } else {
                        i2 = 0;
                    }
                    try {
                        pVar.q(iA);
                        this.f4248j = i2;
                    } catch (EOFException unused) {
                    }
                }
                return false;
            }
            int iA2 = a(this.f4248j);
            int i3 = this.f4248j + this.f4249k;
            if (iA2 > 0) {
                oVar.b(oVar.f4530c + iA2);
                try {
                    pVar.readFully(oVar.f4528a, oVar.f4530c, iA2);
                    oVar.F(oVar.f4530c + iA2);
                    this.f4250l = fVar.f4257f[i3 + (-1)] != 255;
                } catch (EOFException unused2) {
                    return false;
                }
            }
            if (i3 == fVar.f4254c) {
                i3 = -1;
            }
            this.f4248j = i3;
        }
        return true;
    }

    @Override // p048t.g
    public h e() {
        return new p048t.o((String) this.f4251n, this.f4248j, this.f4249k, this.f4250l, (n) this.m);
    }
}
