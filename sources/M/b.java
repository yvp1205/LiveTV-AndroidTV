package M;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements o {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f1462j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f1463k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f1464l;

    public b(long j2, long j3) {
        this.f1462j = j2;
        this.f1463k = j3;
        this.f1464l = j2 - 1;
    }

    public final void a() {
        long j2 = this.f1464l;
        if (j2 < this.f1462j || j2 > this.f1463k) {
            throw new NoSuchElementException();
        }
    }

    @Override // M.o
    public final boolean next() {
        long j2 = this.f1464l + 1;
        this.f1464l = j2;
        return !(j2 > this.f1463k);
    }
}
