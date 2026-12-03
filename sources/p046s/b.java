package p046s;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b extends d {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f4653l;
    public final ArrayList m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f4654n;

    public b(long j2, int i2) {
        super(i2);
        this.f4653l = j2;
        this.m = new ArrayList();
        this.f4654n = new ArrayList();
    }

    public final b h(int i2) {
        ArrayList arrayList = this.f4654n;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            b bVar = (b) arrayList.get(i3);
            if (bVar.f4657k == i2) {
                return bVar;
            }
        }
        return null;
    }

    public final c i(int i2) {
        ArrayList arrayList = this.m;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            c cVar = (c) arrayList.get(i3);
            if (cVar.f4657k == i2) {
                return cVar;
            }
        }
        return null;
    }

    @Override // p046s.d
    public final String toString() {
        return d.c(this.f4657k) + " leaves: " + Arrays.toString(this.m.toArray()) + " containers: " + Arrays.toString(this.f4654n.toArray());
    }
}
