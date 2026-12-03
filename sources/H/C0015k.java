package H;

import S0.AbstractC0097z;
import S0.C0095x;
import S0.Y;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p037o.C0136n;

/* JADX INFO: renamed from: H.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0015k implements Comparator {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f787j;

    public /* synthetic */ C0015k(int i2) {
        this.f787j = i2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f787j) {
            case 0:
                return C0017m.b(((C0016l) obj).f788a.f783c, ((C0016l) obj2).f788a.f783c);
            case 1:
                return ((C0136n) obj2).f4136j - ((C0136n) obj).f4136j;
            case 2:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (num.intValue() == -1) {
                    return num2.intValue() == -1 ? 0 : -1;
                }
                if (num2.intValue() == -1) {
                    return 1;
                }
                return num.intValue() - num2.intValue();
            case 3:
                return Integer.compare(((O.g) ((List) obj).get(0)).f1706o, ((O.g) ((List) obj2).get(0)).f1706o);
            case 4:
                return ((O.f) Collections.max((List) obj)).compareTo((O.f) Collections.max((List) obj2));
            case 5:
                List list = (List) obj;
                List list2 = (List) obj2;
                int i2 = 8;
                return C0095x.f(O.q.c((O.q) Collections.max(list, new C0015k(7)), (O.q) Collections.max(list2, new C0015k(7)))).a(list.size(), list2.size()).b((O.q) Collections.max(list, new C0015k(i2)), (O.q) Collections.max(list2, new C0015k(i2)), new C0015k(i2)).e();
            case 6:
                return ((O.n) ((List) obj).get(0)).compareTo((O.n) ((List) obj2).get(0));
            case 7:
                return O.q.c((O.q) obj, (O.q) obj2);
            case 8:
                O.q qVar = (O.q) obj;
                O.q qVar2 = (O.q) obj2;
                boolean z2 = qVar.f1747n;
                int i3 = qVar.f1752s;
                Y yA = (z2 && qVar.f1750q) ? O.r.f1760i : O.r.f1760i.a();
                qVar.f1748o.getClass();
                return AbstractC0097z.f2255a.b(Integer.valueOf(qVar.f1753t), Integer.valueOf(qVar2.f1753t), yA).b(Integer.valueOf(i3), Integer.valueOf(qVar2.f1752s), yA).e();
            case 9:
                return ((P.t) obj).f1857a - ((P.t) obj2).f1857a;
            case 10:
                return Float.compare(((P.t) obj).f1859c, ((P.t) obj2).f1859c);
            case 11:
                return Integer.compare(((p045r0.d) obj2).f4596b, ((p045r0.d) obj).f4596b);
            case 12:
                p059z.b bVar = (p059z.b) obj;
                p059z.b bVar2 = (p059z.b) obj2;
                int iCompare = Integer.compare(bVar.f5844c, bVar2.f5844c);
                return iCompare != 0 ? iCompare : bVar.f5843b.compareTo(bVar2.f5843b);
            case 13:
                return Integer.compare(((p058y0.d) obj).f5806a.f5809b, ((p058y0.d) obj2).f5806a.f5809b);
            default:
                return Long.compare(((p058y0.c) obj).f5803b, ((p058y0.c) obj2).f5803b);
        }
    }
}
