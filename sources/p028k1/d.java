package p028k1;

import B.z;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d f3429j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ d[] f3430k;

    static {
        d dVar = new d("PLAIN_TEXT", 0);
        f3429j = dVar;
        f3430k = new d[]{dVar};
    }

    public static d a(String str) throws NoSuchFieldException {
        for (d dVar : values()) {
            dVar.getClass();
            if ("text/plain".equals(str)) {
                return dVar;
            }
        }
        throw new NoSuchFieldException(z.i("No such ClipboardContentFormat: ", str));
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f3430k.clone();
    }
}
