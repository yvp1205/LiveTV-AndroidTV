package X0;

import E1.h;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import p021h1.b;
import p028k1.k;
import p031l1.i;
import p031l1.n;
import p031l1.o;
import p031l1.s;
import v1.d;

/* JADX INFO: loaded from: classes.dex */
public final class a implements o, b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Context f2493j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public i f2494k;

    public static String b(byte[] bArr) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(bArr);
        byte[] bArrDigest = messageDigest.digest();
        h.b(bArrDigest);
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] cArr2 = new char[bArrDigest.length * 2];
        int length = bArrDigest.length;
        for (int i2 = 0; i2 < length; i2++) {
            byte b2 = bArrDigest[i2];
            int i3 = i2 * 2;
            cArr2[i3] = cArr[(b2 & 255) >>> 4];
            cArr2[i3 + 1] = cArr[b2 & 15];
        }
        return new String(cArr2);
    }

    public final String a(PackageManager packageManager) {
        try {
            if (Build.VERSION.SDK_INT < 28) {
                Context context = this.f2493j;
                h.b(context);
                Signature[] signatureArr = packageManager.getPackageInfo(context.getPackageName(), 64).signatures;
                if (signatureArr != null && signatureArr.length != 0 && d.Q(signatureArr) != null) {
                    byte[] byteArray = ((Signature) d.Q(signatureArr)).toByteArray();
                    h.d(byteArray, "toByteArray(...)");
                    return b(byteArray);
                }
                return null;
            }
            Context context2 = this.f2493j;
            h.b(context2);
            SigningInfo signingInfo = packageManager.getPackageInfo(context2.getPackageName(), 134217728).signingInfo;
            if (signingInfo == null) {
                return null;
            }
            if (signingInfo.hasMultipleSigners()) {
                Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
                h.d(apkContentsSigners, "getApkContentsSigners(...)");
                byte[] byteArray2 = ((Signature) d.Q(apkContentsSigners)).toByteArray();
                h.d(byteArray2, "toByteArray(...)");
                return b(byteArray2);
            }
            Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
            h.d(signingCertificateHistory, "getSigningCertificateHistory(...)");
            byte[] byteArray3 = ((Signature) d.Q(signingCertificateHistory)).toByteArray();
            h.d(byteArray3, "toByteArray(...)");
            return b(byteArray3);
        } catch (PackageManager.NameNotFoundException | NoSuchAlgorithmException unused) {
            return null;
        }
    }

    @Override // p031l1.o
    public final void j(n nVar, k kVar) {
        String string;
        CharSequence charSequenceLoadLabel;
        h.e(nVar, "call");
        try {
            if (!h.a((String) nVar.f3665j, "getAll")) {
                kVar.b();
                return;
            }
            Context context = this.f2493j;
            h.b(context);
            PackageManager packageManager = context.getPackageManager();
            Context context2 = this.f2493j;
            h.b(context2);
            PackageInfo packageInfo = packageManager.getPackageInfo(context2.getPackageName(), 0);
            String strA = a(packageManager);
            Context context3 = this.f2493j;
            h.b(context3);
            PackageManager packageManager2 = context3.getPackageManager();
            Context context4 = this.f2493j;
            h.b(context4);
            String packageName = context4.getPackageName();
            int i2 = Build.VERSION.SDK_INT;
            String initiatingPackageName = i2 >= 30 ? packageManager2.getInstallSourceInfo(packageName).getInitiatingPackageName() : packageManager2.getInstallerPackageName(packageName);
            long j2 = packageInfo.firstInstallTime;
            long j3 = packageInfo.lastUpdateTime;
            HashMap map = new HashMap();
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            String str = "";
            if (applicationInfo == null || (charSequenceLoadLabel = applicationInfo.loadLabel(packageManager)) == null || (string = charSequenceLoadLabel.toString()) == null) {
                string = "";
            }
            map.put("appName", string);
            Context context5 = this.f2493j;
            h.b(context5);
            map.put("packageName", context5.getPackageName());
            String str2 = packageInfo.versionName;
            if (str2 != null) {
                str = str2;
            }
            map.put("version", str);
            map.put("buildNumber", String.valueOf(i2 >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode));
            if (strA != null) {
                map.put("buildSignature", strA);
            }
            if (initiatingPackageName != null) {
                map.put("installerStore", initiatingPackageName);
            }
            map.put("installTime", String.valueOf(j2));
            map.put("updateTime", String.valueOf(j3));
            kVar.d(map);
        } catch (PackageManager.NameNotFoundException e2) {
            kVar.a("Name not found", e2.getMessage(), null);
        }
    }

    @Override // p021h1.b
    public final void onAttachedToEngine(p021h1.a aVar) {
        h.e(aVar, "binding");
        this.f2493j = aVar.f2995a;
        i iVar = new i(aVar.f2997c, "dev.fluttercommunity.plus/package_info", s.f3670a);
        this.f2494k = iVar;
        iVar.b(this);
    }

    @Override // p021h1.b
    public final void onDetachedFromEngine(p021h1.a aVar) {
        h.e(aVar, "binding");
        this.f2493j = null;
        i iVar = this.f2494k;
        h.b(iVar);
        iVar.b(null);
        this.f2494k = null;
    }
}
