package U0;

import java.math.RoundingMode;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f2440a = 0;

    static {
        Math.log(2.0d);
    }

    public static boolean a(double d2) {
        if (p000a.a.J(d2)) {
            return d2 == 0.0d || 52 - Long.numberOfTrailingZeros(p000a.a.E(d2)) <= Math.getExponent(d2);
        }
        return false;
    }

    public static boolean b(double d2) {
        if (d2 > 0.0d && p000a.a.J(d2)) {
            long jE = p000a.a.E(d2);
            if ((jE & (jE - 1)) == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x006d  */
    /* JADX WARN: Code duplicated, block: B:37:? A[RETURN, SYNTHETIC] */
    public static int c(double d2) {
        boolean zB;
        RoundingMode roundingMode = RoundingMode.CEILING;
        boolean z2 = false;
        if (!(d2 > 0.0d && p000a.a.J(d2))) {
            throw new IllegalArgumentException("x must be positive and finite");
        }
        int exponent = Math.getExponent(d2);
        if (Math.getExponent(d2) < -1022) {
            return c(d2 * 4.503599627370496E15d) - 52;
        }
        switch (b.f2439a[roundingMode.ordinal()]) {
            case 1:
                if (!b(d2)) {
                    throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                }
                if (z2) {
                    return exponent + 1;
                }
                return exponent;
            case 2:
                if (z2) {
                    return exponent + 1;
                }
                return exponent;
            case 3:
                z2 = !b(d2);
                if (z2) {
                    return exponent + 1;
                }
                return exponent;
            case 4:
                z2 = exponent < 0;
                zB = b(d2);
                z2 &= !zB;
                if (z2) {
                    return exponent + 1;
                }
                return exponent;
            case 5:
                z2 = exponent >= 0;
                zB = b(d2);
                z2 &= !zB;
                if (z2) {
                    return exponent + 1;
                }
                return exponent;
            case 6:
            case 7:
            case 8:
                double dLongBitsToDouble = Double.longBitsToDouble((Double.doubleToRawLongBits(d2) & 4503599627370495L) | 4607182418800017408L);
                if (dLongBitsToDouble * dLongBitsToDouble > 2.0d) {
                    z2 = true;
                }
                if (z2) {
                    return exponent + 1;
                }
                return exponent;
            default:
                throw new AssertionError();
        }
    }
}
