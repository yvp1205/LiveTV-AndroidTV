package C;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p037o.C0136n;
import p037o.K;

/* JADX INFO: loaded from: classes.dex */
public final class m extends n {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final m f326l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f330g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0136n f331h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f332i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Map f333j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f334k;

    static {
        List list = Collections.EMPTY_LIST;
        f326l = new m("", list, list, list, list, list, list, null, list, false, Collections.EMPTY_MAP, list);
    }

    public m(String str, List list, List list2, List list3, List list4, List list5, List list6, C0136n c0136n, List list7, boolean z2, Map map, List list8) {
        super(str, list, z2);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list2.size(); i2++) {
            Uri uri = ((l) list2.get(i2)).f320a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        b(list3, arrayList);
        b(list4, arrayList);
        b(list5, arrayList);
        b(list6, arrayList);
        this.f327d = Collections.unmodifiableList(arrayList);
        this.f328e = Collections.unmodifiableList(list2);
        Collections.unmodifiableList(list3);
        this.f329f = Collections.unmodifiableList(list4);
        this.f330g = Collections.unmodifiableList(list5);
        Collections.unmodifiableList(list6);
        this.f331h = c0136n;
        this.f332i = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.f333j = Collections.unmodifiableMap(map);
        this.f334k = Collections.unmodifiableList(list8);
    }

    public static void b(List list, ArrayList arrayList) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            Uri uri = ((k) list.get(i2)).f317a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
    }

    public static ArrayList c(List list, int i2, List list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i3 = 0; i3 < list.size(); i3++) {
            Object obj = list.get(i3);
            for (int i4 = 0; i4 < list2.size(); i4++) {
                K k2 = (K) list2.get(i4);
                if (k2.f3966k == i2 && k2.f3967l == i3) {
                    arrayList.add(obj);
                    break;
                }
            }
        }
        return arrayList;
    }

    @Override // G.a
    public final Object a(List list) {
        ArrayList arrayListC = c(this.f328e, 0, list);
        List list2 = Collections.EMPTY_LIST;
        return new m(this.f335a, this.f336b, arrayListC, list2, c(this.f329f, 1, list), c(this.f330g, 2, list), list2, this.f331h, this.f332i, this.f337c, this.f333j, this.f334k);
    }
}
