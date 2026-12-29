package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes.dex */
public class ActivityChooserView$InnerLayout extends LinearLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f1034f = {R.attr.background};

    public ActivityChooserView$InnerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        s0 s0VarU = s0.u(context, attributeSet, f1034f);
        setBackgroundDrawable(s0VarU.g(0));
        s0VarU.w();
    }
}
