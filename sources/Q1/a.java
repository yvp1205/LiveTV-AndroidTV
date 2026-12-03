package Q1;

import P1.x;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Thread {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f1926r = AtomicIntegerFieldUpdater.newUpdater(a.class, "workerCtl");
    private volatile int indexInArray;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final m f1927j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final E1.k f1928k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1929l;
    public long m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f1930n;
    private volatile Object nextParkedWorker;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1931o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1932p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ b f1933q;
    private volatile int workerCtl;

    public a(b bVar, int i2) {
        this.f1933q = bVar;
        setDaemon(true);
        this.f1927j = new m();
        this.f1928k = new E1.k();
        this.f1929l = 4;
        this.nextParkedWorker = b.f1937t;
        F1.a aVar = F1.e.f651j;
        this.f1931o = F1.e.f651j.a().nextInt();
        f(i2);
    }

    public final h a(boolean z2) {
        h hVarE;
        h hVarE2;
        long j2;
        int i2 = this.f1929l;
        b bVar = this.f1933q;
        h hVar = null;
        m mVar = this.f1927j;
        if (i2 != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = b.f1935r;
            do {
                j2 = atomicLongFieldUpdater.get(bVar);
                if (((int) ((9223367638808264704L & j2) >> 42)) == 0) {
                    mVar.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f1960b;
                        h hVar2 = (h) atomicReferenceFieldUpdater.get(mVar);
                        if (hVar2 == null || hVar2.f1948k.f1949a != 1) {
                            int i3 = m.f1962d.get(mVar);
                            int i4 = m.f1961c.get(mVar);
                            while (i3 != i4 && m.f1963e.get(mVar) != 0) {
                                i4--;
                                h hVarB = mVar.b(i4, true);
                                if (hVarB != null) {
                                    hVar = hVarB;
                                    break;
                                }
                            }
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(mVar, hVar2, null)) {
                                hVar = hVar2;
                                break loop1;
                            }
                        } while (atomicReferenceFieldUpdater.get(mVar) == hVar2);
                    }
                    if (hVar != null) {
                        return hVar;
                    }
                    h hVar3 = (h) bVar.f1942o.d();
                    return hVar3 == null ? i(1) : hVar3;
                }
            } while (!b.f1935r.compareAndSet(bVar, j2, j2 - 4398046511104L));
            this.f1929l = 1;
        }
        if (z2) {
            boolean z3 = d(bVar.f1938j * 2) == 0;
            if (z3 && (hVarE2 = e()) != null) {
                return hVarE2;
            }
            mVar.getClass();
            h hVarA = (h) m.f1960b.getAndSet(mVar, null);
            if (hVarA == null) {
                hVarA = mVar.a();
            }
            if (hVarA != null) {
                return hVarA;
            }
            if (!z3 && (hVarE = e()) != null) {
                return hVarE;
            }
        } else {
            h hVarE3 = e();
            if (hVarE3 != null) {
                return hVarE3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i2) {
        int i3 = this.f1931o;
        int i4 = i3 ^ (i3 << 13);
        int i5 = i4 ^ (i4 >> 17);
        int i6 = i5 ^ (i5 << 5);
        this.f1931o = i6;
        int i7 = i2 - 1;
        return (i7 & i2) == 0 ? i6 & i7 : (i6 & Integer.MAX_VALUE) % i2;
    }

    public final h e() {
        int iD = d(2);
        b bVar = this.f1933q;
        if (iD == 0) {
            h hVar = (h) bVar.f1941n.d();
            return hVar != null ? hVar : (h) bVar.f1942o.d();
        }
        h hVar2 = (h) bVar.f1942o.d();
        return hVar2 != null ? hVar2 : (h) bVar.f1941n.d();
    }

    public final void f(int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1933q.m);
        sb.append("-worker-");
        sb.append(i2 == 0 ? "TERMINATED" : String.valueOf(i2));
        setName(sb.toString());
        this.indexInArray = i2;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(int i2) {
        int i3 = this.f1929l;
        boolean z2 = i3 == 1;
        if (z2) {
            b.f1935r.addAndGet(this.f1933q, 4398046511104L);
        }
        if (i3 != i2) {
            this.f1929l = i2;
        }
        return z2;
    }

    public final h i(int i2) {
        long j2;
        h hVarB;
        long j3;
        long j4;
        h hVar;
        AtomicLongFieldUpdater atomicLongFieldUpdater = b.f1935r;
        b bVar = this.f1933q;
        int i3 = (int) (atomicLongFieldUpdater.get(bVar) & 2097151);
        h hVar2 = null;
        if (i3 < 2) {
            return null;
        }
        int iD = d(i3);
        int i4 = 0;
        long jMin = Long.MAX_VALUE;
        while (i4 < i3) {
            iD++;
            if (iD > i3) {
                iD = 1;
            }
            a aVar = (a) bVar.f1943p.b(iD);
            if (aVar != null && aVar != this) {
                m mVar = aVar.f1927j;
                if (i2 != 3) {
                    mVar.getClass();
                    int i5 = m.f1962d.get(mVar);
                    int i6 = m.f1961c.get(mVar);
                    boolean z2 = i2 == 1;
                    while (true) {
                        if (i5 != i6) {
                            j2 = 0;
                            if (!z2 || m.f1963e.get(mVar) != 0) {
                                int i7 = i5 + 1;
                                hVarB = mVar.b(i5, z2);
                                if (hVarB != null) {
                                    break;
                                }
                                i5 = i7;
                            }
                        } else {
                            j2 = 0;
                        }
                        hVarB = hVar2;
                        break;
                    }
                } else {
                    hVarB = mVar.a();
                    j2 = 0;
                }
                E1.k kVar = this.f1928k;
                if (hVarB == null) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f1960b;
                        h hVar3 = (h) atomicReferenceFieldUpdater.get(mVar);
                        if (hVar3 == null) {
                            j3 = -1;
                        } else {
                            j3 = -1;
                            if (((hVar3.f1948k.f1949a == 1 ? 1 : 2) & i2) != 0) {
                                k.f1956f.getClass();
                                m mVar2 = mVar;
                                long jNanoTime = System.nanoTime() - hVar3.f1947j;
                                long j5 = k.f1952b;
                                if (jNanoTime < j5) {
                                    j4 = j5 - jNanoTime;
                                    hVar = null;
                                    break;
                                }
                                do {
                                    hVar = null;
                                    if (atomicReferenceFieldUpdater.compareAndSet(mVar2, hVar3, null)) {
                                        kVar.f626j = hVar3;
                                        j4 = -1;
                                        break;
                                    }
                                } while (atomicReferenceFieldUpdater.get(mVar2) == hVar3);
                                mVar = mVar2;
                                hVar2 = null;
                            }
                        }
                        j4 = -2;
                        hVar = hVar2;
                        break;
                    }
                } else {
                    kVar.f626j = hVarB;
                    hVar = hVar2;
                    j4 = -1;
                    j3 = -1;
                }
                if (j4 == j3) {
                    h hVar4 = (h) kVar.f626j;
                    kVar.f626j = hVar;
                    return hVar4;
                }
                if (j4 > j2) {
                    jMin = Math.min(jMin, j4);
                }
            }
            i4++;
            hVar2 = null;
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.f1930n = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        long j2;
        loop0: while (true) {
            boolean z2 = false;
            while (true) {
                if (b.f1936s.get(this.f1933q) != 0 || this.f1929l == 5) {
                    break loop0;
                }
                h hVarA = a(this.f1932p);
                if (hVarA != null) {
                    this.f1930n = 0L;
                    b bVar = this.f1933q;
                    int i2 = hVarA.f1948k.f1949a;
                    this.m = 0L;
                    if (this.f1929l == 3) {
                        this.f1929l = 2;
                    }
                    if (i2 != 0 && h(2) && !bVar.e() && !bVar.d(b.f1935r.get(bVar))) {
                        bVar.e();
                    }
                    try {
                        hVarA.run();
                    } catch (Throwable th) {
                        Thread threadCurrentThread = Thread.currentThread();
                        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                    }
                    if (i2 != 0) {
                        b.f1935r.addAndGet(bVar, -2097152L);
                        if (this.f1929l == 5) {
                            break;
                        }
                        this.f1929l = 4;
                        break;
                    }
                    break;
                }
                this.f1932p = false;
                if (this.f1930n == 0) {
                    Object obj = this.nextParkedWorker;
                    x xVar = b.f1937t;
                    if (obj != xVar) {
                        f1926r.set(this, -1);
                        while (this.nextParkedWorker != b.f1937t) {
                            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f1926r;
                            if (atomicIntegerFieldUpdater.get(this) != -1) {
                                break;
                            }
                            b bVar2 = this.f1933q;
                            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = b.f1936s;
                            if (atomicIntegerFieldUpdater2.get(bVar2) != 0 || this.f1929l == 5) {
                                break;
                            }
                            h(3);
                            Thread.interrupted();
                            if (this.m == 0) {
                                j2 = 2097151;
                                this.m = System.nanoTime() + this.f1933q.f1940l;
                            } else {
                                j2 = 2097151;
                            }
                            LockSupport.parkNanos(this.f1933q.f1940l);
                            if (System.nanoTime() - this.m >= 0) {
                                this.m = 0L;
                                b bVar3 = this.f1933q;
                                synchronized (bVar3.f1943p) {
                                    try {
                                        if (!(atomicIntegerFieldUpdater2.get(bVar3) != 0)) {
                                            AtomicLongFieldUpdater atomicLongFieldUpdater = b.f1935r;
                                            if (((int) (atomicLongFieldUpdater.get(bVar3) & j2)) > bVar3.f1938j) {
                                                if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                    int i3 = this.indexInArray;
                                                    f(0);
                                                    bVar3.c(this, i3, 0);
                                                    int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(bVar3) & j2);
                                                    if (andDecrement != i3) {
                                                        Object objB = bVar3.f1943p.b(andDecrement);
                                                        E1.h.b(objB);
                                                        a aVar = (a) objB;
                                                        bVar3.f1943p.c(i3, aVar);
                                                        aVar.f(i3);
                                                        bVar3.c(aVar, andDecrement, i3);
                                                    }
                                                    bVar3.f1943p.c(andDecrement, null);
                                                    this.f1929l = 5;
                                                }
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            }
                        }
                    } else {
                        b bVar4 = this.f1933q;
                        if (this.nextParkedWorker == xVar) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = b.f1934q;
                            while (true) {
                                long j3 = atomicLongFieldUpdater2.get(bVar4);
                                int i4 = this.indexInArray;
                                this.nextParkedWorker = bVar4.f1943p.b((int) (j3 & 2097151));
                                b bVar5 = bVar4;
                                if (b.f1934q.compareAndSet(bVar5, j3, ((j3 + 2097152) & (-2097152)) | ((long) i4))) {
                                    break;
                                } else {
                                    bVar4 = bVar5;
                                }
                            }
                        }
                    }
                } else {
                    if (z2) {
                        h(3);
                        Thread.interrupted();
                        LockSupport.parkNanos(this.f1930n);
                        this.f1930n = 0L;
                        break;
                    }
                    z2 = true;
                }
            }
        }
        h(5);
    }
}
