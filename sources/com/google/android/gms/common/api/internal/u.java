package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class u {
    public static void a(Status status, com.google.android.gms.tasks.k<Void> kVar) {
        b(status, null, kVar);
    }

    public static <TResult> void b(Status status, TResult tresult, com.google.android.gms.tasks.k<TResult> kVar) {
        if (status.a2()) {
            kVar.c(tresult);
        } else {
            kVar.b(new ApiException(status));
        }
    }

    @Deprecated
    public static com.google.android.gms.tasks.j<Void> c(com.google.android.gms.tasks.j<Boolean> jVar) {
        return jVar.j(new n2());
    }

    public static <ResultT> boolean d(Status status, ResultT resultt, com.google.android.gms.tasks.k<ResultT> kVar) {
        return status.a2() ? kVar.e(resultt) : kVar.d(new ApiException(status));
    }
}
