package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* JADX INFO: compiled from: WrappedDrawableState.java */
/* JADX INFO: loaded from: classes.dex */
final class f extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f1527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Drawable.ConstantState f1528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ColorStateList f1529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    PorterDuff.Mode f1530d;

    f(f fVar) {
        this.f1529c = null;
        this.f1530d = d.l;
        if (fVar != null) {
            this.f1527a = fVar.f1527a;
            this.f1528b = fVar.f1528b;
            this.f1529c = fVar.f1529c;
            this.f1530d = fVar.f1530d;
        }
    }

    boolean a() {
        return this.f1528b != null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        int i = this.f1527a;
        Drawable.ConstantState constantState = this.f1528b;
        return i | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return newDrawable(null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        return Build.VERSION.SDK_INT >= 21 ? new e(this, resources) : new d(this, resources);
    }
}
