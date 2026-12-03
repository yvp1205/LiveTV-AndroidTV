package E1;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class i implements f, Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f624j;

    public i(int i2) {
        this.f624j = i2;
    }

    @Override // E1.f
    public final int e() {
        return this.f624j;
    }

    public final String toString() {
        l.f627a.getClass();
        String string = getClass().getGenericInterfaces()[0].toString();
        if (string.startsWith("kotlin.jvm.functions.")) {
            string = string.substring(21);
        }
        h.d(string, "renderLambdaToString(...)");
        return string;
    }
}
