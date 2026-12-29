package a.h.l.d0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: compiled from: AccessibilityClickableSpanCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f458f;
    private final c g;
    private final int h;

    public a(int i, c cVar, int i2) {
        this.f458f = i;
        this.g = cVar;
        this.h = i2;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f458f);
        this.g.Q(this.h, bundle);
    }
}
