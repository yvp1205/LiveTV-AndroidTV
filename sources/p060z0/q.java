package p060z0;

import T.I;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f6110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f6111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f6114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6115f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6116g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f6117h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f6118i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f6119j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f6120k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f6121l;
    public boolean m;

    public q(I i2) {
        this.f6110a = i2;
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
    public final void a(int i2) {
        long j2 = this.f6121l;
        if (j2 == -9223372036854775807L) {
            return;
        }
        boolean z2 = this.m;
        this.f6110a.d(j2, z2 ? 1 : 0, (int) (this.f6111b - this.f6120k), i2, null);
    }
}
