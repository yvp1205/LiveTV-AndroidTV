package androidx.core.app;

import F0.a;
import F0.b;
import F0.c;
import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        c cVarG = remoteActionCompat.f2672a;
        boolean z2 = true;
        if (aVar.e(1)) {
            cVarG = aVar.g();
        }
        remoteActionCompat.f2672a = (IconCompat) cVarG;
        CharSequence charSequence = remoteActionCompat.f2673b;
        if (aVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).f643e);
        }
        remoteActionCompat.f2673b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f2674c;
        if (aVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).f643e);
        }
        remoteActionCompat.f2674c = charSequence2;
        remoteActionCompat.f2675d = (PendingIntent) aVar.f(remoteActionCompat.f2675d, 4);
        boolean z3 = remoteActionCompat.f2676e;
        if (aVar.e(5)) {
            z3 = ((b) aVar).f643e.readInt() != 0;
        }
        remoteActionCompat.f2676e = z3;
        boolean z4 = remoteActionCompat.f2677f;
        if (!aVar.e(6)) {
            z2 = z4;
        } else if (((b) aVar).f643e.readInt() == 0) {
            z2 = false;
        }
        remoteActionCompat.f2677f = z2;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        aVar.getClass();
        IconCompat iconCompat = remoteActionCompat.f2672a;
        aVar.h(1);
        aVar.i(iconCompat);
        CharSequence charSequence = remoteActionCompat.f2673b;
        aVar.h(2);
        Parcel parcel = ((b) aVar).f643e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f2674c;
        aVar.h(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.f2675d;
        aVar.h(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z2 = remoteActionCompat.f2676e;
        aVar.h(5);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = remoteActionCompat.f2677f;
        aVar.h(6);
        parcel.writeInt(z3 ? 1 : 0);
    }
}
