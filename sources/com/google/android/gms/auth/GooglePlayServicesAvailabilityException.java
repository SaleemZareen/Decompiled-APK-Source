package com.google.android.gms.auth;

import android.content.Intent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
public class GooglePlayServicesAvailabilityException extends UserRecoverableAuthException {
    GooglePlayServicesAvailabilityException(int i, String str, Intent intent) {
        super(str, intent);
    }
}
