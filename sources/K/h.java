package K;

import java.math.RoundingMode;
import java.util.LinkedList;
import org.xmlpull.v1.XmlPullParser;
import p037o.C0132j;
import p037o.C0133k;
import p037o.C0135m;
import p037o.C0136n;
import p037o.D;
import p044r.k;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class h extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedList f1055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1056f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1057g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f1058h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f1059i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f1060j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1061k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1062l;
    public a m;

    public h(String str) {
        super(null, str, "SmoothStreamingMedia");
        this.f1061k = -1;
        this.m = null;
        this.f1055e = new LinkedList();
    }

    @Override // K.d
    public final void a(Object obj) {
        if (obj instanceof b) {
            this.f1055e.add((b) obj);
        } else if (obj instanceof a) {
            k.g(this.m == null);
            this.m = (a) obj;
        }
    }

    @Override // K.d
    public final Object b() {
        long jR;
        LinkedList linkedList = this.f1055e;
        int size = linkedList.size();
        b[] bVarArr = new b[size];
        linkedList.toArray(bVarArr);
        a aVar = this.m;
        if (aVar != null) {
            C0133k c0133k = new C0133k(new C0132j(aVar.f1021a, null, "video/mp4", aVar.f1022b));
            for (int i2 = 0; i2 < size; i2++) {
                b bVar = bVarArr[i2];
                int i3 = bVar.f1024a;
                if (i3 == 2 || i3 == 1) {
                    C0136n[] c0136nArr = bVar.f1033j;
                    for (int i4 = 0; i4 < c0136nArr.length; i4++) {
                        C0135m c0135mA = c0136nArr[i4].a();
                        c0135mA.f4104q = c0133k;
                        c0136nArr[i4] = new C0136n(c0135mA);
                    }
                }
            }
        }
        int i5 = this.f1056f;
        int i6 = this.f1057g;
        long j2 = this.f1058h;
        long j3 = this.f1059i;
        long j4 = this.f1060j;
        int i7 = this.f1061k;
        boolean z2 = this.f1062l;
        a aVar2 = this.m;
        long jR2 = -9223372036854775807L;
        if (j3 == 0) {
            jR = -9223372036854775807L;
        } else {
            int i8 = w.f4543a;
            jR = w.R(j3, 1000000L, j2, RoundingMode.DOWN);
        }
        if (j4 != 0) {
            int i9 = w.f4543a;
            jR2 = w.R(j4, 1000000L, j2, RoundingMode.DOWN);
        }
        return new c(i5, i6, jR, jR2, i7, z2, aVar2, bVarArr);
    }

    @Override // K.d
    public final void j(XmlPullParser xmlPullParser) throws D {
        this.f1056f = d.i(xmlPullParser, "MajorVersion");
        this.f1057g = d.i(xmlPullParser, "MinorVersion");
        this.f1058h = d.h(xmlPullParser, "TimeScale", 10000000L);
        String attributeValue = xmlPullParser.getAttributeValue(null, "Duration");
        if (attributeValue == null) {
            throw new e("Duration", 0);
        }
        try {
            this.f1059i = Long.parseLong(attributeValue);
            this.f1060j = d.h(xmlPullParser, "DVRWindowLength", 0L);
            this.f1061k = d.g(xmlPullParser, "LookaheadCount");
            String attributeValue2 = xmlPullParser.getAttributeValue(null, "IsLive");
            this.f1062l = attributeValue2 != null ? Boolean.parseBoolean(attributeValue2) : false;
            l(Long.valueOf(this.f1058h), "TimeScale");
        } catch (NumberFormatException e2) {
            throw D.b(null, e2);
        }
    }
}
