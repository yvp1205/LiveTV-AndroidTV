package C;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class n implements G.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f337c;

    public n(String str, List list, boolean z2) {
        this.f335a = str;
        this.f336b = Collections.unmodifiableList(list);
        this.f337c = z2;
    }
}
