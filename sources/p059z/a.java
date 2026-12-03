package p059z;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f5838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f5839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f5840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f5841f;

    public a(long j2, int i2, ArrayList arrayList, List list, List list2, List list3) {
        this.f5836a = j2;
        this.f5837b = i2;
        this.f5838c = Collections.unmodifiableList(arrayList);
        this.f5839d = Collections.unmodifiableList(list);
        this.f5840e = Collections.unmodifiableList(list2);
        this.f5841f = Collections.unmodifiableList(list3);
    }
}
