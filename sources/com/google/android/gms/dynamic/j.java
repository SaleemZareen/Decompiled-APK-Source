package com.google.android.gms.dynamic;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.View;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class j implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ Context f5213f;
    final /* synthetic */ Intent g;

    j(Context context, Intent intent) {
        this.f5213f = context;
        this.g = intent;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            this.f5213f.startActivity(this.g);
        } catch (ActivityNotFoundException e2) {
            Log.e("DeferredLifecycleHelper", "Failed to start resolution intent", e2);
        }
    }
}
