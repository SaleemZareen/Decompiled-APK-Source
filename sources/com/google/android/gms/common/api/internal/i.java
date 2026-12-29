package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public interface i {
    void e(String str, LifecycleCallback lifecycleCallback);

    void startActivityForResult(Intent intent, int i);

    <T extends LifecycleCallback> T t(String str, Class<T> cls);

    Activity w();
}
