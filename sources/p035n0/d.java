package p035n0;

import java.util.Arrays;
import p044r.k;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f3790c = new long[10];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f3791d = new Object[10];

    public synchronized void a(long j2, Object obj) {
        int i2 = this.f3789b;
        if (i2 > 0) {
            if (j2 <= ((long[]) this.f3790c)[((this.f3788a + i2) - 1) % ((Object[]) this.f3791d).length]) {
                b();
            }
        }
        c();
        int i3 = this.f3788a;
        int i4 = this.f3789b;
        Object[] objArr = (Object[]) this.f3791d;
        int length = (i3 + i4) % objArr.length;
        ((long[]) this.f3790c)[length] = j2;
        objArr[length] = obj;
        this.f3789b = i4 + 1;
    }

    public synchronized void b() {
        this.f3788a = 0;
        this.f3789b = 0;
        Arrays.fill((Object[]) this.f3791d, (Object) null);
    }

    public void c() {
        int length = ((Object[]) this.f3791d).length;
        if (this.f3789b < length) {
            return;
        }
        int i2 = length * 2;
        long[] jArr = new long[i2];
        Object[] objArr = new Object[i2];
        int i3 = this.f3788a;
        int i4 = length - i3;
        System.arraycopy((long[]) this.f3790c, i3, jArr, 0, i4);
        System.arraycopy((Object[]) this.f3791d, this.f3788a, objArr, 0, i4);
        int i5 = this.f3788a;
        if (i5 > 0) {
            System.arraycopy((long[]) this.f3790c, 0, jArr, i4, i5);
            System.arraycopy((Object[]) this.f3791d, 0, objArr, i4, this.f3788a);
        }
        this.f3790c = jArr;
        this.f3791d = objArr;
        this.f3788a = 0;
    }

    public synchronized Object d() {
        return this.f3789b == 0 ? null : f();
    }

    public synchronized Object e(long j2) {
        Object objF;
        objF = null;
        while (this.f3789b > 0 && j2 - ((long[]) this.f3790c)[this.f3788a] >= 0) {
            objF = f();
        }
        return objF;
    }

    public Object f() {
        k.g(this.f3789b > 0);
        Object[] objArr = (Object[]) this.f3791d;
        int i2 = this.f3788a;
        Object obj = objArr[i2];
        objArr[i2] = null;
        this.f3788a = (i2 + 1) % objArr.length;
        this.f3789b--;
        return obj;
    }

    public synchronized int g() {
        return this.f3789b;
    }
}
