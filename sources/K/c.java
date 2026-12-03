package K;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p037o.C0136n;
import p037o.K;

/* JADX INFO: loaded from: classes.dex */
public final class c implements G.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1042d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f1043e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b[] f1044f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f1045g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f1046h;

    public c(int i2, int i3, long j2, long j3, int i4, boolean z2, a aVar, b[] bVarArr) {
        this.f1039a = i2;
        this.f1040b = i3;
        this.f1045g = j2;
        this.f1046h = j3;
        this.f1041c = i4;
        this.f1042d = z2;
        this.f1043e = aVar;
        this.f1044f = bVarArr;
    }

    @Override // G.a
    public final Object a(List list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        b bVar = null;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            K k2 = (K) arrayList.get(i2);
            b bVar2 = this.f1044f[k2.f3966k];
            if (bVar2 != bVar && bVar != null) {
                arrayList2.add(bVar.a((C0136n[]) arrayList3.toArray(new C0136n[0])));
                arrayList3.clear();
            }
            arrayList3.add(bVar2.f1033j[k2.f3967l]);
            i2++;
            bVar = bVar2;
        }
        if (bVar != null) {
            arrayList2.add(bVar.a((C0136n[]) arrayList3.toArray(new C0136n[0])));
        }
        return new c(this.f1039a, this.f1040b, this.f1045g, this.f1046h, this.f1041c, this.f1042d, this.f1043e, (b[]) arrayList2.toArray(new b[0]));
    }
}
