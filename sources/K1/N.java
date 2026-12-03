package K1;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class N extends T {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f1123l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N() {
        super(true);
        boolean z2 = true;
        z(null);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = T.f1136k;
        InterfaceC0027h interfaceC0027h = (InterfaceC0027h) atomicReferenceFieldUpdater.get(this);
        C0028i c0028i = interfaceC0027h instanceof C0028i ? (C0028i) interfaceC0027h : null;
        if (c0028i == null) {
            z2 = false;
            break;
        }
        T tN = c0028i.n();
        while (!tN.u()) {
            InterfaceC0027h interfaceC0027h2 = (InterfaceC0027h) atomicReferenceFieldUpdater.get(tN);
            C0028i c0028i2 = interfaceC0027h2 instanceof C0028i ? (C0028i) interfaceC0027h2 : null;
            if (c0028i2 == null) {
                z2 = false;
                break;
            }
            tN = c0028i2.n();
        }
        this.f1123l = z2;
    }

    @Override // K1.T
    public final boolean u() {
        return this.f1123l;
    }
}
