package p040p;

import S0.I;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f4286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f4287b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ByteBuffer[] f4288c = new ByteBuffer[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4289d;

    public a(I i2) {
        this.f4286a = i2;
        b bVar = b.f4290e;
        this.f4289d = false;
    }

    public final void a() {
        ArrayList arrayList = this.f4287b;
        arrayList.clear();
        this.f4289d = false;
        int i2 = 0;
        while (true) {
            I i3 = this.f4286a;
            if (i2 >= i3.size()) {
                break;
            }
            d dVar = (d) i3.get(i2);
            dVar.flush();
            if (dVar.a()) {
                arrayList.add(dVar);
            }
            i2++;
        }
        this.f4288c = new ByteBuffer[arrayList.size()];
        for (int i4 = 0; i4 <= b(); i4++) {
            this.f4288c[i4] = ((d) arrayList.get(i4)).c();
        }
    }

    public final int b() {
        return this.f4288c.length - 1;
    }

    public final boolean c() {
        return this.f4289d && ((d) this.f4287b.get(b())).e() && !this.f4288c[b()].hasRemaining();
    }

    public final boolean d() {
        return !this.f4287b.isEmpty();
    }

    public final void e(ByteBuffer byteBuffer) {
        boolean z2;
        for (boolean z3 = true; z3; z3 = z2) {
            z2 = false;
            for (int i2 = 0; i2 <= b(); i2++) {
                if (!this.f4288c[i2].hasRemaining()) {
                    ArrayList arrayList = this.f4287b;
                    d dVar = (d) arrayList.get(i2);
                    if (!dVar.e()) {
                        ByteBuffer byteBuffer2 = i2 > 0 ? this.f4288c[i2 - 1] : byteBuffer.hasRemaining() ? byteBuffer : d.f4295a;
                        long jRemaining = byteBuffer2.remaining();
                        dVar.f(byteBuffer2);
                        this.f4288c[i2] = dVar.c();
                        z2 |= jRemaining - ((long) byteBuffer2.remaining()) > 0 || this.f4288c[i2].hasRemaining();
                    } else if (!this.f4288c[i2].hasRemaining() && i2 < b()) {
                        ((d) arrayList.get(i2 + 1)).d();
                    }
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        I i2 = this.f4286a;
        if (i2.size() != aVar.f4286a.size()) {
            return false;
        }
        for (int i3 = 0; i3 < i2.size(); i3++) {
            if (i2.get(i3) != aVar.f4286a.get(i3)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.f4286a.hashCode();
    }
}
