package S0;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f2141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2143c;

    public C(int i2) {
        r.d("initialCapacity", i2);
        this.f2141a = new Object[i2];
        this.f2142b = 0;
    }

    public static int e(int i2, int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("cannot store more than MAX_VALUE elements");
        }
        if (i3 <= i2) {
            return i2;
        }
        int iHighestOneBit = i2 + (i2 >> 1) + 1;
        if (iHighestOneBit < i3) {
            iHighestOneBit = Integer.highestOneBit(i3 - 1) << 1;
        }
        if (iHighestOneBit < 0) {
            return Integer.MAX_VALUE;
        }
        return iHighestOneBit;
    }

    public final void a(Object obj) {
        obj.getClass();
        d(1);
        Object[] objArr = this.f2141a;
        int i2 = this.f2142b;
        this.f2142b = i2 + 1;
        objArr[i2] = obj;
    }

    public abstract C b(Object obj);

    public final void c(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            d(collection.size());
            if (collection instanceof D) {
                this.f2142b = ((D) collection).b(this.f2142b, this.f2141a);
                return;
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            b(it.next());
        }
    }

    public final void d(int i2) {
        Object[] objArr = this.f2141a;
        int iE = e(objArr.length, this.f2142b + i2);
        if (iE > objArr.length || this.f2143c) {
            this.f2141a = Arrays.copyOf(this.f2141a, iE);
            this.f2143c = false;
        }
    }
}
