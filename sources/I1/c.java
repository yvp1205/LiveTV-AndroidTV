package I1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import v1.m;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends d {
    public static List Y(b bVar) {
        Iterator it = bVar.iterator();
        if (!it.hasNext()) {
            return m.f5305j;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return p012e1.d.q(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
