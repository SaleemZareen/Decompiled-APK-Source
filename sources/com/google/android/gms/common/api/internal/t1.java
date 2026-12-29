package com.google.android.gms.common.api.internal;

import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public interface t1 {
    void a();

    void b();

    void c();

    void d();

    <A extends com.google.android.gms.common.api.a.b, R extends com.google.android.gms.common.api.h, T extends d<R, A>> T e(T t);

    boolean f(q qVar);

    void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    boolean h();

    <A extends com.google.android.gms.common.api.a.b, T extends d<? extends com.google.android.gms.common.api.h, A>> T i(T t);
}
