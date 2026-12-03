package H0;

import B.z;
import D1.l;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import v1.m;

/* JADX INFO: loaded from: classes.dex */
public final class f extends p000a.a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f879o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f880p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f881q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final i f882r;

    /* JADX WARN: Code duplicated, block: B:15:0x0051  */
    public f(Object obj, String str, a aVar, int i2) {
        List listQ;
        E1.h.e(obj, "value");
        z.n("verificationMode", i2);
        this.f879o = obj;
        this.f880p = str;
        this.f881q = i2;
        String strN = p000a.a.n(obj, str);
        E1.h.e(strN, "message");
        i iVar = new i(strN);
        StackTraceElement[] stackTrace = iVar.getStackTrace();
        E1.h.d(stackTrace, "stackTrace");
        int length = stackTrace.length - 2;
        length = length < 0 ? 0 : length;
        if (length < 0) {
            throw new IllegalArgumentException(("Requested element count " + length + " is less than zero.").toString());
        }
        if (length != 0) {
            int length2 = stackTrace.length;
            if (length >= length2) {
                int length3 = stackTrace.length;
                if (length3 != 0) {
                    listQ = length3 != 1 ? new ArrayList(new v1.b(stackTrace, false)) : p012e1.d.q(stackTrace[0]);
                } else {
                    listQ = m.f5305j;
                }
            } else if (length == 1) {
                listQ = p012e1.d.q(stackTrace[length2 - 1]);
            } else {
                ArrayList arrayList = new ArrayList(length);
                for (int i3 = length2 - length; i3 < length2; i3++) {
                    arrayList.add(stackTrace[i3]);
                }
                listQ = arrayList;
            }
        } else {
            listQ = m.f5305j;
        }
        iVar.setStackTrace((StackTraceElement[]) listQ.toArray(new StackTraceElement[0]));
        this.f882r = iVar;
    }

    @Override // p000a.a
    public final Object l() throws i {
        int iA = C0.c.a(this.f881q);
        if (iA == 0) {
            throw this.f882r;
        }
        if (iA != 1) {
            if (iA == 2) {
                return null;
            }
            throw new D0.c();
        }
        String strN = p000a.a.n(this.f879o, this.f880p);
        E1.h.e(strN, "message");
        Log.d("g", strN);
        return null;
    }

    @Override // p000a.a
    public final p000a.a N(String str, l lVar) {
        return this;
    }
}
