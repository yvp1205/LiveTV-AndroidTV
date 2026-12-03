package p001a1;

import C0.c;
import E.B;
import M.d;
import Q1.i;
import R.q;
import android.util.Log;
import android.view.KeyEvent;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import p031l1.e;
import p031l1.f;

/* JADX INFO: loaded from: classes.dex */
public final class w implements y {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f f2665j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f2666k = new HashMap();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f2667l;
    public final i m;

    public w(f fVar) {
        HashMap map = new HashMap();
        this.f2667l = map;
        this.m = new i();
        this.f2665j = fVar;
        A a2 = C.f2558a;
        B b2 = new B();
        b2.f2557a = false;
        B b3 = new B[]{b2}[0];
        b3.getClass();
        map.put(4294967556L, b3);
    }

    /* JADX WARN: Code duplicated, block: B:142:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:143:0x02e5  */
    /* JADX WARN: Instruction removed from duplicated block: B:142:0x02d6, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p001a1.y
    public final void O(final KeyEvent keyEvent, d dVar) {
        Long lValueOf;
        boolean z2;
        Long l2;
        int i2;
        String str;
        int i3;
        int i4;
        B b2;
        int i5;
        char cCharValue;
        String str2;
        HashMap map;
        int i6;
        final long j2;
        int i7;
        int i8;
        int i9;
        w wVar = this;
        if (keyEvent.getScanCode() != 0 || keyEvent.getKeyCode() != 0) {
            long scanCode = keyEvent.getScanCode();
            if (scanCode == 0) {
                lValueOf = Long.valueOf((((long) keyEvent.getKeyCode()) & 4294967295L) | 73014444032L);
            } else {
                lValueOf = (Long) C.f2558a.get(Long.valueOf(scanCode));
                if (lValueOf == null) {
                    lValueOf = Long.valueOf((((long) keyEvent.getScanCode()) & 4294967295L) | 73014444032L);
                }
            }
            Long l3 = lValueOf;
            Long lValueOf2 = (Long) C.f2559b.get(Long.valueOf(keyEvent.getKeyCode()));
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf((((long) keyEvent.getKeyCode()) & 4294967295L) | 73014444032L);
            }
            Long l4 = lValueOf2;
            ArrayList arrayList = new ArrayList();
            B[] bArr = C.f2560c;
            int length = bArr.length;
            int i10 = 0;
            while (true) {
                int i11 = 2;
                HashMap map2 = wVar.f2666k;
                if (i10 >= length) {
                    HashMap map3 = map2;
                    Long l5 = l4;
                    HashMap map4 = wVar.f2667l;
                    for (B b3 : map4.values()) {
                        int metaState = keyEvent.getMetaState();
                        b3.getClass();
                        boolean z3 = (metaState & 1048576) != 0;
                        if (4294967556L == l5.longValue() || b3.f2557a == z3) {
                            map = map3;
                        } else {
                            map = map3;
                            boolean zContainsKey = map.containsKey(458809L);
                            boolean z4 = !zContainsKey;
                            if (!zContainsKey) {
                                b3.f2557a = !b3.f2557a;
                            }
                            wVar.b(z4, 4294967556L, 458809L, keyEvent.getEventTime());
                            if (zContainsKey) {
                                b3.f2557a = !b3.f2557a;
                            }
                            b(zContainsKey, 4294967556L, 458809L, keyEvent.getEventTime());
                        }
                        wVar = this;
                        map3 = map;
                    }
                    HashMap map5 = map3;
                    int action = keyEvent.getAction();
                    if (action == 0) {
                        z2 = true;
                    } else {
                        if (action != 1) {
                            wVar = this;
                            break;
                        }
                        z2 = false;
                    }
                    Long l6 = (Long) map5.get(l3);
                    if (!z2) {
                        wVar = this;
                        l2 = l3;
                        if (l6 == null) {
                            break;
                        }
                        i2 = 2;
                        str = null;
                        i3 = 1;
                        i4 = 3;
                    } else {
                        if (l6 == null) {
                            i5 = 1;
                        } else {
                            if (keyEvent.getRepeatCount() > 0) {
                                i5 = 3;
                            } else {
                                wVar = this;
                                l2 = l3;
                                wVar.b(false, l6, l2, keyEvent.getEventTime());
                                i5 = 1;
                            }
                            cCharValue = wVar.m.a(keyEvent.getUnicodeChar()).charValue();
                            if (cCharValue != 0) {
                                str2 = "" + cCharValue;
                            } else {
                                str2 = null;
                            }
                            i2 = i5;
                            str = str2;
                            i4 = 3;
                            i3 = 1;
                        }
                        wVar = this;
                        l2 = l3;
                        cCharValue = wVar.m.a(keyEvent.getUnicodeChar()).charValue();
                        if (cCharValue != 0) {
                            str2 = "" + cCharValue;
                        } else {
                            str2 = null;
                        }
                        i2 = i5;
                        str = str2;
                        i4 = 3;
                        i3 = 1;
                    }
                    if (i2 != i4) {
                        wVar.c(l2, z2 ? l5 : null);
                    }
                    if (i2 == i3 && (b2 = (B) map4.get(l5)) != null) {
                        b2.f2557a = (b2.f2557a ? 1 : 0) ^ i3;
                    }
                    t tVar = new t();
                    int source = keyEvent.getSource();
                    if (source == 513) {
                        tVar.f2658f = 2;
                    } else if (source == 1025) {
                        tVar.f2658f = i4;
                    } else if (source == 16777232) {
                        tVar.f2658f = 4;
                    } else if (source != 33554433) {
                        tVar.f2658f = 1;
                    } else {
                        tVar.f2658f = 5;
                    }
                    tVar.f2653a = keyEvent.getEventTime();
                    tVar.f2654b = i2;
                    tVar.f2656d = l5.longValue();
                    tVar.f2655c = l2.longValue();
                    tVar.f2659g = str;
                    tVar.f2657e = false;
                    wVar.a(tVar, dVar);
                    int size = arrayList.size();
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj = arrayList.get(i12);
                        i12++;
                        ((Runnable) obj).run();
                    }
                    return;
                }
                B b4 = bArr[i10];
                boolean z5 = (b4.f476j & keyEvent.getMetaState()) != 0;
                long jLongValue = l4.longValue();
                long jLongValue2 = l3.longValue();
                q[] qVarArr = (q[]) b4.f477k;
                boolean[] zArr = new boolean[2];
                Boolean[] boolArr = new Boolean[2];
                int i13 = 0;
                boolean z6 = false;
                while (i13 < i11) {
                    final q qVar = qVarArr[i13];
                    boolean[] zArr2 = zArr;
                    boolean zContainsKey2 = map2.containsKey(Long.valueOf(qVar.f2066a));
                    zArr2[i13] = zContainsKey2;
                    Long l7 = l4;
                    if (qVar.f2067b == jLongValue) {
                        boolean z7 = keyEvent.getRepeatCount() > 0;
                        int action2 = keyEvent.getAction();
                        if (action2 != 0) {
                            i8 = 1;
                            if (action2 != 1) {
                                throw new AssertionError("Unexpected event type");
                            }
                            i9 = 2;
                        } else {
                            i8 = 1;
                            i9 = z7 ? 3 : 1;
                        }
                        int iA = c.a(i9);
                        if (iA == 0) {
                            map2 = map2;
                            boolArr = boolArr;
                            i6 = i13;
                            j2 = jLongValue2;
                            i7 = 2;
                            i10 = i10;
                            boolArr[i6] = Boolean.FALSE;
                            if (!z5) {
                                final int i14 = 0;
                                arrayList.add(new Runnable(this) { // from class: a1.v

                                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                                    public final /* synthetic */ w f2662k;

