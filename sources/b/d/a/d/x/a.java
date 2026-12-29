package b.d.a.d.x;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.core.widget.c;
import b.d.a.d.b;
import b.d.a.d.k;
import b.d.a.d.l;
import com.google.android.material.internal.o;

/* JADX INFO: compiled from: MaterialRadioButton.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends AppCompatRadioButton {
    private static final int k = k.t;
    private static final int[][] l = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    private ColorStateList i;
    private boolean j;

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.B);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.i == null) {
            int iD = b.d.a.d.r.a.d(this, b.i);
            int iD2 = b.d.a.d.r.a.d(this, b.k);
            int iD3 = b.d.a.d.r.a.d(this, b.n);
            int[][] iArr = l;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = b.d.a.d.r.a.g(iD3, iD, 1.0f);
            iArr2[1] = b.d.a.d.r.a.g(iD3, iD2, 0.54f);
            iArr2[2] = b.d.a.d.r.a.g(iD3, iD2, 0.38f);
            iArr2[3] = b.d.a.d.r.a.g(iD3, iD2, 0.38f);
            this.i = new ColorStateList(iArr, iArr2);
        }
        return this.i;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.j && c.b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.j = z;
        if (z) {
            c.c(this, getMaterialThemeColorsTintList());
        } else {
            c.c(this, null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context, AttributeSet attributeSet, int i) {
        int i2 = k;
        super(com.google.android.material.theme.a.a.c(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        TypedArray typedArrayH = o.h(context2, attributeSet, l.S2, i, i2, new int[0]);
        int i3 = l.T2;
        if (typedArrayH.hasValue(i3)) {
            c.c(this, b.d.a.d.y.c.a(context2, typedArrayH, i3));
        }
        this.j = typedArrayH.getBoolean(l.U2, false);
        typedArrayH.recycle();
    }
}
