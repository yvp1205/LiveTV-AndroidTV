package K1;

/* JADX INFO: loaded from: classes.dex */
public final class A implements H {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f1111j;

    public A(boolean z2) {
        this.f1111j = z2;
    }

    @Override // K1.H
    public final boolean a() {
        return this.f1111j;
    }

    @Override // K1.H
    public final U h() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.f1111j ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
