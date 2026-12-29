package com.google.android.gms.common.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final o0 f5065a = new l0();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public interface a<R extends com.google.android.gms.common.api.h, T> {
        T a(R r);
    }

    public static <R extends com.google.android.gms.common.api.h, T> com.google.android.gms.tasks.j<T> a(com.google.android.gms.common.api.e<R> eVar, a<R, T> aVar) {
        o0 o0Var = f5065a;
        com.google.android.gms.tasks.k kVar = new com.google.android.gms.tasks.k();
        eVar.b(new m0(eVar, kVar, aVar, o0Var));
        return kVar.a();
    }

    public static <R extends com.google.android.gms.common.api.h> com.google.android.gms.tasks.j<Void> b(com.google.android.gms.common.api.e<R> eVar) {
        return a(eVar, new n0());
    }
}
