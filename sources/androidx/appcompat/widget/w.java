package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ToggleButton;

/* JADX INFO: compiled from: AppCompatToggleButton.java */
/* JADX INFO: loaded from: classes.dex */
public class w extends ToggleButton {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final t f1219f;

    public w(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyleToggle);
    }

    public w(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        n0.a(this, getContext());
        t tVar = new t(this);
        this.f1219f = tVar;
        tVar.m(attributeSet, i);
    }
}
