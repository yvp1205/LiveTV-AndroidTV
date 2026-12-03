package p038o0;

import T.I;
import T.q;
import p031l1.n;
import p044r.o;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public I f4263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public q f4264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g f4265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f4266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f4267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f4268g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4269h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4270i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f4272k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4273l;
    public boolean m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f4262a = new e(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public n f4271j = new n();

    public void a(long j2) {
        this.f4268g = j2;
    }

    public abstract long b(o oVar);

    public abstract boolean c(o oVar, long j2, n nVar);

    public void d(boolean z2) {
        if (z2) {
            this.f4271j = new n();
            this.f4267f = 0L;
            this.f4269h = 0;
        } else {
            this.f4269h = 1;
        }
        this.f4266e = -1L;
        this.f4268g = 0L;
    }
}
