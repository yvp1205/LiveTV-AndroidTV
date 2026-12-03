package S0;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class N extends n0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2158j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f2159k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f2160l;
    public final Iterator m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f2161n;

    public N() {
        this.f2158j = 2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        Object next;
        int i2 = this.f2158j;
        if (i2 == 4) {
            throw new IllegalStateException();
        }
        int iA = C0.c.a(i2);
        if (iA == 0) {
            return true;
        }
        if (iA == 2) {
            return false;
        }
        this.f2158j = 4;
        switch (this.f2160l) {
            case 0:
                do {
                    Iterator it = this.m;
                    if (!it.hasNext()) {
                        this.f2158j = 3;
                        next = null;
                    } else {
                        next = it.next();
                    }
                    break;
                } while (!((R0.e) this.f2161n).apply(next));
                break;
            default:
                do {
                    Iterator it2 = this.m;
                    if (!it2.hasNext()) {
                        this.f2158j = 3;
                        next = null;
                    } else {
                        next = it2.next();
                    }
                    break;
                } while (!((h0) this.f2161n).f2214k.contains(next));
                break;
        }
        this.f2159k = next;
        if (this.f2158j == 3) {
            return false;
        }
        this.f2158j = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f2158j = 2;
        Object obj = this.f2159k;
        this.f2159k = null;
        return obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public N(Iterator it, R0.e eVar) {
        this();
        this.f2160l = 0;
        this.m = it;
        this.f2161n = eVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public N(h0 h0Var) {
        this();
        this.f2160l = 1;
        this.f2161n = h0Var;
        this.m = h0Var.f2213j.iterator();
    }
}
