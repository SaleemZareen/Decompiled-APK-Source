package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.g;

/* JADX INFO: compiled from: SavedStateRegistryController.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f2062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SavedStateRegistry f2063b = new SavedStateRegistry();

    private a(b bVar) {
        this.f2062a = bVar;
    }

    public static a a(b bVar) {
        return new a(bVar);
    }

    public SavedStateRegistry b() {
        return this.f2063b;
    }

    public void c(Bundle bundle) {
        g lifecycle = this.f2062a.getLifecycle();
        if (lifecycle.b() != g.b.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        lifecycle.a(new Recreator(this.f2062a));
        this.f2063b.b(lifecycle, bundle);
    }

    public void d(Bundle bundle) {
        this.f2063b.c(bundle);
    }
}
