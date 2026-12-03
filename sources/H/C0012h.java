package H;

/* JADX INFO: renamed from: H.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0012h implements T.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I.i f762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p044r.o f763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p044r.o f764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f766e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0017m f767f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public T.q f768g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f769h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile long f770i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile int f771j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f772k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f773l;
    public long m;

    public C0012h(C0018n c0018n, int i2) {
        I.i dVar;
        I.i iVar;
        this.f765d = i2;
        String str = c0018n.f796c.f4139n;
        str.getClass();
        switch (str) {
            case "video/3gpp":
                dVar = new I.d(c0018n, 0);
                iVar = dVar;
                break;
            case "video/hevc":
                dVar = new I.e(c0018n, 1);
                iVar = dVar;
                break;
            case "audio/amr-wb":
            case "audio/3gpp":
                dVar = new I.c(c0018n);
                iVar = dVar;
                break;
            case "audio/mp4a-latm":
                dVar = c0018n.f798e.equals("MP4A-LATM") ? new I.f(c0018n) : new I.a(c0018n);
                iVar = dVar;
                break;
            case "audio/ac3":
                dVar = new I.b(c0018n);
                iVar = dVar;
                break;
            case "audio/raw":
            case "audio/g711-alaw":
            case "audio/g711-mlaw":
                dVar = new I.j(c0018n);
                iVar = dVar;
                break;
            case "video/mp4v-es":
                dVar = new I.g(c0018n);
                iVar = dVar;
                break;
            case "video/avc":
                dVar = new I.e(c0018n, 0);
                iVar = dVar;
                break;
            case "audio/opus":
                dVar = new I.h(c0018n);
                iVar = dVar;
                break;
            case "video/x-vnd.on2.vp8":
                dVar = new I.k(c0018n);
                iVar = dVar;
                break;
            case "video/x-vnd.on2.vp9":
                dVar = new I.d(c0018n, 1);
                iVar = dVar;
                break;
            default:
                iVar = null;
                break;
        }
        iVar.getClass();
        this.f762a = iVar;
        this.f763b = new p044r.o(65507);
        this.f764c = new p044r.o();
        this.f766e = new Object();
        this.f767f = new C0017m();
        this.f770i = -9223372036854775807L;
        this.f771j = -1;
        this.f773l = -9223372036854775807L;
        this.m = -9223372036854775807L;
    }

    @Override // T.o
    public final void a(long j2, long j3) {
        synchronized (this.f766e) {
            try {
                if (!this.f772k) {
                    this.f772k = true;
                }
                this.f773l = j2;
                this.m = j3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // T.o
    public final void c(T.q qVar) {
        this.f762a.d(qVar, this.f765d);
        qVar.k();
        qVar.s(new T.t(-9223372036854775807L));
        this.f768g = qVar;
    }

    @Override // T.o
    public final boolean g(T.p pVar) {
        throw new UnsupportedOperationException("RTP packets are transmitted in a packet stream do not support sniffing.");
    }

    /* JADX WARN: Failed to calculate best type for var: r0v31 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v31 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r19v4 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    @Override // T.o
    public final int i(T.p r18, T.s r19) {
        /*
            Method dump skipped, instruction units count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: H.C0012h.i(T.p, T.s):int");
    }

    @Override // T.o
    public final void release() {
    }
}
