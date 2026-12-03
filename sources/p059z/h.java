package p059z;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f5877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f5878d;

    public h(String str, long j2, ArrayList arrayList, List list) {
        this.f5875a = str;
        this.f5876b = j2;
        this.f5877c = Collections.unmodifiableList(arrayList);
        this.f5878d = Collections.unmodifiableList(list);
    }
}
