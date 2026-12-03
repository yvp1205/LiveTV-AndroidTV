package p055x;

import H.p;
import S0.F;
import S0.I;
import S0.L;
import S0.M;
import S0.Z;
import S0.e0;
import S0.n0;
import S0.r;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.media.AudioTrack;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p000a.a;
import p012e1.b;
import p037o.C;
import p037o.C0125c;
import p037o.C0136n;
import p044r.w;
import w.g;

/* JADX INFO: renamed from: x.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0175b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0175b f5464c = new C0175b(I.n(C0174a.f5460d));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Z f5465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e0 f5466e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f5467a = new SparseArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5468b;

    static {
        Object[] objArr = {2, 5, 6};
        r.b(3, objArr);
        f5465d = I.h(3, objArr);
        p pVar = new p(4);
        pVar.f(5, 6);
        pVar.f(17, 6);
        pVar.f(7, 6);
        pVar.f(30, 10);
        pVar.f(18, 6);
        pVar.f(6, 8);
        pVar.f(8, 8);
        pVar.f(14, 8);
        f5466e = pVar.b();
    }

    public C0175b(Z z2) {
        for (int i2 = 0; i2 < z2.m; i2++) {
            C0174a c0174a = (C0174a) z2.get(i2);
            this.f5467a.put(c0174a.f5461a, c0174a);
        }
        int iMax = 0;
        for (int i3 = 0; i3 < this.f5467a.size(); i3++) {
            iMax = Math.max(iMax, ((C0174a) this.f5467a.valueAt(i3)).f5462b);
        }
        this.f5468b = iMax;
    }

    public static Z a(int i2, int[] iArr) {
        F fI = I.i();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i3 : iArr) {
            fI.a(new C0174a(i3, i2));
        }
        return fI.f();
    }

    /* JADX WARN: Code duplicated, block: B:87:0x0261  */
    /* JADX WARN: Code duplicated, block: B:89:0x026a  */
    public static C0175b b(Context context, Intent intent, C0125c c0125c, b bVar) {
        b bVar2;
        int i2;
        Object systemService = context.getSystemService("audio");
        systemService.getClass();
        AudioManager audioManager = (AudioManager) systemService;
        if (bVar != null) {
            bVar2 = bVar;
        } else {
            bVar2 = null;
            if (w.f4543a >= 33) {
                try {
                    List audioDevicesForAttributes = audioManager.getAudioDevicesForAttributes((AudioAttributes) c0125c.a().f2888k);
                    if (!audioDevicesForAttributes.isEmpty()) {
                        bVar2 = new b((AudioDeviceInfo) audioDevicesForAttributes.get(0), 28);
                    }
                } catch (RuntimeException unused) {
                }
            }
        }
        int i3 = w.f4543a;
        e0 e0Var = f5466e;
        if (i3 >= 33 && (w.I(context) || (i3 >= 23 && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")))) {
            List directProfilesForAttributes = audioManager.getDirectProfilesForAttributes((AudioAttributes) c0125c.a().f2888k);
            HashMap map = new HashMap();
            map.put(2, new HashSet(a.a(12)));
            for (int i4 = 0; i4 < directProfilesForAttributes.size(); i4++) {
                AudioProfile audioProfileC = g.c(directProfilesForAttributes.get(i4));
                if (audioProfileC.getEncapsulationType() != 1) {
                    int format = audioProfileC.getFormat();
                    if (w.F(format) || e0Var.containsKey(Integer.valueOf(format))) {
                        if (map.containsKey(Integer.valueOf(format))) {
                            Set set = (Set) map.get(Integer.valueOf(format));
                            set.getClass();
                            set.addAll(a.a(audioProfileC.getChannelMasks()));
                        } else {
                            map.put(Integer.valueOf(format), new HashSet(a.a(audioProfileC.getChannelMasks())));
                        }
                    }
                }
            }
            F fI = I.i();
            for (Map.Entry entry : map.entrySet()) {
                fI.a(new C0174a(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
            }
            return new C0175b(fI.f());
        }
        if (i3 >= 23) {
            AudioDeviceInfo[] devices = bVar2 == null ? audioManager.getDevices(2) : new AudioDeviceInfo[]{(AudioDeviceInfo) bVar2.f2888k};
            L l2 = new L(4);
            Integer[] numArr = {8, 7};
            r.b(2, numArr);
            l2.d(2);
            System.arraycopy(numArr, 0, l2.f2141a, l2.f2142b, 2);
            l2.f2142b += 2;
            if (i3 >= 31) {
                Integer[] numArr2 = {26, 27};
                r.b(2, numArr2);
                l2.d(2);
                System.arraycopy(numArr2, 0, l2.f2141a, l2.f2142b, 2);
                l2.f2142b += 2;
            }
            if (i3 >= 33) {
                l2.a(30);
            }
            M mF = l2.f();
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                if (mF.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                    return f5464c;
                }
            }
        }
        L l3 = new L(4);
        l3.a(2);
        int i5 = w.f4543a;
        if (i5 >= 29 && (w.I(context) || (i5 >= 23 && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")))) {
            F fI2 = I.i();
            n0 it = e0Var.keySet().iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                int iIntValue = num.intValue();
                if (w.f4543a >= w.o(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), (AudioAttributes) c0125c.a().f2888k)) {
                    fI2.a(num);
                }
            }
            fI2.a(2);
            Z zF = fI2.f();
            zF.getClass();
            l3.c(zF);
            return new C0175b(a(10, a.R(l3.f())));
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z2 = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if (z2) {
            i2 = 1;
            if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
                Z z3 = f5465d;
                z3.getClass();
                l3.c(z3);
            }
        } else {
            String str = w.f4545c;
            if ("Amazon".equals(str) || "Xiaomi".equals(str)) {
                i2 = 1;
                if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
                    Z z4 = f5465d;
                    z4.getClass();
                    l3.c(z4);
                }
            } else {
                i2 = 1;
            }
        }
        if (intent == null || z2 || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != i2) {
            return new C0175b(a(10, a.R(l3.f())));
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            List listA = a.a(intArrayExtra);
            listA.getClass();
            l3.c(listA);
        }
        return new C0175b(a(intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10), a.R(l3.f())));
    }

    public static C0175b c(Context context, C0125c c0125c, b bVar) {
        return b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), c0125c, bVar);
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0100  */
    public final Pair d(C0125c c0125c, C0136n c0136n) {
        String str = c0136n.f4139n;
        str.getClass();
        int iC = C.c(str, c0136n.f4137k);
        Integer numValueOf = Integer.valueOf(iC);
        e0 e0Var = f5466e;
        if (!e0Var.containsKey(numValueOf)) {
            return null;
        }
        int i2 = 6;
        if (iC == 18 && !e(18)) {
            iC = 6;
        } else if ((iC == 8 && !e(8)) || (iC == 30 && !e(30))) {
            iC = 7;
        }
        if (!e(iC)) {
            return null;
        }
        C0174a c0174a = (C0174a) this.f5467a.get(iC);
        c0174a.getClass();
        int iIntValue = c0174a.f5462b;
        M m = c0174a.f5463c;
        int i3 = c0136n.f4116C;
        boolean zContains = false;
        if (i3 == -1 || iC == 18) {
            int i4 = c0136n.f4117D;
            if (i4 == -1) {
                i4 = 48000;
            }
            int i5 = c0174a.f5461a;
            if (m == null) {
                if (w.f4543a >= 29) {
                    iIntValue = 10;
                    while (true) {
                        if (iIntValue <= 0) {
                            iIntValue = 0;
                            break;
                        }
                        int iQ = w.q(iIntValue);
                        if (iQ != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i5).setSampleRate(i4).setChannelMask(iQ).build(), (AudioAttributes) c0125c.a().f2888k)) {
                            break;
                        }
                        iIntValue--;
                    }
                } else {
                    Object obj = e0Var.get(Integer.valueOf(i5));
                    iIntValue = ((Integer) (obj != null ? obj : 0)).intValue();
                }
            }
            i3 = iIntValue;
        } else if (!c0136n.f4139n.equals("audio/vnd.dts.uhd;profile=p2") || w.f4543a >= 33) {
            if (m != null) {
                int iQ2 = w.q(i3);
                if (iQ2 != 0) {
                    zContains = m.contains(Integer.valueOf(iQ2));
                }
            } else if (i3 <= iIntValue) {
                zContains = true;
            }
            if (!zContains) {
                return null;
            }
        } else if (i3 > 10) {
            return null;
        }
        int i6 = w.f4543a;
        if (i6 > 28) {
            i2 = i3;
        } else if (i3 == 7) {
            i2 = 8;
        } else if (i3 != 3 && i3 != 4 && i3 != 5) {
            i2 = i3;
        }
        if (i6 <= 26 && "fugu".equals(w.f4544b) && i2 == 1) {
            i2 = 2;
        }
        int iQ3 = w.q(i2);
        if (iQ3 == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iC), Integer.valueOf(iQ3));
    }

    public final boolean e(int i2) {
        int i3 = w.f4543a;
        return this.f5467a.indexOfKey(i2) >= 0;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0018  */
    public final boolean equals(Object obj) {
        boolean zContentEquals;
        if (this != obj) {
            if (obj instanceof C0175b) {
                C0175b c0175b = (C0175b) obj;
                SparseArray sparseArray = c0175b.f5467a;
                int i2 = w.f4543a;
                SparseArray sparseArray2 = this.f5467a;
                if (sparseArray2 == null) {
                    if (sparseArray == null) {
                        zContentEquals = true;
                    } else {
                        zContentEquals = false;
                    }
                } else if (sparseArray == null) {
                    zContentEquals = false;
                } else if (w.f4543a >= 31) {
                    zContentEquals = sparseArray2.contentEquals(sparseArray);
                } else {
                    int size = sparseArray2.size();
                    if (size == sparseArray.size()) {
                        int i3 = 0;
                        while (true) {
                            if (i3 < size) {
                                if (Objects.equals(sparseArray2.valueAt(i3), sparseArray.get(sparseArray2.keyAt(i3)))) {
                                    i3++;
                                }
                            } else {
                                zContentEquals = true;
                            }
                        }
                    }
                    zContentEquals = false;
                }
                if (!zContentEquals || this.f5468b != c0175b.f5468b) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode;
        int i2 = w.f4543a;
        SparseArray sparseArray = this.f5467a;
        if (i2 >= 31) {
            iHashCode = sparseArray.contentHashCode();
        } else {
            iHashCode = 17;
            for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                iHashCode = Objects.hashCode(sparseArray.valueAt(i3)) + ((sparseArray.keyAt(i3) + (iHashCode * 31)) * 31);
            }
        }
        return (iHashCode * 31) + this.f5468b;
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f5468b + ", audioProfiles=" + this.f5467a + "]";
    }
}
