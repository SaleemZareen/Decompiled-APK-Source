package com.android.volley;

import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public class AuthFailureError extends VolleyError {
    private Intent g;

    public AuthFailureError() {
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.g != null ? "User needs to (re)enter credentials." : super.getMessage();
    }

    public AuthFailureError(h hVar) {
        super(hVar);
    }
}
