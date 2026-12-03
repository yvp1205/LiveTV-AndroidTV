package Z;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import p044r.o;

/* JADX INFO: loaded from: classes.dex */
public final class c extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long[] f2543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long[] f2544d;

    public static Serializable d(int i2, o oVar) {
        if (i2 == 0) {
            return Double.valueOf(Double.longBitsToDouble(oVar.o()));
        }
        if (i2 == 1) {
            return Boolean.valueOf(oVar.u() == 1);
        }
        if (i2 == 2) {
            return f(oVar);
        }
        if (i2 != 3) {
            if (i2 == 8) {
                return e(oVar);
            }
            if (i2 != 10) {
                if (i2 != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(oVar.o()));
                oVar.H(2);
                return date;
            }
            int iY = oVar.y();
            ArrayList arrayList = new ArrayList(iY);
            for (int i3 = 0; i3 < iY; i3++) {
                Serializable serializableD = d(oVar.u(), oVar);
                if (serializableD != null) {
                    arrayList.add(serializableD);
                }
            }
            return arrayList;
        }
        HashMap map = new HashMap();
        while (true) {
            String strF = f(oVar);
            int iU = oVar.u();
            if (iU == 9) {
                return map;
            }
            Serializable serializableD2 = d(iU, oVar);
            if (serializableD2 != null) {
                map.put(strF, serializableD2);
            }
        }
    }

    public static HashMap e(o oVar) {
        int iY = oVar.y();
        HashMap map = new HashMap(iY);
        for (int i2 = 0; i2 < iY; i2++) {
            String strF = f(oVar);
            Serializable serializableD = d(oVar.u(), oVar);
            if (serializableD != null) {
                map.put(strF, serializableD);
            }
        }
        return map;
    }

    public static String f(o oVar) {
        int iA = oVar.A();
        int i2 = oVar.f4529b;
        oVar.H(iA);
        return new String(oVar.f4528a, i2, iA);
    }
}
