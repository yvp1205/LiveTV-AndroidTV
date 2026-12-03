package C;

import S0.G;
import S0.I;
import S0.Z;
import java.util.List;
import p037o.C0133k;

/* JADX INFO: loaded from: classes.dex */
public final class g extends h {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f282u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final I f283v;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g(String str, long j2, long j3, String str2, String str3) {
        this(str, null, "", 0L, -1, -9223372036854775807L, null, str2, str3, j2, j3, false, Z.f2178n);
        G g2 = I.f2152k;
    }

    public g(String str, g gVar, String str2, long j2, int i2, long j3, C0133k c0133k, String str3, String str4, long j4, long j5, boolean z2, List list) {
        super(str, gVar, j2, i2, j3, c0133k, str3, str4, j4, j5, z2);
        this.f282u = str2;
        this.f283v = I.j(list);
    }
}
