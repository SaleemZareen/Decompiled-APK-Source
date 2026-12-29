package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: ViewModelProviders.java */
/* JADX INFO: loaded from: classes.dex */
public class y {
    private static Activity a(Fragment fragment) {
        androidx.fragment.app.c activity = fragment.getActivity();
        if (activity != null) {
            return activity;
        }
        throw new IllegalStateException("Can't create ViewModelProvider for detached fragment");
    }

    private static Application b(Activity activity) {
        Application application = activity.getApplication();
        if (application != null) {
            return application;
        }
        throw new IllegalStateException("Your activity/fragment is not yet attached to Application. You can't request ViewModel before onCreate call.");
    }

    public static x c(Fragment fragment, x.b bVar) {
        Application applicationB = b(a(fragment));
        if (bVar == null) {
            bVar = x.a.b(applicationB);
        }
        return new x(fragment.getViewModelStore(), bVar);
    }
}