                                    {
                                        this.f2662k = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        switch (i14) {
                                            case 0:
                                                w wVar2 = this.f2662k;
                                                wVar2.getClass();
                                                wVar2.b(false, Long.valueOf(qVar.f2067b), Long.valueOf(j2), keyEvent.getEventTime());
                                                break;
                                            default:
                                                w wVar3 = this.f2662k;
                                                wVar3.getClass();
                                                wVar3.b(false, Long.valueOf(qVar.f2067b), Long.valueOf(j2), keyEvent.getEventTime());
                                                break;
                                        }
                                    }
                                });
                            }
                        } else if (iA != i8) {
                            i7 = 2;
                            if (iA != 2) {
                                i10 = i10;
                                i7 = 2;
                                map2 = map2;
                                boolArr = boolArr;
                                i6 = i13;
                                j2 = jLongValue2;
                            } else {
                                if (z5) {
                                    i6 = i13;
                                    j2 = jLongValue2;
                                } else {
                                    int i15 = i13;
                                    final int i16 = 1;
                                    i6 = i15;
                                    j2 = jLongValue2;
                                    arrayList.add(new Runnable(this) { // from class: a1.v

                                        /* JADX INFO: renamed from: k, reason: collision with root package name */
                                        public final /* synthetic */ w f2662k;

                                        {
                                            this.f2662k = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            switch (i16) {
                                                case 0:
                                                    w wVar2 = this.f2662k;
                                                    wVar2.getClass();
                                                    wVar2.b(false, Long.valueOf(qVar.f2067b), Long.valueOf(j2), keyEvent.getEventTime());
                                                    break;
                                                default:
                                                    w wVar3 = this.f2662k;
                                                    wVar3.getClass();
                                                    wVar3.b(false, Long.valueOf(qVar.f2067b), Long.valueOf(j2), keyEvent.getEventTime());
                                                    break;
                                            }
                                        }
                                    });
                                }
                                boolArr[i6] = Boolean.valueOf(zArr2[i6]);
                            }
                        } else {
                            i10 = i10;
                            map2 = map2;
                            boolArr = boolArr;
                            i6 = i13;
                            j2 = jLongValue2;
                            i7 = 2;
                            boolArr[i6] = Boolean.valueOf(zArr2[i6]);
                        }
                        z6 = true;
                    } else {
                        i10 = i10;
                        map2 = map2;
                        boolArr = boolArr;
                        i6 = i13;
                        j2 = jLongValue2;
                        i7 = 2;
                        z6 = z6 || zContainsKey2;
                    }
                    i13 = i6 + 1;
                    jLongValue2 = j2;
                    i11 = i7;
                    boolArr = boolArr;
                    i10 = i10;
                    zArr = zArr2;
                    l4 = l7;
                    map2 = map2;
                }
                int i17 = i10;
                int i18 = i11;
                boolean[] zArr3 = zArr;
                Long l8 = l4;
                Boolean[] boolArr2 = boolArr;
                boolean z8 = keyEvent.getDeviceId() == -1;
                if (z5) {
                    for (int i19 = 0; i19 < i18; i19++) {
                        if (boolArr2[i19] == null) {
                            if (z6 || z8) {
                                boolArr2[i19] = Boolean.valueOf(zArr3[i19]);
                            } else {
                                boolArr2[i19] = Boolean.TRUE;
                                z6 = true;
                            }
                        }
                    }
                    if (!z6 && !z8) {
                        boolArr2[0] = Boolean.TRUE;
                    }
                } else {
                    for (int i20 = 0; i20 < i18; i20++) {
                        if (boolArr2[i20] == null) {
                            boolArr2[i20] = Boolean.FALSE;
                        }
                    }
                }
                for (int i21 = 0; i21 < i18; i21++) {
                    if (zArr3[i21] != boolArr2[i21].booleanValue()) {
                        q qVar2 = qVarArr[i21];
                        b(boolArr2[i21].booleanValue(), Long.valueOf(qVar2.f2067b), Long.valueOf(qVar2.f2066a), keyEvent.getEventTime());
                    }
                }
                wVar = this;
                i10 = i17 + 1;
                l4 = l8;
            }
        }
        wVar.b(true, 0L, 0L, 0L);
        dVar.c(true);
    }

    public final void a(t tVar, final d dVar) {
        long j2;
        long j3;
        byte[] bytes = null;
        e eVar = dVar == null ? null : new e() { // from class: a1.u
            @Override // p031l1.e
            public final void a(ByteBuffer byteBuffer) {
                Boolean boolValueOf = Boolean.FALSE;
                if (byteBuffer != null) {
                    byteBuffer.rewind();
                    if (byteBuffer.capacity() != 0) {
                        boolValueOf = Boolean.valueOf(byteBuffer.get() != 0);
                    }
                } else {
                    Log.w("KeyEmbedderResponder", "A null reply was received when sending a key event to the framework.");
                }
                dVar.c(boolValueOf.booleanValue());
            }
        };
        try {
            String str = tVar.f2659g;
            if (str != null) {
                bytes = str.getBytes("UTF-8");
            }
            int length = bytes == null ? 0 : bytes.length;
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(length + 56);
            byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocateDirect.putLong(length);
            byteBufferAllocateDirect.putLong(tVar.f2653a);
            int i2 = tVar.f2654b;
            if (i2 == 1) {
                j2 = 0;
            } else if (i2 == 2) {
                j2 = 1;
            } else {
                if (i2 != 3) {
                    throw null;
                }
                j2 = 2;
            }
            byteBufferAllocateDirect.putLong(j2);
            byteBufferAllocateDirect.putLong(tVar.f2655c);
            byteBufferAllocateDirect.putLong(tVar.f2656d);
            byteBufferAllocateDirect.putLong(tVar.f2657e ? 1L : 0L);
            int i3 = tVar.f2658f;
            if (i3 == 1) {
                j3 = 0;
            } else if (i3 == 2) {
                j3 = 1;
            } else if (i3 == 3) {
                j3 = 2;
            } else if (i3 == 4) {
                j3 = 3;
            } else {
                if (i3 != 5) {
                    throw null;
                }
                j3 = 4;
            }
            byteBufferAllocateDirect.putLong(j3);
            if (bytes != null) {
                byteBufferAllocateDirect.put(bytes);
            }
            this.f2665j.g("flutter/keydata", byteBufferAllocateDirect, eVar);
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError("UTF-8 not supported");
        }
    }

    public final void b(boolean z2, Long l2, Long l3, long j2) {
        t tVar = new t();
        tVar.f2653a = j2;
        tVar.f2654b = z2 ? 1 : 2;
        tVar.f2656d = l2.longValue();
        tVar.f2655c = l3.longValue();
        tVar.f2659g = null;
        tVar.f2657e = true;
        tVar.f2658f = 1;
        if (l3.longValue() != 0 && l2.longValue() != 0) {
            if (!z2) {
                l2 = null;
            }
            c(l3, l2);
        }
        a(tVar, null);
    }

    public final void c(Long l2, Long l3) {
        HashMap map = this.f2666k;
        if (l3 != null) {
            if (((Long) map.put(l2, l3)) != null) {
                throw new AssertionError("The key was not empty");
            }
        } else if (((Long) map.remove(l2)) == null) {
            throw new AssertionError("The key was empty");
        }
    }
}
