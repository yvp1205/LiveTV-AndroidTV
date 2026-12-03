package E1;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements H1.a, Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient H1.a f614j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f615k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Class f616l;
    public final String m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f617n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f618o;

    public c(Object obj, Class cls, String str, String str2, boolean z2) {
        this.f615k = obj;
        this.f616l = cls;
        this.m = str;
        this.f617n = str2;
        this.f618o = z2;
    }

    public final d a() {
        boolean z2 = this.f618o;
        Class cls = this.f616l;
        if (!z2) {
            return l.a(cls);
        }
        l.f627a.getClass();
        return new j(cls);
    }
}
