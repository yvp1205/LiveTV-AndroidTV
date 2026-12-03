package p035n0;

import p055x.f;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3787c;

    public f a() {
        if (this.f3785a || !(this.f3786b || this.f3787c)) {
            return new f(this);
        }
        throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
    }
}
