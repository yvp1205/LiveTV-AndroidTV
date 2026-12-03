package L;

import android.content.Context;
import android.graphics.Point;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.PlaybackMetrics;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.SparseArray;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.Objects;
import java.util.UUID;
import p037o.AbstractC0127e;
import p037o.C0133k;
import p037o.C0134l;
import p037o.C0136n;
import p052v.C0161m;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F implements p044r.c, O.o, p044r.h, p044r.g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1188j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f1189k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f1190l;

    public /* synthetic */ F(int i2, Object obj, Object obj2) {
        this.f1188j = i2;
        this.f1189k = obj;
        this.f1190l = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:394:0x0698  */
    /* JADX WARN: Code duplicated, block: B:397:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:401:0x06d0 A[Catch: all -> 0x06df, TryCatch #2 {all -> 0x06df, blocks: (B:399:0x06cc, B:401:0x06d0, B:404:0x06e1, B:405:0x06eb, B:407:0x06f1, B:409:0x06fe, B:411:0x0702), top: B:422:0x06cc }] */
    /* JADX WARN: Code duplicated, block: B:407:0x06f1 A[Catch: all -> 0x06df, TryCatch #2 {all -> 0x06df, blocks: (B:399:0x06cc, B:401:0x06d0, B:404:0x06e1, B:405:0x06eb, B:407:0x06f1, B:409:0x06fe, B:411:0x0702), top: B:422:0x06cc }] */
    /* JADX WARN: Code duplicated, block: B:417:0x070c A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:422:0x06cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p044r.h
    public void a(Object obj, C0134l c0134l) {
        int i2;
        boolean z2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        io.flutter.plugin.editing.l lVar;
        io.flutter.plugin.editing.l lVar2;
        io.flutter.plugin.editing.l lVar3;
        int i10;
        int i11;
        H.p pVar;
        int i12;
        int i13;
        boolean z3;
        int i14;
        boolean z4;
        w.e eVar;
        String str;
        Iterator it;
        w.d dVar;
        w.h hVar;
        C0136n c0136n;
        C0133k c0133k;
        int i15;
        w.c cVar = (w.c) this.f1189k;
        p037o.J j2 = (p037o.J) this.f1190l;
        w.h hVar2 = (w.h) obj;
        SparseArray sparseArray = cVar.f5323e;
        SparseArray sparseArray2 = new SparseArray(c0134l.f4077a.size());
        for (int i16 = 0; i16 < c0134l.f4077a.size(); i16++) {
            int iA = c0134l.a(i16);
            w.a aVar = (w.a) sparseArray.get(iA);
            aVar.getClass();
            sparseArray2.append(iA, aVar);
        }
        hVar2.getClass();
        if (c0134l.f4077a.size() == 0) {
            return;
        }
        int i17 = 0;
        while (true) {
            boolean z5 = true;
            if (i17 >= c0134l.f4077a.size()) {
                break;
            }
            int iA2 = c0134l.a(i17);
            w.a aVar2 = (w.a) sparseArray2.get(iA2);
            aVar2.getClass();
            if (iA2 == 0) {
                w.e eVar2 = hVar2.f5346b;
                synchronized (eVar2) {
                    try {
                        eVar2.f5340d.getClass();
                        p037o.O o2 = eVar2.f5341e;
                        eVar2.f5341e = aVar2.f5309b;
                        Iterator it2 = eVar2.f5339c.values().iterator();
                        while (it2.hasNext()) {
                            w.d dVar2 = (w.d) it2.next();
                            if (!dVar2.b(o2, eVar2.f5341e) || dVar2.a(aVar2)) {
                                it2.remove();
                                if (dVar2.f5332e) {
                                    if (dVar2.f5328a.equals(eVar2.f5342f)) {
                                        eVar2.a(dVar2);
                                    }
                                    eVar2.f5340d.d(aVar2, dVar2.f5328a);
                                }
                            }
                        }
                        eVar2.d(aVar2);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else if (iA2 == 11) {
                w.e eVar3 = hVar2.f5346b;
                int i18 = hVar2.f5355k;
                synchronized (eVar3) {
                    try {
                        eVar3.f5340d.getClass();
                        if (i18 != 0) {
                            z5 = false;
                        }
                        Iterator it3 = eVar3.f5339c.values().iterator();
                        while (it3.hasNext()) {
                            w.d dVar3 = (w.d) it3.next();
                            if (dVar3.a(aVar2)) {
                                it3.remove();
                                if (dVar3.f5332e) {
                                    boolean zEquals = dVar3.f5328a.equals(eVar3.f5342f);
                                    if (z5 && zEquals) {
                                        boolean z6 = dVar3.f5333f;
                                    }
                                    if (zEquals) {
                                        eVar3.a(dVar3);
                                    }
                                    eVar3.f5340d.d(aVar2, dVar3.f5328a);
                                }
                            }
                        }
                        eVar3.d(aVar2);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } else {
                hVar2.f5346b.e(aVar2);
            }
            i17++;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (c0134l.f4077a.get(0)) {
            w.a aVar3 = (w.a) sparseArray2.get(0);
            aVar3.getClass();
            if (hVar2.f5354j != null) {
                hVar2.c(aVar3.f5309b, aVar3.f5311d);
            }
        }
        if (c0134l.f4077a.get(2) && hVar2.f5354j != null) {
            p052v.D d2 = (p052v.D) j2;
            d2.D();
            S0.G gListIterator = d2.f4956b0.f5142i.f1780d.f4037a.listIterator(0);
            loop4: while (true) {
                if (!gListIterator.hasNext()) {
                    c0133k = null;
                    break;
                }
                p037o.U u2 = (p037o.U) gListIterator.next();
                for (int i19 = 0; i19 < u2.f4031a; i19++) {
                    if (u2.f4035e[i19] && (c0133k = u2.f4032b.f3996d[i19].f4143r) != null) {
                        break loop4;
                    }
                }
            }
            if (c0133k != null) {
                PlaybackMetrics.Builder builderK = w.f.k(hVar2.f5354j);
                int i20 = 0;
                while (true) {
                    if (i20 >= c0133k.m) {
                        i15 = 1;
                        break;
                    }
                    UUID uuid = c0133k.f4074j[i20].f4071k;
                    if (uuid.equals(AbstractC0127e.f4059d)) {
                        i15 = 3;
                        break;
                    } else if (uuid.equals(AbstractC0127e.f4060e)) {
                        i15 = 2;
                        break;
                    } else {
                        if (uuid.equals(AbstractC0127e.f4058c)) {
                            i15 = 6;
                            break;
                        }
                        i20++;
                    }
                }
                builderK.setDrmType(i15);
            }
        }
        if (c0134l.f4077a.get(1011)) {
            hVar2.f5369z++;
        }
        p037o.E e2 = hVar2.f5357n;
        if (e2 == null) {
            i7 = 4;
            i3 = 5;
            i9 = 13;
            i4 = 8;
            i5 = 7;
            i6 = 6;
            i8 = 9;
        } else {
            int i21 = e2.f3949j;
            Context context = hVar2.f5345a;
            boolean z7 = hVar2.f5365v == 4;
            if (i21 == 1001) {
                lVar = new io.flutter.plugin.editing.l(20, 0);
                i3 = 5;
            } else {
                if (e2 instanceof C0161m) {
                    C0161m c0161m = (C0161m) e2;
                    z2 = c0161m.f5253l == 1;
                    i2 = c0161m.f5256p;
                } else {
                    i2 = 0;
                    z2 = false;
                }
                Throwable cause = e2.getCause();
                cause.getClass();
                if (!(cause instanceof IOException)) {
                    i3 = 5;
                    int i22 = 24;
                    i4 = 8;
                    i5 = 7;
                    i6 = 6;
                    i7 = 4;
                    i8 = 9;
                    if (z2 && (i2 == 0 || i2 == 1)) {
                        lVar3 = new io.flutter.plugin.editing.l(35, 0);
                    } else if (z2 && i2 == 3) {
                        lVar3 = new io.flutter.plugin.editing.l(15, 0);
                    } else if (z2 && i2 == 2) {
                        lVar3 = new io.flutter.plugin.editing.l(23, 0);
                    } else {
                        if (cause instanceof E.t) {
                            i9 = 13;
                            lVar2 = new io.flutter.plugin.editing.l(13, p044r.w.v(((E.t) cause).m));
                        } else {
                            i9 = 13;
                            if (cause instanceof E.p) {
                                lVar = new io.flutter.plugin.editing.l(14, ((E.p) cause).f528j);
                            } else if (cause instanceof OutOfMemoryError) {
                                lVar = new io.flutter.plugin.editing.l(14, 0);
                            } else if (cause instanceof p055x.j) {
                                lVar2 = new io.flutter.plugin.editing.l(17, ((p055x.j) cause).f5492j);
                            } else if (cause instanceof p055x.k) {
                                lVar2 = new io.flutter.plugin.editing.l(18, ((p055x.k) cause).f5494j);
                            } else if (cause instanceof MediaCodec.CryptoException) {
                                int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                                switch (p044r.w.u(errorCode)) {
                                    case 6002:
                                        break;
                                    case 6003:
                                        i22 = 28;
                                        break;
                                    case 6004:
                                        i22 = 25;
                                        break;
                                    case 6005:
                                        i22 = 26;
                                        break;
                                    default:
                                        i22 = 27;
                                        break;
                                }
                                lVar2 = new io.flutter.plugin.editing.l(i22, errorCode);
                            } else {
                                lVar = new io.flutter.plugin.editing.l(22, 0);
                            }
                        }
                        lVar = lVar2;
                    }
                    lVar = lVar3;
                    i9 = 13;
                } else if (cause instanceof p048t.u) {
                    i3 = 5;
                    lVar = new io.flutter.plugin.editing.l(5, ((p048t.u) cause).m);
                } else {
                    i3 = 5;
                    if ((cause instanceof p048t.t) || (cause instanceof p037o.D)) {
                        lVar = new io.flutter.plugin.editing.l(z7 ? 10 : 11, 0);
                        i7 = 4;
                        i5 = 7;
                        i6 = 6;
                        i4 = 8;
                        i9 = 13;
                        i8 = 9;
                    } else {
                        boolean z8 = cause instanceof p048t.s;
                        if (z8 || (cause instanceof p048t.A)) {
                            i10 = 9;
                            if (p044r.n.c(context).d() == 1) {
                                lVar = new io.flutter.plugin.editing.l(3, 0);
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    lVar = new io.flutter.plugin.editing.l(6, 0);
                                    i8 = 9;
                                    i6 = 6;
                                    i9 = 13;
                                    i4 = 8;
                                    i5 = 7;
                                } else if (cause2 instanceof SocketTimeoutException) {
                                    lVar = new io.flutter.plugin.editing.l(7, 0);
                                    i8 = 9;
                                    i5 = 7;
                                    i6 = 6;
                                    i9 = 13;
                                    i4 = 8;
                                } else if (z8 && ((p048t.s) cause).f4842l == 1) {
                                    lVar = new io.flutter.plugin.editing.l(4, 0);
                                    i8 = 9;
                                    i7 = 4;
                                    i5 = 7;
                                    i6 = 6;
                                    i9 = 13;
                                    i4 = 8;
                                } else {
                                    lVar = new io.flutter.plugin.editing.l(8, 0);
                                    i8 = 9;
                                    i7 = 4;
                                    i5 = 7;
                                    i6 = 6;
                                    i4 = 8;
                                    i9 = 13;
                                }
                                i7 = 4;
                            }
                        } else if (i21 == 1002) {
                            lVar = new io.flutter.plugin.editing.l(21, 0);
                        } else if (cause instanceof A.d) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                int iV = p044r.w.v(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                switch (p044r.w.u(iV)) {
                                    case 6002:
                                        i11 = 24;
                                        break;
                                    case 6003:
                                        i11 = 28;
                                        break;
                                    case 6004:
                                        i11 = 25;
                                        break;
                                    case 6005:
                                        i11 = 26;
                                        break;
                                    default:
                                        i11 = 27;
                                        break;
                                }
                                lVar = new io.flutter.plugin.editing.l(i11, iV);
                            } else if (p044r.w.f4543a >= 23 && (cause3 instanceof MediaDrmResetException)) {
                                lVar = new io.flutter.plugin.editing.l(27, 0);
                            } else if (cause3 instanceof NotProvisionedException) {
                                lVar = new io.flutter.plugin.editing.l(24, 0);
                            } else if (cause3 instanceof DeniedByServerException) {
                                lVar = new io.flutter.plugin.editing.l(29, 0);
                            } else if (cause3 instanceof A.l) {
                                lVar = new io.flutter.plugin.editing.l(23, 0);
                            } else {
                                lVar = cause3 instanceof A.a ? new io.flutter.plugin.editing.l(28, 0) : new io.flutter.plugin.editing.l(30, 0);
                            }
                        } else if ((cause instanceof p048t.p) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            lVar = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new io.flutter.plugin.editing.l(32, 0) : new io.flutter.plugin.editing.l(31, 0);
                        } else {
                            i10 = 9;
                            lVar = new io.flutter.plugin.editing.l(9, 0);
                        }
                        i8 = i10;
                        i9 = 13;
                        i4 = 8;
                        i5 = 7;
                        i6 = 6;
                        i7 = 4;
                    }
                }
                hVar2.f5347c.reportPlaybackErrorEvent(w.f.e().setTimeSinceCreatedMillis(jElapsedRealtime - hVar2.f5348d).setErrorCode(lVar.f3110a).setSubErrorCode(lVar.f3111b).setException(e2).build());
                hVar2.f5344A = true;
                hVar2.f5357n = null;
            }
            i9 = 13;
            i4 = 8;
            i5 = 7;
            i6 = 6;
            i7 = 4;
            i8 = 9;
            hVar2.f5347c.reportPlaybackErrorEvent(w.f.e().setTimeSinceCreatedMillis(jElapsedRealtime - hVar2.f5348d).setErrorCode(lVar.f3110a).setSubErrorCode(lVar.f3111b).setException(e2).build());
            hVar2.f5344A = true;
            hVar2.f5357n = null;
        }
        if (c0134l.f4077a.get(2)) {
            p052v.D d3 = (p052v.D) j2;
            d3.D();
            p037o.V v2 = d3.f4956b0.f5142i.f1780d;
            boolean zA = v2.a(2);
            boolean zA2 = v2.a(1);
            i12 = 3;
            boolean zA3 = v2.a(3);
            if (zA || zA2 || zA3) {
                if (zA) {
                    c0136n = null;
                } else {
                    C0136n c0136n2 = hVar2.f5361r;
                    int i23 = p044r.w.f4543a;
                    c0136n = null;
                    if (!Objects.equals(c0136n2, null)) {
                        int i24 = hVar2.f5361r == null ? 1 : 0;
                        hVar2.f5361r = null;
                        hVar2.e(1, jElapsedRealtime, null, i24);
                    }
                }
                if (!zA2) {
                    C0136n c0136n3 = hVar2.f5362s;
                    int i25 = p044r.w.f4543a;
                    if (!Objects.equals(c0136n3, c0136n)) {
                        int i26 = hVar2.f5362s == null ? 1 : 0;
                        hVar2.f5362s = c0136n;
                        hVar2.e(0, jElapsedRealtime, c0136n, i26);
                    }
                }
                if (!zA3) {
                    C0136n c0136n4 = hVar2.f5363t;
                    int i27 = p044r.w.f4543a;
                    if (!Objects.equals(c0136n4, c0136n)) {
                        int i28 = hVar2.f5363t == null ? 1 : 0;
                        hVar2.f5363t = c0136n;
                        hVar2.e(2, jElapsedRealtime, c0136n, i28);
                    }
                }
                pVar = c0136n;
            } else {
                i12 = 3;
                i7 = i7;
                pVar = 0;
            }
        } else {
            i7 = i7;
            pVar = 0;
            i12 = 3;
        }
        if (hVar2.a(hVar2.f5358o)) {
            H.p pVar2 = hVar2.f5358o;
            C0136n c0136n5 = (C0136n) pVar2.f803k;
            if (c0136n5.f4147v != -1) {
                int i29 = pVar2.f802j;
                C0136n c0136n6 = hVar2.f5361r;
                int i30 = p044r.w.f4543a;
                if (!Objects.equals(c0136n6, c0136n5)) {
                    int i31 = (hVar2.f5361r == null && i29 == 0) ? 1 : i29;
                    hVar2.f5361r = c0136n5;
                    hVar2.e(1, jElapsedRealtime, c0136n5, i31);
                }
                hVar2.f5358o = pVar;
            }
        }
        if (hVar2.a(hVar2.f5359p)) {
            H.p pVar3 = hVar2.f5359p;
            C0136n c0136n7 = (C0136n) pVar3.f803k;
            int i32 = pVar3.f802j;
            C0136n c0136n8 = hVar2.f5362s;
            int i33 = p044r.w.f4543a;
            if (!Objects.equals(c0136n8, c0136n7)) {
                int i34 = (hVar2.f5362s == null && i32 == 0) ? 1 : i32;
                hVar2.f5362s = c0136n7;
                hVar2.e(0, jElapsedRealtime, c0136n7, i34);
            }
            hVar2.f5359p = pVar;
        }
        if (hVar2.a(hVar2.f5360q)) {
            H.p pVar4 = hVar2.f5360q;
            C0136n c0136n9 = (C0136n) pVar4.f803k;
            int i35 = pVar4.f802j;
            C0136n c0136n10 = hVar2.f5363t;
            int i36 = p044r.w.f4543a;
            if (!Objects.equals(c0136n10, c0136n9)) {
                int i37 = (hVar2.f5363t == null && i35 == 0) ? 1 : i35;
                hVar2.f5363t = c0136n9;
                hVar2.e(2, jElapsedRealtime, c0136n9, i37);
            }
            hVar2.f5360q = pVar;
        }
        switch (p044r.n.c(hVar2.f5345a).d()) {
            case 0:
                i13 = 0;
                break;
            case 1:
                i13 = i8;
                break;
            case 2:
                i13 = 2;
                break;
            case 3:
                i13 = i7;
                break;
            case 4:
                i13 = i3;
                break;
            case 5:
                i13 = i6;
                break;
            case 6:
            case 8:
            default:
                i13 = 1;
                break;
            case 7:
                i13 = i12;
                break;
            case 9:
                i13 = i4;
                break;
            case 10:
                i13 = i5;
                break;
        }
        if (i13 != hVar2.m) {
            hVar2.m = i13;
            hVar2.f5347c.reportNetworkEvent(w.f.a().setNetworkType(i13).setTimeSinceCreatedMillis(jElapsedRealtime - hVar2.f5348d).build());
        }
        p052v.D d4 = (p052v.D) j2;
        d4.D();
        if (d4.f4956b0.f5138e != 2) {
            z3 = false;
            hVar2.f5364u = false;
        } else {
            z3 = false;
        }
        d4.D();
        if (d4.f4956b0.f5139f == null) {
            hVar2.f5366w = z3;
            i14 = 10;
        } else {
            i14 = 10;
            if (c0134l.f4077a.get(10)) {
                hVar2.f5366w = true;
            }
        }
        d4.D();
        int i38 = d4.f4956b0.f5138e;
        if (!hVar2.f5364u) {
            if (!hVar2.f5366w) {
                if (i38 == i7) {
                    i9 = 11;
                } else {
                    i9 = 12;
                    if (i38 == 2) {
                        int i39 = hVar2.f5356l;
                        if (i39 == 0 || i39 == 2 || i39 == 12) {
                            i9 = 2;
                        } else if (d4.o()) {
                            d4.D();
                            i9 = d4.f4956b0.f5146n != 0 ? i14 : i6;
                        } else {
                            i9 = i5;
                        }
                    } else if (i38 != i12) {
                        z4 = true;
                        if (i38 != 1 || hVar2.f5356l == 0) {
                            i9 = hVar2.f5356l;
                        }
                    } else if (d4.o()) {
                        d4.D();
                        i9 = d4.f4956b0.f5146n != 0 ? i8 : i12;
                    } else {
                        i9 = i7;
                    }
                }
            }
            if (hVar2.f5356l != i9) {
                hVar2.f5356l = i9;
                hVar2.f5344A = z4;
                hVar2.f5347c.reportPlaybackStateEvent(w.f.m().setState(hVar2.f5356l).setTimeSinceCreatedMillis(jElapsedRealtime - hVar2.f5348d).build());
            }
            if (c0134l.f4077a.get(1028)) {
                eVar = hVar2.f5346b;
                w.a aVar4 = (w.a) sparseArray2.get(1028);
                aVar4.getClass();
                synchronized (eVar) {
                    try {
                        str = eVar.f5342f;
                        if (str != null) {
                            w.d dVar4 = (w.d) eVar.f5339c.get(str);
                            dVar4.getClass();
                            eVar.a(dVar4);
                        }
                        it = eVar.f5339c.values().iterator();
                        while (it.hasNext()) {
                            dVar = (w.d) it.next();
                            it.remove();
                            if (!dVar.f5332e && (hVar = eVar.f5340d) != null) {
                                hVar.d(aVar4, dVar.f5328a);
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        }
        i9 = i3;
        z4 = true;
        if (hVar2.f5356l != i9) {
            hVar2.f5356l = i9;
            hVar2.f5344A = z4;
            hVar2.f5347c.reportPlaybackStateEvent(w.f.m().setState(hVar2.f5356l).setTimeSinceCreatedMillis(jElapsedRealtime - hVar2.f5348d).build());
        }
        if (c0134l.f4077a.get(1028)) {
            eVar = hVar2.f5346b;
            w.a aVar5 = (w.a) sparseArray2.get(1028);
            aVar5.getClass();
            synchronized (eVar) {
                str = eVar.f5342f;
                if (str != null) {
                    w.d dVar5 = (w.d) eVar.f5339c.get(str);
                    dVar5.getClass();
                    eVar.a(dVar5);
                }
                it = eVar.f5339c.values().iterator();
                while (it.hasNext()) {
                    dVar = (w.d) it.next();
                    it.remove();
                    if (!dVar.f5332e) {
                    }
                }
            }
        }
    }

    @Override // p044r.c
    public void accept(Object obj) {
        A.f fVar = (A.f) this.f1189k;
        ((I) obj).B(fVar.f4a, fVar.f5b, (I.g) this.f1190l);
    }

    @Override // p044r.g
    public void b(Object obj) {
        w.a aVar = (w.a) this.f1189k;
        I.g gVar = (I.g) this.f1190l;
        w.h hVar = (w.h) obj;
        hVar.getClass();
        C c2 = aVar.f5311d;
        if (c2 == null) {
            return;
        }
        C0136n c0136n = (C0136n) gVar.f951f;
        c0136n.getClass();
        int i2 = gVar.f948c;
        w.e eVar = hVar.f5346b;
        p037o.O o2 = aVar.f5309b;
        c2.getClass();
        H.p pVar = new H.p(c0136n, i2, eVar.c(o2, c2));
        int i3 = gVar.f947b;
        if (i3 != 0) {
            if (i3 == 1) {
                hVar.f5359p = pVar;
                return;
            } else if (i3 != 2) {
                if (i3 != 3) {
                    return;
                }
                hVar.f5360q = pVar;
                return;
            }
        }
        hVar.f5358o = pVar;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006e  */
    @Override // O.o
    public S0.Z e(int i2, p037o.P p2, int[] iArr) {
        int i3;
        int i4;
        int i5;
        int i6;
        p037o.P p3 = p2;
        switch (this.f1188j) {
            case 1:
                O.j jVar = (O.j) this.f1189k;
                int i7 = ((int[]) this.f1190l)[i2];
                int i8 = jVar.f4019e;
                int i9 = jVar.f4020f;
                boolean z2 = jVar.f4021g;
                if (i8 == Integer.MAX_VALUE || i9 == Integer.MAX_VALUE) {
                    i3 = Integer.MAX_VALUE;
                } else {
                    int i10 = Integer.MAX_VALUE;
                    for (int i11 = 0; i11 < p3.f3993a; i11++) {
                        C0136n c0136n = p3.f3996d[i11];
                        int i12 = c0136n.f4146u;
                        int i13 = c0136n.f4147v;
                        if (i12 > 0 && i13 > 0) {
                            if (!z2) {
                                i5 = i8;
                                i6 = i9;
                            } else if ((i12 > i13) != (i8 > i9)) {
                                i6 = i8;
                                i5 = i9;
                            } else {
                                i5 = i8;
                                i6 = i9;
                            }
                            int i14 = i12 * i6;
                            int i15 = i13 * i5;
                            Point point = i14 >= i15 ? new Point(i5, p044r.w.f(i15, i12)) : new Point(p044r.w.f(i14, i13), i6);
                            int i16 = c0136n.f4146u;
                            int i17 = i16 * i13;
                            if (i16 >= ((int) (point.x * 0.98f)) && i13 >= ((int) (point.y * 0.98f)) && i17 < i10) {
                                i10 = i17;
                            }
                        }
                    }
                    i3 = i10;
                }
                S0.F fI = S0.I.i();
                int i18 = 0;
                while (i18 < p3.f3993a) {
                    C0136n c0136n2 = p3.f3996d[i18];
                    int i19 = c0136n2.f4146u;
                    int i20 = (i19 == -1 || (i4 = c0136n2.f4147v) == -1) ? -1 : i19 * i4;
                    fI.a(new O.q(i2, p3, i18, jVar, iArr[i18], i7, i3 == Integer.MAX_VALUE || (i20 != -1 && i20 <= i3)));
                    i18++;
                    p3 = p2;
                }
                return fI.f();
            default:
                O.j jVar2 = (O.j) this.f1189k;
                String str = (String) this.f1190l;
                S0.F fI2 = S0.I.i();
                for (int i21 = 0; i21 < p3.f3993a; i21++) {
                    fI2.a(new O.n(i2, p3, i21, jVar2, iArr[i21], str));
                }
                return fI2.f();
        }
    }
}
