package Q1;

/* JADX INFO: loaded from: classes.dex */
public final class d extends g {
    public static final d m;

    static {
        int i2 = k.f1953c;
        int i3 = k.f1954d;
        long j2 = k.f1955e;
        String str = k.f1951a;
        d dVar = new d();
        dVar.f1946l = new b(i2, i3, j2, str);
        m = dVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // K1.AbstractC0035p
    public final String toString() {
        return "Dispatchers.Default";
    }
}
