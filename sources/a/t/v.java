package a.t;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* JADX INFO: compiled from: ViewGroupOverlayApi18.java */
/* JADX INFO: loaded from: classes.dex */
class v implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewGroupOverlay f740a;

    v(ViewGroup viewGroup) {
        this.f740a = viewGroup.getOverlay();
    }

    @Override // a.t.w
    public void a(View view) {
        this.f740a.add(view);
    }

    @Override // a.t.b0
    public void b(Drawable drawable) {
        this.f740a.add(drawable);
    }

    @Override // a.t.w
    public void c(View view) {
        this.f740a.remove(view);
    }

    @Override // a.t.b0
    public void d(Drawable drawable) {
        this.f740a.remove(drawable);
    }
}
