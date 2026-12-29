package com.jbs.hk.c.activity;

import android.os.Bundle;
import androidx.appcompat.app.e;
import com.jbs.hk.c.R;
import com.jbs.hk.c.a.a;
import com.jbs.hk.c.g.i.j0;

/* JADX INFO: loaded from: classes.dex */
public class NitActivity extends e {
    public void i() {
        a.k(new j0());
    }

    @Override // androidx.appcompat.app.e, androidx.fragment.app.c, androidx.activity.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_nit);
        i();
    }
}
