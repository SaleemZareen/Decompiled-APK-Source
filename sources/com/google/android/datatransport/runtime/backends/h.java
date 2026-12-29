package com.google.android.datatransport.runtime.backends;

import android.content.Context;

/* JADX INFO: compiled from: CreationContext.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static h a(Context context, b.d.a.a.i.y.a aVar, b.d.a.a.i.y.a aVar2, String str) {
        return new c(context, aVar, aVar2, str);
    }

    public abstract Context b();

    public abstract String c();

    public abstract b.d.a.a.i.y.a d();

    public abstract b.d.a.a.i.y.a e();
}
