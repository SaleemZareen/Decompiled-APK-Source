package androidx.browser.browseractions;

import a.c.a;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes.dex */
public class BrowserActionsFallbackMenuView extends LinearLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f1317f;
    private final int g;

    public BrowserActionsFallbackMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1317f = getResources().getDimensionPixelOffset(a.f141b);
        this.g = getResources().getDimensionPixelOffset(a.f140a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(getResources().getDisplayMetrics().widthPixels - (this.f1317f * 2), this.g), 1073741824), i2);
    }
}
