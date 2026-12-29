package a.t;

import android.view.ViewGroup;

/* JADX INFO: compiled from: Scene.java */
/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ViewGroup f710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Runnable f711b;

    public static l b(ViewGroup viewGroup) {
        return (l) viewGroup.getTag(j.f690c);
    }

    static void c(ViewGroup viewGroup, l lVar) {
        viewGroup.setTag(j.f690c, lVar);
    }

    public void a() {
        Runnable runnable;
        if (b(this.f710a) != this || (runnable = this.f711b) == null) {
            return;
        }
        runnable.run();
    }
}
