package B;

import android.content.Context;
import p052v.RunnableC0149a;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f77a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f78b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f79c;

    public void a(double d2, double d3) {
        double[] dArr = (double[]) this.f78b;
        double d4 = 1.0d;
        if (!this.f77a) {
            d4 = 1.0d / (((dArr[7] * d3) + (dArr[3] * d2)) + dArr[15]);
        }
        double d5 = ((dArr[4] * d3) + (dArr[0] * d2) + dArr[12]) * d4;
        double d6 = ((dArr[5] * d3) + (dArr[1] * d2) + dArr[13]) * d4;
        double[] dArr2 = (double[]) this.f79c;
        if (d5 < dArr2[0]) {
            dArr2[0] = d5;
        } else if (d5 > dArr2[1]) {
            dArr2[1] = d5;
        }
        if (d6 < dArr2[2]) {
            dArr2[2] = d6;
        } else if (d6 > dArr2[3]) {
            dArr2[3] = d6;
        }
    }

    public void b() {
        RunnableC0149a runnableC0149a = (RunnableC0149a) this.f79c;
        Context context = (Context) this.f78b;
        if (this.f77a) {
            context.unregisterReceiver(runnableC0149a);
            this.f77a = false;
        }
    }
}
