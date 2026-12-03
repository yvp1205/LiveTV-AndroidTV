package K;

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.LinkedList;
import org.xmlpull.v1.XmlPullParser;
import p037o.C0136n;
import p037o.D;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class i extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f1063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedList f1064f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1065g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f1066h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f1067i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f1068j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f1069k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1070l;
    public int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1071n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1072o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f1073p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList f1074q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f1075r;

    public i(d dVar, String str) {
        super(dVar, str, "StreamIndex");
        this.f1063e = str;
        this.f1064f = new LinkedList();
    }

    @Override // K.d
    public final void a(Object obj) {
        if (obj instanceof C0136n) {
            this.f1064f.add((C0136n) obj);
        }
    }

    @Override // K.d
    public final Object b() {
        int i2;
        int i3;
        long j2;
        long j3;
        int i4;
        long[] jArr;
        long j4;
        String str;
        long j5;
        int i5;
        int i6;
        ArrayList arrayList;
        LinkedList linkedList = this.f1064f;
        C0136n[] c0136nArr = new C0136n[linkedList.size()];
        linkedList.toArray(c0136nArr);
        String str2 = this.f1069k;
        int i7 = this.f1065g;
        String str3 = this.f1066h;
        long j6 = this.f1067i;
        String str4 = this.f1068j;
        int i8 = this.f1070l;
        int i9 = this.m;
        int i10 = this.f1071n;
        int i11 = this.f1072o;
        String str5 = this.f1073p;
        ArrayList arrayList2 = this.f1074q;
        long j7 = this.f1075r;
        int i12 = w.f4543a;
        RoundingMode roundingMode = RoundingMode.DOWN;
        int size = arrayList2.size();
        long[] jArr2 = new long[size];
        if (j6 < 1000000 || j6 % 1000000 != 0) {
            i2 = i7;
            long j8 = j6;
            String str6 = str2;
            if (j6 >= 1000000 || 1000000 % j8 != 0) {
                int i13 = 0;
                while (i13 < size) {
                    long jLongValue = ((Long) arrayList2.get(i13)).longValue();
                    if (jLongValue == 0) {
                        j3 = j8;
                        i4 = i13;
                        str = str6;
                        jArr = jArr2;
                        j4 = 1000000;
                    } else {
                        if (j8 < jLongValue || j8 % jLongValue != 0) {
                            i3 = i13;
                            j2 = 1000000;
                            if (j8 >= jLongValue || jLongValue % j8 != 0) {
                                j3 = j8;
                                i4 = i3;
                                String str7 = str6;
                                jArr = jArr2;
                                j4 = 1000000;
                                str = str7;
                                jArr[i4] = w.S(jLongValue, 1000000L, j3, roundingMode);
                            } else {
                                jArr2[i3] = p000a.a.P(1000000L, p000a.a.s(jLongValue, j8, RoundingMode.UNNECESSARY));
                            }
                        } else {
                            i3 = i13;
                            j2 = 1000000;
                            jArr2[i3] = p000a.a.s(1000000L, p000a.a.s(j8, jLongValue, RoundingMode.UNNECESSARY), roundingMode);
                        }
                        j3 = j8;
                        i4 = i3;
                        String str8 = str6;
                        jArr = jArr2;
                        j4 = j2;
                        str = str8;
                    }
                    i10 = i10;
                    i11 = i11;
                    arrayList2 = arrayList2;
                    jArr2 = jArr;
                    str6 = str;
                    i13 = i4 + 1;
                    size = size;
                    j8 = j3;
                }
            } else {
                long jS = p000a.a.s(1000000L, j8, RoundingMode.UNNECESSARY);
                int i14 = 0;
                while (i14 < size) {
                    int i15 = i14;
                    jArr2[i15] = p000a.a.P(((Long) arrayList2.get(i14)).longValue(), jS);
                    i14 = i15 + 1;
                }
            }
            j5 = j8;
            i5 = i10;
            i6 = i11;
            arrayList = arrayList2;
            str2 = str6;
        } else {
            long jS2 = p000a.a.s(j6, 1000000L, RoundingMode.UNNECESSARY);
            int i16 = 0;
            while (i16 < size) {
                jArr2[i16] = p000a.a.s(((Long) arrayList2.get(i16)).longValue(), jS2, roundingMode);
                i16++;
                str2 = str2;
                i7 = i7;
            }
            i2 = i7;
            j5 = j6;
            i5 = i10;
            i6 = i11;
            arrayList = arrayList2;
        }
        return new b(this.f1063e, str2, i2, str3, j5, str4, i8, i9, i5, i6, str5, c0136nArr, arrayList, jArr2, w.R(j7, 1000000L, j5, RoundingMode.DOWN));
    }

    @Override // K.d
    public final boolean d(String str) {
        return "c".equals(str);
    }

    @Override // K.d
    public final void j(XmlPullParser xmlPullParser) throws D {
        int i2 = 1;
        if (!"c".equals(xmlPullParser.getName())) {
            String attributeValue = xmlPullParser.getAttributeValue(null, "Type");
            if (attributeValue == null) {
                throw new e("Type", 0);
            }
            if (!"audio".equalsIgnoreCase(attributeValue)) {
                if ("video".equalsIgnoreCase(attributeValue)) {
                    i2 = 2;
                } else {
                    if (!"text".equalsIgnoreCase(attributeValue)) {
                        throw D.b("Invalid key value[" + attributeValue + "]", null);
                    }
                    i2 = 3;
                }
            }
            this.f1065g = i2;
            l(Integer.valueOf(i2), "Type");
            if (this.f1065g == 3) {
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "Subtype");
                if (attributeValue2 == null) {
                    throw new e("Subtype", 0);
                }
                this.f1066h = attributeValue2;
            } else {
                this.f1066h = xmlPullParser.getAttributeValue(null, "Subtype");
            }
            l(this.f1066h, "Subtype");
            String attributeValue3 = xmlPullParser.getAttributeValue(null, "Name");
            this.f1068j = attributeValue3;
            l(attributeValue3, "Name");
            String attributeValue4 = xmlPullParser.getAttributeValue(null, "Url");
            if (attributeValue4 == null) {
                throw new e("Url", 0);
            }
            this.f1069k = attributeValue4;
            this.f1070l = d.g(xmlPullParser, "MaxWidth");
            this.m = d.g(xmlPullParser, "MaxHeight");
            this.f1071n = d.g(xmlPullParser, "DisplayWidth");
            this.f1072o = d.g(xmlPullParser, "DisplayHeight");
            String attributeValue5 = xmlPullParser.getAttributeValue(null, "Language");
            this.f1073p = attributeValue5;
            l(attributeValue5, "Language");
            long jG = d.g(xmlPullParser, "TimeScale");
            this.f1067i = jG;
            if (jG == -1) {
                this.f1067i = ((Long) c("TimeScale")).longValue();
            }
            this.f1074q = new ArrayList();
            return;
        }
        int size = this.f1074q.size();
        long jH = d.h(xmlPullParser, "t", -9223372036854775807L);
        if (jH == -9223372036854775807L) {
            if (size == 0) {
                jH = 0;
            } else {
                if (this.f1075r == -1) {
                    throw D.b("Unable to infer start time", null);
                }
                jH = this.f1075r + ((Long) this.f1074q.get(size - 1)).longValue();
            }
        }
        this.f1074q.add(Long.valueOf(jH));
        this.f1075r = d.h(xmlPullParser, "d", -9223372036854775807L);
        long jH2 = d.h(xmlPullParser, "r", 1L);
        if (jH2 > 1 && this.f1075r == -9223372036854775807L) {
            throw D.b("Repeated chunk with unspecified duration", null);
        }
        while (true) {
            long j2 = i2;
            if (j2 >= jH2) {
                return;
            }
            this.f1074q.add(Long.valueOf((this.f1075r * j2) + jH));
            i2++;
        }
    }
}
