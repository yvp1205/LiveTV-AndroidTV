package L;

import H.C0015k;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.style.LocaleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.util.Pair;
import io.flutter.embedding.engine.FlutterJNI;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public final class T implements p042q0.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f1237j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f1238k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f1239l;
    public Object m;

    public T(int i2) {
        switch (i2) {
            case 5:
                this.f1237j = new p044r.o();
                this.f1238k = new p044r.o();
                this.f1239l = new p049t0.a();
                break;
            case 6:
                Random random = new Random();
                this.f1239l = new HashMap();
                this.m = random;
                this.f1237j = new HashMap();
                this.f1238k = new HashMap();
                break;
            default:
                B.k kVar = new B.k(17);
                B.k kVar2 = new B.k(16);
                this.f1237j = new HashSet();
                this.f1238k = kVar;
                this.f1239l = kVar2;
                break;
        }
    }

    public static void g(long j2, HashMap map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            if (((Long) entry.getValue()).longValue() <= j2) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            map.remove(arrayList.get(i2));
        }
    }

    public ArrayList a(List list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashMap map = (HashMap) this.f1237j;
        g(jElapsedRealtime, map);
        HashMap map2 = (HashMap) this.f1238k;
        g(jElapsedRealtime, map2);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            p059z.b bVar = (p059z.b) list.get(i2);
            if (!map.containsKey(bVar.f5843b) && !map2.containsKey(Integer.valueOf(bVar.f5844c))) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    public SpannableString b() {
        if (((String) this.f1237j) == null) {
            return null;
        }
        SpannableString spannableString = new SpannableString((String) this.f1237j);
        List<io.flutter.view.q> list = (List) this.f1238k;
        if (list != null) {
            for (io.flutter.view.q qVar : list) {
                int iA = C0.c.a(qVar.f3370c);
                if (iA == 0) {
                    spannableString.setSpan(new TtsSpan.Builder("android.type.verbatim").build(), qVar.f3368a, qVar.f3369b, 0);
                } else if (iA == 1) {
                    spannableString.setSpan(new LocaleSpan(Locale.forLanguageTag(((io.flutter.view.o) qVar).f3367d)), qVar.f3368a, qVar.f3369b, 0);
                }
            }
        }
        String str = (String) this.m;
        if (str != null && !str.isEmpty()) {
            spannableString.setSpan(new URLSpan((String) this.m), 0, ((String) this.f1237j).length(), 0);
        }
        String str2 = (String) this.f1239l;
        if (str2 != null && !str2.isEmpty()) {
            spannableString.setSpan(new LocaleSpan(Locale.forLanguageTag((String) this.f1239l)), 0, ((String) this.f1237j).length(), 0);
        }
        return spannableString;
    }

    public File c(Context context) {
        ((B.k) this.f1238k).getClass();
        return new File(context.getDir("lib", 0), System.mapLibraryName("flutter"));
    }

    public void e(String str, Object... objArr) {
        String str2 = String.format(Locale.US, str, objArr);
        if (((A0.a) this.m) != null) {
            FlutterJNI.lambda$loadLibrary$0(str2);
        }
    }

    @Override // p042q0.l
    public void f(byte[] bArr, int i2, int i3, p042q0.k kVar, p044r.c cVar) {
        p041q.b bVar;
        int i4;
        int i5;
        int iU;
        int i6;
        int i7;
        int iX;
        p049t0.a aVar = (p049t0.a) this.f1239l;
        p044r.o oVar = (p044r.o) this.f1237j;
        oVar.E(bArr, i2 + i3);
        oVar.G(i2);
        p044r.o oVar2 = (p044r.o) this.f1238k;
        int i8 = 0;
        int i9 = 2;
        if (oVar.a() > 0 && oVar.e() == 120) {
            if (((Inflater) this.m) == null) {
                this.m = new Inflater();
            }
            Inflater inflater = (Inflater) this.m;
            int i10 = p044r.w.f4543a;
            if (oVar.a() > 0) {
                if (oVar2.f4528a.length < oVar.a()) {
                    oVar2.b(oVar.a() * 2);
                }
                if (inflater == null) {
                    inflater = new Inflater();
                }
                inflater.setInput(oVar.f4528a, oVar.f4529b, oVar.a());
                int iInflate = 0;
                while (true) {
                    try {
                        byte[] bArr2 = oVar2.f4528a;
                        iInflate += inflater.inflate(bArr2, iInflate, bArr2.length - iInflate);
                        if (!inflater.finished()) {
                            if (!inflater.needsDictionary() && !inflater.needsInput()) {
                                byte[] bArr3 = oVar2.f4528a;
                                if (iInflate == bArr3.length) {
                                    oVar2.b(bArr3.length * 2);
                                }
                            }
                            inflater.reset();
                            break;
                        }
                        oVar2.F(iInflate);
                        inflater.reset();
                        oVar.E(oVar2.f4528a, oVar2.f4530c);
                        break;
                    } catch (DataFormatException unused) {
                    } catch (Throwable th) {
                        inflater.reset();
                        throw th;
                    }
                }
            }
        }
        aVar.f4857d = 0;
        int[] iArr = aVar.f4855b;
        p044r.o oVar3 = aVar.f4854a;
        aVar.f4858e = 0;
        aVar.f4859f = 0;
        aVar.f4860g = 0;
        aVar.f4861h = 0;
        aVar.f4862i = 0;
        oVar3.D(0);
        aVar.f4856c = false;
        ArrayList arrayList = new ArrayList();
        while (oVar.a() >= 3) {
            int i11 = oVar.f4530c;
            int iU2 = oVar.u();
            int iA = oVar.A();
            int i12 = oVar.f4529b + iA;
            if (i12 > i11) {
                oVar.G(i11);
                i4 = i8;
                bVar = null;
            } else {
                char c2 = 128;
                if (iU2 != 128) {
                    switch (iU2) {
                        case 20:
                            if (iA % 5 == i9) {
                                oVar.H(i9);
                                Arrays.fill(iArr, i8);
                                int i13 = iA / 5;
                                int i14 = i8;
                                while (i14 < i13) {
                                    int iU3 = oVar.u();
                                    double dU = oVar.u();
                                    double dU2 = oVar.u() - 128;
                                    int i15 = (int) ((1.402d * dU2) + dU);
                                    double dU3 = oVar.u() - 128;
                                    iArr[iU3] = (p044r.w.i(i15, 0, 255) << 16) | (oVar.u() << 24) | (p044r.w.i((int) ((dU - (0.34414d * dU3)) - (dU2 * 0.71414d)), 0, 255) << 8) | p044r.w.i((int) ((dU3 * 1.772d) + dU), 0, 255);
                                    i14++;
                                    c2 = c2;
                                }
                                aVar.f4856c = true;
                            }
                            break;
                        case 21:
                            if (iA >= 4) {
                                oVar.H(3);
                                int i16 = iA - 4;
                                if (((128 & oVar.u()) != 0 ? 1 : i8) == 0) {
                                    i6 = oVar3.f4529b;
                                    i7 = oVar3.f4530c;
                                    if (i6 < i7 && i16 > 0) {
                                        int iMin = Math.min(i16, i7 - i6);
                                        oVar.f(oVar3.f4528a, i6, iMin);
                                        oVar3.G(i6 + iMin);
                                    }
                                } else if (i16 >= 7 && (iX = oVar.x()) >= 4) {
                                    aVar.f4861h = oVar.A();
                                    aVar.f4862i = oVar.A();
                                    oVar3.D(iX - 4);
                                    i16 = iA - 11;
                                    i6 = oVar3.f4529b;
                                    i7 = oVar3.f4530c;
                                    if (i6 < i7) {
                                        int iMin2 = Math.min(i16, i7 - i6);
                                        oVar.f(oVar3.f4528a, i6, iMin2);
                                        oVar3.G(i6 + iMin2);
                                    }
                                }
                            }
                            break;
                        case 22:
                            if (iA >= 19) {
                                aVar.f4857d = oVar.A();
                                aVar.f4858e = oVar.A();
                                oVar.H(11);
                                aVar.f4859f = oVar.A();
                                aVar.f4860g = oVar.A();
                            }
                            break;
                    }
                    bVar = null;
                    i4 = 0;
                } else {
                    if (aVar.f4857d == 0 || aVar.f4858e == 0 || aVar.f4861h == 0 || aVar.f4862i == 0 || (i5 = oVar3.f4530c) == 0 || oVar3.f4529b != i5 || !aVar.f4856c) {
                        bVar = null;
                    } else {
                        oVar3.G(0);
                        int i17 = aVar.f4861h * aVar.f4862i;
                        int[] iArr2 = new int[i17];
                        int i18 = 0;
                        while (i18 < i17) {
                            int iU4 = oVar3.u();
                            if (iU4 != 0) {
                                iU = i18 + 1;
                                iArr2[i18] = iArr[iU4];
                            } else {
                                int iU5 = oVar3.u();
                                if (iU5 != 0) {
                                    iU = ((iU5 & 64) == 0 ? iU5 & 63 : ((iU5 & 63) << 8) | oVar3.u()) + i18;
                                    Arrays.fill(iArr2, i18, iU, (iU5 & 128) == 0 ? iArr[0] : iArr[oVar3.u()]);
                                }
                            }
                            i18 = iU;
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr2, aVar.f4861h, aVar.f4862i, Bitmap.Config.ARGB_8888);
                        float f2 = aVar.f4859f;
                        float f3 = aVar.f4857d;
                        float f4 = f2 / f3;
                        float f5 = aVar.f4860g;
                        float f6 = aVar.f4858e;
                        bVar = new p041q.b(null, null, null, bitmapCreateBitmap, f5 / f6, 0, 0, f4, 0, Integer.MIN_VALUE, -3.4028235E38f, aVar.f4861h / f3, aVar.f4862i / f6, false, -16777216, Integer.MIN_VALUE, 0.0f);
                    }
                    i4 = 0;
                    aVar.f4857d = 0;
                    aVar.f4858e = 0;
                    aVar.f4859f = 0;
                    aVar.f4860g = 0;
                    aVar.f4861h = 0;
                    aVar.f4862i = 0;
                    oVar3.D(0);
                    aVar.f4856c = false;
                }
                oVar.G(i12);
            }
            if (bVar != null) {
                arrayList.add(bVar);
            }
            i8 = i4;
            i9 = 2;
        }
        cVar.accept(new p042q0.a(arrayList, -9223372036854775807L, -9223372036854775807L));
    }

    @Override // p042q0.l
    public int h() {
        return 2;
    }

    public p059z.b i(List list) {
        p059z.b bVar;
        HashMap map = (HashMap) this.f1239l;
        ArrayList arrayListA = a(list);
        if (arrayListA.size() < 2) {
            return (p059z.b) S0.r.i(arrayListA, null);
        }
        Collections.sort(arrayListA, new C0015k(12));
        ArrayList arrayList = new ArrayList();
        int i2 = ((p059z.b) arrayListA.get(0)).f5844c;
        for (int i3 = 0; i3 < arrayListA.size(); i3++) {
            p059z.b bVar2 = (p059z.b) arrayListA.get(i3);
            if (i2 != bVar2.f5844c) {
                if (arrayList.size() != 1) {
                    break;
                }
                return (p059z.b) arrayListA.get(0);
            }
            arrayList.add(new Pair(bVar2.f5843b, Integer.valueOf(bVar2.f5845d)));
        }
        p059z.b bVar3 = (p059z.b) map.get(arrayList);
        if (bVar3 != null) {
            return bVar3;
        }
        List listSubList = arrayListA.subList(0, arrayList.size());
        int i4 = 0;
        for (int i5 = 0; i5 < listSubList.size(); i5++) {
            i4 += ((p059z.b) listSubList.get(i5)).f5845d;
        }
        int iNextInt = ((Random) this.m).nextInt(i4);
        int i6 = 0;
        for (int i7 = 0; i7 < listSubList.size(); i7++) {
            bVar = (p059z.b) listSubList.get(i7);
            i6 += bVar.f5845d;
            if (iNextInt < i6) {
                map.put(arrayList, bVar);
                return bVar;
            }
        }
        bVar = (p059z.b) S0.r.j(listSubList);
        map.put(arrayList, bVar);
        return bVar;
    }

    public T(S0.Z z2, p046s.i iVar, p046s.i iVar2, p046s.i iVar3) {
        Object objJ;
        if (z2 != null) {
            objJ = S0.I.j(z2);
        } else {
            S0.G g2 = S0.I.f2152k;
            objJ = S0.Z.f2178n;
        }
        this.f1237j = objJ;
        this.f1238k = iVar;
        this.f1239l = iVar2;
        this.m = iVar3;
    }
}
