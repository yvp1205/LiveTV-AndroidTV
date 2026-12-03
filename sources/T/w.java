package T;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f2400c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2401a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2402b = -1;

    public final boolean a(String str) {
        Matcher matcher = f2400c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String strGroup = matcher.group(1);
            int i2 = p044r.w.f4543a;
            int i3 = Integer.parseInt(strGroup, 16);
            int i4 = Integer.parseInt(matcher.group(2), 16);
            if (i3 <= 0 && i4 <= 0) {
                return false;
            }
            this.f2401a = i3;
            this.f2402b = i4;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public final void b(p037o.B b2) {
        int i2 = 0;
        while (true) {
            p037o.A[] aArr = b2.f3943j;
            if (i2 >= aArr.length) {
                return;
            }
            p037o.A a2 = aArr[i2];
            if (a2 instanceof p020h0.e) {
                p020h0.e eVar = (p020h0.e) a2;
                if ("iTunSMPB".equals(eVar.f2972l) && a(eVar.m)) {
                    return;
                }
            } else if (a2 instanceof p020h0.k) {
                p020h0.k kVar = (p020h0.k) a2;
                if ("com.apple.iTunes".equals(kVar.f2983k) && "iTunSMPB".equals(kVar.f2984l) && a(kVar.m)) {
                    return;
                }
            } else {
                continue;
            }
            i2++;
        }
    }
}
