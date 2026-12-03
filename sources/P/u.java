package P;

import H.C0015k;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0015k f1860h = new C0015k(9);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0015k f1861i = new C0015k(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1862a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1867f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1868g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t[] f1864c = new t[5];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f1863b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1865d = -1;

    public u(int i2) {
        this.f1862a = i2;
    }

    public final void a(float f2, int i2) {
        t tVar;
        int i3 = this.f1865d;
        ArrayList arrayList = this.f1863b;
        if (i3 != 1) {
            Collections.sort(arrayList, f1860h);
            this.f1865d = 1;
        }
        int i4 = this.f1868g;
        t[] tVarArr = this.f1864c;
        if (i4 > 0) {
            int i5 = i4 - 1;
            this.f1868g = i5;
            tVar = tVarArr[i5];
        } else {
            tVar = new t();
        }
        int i6 = this.f1866e;
        this.f1866e = i6 + 1;
        tVar.f1857a = i6;
        tVar.f1858b = i2;
        tVar.f1859c = f2;
        arrayList.add(tVar);
        this.f1867f += i2;
        while (true) {
            int i7 = this.f1867f;
            int i8 = this.f1862a;
            if (i7 <= i8) {
                return;
            }
            int i9 = i7 - i8;
            t tVar2 = (t) arrayList.get(0);
            int i10 = tVar2.f1858b;
            if (i10 <= i9) {
                this.f1867f -= i10;
                arrayList.remove(0);
                int i11 = this.f1868g;
                if (i11 < 5) {
                    this.f1868g = i11 + 1;
                    tVarArr[i11] = tVar2;
                }
            } else {
                tVar2.f1858b = i10 - i9;
                this.f1867f -= i9;
            }
        }
    }

    public final float b() {
        int i2 = this.f1865d;
        ArrayList arrayList = this.f1863b;
        if (i2 != 0) {
            Collections.sort(arrayList, f1861i);
            this.f1865d = 0;
        }
        float f2 = 0.5f * this.f1867f;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            t tVar = (t) arrayList.get(i4);
            i3 += tVar.f1858b;
            if (i3 >= f2) {
                return tVar.f1859c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((t) arrayList.get(arrayList.size() - 1)).f1859c;
    }
}
