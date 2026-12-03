package io.flutter.plugin.editing;

import L.T;
import android.graphics.Rect;
import android.view.View;
import p028k1.o;
import p028k1.q;

/* JADX INFO: loaded from: classes.dex */
public final class k implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f3109a;

    public /* synthetic */ k(m mVar) {
        this.f3109a = mVar;
    }

    public void a(int i2, o oVar) {
        m mVar = this.f3109a;
        mVar.d();
        mVar.f3117f = oVar;
        mVar.f3116e = new l(2, i2);
        mVar.f3119h.e(mVar);
        T t2 = oVar.f3491j;
        mVar.f3119h = new g(t2 != null ? (q) t2.f1239l : null, mVar.f3112a);
        mVar.e(oVar);
        mVar.f3120i = true;
        if (mVar.f3116e.f3110a == 3) {
            mVar.f3126p = false;
        }
        mVar.m = null;
        mVar.f3119h.a(mVar);
    }

    public void b(double d2, double d3, double[] dArr) {
        double[] dArr2 = new double[4];
        boolean z2 = dArr[3] == 0.0d && dArr[7] == 0.0d && dArr[15] == 1.0d;
        double d4 = dArr[12];
        double d5 = dArr[15];
        double d6 = d4 / d5;
        dArr2[1] = d6;
        dArr2[0] = d6;
        double d7 = dArr[13] / d5;
        dArr2[3] = d7;
        dArr2[2] = d7;
        B.f fVar = new B.f();
        fVar.f77a = z2;
        fVar.f78b = dArr;
        fVar.f79c = dArr2;
        fVar.a(d2, 0.0d);
        fVar.a(d2, d3);
        fVar.a(0.0d, d3);
        m mVar = this.f3109a;
        double d8 = mVar.f3112a.getContext().getResources().getDisplayMetrics().density;
        mVar.m = new Rect((int) (dArr2[0] * d8), (int) (dArr2[2] * d8), (int) Math.ceil(dArr2[1] * d8), (int) Math.ceil(dArr2[3] * d8));
    }

    public void c(q qVar) {
        q qVar2;
        int i2;
        int i3;
        m mVar = this.f3109a;
        View view = mVar.f3112a;
        if (!mVar.f3120i && (qVar2 = mVar.f3125o) != null && (i2 = qVar2.f3500d) >= 0 && (i3 = qVar2.f3501e) > i2) {
            int i4 = i3 - i2;
            int i5 = qVar.f3501e;
            int i6 = qVar.f3500d;
            boolean z2 = true;
            if (i4 == i5 - i6) {
                int i7 = 0;
                while (true) {
                    if (i7 >= i4) {
                        z2 = false;
                        break;
                    } else if (qVar2.f3497a.charAt(i7 + i2) != qVar.f3497a.charAt(i7 + i6)) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            mVar.f3120i = z2;
        }
        mVar.f3125o = qVar;
        mVar.f3119h.f(qVar);
        if (mVar.f3120i) {
            mVar.f3113b.restartInput(view);
            mVar.f3120i = false;
        }
    }
}
