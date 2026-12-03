package p043q1;

import java.util.ArrayList;
import p031l1.g;

/* JADX INFO: loaded from: classes.dex */
public final class n implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f4473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f4474b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4475c = false;

    @Override // p031l1.g
    public final void a(String str) {
        m mVar = new m();
        mVar.f4472a = str;
        if (!this.f4475c) {
            this.f4474b.add(mVar);
        }
        d();
    }

    @Override // p031l1.g
    public final void b() {
        l lVar = new l();
        if (!this.f4475c) {
            this.f4474b.add(lVar);
        }
        d();
        this.f4475c = true;
    }

    @Override // p031l1.g
    public final void c(Object obj) {
        if (!this.f4475c) {
            this.f4474b.add(obj);
        }
        d();
    }

    public final void d() {
        if (this.f4473a == null) {
            return;
        }
        ArrayList arrayList = this.f4474b;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof l) {
                this.f4473a.b();
            } else if (obj instanceof m) {
                m mVar = (m) obj;
                g gVar = this.f4473a;
                mVar.getClass();
                gVar.a(mVar.f4472a);
            } else {
                this.f4473a.c(obj);
            }
        }
        arrayList.clear();
    }
}
