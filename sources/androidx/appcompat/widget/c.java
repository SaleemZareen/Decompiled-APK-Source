package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;

/* JADX INFO: compiled from: AppCompatAutoCompleteTextView.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends AutoCompleteTextView implements a.h.l.t {
    private static final int[] h = {R.attr.popupBackground};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d f1085f;
    private final t g;

    public c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.a.a.p);
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        d dVar = this.f1085f;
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
        d dVar = this.f1085f;
        if (dVar != null) {
            return dVar.c();
        }
        return null;
    }

    @Override // a.h.l.t
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        d dVar = this.f1085f;
        if (dVar != null) {
            return dVar.d();
        }
        return null;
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
        d dVar = this.f1085f;
        if (dVar != null) {
            dVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        d dVar = this.f1085f;
        if (dVar != null) {
            dVar.g(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.i.s(this, callback));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(a.a.k.a.a.d(getContext(), i));
    }

    @Override // a.h.l.t
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        d dVar = this.f1085f;
        if (dVar != null) {
            dVar.i(colorStateList);
        }
    }

    @Override // a.h.l.t
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        d dVar = this.f1085f;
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

    public c(Context context, AttributeSet attributeSet, int i) {
        super(p0.b(context), attributeSet, i);
        n0.a(this, getContext());
        s0 s0VarV = s0.v(getContext(), attributeSet, h, i, 0);
        if (s0VarV.s(0)) {
            setDropDownBackgroundDrawable(s0VarV.g(0));
        }
        s0VarV.w();
        d dVar = new d(this);
        this.f1085f = dVar;
        dVar.e(attributeSet, i);
        t tVar = new t(this);
        this.g = tVar;
        tVar.m(attributeSet, i);
        tVar.b();
    }
}
