package D;

import L.C;
import android.graphics.Bitmap;
import android.os.Trace;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import p031l1.n;
import p037o.C0136n;
import p044r.k;
import p052v.AbstractC0154f;
import p052v.C0161m;

/* JADX INFO: loaded from: classes.dex */
public final class h extends AbstractC0154f {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final c f452A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final p050u.f f453B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final ArrayDeque f454C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f455D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f456E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public f f457F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public long f458G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public long f459H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f460I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f461J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public C0136n f462K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public b f463L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public p050u.f f464M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public e f465N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public Bitmap f466O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f467P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public g f468Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public g f469R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public int f470S;

    public h(c cVar) {
        super(4);
        this.f452A = cVar;
        this.f465N = e.f445a;
        this.f453B = new p050u.f(0);
        this.f457F = f.f446c;
        this.f454C = new ArrayDeque();
        this.f459H = -9223372036854775807L;
        this.f458G = -9223372036854775807L;
        this.f460I = 0;
        this.f461J = 1;
    }

    @Override // p052v.AbstractC0154f
    public final int B(C0136n c0136n) {
        return ((A.c) this.f452A).M(c0136n);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00da  */
    /* JADX WARN: Code duplicated, block: B:55:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:69:0x0104  */
    /* JADX WARN: Code duplicated, block: B:77:0x012d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0146  */
    public final boolean D(long j2) throws C0161m {
        boolean z2;
        g gVar;
        boolean z3;
        int i2;
        boolean z4;
        int i3;
        int i4;
        C0136n c0136n;
        Bitmap bitmapCreateBitmap;
        Bitmap bitmap = this.f466O;
        if ((bitmap == null || this.f468Q != null) && (this.f461J != 0 || this.f5180q == 2)) {
            ArrayDeque arrayDeque = this.f454C;
            if (bitmap == null) {
                k.h(this.f463L);
                a aVar = (a) this.f463L.d();
                if (aVar != null) {
                    if (!aVar.g(4)) {
                        k.i(aVar.f428n, "Non-EOS buffer came back from the decoder without bitmap.");
                        this.f466O = aVar.f428n;
                        aVar.i();
                        if (this.f467P && this.f466O != null && this.f468Q != null) {
                            k.h(this.f462K);
                            C0136n c0136n2 = this.f462K;
                            int i5 = c0136n2.f4123J;
                            int i6 = c0136n2.f4124K;
                            z2 = ((i5 != 1 && i6 == 1) || i5 == -1 || i6 == -1) ? false : true;
                            gVar = this.f468Q;
                            if (((Bitmap) gVar.f451c) == null) {
                                if (z2) {
                                    int i7 = gVar.f449a;
                                    k.h(this.f466O);
                                    int width = this.f466O.getWidth();
                                    C0136n c0136n3 = this.f462K;
                                    k.h(c0136n3);
                                    int i8 = width / c0136n3.f4123J;
                                    int height = this.f466O.getHeight();
                                    C0136n c0136n4 = this.f462K;
                                    k.h(c0136n4);
                                    int i9 = height / c0136n4.f4124K;
                                    int i10 = this.f462K.f4123J;
                                    bitmapCreateBitmap = Bitmap.createBitmap(this.f466O, (i7 % i10) * i8, (i7 / i10) * i9, i8, i9);
                                } else {
                                    bitmapCreateBitmap = this.f466O;
                                    k.h(bitmapCreateBitmap);
                                }
                                gVar.f451c = bitmapCreateBitmap;
                            }
                            k.h((Bitmap) this.f468Q.f451c);
                            long j3 = this.f468Q.f450b - j2;
                            if (this.f5180q == 2) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            i2 = this.f461J;
                            if (i2 != 0) {
                                if (i2 != 1) {
                                    z3 = true;
                                } else {
                                    if (i2 == 3) {
                                        throw new IllegalStateException();
                                    }
                                    z3 = false;
                                }
                            }
                            if (!z3 || j3 < 30000) {
                                e eVar = this.f465N;
                                long j4 = this.f457F.f448b;
                                eVar.getClass();
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                g gVar2 = this.f468Q;
                                k.h(gVar2);
                                long j5 = gVar2.f450b;
                                this.f458G = j5;
                                while (!arrayDeque.isEmpty() && j5 >= ((f) arrayDeque.peek()).f447a) {
                                    this.f457F = (f) arrayDeque.removeFirst();
                                }
                                this.f461J = 3;
                                if (z2) {
                                    g gVar3 = this.f468Q;
                                    k.h(gVar3);
                                    i3 = gVar3.f449a;
                                    C0136n c0136n5 = this.f462K;
                                    k.h(c0136n5);
                                    i4 = c0136n5.f4124K;
                                    c0136n = this.f462K;
                                    k.h(c0136n);
                                    if (i3 == (i4 * c0136n.f4123J) - 1) {
                                        this.f466O = null;
                                    }
                                } else {
                                    this.f466O = null;
                                }
                                this.f468Q = this.f469R;
                                this.f469R = null;
                                return true;
                            }
                        }
                    } else {
                        if (this.f460I == 3) {
                            G();
                            k.h(this.f462K);
                            F();
                            return false;
                        }
                        aVar.i();
                        if (arrayDeque.isEmpty()) {
                            this.f456E = true;
                            return false;
                        }
                    }
                }
            } else if (this.f467P) {
                k.h(this.f462K);
                C0136n c0136n6 = this.f462K;
                int i11 = c0136n6.f4123J;
                int i12 = c0136n6.f4124K;
                if (i11 != 1) {
                }
                gVar = this.f468Q;
                if (((Bitmap) gVar.f451c) == null) {
                    if (z2) {
                        int i13 = gVar.f449a;
                        k.h(this.f466O);
                        int width2 = this.f466O.getWidth();
                        C0136n c0136n7 = this.f462K;
                        k.h(c0136n7);
                        int i14 = width2 / c0136n7.f4123J;
                        int height2 = this.f466O.getHeight();
                        C0136n c0136n8 = this.f462K;
                        k.h(c0136n8);
                        int i15 = height2 / c0136n8.f4124K;
                        int i16 = this.f462K.f4123J;
                        bitmapCreateBitmap = Bitmap.createBitmap(this.f466O, (i13 % i16) * i14, (i13 / i16) * i15, i14, i15);
                    } else {
                        bitmapCreateBitmap = this.f466O;
                        k.h(bitmapCreateBitmap);
                    }
                    gVar.f451c = bitmapCreateBitmap;
                }
                k.h((Bitmap) this.f468Q.f451c);
                long j6 = this.f468Q.f450b - j2;
                if (this.f5180q == 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                i2 = this.f461J;
                if (i2 != 0) {
                    if (i2 != 1) {
                        z3 = true;
                    } else {
                        if (i2 == 3) {
                            throw new IllegalStateException();
                        }
                        z3 = false;
                    }
                }
                if (z3) {
                    e eVar2 = this.f465N;
                    long j7 = this.f457F.f448b;
                    eVar2.getClass();
                    z4 = true;
                } else {
                    e eVar3 = this.f465N;
                    long j8 = this.f457F.f448b;
                    eVar3.getClass();
                    z4 = true;
                }
                if (z4) {
                    g gVar4 = this.f468Q;
                    k.h(gVar4);
                    long j9 = gVar4.f450b;
                    this.f458G = j9;
                    while (!arrayDeque.isEmpty()) {
                        this.f457F = (f) arrayDeque.removeFirst();
                    }
                    this.f461J = 3;
                    if (z2) {
                        g gVar5 = this.f468Q;
                        k.h(gVar5);
                        i3 = gVar5.f449a;
                        C0136n c0136n9 = this.f462K;
                        k.h(c0136n9);
                        i4 = c0136n9.f4124K;
                        c0136n = this.f462K;
                        k.h(c0136n);
                        if (i3 == (i4 * c0136n.f4123J) - 1) {
                            this.f466O = null;
                        }
                    } else {
                        this.f466O = null;
                    }
                    this.f468Q = this.f469R;
                    this.f469R = null;
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0036  */
    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0060  */
    /* JADX WARN: Code duplicated, block: B:32:0x0066  */
    /* JADX WARN: Code duplicated, block: B:36:0x0077  */
    /* JADX WARN: Code duplicated, block: B:38:0x0082  */
    /* JADX WARN: Code duplicated, block: B:39:0x0084  */
    /* JADX WARN: Code duplicated, block: B:41:0x0087  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:60:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:75:0x0100  */
    /* JADX WARN: Code duplicated, block: B:80:0x0108  */
    /* JADX WARN: Code duplicated, block: B:83:0x0119  */
    /* JADX WARN: Code duplicated, block: B:85:0x011e  */
    /* JADX WARN: Code duplicated, block: B:87:0x012f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0132  */
    /* JADX WARN: Code duplicated, block: B:91:0x013e  */
    public final boolean E(long j2) {
        int iW;
        ByteBuffer byteBuffer;
        p050u.f fVar;
        boolean z2;
        p050u.f fVar2;
        long j3;
        boolean z3;
        g gVar;
        boolean z4;
        C0136n c0136n;
        boolean z5;
        boolean z6;
        C0136n c0136n2;
        int i2;
        p050u.f fVar3;
        if (!this.f467P || this.f468Q == null) {
            n nVar = this.f5176l;
            nVar.j();
            b bVar = this.f463L;
            if (bVar != null && this.f460I != 3 && !this.f455D) {
                if (this.f464M == null) {
                    p050u.f fVar4 = (p050u.f) bVar.e();
                    this.f464M = fVar4;
                    if (fVar4 != null) {
                        if (this.f460I == 2) {
                            k.h(this.f464M);
                            this.f464M.f4657k = 4;
                            b bVar2 = this.f463L;
                            k.h(bVar2);
                            bVar2.c(this.f464M);
                            this.f464M = null;
                            this.f460I = 3;
                            return false;
                        }
                        iW = w(nVar, this.f464M, 0);
                        if (iW != -5) {
                            C0136n c0136n3 = (C0136n) nVar.f3666k;
                            k.h(c0136n3);
                            this.f462K = c0136n3;
                            this.f460I = 2;
                            return true;
                        }
                        if (iW != -4) {
                            this.f464M.k();
                            byteBuffer = this.f464M.f4874n;
                            if (byteBuffer != null || byteBuffer.remaining() <= 0) {
                                fVar = this.f464M;
                                k.h(fVar);
                                if (fVar.g(4)) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            } else {
                                z2 = true;
                            }
                            if (z2) {
                                b bVar3 = this.f463L;
                                k.h(bVar3);
                                p050u.f fVar5 = this.f464M;
                                k.h(fVar5);
                                bVar3.c(fVar5);
                                this.f470S = 0;
                            }
                            fVar2 = this.f464M;
                            k.h(fVar2);
                            if (fVar2.g(4)) {
                                this.f467P = true;
                            } else {
                                int i3 = this.f470S;
                                j3 = fVar2.f4876p;
                                g gVar2 = new g();
                                gVar2.f449a = i3;
                                gVar2.f450b = j3;
                                this.f469R = gVar2;
                                this.f470S = i3 + 1;
                                if (this.f467P) {
                                    this.f468Q = this.f469R;
                                    this.f469R = null;
                                } else {
                                    if (j3 - 30000 <= j2 || j2 > 30000 + j3) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    gVar = this.f468Q;
                                    if (gVar != null || gVar.f450b > j2 || j2 >= j3) {
                                        z4 = false;
                                    } else {
                                        z4 = true;
                                    }
                                    c0136n = this.f462K;
                                    k.h(c0136n);
                                    if (c0136n.f4123J != -1 || (i2 = (c0136n2 = this.f462K).f4124K) == -1 || i3 == (i2 * c0136n2.f4123J) - 1) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    if (!z3 || z4 || z5) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    this.f467P = z6;
                                    if (z4 || z3) {
                                        this.f468Q = this.f469R;
                                        this.f469R = null;
                                    }
                                }
                            }
                            fVar3 = this.f464M;
                            k.h(fVar3);
                            if (fVar3.g(4)) {
                                this.f455D = true;
                                this.f464M = null;
                                return false;
                            }
                            long j4 = this.f459H;
                            p050u.f fVar6 = this.f464M;
                            k.h(fVar6);
                            this.f459H = Math.max(j4, fVar6.f4876p);
                            if (z2) {
                                this.f464M = null;
                            } else {
                                p050u.f fVar7 = this.f464M;
                                k.h(fVar7);
                                fVar7.h();
                            }
                            return !this.f467P;
                        }
                        if (iW != -3) {
                            throw new IllegalStateException();
                        }
                    }
                } else {
                    if (this.f460I == 2) {
                        k.h(this.f464M);
                        this.f464M.f4657k = 4;
                        b bVar4 = this.f463L;
                        k.h(bVar4);
                        bVar4.c(this.f464M);
                        this.f464M = null;
                        this.f460I = 3;
                        return false;
                    }
                    iW = w(nVar, this.f464M, 0);
                    if (iW != -5) {
                        C0136n c0136n4 = (C0136n) nVar.f3666k;
                        k.h(c0136n4);
                        this.f462K = c0136n4;
                        this.f460I = 2;
                        return true;
                    }
                    if (iW != -4) {
                        this.f464M.k();
                        byteBuffer = this.f464M.f4874n;
                        if (byteBuffer != null) {
                            fVar = this.f464M;
                            k.h(fVar);
                            if (fVar.g(4)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            fVar = this.f464M;
                            k.h(fVar);
                            if (fVar.g(4)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        if (z2) {
                            b bVar5 = this.f463L;
                            k.h(bVar5);
                            p050u.f fVar8 = this.f464M;
                            k.h(fVar8);
                            bVar5.c(fVar8);
                            this.f470S = 0;
                        }
                        fVar2 = this.f464M;
                        k.h(fVar2);
                        if (fVar2.g(4)) {
                            this.f467P = true;
                        } else {
                            int i4 = this.f470S;
                            j3 = fVar2.f4876p;
                            g gVar3 = new g();
                            gVar3.f449a = i4;
                            gVar3.f450b = j3;
                            this.f469R = gVar3;
                            this.f470S = i4 + 1;
                            if (this.f467P) {
                                this.f468Q = this.f469R;
                                this.f469R = null;
                            } else {
                                if (j3 - 30000 <= j2) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                gVar = this.f468Q;
                                if (gVar != null) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                                c0136n = this.f462K;
                                k.h(c0136n);
                                if (c0136n.f4123J != -1) {
                                    z5 = true;
                                } else {
                                    z5 = true;
                                }
                                if (z3) {
                                    z6 = true;
                                } else {
                                    z6 = true;
                                }
                                this.f467P = z6;
                                if (z4) {
                                    this.f468Q = this.f469R;
                                    this.f469R = null;
                                } else {
                                    this.f468Q = this.f469R;
                                    this.f469R = null;
                                }
                            }
                        }
                        fVar3 = this.f464M;
                        k.h(fVar3);
                        if (fVar3.g(4)) {
                            this.f455D = true;
                            this.f464M = null;
                            return false;
                        }
                        long j5 = this.f459H;
                        p050u.f fVar9 = this.f464M;
                        k.h(fVar9);
                        this.f459H = Math.max(j5, fVar9.f4876p);
                        if (z2) {
                            this.f464M = null;
                        } else {
                            p050u.f fVar10 = this.f464M;
                            k.h(fVar10);
                            fVar10.h();
                        }
                        return !this.f467P;
                    }
                    if (iW != -3) {
                        throw new IllegalStateException();
                    }
                }
            }
        }
        return false;
    }

    public final void F() throws C0161m {
        C0136n c0136n = this.f462K;
        A.c cVar = (A.c) this.f452A;
        int iM = cVar.M(c0136n);
        if (iM != AbstractC0154f.f(4, 0, 0, 0) && iM != AbstractC0154f.f(3, 0, 0, 0)) {
            throw g(new d("Provided decoder factory can't create decoder for format."), this.f462K, false, 4005);
        }
        b bVar = this.f463L;
        if (bVar != null) {
            bVar.release();
        }
        this.f463L = new b((A0.a) cVar.f1k);
    }

    public final void G() {
        this.f464M = null;
        this.f460I = 0;
        this.f459H = -9223372036854775807L;
        b bVar = this.f463L;
        if (bVar != null) {
            bVar.release();
            this.f463L = null;
        }
    }

    @Override // p052v.AbstractC0154f, p052v.d0
    public final void b(int i2, Object obj) {
        if (i2 != 15) {
            return;
        }
        e eVar = obj instanceof e ? (e) obj : null;
        if (eVar == null) {
            eVar = e.f445a;
        }
        this.f465N = eVar;
    }

    @Override // p052v.AbstractC0154f
    public final String j() {
        return "ImageRenderer";
    }

    @Override // p052v.AbstractC0154f
    public final boolean l() {
        return this.f456E;
    }

    @Override // p052v.AbstractC0154f
    public final boolean n() {
        int i2 = this.f461J;
        if (i2 != 3) {
            return i2 == 0 && this.f467P;
        }
        return true;
    }

    @Override // p052v.AbstractC0154f
    public final void o() {
        this.f462K = null;
        this.f457F = f.f446c;
        this.f454C.clear();
        G();
        this.f465N.getClass();
    }

    @Override // p052v.AbstractC0154f
    public final void p(boolean z2, boolean z3) {
        this.f461J = z3 ? 1 : 0;
    }

    @Override // p052v.AbstractC0154f
    public final void q(long j2, boolean z2) {
        this.f461J = Math.min(this.f461J, 1);
        this.f456E = false;
        this.f455D = false;
        this.f466O = null;
        this.f468Q = null;
        this.f469R = null;
        this.f467P = false;
        this.f464M = null;
        b bVar = this.f463L;
        if (bVar != null) {
            bVar.flush();
        }
        this.f454C.clear();
    }

    @Override // p052v.AbstractC0154f
    public final void r() {
        G();
    }

    @Override // p052v.AbstractC0154f
    public final void s() {
        G();
        this.f461J = Math.min(this.f461J, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if (r2 >= r6) goto L15;
     */
    @Override // p052v.AbstractC0154f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(C0136n[] c0136nArr, long j2, long j3, C c2) {
        if (this.f457F.f448b != -9223372036854775807L) {
            ArrayDeque arrayDeque = this.f454C;
            if (arrayDeque.isEmpty()) {
                long j4 = this.f459H;
                if (j4 != -9223372036854775807L) {
                    long j5 = this.f458G;
                    if (j5 != -9223372036854775807L) {
                    }
                }
            }
            arrayDeque.add(new f(this.f459H, j3));
            return;
        }
        this.f457F = new f(-9223372036854775807L, j3);
    }

    @Override // p052v.AbstractC0154f
    public final void x(long j2, long j3) throws C0161m {
        if (this.f456E) {
            return;
        }
        if (this.f462K == null) {
            n nVar = this.f5176l;
            nVar.j();
            p050u.f fVar = this.f453B;
            fVar.h();
            int iW = w(nVar, fVar, 2);
            if (iW != -5) {
                if (iW == -4) {
                    k.g(fVar.g(4));
                    this.f455D = true;
                    this.f456E = true;
                    return;
                }
                return;
            }
            C0136n c0136n = (C0136n) nVar.f3666k;
            k.h(c0136n);
            this.f462K = c0136n;
            F();
        }
        try {
            Trace.beginSection("drainAndFeedDecoder");
            while (D(j2)) {
            }
            while (E(j2)) {
            }
            Trace.endSection();
        } catch (d e2) {
            throw g(e2, null, false, 4003);
        }
    }
}
