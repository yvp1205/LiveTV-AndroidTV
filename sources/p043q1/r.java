package p043q1;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import io.flutter.embedding.engine.renderer.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import p041q.a;
import p041q.b;
import p042q0.d;
import p044r.w;
import p054w0.c;
import p054w0.f;

/* JADX INFO: loaded from: classes.dex */
public final class r implements d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f4482j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f4483k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f4484l;
    public final Object m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f4485n;

    public r(c cVar, HashMap map, HashMap map2, HashMap map3) {
        this.f4482j = cVar;
        this.m = map2;
        this.f4485n = map3;
        this.f4484l = Collections.unmodifiableMap(map);
        TreeSet treeSet = new TreeSet();
        int i2 = 0;
        cVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i2] = ((Long) it.next()).longValue();
            i2++;
        }
        this.f4483k = jArr;
    }

    @Override // p042q0.d
    public int a(long j2) {
        long[] jArr = (long[]) this.f4483k;
        int iA = w.a(jArr, j2, false);
        if (iA < jArr.length) {
            return iA;
        }
        return -1;
    }

    @Override // p042q0.d
    public long d(int i2) {
        return ((long[]) this.f4483k)[i2];
    }

    @Override // p042q0.d
    public List e(long j2) {
        c cVar = (c) this.f4482j;
        Map map = (Map) this.f4484l;
        HashMap map2 = (HashMap) this.m;
        HashMap map3 = (HashMap) this.f4485n;
        ArrayList arrayList = new ArrayList();
        cVar.g(j2, cVar.f5390h, arrayList);
        TreeMap treeMap = new TreeMap();
        cVar.i(j2, false, cVar.f5390h, treeMap);
        cVar.h(j2, map, map2, cVar.f5390h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Pair pair = (Pair) obj;
            String str = (String) map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                f fVar = (f) map2.get(pair.first);
                fVar.getClass();
                arrayList2.add(new b(null, null, null, bitmapDecodeByteArray, fVar.f5408c, 0, fVar.f5410e, fVar.f5407b, 0, Integer.MIN_VALUE, -3.4028235E38f, fVar.f5411f, fVar.f5412g, false, -16777216, fVar.f5415j, 0.0f));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            f fVar2 = (f) map2.get(entry.getKey());
            fVar2.getClass();
            a aVar = (a) entry.getValue();
            CharSequence charSequence = aVar.f4339a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (p054w0.a aVar2 : (p054w0.a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), p054w0.a.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(aVar2), spannableStringBuilder.getSpanEnd(aVar2), (CharSequence) "");
            }
            for (int i3 = 0; i3 < spannableStringBuilder.length(); i3++) {
                if (spannableStringBuilder.charAt(i3) == ' ') {
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (i5 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i5) == ' ') {
                        i5++;
                    }
                    int i6 = i5 - i4;
                    if (i6 > 0) {
                        spannableStringBuilder.delete(i3, i6 + i3);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i7 = 0; i7 < spannableStringBuilder.length() - 1; i7++) {
                if (spannableStringBuilder.charAt(i7) == '\n') {
                    int i8 = i7 + 1;
                    if (spannableStringBuilder.charAt(i8) == ' ') {
                        spannableStringBuilder.delete(i8, i7 + 2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            for (int i9 = 0; i9 < spannableStringBuilder.length() - 1; i9++) {
                if (spannableStringBuilder.charAt(i9) == ' ') {
                    int i10 = i9 + 1;
                    if (spannableStringBuilder.charAt(i10) == '\n') {
                        spannableStringBuilder.delete(i9, i10);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            float f2 = fVar2.f5408c;
            int i11 = fVar2.f5409d;
            aVar.f4343e = f2;
            aVar.f4344f = i11;
            aVar.f4345g = fVar2.f5410e;
            aVar.f4346h = fVar2.f5407b;
            aVar.f4350l = fVar2.f5411f;
            float f3 = fVar2.f5414i;
            int i12 = fVar2.f5413h;
            aVar.f4349k = f3;
            aVar.f4348j = i12;
            aVar.f4353p = fVar2.f5415j;
            arrayList2.add(aVar.a());
        }
        return arrayList2;
    }

    @Override // p042q0.d
    public int f() {
        return ((long[]) this.f4483k).length;
    }

    public r(Context context, p031l1.f fVar, q qVar, q qVar2, j jVar) {
        this.f4482j = context;
        this.f4483k = fVar;
        this.f4484l = qVar;
        this.m = qVar2;
        this.f4485n = jVar;
    }
}
