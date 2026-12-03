package p043q1;

import B.r;
import B.z;
import C.p;
import L.AbstractC0045a;
import L.B;
import L.C0059o;
import L.F;
import L.f0;
import M1.m;
import O.l;
import P.h;
import S0.I;
import S0.Z;
import T.L;
import android.content.Context;
import android.view.Surface;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import p031l1.b;
import p031l1.f;
import p037o.AbstractC0145x;
import p037o.C0125c;
import p037o.C0144w;
import p037o.H;
import p044r.g;
import p044r.j;
import p044r.k;
import p044r.s;
import p044r.w;
import p052v.C;
import p052v.C0153e;
import p052v.C0162n;
import p052v.C0167t;
import p052v.C0170w;
import p052v.D;
import p052v.InterfaceC0164p;
import p052v.J;
import p052v.b0;
import r1.d;
import w.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f4476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextureRegistry$SurfaceProducer f4477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public F f4478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC0164p f4479d;

    public o(p pVar, C0144w c0144w, L l2, TextureRegistry$SurfaceProducer textureRegistry$SurfaceProducer, d dVar) {
        D d2;
        this.f4476a = pVar;
        this.f4477b = textureRegistry$SurfaceProducer;
        int i2 = 1;
        switch (dVar.f4647a) {
            case 0:
                Context context = dVar.f4648b;
                Z.d dVar2 = dVar.f4649c;
                C0162n c0162n = new C0162n(context);
                B b2 = dVar2.b(context);
                k.g(!c0162n.f5274q);
                c0162n.f5262d = new C0059o(b2, i2);
                k.g(!c0162n.f5274q);
                c0162n.f5274q = true;
                int i3 = w.f4543a;
                d2 = new D(c0162n);
                break;
            default:
                Context context2 = dVar.f4648b;
                Z.d dVar3 = dVar.f4649c;
                C0162n c0162n2 = new C0162n(context2);
                B b3 = dVar3.b(context2);
                k.g(!c0162n2.f5274q);
                c0162n2.f5262d = new C0059o(b3, i2);
                k.g(!c0162n2.f5274q);
                c0162n2.f5274q = true;
                int i4 = w.f4543a;
                d2 = new D(c0162n2);
                break;
        }
        D d3 = d2;
        this.f4479d = d3;
        Z zN = I.n(c0144w);
        d3.D();
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < zN.m; i5++) {
            arrayList.add(d3.f4972q.c((C0144w) zN.get(i5)));
        }
        d3.D();
        d3.m(d3.f4956b0);
        d3.j();
        d3.f4933D++;
        ArrayList arrayList2 = d3.f4970o;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i6 = size - 1; i6 >= 0; i6--) {
                arrayList2.remove(i6);
            }
            f0 f0Var = d3.f4937H;
            int[] iArr = f0Var.f1362b;
            int[] iArr2 = new int[iArr.length - size];
            int i7 = 0;
            for (int i8 = 0; i8 < iArr.length; i8++) {
                int i9 = iArr[i8];
                if (i9 < 0 || i9 >= size) {
                    iArr2[i8 - i7] = i9 >= 0 ? i9 - size : i9;
                } else {
                    i7++;
                }
            }
            d3.f4937H = new f0(iArr2, new Random(f0Var.f1361a.nextLong()));
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            p052v.Z z2 = new p052v.Z((AbstractC0045a) arrayList.get(i10), d3.f4971p);
            arrayList3.add(z2);
            arrayList2.add(i10, new C(z2.f5114b, z2.f5113a));
        }
        d3.f4937H = d3.f4937H.a(arrayList3.size());
        p052v.f0 f0Var2 = new p052v.f0(arrayList2, d3.f4937H);
        boolean zP = f0Var2.p();
        int i11 = f0Var2.f5193d;
        if (!zP && -1 >= i11) {
            throw new m();
        }
        int iA = f0Var2.a(false);
        b0 b0VarR = d3.r(d3.f4956b0, f0Var2, d3.s(f0Var2, iA, -9223372036854775807L));
        int i12 = b0VarR.f5138e;
        if (iA != -1 && i12 != 1) {
            i12 = (f0Var2.p() || iA >= i11) ? 4 : 2;
        }
        b0 b0VarG = b0VarR.g(i12);
        d3.f4967k.f5038r.a(17, new p052v.F(arrayList3, d3.f4937H, iA, w.J(-9223372036854775807L))).b();
        d3.B(b0VarG, 0, (d3.f4956b0.f5135b.f1180a.equals(b0VarG.f5135b.f1180a) || d3.f4956b0.f5134a.p()) ? false : true, 4, d3.k(b0VarG), -1);
        ((D) this.f4479d).u();
        InterfaceC0164p interfaceC0164p = this.f4479d;
        ((D) interfaceC0164p).f4968l.a(a(interfaceC0164p, textureRegistry$SurfaceProducer));
        InterfaceC0164p interfaceC0164p2 = this.f4479d;
        boolean z3 = l2.f2293a;
        C0125c c0125c = new C0125c(3);
        D d4 = (D) interfaceC0164p2;
        C0153e c0153e = d4.f4980y;
        j jVar = d4.f4968l;
        d4.D();
        if (d4.f4953Y) {
            return;
        }
        if (!Objects.equals(d4.f4948S, c0125c)) {
            d4.f4948S = c0125c;
            d4.w(1, 3, c0125c);
            jVar.c(20, new E.w(c0125c, 14));
        }
        c0153e.b(!z3 ? c0125c : null);
        d4.f4964h.a(c0125c);
        boolean zO = d4.o();
        d4.D();
        int iD = c0153e.d(d4.f4956b0.f5138e, zO);
        d4.A(iD, iD == -1 ? 2 : 1, zO);
        jVar.b();
    }

    public static void e(f fVar, String str, final o oVar) {
        String strConcat = str.isEmpty() ? "" : ".".concat(str);
        String strI = z.i("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.setLooping", strConcat);
        f fVar2 = f.f4462d;
        p pVar = new p(fVar, strI, (p031l1.m) fVar2);
        if (oVar != null) {
            final int i2 = 0;
            pVar.w(new b(oVar) { // from class: q1.k

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ o f4471k;

                {
                    this.f4471k = oVar;
                }

                @Override // p031l1.b
                public final void b(Object obj, C.d dVar) {
                    switch (i2) {
                        case 0:
                            o oVar2 = this.f4471k;
                            ArrayList arrayList = new ArrayList();
                            try {
                                oVar2.c((Boolean) ((ArrayList) obj).get(0));
                                arrayList.add(0, null);
                            } catch (Throwable th) {
                                arrayList = p012e1.d.O(th);
                            }
                            dVar.J(arrayList);
                            break;
                        case 1:
                            o oVar3 = this.f4471k;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                oVar3.f((Double) ((ArrayList) obj).get(0));
                                arrayList2.add(0, null);
                            } catch (Throwable th2) {
                                arrayList2 = p012e1.d.O(th2);
                            }
                            dVar.J(arrayList2);
                            break;
                        case 2:
                            o oVar4 = this.f4471k;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                oVar4.d((Double) ((ArrayList) obj).get(0));
                                arrayList3.add(0, null);
                            } catch (Throwable th3) {
                                arrayList3 = p012e1.d.O(th3);
                            }
                            dVar.J(arrayList3);
                            break;
                        case 3:
                            o oVar5 = this.f4471k;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                Z.d dVar2 = (Z.d) oVar5.f4479d;
                                dVar2.getClass();
                                D d2 = (D) dVar2;
                                d2.D();
                                C0153e c0153e = d2.f4980y;
                                d2.D();
                                int iD = c0153e.d(d2.f4956b0.f5138e, true);
                                d2.A(iD, iD == -1 ? 2 : 1, true);
                                arrayList4.add(0, null);
                            } catch (Throwable th4) {
                                arrayList4 = p012e1.d.O(th4);
                            }
                            dVar.J(arrayList4);
                            break;
                        case 4:
                            o oVar6 = this.f4471k;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                Z.d dVar3 = (Z.d) oVar6.f4479d;
                                dVar3.getClass();
                                D d3 = (D) dVar3;
                                d3.D();
                                C0153e c0153e2 = d3.f4980y;
                                d3.D();
                                int iD2 = c0153e2.d(d3.f4956b0.f5138e, false);
                                d3.A(iD2, iD2 == -1 ? 2 : 1, false);
                                arrayList5.add(0, null);
                            } catch (Throwable th5) {
                                arrayList5 = p012e1.d.O(th5);
                            }
                            dVar.J(arrayList5);
                            break;
                        case 5:
                            o oVar7 = this.f4471k;
                            ArrayList arrayList6 = new ArrayList();
                            Long l2 = (Long) ((ArrayList) obj).get(0);
                            try {
                                Object obj2 = oVar7.f4479d;
                                long jLongValue = l2.longValue();
                                Z.d dVar4 = (Z.d) obj2;
                                dVar4.getClass();
                                dVar4.c(jLongValue, ((D) dVar4).i());
                                arrayList6.add(0, null);
                            } catch (Throwable th6) {
                                arrayList6 = p012e1.d.O(th6);
                            }
                            dVar.J(arrayList6);
                            break;
                        default:
                            o oVar8 = this.f4471k;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                InterfaceC0164p interfaceC0164p = oVar8.f4479d;
                                Long lValueOf = Long.valueOf(((D) interfaceC0164p).j());
                                Long lValueOf2 = Long.valueOf(((D) interfaceC0164p).e());
                                i iVar = new i();
                                iVar.f4466a = lValueOf;
                                iVar.f4467b = lValueOf2;
                                arrayList7.add(0, iVar);
                            } catch (Throwable th7) {
                                arrayList7 = p012e1.d.O(th7);
                            }
                            dVar.J(arrayList7);
                            break;
                    }
                }
            });
        } else {
            pVar.w(null);
        }
        p pVar2 = new p(fVar, z.i("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.setVolume", strConcat), (p031l1.m) fVar2);
        if (oVar != null) {
            final int i3 = 1;
            pVar2.w(new b(oVar) { // from class: q1.k

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ o f4471k;

                {
                    this.f4471k = oVar;
                }

                @Override // p031l1.b
                public final void b(Object obj, C.d dVar) {
                    switch (i3) {
                        case 0:
                            o oVar2 = this.f4471k;
                            ArrayList arrayList = new ArrayList();
                            try {
                                oVar2.c((Boolean) ((ArrayList) obj).get(0));
                                arrayList.add(0, null);
                            } catch (Throwable th) {
                                arrayList = p012e1.d.O(th);
                            }
                            dVar.J(arrayList);
                            break;
                        case 1:
                            o oVar3 = this.f4471k;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                oVar3.f((Double) ((ArrayList) obj).get(0));
                                arrayList2.add(0, null);
                            } catch (Throwable th2) {
                                arrayList2 = p012e1.d.O(th2);
                            }
                            dVar.J(arrayList2);
                            break;
                        case 2:
                            o oVar4 = this.f4471k;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                oVar4.d((Double) ((ArrayList) obj).get(0));
                                arrayList3.add(0, null);
                            } catch (Throwable th3) {
                                arrayList3 = p012e1.d.O(th3);
                            }
                            dVar.J(arrayList3);
                            break;
                        case 3:
                            o oVar5 = this.f4471k;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                Z.d dVar2 = (Z.d) oVar5.f4479d;
                                dVar2.getClass();
                                D d2 = (D) dVar2;
                                d2.D();
                                C0153e c0153e = d2.f4980y;
                                d2.D();
                                int iD = c0153e.d(d2.f4956b0.f5138e, true);
                                d2.A(iD, iD == -1 ? 2 : 1, true);
                                arrayList4.add(0, null);
                            } catch (Throwable th4) {
                                arrayList4 = p012e1.d.O(th4);
                            }
                            dVar.J(arrayList4);
                            break;
                        case 4:
                            o oVar6 = this.f4471k;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                Z.d dVar3 = (Z.d) oVar6.f4479d;
                                dVar3.getClass();
                                D d3 = (D) dVar3;
                                d3.D();
                                C0153e c0153e2 = d3.f4980y;
                                d3.D();
                                int iD2 = c0153e2.d(d3.f4956b0.f5138e, false);
                                d3.A(iD2, iD2 == -1 ? 2 : 1, false);
                                arrayList5.add(0, null);
                            } catch (Throwable th5) {
                                arrayList5 = p012e1.d.O(th5);
                            }
                            dVar.J(arrayList5);
                            break;
                        case 5:
                            o oVar7 = this.f4471k;
                            ArrayList arrayList6 = new ArrayList();
                            Long l2 = (Long) ((ArrayList) obj).get(0);
                            try {
                                Object obj2 = oVar7.f4479d;
                                long jLongValue = l2.longValue();
                                Z.d dVar4 = (Z.d) obj2;
                                dVar4.getClass();
                                dVar4.c(jLongValue, ((D) dVar4).i());
                                arrayList6.add(0, null);
                            } catch (Throwable th6) {
                                arrayList6 = p012e1.d.O(th6);
                            }
                            dVar.J(arrayList6);
                            break;
                        default:
                            o oVar8 = this.f4471k;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                InterfaceC0164p interfaceC0164p = oVar8.f4479d;
                                Long lValueOf = Long.valueOf(((D) interfaceC0164p).j());
                                Long lValueOf2 = Long.valueOf(((D) interfaceC0164p).e());
                                i iVar = new i();
                                iVar.f4466a = lValueOf;
                                iVar.f4467b = lValueOf2;
                                arrayList7.add(0, iVar);
                            } catch (Throwable th7) {
                                arrayList7 = p012e1.d.O(th7);
                            }
                            dVar.J(arrayList7);
                            break;
                    }
                }
            });
        } else {
            pVar2.w(null);
        }
        p pVar3 = new p(fVar, z.i("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.setPlaybackSpeed", strConcat), (p031l1.m) fVar2);
        if (oVar != null) {
            final int i4 = 2;
            pVar3.w(new b(oVar) { // from class: q1.k

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ o f4471k;

                {
                    this.f4471k = oVar;
                }

                @Override // p031l1.b
                public final void b(Object obj, C.d dVar) {
                    switch (i4) {
                        case 0:
                            o oVar2 = this.f4471k;
                            ArrayList arrayList = new ArrayList();
                            try {
                                oVar2.c((Boolean) ((ArrayList) obj).get(0));
                                arrayList.add(0, null);
                            } catch (Throwable th) {
                                arrayList = p012e1.d.O(th);
                            }
                            dVar.J(arrayList);
                            break;
                        case 1:
                            o oVar3 = this.f4471k;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                oVar3.f((Double) ((ArrayList) obj).get(0));
                                arrayList2.add(0, null);
                            } catch (Throwable th2) {
                                arrayList2 = p012e1.d.O(th2);
                            }
                            dVar.J(arrayList2);
                            break;
                        case 2:
                            o oVar4 = this.f4471k;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                oVar4.d((Double) ((ArrayList) obj).get(0));
                                arrayList3.add(0, null);
                            } catch (Throwable th3) {
                                arrayList3 = p012e1.d.O(th3);
                            }
                            dVar.J(arrayList3);
                            break;
                        case 3:
                            o oVar5 = this.f4471k;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                Z.d dVar2 = (Z.d) oVar5.f4479d;
                                dVar2.getClass();
                                D d2 = (D) dVar2;
                                d2.D();
                                C0153e c0153e = d2.f4980y;
                                d2.D();
                                int iD = c0153e.d(d2.f4956b0.f5138e, true);
                                d2.A(iD, iD == -1 ? 2 : 1, true);
                                arrayList4.add(0, null);
                            } catch (Throwable th4) {
                                arrayList4 = p012e1.d.O(th4);
                            }
                            dVar.J(arrayList4);
                            break;
                        case 4:
                            o oVar6 = this.f4471k;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                Z.d dVar3 = (Z.d) oVar6.f4479d;
                                dVar3.getClass();
                                D d3 = (D) dVar3;
                                d3.D();
                                C0153e c0153e2 = d3.f4980y;
                                d3.D();
                                int iD2 = c0153e2.d(d3.f4956b0.f5138e, false);
                                d3.A(iD2, iD2 == -1 ? 2 : 1, false);
                                arrayList5.add(0, null);
                            } catch (Throwable th5) {
                                arrayList5 = p012e1.d.O(th5);
                            }
                            dVar.J(arrayList5);
                            break;
                        case 5:
                            o oVar7 = this.f4471k;
                            ArrayList arrayList6 = new ArrayList();
                            Long l2 = (Long) ((ArrayList) obj).get(0);
                            try {
                                Object obj2 = oVar7.f4479d;
                                long jLongValue = l2.longValue();
                                Z.d dVar4 = (Z.d) obj2;
                                dVar4.getClass();
                                dVar4.c(jLongValue, ((D) dVar4).i());
                                arrayList6.add(0, null);
                            } catch (Throwable th6) {
                                arrayList6 = p012e1.d.O(th6);
                            }
                            dVar.J(arrayList6);
                            break;
                        default:
                            o oVar8 = this.f4471k;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                InterfaceC0164p interfaceC0164p = oVar8.f4479d;
                                Long lValueOf = Long.valueOf(((D) interfaceC0164p).j());
                                Long lValueOf2 = Long.valueOf(((D) interfaceC0164p).e());
                                i iVar = new i();
                                iVar.f4466a = lValueOf;
                                iVar.f4467b = lValueOf2;
                                arrayList7.add(0, iVar);
                            } catch (Throwable th7) {
                                arrayList7 = p012e1.d.O(th7);
                            }
                            dVar.J(arrayList7);
                            break;
                    }
                }
            });
        } else {
            pVar3.w(null);
        }
        p pVar4 = new p(fVar, z.i("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.play", strConcat), (p031l1.m) fVar2);
        if (oVar != null) {
            final int i5 = 3;
            pVar4.w(new b(oVar) { // from class: q1.k

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ o f4471k;

                {
                    this.f4471k = oVar;
                }

                @Override // p031l1.b
                public final void b(Object obj, C.d dVar) {
                    switch (i5) {
                        case 0:
                            o oVar2 = this.f4471k;
                            ArrayList arrayList = new ArrayList();
                            try {
                                oVar2.c((Boolean) ((ArrayList) obj).get(0));
                                arrayList.add(0, null);
                            } catch (Throwable th) {
                                arrayList = p012e1.d.O(th);
                            }
                            dVar.J(arrayList);
                            break;
                        case 1:
                            o oVar3 = this.f4471k;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                oVar3.f((Double) ((ArrayList) obj).get(0));
                                arrayList2.add(0, null);
                            } catch (Throwable th2) {
                                arrayList2 = p012e1.d.O(th2);
                            }
                            dVar.J(arrayList2);
                            break;
                        case 2:
                            o oVar4 = this.f4471k;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                oVar4.d((Double) ((ArrayList) obj).get(0));
                                arrayList3.add(0, null);
                            } catch (Throwable th3) {
                                arrayList3 = p012e1.d.O(th3);
                            }
                            dVar.J(arrayList3);
                            break;
                        case 3:
                            o oVar5 = this.f4471k;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                Z.d dVar2 = (Z.d) oVar5.f4479d;
                                dVar2.getClass();
                                D d2 = (D) dVar2;
                                d2.D();
                                C0153e c0153e = d2.f4980y;
                                d2.D();
                                int iD = c0153e.d(d2.f4956b0.f5138e, true);
                                d2.A(iD, iD == -1 ? 2 : 1, true);
                                arrayList4.add(0, null);
                            } catch (Throwable th4) {
                                arrayList4 = p012e1.d.O(th4);
                            }
                            dVar.J(arrayList4);
                            break;
                        case 4:
                            o oVar6 = this.f4471k;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                Z.d dVar3 = (Z.d) oVar6.f4479d;
                                dVar3.getClass();
                                D d3 = (D) dVar3;
                                d3.D();
                                C0153e c0153e2 = d3.f4980y;
                                d3.D();
                                int iD2 = c0153e2.d(d3.f4956b0.f5138e, false);
                                d3.A(iD2, iD2 == -1 ? 2 : 1, false);
                                arrayList5.add(0, null);
                            } catch (Throwable th5) {
                                arrayList5 = p012e1.d.O(th5);
                            }
                            dVar.J(arrayList5);
                            break;
                        case 5:
                            o oVar7 = this.f4471k;
                            ArrayList arrayList6 = new ArrayList();
                            Long l2 = (Long) ((ArrayList) obj).get(0);
                            try {
                                Object obj2 = oVar7.f4479d;
                                long jLongValue = l2.longValue();
                                Z.d dVar4 = (Z.d) obj2;
                                dVar4.getClass();
                                dVar4.c(jLongValue, ((D) dVar4).i());
                                arrayList6.add(0, null);
                            } catch (Throwable th6) {
                                arrayList6 = p012e1.d.O(th6);
                            }
                            dVar.J(arrayList6);
                            break;
                        default:
                            o oVar8 = this.f4471k;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                InterfaceC0164p interfaceC0164p = oVar8.f4479d;
                                Long lValueOf = Long.valueOf(((D) interfaceC0164p).j());
                                Long lValueOf2 = Long.valueOf(((D) interfaceC0164p).e());
                                i iVar = new i();
                                iVar.f4466a = lValueOf;
                                iVar.f4467b = lValueOf2;
                                arrayList7.add(0, iVar);
                            } catch (Throwable th7) {
                                arrayList7 = p012e1.d.O(th7);
                            }
                            dVar.J(arrayList7);
                            break;
                    }
                }
            });
        } else {
            pVar4.w(null);
        }
        p pVar5 = new p(fVar, z.i("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.pause", strConcat), (p031l1.m) fVar2);
        if (oVar != null) {
            final int i6 = 4;
            pVar5.w(new b(oVar) { // from class: q1.k

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ o f4471k;

                {
                    this.f4471k = oVar;
                }

                @Override // p031l1.b
                public final void b(Object obj, C.d dVar) {
                    switch (i6) {
                        case 0:
                            o oVar2 = this.f4471k;
                            ArrayList arrayList = new ArrayList();
                            try {
                                oVar2.c((Boolean) ((ArrayList) obj).get(0));
                                arrayList.add(0, null);
                            } catch (Throwable th) {
                                arrayList = p012e1.d.O(th);
                            }
                            dVar.J(arrayList);
                            break;
                        case 1:
                            o oVar3 = this.f4471k;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                oVar3.f((Double) ((ArrayList) obj).get(0));
                                arrayList2.add(0, null);
                            } catch (Throwable th2) {
                                arrayList2 = p012e1.d.O(th2);
                            }
                            dVar.J(arrayList2);
                            break;
                        case 2:
                            o oVar4 = this.f4471k;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                oVar4.d((Double) ((ArrayList) obj).get(0));
                                arrayList3.add(0, null);
                            } catch (Throwable th3) {
                                arrayList3 = p012e1.d.O(th3);
                            }
                            dVar.J(arrayList3);
                            break;
                        case 3:
                            o oVar5 = this.f4471k;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                Z.d dVar2 = (Z.d) oVar5.f4479d;
                                dVar2.getClass();
                                D d2 = (D) dVar2;
                                d2.D();
                                C0153e c0153e = d2.f4980y;
                                d2.D();
                                int iD = c0153e.d(d2.f4956b0.f5138e, true);
                                d2.A(iD, iD == -1 ? 2 : 1, true);
                                arrayList4.add(0, null);
                            } catch (Throwable th4) {
                                arrayList4 = p012e1.d.O(th4);
                            }
                            dVar.J(arrayList4);
                            break;
                        case 4:
                            o oVar6 = this.f4471k;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                Z.d dVar3 = (Z.d) oVar6.f4479d;
                                dVar3.getClass();
                                D d3 = (D) dVar3;
                                d3.D();
                                C0153e c0153e2 = d3.f4980y;
                                d3.D();
                                int iD2 = c0153e2.d(d3.f4956b0.f5138e, false);
                                d3.A(iD2, iD2 == -1 ? 2 : 1, false);
                                arrayList5.add(0, null);
                            } catch (Throwable th5) {
                                arrayList5 = p012e1.d.O(th5);
                            }
                            dVar.J(arrayList5);
                            break;
                        case 5:
                            o oVar7 = this.f4471k;
                            ArrayList arrayList6 = new ArrayList();
                            Long l2 = (Long) ((ArrayList) obj).get(0);
                            try {
                                Object obj2 = oVar7.f4479d;
                                long jLongValue = l2.longValue();
                                Z.d dVar4 = (Z.d) obj2;
                                dVar4.getClass();
                                dVar4.c(jLongValue, ((D) dVar4).i());
                                arrayList6.add(0, null);
                            } catch (Throwable th6) {
                                arrayList6 = p012e1.d.O(th6);
                            }
                            dVar.J(arrayList6);
                            break;
                        default:
                            o oVar8 = this.f4471k;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                InterfaceC0164p interfaceC0164p = oVar8.f4479d;
                                Long lValueOf = Long.valueOf(((D) interfaceC0164p).j());
                                Long lValueOf2 = Long.valueOf(((D) interfaceC0164p).e());
                                i iVar = new i();
                                iVar.f4466a = lValueOf;
                                iVar.f4467b = lValueOf2;
                                arrayList7.add(0, iVar);
                            } catch (Throwable th7) {
                                arrayList7 = p012e1.d.O(th7);
                            }
                            dVar.J(arrayList7);
                            break;
                    }
                }
            });
        } else {
            pVar5.w(null);
        }
        p pVar6 = new p(fVar, z.i("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.seekTo", strConcat), (p031l1.m) fVar2);
        if (oVar != null) {
            final int i7 = 5;
            pVar6.w(new b(oVar) { // from class: q1.k

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ o f4471k;

                {
                    this.f4471k = oVar;
                }

                @Override // p031l1.b
                public final void b(Object obj, C.d dVar) {
                    switch (i7) {
                        case 0:
                            o oVar2 = this.f4471k;
                            ArrayList arrayList = new ArrayList();
                            try {
                                oVar2.c((Boolean) ((ArrayList) obj).get(0));
                                arrayList.add(0, null);
                            } catch (Throwable th) {
                                arrayList = p012e1.d.O(th);
                            }
                            dVar.J(arrayList);
                            break;
                        case 1:
                            o oVar3 = this.f4471k;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                oVar3.f((Double) ((ArrayList) obj).get(0));
                                arrayList2.add(0, null);
                            } catch (Throwable th2) {
                                arrayList2 = p012e1.d.O(th2);
                            }
                            dVar.J(arrayList2);
                            break;
                        case 2:
                            o oVar4 = this.f4471k;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                oVar4.d((Double) ((ArrayList) obj).get(0));
                                arrayList3.add(0, null);
                            } catch (Throwable th3) {
                                arrayList3 = p012e1.d.O(th3);
                            }
                            dVar.J(arrayList3);
                            break;
                        case 3:
                            o oVar5 = this.f4471k;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                Z.d dVar2 = (Z.d) oVar5.f4479d;
                                dVar2.getClass();
                                D d2 = (D) dVar2;
                                d2.D();
                                C0153e c0153e = d2.f4980y;
                                d2.D();
                                int iD = c0153e.d(d2.f4956b0.f5138e, true);
                                d2.A(iD, iD == -1 ? 2 : 1, true);
                                arrayList4.add(0, null);
                            } catch (Throwable th4) {
                                arrayList4 = p012e1.d.O(th4);
                            }
                            dVar.J(arrayList4);
                            break;
                        case 4:
                            o oVar6 = this.f4471k;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                Z.d dVar3 = (Z.d) oVar6.f4479d;
                                dVar3.getClass();
                                D d3 = (D) dVar3;
                                d3.D();
                                C0153e c0153e2 = d3.f4980y;
                                d3.D();
                                int iD2 = c0153e2.d(d3.f4956b0.f5138e, false);
                                d3.A(iD2, iD2 == -1 ? 2 : 1, false);
                                arrayList5.add(0, null);
                            } catch (Throwable th5) {
                                arrayList5 = p012e1.d.O(th5);
                            }
                            dVar.J(arrayList5);
                            break;
                        case 5:
                            o oVar7 = this.f4471k;
                            ArrayList arrayList6 = new ArrayList();
                            Long l2 = (Long) ((ArrayList) obj).get(0);
                            try {
                                Object obj2 = oVar7.f4479d;
                                long jLongValue = l2.longValue();
                                Z.d dVar4 = (Z.d) obj2;
                                dVar4.getClass();
                                dVar4.c(jLongValue, ((D) dVar4).i());
                                arrayList6.add(0, null);
                            } catch (Throwable th6) {
                                arrayList6 = p012e1.d.O(th6);
                            }
                            dVar.J(arrayList6);
                            break;
                        default:
                            o oVar8 = this.f4471k;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                InterfaceC0164p interfaceC0164p = oVar8.f4479d;
                                Long lValueOf = Long.valueOf(((D) interfaceC0164p).j());
                                Long lValueOf2 = Long.valueOf(((D) interfaceC0164p).e());
                                i iVar = new i();
                                iVar.f4466a = lValueOf;
                                iVar.f4467b = lValueOf2;
                                arrayList7.add(0, iVar);
                            } catch (Throwable th7) {
                                arrayList7 = p012e1.d.O(th7);
                            }
                            dVar.J(arrayList7);
                            break;
                    }
                }
            });
        } else {
            pVar6.w(null);
        }
        p pVar7 = new p(fVar, z.i("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.getPlaybackState", strConcat), (p031l1.m) fVar2);
        if (oVar == null) {
            pVar7.w(null);
        } else {
            final int i8 = 6;
            pVar7.w(new b(oVar) { // from class: q1.k

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ o f4471k;

                {
                    this.f4471k = oVar;
                }

                @Override // p031l1.b
                public final void b(Object obj, C.d dVar) {
                    switch (i8) {
                        case 0:
                            o oVar2 = this.f4471k;
                            ArrayList arrayList = new ArrayList();
                            try {
                                oVar2.c((Boolean) ((ArrayList) obj).get(0));
                                arrayList.add(0, null);
                            } catch (Throwable th) {
                                arrayList = p012e1.d.O(th);
                            }
                            dVar.J(arrayList);
                            break;
                        case 1:
                            o oVar3 = this.f4471k;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                oVar3.f((Double) ((ArrayList) obj).get(0));
                                arrayList2.add(0, null);
                            } catch (Throwable th2) {
                                arrayList2 = p012e1.d.O(th2);
                            }
                            dVar.J(arrayList2);
                            break;
                        case 2:
                            o oVar4 = this.f4471k;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                oVar4.d((Double) ((ArrayList) obj).get(0));
                                arrayList3.add(0, null);
                            } catch (Throwable th3) {
                                arrayList3 = p012e1.d.O(th3);
                            }
                            dVar.J(arrayList3);
                            break;
                        case 3:
                            o oVar5 = this.f4471k;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                Z.d dVar2 = (Z.d) oVar5.f4479d;
                                dVar2.getClass();
                                D d2 = (D) dVar2;
                                d2.D();
                                C0153e c0153e = d2.f4980y;
                                d2.D();
                                int iD = c0153e.d(d2.f4956b0.f5138e, true);
                                d2.A(iD, iD == -1 ? 2 : 1, true);
                                arrayList4.add(0, null);
                            } catch (Throwable th4) {
                                arrayList4 = p012e1.d.O(th4);
                            }
                            dVar.J(arrayList4);
                            break;
                        case 4:
                            o oVar6 = this.f4471k;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                Z.d dVar3 = (Z.d) oVar6.f4479d;
                                dVar3.getClass();
                                D d3 = (D) dVar3;
                                d3.D();
                                C0153e c0153e2 = d3.f4980y;
                                d3.D();
                                int iD2 = c0153e2.d(d3.f4956b0.f5138e, false);
                                d3.A(iD2, iD2 == -1 ? 2 : 1, false);
                                arrayList5.add(0, null);
                            } catch (Throwable th5) {
                                arrayList5 = p012e1.d.O(th5);
                            }
                            dVar.J(arrayList5);
                            break;
                        case 5:
                            o oVar7 = this.f4471k;
                            ArrayList arrayList6 = new ArrayList();
                            Long l2 = (Long) ((ArrayList) obj).get(0);
                            try {
                                Object obj2 = oVar7.f4479d;
                                long jLongValue = l2.longValue();
                                Z.d dVar4 = (Z.d) obj2;
                                dVar4.getClass();
                                dVar4.c(jLongValue, ((D) dVar4).i());
                                arrayList6.add(0, null);
                            } catch (Throwable th6) {
                                arrayList6 = p012e1.d.O(th6);
                            }
                            dVar.J(arrayList6);
                            break;
                        default:
                            o oVar8 = this.f4471k;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                InterfaceC0164p interfaceC0164p = oVar8.f4479d;
                                Long lValueOf = Long.valueOf(((D) interfaceC0164p).j());
                                Long lValueOf2 = Long.valueOf(((D) interfaceC0164p).e());
                                i iVar = new i();
                                iVar.f4466a = lValueOf;
                                iVar.f4467b = lValueOf2;
                                arrayList7.add(0, iVar);
                            } catch (Throwable th7) {
                                arrayList7 = p012e1.d.O(th7);
                            }
                            dVar.J(arrayList7);
                            break;
                    }
                }
            });
        }
    }

    public abstract a a(InterfaceC0164p interfaceC0164p, TextureRegistry$SurfaceProducer textureRegistry$SurfaceProducer);

    public void b() {
        String str;
        boolean z2;
        O.m mVar;
        l lVar;
        F f2 = this.f4478c;
        if (f2 != null) {
            e((f) f2.f1189k, (String) f2.f1190l, null);
        }
        D d2 = (D) this.f4479d;
        d2.getClass();
        StringBuilder sb = new StringBuilder("Release ");
        sb.append(Integer.toHexString(System.identityHashCode(d2)));
        sb.append(" [AndroidXMedia3/1.5.1] [");
        sb.append(w.f4547e);
        sb.append("] [");
        HashSet hashSet = AbstractC0145x.f4177a;
        synchronized (AbstractC0145x.class) {
            str = AbstractC0145x.f4178b;
        }
        sb.append(str);
        sb.append("]");
        k.o("ExoPlayerImpl", sb.toString());
        d2.D();
        d2.f4979x.b();
        d2.f4981z.getClass();
        d2.f4930A.getClass();
        C0153e c0153e = d2.f4980y;
        c0153e.f5159c = null;
        c0153e.a();
        int i2 = 0;
        c0153e.c(0);
        J j2 = d2.f4967k;
        synchronized (j2) {
            if (j2.f5013L || !j2.f5040t.getThread().isAlive()) {
                z2 = true;
            } else {
                j2.f5038r.e(7);
                j2.n0(new C0059o(j2, 2), j2.f5006E);
                z2 = j2.f5013L;
            }
        }
        if (!z2) {
            d2.f4968l.e(10, new C0167t(i2));
        }
        d2.f4968l.d();
        d2.f4965i.f4537a.removeCallbacksAndMessages(null);
        P.d dVar = d2.f4975t;
        c cVar = d2.f4973r;
        CopyOnWriteArrayList<P.c> copyOnWriteArrayList = (CopyOnWriteArrayList) ((h) dVar).f1822b.f1k;
        for (P.c cVar2 : copyOnWriteArrayList) {
            if (cVar2.f1800b == cVar) {
                cVar2.f1801c = true;
                copyOnWriteArrayList.remove(cVar2);
            }
        }
        b0 b0Var = d2.f4956b0;
        if (b0Var.f5148p) {
            d2.f4956b0 = b0Var.a();
        }
        b0 b0VarG = d2.f4956b0.g(1);
        d2.f4956b0 = b0VarG;
        b0 b0VarB = b0VarG.b(b0VarG.f5135b);
        d2.f4956b0 = b0VarB;
        b0VarB.f5149q = b0VarB.f5151s;
        d2.f4956b0.f5150r = 0L;
        c cVar3 = d2.f4973r;
        s sVar = cVar3.f5326h;
        k.h(sVar);
        sVar.c(new r(cVar3, 9));
        O.r rVar = (O.r) d2.f4964h;
        synchronized (rVar.f1761c) {
            try {
                if (w.f4543a >= 32 && (mVar = rVar.f1765g) != null && (lVar = mVar.f1732d) != null && mVar.f1731c != null) {
                    mVar.f1729a.removeOnSpatializerStateChangedListener(lVar);
                    mVar.f1731c.removeCallbacksAndMessages(null);
                    mVar.f1731c = null;
                    mVar.f1732d = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        rVar.f1775a = null;
        rVar.f1776b = null;
        d2.v();
        Surface surface = d2.f4943N;
        if (surface != null) {
            surface.release();
            d2.f4943N = null;
        }
        int i3 = p041q.c.f4390b;
        d2.f4953Y = true;
    }

    public final void c(Boolean bool) {
        int i2 = bool.booleanValue() ? 2 : 0;
        D d2 = (D) this.f4479d;
        j jVar = d2.f4968l;
        d2.D();
        if (d2.f4932C != i2) {
            d2.f4932C = i2;
            s sVar = d2.f4967k.f5038r;
            sVar.getClass();
            p044r.r rVarB = s.b();
            rVarB.f4535a = sVar.f4537a.obtainMessage(11, i2, 0);
            rVarB.b();
            jVar.c(8, new C0170w(i2));
            d2.z();
            jVar.b();
        }
    }

    public final void d(Double d2) {
        p037o.F f2 = new p037o.F(d2.floatValue());
        D d3 = (D) this.f4479d;
        d3.D();
        if (d3.f4956b0.f5147o.equals(f2)) {
            return;
        }
        b0 b0VarF = d3.f4956b0.f(f2);
        d3.f4933D++;
        d3.f4967k.f5038r.a(4, f2).b();
        d3.B(b0VarF, 0, false, 5, -9223372036854775807L, -1);
    }

    public final void f(Double d2) {
        float fMax = (float) Math.max(0.0d, Math.min(1.0d, d2.doubleValue()));
        D d3 = (D) this.f4479d;
        d3.D();
        final float fH = w.h(fMax, 0.0f, 1.0f);
        if (d3.f4949T == fH) {
            return;
        }
        d3.f4949T = fH;
        d3.w(1, 2, Float.valueOf(d3.f4980y.f5163g * fH));
        d3.f4968l.e(22, new g() { // from class: v.v
            @Override // p044r.g
            public final void b(Object obj) {
                ((H) obj).q(fH);
            }
        });
    }
}
