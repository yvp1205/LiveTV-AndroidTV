package p038o0;

import T.C;
import T.p;
import java.io.EOFException;
import java.io.IOException;
import p044r.k;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class b implements g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f f4232j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f4233k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f4234l;
    public final i m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4235n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f4236o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f4237p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f4238q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f4239r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f4240s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f4241t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f4242u;

    public b(i iVar, long j2, long j3, long j4, long j5, boolean z2) {
        k.c(j2 >= 0 && j3 > j2);
        this.m = iVar;
        this.f4233k = j2;
        this.f4234l = j3;
        if (j4 == j3 - j2 || z2) {
            this.f4236o = j5;
            this.f4235n = 4;
        } else {
            this.f4235n = 0;
        }
        this.f4232j = new f();
    }

    @Override // p038o0.g
    public final C b() {
        if (this.f4236o != 0) {
            return new a(this);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c4  */
    @Override // p038o0.g
    public final long e(p pVar) throws IOException {
        long j2;
        long j3;
        long j4;
        int i2 = this.f4235n;
        long j5 = this.f4234l;
        f fVar = this.f4232j;
        if (i2 == 0) {
            j2 = 0;
            long position = pVar.getPosition();
            this.f4237p = position;
            this.f4235n = 1;
            long j6 = j5 - 65307;
            if (j6 > position) {
                return j6;
            }
        } else if (i2 != 1) {
            if (i2 == 2) {
                if (this.f4239r == this.f4240s) {
                    j4 = -1;
                } else {
                    long position2 = pVar.getPosition();
                    if (fVar.b(pVar, this.f4240s)) {
                        fVar.a(pVar, false);
                        pVar.o();
                        long j7 = this.f4238q;
                        long j8 = fVar.f4253b;
                        long j9 = j7 - j8;
                        j3 = 2;
                        int i3 = fVar.f4255d + fVar.f4256e;
                        if (0 > j9 || j9 >= 72000) {
                            if (j9 < 0) {
                                this.f4240s = position2;
                                this.f4242u = j8;
                            } else {
                                this.f4239r = pVar.getPosition() + ((long) i3);
                                this.f4241t = fVar.f4253b;
                            }
                            long j10 = this.f4240s;
                            long j11 = this.f4239r;
                            if (j10 - j11 < 100000) {
                                this.f4240s = j11;
                                j4 = j11;
                            } else {
                                long position3 = pVar.getPosition() - (((long) i3) * (j9 <= 0 ? 2L : 1L));
                                long j12 = this.f4240s;
                                long j13 = this.f4239r;
                                j4 = w.j((((j12 - j13) * j9) / (this.f4242u - this.f4241t)) + position3, j13, j12 - 1);
                            }
                        } else {
                            j4 = -1;
                        }
                    } else {
                        j4 = this.f4239r;
                        if (j4 == position2) {
                            throw new IOException("No ogg page can be found.");
                        }
                    }
                    if (j4 != -1) {
                        return j4;
                    }
                    this.f4235n = 3;
                }
                j3 = 2;
                if (j4 != -1) {
                    return j4;
                }
                this.f4235n = 3;
            } else {
                if (i2 != 3) {
                    if (i2 == 4) {
                        return -1L;
                    }
                    throw new IllegalStateException();
                }
                j3 = 2;
            }
            while (true) {
                fVar.b(pVar, -1L);
                fVar.a(pVar, false);
                if (fVar.f4253b > this.f4238q) {
                    pVar.o();
                    this.f4235n = 4;
                    return -(this.f4241t + j3);
                }
                pVar.q(fVar.f4255d + fVar.f4256e);
                this.f4239r = pVar.getPosition();
                this.f4241t = fVar.f4253b;
            }
        } else {
            j2 = 0;
        }
        fVar.f4252a = 0;
        fVar.f4253b = j2;
        fVar.f4254c = 0;
        fVar.f4255d = 0;
        fVar.f4256e = 0;
        if (!fVar.b(pVar, -1L)) {
            throw new EOFException();
        }
        fVar.a(pVar, false);
        pVar.q(fVar.f4255d + fVar.f4256e);
        long j14 = fVar.f4253b;
        while ((fVar.f4252a & 4) != 4 && fVar.b(pVar, -1L) && pVar.getPosition() < j5 && fVar.a(pVar, true)) {
            try {
                pVar.q(fVar.f4255d + fVar.f4256e);
                j14 = fVar.f4253b;
            } catch (EOFException unused) {
            }
        }
        this.f4236o = j14;
        this.f4235n = 4;
        return this.f4237p;
    }

    @Override // p038o0.g
    public final void f(long j2) {
        this.f4238q = w.j(j2, 0L, this.f4236o - 1);
        this.f4235n = 2;
        this.f4239r = this.f4233k;
        this.f4240s = this.f4234l;
        this.f4241t = 0L;
        this.f4242u = this.f4236o;
    }
}
