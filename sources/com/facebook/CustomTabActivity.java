package com.facebook;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class CustomTabActivity extends Activity {
    public static final String g = CustomTabActivity.class.getSimpleName() + ".action_customTabRedirect";
    public static final String h = CustomTabActivity.class.getSimpleName() + ".action_destroy";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BroadcastReceiver f3666f;

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            CustomTabActivity.this.finish();
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == 0) {
            Intent intent2 = new Intent(g);
            intent2.putExtra(CustomTabMainActivity.j, getIntent().getDataString());
            a.p.a.a.b(this).d(intent2);
            this.f3666f = new a();
            a.p.a.a.b(this).c(this.f3666f, new IntentFilter(h));
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = new Intent(this, (Class<?>) CustomTabMainActivity.class);
        intent.setAction(g);
        intent.putExtra(CustomTabMainActivity.j, getIntent().getDataString());
        intent.addFlags(603979776);
        startActivityForResult(intent, 2);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        a.p.a.a.b(this).e(this.f3666f);
        super.onDestroy();
    }
}
