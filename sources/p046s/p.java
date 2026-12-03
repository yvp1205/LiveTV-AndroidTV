package p046s;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class p implements Comparable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f4716k = -9223372036854775807L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f4715j = new ArrayList();

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f4716k, ((p) obj).f4716k);
    }
}
