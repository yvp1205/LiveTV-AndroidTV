package P;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1836d;

    public i(int i2, int i3, int i4, int i5) {
        this.f1833a = i2;
        this.f1834b = i3;
        this.f1835c = i4;
        this.f1836d = i5;
    }

    public final boolean a(int i2) {
        if (i2 == 1) {
            if (this.f1833a - this.f1834b <= 1) {
                return false;
            }
        } else if (this.f1835c - this.f1836d <= 1) {
            return false;
        }
        return true;
    }
}
