package P1;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1914b;

    public /* synthetic */ x(String str, int i2) {
        this.f1913a = i2;
        this.f1914b = str;
    }

    public static x c(p044r.o oVar) {
        String str;
        oVar.H(2);
        int iU = oVar.u();
        int i2 = iU >> 1;
        int iU2 = ((oVar.u() >> 3) & 31) | ((iU & 1) << 5);
        if (i2 == 4 || i2 == 5 || i2 == 7) {
            str = "dvhe";
        } else if (i2 == 8) {
            str = "hev1";
        } else {
            if (i2 != 9) {
                return null;
            }
            str = "avc3";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(".0");
        sb.append(i2);
        sb.append(iU2 >= 10 ? "." : ".0");
        sb.append(iU2);
        return new x(sb.toString(), 2);
    }

    public void a(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                Object next = it.next();
                Objects.requireNonNull(next);
                sb.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                while (it.hasNext()) {
                    sb.append((CharSequence) this.f1914b);
                    Object next2 = it.next();
                    Objects.requireNonNull(next2);
                    sb.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                }
            }
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }

    public String b(List list) {
        Iterator it = list.iterator();
        StringBuilder sb = new StringBuilder();
        a(sb, it);
        return sb.toString();
    }

    public String toString() {
        switch (this.f1913a) {
            case 0:
                return "<" + this.f1914b + '>';
            default:
                return super.toString();
        }
    }

    public x(String str) {
        this.f1913a = 1;
        str.getClass();
        this.f1914b = str;
    }
}
