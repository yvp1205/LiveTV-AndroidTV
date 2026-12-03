package P1;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f1883a;

    static {
        try {
            Iterator it = Arrays.asList(new L1.b()).iterator();
            E1.h.e(it, "<this>");
            f1883a = I1.c.Y(new I1.a(new I1.e(it)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
