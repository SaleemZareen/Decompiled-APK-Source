package com.google.android.gms.internal.auth;

import android.util.Base64;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
public final class a5 implements y4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l0 f5239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l0 f5240b;

    static {
        h0 h0VarA = new h0(z.a("com.google.android.gms.auth_account")).b().a();
        h0VarA.c("getTokenRefactor__account_data_service_sample_percentage", 0.0d);
        h0VarA.e("getTokenRefactor__account_data_service_tokenAPI_usable", true);
        h0VarA.d("getTokenRefactor__account_manager_timeout_seconds", 20L);
        h0VarA.d("getTokenRefactor__android_id_shift", 0L);
        h0VarA.e("getTokenRefactor__authenticator_logic_improved", false);
        try {
            f5239a = h0VarA.f("getTokenRefactor__blocked_packages", w4.j(Base64.decode("ChNjb20uYW5kcm9pZC52ZW5kaW5nCiBjb20uZ29vZ2xlLmFuZHJvaWQuYXBwcy5tZWV0aW5ncwohY29tLmdvb2dsZS5hbmRyb2lkLmFwcHMubWVzc2FnaW5n", 3)), z4.f5374a);
            h0VarA.e("getTokenRefactor__chimera_get_token_evolved", true);
            h0VarA.d("getTokenRefactor__clear_token_timeout_seconds", 20L);
            h0VarA.d("getTokenRefactor__default_task_timeout_seconds", 20L);
            h0VarA.e("getTokenRefactor__gaul_accounts_api_evolved", false);
            f5240b = h0VarA.e("getTokenRefactor__gaul_token_api_evolved", false);
            h0VarA.d("getTokenRefactor__get_token_timeout_seconds", 120L);
            h0VarA.e("getTokenRefactor__gms_account_authenticator_evolved", true);
            h0VarA.c("getTokenRefactor__gms_account_authenticator_sample_percentage", 0.0d);
        } catch (Exception e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // com.google.android.gms.internal.auth.y4
    public final w4 zza() {
        return (w4) f5239a.b();
    }

    @Override // com.google.android.gms.internal.auth.y4
    public final boolean zzc() {
        return ((Boolean) f5240b.b()).booleanValue();
    }
}
