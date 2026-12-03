package K;

import p037o.D;

/* JADX INFO: loaded from: classes.dex */
public final class e extends D {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String str, int i2) {
        super("Missing required field: ".concat(str), null, true, 4);
        switch (i2) {
            case 2:
                super(str, null, false, 1);
                break;
            default:
                break;
        }
    }
}
