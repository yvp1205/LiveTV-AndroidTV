package p059z;

import G.a;
import H.D;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import p037o.K;
import p037o.r;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f5850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f5851f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f5852g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f5853h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final D f5854i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r f5855j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Uri f5856k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i f5857l;
    public final List m;

    public c(long j2, long j3, long j4, boolean z2, long j5, long j6, long j7, long j8, i iVar, D d2, r rVar, Uri uri, ArrayList arrayList) {
        this.f5846a = j2;
        this.f5847b = j3;
        this.f5848c = j4;
        this.f5849d = z2;
        this.f5850e = j5;
        this.f5851f = j6;
        this.f5852g = j7;
        this.f5853h = j8;
        this.f5857l = iVar;
        this.f5854i = d2;
        this.f5856k = uri;
        this.f5855j = rVar;
        this.m = arrayList;
    }

    @Override // G.a
    public final Object a(List list) {
        long j2;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new K());
        ArrayList arrayList = new ArrayList();
        long j3 = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= this.m.size()) {
                break;
            }
            if (((K) linkedList.peek()).f3965j != i2) {
                long jC = c(i2);
                if (jC != -9223372036854775807L) {
                    j3 += jC;
                }
            } else {
                h hVarB = b(i2);
                List list2 = hVarB.f5877c;
                K k2 = (K) linkedList.poll();
                int i3 = k2.f3965j;
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    int i4 = k2.f3966k;
                    a aVar = (a) list2.get(i4);
                    List list3 = aVar.f5838c;
                    ArrayList arrayList3 = new ArrayList();
                    do {
                        arrayList3.add((m) list3.get(k2.f3967l));
                        k2 = (K) linkedList.poll();
                        if (k2.f3965j != i3) {
                            break;
                        }
                    } while (k2.f3966k == i4);
                    j2 = j3;
                    arrayList2.add(new a(aVar.f5836a, aVar.f5837b, arrayList3, aVar.f5839d, aVar.f5840e, aVar.f5841f));
                    if (k2.f3965j != i3) {
                        break;
                    }
                    j3 = j2;
                }
                linkedList.addFirst(k2);
                arrayList.add(new h(hVarB.f5875a, hVarB.f5876b - j2, arrayList2, hVarB.f5878d));
                j3 = j2;
            }
            i2++;
        }
        long j4 = j3;
        long j5 = this.f5847b;
        return new c(this.f5846a, j5 != -9223372036854775807L ? j5 - j4 : -9223372036854775807L, this.f5848c, this.f5849d, this.f5850e, this.f5851f, this.f5852g, this.f5853h, this.f5857l, this.f5854i, this.f5855j, this.f5856k, arrayList);
    }

    public final h b(int i2) {
        return (h) this.m.get(i2);
    }

    public final long c(int i2) {
        long j2;
        long j3;
        List list = this.m;
        if (i2 == list.size() - 1) {
            j2 = this.f5847b;
            if (j2 == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            j3 = ((h) list.get(i2)).f5876b;
        } else {
            j2 = ((h) list.get(i2 + 1)).f5876b;
            j3 = ((h) list.get(i2)).f5876b;
        }
        return j2 - j3;
    }

    public final long d(int i2) {
        return w.J(c(i2));
    }
}
