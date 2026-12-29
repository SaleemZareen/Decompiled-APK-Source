package com.google.android.gms.tasks;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class DuplicateTaskCompletionException extends IllegalStateException {
    private DuplicateTaskCompletionException(String str, Throwable th) {
        super(str, th);
    }

    public static IllegalStateException a(j<?> jVar) {
        String strConcat;
        if (!jVar.r()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception excN = jVar.n();
        if (excN != null) {
            strConcat = "failure";
        } else if (jVar.s()) {
            String strValueOf = String.valueOf(jVar.o());
            String.valueOf(strValueOf).length();
            strConcat = "result ".concat(String.valueOf(strValueOf));
        } else {
            strConcat = jVar.q() ? "cancellation" : "unknown issue";
        }
        return new DuplicateTaskCompletionException(strConcat.length() != 0 ? "Complete with: ".concat(strConcat) : new String("Complete with: "), excN);
    }
}
