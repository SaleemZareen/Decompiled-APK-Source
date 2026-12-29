package androidx.mediarouter.app;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.q;

/* JADX INFO: loaded from: classes.dex */
class MediaRouteVolumeSlider extends q {
    private final float g;
    private boolean h;
    private Drawable i;
    private int j;

    public MediaRouteVolumeSlider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.a.a.M);
    }

    @Override // androidx.appcompat.widget.q, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int i = isEnabled() ? 255 : (int) (this.g * 255.0f);
        this.i.setColorFilter(this.j, PorterDuff.Mode.SRC_IN);
        this.i.setAlpha(i);
        getProgressDrawable().setColorFilter(this.j, PorterDuff.Mode.SRC_IN);
        getProgressDrawable().setAlpha(i);
    }

    @Override // android.widget.AbsSeekBar
    public void setThumb(Drawable drawable) {
        this.i = drawable;
        if (this.h) {
            drawable = null;
        }
        super.setThumb(drawable);
    }

    public MediaRouteVolumeSlider(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.g = a.b(context);
    }
}
