package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f5071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5072b;

    public r(Context context) {
        p.k(context);
        Resources resources = context.getResources();
        this.f5071a = resources;
        this.f5072b = resources.getResourcePackageName(com.google.android.gms.common.h.f4986a);
    }

    public String a(String str) {
        int identifier = this.f5071a.getIdentifier(str, "string", this.f5072b);
        if (identifier == 0) {
            return null;
        }
        return this.f5071a.getString(identifier);
    }
}
