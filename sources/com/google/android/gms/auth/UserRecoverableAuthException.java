package com.google.android.gms.auth;

import android.content.Intent;
import com.google.android.gms.common.annotation.KeepName;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
@KeepName
public class UserRecoverableAuthException extends GoogleAuthException {
    public UserRecoverableAuthException(String str, Intent intent) {
        super(str);
    }
}
