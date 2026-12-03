package p055x;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class d extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ContentResolver f5470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f5471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f5472c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.f5472c = eVar;
        this.f5470a = contentResolver;
        this.f5471b = uri;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z2) {
        e eVar = this.f5472c;
        eVar.a(C0175b.c(eVar.f5473a, eVar.f5481i, eVar.f5480h));
    }
}
