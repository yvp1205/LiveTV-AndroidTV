package Q1;

import K1.AbstractC0038t;

/* JADX INFO: loaded from: classes.dex */
public final class j extends h {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Runnable f1950l;

    public j(Runnable runnable, long j2, i iVar) {
        super(j2, iVar);
        this.f1950l = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f1950l.run();
        } finally {
            this.f1948k.getClass();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f1950l;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(AbstractC0038t.a(runnable));
        sb.append(", ");
        sb.append(this.f1947j);
        sb.append(", ");
        sb.append(this.f1948k);
        sb.append(']');
        return sb.toString();
    }
}
