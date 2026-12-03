package p000a;

import A0.g;
import B.z;
import D1.l;
import E.q;
import E.r;
import E1.d;
import E1.h;
import H1.b;
import O.t;
import P.i;
import S0.Z;
import T.p;
import U0.e;
import V0.c;
import android.content.Context;
import android.content.pm.PackageManager;
import android.hardware.display.DisplayManager;
import android.media.MediaCodecInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.view.Display;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p037o.B;
import p037o.C;
import p037o.C0135m;
import p037o.C0136n;
import p037o.D;
import p044r.o;
import p044r.w;
import p048t.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Boolean f2553j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static long f2554k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Method f2555l;
    public static Method m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static Method f2556n;

    public static int A(byte[] bArr) {
        boolean z2 = bArr.length >= 4;
        int length = bArr.length;
        if (!z2) {
            throw new IllegalArgumentException(K("array too small: %s < %s", Integer.valueOf(length), 4));
        }
        return (bArr[3] & 255) | (bArr[0] << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
    }

    public static long B(long j2, long j3) {
        f("a", j2);
        f("b", j3);
        if (j2 == 0) {
            return j3;
        }
        if (j3 == 0) {
            return j2;
        }
        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j2);
        long jNumberOfTrailingZeros = j2 >> iNumberOfTrailingZeros;
        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(j3);
        long j4 = j3 >> iNumberOfTrailingZeros2;
        while (jNumberOfTrailingZeros != j4) {
            long j5 = jNumberOfTrailingZeros - j4;
            long j6 = (j5 >> 63) & j5;
            long j7 = (j5 - j6) - j6;
            j4 += j6;
            jNumberOfTrailingZeros = j7 >> Long.numberOfTrailingZeros(j7);
        }
        return jNumberOfTrailingZeros << Math.min(iNumberOfTrailingZeros, iNumberOfTrailingZeros2);
    }

    public static k C(int i2) {
        int i3 = w.f4543a;
        Locale locale = Locale.US;
        return new k(Uri.parse("rtp://0.0.0.0:" + i2), 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class D(b bVar) {
        h.e(bVar, "<this>");
        Class clsA = ((d) bVar).a();
        if (clsA.isPrimitive()) {
            String name = clsA.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return clsA;
    }

    public static long E(double d2) {
        if (!J(d2)) {
            throw new IllegalArgumentException("not a normal value");
        }
        int exponent = Math.getExponent(d2);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d2) & 4503599627370495L;
        return exponent == -1023 ? jDoubleToRawLongBits << 1 : jDoubleToRawLongBits | 4503599627370496L;
    }

    public static void F(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    public static int G(long j2) {
        return (int) (j2 ^ (j2 >>> 32));
    }

    public static int H(int[] iArr, int i2, int i3, int i4) {
        while (i3 < i4) {
            if (iArr[i3] == i2) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    public static boolean I(Context context) {
        Bundle bundle;
        Context applicationContext = context.getApplicationContext();
        try {
            bundle = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128).metaData;
        } catch (PackageManager.NameNotFoundException e2) {
            Log.e("ContentSizingFlag", "Could not get metadata", e2);
            bundle = null;
        }
        if (bundle != null) {
            return bundle.getBoolean("io.flutter.embedding.android.EnableContentSizing", false);
        }
        return false;
    }

    public static boolean J(double d2) {
        return Math.getExponent(d2) <= 1023;
    }

    public static String K(String str, Object... objArr) {
        int iIndexOf;
        String string;
        int i2 = 0;
        for (int i3 = 0; i3 < objArr.length; i3++) {
            Object obj = objArr[i3];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e2) {
                    String str2 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + str2, (Throwable) e2);
                    string = "<" + str2 + " threw " + e2.getClass().getName() + ">";
                }
            }
            objArr[i3] = string;
        }
        StringBuilder sb = new StringBuilder((objArr.length * 16) + str.length());
        int i4 = 0;
        while (i2 < objArr.length && (iIndexOf = str.indexOf("%s", i4)) != -1) {
            sb.append((CharSequence) str, i4, iIndexOf);
            sb.append(objArr[i2]);
            i4 = iIndexOf + 2;
            i2++;
        }
        sb.append((CharSequence) str, i4, str.length());
        if (i2 < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i2]);
            for (int i5 = i2 + 1; i5 < objArr.length; i5++) {
                sb.append(", ");
                sb.append(objArr[i5]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static int L(int i2) {
        int i3 = i2 % 65536;
        return i3 >= 0 ? i3 : i3 + 65536;
    }

    public static H0.h M(String str) {
        String strGroup;
        if (str == null) {
            return null;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (!Character.isWhitespace(cCharAt) && !Character.isSpaceChar(cCharAt)) {
                Matcher matcher = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?").matcher(str);
                if (!matcher.matches() || (strGroup = matcher.group(1)) == null) {
                    return null;
                }
                int i3 = Integer.parseInt(strGroup);
                String strGroup2 = matcher.group(2);
                if (strGroup2 == null) {
                    return null;
                }
                int i4 = Integer.parseInt(strGroup2);
                String strGroup3 = matcher.group(3);
                if (strGroup3 == null) {
                    return null;
                }
                int i5 = Integer.parseInt(strGroup3);
                String strGroup4 = matcher.group(4) != null ? matcher.group(4) : "";
                h.d(strGroup4, "description");
                return new H0.h(i3, i4, i5, strGroup4);
            }
        }
        return null;
    }

    public static int O(long j2) {
        if (j2 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j2 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j2;
    }

    public static long P(long j2, long j3) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(~j3) + Long.numberOfLeadingZeros(j3) + Long.numberOfLeadingZeros(~j2) + Long.numberOfLeadingZeros(j2);
        if (iNumberOfLeadingZeros > 65) {
            return j2 * j3;
        }
        long j4 = ((j2 ^ j3) >>> 63) + Long.MAX_VALUE;
        if (!((iNumberOfLeadingZeros < 64) | ((j3 == Long.MIN_VALUE) & (j2 < 0)))) {
            long j5 = j2 * j3;
            if (j2 == 0 || j5 / j2 == j3) {
                return j5;
            }
        }
        return j4;
    }

    public static g Q(int i2, p pVar, o oVar) throws D {
        g gVarB = g.b(pVar, oVar);
        while (true) {
            int i3 = gVarB.f44a;
            if (i3 == i2) {
                return gVarB;
            }
            z.k(i3, "Ignoring unknown WAV chunk: ", "WavHeaderReader");
            long j2 = gVarB.f45b;
            long j3 = 8 + j2;
            if (j2 % 2 != 0) {
                j3 = 9 + j2;
            }
            if (j3 > 2147483647L) {
                throw D.c("Chunk is too large (~2GB+) to skip; id: " + i3);
            }
            pVar.q((int) j3);
            gVarB = g.b(pVar, oVar);
        }
    }

    public static int[] R(Collection collection) {
        if (collection instanceof V0.b) {
            V0.b bVar = (V0.b) collection;
            return Arrays.copyOfRange(bVar.f2485j, bVar.f2486k, bVar.f2487l);
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            Object obj = array[i2];
            obj.getClass();
            iArr[i2] = ((Number) obj).intValue();
        }
        return iArr;
    }

    public static String S(String str) {
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt >= 'A' && cCharAt <= 'Z') {
                char[] charArray = str.toCharArray();
                while (i2 < length) {
                    char c2 = charArray[i2];
                    if (c2 >= 'A' && c2 <= 'Z') {
                        charArray[i2] = (char) (c2 ^ ' ');
                    }
                    i2++;
                }
                return String.valueOf(charArray);
            }
            i2++;
        }
        return str;
    }

    public static long T(long j2, long j3, long j4, int i2) {
        int i3 = w.f4543a;
        return j2 + w.R(j3 - j4, 1000000L, i2, RoundingMode.DOWN);
    }

    public static String U(String str) {
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt >= 'a' && cCharAt <= 'z') {
                char[] charArray = str.toCharArray();
                while (i2 < length) {
                    char c2 = charArray[i2];
                    if (c2 >= 'a' && c2 <= 'z') {
                        charArray[i2] = (char) (c2 ^ ' ');
                    }
                    i2++;
                }
                return String.valueOf(charArray);
            }
            i2++;
        }
        return str;
    }

    public static String V(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000b  */
    /* JADX WARN: Multi-variable type inference failed */
    public static Integer W(String str) {
        byte b2;
        Integer num;
        Long lValueOf;
        byte b3;
        str.getClass();
        if (str.isEmpty()) {
            lValueOf = 0;
            num = null;
        } else {
            int i2 = str.charAt(0) == '-' ? 1 : 0;
            if (i2 == str.length()) {
                lValueOf = 0;
                num = null;
            } else {
                int i3 = i2 + 1;
                char cCharAt = str.charAt(i2);
                if (cCharAt < 128) {
                    b2 = c.f2488a[cCharAt];
                } else {
                    byte[] bArr = c.f2488a;
                    b2 = -1;
                }
                if (b2 < 0 || b2 >= 10) {
                    num = null;
                    lValueOf = num;
                } else {
                    long j2 = -b2;
                    long j3 = 10;
                    long j4 = Long.MIN_VALUE / j3;
                    while (true) {
                        if (i3 < str.length()) {
                            int i4 = i3 + 1;
                            char cCharAt2 = str.charAt(i3);
                            if (cCharAt2 < 128) {
                                b3 = c.f2488a[cCharAt2];
                            } else {
                                byte[] bArr2 = c.f2488a;
                                b3 = -1;
                            }
                            if (b3 < 0 || b3 >= 10 || j2 < j4) {
                                num = null;
                            } else {
                                long j5 = j2 * j3;
                                num = null;
                                long j6 = b3;
                                if (j5 >= j6 - Long.MIN_VALUE) {
                                    j2 = j5 - j6;
                                    i3 = i4;
                                }
                            }
                        } else {
                            num = null;
                            if (i2 != 0) {
                                lValueOf = Long.valueOf(j2);
                            } else if (j2 != Long.MIN_VALUE) {
                                lValueOf = Long.valueOf(-j2);
                            }
                        }
                        lValueOf = num;
                    }
                }
            }
        }
        return (lValueOf == 0 || lValueOf.longValue() != ((long) lValueOf.intValue())) ? num : Integer.valueOf(lValueOf.intValue());
    }

    public static final boolean X(String str, D1.a aVar) {
        try {
            boolean zBooleanValue = ((Boolean) aVar.c()).booleanValue();
            if (!zBooleanValue && str != null) {
                Log.e("ReflectionGuard", str);
            }
            return zBooleanValue;
        } catch (ClassNotFoundException unused) {
            if (str == null) {
                str = "";
            }
            Log.e("ReflectionGuard", "ClassNotFound: ".concat(str));
            return false;
        } catch (NoSuchMethodException unused2) {
            if (str == null) {
                str = "";
            }
            Log.e("ReflectionGuard", "NoSuchMethod: ".concat(str));
            return false;
        }
    }

    public static List a(int... iArr) {
        return iArr.length == 0 ? Collections.EMPTY_LIST : new V0.b(iArr, 0, iArr.length);
    }

    public static String b(int i2, int i3, String str) {
        if (i2 < 0) {
            return K("%s (%s) must not be negative", str, Integer.valueOf(i2));
        }
        if (i3 >= 0) {
            return K("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        throw new IllegalArgumentException(z.h("negative size: ", i3));
    }

    public static void c(boolean z2, String str, long j2) {
        if (!z2) {
            throw new IllegalArgumentException(K(str, Long.valueOf(j2)));
        }
    }

    public static void d(int i2, int i3) {
        String strK;
        if (i2 < 0 || i2 >= i3) {
            if (i2 < 0) {
                strK = K("%s (%s) must not be negative", "index", Integer.valueOf(i2));
            } else {
                if (i3 < 0) {
                    throw new IllegalArgumentException(z.h("negative size: ", i3));
                }
                strK = K("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i2), Integer.valueOf(i3));
            }
            throw new IndexOutOfBoundsException(strK);
        }
    }

    public static boolean e(p pVar) {
        o oVar = new o(8);
        int i2 = g.b(pVar, oVar).f44a;
        if (i2 != 1380533830 && i2 != 1380333108) {
            return false;
        }
        pVar.B(oVar.f4528a, 0, 4);
        oVar.G(0);
        int iH = oVar.h();
        if (iH == 1463899717) {
            return true;
        }
        p044r.k.k("WavHeaderReader", "Unsupported form type: " + iH);
        return false;
    }

    public static void f(String str, long j2) {
        if (j2 >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " (" + j2 + ") must be >= 0");
    }

    public static void g(int i2, int i3) {
        if (i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException(b(i2, i3, "index"));
        }
    }

    public static void h(int i2, int i3, int i4) {
        String strB;
        if (i2 < 0 || i3 < i2 || i3 > i4) {
            if (i2 < 0 || i2 > i4) {
                strB = b(i2, i4, "start index");
            } else {
                strB = (i3 < 0 || i3 > i4) ? b(i3, i4, "end index") : K("end index (%s) must not be less than start index (%s)", Integer.valueOf(i3), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strB);
        }
    }

    public static int i(int i2, int i3) {
        long j2 = ((long) i2) + ((long) i3);
        int i4 = (int) j2;
        if (j2 == ((long) i4)) {
            return i4;
        }
        throw new ArithmeticException("overflow: checkedAdd(" + i2 + ", " + i3 + ")");
    }

    public static long j(long j2, long j3) {
        long j4 = j2 + j3;
        if (((j2 ^ j3) < 0) || ((j2 ^ j4) >= 0)) {
            return j4;
        }
        throw new ArithmeticException("overflow: checkedAdd(" + j2 + ", " + j3 + ")");
    }

    public static int k(long j2) {
        int i2 = (int) j2;
        c(((long) i2) == j2, "Out of range: %s", j2);
        return i2;
    }

    public static i m(t tVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = tVar.length();
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            if (tVar.s(jElapsedRealtime, i3)) {
                i2++;
            }
        }
        return new i(1, 0, length, i2);
    }

    public static String n(Object obj, String str) {
        h.e(obj, "value");
        return str + " value: " + obj;
    }

    public static boolean q(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj != null && obj2 != null) {
            if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                return Arrays.equals((byte[]) obj, (byte[]) obj2);
            }
            if ((obj instanceof int[]) && (obj2 instanceof int[])) {
                return Arrays.equals((int[]) obj, (int[]) obj2);
            }
            if ((obj instanceof long[]) && (obj2 instanceof long[])) {
                return Arrays.equals((long[]) obj, (long[]) obj2);
            }
            if ((obj instanceof double[]) && (obj2 instanceof double[])) {
                double[] dArr = (double[]) obj;
                double[] dArr2 = (double[]) obj2;
                if (dArr.length == dArr2.length) {
                    int length = dArr.length;
                    for (int i2 = 0; i2 < length; i2++) {
                        if (v(dArr[i2], dArr2[i2])) {
                        }
                    }
                    return true;
                }
            } else if ((obj instanceof float[]) && (obj2 instanceof float[])) {
                float[] fArr = (float[]) obj;
                float[] fArr2 = (float[]) obj2;
                if (fArr.length == fArr2.length) {
                    int length2 = fArr.length;
                    for (int i3 = 0; i3 < length2; i3++) {
                        if (z(fArr[i3], fArr2[i3])) {
                        }
                    }
                    return true;
                }
            } else if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
                Object[] objArr = (Object[]) obj;
                Object[] objArr2 = (Object[]) obj2;
                if (objArr.length == objArr2.length) {
                    int length3 = objArr.length;
                    for (int i4 = 0; i4 < length3; i4++) {
                        if (q(objArr[i4], objArr2[i4])) {
                        }
                    }
                    return true;
                }
            } else if ((obj instanceof List) && (obj2 instanceof List)) {
                List list = (List) obj;
                List list2 = (List) obj2;
                if (list.size() == list2.size()) {
                    Iterator it = list.iterator();
                    Iterator it2 = list2.iterator();
                    while (it.hasNext() && it2.hasNext()) {
                        if (!q(it.next(), it2.next())) {
                        }
                    }
                    return true;
                }
            } else {
                if (!(obj instanceof Map) || !(obj2 instanceof Map)) {
                    if ((obj instanceof Double) && (obj2 instanceof Double)) {
                        return v(((Number) obj).doubleValue(), ((Number) obj2).doubleValue());
                    }
                    return ((obj instanceof Float) && (obj2 instanceof Float)) ? z(((Number) obj).floatValue(), ((Number) obj2).floatValue()) : obj.equals(obj2);
                }
                Map map = (Map) obj;
                Map map2 = (Map) obj2;
                if (map.size() == map2.size()) {
                    loop4: for (Map.Entry entry : map.entrySet()) {
                        Object key = entry.getKey();
                        for (Map.Entry entry2 : map2.entrySet()) {
                            if (q(key, entry2.getKey())) {
                                if (!q(entry.getValue(), entry2.getValue())) {
                                    break loop4;
                                }
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static int r(Object obj) {
        int iR = 0;
        if (obj == null) {
            return 0;
        }
        if (obj instanceof byte[]) {
            return Arrays.hashCode((byte[]) obj);
        }
        if (obj instanceof int[]) {
            return Arrays.hashCode((int[]) obj);
        }
        if (obj instanceof long[]) {
            return Arrays.hashCode((long[]) obj);
        }
        int iR2 = 1;
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length = dArr.length;
            while (iR < length) {
                double d2 = dArr[iR];
                int i2 = iR2 * 31;
                if (d2 == 0.0d) {
                    d2 = 0.0d;
                }
                long jDoubleToLongBits = Double.doubleToLongBits(d2);
                iR2 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                iR++;
            }
            return iR2;
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            int length2 = fArr.length;
            while (iR < length2) {
                float f2 = fArr[iR];
                int i3 = iR2 * 31;
                if (f2 == 0.0f) {
                    f2 = 0.0f;
                }
                iR2 = i3 + Float.floatToIntBits(f2);
                iR++;
            }
            return iR2;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            int length3 = objArr.length;
            while (iR < length3) {
                iR2 = (iR2 * 31) + r(objArr[iR]);
                iR++;
            }
            return iR2;
        }
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iR2 = (iR2 * 31) + r(it.next());
            }
            return iR2;
        }
        if (obj instanceof Map) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                iR += r(entry.getValue()) ^ (r(entry.getKey()) * 31);
            }
            return iR;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Number) obj).doubleValue();
            long jDoubleToLongBits2 = Double.doubleToLongBits(dDoubleValue != 0.0d ? dDoubleValue : 0.0d);
            return (int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32));
        }
        if (!(obj instanceof Float)) {
            return obj.hashCode();
        }
        float fFloatValue = ((Number) obj).floatValue();
        return Float.floatToIntBits(fFloatValue != 0.0f ? fFloatValue : 0.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
    
        if (r8 > 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
    
        if (r8 < 0) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long s(long j2, long j3, RoundingMode roundingMode) {
        roundingMode.getClass();
        long j4 = j2 / j3;
        long j5 = j2 - (j3 * j4);
        if (j5 != 0) {
            int i2 = ((int) ((j2 ^ j3) >> 63)) | 1;
            switch (e.f2442a[roundingMode.ordinal()]) {
                case 1:
                    if (j5 != 0) {
                        throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                    }
                case 2:
                case 3:
                    break;
                case 4:
                    return j4 + ((long) i2);
                case 5:
                    break;
                case 6:
                case 7:
                case 8:
                    long jAbs = Math.abs(j5);
                    long jAbs2 = jAbs - (Math.abs(j3) - jAbs);
                    return jAbs2 != 0 ? j4 : j4;
                default:
                    throw new AssertionError();
            }
        }
    }

    public static boolean t(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display != null && display.isHdr()) {
            for (int i2 : display.getHdrCapabilities().getSupportedHdrTypes()) {
                if (i2 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean u(Method method, E1.e eVar) {
        Class clsA = eVar.a();
        h.c(clsA, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return method.getReturnType().equals(clsA);
    }

    public static boolean v(double d2, double d3) {
        if ((d2 == 0.0d ? 0.0d : d2) == (d3 != 0.0d ? d3 : 0.0d)) {
            return true;
        }
        return Double.isNaN(d2) && Double.isNaN(d3);
    }

    public static boolean w(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static boolean x(CharSequence charSequence, String str) {
        char c2;
        int length = charSequence.length();
        if (charSequence == str) {
            return true;
        }
        if (length == str.length()) {
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt = charSequence.charAt(i2);
                char cCharAt2 = str.charAt(i2);
                if (cCharAt == cCharAt2 || ((c2 = (char) ((cCharAt | ' ') - 97)) < 26 && c2 == ((char) ((cCharAt2 | ' ') - 97)))) {
                }
            }
            return true;
        }
        return false;
    }

    public static int y(boolean z2) {
        List supportedPerformancePoints;
        try {
            C0135m c0135m = new C0135m();
            c0135m.m = C.m("video/avc");
            C0136n c0136n = new C0136n(c0135m);
            if (c0136n.f4139n != null) {
                Z zG = E.D.g(E.k.f521k, c0136n, z2, false);
                for (int i2 = 0; i2 < zG.m; i2++) {
                    if (((q) zG.get(i2)).f532d != null && ((q) zG.get(i2)).f532d.getVideoCapabilities() != null && (supportedPerformancePoints = ((q) zG.get(i2)).f532d.getVideoCapabilities().getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                        r.m();
                        MediaCodecInfo.VideoCapabilities.PerformancePoint performancePointE = r.e();
                        for (int i3 = 0; i3 < supportedPerformancePoints.size(); i3++) {
                            if (r.g(supportedPerformancePoints.get(i3)).covers(performancePointE)) {
                                return 2;
                            }
                        }
                        return 1;
                    }
                }
            }
        } catch (E.z unused) {
        }
        return 0;
    }

    public static boolean z(float f2, float f3) {
        if ((f2 == 0.0f ? 0.0f : f2) == (f3 != 0.0f ? f3 : 0.0f)) {
            return true;
        }
        return Float.isNaN(f2) && Float.isNaN(f3);
    }

    public abstract a N(String str, l lVar);

    public abstract Object l();

    public B o(p006c0.a aVar) {
        ByteBuffer byteBuffer = aVar.f4874n;
        byteBuffer.getClass();
        p044r.k.c(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return p(aVar, byteBuffer);
    }

    public abstract B p(p006c0.a aVar, ByteBuffer byteBuffer);
}
