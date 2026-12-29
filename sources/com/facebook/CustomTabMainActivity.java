package com.facebook;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class CustomTabMainActivity extends Activity {
    public static final String h = CustomTabMainActivity.class.getSimpleName() + ".extra_params";
    public static final String i = CustomTabMainActivity.class.getSimpleName() + ".extra_chromePackage";
    public static final String j = CustomTabMainActivity.class.getSimpleName() + ".extra_url";
    public static final String k = CustomTabMainActivity.class.getSimpleName() + ".action_refresh";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f3668f = true;
    private BroadcastReceiver g;

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intent intent2 = new Intent(CustomTabMainActivity.this, (Class<?>) CustomTabMainActivity.class);
            intent2.setAction(CustomTabMainActivity.k);
            String str = CustomTabMainActivity.j;
            intent2.putExtra(str, intent.getStringExtra(str));
            intent2.addFlags(603979776);
            CustomTabMainActivity.this.startActivity(intent2);
        }
    }

    private void a(int i2, Intent intent) {
        a.p.a.a.b(this).e(this.g);
        if (intent != null) {
            setResult(i2, intent);
        } else {
            setResult(i2);
        }
        finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String str = CustomTabActivity.g;
        if (str.equals(getIntent().getAction())) {
            setResult(0);
            finish();
        } else if (bundle == null) {
            Bundle bundleExtra = getIntent().getBundleExtra(h);
            new com.facebook.internal.e("oauth", bundleExtra).a(this, getIntent().getStringExtra(i));
            this.f3668f = false;
            this.g = new a();
            a.p.a.a.b(this).c(this.g, new IntentFilter(str));
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (k.equals(intent.getAction())) {
            a.p.a.a.b(this).d(new Intent(CustomTabActivity.h));
            a(-1, intent);
        } else if (CustomTabActivity.g.equals(intent.getAction())) {
            a(-1, intent);
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.f3668f) {
            a(0, null);
        }
        this.f3668f = true;
    }
}
