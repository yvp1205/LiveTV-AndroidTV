package io.flutter.plugin.editing;

import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import java.util.ArrayList;
import p028k1.q;

/* JADX INFO: loaded from: classes.dex */
public final class g extends SpannableStringBuilder {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3086j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3087k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f3088l = new ArrayList();
    public final ArrayList m = new ArrayList();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f3089n = new ArrayList();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f3090o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f3091p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3092q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f3093r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3094s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f3095t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final e f3096u;

    public g(q qVar, View view) {
        this.f3096u = new e(view, this);
        if (qVar != null) {
            f(qVar);
        }
    }

    public final void a(f fVar) {
        if (this.f3087k > 0) {
            Log.e("ListenableEditingState", "adding a listener " + fVar.toString() + " in a listener callback");
        }
        if (this.f3086j <= 0) {
            this.f3088l.add(fVar);
        } else {
            Log.w("ListenableEditingState", "a listener was added to EditingState while a batch edit was in progress");
            this.m.add(fVar);
        }
    }

    public final void b() {
        this.f3086j++;
        if (this.f3087k > 0) {
            Log.e("ListenableEditingState", "editing state should not be changed in a listener callback");
        }
        if (this.f3086j != 1 || this.f3088l.isEmpty()) {
            return;
        }
        this.f3091p = toString();
        this.f3092q = Selection.getSelectionStart(this);
        this.f3093r = Selection.getSelectionEnd(this);
        this.f3094s = BaseInputConnection.getComposingSpanStart(this);
        this.f3095t = BaseInputConnection.getComposingSpanEnd(this);
    }

    public final void c() {
        int i2 = this.f3086j;
        if (i2 == 0) {
            Log.e("ListenableEditingState", "endBatchEdit called without a matching beginBatchEdit");
            return;
        }
        ArrayList arrayList = this.f3088l;
        ArrayList arrayList2 = this.m;
        if (i2 == 1) {
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                this.f3087k++;
                ((f) obj).a(true);
                this.f3087k--;
            }
            if (!arrayList.isEmpty()) {
                arrayList.size();
                d(!toString().equals(this.f3091p), (this.f3092q == Selection.getSelectionStart(this) && this.f3093r == Selection.getSelectionEnd(this)) ? false : true, (this.f3094s == BaseInputConnection.getComposingSpanStart(this) && this.f3095t == BaseInputConnection.getComposingSpanEnd(this)) ? false : true);
            }
        }
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        this.f3086j--;
    }

    public final void d(boolean z2, boolean z3, boolean z4) {
        if (z2 || z3 || z4) {
            ArrayList arrayList = this.f3088l;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                this.f3087k++;
                ((f) obj).a(z2);
                this.f3087k--;
            }
        }
    }

    public final void e(f fVar) {
        if (this.f3087k > 0) {
            Log.e("ListenableEditingState", "removing a listener " + fVar.toString() + " in a listener callback");
        }
        this.f3088l.remove(fVar);
        if (this.f3086j > 0) {
            this.m.remove(fVar);
        }
    }

    public final void f(q qVar) {
        b();
        replace(0, length(), (CharSequence) qVar.f3497a);
        int i2 = qVar.f3498b;
        if (i2 >= 0) {
            Selection.setSelection(this, i2, qVar.f3499c);
        } else {
            Selection.removeSelection(this);
        }
        int i3 = qVar.f3500d;
        int i4 = qVar.f3501e;
        if (i3 < 0 || i3 >= i4) {
            BaseInputConnection.removeComposingSpans(this);
        } else {
            this.f3096u.setComposingRegion(i3, i4);
        }
        this.f3089n.clear();
        c();
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void setSpan(Object obj, int i2, int i3, int i4) {
        super.setSpan(obj, i2, i3, i4);
        String string = toString();
        int selectionStart = Selection.getSelectionStart(this);
        int selectionEnd = Selection.getSelectionEnd(this);
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(this);
        j jVar = new j();
        jVar.f3105e = selectionStart;
        jVar.f3106f = selectionEnd;
        jVar.f3107g = composingSpanStart;
        jVar.f3108h = composingSpanEnd;
        jVar.f3101a = string;
        jVar.f3102b = "";
        jVar.f3103c = -1;
        jVar.f3104d = -1;
        this.f3089n.add(jVar);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final String toString() {
        String str = this.f3090o;
        if (str != null) {
            return str;
        }
        String string = super.toString();
        this.f3090o = string;
        return string;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i2, int i3, CharSequence charSequence, int i4, int i5) {
        if (this.f3087k > 0) {
            Log.e("ListenableEditingState", "editing state should not be changed in a listener callback");
        }
        String string = toString();
        int i6 = i3 - i2;
        boolean z2 = i6 != i5 - i4;
        for (int i7 = 0; i7 < i6 && !z2; i7++) {
            z2 |= charAt(i2 + i7) != charSequence.charAt(i4 + i7);
        }
        if (z2) {
            this.f3090o = null;
        }
        int selectionStart = Selection.getSelectionStart(this);
        int selectionEnd = Selection.getSelectionEnd(this);
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(this);
        SpannableStringBuilder spannableStringBuilderReplace = super.replace(i2, i3, charSequence, i4, i5);
        int selectionStart2 = Selection.getSelectionStart(this);
        int selectionEnd2 = Selection.getSelectionEnd(this);
        int composingSpanStart2 = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd2 = BaseInputConnection.getComposingSpanEnd(this);
        j jVar = new j();
        jVar.f3105e = selectionStart2;
        jVar.f3106f = selectionEnd2;
        jVar.f3107g = composingSpanStart2;
        jVar.f3108h = composingSpanEnd2;
        String string2 = charSequence.toString();
        jVar.f3101a = string;
        jVar.f3102b = string2;
        jVar.f3103c = i2;
        jVar.f3104d = i3;
        this.f3089n.add(jVar);
        if (this.f3086j > 0) {
            return spannableStringBuilderReplace;
        }
        d(z2, (Selection.getSelectionStart(this) == selectionStart && Selection.getSelectionEnd(this) == selectionEnd) ? false : true, (BaseInputConnection.getComposingSpanStart(this) == composingSpanStart && BaseInputConnection.getComposingSpanEnd(this) == composingSpanEnd) ? false : true);
        return spannableStringBuilderReplace;
    }
}
