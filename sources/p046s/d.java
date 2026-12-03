package p046s;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f4656j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4657k;

    public /* synthetic */ d() {
    }

    public static String c(int i2) {
        return "" + ((char) ((i2 >> 24) & 255)) + ((char) ((i2 >> 16) & 255)) + ((char) ((i2 >> 8) & 255)) + ((char) (i2 & 255));
    }

    public void b(int i2) {
        this.f4657k = i2 | this.f4657k;
    }

    public boolean g(int i2) {
        return (this.f4657k & i2) == i2;
    }

    public String toString() {
        switch (this.f4656j) {
            case 0:
                return c(this.f4657k);
            default:
                return super.toString();
        }
    }

    public d(int i2) {
        this.f4657k = i2;
    }
}
