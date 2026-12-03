package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e f2690j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final e f2691k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final e f2692l;
    public static final e m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final e f2693n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ e[] f2694o;

    static {
        e eVar = new e("DESTROYED", 0);
        f2690j = eVar;
        e eVar2 = new e("INITIALIZED", 1);
        f2691k = eVar2;
        e eVar3 = new e("CREATED", 2);
        f2692l = eVar3;
        e eVar4 = new e("STARTED", 3);
        m = eVar4;
        e eVar5 = new e("RESUMED", 4);
        f2693n = eVar5;
        f2694o = new e[]{eVar, eVar2, eVar3, eVar4, eVar5};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f2694o.clone();
    }
}
