package L;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G implements p044r.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ A.f f1191j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0064u f1192k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ I.g f1193l;
    public final /* synthetic */ IOException m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f1194n;

    public /* synthetic */ G(A.f fVar, C0064u c0064u, I.g gVar, IOException iOException, boolean z2) {
        this.f1191j = fVar;
        this.f1192k = c0064u;
        this.f1193l = gVar;
        this.m = iOException;
        this.f1194n = z2;
    }

    @Override // p044r.c
    public final void accept(Object obj) {
        I i2 = (I) obj;
        A.f fVar = this.f1191j;
        i2.g(fVar.f4a, fVar.f5b, this.f1192k, this.f1193l, this.m, this.f1194n);
    }
}
