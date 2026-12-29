package a.c.b;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.app.d;
import java.util.ArrayList;

/* JADX INFO: compiled from: CustomTabsIntent.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Intent f142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f143b;

    /* JADX INFO: renamed from: a.c.b.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CustomTabsIntent.java */
    public static final class C0004a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Intent f144a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ArrayList<Bundle> f145b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bundle f146c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ArrayList<Bundle> f147d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f148e;

        public C0004a() {
            this(null);
        }

        public a a() {
            ArrayList<Bundle> arrayList = this.f145b;
            if (arrayList != null) {
                this.f144a.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList);
            }
            ArrayList<Bundle> arrayList2 = this.f147d;
            if (arrayList2 != null) {
                this.f144a.putParcelableArrayListExtra("android.support.customtabs.extra.TOOLBAR_ITEMS", arrayList2);
            }
            this.f144a.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f148e);
            return new a(this.f144a, this.f146c);
        }

        public C0004a(b bVar) {
            Intent intent = new Intent("android.intent.action.VIEW");
            this.f144a = intent;
            this.f145b = null;
            this.f146c = null;
            this.f147d = null;
            this.f148e = true;
            if (bVar != null) {
                bVar.b();
                throw null;
            }
            Bundle bundle = new Bundle();
            if (bVar != null) {
                bVar.a();
                throw null;
            }
            d.b(bundle, "android.support.customtabs.extra.SESSION", null);
            intent.putExtras(bundle);
        }
    }

    a(Intent intent, Bundle bundle) {
        this.f142a = intent;
        this.f143b = bundle;
    }

    public void a(Context context, Uri uri) {
        this.f142a.setData(uri);
        androidx.core.content.a.m(context, this.f142a, this.f143b);
    }
}
