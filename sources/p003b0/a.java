package p003b0;

import B.z;
import H.E;
import S0.Z;
import T.C0109l;
import T.I;
import T.o;
import T.p;
import T.q;
import T.s;
import T.t;
import java.io.EOFException;
import java.io.InterruptedIOException;
import org.xmlpull.v1.XmlPullParserException;
import p035n0.n;
import p037o.B;
import p037o.C;
import p037o.C0135m;
import p037o.D;
import p042q0.j;
import p044r.k;

/* JADX INFO: loaded from: classes.dex */
public final class a implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q f2747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2750e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p023i0.a f2752g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p f2753h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public E f2754i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public n f2755j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p044r.o f2746a = new p044r.o(6);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f2751f = -1;

    @Override // T.o
    public final void a(long j2, long j3) {
        if (j2 == 0) {
            this.f2748c = 0;
            this.f2755j = null;
        } else if (this.f2748c == 5) {
            n nVar = this.f2755j;
            nVar.getClass();
            nVar.a(j2, j3);
        }
    }

    public final void b() {
        q qVar = this.f2747b;
        qVar.getClass();
        qVar.k();
        this.f2747b.s(new t(-9223372036854775807L));
        this.f2748c = 6;
    }

    @Override // T.o
    public final void c(q qVar) {
        this.f2747b = qVar;
    }

    @Override // T.o
    public final boolean g(p pVar) throws EOFException, InterruptedIOException {
        C0109l c0109l = (C0109l) pVar;
        p044r.o oVar = this.f2746a;
        oVar.D(2);
        c0109l.x(oVar.f4528a, 0, 2, false);
        if (oVar.A() == 65496) {
            oVar.D(2);
            c0109l.x(oVar.f4528a, 0, 2, false);
            int iA = oVar.A();
            this.f2749d = iA;
            if (iA == 65504) {
                oVar.D(2);
                c0109l.x(oVar.f4528a, 0, 2, false);
                c0109l.a(oVar.A() - 2, false);
                oVar.D(2);
                c0109l.x(oVar.f4528a, 0, 2, false);
                this.f2749d = oVar.A();
            }
            if (this.f2749d == 65505) {
                c0109l.a(2, false);
                oVar.D(6);
                c0109l.x(oVar.f4528a, 0, 6, false);
                if (oVar.w() == 1165519206 && oVar.A() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0100  */
    @Override // T.o
    public final int i(p pVar, s sVar) throws D {
        String strP;
        E eA;
        Z z2;
        int i2;
        p023i0.a aVar;
        long j2;
        int i3 = this.f2748c;
        p044r.o oVar = this.f2746a;
        if (i3 == 0) {
            oVar.D(2);
            pVar.readFully(oVar.f4528a, 0, 2);
            int iA = oVar.A();
            this.f2749d = iA;
            if (iA == 65498) {
                if (this.f2751f != -1) {
                    this.f2748c = 4;
                    return 0;
                }
                b();
                return 0;
            }
            if ((iA < 65488 || iA > 65497) && iA != 65281) {
                this.f2748c = 1;
            }
            return 0;
        }
        if (i3 == 1) {
            oVar.D(2);
            pVar.readFully(oVar.f4528a, 0, 2);
            this.f2750e = oVar.A() - 2;
            this.f2748c = 2;
            return 0;
        }
        if (i3 != 2) {
            if (i3 != 4) {
                if (i3 != 5) {
                    if (i3 == 6) {
                        return -1;
                    }
                    throw new IllegalStateException();
                }
                if (this.f2754i == null || pVar != this.f2753h) {
                    this.f2753h = pVar;
                    this.f2754i = new E(pVar, this.f2751f);
                }
                n nVar = this.f2755j;
                nVar.getClass();
                int i4 = nVar.i(this.f2754i, sVar);
                if (i4 == 1) {
                    sVar.f2383a += this.f2751f;
                }
                return i4;
            }
            long position = pVar.getPosition();
            long j3 = this.f2751f;
            if (position != j3) {
                sVar.f2383a = j3;
                return 1;
            }
            if (!pVar.x(oVar.f4528a, 0, 1, true)) {
                b();
                return 0;
            }
            pVar.o();
            if (this.f2755j == null) {
                this.f2755j = new n(j.f4433i, 8);
            }
            E e2 = new E(pVar, this.f2751f);
            this.f2754i = e2;
            if (!this.f2755j.g(e2)) {
                b();
                return 0;
            }
            n nVar2 = this.f2755j;
            long j4 = this.f2751f;
            q qVar = this.f2747b;
            qVar.getClass();
            nVar2.c(new E(j4, qVar));
            p023i0.a aVar2 = this.f2752g;
            aVar2.getClass();
            q qVar2 = this.f2747b;
            qVar2.getClass();
            I iE = qVar2.E(1024, 4);
            C0135m c0135m = new C0135m();
            c0135m.f4100l = C.m("image/jpeg");
            c0135m.f4099k = new B(aVar2);
            z.p(c0135m, iE);
            this.f2748c = 5;
            return 0;
        }
        if (this.f2749d == 65505) {
            p044r.o oVar2 = new p044r.o(this.f2750e);
            pVar.readFully(oVar2.f4528a, 0, this.f2750e);
            if (this.f2752g == null && "http://ns.adobe.com/xap/1.0/".equals(oVar2.p()) && (strP = oVar2.p()) != null) {
                long length = pVar.getLength();
                if (length == -1) {
                    aVar = null;
                } else {
                    try {
                        eA = d.a(strP);
                    } catch (NumberFormatException | D | XmlPullParserException unused) {
                        k.w("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        eA = null;
                    }
                    if (eA != null && (i2 = (z2 = (Z) eA.f671k).m) >= 2) {
                        int i5 = i2 - 1;
                        long j5 = -1;
                        long j6 = -1;
                        long j7 = -1;
                        long j8 = -1;
                        boolean z3 = false;
                        while (i5 >= 0) {
                            b bVar = (b) z2.get(i5);
                            boolean zEquals = "video/mp4".equals(bVar.f2756a) | z3;
                            if (i5 == 0) {
                                length -= bVar.f2758c;
                                j2 = 0;
                            } else {
                                j2 = length - bVar.f2757b;
                            }
                            long j9 = j2;
                            long j10 = length;
                            length = j9;
                            if (zEquals && length != j10) {
                                j8 = j10 - length;
                                j7 = length;
                                zEquals = false;
                            }
                            if (i5 == 0) {
                                j5 = length;
                                j6 = j10;
                            }
                            i5--;
                            z3 = zEquals;
                        }
                        if (j7 == -1 || j8 == -1 || j5 == -1 || j6 == -1) {
                            aVar = null;
                        } else {
                            aVar = new p023i0.a(j5, j6, eA.f670j, j7, j8);
                        }
                    } else {
                        aVar = null;
                    }
                }
                this.f2752g = aVar;
                if (aVar != null) {
                    this.f2751f = aVar.m;
                }
            }
        } else {
            pVar.q(this.f2750e);
        }
        this.f2748c = 0;
        return 0;
    }

    @Override // T.o
    public final void release() {
        n nVar = this.f2755j;
        if (nVar != null) {
            nVar.getClass();
        }
    }
}
