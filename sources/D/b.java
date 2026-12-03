package D;

import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import p042q0.i;
import p042q0.l;
import p044r.k;

/* JADX INFO: loaded from: classes.dex */
public final class b implements p042q0.e, p050u.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p050u.h f430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayDeque f432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque f433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p050u.f[] f434e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p050u.g[] f435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f436g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f437h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p050u.f f438i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p050u.d f439j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f440k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f441l;
    public long m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f442n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f443o;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(l lVar) {
        this(new i[2], new p042q0.c[2]);
        this.f442n = 1;
        int i2 = this.f436g;
        p050u.f[] fVarArr = this.f434e;
        k.g(i2 == fVarArr.length);
        for (p050u.f fVar : fVarArr) {
            fVar.j(1024);
        }
        this.f443o = lVar;
    }

    @Override // p050u.c
    public final void a(long j2) {
        synchronized (this.f431b) {
            try {
                k.g(this.f436g == this.f434e.length || this.f440k);
                this.m = j2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p050u.c
    public final Object e() {
        p050u.f fVar;
        synchronized (this.f431b) {
            try {
                p050u.d dVar = this.f439j;
                if (dVar != null) {
                    throw dVar;
                }
                k.g(this.f438i == null);
                int i2 = this.f436g;
                if (i2 == 0) {
                    fVar = null;
                } else {
                    p050u.f[] fVarArr = this.f434e;
                    int i3 = i2 - 1;
                    this.f436g = i3;
                    fVar = fVarArr[i3];
                }
                this.f438i = fVar;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    public final p050u.d f(Throwable th) {
        switch (this.f442n) {
            case 0:
                return new d("Unexpected decode error", th);
            default:
                return new p042q0.f("Unexpected decode error", th);
        }
    }

    @Override // p050u.c
    public final void flush() {
        synchronized (this.f431b) {
            try {
                this.f440k = true;
                p050u.f fVar = this.f438i;
                if (fVar != null) {
                    fVar.h();
                    p050u.f[] fVarArr = this.f434e;
                    int i2 = this.f436g;
                    this.f436g = i2 + 1;
                    fVarArr[i2] = fVar;
                    this.f438i = null;
                }
                while (!this.f432c.isEmpty()) {
                    p050u.f fVar2 = (p050u.f) this.f432c.removeFirst();
                    fVar2.h();
                    p050u.f[] fVarArr2 = this.f434e;
                    int i3 = this.f436g;
                    this.f436g = i3 + 1;
                    fVarArr2[i3] = fVar2;
                }
                while (!this.f433d.isEmpty()) {
                    ((p050u.g) this.f433d.removeFirst()).i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final p050u.d g(p050u.f fVar, p050u.g gVar, boolean z2) {
        switch (this.f442n) {
            case 0:
                a aVar = (a) gVar;
                try {
                    ByteBuffer byteBuffer = fVar.f4874n;
                    byteBuffer.getClass();
                    k.g(byteBuffer.hasArray());
                    k.c(byteBuffer.arrayOffset() == 0);
                    A0.a aVar2 = (A0.a) this.f443o;
                    byte[] bArrArray = byteBuffer.array();
                    int iRemaining = byteBuffer.remaining();
                    aVar2.getClass();
                    aVar.f428n = A0.a.b(bArrArray, iRemaining);
                    aVar.f4879l = fVar.f4876p;
                    return null;
                } catch (d e2) {
                    return e2;
                }
            default:
                i iVar = (i) fVar;
                p042q0.c cVar = (p042q0.c) gVar;
                try {
                    ByteBuffer byteBuffer2 = iVar.f4874n;
                    byteBuffer2.getClass();
                    byte[] bArrArray2 = byteBuffer2.array();
                    int iLimit = byteBuffer2.limit();
                    l lVar = (l) this.f443o;
                    if (z2) {
                        lVar.reset();
                    }
                    p042q0.d dVarD = lVar.d(bArrArray2, 0, iLimit);
                    long j2 = iVar.f4876p;
                    long j3 = iVar.f4432s;
                    cVar.f4879l = j2;
                    cVar.f4416n = dVarD;
                    if (j3 != Long.MAX_VALUE) {
                        j2 = j3;
                    }
                    cVar.f4417o = j2;
                    cVar.m = false;
                    return null;
                } catch (p042q0.f e3) {
                    return e3;
                }
        }
    }

    public final boolean h() {
        boolean z2;
        p050u.d dVarF;
        synchronized (this.f431b) {
            while (!this.f441l) {
                try {
                    if (!this.f432c.isEmpty() && this.f437h > 0) {
                        break;
                    }
                    this.f431b.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f441l) {
                return false;
            }
            p050u.f fVar = (p050u.f) this.f432c.removeFirst();
            p050u.g[] gVarArr = this.f435f;
            int i2 = this.f437h - 1;
            this.f437h = i2;
            p050u.g gVar = gVarArr[i2];
            boolean z3 = this.f440k;
            this.f440k = false;
            if (fVar.g(4)) {
                gVar.b(4);
            } else {
                gVar.f4879l = fVar.f4876p;
                if (fVar.g(134217728)) {
                    gVar.b(134217728);
                }
                long j2 = fVar.f4876p;
                synchronized (this.f431b) {
                    long j3 = this.m;
                    z2 = j3 == -9223372036854775807L || j2 >= j3;
                }
                if (!z2) {
                    gVar.m = true;
                }
                try {
                    dVarF = g(fVar, gVar, z3);
                } catch (OutOfMemoryError e2) {
                    dVarF = f(e2);
                } catch (RuntimeException e3) {
                    dVarF = f(e3);
                }
                if (dVarF != null) {
                    synchronized (this.f431b) {
                        this.f439j = dVarF;
                    }
                    return false;
                }
            }
            synchronized (this.f431b) {
                try {
                    if (this.f440k || gVar.m) {
                        gVar.i();
                    } else {
                        this.f433d.addLast(gVar);
                    }
                    fVar.h();
                    p050u.f[] fVarArr = this.f434e;
                    int i3 = this.f436g;
                    this.f436g = i3 + 1;
                    fVarArr[i3] = fVar;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
    }

    @Override // p050u.c
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final p050u.g d() {
        synchronized (this.f431b) {
            try {
                p050u.d dVar = this.f439j;
                if (dVar != null) {
                    throw dVar;
                }
                if (this.f433d.isEmpty()) {
                    return null;
                }
                return (p050u.g) this.f433d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p050u.c
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final void c(p050u.f fVar) {
        synchronized (this.f431b) {
            try {
                p050u.d dVar = this.f439j;
                if (dVar != null) {
                    throw dVar;
                }
                k.c(fVar == this.f438i);
                this.f432c.addLast(fVar);
                if (!this.f432c.isEmpty() && this.f437h > 0) {
                    this.f431b.notify();
                }
                this.f438i = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k(p050u.g gVar) {
        synchronized (this.f431b) {
            gVar.h();
            p050u.g[] gVarArr = this.f435f;
            int i2 = this.f437h;
            this.f437h = i2 + 1;
            gVarArr[i2] = gVar;
            if (!this.f432c.isEmpty() && this.f437h > 0) {
                this.f431b.notify();
            }
        }
    }

    @Override // p050u.c
    public final void release() {
        synchronized (this.f431b) {
            this.f441l = true;
            this.f431b.notify();
        }
        try {
            this.f430a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    public b(p050u.f[] fVarArr, p050u.g[] gVarArr) {
        p050u.g aVar;
        p050u.f fVar;
        this.f431b = new Object();
        this.m = -9223372036854775807L;
        this.f432c = new ArrayDeque();
        this.f433d = new ArrayDeque();
        this.f434e = fVarArr;
        this.f436g = fVarArr.length;
        for (int i2 = 0; i2 < this.f436g; i2++) {
            p050u.f[] fVarArr2 = this.f434e;
            switch (this.f442n) {
                case 0:
                    fVar = new p050u.f(1);
                    break;
                default:
                    fVar = new i(1);
                    break;
            }
            fVarArr2[i2] = fVar;
        }
        this.f435f = gVarArr;
        this.f437h = gVarArr.length;
        for (int i3 = 0; i3 < this.f437h; i3++) {
            p050u.g[] gVarArr2 = this.f435f;
            switch (this.f442n) {
                case 0:
                    aVar = new a(this);
                    break;
                default:
                    aVar = new p042q0.c(this);
                    break;
            }
            gVarArr2[i3] = aVar;
        }
        p050u.h hVar = new p050u.h(this);
        this.f430a = hVar;
        hVar.start();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(A0.a aVar) {
        this(new p050u.f[1], new a[1]);
        this.f442n = 0;
        this.f443o = aVar;
    }

    @Override // p042q0.e
    public void b(long j2) {
    }
}
