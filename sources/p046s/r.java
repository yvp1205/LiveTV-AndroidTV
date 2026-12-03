package p046s;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.PriorityQueue;
import p044r.k;
import p044r.o;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f4717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f4718b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayDeque f4719c = new ArrayDeque();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PriorityQueue f4720d = new PriorityQueue();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4721e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p f4722f;

    public r(q qVar) {
        this.f4717a = qVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        if (r8 < r0.f4716k) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j2, o oVar) {
        int i2 = this.f4721e;
        if (i2 != 0) {
            PriorityQueue priorityQueue = this.f4720d;
            if (i2 != -1 && priorityQueue.size() >= this.f4721e) {
                p pVar = (p) priorityQueue.peek();
                int i3 = w.f4543a;
            }
            ArrayDeque arrayDeque = this.f4718b;
            o oVar2 = arrayDeque.isEmpty() ? new o() : (o) arrayDeque.pop();
            oVar2.D(oVar.a());
            System.arraycopy(oVar.f4528a, oVar.f4529b, oVar2.f4528a, 0, oVar2.a());
            p pVar2 = this.f4722f;
            if (pVar2 != null && j2 == pVar2.f4716k) {
                pVar2.f4715j.add(oVar2);
                return;
            }
            ArrayDeque arrayDeque2 = this.f4719c;
            p pVar3 = arrayDeque2.isEmpty() ? new p() : (p) arrayDeque2.pop();
            ArrayList arrayList = pVar3.f4715j;
            k.c(j2 != -9223372036854775807L);
            k.g(arrayList.isEmpty());
            pVar3.f4716k = j2;
            arrayList.add(oVar2);
            priorityQueue.add(pVar3);
            this.f4722f = pVar3;
            int i4 = this.f4721e;
            if (i4 != -1) {
                b(i4);
                return;
            }
            return;
        }
        this.f4717a.a(j2, oVar);
    }

    public final void b(int i2) {
        ArrayList arrayList;
        while (true) {
            PriorityQueue priorityQueue = this.f4720d;
            if (priorityQueue.size() <= i2) {
                return;
            }
            p pVar = (p) priorityQueue.poll();
            int i3 = w.f4543a;
            int i4 = 0;
            while (true) {
                arrayList = pVar.f4715j;
                if (i4 >= arrayList.size()) {
                    break;
                }
                this.f4717a.a(pVar.f4716k, (o) arrayList.get(i4));
                this.f4718b.push((o) arrayList.get(i4));
                i4++;
            }
            arrayList.clear();
            p pVar2 = this.f4722f;
            if (pVar2 != null && pVar2.f4716k == pVar.f4716k) {
                this.f4722f = null;
            }
            this.f4719c.push(pVar);
        }
    }
}
