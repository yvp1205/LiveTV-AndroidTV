package Q1;

import android.view.KeyCharacterMap;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1949a;

    public Character a(int i2) {
        char c2 = (char) i2;
        if ((Integer.MIN_VALUE & i2) != 0) {
            int i3 = i2 & Integer.MAX_VALUE;
            int i4 = this.f1949a;
            if (i4 != 0) {
                this.f1949a = KeyCharacterMap.getDeadChar(i4, i3);
            } else {
                this.f1949a = i3;
            }
        } else {
            int i5 = this.f1949a;
            if (i5 != 0) {
                int deadChar = KeyCharacterMap.getDeadChar(i5, i2);
                if (deadChar > 0) {
                    c2 = (char) deadChar;
                }
                this.f1949a = 0;
            }
        }
        return Character.valueOf(c2);
    }

    public i() {
        this.f1949a = 0;
    }
}
