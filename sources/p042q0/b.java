package p042q0;

import A0.a;
import S0.C0089q;
import S0.G;
import S0.I;
import S0.X;
import S0.Z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p044r.k;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class b implements d {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0089q f4413l = new C0089q(new a(27), X.f2175k);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final I f4414j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long[] f4415k;

    /* JADX WARN: Code duplicated, block: B:37:0x00cf  */
    public b(Z z2) {
        int i2 = z2.m;
        long j2 = -9223372036854775807L;
        int i3 = 0;
        if (i2 == 1) {
            G gListIterator = z2.listIterator(0);
            Object next = gListIterator.next();
            if (gListIterator.hasNext()) {
                StringBuilder sb = new StringBuilder("expected one element but was: <");
                sb.append(next);
                while (i3 < 4 && gListIterator.hasNext()) {
                    sb.append(", ");
                    sb.append(gListIterator.next());
                    i3++;
                }
                if (gListIterator.hasNext()) {
                    sb.append(", ...");
                }
                sb.append('>');
                throw new IllegalArgumentException(sb.toString());
            }
            a aVar = (a) next;
            long j3 = aVar.f4410b;
            I i4 = aVar.f4409a;
            long j4 = aVar.f4411c;
            long j5 = j3 == -9223372036854775807L ? 0L : j3;
            if (j4 == -9223372036854775807L) {
                this.f4414j = I.n(i4);
                this.f4415k = new long[]{j5};
                return;
            } else {
                G g2 = I.f2152k;
                this.f4414j = I.o(i4, Z.f2178n);
                this.f4415k = new long[]{j5, j4 + j5};
                return;
            }
        }
        long[] jArr = new long[i2 * 2];
        this.f4415k = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        Z zP = I.p(f4413l, z2);
        int i5 = 0;
        while (i3 < zP.m) {
            a aVar2 = (a) zP.get(i3);
            long j6 = aVar2.f4410b;
            long j7 = aVar2.f4411c;
            I i6 = aVar2.f4409a;
            j6 = j6 == j2 ? 0L : j6;
            long j8 = j6 + j7;
            if (i5 != 0) {
                int i7 = i5 - 1;
                long j9 = this.f4415k[i7];
                if (j9 < j6) {
                    this.f4415k[i5] = j6;
                    arrayList.add(i6);
                    i5++;
                } else if (j9 == j6 && ((I) arrayList.get(i7)).isEmpty()) {
                    arrayList.set(i7, i6);
                } else {
                    k.w("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                    this.f4415k[i7] = j6;
                    arrayList.set(i7, i6);
                }
            } else {
                this.f4415k[i5] = j6;
                arrayList.add(i6);
                i5++;
            }
            if (j7 != j2) {
                this.f4415k[i5] = j8;
                arrayList.add(Z.f2178n);
                i5++;
            }
            i3++;
            j2 = j2;
        }
        this.f4414j = I.j(arrayList);
    }

    @Override // p042q0.d
    public final int a(long j2) {
        int iA = w.a(this.f4415k, j2, false);
        if (iA < this.f4414j.size()) {
            return iA;
        }
        return -1;
    }

    @Override // p042q0.d
    public final long d(int i2) {
        k.c(i2 < this.f4414j.size());
        return this.f4415k[i2];
    }

    @Override // p042q0.d
    public final List e(long j2) {
        int iE = w.e(this.f4415k, j2, false);
        if (iE != -1) {
            return (I) this.f4414j.get(iE);
        }
        G g2 = I.f2152k;
        return Z.f2178n;
    }

    @Override // p042q0.d
    public final int f() {
        return this.f4414j.size();
    }
}
