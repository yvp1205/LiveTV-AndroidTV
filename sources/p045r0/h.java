package p045r0;

import E.w;
import java.util.ArrayDeque;
import p012e1.b;
import p042q0.c;
import p042q0.e;
import p042q0.i;
import p044r.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class h implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque f4637a = new ArrayDeque();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f4638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayDeque f4639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g f4640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f4641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f4642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f4643g;

    public h() {
        for (int i2 = 0; i2 < 10; i2++) {
            this.f4637a.add(new g(1));
        }
        this.f4638b = new ArrayDeque();
        for (int i3 = 0; i3 < 2; i3++) {
            ArrayDeque arrayDeque = this.f4638b;
            w wVar = new w(this, 11);
            c cVar = new c();
            cVar.f4419q = wVar;
            arrayDeque.add(cVar);
        }
        this.f4639c = new ArrayDeque();
        this.f4643g = -9223372036854775807L;
    }

    @Override // p050u.c
    public final void a(long j2) {
        this.f4643g = j2;
    }

    @Override // p042q0.e
    public final void b(long j2) {
        this.f4641e = j2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    @Override // p050u.c
    public final void c(i iVar) {
        k.c(iVar == this.f4640d);
        g gVar = (g) iVar;
        long j2 = gVar.f4876p;
        if (j2 != Long.MIN_VALUE) {
            long j3 = this.f4643g;
            if (j3 == -9223372036854775807L || j2 >= j3) {
                long j4 = this.f4642f;
                this.f4642f = 1 + j4;
                gVar.f4636t = j4;
                this.f4639c.add(gVar);
            } else {
                gVar.h();
                this.f4637a.add(gVar);
            }
        } else {
            long j5 = this.f4642f;
            this.f4642f = 1 + j5;
            gVar.f4636t = j5;
            this.f4639c.add(gVar);
        }
        this.f4640d = null;
    }

    @Override // p050u.c
    public final Object e() {
        k.g(this.f4640d == null);
        ArrayDeque arrayDeque = this.f4637a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        g gVar = (g) arrayDeque.pollFirst();
        this.f4640d = gVar;
        return gVar;
    }

    public abstract b f();

    @Override // p050u.c
    public void flush() {
        ArrayDeque arrayDeque;
        this.f4642f = 0L;
        this.f4641e = 0L;
        while (true) {
            ArrayDeque arrayDeque2 = this.f4639c;
            boolean zIsEmpty = arrayDeque2.isEmpty();
            arrayDeque = this.f4637a;
            if (zIsEmpty) {
                break;
            }
            g gVar = (g) arrayDeque2.poll();
            int i2 = p044r.w.f4543a;
            gVar.h();
            arrayDeque.add(gVar);
        }
        g gVar2 = this.f4640d;
        if (gVar2 != null) {
            gVar2.h();
            arrayDeque.add(gVar2);
            this.f4640d = null;
        }
    }

    public abstract void g(g gVar);

    @Override // p050u.c
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public c d() {
        ArrayDeque arrayDeque = this.f4638b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.f4639c;
            if (arrayDeque2.isEmpty()) {
                return null;
            }
            g gVar = (g) arrayDeque2.peek();
            int i2 = p044r.w.f4543a;
            if (gVar.f4876p > this.f4641e) {
                return null;
            }
            g gVar2 = (g) arrayDeque2.poll();
            boolean zG = gVar2.g(4);
            ArrayDeque arrayDeque3 = this.f4637a;
            if (zG) {
                c cVar = (c) arrayDeque.pollFirst();
                cVar.b(4);
                gVar2.h();
                arrayDeque3.add(gVar2);
                return cVar;
            }
            g(gVar2);
            if (i()) {
                b bVarF = f();
                c cVar2 = (c) arrayDeque.pollFirst();
                long j2 = gVar2.f4876p;
                cVar2.f4879l = j2;
                cVar2.f4416n = bVarF;
                cVar2.f4417o = j2;
                gVar2.h();
                arrayDeque3.add(gVar2);
                return cVar2;
            }
            gVar2.h();
            arrayDeque3.add(gVar2);
        }
    }

    public abstract boolean i();

    @Override // p050u.c
    public void release() {
    }
}
