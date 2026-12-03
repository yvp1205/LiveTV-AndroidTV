package v1;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends p012e1.d {
    public static List P(Object... objArr) {
        if (objArr.length <= 0) {
            return m.f5305j;
        }
        List listAsList = Arrays.asList(objArr);
        E1.h.d(listAsList, "asList(...)");
        return listAsList;
    }
}
