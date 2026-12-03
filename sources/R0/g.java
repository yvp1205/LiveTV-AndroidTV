package R0;

import H.p;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Iterator {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f2124k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final CharSequence f2125l;
    public final a m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2127o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ A.c f2128p;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2123j = 2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2126n = 0;

    public g(A.c cVar, p pVar, CharSequence charSequence) {
        this.f2128p = cVar;
        this.m = (a) pVar.f803k;
        this.f2127o = pVar.f802j;
        this.f2125l = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String string;
        a aVar;
        int i2 = this.f2123j;
        if (i2 == 4) {
            throw new IllegalStateException();
        }
        int iA = C0.c.a(i2);
        if (iA == 0) {
            return true;
        }
        if (iA == 2) {
            return false;
        }
        this.f2123j = 4;
        int i3 = this.f2126n;
        while (true) {
            int length = this.f2126n;
            if (length == -1) {
                this.f2123j = 3;
                string = null;
                break;
            }
            b bVar = (b) this.f2128p.f1k;
            CharSequence charSequence = this.f2125l;
            int length2 = charSequence.length();
            p000a.a.g(length, length2);
            while (true) {
                if (length >= length2) {
                    length = -1;
                    break;
                }
                if (bVar.a(charSequence.charAt(length))) {
                    break;
                }
                length++;
            }
            if (length == -1) {
                length = charSequence.length();
                this.f2126n = -1;
            } else {
                this.f2126n = length + 1;
            }
            int i4 = this.f2126n;
            if (i4 != i3) {
                while (true) {
                    aVar = this.m;
                    if (i3 >= length || !aVar.a(charSequence.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                while (length > i3 && aVar.a(charSequence.charAt(length - 1))) {
                    length--;
                }
                int i5 = this.f2127o;
                if (i5 == 1) {
                    length = charSequence.length();
                    this.f2126n = -1;
                    while (length > i3 && aVar.a(charSequence.charAt(length - 1))) {
                        length--;
                    }
                } else {
                    this.f2127o = i5 - 1;
                }
                string = charSequence.subSequence(i3, length).toString();
                break;
            }
            int i6 = i4 + 1;
            this.f2126n = i6;
            if (i6 > charSequence.length()) {
                this.f2126n = -1;
            }
        }
        this.f2124k = string;
        if (this.f2123j == 3) {
            return false;
        }
        this.f2123j = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f2123j = 2;
        String str = this.f2124k;
        this.f2124k = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
