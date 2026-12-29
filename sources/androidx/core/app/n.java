package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: TaskStackBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public final class n implements Iterable<Intent> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayList<Intent> f1489f = new ArrayList<>();
    private final Context g;

    /* JADX INFO: compiled from: TaskStackBuilder.java */
    public interface a {
        Intent getSupportParentActivityIntent();
    }

    private n(Context context) {
        this.g = context;
    }

    public static n e(Context context) {
        return new n(context);
    }

    public n b(Intent intent) {
        this.f1489f.add(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n c(Activity activity) {
        Intent supportParentActivityIntent = activity instanceof a ? ((a) activity).getSupportParentActivityIntent() : null;
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = g.a(activity);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(this.g.getPackageManager());
            }
            d(component);
            b(supportParentActivityIntent);
        }
        return this;
    }

    public n d(ComponentName componentName) {
        int size = this.f1489f.size();
        try {
            Intent intentB = g.b(this.g, componentName);
            while (intentB != null) {
                this.f1489f.add(size, intentB);
                intentB = g.b(this.g, intentB.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e2) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e2);
        }
    }

    public void f() {
        j(null);
    }

    @Override // java.lang.Iterable
    @Deprecated
    public Iterator<Intent> iterator() {
        return this.f1489f.iterator();
    }

    public void j(Bundle bundle) {
        if (this.f1489f.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        ArrayList<Intent> arrayList = this.f1489f;
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (androidx.core.content.a.l(this.g, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.g.startActivity(intent);
    }
}
