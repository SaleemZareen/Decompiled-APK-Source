package a.h.l;

import android.content.Context;
import android.os.Build;
import android.view.PointerIcon;

/* JADX INFO: compiled from: PointerIconCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f489a;

    private s(Object obj) {
        this.f489a = obj;
    }

    public static s b(Context context, int i) {
        return Build.VERSION.SDK_INT >= 24 ? new s(PointerIcon.getSystemIcon(context, i)) : new s(null);
    }

    public Object a() {
        return this.f489a;
    }
}
