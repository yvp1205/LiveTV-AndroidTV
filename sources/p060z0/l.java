package p060z0;

import T.I;
import p044r.k;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f6043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6048f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f6049g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f6050h;

    public l(I i2) {
        this.f6043a = i2;
    }

    public final void a(byte[] bArr, int i2, int i3) {
        if (this.f6045c) {
            int i4 = this.f6048f;
            int i5 = (i2 + 1) - i4;
            if (i5 >= i3) {
                this.f6048f = (i3 - i2) + i4;
            } else {
                this.f6046d = ((bArr[i5] & 192) >> 6) == 0;
                this.f6045c = false;
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void b(int i2, long j2, boolean z2) {
        k.g(this.f6050h != -9223372036854775807L);
        if (this.f6047e == 182 && z2 && this.f6044b) {
            this.f6043a.d(this.f6050h, this.f6046d ? 1 : 0, (int) (j2 - this.f6049g), i2, null);
        }
        if (this.f6047e != 179) {
            this.f6049g = j2;
        }
    }
}
