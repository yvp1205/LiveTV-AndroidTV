package p052v;

import R0.h;
import android.content.Context;
import android.os.Looper;
import p037o.C0125c;
import p044r.q;
import p044r.w;

/* JADX INFO: renamed from: v.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0162n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f5260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0151c f5261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f5262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0151c f5263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0151c f5264f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Looper f5265g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f5266h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0125c f5267i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f5268j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f5269k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final h0 f5270l;
    public final C0157i m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f5271n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f5272o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f5273p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f5274q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f5275r;

    public C0162n(Context context) {
        C0151c c0151c = new C0151c(context, 1);
        C0151c c0151c2 = new C0151c(context, 2);
        C0151c c0151c3 = new C0151c(context, 3);
        C0151c c0151c4 = new C0151c(context, 4);
        context.getClass();
        this.f5259a = context;
        this.f5261c = c0151c;
        this.f5262d = c0151c2;
        this.f5263e = c0151c3;
        this.f5264f = c0151c4;
        int i2 = w.f4543a;
        Looper looperMyLooper = Looper.myLooper();
        this.f5265g = looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper;
        this.f5267i = C0125c.f4053c;
        this.f5268j = 1;
        this.f5269k = true;
        this.f5270l = h0.f5220c;
        this.m = new C0157i(w.J(20L), w.J(500L));
        this.f5260b = q.f4534a;
        this.f5271n = 500L;
        this.f5272o = 2000L;
        this.f5273p = true;
        this.f5275r = "";
        this.f5266h = -1000;
    }
}
