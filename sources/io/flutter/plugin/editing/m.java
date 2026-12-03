package io.flutter.plugin.editing;

import L.T;
import android.graphics.Rect;
import android.os.Build;
import android.os.IBinder;
import android.text.Selection;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import io.flutter.plugin.platform.q;
import io.flutter.plugin.platform.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p028k1.o;

/* JADX INFO: loaded from: classes.dex */
public final class m implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f3112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InputMethodManager f3113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AutofillManager f3114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C.d f3115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l f3116e = new l(1, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public o f3117f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SparseArray f3118g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public g f3119h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3120i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public InputConnection f3121j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final r f3122k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final q f3123l;
    public Rect m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ImeSyncDeferringInsetsCallback f3124n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p028k1.q f3125o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3126p;

    public m(View view, C.d dVar, p012e1.b bVar, r rVar, q qVar) {
        this.f3112a = view;
        this.f3119h = new g(null, view);
        this.f3113b = (InputMethodManager) view.getContext().getSystemService("input_method");
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 26) {
            this.f3114c = R.d.f(view.getContext().getSystemService(R.d.l()));
        } else {
            this.f3114c = null;
        }
        if (i2 >= 30) {
            ImeSyncDeferringInsetsCallback imeSyncDeferringInsetsCallback = new ImeSyncDeferringInsetsCallback(view);
            this.f3124n = imeSyncDeferringInsetsCallback;
            imeSyncDeferringInsetsCallback.install();
            imeSyncDeferringInsetsCallback.setImeVisibilityListener(new k(this));
        }
        this.f3115d = dVar;
        dVar.f276l = new k(this);
        ((p031l1.i) dVar.f275k).a("TextInputClient.requestExistingInputState", null, null);
        this.f3122k = rVar;
        rVar.f3206p = this;
        this.f3123l = qVar;
        qVar.f3182o = this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0084, code lost:
    
        if (r7 == r0.f3501e) goto L38;
     */
    @Override // io.flutter.plugin.editing.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z2) {
        AutofillManager autofillManager;
        if (z2) {
            String string = this.f3119h.toString();
            if (Build.VERSION.SDK_INT >= 26 && (autofillManager = this.f3114c) != null && this.f3118g != null) {
                autofillManager.notifyValueChanged(this.f3112a, ((String) this.f3117f.f3491j.f1237j).hashCode(), AutofillValue.forText(string));
            }
        }
        g gVar = this.f3119h;
        gVar.getClass();
        int selectionStart = Selection.getSelectionStart(gVar);
        g gVar2 = this.f3119h;
        gVar2.getClass();
        int selectionEnd = Selection.getSelectionEnd(gVar2);
        g gVar3 = this.f3119h;
        gVar3.getClass();
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(gVar3);
        g gVar4 = this.f3119h;
        gVar4.getClass();
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(gVar4);
        g gVar5 = this.f3119h;
        gVar5.getClass();
        ArrayList arrayList = gVar5.f3089n;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        if (this.f3125o != null) {
            if (this.f3119h.toString().equals(this.f3125o.f3497a)) {
                p028k1.q qVar = this.f3125o;
                if (selectionStart == qVar.f3498b) {
                    if (selectionEnd == qVar.f3499c) {
                        if (composingSpanStart == qVar.f3500d) {
                        }
                    }
                }
            }
            this.f3119h.toString();
            boolean z3 = this.f3117f.f3486e;
            C.d dVar = this.f3115d;
            if (z3) {
                int i2 = this.f3116e.f3111b;
                dVar.getClass();
                arrayList2.size();
                HashMap map = new HashMap();
                JSONArray jSONArray = new JSONArray();
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    j jVar = (j) arrayList2.get(i3);
                    jVar.getClass();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("oldText", jVar.f3101a.toString());
                        jSONObject.put("deltaText", jVar.f3102b.toString());
                        jSONObject.put("deltaStart", jVar.f3103c);
                        jSONObject.put("deltaEnd", jVar.f3104d);
                        jSONObject.put("selectionBase", jVar.f3105e);
                        jSONObject.put("selectionExtent", jVar.f3106f);
                        jSONObject.put("composingBase", jVar.f3107g);
                        jSONObject.put("composingExtent", jVar.f3108h);
                    } catch (JSONException e2) {
                        Log.e("TextEditingDelta", "unable to create JSONObject: " + e2);
                    }
                    jSONArray.put(jSONObject);
                    i3 = i4;
                }
                map.put("deltas", jSONArray);
                ((p031l1.i) dVar.f275k).a("TextInputClient.updateEditingStateWithDeltas", Arrays.asList(Integer.valueOf(i2), map), null);
                this.f3119h.f3089n.clear();
            } else {
                int i5 = this.f3116e.f3111b;
                String string2 = this.f3119h.toString();
                dVar.getClass();
                ((p031l1.i) dVar.f275k).a("TextInputClient.updateEditingState", Arrays.asList(Integer.valueOf(i5), C.d.U(string2, selectionStart, selectionEnd, composingSpanStart, composingSpanEnd)), null);
            }
            this.f3125o = new p028k1.q(this.f3119h.toString(), selectionStart, selectionEnd, composingSpanStart, composingSpanEnd);
            return;
        }
        this.f3119h.f3089n.clear();
    }

    public final void b(int i2) {
        l lVar = this.f3116e;
        int i3 = lVar.f3110a;
        if ((i3 == 3 || i3 == 4) && lVar.f3111b == i2) {
            this.f3116e = new l(1, 0);
            d();
            View view = this.f3112a;
            IBinder applicationWindowToken = view.getApplicationWindowToken();
            InputMethodManager inputMethodManager = this.f3113b;
            inputMethodManager.hideSoftInputFromWindow(applicationWindowToken, 0);
            inputMethodManager.restartInput(view);
            this.f3120i = false;
        }
    }

    public final void c() {
        this.f3122k.f3206p = null;
        this.f3123l.f3182o = null;
        this.f3115d.f276l = null;
        d();
        this.f3119h.e(this);
        ImeSyncDeferringInsetsCallback imeSyncDeferringInsetsCallback = this.f3124n;
        if (imeSyncDeferringInsetsCallback != null) {
            imeSyncDeferringInsetsCallback.remove();
        }
    }

    public final void d() {
        AutofillManager autofillManager;
        o oVar;
        T t2;
        if (Build.VERSION.SDK_INT < 26 || (autofillManager = this.f3114c) == null || (oVar = this.f3117f) == null || (t2 = oVar.f3491j) == null || this.f3118g == null) {
            return;
        }
        autofillManager.notifyViewExited(this.f3112a, ((String) t2.f1237j).hashCode());
    }

    public final void e(o oVar) {
        T t2;
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        if (oVar == null || (t2 = oVar.f3491j) == null) {
            this.f3118g = null;
            return;
        }
        o[] oVarArr = oVar.f3493l;
        SparseArray sparseArray = new SparseArray();
        this.f3118g = sparseArray;
        if (oVarArr == null) {
            sparseArray.put(((String) t2.f1237j).hashCode(), oVar);
            return;
        }
        for (o oVar2 : oVarArr) {
            T t3 = oVar2.f3491j;
            if (t3 != null) {
                String str = (String) t3.f1237j;
                this.f3118g.put(str.hashCode(), oVar2);
                this.f3114c.notifyValueChanged(this.f3112a, str.hashCode(), AutofillValue.forText(((p028k1.q) t3.f1239l).f3497a));
            }
        }
    }
}
