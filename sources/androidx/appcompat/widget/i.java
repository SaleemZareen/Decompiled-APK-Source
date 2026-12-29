package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;

/* JADX INFO: compiled from: AppCompatEditText.java */
/* JADX INFO: loaded from: classes.dex */
public class i extends EditText implements a.h.l.t {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d f1129f;
    private final t g;
    private final s h;

    public i(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.a.a.C);
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        d dVar = this.f1129f;
        if (dVar != null) {
            dVar.b();
        }
        t tVar = this.g;
        if (tVar != null) {
            tVar.b();
        }
    }

    @Override // a.h.l.t
    public ColorStateList getSupportBackgroundTintList() {
        d dVar = this.f1129f;
        if (dVar != null) {
            return dVar.c();
        }
        return null;
    }

    @Override // a.h.l.t
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        d dVar = this.f1129f;
        if (dVar != null) {
            return dVar.d();
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        s sVar;
        return (Build.VERSION.SDK_INT >= 28 || (sVar = this.h) == null) ? super.getTextClassifier() : sVar.a();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        j.a(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        d dVar = this.f1129f;
        if (dVar != null) {
            dVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        d dVar = this.f1129f;
        if (dVar != null) {
            dVar.g(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.i.s(this, callback));
    }

    @Override // a.h.l.t
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        d dVar = this.f1129f;
        if (dVar != null) {
            dVar.i(colorStateList);
        }
    }

    @Override // a.h.l.t
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        d dVar = this.f1129f;
        if (dVar != null) {
            dVar.j(mode);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        t tVar = this.g;
        if (tVar != null) {
            tVar.q(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        s sVar;
        if (Build.VERSION.SDK_INT >= 28 || (sVar = this.h) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            sVar.b(textClassifier);
        }
    }

    public i(Context context, AttributeSet attributeSet, int i) {
        super(p0.b(context), attributeSet, i);
        n0.a(this, getContext());
        d dVar = new d(this);
        this.f1129f = dVar;
        dVar.e(attributeSet, i);
        t tVar = new t(this);
        this.g = tVar;
        tVar.m(attributeSet, i);
        tVar.b();
        this.h = new s(this);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }
}
