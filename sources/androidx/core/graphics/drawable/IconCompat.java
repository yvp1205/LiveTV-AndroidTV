package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.lang.reflect.InvocationTargetException;
import p022i.a;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f2678k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2680b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f2688j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2679a = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f2681c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f2682d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2683e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2684f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f2685g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f2686h = f2678k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2687i = null;

    public final String toString() {
        String str;
        int iIntValue;
        if (this.f2679a == -1) {
            return String.valueOf(this.f2680b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f2679a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f2679a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f2680b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f2680b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f2688j);
                sb.append(" id=");
                int i2 = this.f2679a;
                if (i2 == -1) {
                    int i3 = Build.VERSION.SDK_INT;
                    Object obj = this.f2680b;
                    if (i3 >= 28) {
                        iIntValue = a.a(obj);
                    } else {
                        try {
                            iIntValue = ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
                        } catch (IllegalAccessException e2) {
                            Log.e("IconCompat", "Unable to get icon resource", e2);
                            iIntValue = 0;
                        } catch (NoSuchMethodException e3) {
                            Log.e("IconCompat", "Unable to get icon resource", e3);
                            iIntValue = 0;
                        } catch (InvocationTargetException e4) {
                            Log.e("IconCompat", "Unable to get icon resource", e4);
                            iIntValue = 0;
                        }
                    }
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("called getResId() on " + this);
                    }
                    iIntValue = this.f2683e;
                }
                sb.append(String.format("0x%08x", Integer.valueOf(iIntValue)));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f2683e);
                if (this.f2684f != 0) {
                    sb.append(" off=");
                    sb.append(this.f2684f);
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f2680b);
                break;
        }
        if (this.f2685g != null) {
            sb.append(" tint=");
            sb.append(this.f2685g);
        }
        if (this.f2686h != f2678k) {
            sb.append(" mode=");
            sb.append(this.f2686h);
        }
        sb.append(")");
        return sb.toString();
    }
}
