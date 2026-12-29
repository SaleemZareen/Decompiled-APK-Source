package com.google.firebase.database.t;

import android.util.Log;
import java.util.List;

/* JADX INFO: compiled from: AndroidLogger.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends b {
    public a(d.a aVar, List<String> list) {
        super(aVar, list);
    }

    @Override // com.google.firebase.database.t.b
    protected String c(d.a aVar, String str, String str2, long j) {
        return str2;
    }

    @Override // com.google.firebase.database.t.b
    protected void d(String str, String str2) {
        Log.d(str, str2);
    }

    @Override // com.google.firebase.database.t.b
    protected void e(String str, String str2) {
        Log.e(str, str2);
    }

    @Override // com.google.firebase.database.t.b
    protected void f(String str, String str2) {
        Log.i(str, str2);
    }

    @Override // com.google.firebase.database.t.b
    protected void h(String str, String str2) {
        Log.w(str, str2);
    }
}
