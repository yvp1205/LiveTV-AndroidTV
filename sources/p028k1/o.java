package p028k1;

import L.T;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f3482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3486e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3487f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f3488g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f3489h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3490i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final T f3491j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String[] f3492k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final o[] f3493l;
    public final Locale[] m;

    public o(boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2, p pVar, Integer num, String str, T t2, String[] strArr, o[] oVarArr, Locale[] localeArr) {
        this.f3482a = z2;
        this.f3483b = z3;
        this.f3484c = z4;
        this.f3485d = z5;
        this.f3486e = z6;
        this.f3487f = i2;
        this.f3488g = pVar;
        this.f3489h = num;
        this.f3490i = str;
        this.f3491j = t2;
        this.f3492k = strArr;
        this.f3493l = oVarArr;
        this.m = localeArr;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v1 k1.o, still in use, count: 2, list:
          (r8v1 k1.o) from 0x021e: PHI (r8v2 k1.o) = (r8v1 k1.o), (r8v4 k1.o) binds: [B:120:0x0211, B:312:0x04fc] A[DONT_GENERATE, DONT_INLINE]
          (r8v1 k1.o) from 0x01e8: MOVE (r30v5 k1.o) = (r8v1 k1.o) (LINE:489)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:59)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    public static p028k1.o a(org.json.JSONObject r35) {
        /*
            Method dump skipped, instruction units count: 1748
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p028k1.o.a(org.json.JSONObject):k1.o");
    }
}
