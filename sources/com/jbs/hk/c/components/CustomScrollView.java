package com.jbs.hk.c.components;

import android.content.Context;
import android.util.AttributeSet;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: loaded from: classes2.dex */
public class CustomScrollView extends NestedScrollView {
    private a H;

    public interface a {
        void l(CustomScrollView customScrollView, int i, int i2, int i3, int i4);
    }

    public CustomScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        a aVar = this.H;
        if (aVar != null) {
            aVar.l(this, i, i2, i3, i4);
        }
    }

    public void setOnScrollChangedListener(a aVar) {
        this.H = aVar;
    }
}
