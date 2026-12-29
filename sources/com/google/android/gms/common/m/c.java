package com.google.android.gms.common.m;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f5101b = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f5102a = null;

    public static b a(Context context) {
        return f5101b.b(context);
    }

    public final synchronized b b(Context context) {
        if (this.f5102a == null) {
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            this.f5102a = new b(context);
        }
        return this.f5102a;
    }
}
