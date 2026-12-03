package E;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements C {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final k f520j = new k();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final k f521k = new k();

    @Override // E.C
    public int d(Object obj) {
        String str = ((q) obj).f529a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (p044r.w.f4543a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }
}
