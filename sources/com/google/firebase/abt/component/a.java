package com.google.firebase.abt.component;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: AbtComponent.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, com.google.firebase.abt.b> f7893a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f7894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.analytics.a.a f7895c;

    protected a(Context context, com.google.firebase.analytics.a.a aVar) {
        this.f7894b = context;
        this.f7895c = aVar;
    }

    protected com.google.firebase.abt.b a(String str) {
        return new com.google.firebase.abt.b(this.f7894b, this.f7895c, str);
    }

    public synchronized com.google.firebase.abt.b b(String str) {
        if (!this.f7893a.containsKey(str)) {
            this.f7893a.put(str, a(str));
        }
        return this.f7893a.get(str);
    }
}
