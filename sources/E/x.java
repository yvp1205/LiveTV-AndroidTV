package E;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x implements Comparator {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C f607j;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        C c2 = this.f607j;
        return c2.d(obj2) - c2.d(obj);
    }
}
