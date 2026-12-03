package O;

import B.z;
import L.k0;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.Map;
import java.util.Objects;
import p037o.T;

/* JADX INFO: loaded from: classes.dex */
public final class j extends T {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final /* synthetic */ int f1718A = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f1719r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f1720s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f1721t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f1722u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f1723v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f1724w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f1725x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final SparseArray f1726y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final SparseBooleanArray f1727z;

    static {
        new j(new i());
        p044r.w.E(1000);
        p044r.w.E(1001);
        p044r.w.E(1002);
        p044r.w.E(1003);
        z.j(1004, 1005, 1006, 1007, 1008);
        z.j(1009, 1010, 1011, 1012, 1013);
        z.j(1014, 1015, 1016, 1017, 1018);
    }

    public j(i iVar) {
        super(iVar);
        this.f1719r = iVar.f1709r;
        this.f1720s = iVar.f1710s;
        this.f1721t = iVar.f1711t;
        this.f1722u = iVar.f1712u;
        this.f1723v = iVar.f1713v;
        this.f1724w = iVar.f1714w;
        this.f1725x = iVar.f1715x;
        this.f1726y = iVar.f1716y;
        this.f1727z = iVar.f1717z;
    }

    @Override // p037o.T
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j.class == obj.getClass()) {
            j jVar = (j) obj;
            if (super.equals(jVar) && this.f1719r == jVar.f1719r && this.f1720s == jVar.f1720s && this.f1721t == jVar.f1721t && this.f1722u == jVar.f1722u && this.f1723v == jVar.f1723v && this.f1724w == jVar.f1724w && this.f1725x == jVar.f1725x) {
                SparseBooleanArray sparseBooleanArray = jVar.f1727z;
                SparseBooleanArray sparseBooleanArray2 = this.f1727z;
                int size = sparseBooleanArray2.size();
                if (sparseBooleanArray.size() == size) {
                    for (int i2 = 0; i2 < size; i2++) {
                        if (sparseBooleanArray.indexOfKey(sparseBooleanArray2.keyAt(i2)) >= 0) {
                        }
                    }
                    SparseArray sparseArray = jVar.f1726y;
                    SparseArray sparseArray2 = this.f1726y;
                    int size2 = sparseArray2.size();
                    if (sparseArray.size() == size2) {
                        for (int i3 = 0; i3 < size2; i3++) {
                            int iIndexOfKey = sparseArray.indexOfKey(sparseArray2.keyAt(i3));
                            if (iIndexOfKey >= 0) {
                                Map map = (Map) sparseArray2.valueAt(i3);
                                Map map2 = (Map) sparseArray.valueAt(iIndexOfKey);
                                if (map2.size() == map.size()) {
                                    for (Map.Entry entry : map.entrySet()) {
                                        k0 k0Var = (k0) entry.getKey();
                                        if (map2.containsKey(k0Var)) {
                                            Object value = entry.getValue();
                                            Object obj2 = map2.get(k0Var);
                                            int i4 = p044r.w.f4543a;
                                            if (!Objects.equals(value, obj2)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p037o.T
    public final int hashCode() {
        return (((((((((((((((super.hashCode() + 31) * 31) + (this.f1719r ? 1 : 0)) * 961) + (this.f1720s ? 1 : 0)) * 961) + (this.f1721t ? 1 : 0)) * 28629151) + (this.f1722u ? 1 : 0)) * 31) + (this.f1723v ? 1 : 0)) * 31) + (this.f1724w ? 1 : 0)) * 961) + (this.f1725x ? 1 : 0)) * 31;
    }
}
