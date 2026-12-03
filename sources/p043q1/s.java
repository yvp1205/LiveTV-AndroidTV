package p043q1;

import C.p;
import E.w;
import L.F;
import T.L;
import Z.d;
import android.content.Context;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.Surface;
import io.flutter.embedding.engine.renderer.j;
import io.flutter.plugin.platform.n;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import p015f1.c;
import p021h1.a;
import p021h1.b;
import p031l1.f;
import p031l1.i;
import p031l1.m;
import p052v.D;
import r1.e;

/* JADX INFO: loaded from: classes.dex */
public class s implements b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public r f4487k;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LongSparseArray f4486j = new LongSparseArray();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final L f4488l = new L();
    public long m = 1;

    public static void e(f fVar, final s sVar) {
        f fVar2 = f.f4462d;
        p pVar = new p(fVar, "dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.initialize", (m) fVar2);
        if (sVar != null) {
            final int i2 = 0;
            pVar.w(new p031l1.b(sVar) { // from class: q1.d

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ s f4457k;

                {
                    this.f4457k = sVar;
                }

                @Override // p031l1.b
                public final void b(Object obj, C.d dVar) {
                    switch (i2) {
                        case 0:
                            s sVar2 = this.f4457k;
                            ArrayList arrayList = new ArrayList();
                            try {
                                LongSparseArray longSparseArray = sVar2.f4486j;
                                for (int i3 = 0; i3 < longSparseArray.size(); i3++) {
                                    ((o) longSparseArray.valueAt(i3)).b();
                                }
                                longSparseArray.clear();
                                arrayList.add(0, null);
                            } catch (Throwable th) {
                                arrayList = p012e1.d.O(th);
                            }
                            dVar.J(arrayList);
                            break;
                        case 1:
                            s sVar3 = this.f4457k;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                arrayList2.add(0, sVar3.a((e) ((ArrayList) obj).get(0)));
                            } catch (Throwable th2) {
                                arrayList2 = p012e1.d.O(th2);
                            }
                            dVar.J(arrayList2);
                            break;
                        case 2:
                            s sVar4 = this.f4457k;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, sVar4.b((e) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = p012e1.d.O(th3);
                            }
                            dVar.J(arrayList3);
                            break;
                        case 3:
                            s sVar5 = this.f4457k;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                sVar5.c((Long) ((ArrayList) obj).get(0));
                                arrayList4.add(0, null);
                            } catch (Throwable th4) {
                                arrayList4 = p012e1.d.O(th4);
                            }
                            dVar.J(arrayList4);
                            break;
                        case 4:
                            s sVar6 = this.f4457k;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                sVar6.f4488l.f2293a = ((Boolean) ((ArrayList) obj).get(0)).booleanValue();
                                arrayList5.add(0, null);
                            } catch (Throwable th5) {
                                arrayList5 = p012e1.d.O(th5);
                            }
                            dVar.J(arrayList5);
                            break;
                        default:
                            s sVar7 = this.f4457k;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, sVar7.d((String) arrayList7.get(0), (String) arrayList7.get(1)));
                            } catch (Throwable th6) {
                                arrayList6 = p012e1.d.O(th6);
                            }
                            dVar.J(arrayList6);
                            break;
                    }
                }
            });
        } else {
            pVar.w(null);
        }
        p pVar2 = new p(fVar, "dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.createForPlatformView", (m) fVar2);
        if (sVar != null) {
            final int i3 = 1;
            pVar2.w(new p031l1.b(sVar) { // from class: q1.d

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ s f4457k;

                {
                    this.f4457k = sVar;
                }

                @Override // p031l1.b
                public final void b(Object obj, C.d dVar) {
                    switch (i3) {
                        case 0:
                            s sVar2 = this.f4457k;
                            ArrayList arrayList = new ArrayList();
                            try {
                                LongSparseArray longSparseArray = sVar2.f4486j;
                                for (int i4 = 0; i4 < longSparseArray.size(); i4++) {
                                    ((o) longSparseArray.valueAt(i4)).b();
                                }
                                longSparseArray.clear();
                                arrayList.add(0, null);
                            } catch (Throwable th) {
                                arrayList = p012e1.d.O(th);
                            }
                            dVar.J(arrayList);
                            break;
                        case 1:
                            s sVar3 = this.f4457k;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                arrayList2.add(0, sVar3.a((e) ((ArrayList) obj).get(0)));
                            } catch (Throwable th2) {
                                arrayList2 = p012e1.d.O(th2);
                            }
                            dVar.J(arrayList2);
                            break;
                        case 2:
                            s sVar4 = this.f4457k;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, sVar4.b((e) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = p012e1.d.O(th3);
                            }
                            dVar.J(arrayList3);
                            break;
                        case 3:
                            s sVar5 = this.f4457k;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                sVar5.c((Long) ((ArrayList) obj).get(0));
                                arrayList4.add(0, null);
                            } catch (Throwable th4) {
                                arrayList4 = p012e1.d.O(th4);
                            }
                            dVar.J(arrayList4);
                            break;
                        case 4:
                            s sVar6 = this.f4457k;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                sVar6.f4488l.f2293a = ((Boolean) ((ArrayList) obj).get(0)).booleanValue();
                                arrayList5.add(0, null);
                            } catch (Throwable th5) {
                                arrayList5 = p012e1.d.O(th5);
                            }
                            dVar.J(arrayList5);
                            break;
                        default:
                            s sVar7 = this.f4457k;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, sVar7.d((String) arrayList7.get(0), (String) arrayList7.get(1)));
                            } catch (Throwable th6) {
                                arrayList6 = p012e1.d.O(th6);
                            }
                            dVar.J(arrayList6);
                            break;
                    }
                }
            });
        } else {
            pVar2.w(null);
        }
        p pVar3 = new p(fVar, "dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.createForTextureView", (m) fVar2);
        if (sVar != null) {
            final int i4 = 2;
            pVar3.w(new p031l1.b(sVar) { // from class: q1.d

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ s f4457k;

                {
                    this.f4457k = sVar;
                }

                @Override // p031l1.b
                public final void b(Object obj, C.d dVar) {
                    switch (i4) {
                        case 0:
                            s sVar2 = this.f4457k;
                            ArrayList arrayList = new ArrayList();
                            try {
                                LongSparseArray longSparseArray = sVar2.f4486j;
                                for (int i5 = 0; i5 < longSparseArray.size(); i5++) {
                                    ((o) longSparseArray.valueAt(i5)).b();
                                }
                                longSparseArray.clear();
                                arrayList.add(0, null);
                            } catch (Throwable th) {
                                arrayList = p012e1.d.O(th);
                            }
                            dVar.J(arrayList);
                            break;
                        case 1:
                            s sVar3 = this.f4457k;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                arrayList2.add(0, sVar3.a((e) ((ArrayList) obj).get(0)));
                            } catch (Throwable th2) {
                                arrayList2 = p012e1.d.O(th2);
                            }
                            dVar.J(arrayList2);
                            break;
                        case 2:
                            s sVar4 = this.f4457k;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, sVar4.b((e) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = p012e1.d.O(th3);
                            }
                            dVar.J(arrayList3);
                            break;
                        case 3:
                            s sVar5 = this.f4457k;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                sVar5.c((Long) ((ArrayList) obj).get(0));
                                arrayList4.add(0, null);
                            } catch (Throwable th4) {
                                arrayList4 = p012e1.d.O(th4);
                            }
                            dVar.J(arrayList4);
                            break;
                        case 4:
                            s sVar6 = this.f4457k;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                sVar6.f4488l.f2293a = ((Boolean) ((ArrayList) obj).get(0)).booleanValue();
                                arrayList5.add(0, null);
                            } catch (Throwable th5) {
                                arrayList5 = p012e1.d.O(th5);
                            }
                            dVar.J(arrayList5);
                            break;
                        default:
                            s sVar7 = this.f4457k;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, sVar7.d((String) arrayList7.get(0), (String) arrayList7.get(1)));
                            } catch (Throwable th6) {
                                arrayList6 = p012e1.d.O(th6);
                            }
                            dVar.J(arrayList6);
                            break;
                    }
                }
            });
        } else {
            pVar3.w(null);
        }
        p pVar4 = new p(fVar, "dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.dispose", (m) fVar2);
        if (sVar != null) {
            final int i5 = 3;
            pVar4.w(new p031l1.b(sVar) { // from class: q1.d

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ s f4457k;

                {
                    this.f4457k = sVar;
                }

                @Override // p031l1.b
                public final void b(Object obj, C.d dVar) {
                    switch (i5) {
                        case 0:
                            s sVar2 = this.f4457k;
                            ArrayList arrayList = new ArrayList();
                            try {
                                LongSparseArray longSparseArray = sVar2.f4486j;
                                for (int i6 = 0; i6 < longSparseArray.size(); i6++) {
                                    ((o) longSparseArray.valueAt(i6)).b();
                                }
                                longSparseArray.clear();
                                arrayList.add(0, null);
                            } catch (Throwable th) {
                                arrayList = p012e1.d.O(th);
                            }
                            dVar.J(arrayList);
                            break;
                        case 1:
                            s sVar3 = this.f4457k;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                arrayList2.add(0, sVar3.a((e) ((ArrayList) obj).get(0)));
                            } catch (Throwable th2) {
                                arrayList2 = p012e1.d.O(th2);
                            }
                            dVar.J(arrayList2);
                            break;
                        case 2:
                            s sVar4 = this.f4457k;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, sVar4.b((e) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = p012e1.d.O(th3);
                            }
                            dVar.J(arrayList3);
                            break;
                        case 3:
                            s sVar5 = this.f4457k;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                sVar5.c((Long) ((ArrayList) obj).get(0));
                                arrayList4.add(0, null);
                            } catch (Throwable th4) {
                                arrayList4 = p012e1.d.O(th4);
                            }
                            dVar.J(arrayList4);
                            break;
                        case 4:
                            s sVar6 = this.f4457k;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                sVar6.f4488l.f2293a = ((Boolean) ((ArrayList) obj).get(0)).booleanValue();
                                arrayList5.add(0, null);
                            } catch (Throwable th5) {
                                arrayList5 = p012e1.d.O(th5);
                            }
                            dVar.J(arrayList5);
                            break;
                        default:
                            s sVar7 = this.f4457k;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, sVar7.d((String) arrayList7.get(0), (String) arrayList7.get(1)));
                            } catch (Throwable th6) {
                                arrayList6 = p012e1.d.O(th6);
                            }
                            dVar.J(arrayList6);
                            break;
                    }
                }
            });
        } else {
            pVar4.w(null);
        }
        p pVar5 = new p(fVar, "dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.setMixWithOthers", (m) fVar2);
        if (sVar != null) {
            final int i6 = 4;
            pVar5.w(new p031l1.b(sVar) { // from class: q1.d

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ s f4457k;

                {
                    this.f4457k = sVar;
                }

                @Override // p031l1.b
                public final void b(Object obj, C.d dVar) {
                    switch (i6) {
                        case 0:
                            s sVar2 = this.f4457k;
                            ArrayList arrayList = new ArrayList();
                            try {
                                LongSparseArray longSparseArray = sVar2.f4486j;
                                for (int i7 = 0; i7 < longSparseArray.size(); i7++) {
                                    ((o) longSparseArray.valueAt(i7)).b();
                                }
                                longSparseArray.clear();
                                arrayList.add(0, null);
                            } catch (Throwable th) {
                                arrayList = p012e1.d.O(th);
                            }
                            dVar.J(arrayList);
                            break;
                        case 1:
                            s sVar3 = this.f4457k;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                arrayList2.add(0, sVar3.a((e) ((ArrayList) obj).get(0)));
                            } catch (Throwable th2) {
                                arrayList2 = p012e1.d.O(th2);
                            }
                            dVar.J(arrayList2);
                            break;
                        case 2:
                            s sVar4 = this.f4457k;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, sVar4.b((e) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = p012e1.d.O(th3);
                            }
                            dVar.J(arrayList3);
                            break;
                        case 3:
                            s sVar5 = this.f4457k;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                sVar5.c((Long) ((ArrayList) obj).get(0));
                                arrayList4.add(0, null);
                            } catch (Throwable th4) {
                                arrayList4 = p012e1.d.O(th4);
                            }
                            dVar.J(arrayList4);
                            break;
                        case 4:
                            s sVar6 = this.f4457k;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                sVar6.f4488l.f2293a = ((Boolean) ((ArrayList) obj).get(0)).booleanValue();
                                arrayList5.add(0, null);
                            } catch (Throwable th5) {
                                arrayList5 = p012e1.d.O(th5);
                            }
                            dVar.J(arrayList5);
                            break;
                        default:
                            s sVar7 = this.f4457k;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, sVar7.d((String) arrayList7.get(0), (String) arrayList7.get(1)));
                            } catch (Throwable th6) {
                                arrayList6 = p012e1.d.O(th6);
                            }
                            dVar.J(arrayList6);
                            break;
                    }
                }
            });
        } else {
            pVar5.w(null);
        }
        p pVar6 = new p(fVar, "dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.getLookupKeyForAsset", (m) fVar2);
        if (sVar == null) {
            pVar6.w(null);
        } else {
            final int i7 = 5;
            pVar6.w(new p031l1.b(sVar) { // from class: q1.d

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ s f4457k;

                {
                    this.f4457k = sVar;
                }

                @Override // p031l1.b
                public final void b(Object obj, C.d dVar) {
                    switch (i7) {
                        case 0:
                            s sVar2 = this.f4457k;
                            ArrayList arrayList = new ArrayList();
                            try {
                                LongSparseArray longSparseArray = sVar2.f4486j;
                                for (int i8 = 0; i8 < longSparseArray.size(); i8++) {
                                    ((o) longSparseArray.valueAt(i8)).b();
                                }
                                longSparseArray.clear();
                                arrayList.add(0, null);
                            } catch (Throwable th) {
                                arrayList = p012e1.d.O(th);
                            }
                            dVar.J(arrayList);
                            break;
                        case 1:
                            s sVar3 = this.f4457k;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                arrayList2.add(0, sVar3.a((e) ((ArrayList) obj).get(0)));
                            } catch (Throwable th2) {
                                arrayList2 = p012e1.d.O(th2);
                            }
                            dVar.J(arrayList2);
                            break;
                        case 2:
                            s sVar4 = this.f4457k;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, sVar4.b((e) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = p012e1.d.O(th3);
                            }
                            dVar.J(arrayList3);
                            break;
                        case 3:
                            s sVar5 = this.f4457k;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                sVar5.c((Long) ((ArrayList) obj).get(0));
                                arrayList4.add(0, null);
                            } catch (Throwable th4) {
                                arrayList4 = p012e1.d.O(th4);
                            }
                            dVar.J(arrayList4);
                            break;
                        case 4:
                            s sVar6 = this.f4457k;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                sVar6.f4488l.f2293a = ((Boolean) ((ArrayList) obj).get(0)).booleanValue();
                                arrayList5.add(0, null);
                            } catch (Throwable th5) {
                                arrayList5 = p012e1.d.O(th5);
                            }
                            dVar.J(arrayList5);
                            break;
                        default:
                            s sVar7 = this.f4457k;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, sVar7.d((String) arrayList7.get(0), (String) arrayList7.get(1)));
                            } catch (Throwable th6) {
                                arrayList6 = p012e1.d.O(th6);
                            }
                            dVar.J(arrayList6);
                            break;
                    }
                }
            });
        }
    }

    public static d f(e eVar) {
        String str = eVar.f4458a;
        if (str.startsWith("asset:")) {
            if (str.startsWith("asset:///")) {
                return new c(str, 0);
            }
            throw new IllegalArgumentException("assetUrl must start with 'asset:///'");
        }
        if (str.startsWith("rtsp:")) {
            if (str.startsWith("rtsp://")) {
                return new c(str, 1);
            }
            throw new IllegalArgumentException("rtspUrl must start with 'rtsp://'");
        }
        g gVar = eVar.f4459b;
        int i2 = 1;
        if (gVar != null) {
            int iOrdinal = gVar.ordinal();
            if (iOrdinal == 0) {
                i2 = 3;
            } else if (iOrdinal == 1) {
                i2 = 4;
            } else if (iOrdinal == 2) {
                i2 = 2;
            }
        }
        return new b(str, i2, new HashMap(eVar.f4460c), eVar.f4461d);
    }

    public final Long a(e eVar) {
        d dVarF = f(eVar);
        long j2 = this.m;
        this.m = 1 + j2;
        r rVar = this.f4487k;
        Context context = (Context) rVar.f4482j;
        i iVar = new i((f) rVar.f4483k, "flutter.io/videoPlayer/videoEvents" + j2);
        n nVar = new n();
        iVar.f3657a.e(iVar.f3658b, new p(iVar, new p(nVar)));
        e eVar2 = new e(new p(nVar), dVarF.a(), this.f4488l, null, new r1.d(context, dVarF, 0));
        f fVar = (f) this.f4487k.f4483k;
        String string = Long.toString(j2);
        o.e(fVar, string, eVar2);
        eVar2.f4478c = new F(3, fVar, string);
        this.f4486j.put(j2, eVar2);
        return Long.valueOf(j2);
    }

    public final j b(e eVar) {
        d dVarF = f(eVar);
        long j2 = this.m;
        this.m = 1 + j2;
        j jVar = (j) this.f4487k.f4485n;
        jVar.getClass();
        TextureRegistry$SurfaceProducer textureRegistry$SurfaceProducerD = jVar.d(1);
        r rVar = this.f4487k;
        Context context = (Context) rVar.f4482j;
        i iVar = new i((f) rVar.f4483k, "flutter.io/videoPlayer/videoEvents" + j2);
        n nVar = new n();
        iVar.f3657a.e(iVar.f3658b, new p(iVar, new p(nVar)));
        s1.b bVar = new s1.b(new p(nVar), dVarF.a(), this.f4488l, textureRegistry$SurfaceProducerD, new r1.d(context, dVarF, 1));
        bVar.f4770e = true;
        textureRegistry$SurfaceProducerD.setCallback(bVar);
        Surface surface = textureRegistry$SurfaceProducerD.getSurface();
        ((D) bVar.f4479d).y(surface);
        bVar.f4770e = surface == null;
        f fVar = (f) this.f4487k.f4483k;
        String string = Long.toString(j2);
        o.e(fVar, string, bVar);
        bVar.f4478c = new F(3, fVar, string);
        this.f4486j.put(j2, bVar);
        Long lValueOf = Long.valueOf(j2);
        Long lValueOf2 = Long.valueOf(textureRegistry$SurfaceProducerD.id());
        j jVar2 = new j();
        jVar2.f4468a = lValueOf;
        jVar2.f4469b = lValueOf2;
        return jVar2;
    }

    public final void c(Long l2) {
        long jLongValue = l2.longValue();
        LongSparseArray longSparseArray = this.f4486j;
        o oVar = (o) longSparseArray.get(jLongValue);
        if (oVar != null) {
            oVar.b();
            longSparseArray.remove(l2.longValue());
            return;
        }
        String str = "No player found with playerId <" + jLongValue + ">";
        if (longSparseArray.size() == 0) {
            str = str + " and no active players created by the plugin.";
        }
        throw new IllegalStateException(str);
    }

    public final String d(String str, String str2) {
        if (str2 == null) {
            return ((String) ((q) this.f4487k.f4484l).f4481a.f2928e.f338j) + File.separator + str;
        }
        c cVar = ((q) this.f4487k.m).f4481a;
        StringBuilder sb = new StringBuilder("packages");
        String str3 = File.separator;
        sb.append(str3);
        sb.append(str2);
        sb.append(str3);
        sb.append(str);
        return ((String) cVar.f2928e.f338j) + str3 + sb.toString();
    }

    @Override // p021h1.b
    public final void onAttachedToEngine(a aVar) {
        C.d dVarX = C.d.X();
        Context context = aVar.f2995a;
        f fVar = aVar.f2997c;
        c cVar = (c) dVarX.f275k;
        this.f4487k = new r(context, fVar, new q(cVar), new q(cVar), aVar.f2998d);
        e(fVar, this);
        n nVar = aVar.f2999e;
        LongSparseArray longSparseArray = this.f4486j;
        Objects.requireNonNull(longSparseArray);
        r1.b bVar = new r1.b(new w(longSparseArray, 10));
        HashMap map = (HashMap) nVar.f3172k;
        if (map.containsKey("plugins.flutter.dev/video_player_android")) {
            return;
        }
        map.put("plugins.flutter.dev/video_player_android", bVar);
    }

    @Override // p021h1.b
    public final void onDetachedFromEngine(a aVar) {
        if (this.f4487k == null) {
            Log.wtf("VideoPlayerPlugin", "Detached from the engine before registering to it.");
        }
        r rVar = this.f4487k;
        f fVar = aVar.f2997c;
        rVar.getClass();
        e(fVar, null);
        this.f4487k = null;
        int i2 = 0;
        while (true) {
            LongSparseArray longSparseArray = this.f4486j;
            if (i2 >= longSparseArray.size()) {
                longSparseArray.clear();
                return;
            } else {
                ((o) longSparseArray.valueAt(i2)).b();
                i2++;
            }
        }
    }
}
