package io.flutter.view;

import L.T;
import android.graphics.Rect;
import android.opengl.Matrix;
import android.text.SpannableString;
import android.text.TextUtils;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public String f3284A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public String f3285B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public String f3286C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public String f3287D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f3288E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f3289F;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public long f3292I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f3293J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f3294K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f3295L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public float f3296M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public String f3297N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public String f3298O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public float f3299P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f3300Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public float f3301R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public float f3302S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float[] f3303T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public float[] f3304U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public m f3305V;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public ArrayList f3307Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public j f3308Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f3309a;
    public j a0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f3312c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float[] f3313c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3316e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float[] f3317e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3318f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Rect f3319f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3320g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3321h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3322i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3323j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3324k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f3325l;
    public float m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f3326n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f3327o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f3328p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList f3329q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f3330r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public List f3331s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f3332t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ArrayList f3333u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f3334v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ArrayList f3335w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f3336x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ArrayList f3337y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f3338z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3310b = -1;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f3290G = -1;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f3291H = false;
    public final ArrayList W = new ArrayList();

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ArrayList f3306X = new ArrayList();

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f3311b0 = true;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f3315d0 = true;

    public m(n nVar) {
        this.f3309a = nVar;
    }

    public static ArrayList d(ByteBuffer byteBuffer, ByteBuffer[] byteBufferArr) {
        int i2 = byteBuffer.getInt();
        if (i2 == -1) {
            return null;
        }
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = byteBuffer.getInt();
            int i5 = byteBuffer.getInt();
            int i6 = C0.c.b(2)[byteBuffer.getInt()];
            int iA = C0.c.a(i6);
            if (iA == 0) {
                byteBuffer.getInt();
                p pVar = new p();
                pVar.f3368a = i4;
                pVar.f3369b = i5;
                pVar.f3370c = i6;
                arrayList.add(pVar);
            } else if (iA == 1) {
                ByteBuffer byteBuffer2 = byteBufferArr[byteBuffer.getInt()];
                o oVar = new o();
                oVar.f3368a = i4;
                oVar.f3369b = i5;
                oVar.f3370c = i6;
                oVar.f3367d = StandardCharsets.UTF_8.decode(byteBuffer2).toString();
                arrayList.add(oVar);
            }
        }
        return arrayList;
    }

    public static void k(float[] fArr, float[] fArr2, float[] fArr3) {
        Matrix.multiplyMV(fArr, 0, fArr2, 0, fArr3, 0);
        float f2 = fArr[3];
        fArr[0] = fArr[0] / f2;
        fArr[1] = fArr[1] / f2;
        fArr[2] = fArr[2] / f2;
        fArr[3] = 0.0f;
    }

    public final void a(ArrayList arrayList) {
        if (h(12)) {
            arrayList.add(this);
        }
        ArrayList arrayList2 = this.W;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((m) obj).a(arrayList);
        }
    }

    public final String b() {
        String str = this.f3285B;
        return (str == null || str.isEmpty()) ? this.f3309a.m : this.f3285B;
    }

    public final String c() {
        String str;
        if (h(13) && (str = this.f3328p) != null && !str.isEmpty()) {
            return this.f3328p;
        }
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            String strC = ((m) obj).c();
            if (strC != null && !strC.isEmpty()) {
                return strC;
            }
        }
        return null;
    }

    public final CharSequence e() {
        T t2 = new T();
        t2.f1237j = this.f3330r;
        t2.f1238k = this.f3331s;
        t2.f1239l = b();
        SpannableString spannableStringB = t2.b();
        T t3 = new T();
        t3.f1237j = this.f3328p;
        t3.f1238k = this.f3329q;
        t3.m = this.f3284A;
        t3.f1239l = b();
        SpannableString spannableStringB2 = t3.b();
        T t4 = new T();
        t4.f1237j = this.f3336x;
        t4.f1238k = this.f3337y;
        t4.f1239l = b();
        CharSequence[] charSequenceArr = {spannableStringB, spannableStringB2, t4.b()};
        CharSequence charSequenceConcat = null;
        for (int i2 = 0; i2 < 3; i2++) {
            CharSequence charSequence = charSequenceArr[i2];
            if (charSequence != null && charSequence.length() > 0) {
                charSequenceConcat = (charSequenceConcat == null || charSequenceConcat.length() == 0) ? charSequence : TextUtils.concat(charSequenceConcat, ", ", charSequence);
            }
        }
        return charSequenceConcat;
    }

    public final boolean f(int i2) {
        return (this.f3292I & ((long) B.z.g(i2))) != 0;
    }

    public final boolean g(g gVar) {
        return (gVar.f3273j & this.f3314d) != 0;
    }

    public final boolean h(int i2) {
        return (this.f3312c & ((long) B.z.g(i2))) != 0;
    }

    public final m i(float[] fArr, boolean z2) {
        float f2 = fArr[3];
        boolean z3 = false;
        float f3 = fArr[0] / f2;
        float f4 = fArr[1] / f2;
        if (f3 < this.f3299P || f3 >= this.f3301R || f4 < this.f3300Q || f4 >= this.f3302S) {
            return null;
        }
        float[] fArr2 = new float[4];
        ArrayList arrayList = this.f3306X;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            m mVar = (m) arrayList.get(i2);
            if (!mVar.h(14)) {
                if (mVar.f3311b0) {
                    mVar.f3311b0 = false;
                    if (mVar.f3313c0 == null) {
                        mVar.f3313c0 = new float[16];
                    }
                    if (mVar.f3304U == null) {
                        float[] fArr3 = new float[16];
                        mVar.f3304U = fArr3;
                        Matrix.setIdentityM(fArr3, 0);
                    }
                    if (!Matrix.invertM(mVar.f3313c0, 0, mVar.f3304U, 0)) {
                        Arrays.fill(mVar.f3313c0, 0.0f);
                    }
                }
                float[] fArr4 = fArr;
                Matrix.multiplyMV(fArr2, 0, mVar.f3313c0, 0, fArr4, 0);
                m mVarI = mVar.i(fArr2, z2);
                if (mVarI != null) {
                    return mVarI;
                }
                fArr = fArr4;
            }
            i2 = i3;
        }
        if (z2 && this.f3322i != -1) {
            z3 = true;
        }
        if (j() || z3) {
            return this;
        }
        return null;
    }

    public final boolean j() {
        if (h(12)) {
            return false;
        }
        if (h(22)) {
            return true;
        }
        if (h(32)) {
            return false;
        }
        int i2 = this.f3314d;
        int i3 = n.f3339A;
        if ((i2 & (-61)) != 0 || (this.f3312c & ((long) 10682871)) != 0) {
            return true;
        }
        String str = this.f3328p;
        if (str != null && !str.isEmpty()) {
            return true;
        }
        String str2 = this.f3330r;
        if (str2 != null && !str2.isEmpty()) {
            return true;
        }
        String str3 = this.f3336x;
        return (str3 == null || str3.isEmpty()) ? false : true;
    }

    public final void l(float[] fArr, HashSet hashSet, boolean z2, boolean z3) {
        float[] fArr2;
        hashSet.add(this);
        if (this.f3315d0) {
            z2 = true;
        }
        int i2 = 0;
        if (z2) {
            if (this.f3317e0 == null) {
                this.f3317e0 = new float[16];
            }
            if (z3) {
                if (this.f3304U == null) {
                    float[] fArr3 = new float[16];
                    this.f3304U = fArr3;
                    Matrix.setIdentityM(fArr3, 0);
                }
                fArr2 = this.f3304U;
            } else {
                if (this.f3303T == null) {
                    float[] fArr4 = new float[16];
                    this.f3303T = fArr4;
                    Matrix.setIdentityM(fArr4, 0);
                }
                fArr2 = this.f3303T;
            }
            Matrix.multiplyMM(this.f3317e0, 0, fArr, 0, fArr2, 0);
            float[] fArr5 = {this.f3299P, this.f3300Q, 0.0f, 1.0f};
            float[] fArr6 = new float[4];
            float[] fArr7 = new float[4];
            float[] fArr8 = new float[4];
            float[] fArr9 = new float[4];
            k(fArr6, this.f3317e0, fArr5);
            fArr5[0] = this.f3301R;
            fArr5[1] = this.f3300Q;
            k(fArr7, this.f3317e0, fArr5);
            fArr5[0] = this.f3301R;
            fArr5[1] = this.f3302S;
            k(fArr8, this.f3317e0, fArr5);
            fArr5[0] = this.f3299P;
            fArr5[1] = this.f3302S;
            k(fArr9, this.f3317e0, fArr5);
            if (this.f3319f0 == null) {
                this.f3319f0 = new Rect();
            }
            this.f3319f0.set(Math.round(Math.min(fArr6[0], Math.min(fArr7[0], Math.min(fArr8[0], fArr9[0])))), Math.round(Math.min(fArr6[1], Math.min(fArr7[1], Math.min(fArr8[1], fArr9[1])))), Math.round(Math.max(fArr6[0], Math.max(fArr7[0], Math.max(fArr8[0], fArr9[0])))), Math.round(Math.max(fArr6[1], Math.max(fArr7[1], Math.max(fArr8[1], fArr9[1])))));
            this.f3315d0 = false;
        }
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        int i3 = -1;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            m mVar = (m) obj;
            mVar.f3290G = i3;
            i3 = mVar.f3310b;
            mVar.l(this.f3317e0, hashSet, z2, false);
        }
        ArrayList arrayList2 = this.f3306X;
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            m mVar2 = (m) obj2;
            if (!hashSet.contains(mVar2)) {
                mVar2.l(this.f3317e0, hashSet, z2, true);
            }
        }
    }
}
