package A0;

import B.u;
import L.A;
import L.Z;
import S0.I;
import T.o;
import T.r;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.view.View;
import io.flutter.view.i;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import p035n0.n;
import p037o.C0137o;
import p037o.D;
import p037o.P;
import p042q0.j;
import p044r.k;
import p044r.q;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements r, R0.d, p044r.c, i, t1.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f10j;

    public /* synthetic */ a(int i2) {
        this.f10j = i2;
    }

    public static Bitmap b(byte[] bArr, int i2) throws D.d {
        try {
            return p012e1.d.l(bArr, i2);
        } catch (D e2) {
            throw new D.d("Could not decode image data with BitmapFactory. (data.length = " + bArr.length + ", input length = " + i2 + ")", e2);
        } catch (IOException e3) {
            throw new D.d(e3);
        }
    }

    @Override // T.r
    public o[] a() {
        switch (this.f10j) {
            case 0:
                return new o[]{new e()};
            case 14:
                return new o[]{new U.a()};
            case 15:
                return new o[]{new Y.c()};
            case 16:
                return new o[]{new Z.b()};
            case 22:
                return new o[]{new n(j.f4433i, 16)};
            default:
                return new o[]{new p038o0.d()};
        }
    }

    @Override // p044r.c
    public void accept(Object obj) {
        switch (this.f10j) {
            case 7:
                ((Z) obj).f1309b.getClass();
                break;
            default:
                ((ExecutorService) obj).shutdown();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:75:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:93:0x02f7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37, types: [android.text.Spannable, android.text.SpannableString] */
    @Override // R0.d
    public Object apply(Object obj) {
        ?? r17;
        Bitmap bitmapDecodeByteArray;
        float f2;
        int i2;
        float f3;
        int i3;
        int i4;
        boolean z2;
        int i5 = 8;
        int i6 = 2;
        int i7 = 1;
        switch (this.f10j) {
            case 1:
                u uVar = (u) obj;
                uVar.a();
                return I.j(S0.r.u(uVar.f204R.f1405b, new a(i5)));
            case 4:
                return I.n(Integer.valueOf(((M.j) obj).f1503j));
            case 5:
                o oVar = (o) obj;
                oVar.getClass();
                return oVar.getClass().getSimpleName();
            case 6:
                return I.j(S0.r.u(((A) obj).n().f1405b, new a(i5)));
            case 8:
                return Integer.valueOf(((P) obj).f3995c);
            case 9:
                return Long.valueOf(((p042q0.a) obj).f4410b);
            case 10:
                return Long.valueOf(((p042q0.a) obj).f4411c);
            case 21:
                return (p035n0.r) obj;
            case 23:
                C0137o c0137o = (C0137o) obj;
                return c0137o.f4152a + ": " + c0137o.f4153b;
            case 25:
                Bundle bundle = (Bundle) obj;
                ?? charSequence = bundle.getCharSequence(p041q.b.f4365r);
                if (charSequence != 0) {
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList(p041q.b.f4366s);
                    if (parcelableArrayList != null) {
                        charSequence = SpannableString.valueOf(charSequence);
                        int size = parcelableArrayList.size();
                        int i8 = 0;
                        while (i8 < size) {
                            Object obj2 = parcelableArrayList.get(i8);
                            i8++;
                            Bundle bundle2 = (Bundle) obj2;
                            int i9 = bundle2.getInt(p041q.d.f4392a);
                            int i10 = bundle2.getInt(p041q.d.f4393b);
                            int i11 = bundle2.getInt(p041q.d.f4394c);
                            int i12 = bundle2.getInt(p041q.d.f4395d, -1);
                            Bundle bundle3 = bundle2.getBundle(p041q.d.f4396e);
                            if (i12 == i7) {
                                bundle3.getClass();
                                String string = bundle3.getString(p041q.f.f4397c);
                                string.getClass();
                                charSequence.setSpan(new p041q.f(string, bundle3.getInt(p041q.f.f4398d)), i9, i10, i11);
                            } else if (i12 == i6) {
                                bundle3.getClass();
                                charSequence.setSpan(new p041q.g(bundle3.getInt(p041q.g.f4401d), bundle3.getInt(p041q.g.f4402e), bundle3.getInt(p041q.g.f4403f)), i9, i10, i11);
                            } else if (i12 == 3) {
                                charSequence.setSpan(new p041q.e(), i9, i10, i11);
                            } else if (i12 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(p041q.h.f4407b);
                                string2.getClass();
                                charSequence.setSpan(new p041q.h(string2), i9, i10, i11);
                            }
                            i6 = 2;
                            i7 = 1;
                        }
                    }
                    r17 = charSequence;
                } else {
                    r17 = 0;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(p041q.b.f4367t);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(p041q.b.f4368u);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap = (Bitmap) bundle.getParcelable(p041q.b.f4369v);
                if (bitmap != null) {
                    bitmapDecodeByteArray = bitmap;
                } else {
                    byte[] byteArray = bundle.getByteArray(p041q.b.f4370w);
                    bitmapDecodeByteArray = byteArray != null ? BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length) : null;
                }
                String str = p041q.b.f4371x;
                if (bundle.containsKey(str)) {
                    String str2 = p041q.b.f4372y;
                    if (bundle.containsKey(str2)) {
                        f2 = bundle.getFloat(str);
                        i2 = bundle.getInt(str2);
                    } else {
                        f2 = -3.4028235E38f;
                        i2 = Integer.MIN_VALUE;
                    }
                } else {
                    f2 = -3.4028235E38f;
                    i2 = Integer.MIN_VALUE;
                }
                String str3 = p041q.b.f4373z;
                int i13 = bundle.containsKey(str3) ? bundle.getInt(str3) : Integer.MIN_VALUE;
                String str4 = p041q.b.f4355A;
                float f4 = bundle.containsKey(str4) ? bundle.getFloat(str4) : -3.4028235E38f;
                String str5 = p041q.b.f4356B;
                int i14 = bundle.containsKey(str5) ? bundle.getInt(str5) : Integer.MIN_VALUE;
                String str6 = p041q.b.f4358D;
                if (bundle.containsKey(str6)) {
                    String str7 = p041q.b.f4357C;
                    if (bundle.containsKey(str7)) {
                        f3 = bundle.getFloat(str6);
                        i3 = bundle.getInt(str7);
                    } else {
                        f3 = -3.4028235E38f;
                        i3 = Integer.MIN_VALUE;
                    }
                } else {
                    f3 = -3.4028235E38f;
                    i3 = Integer.MIN_VALUE;
                }
                String str8 = p041q.b.f4359E;
                float f5 = bundle.containsKey(str8) ? bundle.getFloat(str8) : -3.4028235E38f;
                String str9 = p041q.b.f4360F;
                float f6 = bundle.containsKey(str9) ? bundle.getFloat(str9) : -3.4028235E38f;
                String str10 = p041q.b.f4361G;
                if (bundle.containsKey(str10)) {
                    i4 = bundle.getInt(str10);
                    z2 = true;
                } else {
                    i4 = -16777216;
                    z2 = false;
                }
                int i15 = i4;
                boolean z3 = !bundle.getBoolean(p041q.b.f4362H, false) ? false : z2;
                String str11 = p041q.b.f4363I;
                int i16 = bundle.containsKey(str11) ? bundle.getInt(str11) : Integer.MIN_VALUE;
                String str12 = p041q.b.f4364J;
                return new p041q.b(r17, alignment2, alignment4, bitmapDecodeByteArray, f2, i2, i13, f4, i14, i3, f3, f5, f6, z3, i15, i16, bundle.containsKey(str12) ? bundle.getFloat(str12) : 0.0f);
            case 26:
                p041q.b bVar = (p041q.b) obj;
                Bitmap bitmap2 = bVar.f4377d;
                Bundle bundle4 = new Bundle();
                CharSequence charSequence2 = bVar.f4374a;
                if (charSequence2 != null) {
                    bundle4.putCharSequence(p041q.b.f4365r, charSequence2);
                    if (charSequence2 instanceof Spanned) {
                        Spanned spanned = (Spanned) charSequence2;
                        String str13 = p041q.d.f4392a;
                        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                        for (p041q.f fVar : (p041q.f[]) spanned.getSpans(0, spanned.length(), p041q.f.class)) {
                            fVar.getClass();
                            Bundle bundle5 = new Bundle();
                            bundle5.putString(p041q.f.f4397c, fVar.f4399a);
                            bundle5.putInt(p041q.f.f4398d, fVar.f4400b);
                            arrayList.add(p041q.d.a(spanned, fVar, 1, bundle5));
                        }
                        for (p041q.g gVar : (p041q.g[]) spanned.getSpans(0, spanned.length(), p041q.g.class)) {
                            gVar.getClass();
                            Bundle bundle6 = new Bundle();
                            bundle6.putInt(p041q.g.f4401d, gVar.f4404a);
                            bundle6.putInt(p041q.g.f4402e, gVar.f4405b);
                            bundle6.putInt(p041q.g.f4403f, gVar.f4406c);
                            arrayList.add(p041q.d.a(spanned, gVar, 2, bundle6));
                        }
                        for (p041q.e eVar : (p041q.e[]) spanned.getSpans(0, spanned.length(), p041q.e.class)) {
                            arrayList.add(p041q.d.a(spanned, eVar, 3, null));
                        }
                        for (p041q.h hVar : (p041q.h[]) spanned.getSpans(0, spanned.length(), p041q.h.class)) {
                            hVar.getClass();
                            Bundle bundle7 = new Bundle();
                            bundle7.putString(p041q.h.f4407b, hVar.f4408a);
                            arrayList.add(p041q.d.a(spanned, hVar, 4, bundle7));
                        }
                        if (!arrayList.isEmpty()) {
                            bundle4.putParcelableArrayList(p041q.b.f4366s, arrayList);
                        }
                    }
                }
                bundle4.putSerializable(p041q.b.f4367t, bVar.f4375b);
                bundle4.putSerializable(p041q.b.f4368u, bVar.f4376c);
                bundle4.putFloat(p041q.b.f4371x, bVar.f4378e);
                bundle4.putInt(p041q.b.f4372y, bVar.f4379f);
                bundle4.putInt(p041q.b.f4373z, bVar.f4380g);
                bundle4.putFloat(p041q.b.f4355A, bVar.f4381h);
                bundle4.putInt(p041q.b.f4356B, bVar.f4382i);
                bundle4.putInt(p041q.b.f4357C, bVar.f4386n);
                bundle4.putFloat(p041q.b.f4358D, bVar.f4387o);
                bundle4.putFloat(p041q.b.f4359E, bVar.f4383j);
                bundle4.putFloat(p041q.b.f4360F, bVar.f4384k);
                bundle4.putBoolean(p041q.b.f4362H, bVar.f4385l);
                bundle4.putInt(p041q.b.f4361G, bVar.m);
                bundle4.putInt(p041q.b.f4363I, bVar.f4388p);
                bundle4.putFloat(p041q.b.f4364J, bVar.f4389q);
                if (bitmap2 != null) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    k.g(bitmap2.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                    bundle4.putByteArray(p041q.b.f4370w, byteArrayOutputStream.toByteArray());
                }
                return bundle4;
            case 27:
                long j2 = ((p042q0.a) obj).f4410b;
                if (j2 == -9223372036854775807L) {
                    j2 = 0;
                }
                return Long.valueOf(j2);
            default:
                return new w.c((q) obj);
        }
    }

    @Override // t1.c
    public boolean c(View view) {
        return view.hasFocus();
    }

    public Constructor e() {
        switch (this.f10j) {
            case 12:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(o.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(o.class).getConstructor(null);
        }
    }
}
