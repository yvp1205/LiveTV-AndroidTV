package R;

import L.c0;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.SystemClock;
import p052v.C0155g;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f2068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f2069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2070c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f2073f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2076i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2071d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f2072e = -9223372036854775807L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f2074g = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f2075h = -9223372036854775807L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f2077j = 1.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p044r.q f2078k = p044r.q.f4534a;

    public r(Context context, g gVar) {
        this.f2068a = gVar;
        this.f2069b = new u(context);
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0217  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:67:0x012e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x012f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1, types: [int] */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v5 */
    public final int a(long j2, long j3, long j4, long j5, boolean z2, q qVar) {
        long j6;
        long j7;
        boolean z3;
        boolean z4;
        int i2;
        int i3;
        ?? r20;
        boolean z5;
        ?? r11;
        long j8;
        long j9;
        int i4;
        qVar.f2066a = -9223372036854775807L;
        qVar.f2067b = -9223372036854775807L;
        if (this.f2072e == -9223372036854775807L) {
            this.f2072e = j3;
        }
        if (this.f2074g != j2) {
            u uVar = this.f2069b;
            j6 = 1000;
            long j10 = uVar.f2098n;
            if (j10 != -1) {
                uVar.f2100p = j10;
                uVar.f2101q = uVar.f2099o;
            }
            uVar.m++;
            b bVar = uVar.f2086a;
            long j11 = j2 * 1000;
            bVar.f1974a.b(j11);
            if (bVar.f1974a.a()) {
                bVar.f1976c = false;
            } else {
                if (bVar.f1977d != -9223372036854775807L) {
                    if (bVar.f1976c) {
                        C0072a c0072a = bVar.f1975b;
                        j7 = 0;
                        long j12 = c0072a.f1969d;
                        if (j12 == 0 ? false : c0072a.f1972g[(int) ((j12 - 1) % 15)]) {
                        }
                        bVar.f1976c = true;
                        bVar.f1975b.b(j11);
                    } else {
                        j7 = 0;
                    }
                    bVar.f1975b.c();
                    bVar.f1975b.b(bVar.f1977d);
                    bVar.f1976c = true;
                    bVar.f1975b.b(j11);
                }
                if (bVar.f1976c && bVar.f1975b.a()) {
                    C0072a c0072a2 = bVar.f1974a;
                    bVar.f1974a = bVar.f1975b;
                    bVar.f1975b = c0072a2;
                    bVar.f1976c = false;
                }
                bVar.f1977d = j11;
                if (bVar.f1974a.a()) {
                    i4 = 0;
                } else {
                    i4 = bVar.f1978e + 1;
                }
                bVar.f1978e = i4;
                uVar.c();
                this.f2074g = j2;
            }
            j7 = 0;
            if (bVar.f1976c) {
                C0072a c0072a3 = bVar.f1974a;
                bVar.f1974a = bVar.f1975b;
                bVar.f1975b = c0072a3;
                bVar.f1976c = false;
            }
            bVar.f1977d = j11;
            if (bVar.f1974a.a()) {
                i4 = 0;
            } else {
                i4 = bVar.f1978e + 1;
            }
            bVar.f1978e = i4;
            uVar.c();
            this.f2074g = j2;
        } else {
            j6 = 1000;
            j7 = 0;
        }
        long J2 = (long) ((j2 - j3) / ((double) this.f2077j));
        if (this.f2070c) {
            this.f2078k.getClass();
            J2 -= p044r.w.J(SystemClock.elapsedRealtime()) - j4;
        }
        qVar.f2066a = J2;
        if (this.f2075h == -9223372036854775807L || this.f2076i) {
            int i5 = this.f2071d;
            if (i5 != 0) {
                if (i5 == 1) {
                    z3 = true;
                } else if (i5 == 2) {
                    z3 = true;
                    if (j3 >= j5) {
                    }
                } else {
                    if (i5 != 3) {
                        throw new IllegalStateException();
                    }
                    this.f2078k.getClass();
                    z3 = true;
                    long J3 = p044r.w.J(SystemClock.elapsedRealtime()) - this.f2073f;
                    if (!this.f2070c || J2 >= -30000 || J3 <= 100000) {
                    }
                }
                z4 = z3;
            } else {
                z3 = true;
                z4 = this.f2070c;
            }
            if (z4) {
                return 0;
            }
            if (!this.f2070c && j3 != this.f2072e) {
                this.f2078k.getClass();
                long jNanoTime = System.nanoTime();
                u uVar2 = this.f2069b;
                long j13 = (qVar.f2066a * j6) + jNanoTime;
                if (uVar2.f2100p == r11 || !uVar2.f2086a.f1974a.a()) {
                    i2 = 3;
                    i3 = 2;
                    r20 = z3;
                } else {
                    b bVar2 = uVar2.f2086a;
                    if (bVar2.f1974a.a()) {
                        C0072a c0072a4 = bVar2.f1974a;
                        long j14 = c0072a4.f1970e;
                        i2 = 3;
                        i3 = 2;
                        j9 = j14 == j7 ? j7 : c0072a4.f1971f / j14;
                    } else {
                        i2 = 3;
                        i3 = 2;
                        j9 = -9223372036854775807L;
                    }
                    boolean z6 = z3;
                    long j15 = uVar2.f2101q + ((long) (((uVar2.m - uVar2.f2100p) * j9) / uVar2.f2094i));
                    if (Math.abs(j13 - j15) <= 20000000) {
                        j13 = j15;
                        r20 = z6;
                    } else {
                        uVar2.m = j7;
                        uVar2.f2100p = -1L;
                        uVar2.f2098n = -1L;
                        r20 = z6;
                    }
                }
                uVar2.f2098n = uVar2.m;
                uVar2.f2099o = j13;
                t tVar = uVar2.f2088c;
                if (tVar != null && uVar2.f2096k != -9223372036854775807L) {
                    long j16 = tVar.f2083j;
                    if (j16 != -9223372036854775807L) {
                        long j17 = uVar2.f2096k;
                        long j18 = (((j13 - j16) / j17) * j17) + j16;
                        if (j13 <= j18) {
                            j8 = j18 - j17;
                        } else {
                            j8 = j18;
                            j18 = j17 + j18;
                        }
                        if (j18 - j13 >= j13 - j8) {
                            j18 = j8;
                        }
                        j13 = j18 - uVar2.f2097l;
                    }
                }
                qVar.f2067b = j13;
                long j19 = (j13 - jNanoTime) / j6;
                qVar.f2066a = j19;
                ?? r2 = (this.f2075h == -9223372036854775807L || this.f2076i) ? 0 : r20;
                g gVar = this.f2068a;
                if (j19 >= -500000 || z2) {
                    z5 = false;
                    r11 = 0;
                } else {
                    c0 c0Var = gVar.f5181r;
                    c0Var.getClass();
                    int iS = c0Var.s(j3 - gVar.f5183t);
                    if (iS == 0) {
                        z5 = false;
                        r11 = 0;
                    } else {
                        if (r2 != 0) {
                            C0155g c0155g = gVar.f560G0;
                            c0155g.f5203d += iS;
                            c0155g.f5205f += gVar.f2008h1;
                        } else {
                            gVar.f560G0.f5209j++;
                            gVar.H0(iS, gVar.f2008h1);
                        }
                        if (gVar.L()) {
                            gVar.V();
                        }
                        l lVar = gVar.f1996V0;
                        z5 = false;
                        if (lVar != null) {
                            lVar.a(false);
                        }
                        r11 = r20;
                    }
                }
                if (r11 != 0) {
                    return 4;
                }
                long j20 = qVar.f2066a;
                if (((j20 >= -30000 || z2) ? z5 : r20) != 0) {
                    return r2 != 0 ? i2 : i3;
                }
                if (j20 > 50000) {
                    return 5;
                }
                return r20;
            }
        }
        z3 = true;
        z4 = false;
        if (z4) {
            return 0;
        }
        return !this.f2070c ? 5 : 5;
    }

    public final boolean b(boolean z2) {
        if (z2 && this.f2071d == 3) {
            this.f2075h = -9223372036854775807L;
            return true;
        }
        if (this.f2075h == -9223372036854775807L) {
            return false;
        }
        this.f2078k.getClass();
        if (SystemClock.elapsedRealtime() < this.f2075h) {
            return true;
        }
        this.f2075h = -9223372036854775807L;
        return false;
    }

    public final void c(boolean z2) {
        this.f2076i = z2;
        this.f2078k.getClass();
        this.f2075h = SystemClock.elapsedRealtime() + 5000;
    }

    public final void d(int i2) {
        this.f2071d = Math.min(this.f2071d, i2);
    }

    public final void e() {
        this.f2070c = true;
        this.f2078k.getClass();
        this.f2073f = p044r.w.J(SystemClock.elapsedRealtime());
        u uVar = this.f2069b;
        uVar.f2089d = true;
        uVar.m = 0L;
        uVar.f2100p = -1L;
        uVar.f2098n = -1L;
        s sVar = uVar.f2087b;
        if (sVar != null) {
            DisplayManager displayManager = sVar.f2080b;
            t tVar = uVar.f2088c;
            tVar.getClass();
            tVar.f2084k.sendEmptyMessage(2);
            displayManager.registerDisplayListener(sVar, p044r.w.m(null));
            u.a((u) sVar.f2081c, displayManager.getDisplay(0));
        }
        uVar.d(false);
    }

    public final void f() {
        this.f2070c = false;
        this.f2075h = -9223372036854775807L;
        u uVar = this.f2069b;
        uVar.f2089d = false;
        s sVar = uVar.f2087b;
        if (sVar != null) {
            sVar.f2080b.unregisterDisplayListener(sVar);
            t tVar = uVar.f2088c;
            tVar.getClass();
            tVar.f2084k.sendEmptyMessage(3);
        }
        uVar.b();
    }

    public final void g(float f2) {
        u uVar = this.f2069b;
        uVar.f2091f = f2;
        b bVar = uVar.f2086a;
        bVar.f1974a.c();
        bVar.f1975b.c();
        bVar.f1976c = false;
        bVar.f1977d = -9223372036854775807L;
        bVar.f1978e = 0;
        uVar.c();
    }

    public final void h(float f2) {
        p044r.k.c(f2 > 0.0f);
        if (f2 == this.f2077j) {
            return;
        }
        this.f2077j = f2;
        u uVar = this.f2069b;
        uVar.f2094i = f2;
        uVar.m = 0L;
        uVar.f2100p = -1L;
        uVar.f2098n = -1L;
        uVar.d(false);
    }
}
