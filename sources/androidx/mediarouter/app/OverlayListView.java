package androidx.mediarouter.app;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.animation.Interpolator;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class OverlayListView extends ListView {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<a> f1782f;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private BitmapDrawable f1783a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f1784b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Rect f1785c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Interpolator f1786d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f1787e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Rect f1788f;
        private int g;
        private float h;
        private float i;
        private long j;
        private boolean k;
        private boolean l;
        private InterfaceC0068a m;

        /* JADX INFO: renamed from: androidx.mediarouter.app.OverlayListView$a$a, reason: collision with other inner class name */
        public interface InterfaceC0068a {
            void a();
        }

        public BitmapDrawable a() {
            return this.f1783a;
        }

        public boolean b(long j) {
            if (this.l) {
                return false;
            }
            float fMax = this.k ? Math.max(0.0f, Math.min(1.0f, (j - this.j) / this.f1787e)) : 0.0f;
            Interpolator interpolator = this.f1786d;
            float interpolation = interpolator == null ? fMax : interpolator.getInterpolation(fMax);
            int i = (int) (this.g * interpolation);
            Rect rect = this.f1785c;
            Rect rect2 = this.f1788f;
            rect.top = rect2.top + i;
            rect.bottom = rect2.bottom + i;
            float f2 = this.h;
            float f3 = f2 + ((this.i - f2) * interpolation);
            this.f1784b = f3;
            BitmapDrawable bitmapDrawable = this.f1783a;
            if (bitmapDrawable != null && rect != null) {
                bitmapDrawable.setAlpha((int) (f3 * 255.0f));
                this.f1783a.setBounds(this.f1785c);
            }
            if (this.k && fMax >= 1.0f) {
                this.l = true;
                InterfaceC0068a interfaceC0068a = this.m;
                if (interfaceC0068a != null) {
                    interfaceC0068a.a();
                }
            }
            return !this.l;
        }
    }

    public OverlayListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1782f = new ArrayList();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f1782f.size() > 0) {
            Iterator<a> it = this.f1782f.iterator();
            while (it.hasNext()) {
                a next = it.next();
                BitmapDrawable bitmapDrawableA = next.a();
                if (bitmapDrawableA != null) {
                    bitmapDrawableA.draw(canvas);
                }
                if (!next.b(getDrawingTime())) {
                    it.remove();
                }
            }
        }
    }
}
