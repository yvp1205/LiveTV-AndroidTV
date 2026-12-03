package p031l1;

import C.p;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class h implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f3655a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f3656b;

    public h(p pVar) {
        this.f3656b = pVar;
    }

    @Override // p031l1.g
    public final void a(String str) {
        if (this.f3655a.get()) {
            return;
        }
        p pVar = this.f3656b;
        if (((AtomicReference) pVar.f339k).get() != this) {
            return;
        }
        i iVar = (i) pVar.f340l;
        iVar.f3657a.j(iVar.f3658b, iVar.f3659c.c("VideoError", str, null));
    }

    @Override // p031l1.g
    public final void b() {
        if (this.f3655a.getAndSet(true)) {
            return;
        }
        p pVar = this.f3656b;
        if (((AtomicReference) pVar.f339k).get() != this) {
            return;
        }
        i iVar = (i) pVar.f340l;
        iVar.f3657a.j(iVar.f3658b, null);
    }

    @Override // p031l1.g
    public final void c(Object obj) {
        if (this.f3655a.get()) {
            return;
        }
        p pVar = this.f3656b;
        if (((AtomicReference) pVar.f339k).get() != this) {
            return;
        }
        i iVar = (i) pVar.f340l;
        iVar.f3657a.j(iVar.f3658b, iVar.f3659c.a(obj));
    }
}
