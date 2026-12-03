package R0;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements e {
    public abstract boolean a(char c2);

    @Override // R0.e
    public final boolean apply(Object obj) {
        return a(((Character) obj).charValue());
    }
}
