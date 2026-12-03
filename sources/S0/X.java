package S0;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class X extends Y implements Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final X f2175k = new X(0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final X f2176l = new X(1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2177j;

    public /* synthetic */ X(int i2) {
        this.f2177j = i2;
    }

    @Override // S0.Y
    public final Y a() {
        switch (this.f2177j) {
            case 0:
                return f2176l;
            default:
                return f2175k;
        }
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f2177j) {
            case 0:
                Comparable comparable = (Comparable) obj;
                Comparable comparable2 = (Comparable) obj2;
                comparable.getClass();
                comparable2.getClass();
                return comparable.compareTo(comparable2);
            default:
                Comparable comparable3 = (Comparable) obj;
                Comparable comparable4 = (Comparable) obj2;
                comparable3.getClass();
                if (comparable3 == comparable4) {
                    return 0;
                }
                return comparable4.compareTo(comparable3);
        }
    }

    public final String toString() {
        switch (this.f2177j) {
            case 0:
                return "Ordering.natural()";
            default:
                return "Ordering.natural().reverse()";
        }
    }
}
