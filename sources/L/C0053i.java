package L;

import java.io.IOException;
import java.util.Objects;
import p037o.C0136n;

/* JADX INFO: renamed from: L.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0053i implements I, A.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public A.f f1389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public A.f f1390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC0055k f1391d;

    public C0053i(AbstractC0055k abstractC0055k, Object obj) {
        this.f1391d = abstractC0055k;
        this.f1389b = abstractC0055k.a(null);
        this.f1390c = new A.f(abstractC0055k.m.f6c, 0, null);
        this.f1388a = obj;
    }

    @Override // L.I
    public final void A(int i2, C c2, I.g gVar) {
        if (a(i2, c2)) {
            A.f fVar = this.f1389b;
            I.g gVarB = b(gVar, c2);
            C c3 = fVar.f5b;
            c3.getClass();
            fVar.a(new E(fVar, c3, gVarB, 3));
        }
    }

    @Override // L.I
    public final void B(int i2, C c2, I.g gVar) {
        if (a(i2, c2)) {
            A.f fVar = this.f1389b;
            I.g gVarB = b(gVar, c2);
            fVar.getClass();
            fVar.a(new F(0, fVar, gVarB));
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    public final boolean a(int i2, C c2) {
        C cW;
        Object obj = this.f1388a;
        AbstractC0055k abstractC0055k = this.f1391d;
        if (c2 != null) {
            cW = abstractC0055k.w(obj, c2);
            if (cW == null) {
                return false;
            }
        } else {
            cW = null;
        }
        int iY = abstractC0055k.y(i2, obj);
        A.f fVar = this.f1389b;
        if (fVar.f4a == iY) {
            C c3 = fVar.f5b;
            int i3 = p044r.w.f4543a;
            if (!Objects.equals(c3, cW)) {
                this.f1389b = new A.f(abstractC0055k.f1312l.f6c, iY, cW);
            }
        } else {
            this.f1389b = new A.f(abstractC0055k.f1312l.f6c, iY, cW);
        }
        A.f fVar2 = this.f1390c;
        if (fVar2.f4a == iY) {
            C c4 = fVar2.f5b;
            int i4 = p044r.w.f4543a;
            if (Objects.equals(c4, cW)) {
                return true;
            }
        }
        this.f1390c = new A.f(abstractC0055k.m.f6c, iY, cW);
        return true;
    }

    public final I.g b(I.g gVar, C c2) {
        long j2 = gVar.f949d;
        AbstractC0055k abstractC0055k = this.f1391d;
        Object obj = this.f1388a;
        long jX = abstractC0055k.x(j2, obj);
        long j3 = gVar.f950e;
        long jX2 = abstractC0055k.x(j3, obj);
        return (jX == j2 && jX2 == j3) ? gVar : new I.g(gVar.f946a, gVar.f947b, (C0136n) gVar.f951f, gVar.f948c, gVar.f952g, jX, jX2);
    }

    @Override // L.I
    public final void g(int i2, C c2, C0064u c0064u, I.g gVar, IOException iOException, boolean z2) {
        if (a(i2, c2)) {
            A.f fVar = this.f1389b;
            I.g gVarB = b(gVar, c2);
            fVar.getClass();
            fVar.a(new G(fVar, c0064u, gVarB, iOException, z2));
        }
    }

    @Override // L.I
    public final void r(int i2, C c2, C0064u c0064u, I.g gVar) {
        if (a(i2, c2)) {
            A.f fVar = this.f1389b;
            I.g gVarB = b(gVar, c2);
            fVar.getClass();
            fVar.a(new E(fVar, c0064u, gVarB, 0));
        }
    }

    @Override // L.I
    public final void s(int i2, C c2, C0064u c0064u, I.g gVar) {
        if (a(i2, c2)) {
            A.f fVar = this.f1389b;
            I.g gVarB = b(gVar, c2);
            fVar.getClass();
            fVar.a(new E(fVar, c0064u, gVarB, 1));
        }
    }

    @Override // L.I
    public final void u(int i2, C c2, C0064u c0064u, I.g gVar) {
        if (a(i2, c2)) {
            A.f fVar = this.f1389b;
            I.g gVarB = b(gVar, c2);
            fVar.getClass();
            fVar.a(new E(fVar, c0064u, gVarB, 2));
        }
    }
}
