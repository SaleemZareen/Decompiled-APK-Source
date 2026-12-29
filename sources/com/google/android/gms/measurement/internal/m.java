package com.google.android.gms.measurement.internal;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import java.io.IOException;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class m extends j5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f6956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f6957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AccountManager f6958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Boolean f6959f;
    private long g;

    m(o4 o4Var) {
        super(o4Var);
    }

    @Override // com.google.android.gms.measurement.internal.j5
    protected final boolean i() {
        Calendar calendar = Calendar.getInstance();
        this.f6956c = TimeUnit.MINUTES.convert(calendar.get(15) + calendar.get(16), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        String lowerCase = language.toLowerCase(locale2);
        String lowerCase2 = locale.getCountry().toLowerCase(locale2);
        StringBuilder sb = new StringBuilder(String.valueOf(lowerCase).length() + 1 + String.valueOf(lowerCase2).length());
        sb.append(lowerCase);
        sb.append("-");
        sb.append(lowerCase2);
        this.f6957d = sb.toString();
        return false;
    }

    public final long o() {
        l();
        return this.f6956c;
    }

    public final String p() {
        l();
        return this.f6957d;
    }

    final long q() {
        h();
        return this.g;
    }

    final void r() {
        h();
        this.f6959f = null;
        this.g = 0L;
    }

    final boolean s() {
        h();
        long jA = this.f6902a.b().a();
        if (jA - this.g > 86400000) {
            this.f6959f = null;
        }
        Boolean bool = this.f6959f;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (androidx.core.content.a.a(this.f6902a.f(), "android.permission.GET_ACCOUNTS") != 0) {
            this.f6902a.a().s().a("Permission error checking for dasher/unicorn accounts");
            this.g = jA;
            this.f6959f = Boolean.FALSE;
            return false;
        }
        if (this.f6958e == null) {
            this.f6958e = AccountManager.get(this.f6902a.f());
        }
        try {
            Account[] result = this.f6958e.getAccountsByTypeAndFeatures("com.google", new String[]{"service_HOSTED"}, null, null).getResult();
            if (result != null && result.length > 0) {
                this.f6959f = Boolean.TRUE;
                this.g = jA;
                return true;
            }
            Account[] result2 = this.f6958e.getAccountsByTypeAndFeatures("com.google", new String[]{"service_uca"}, null, null).getResult();
            if (result2 != null && result2.length > 0) {
                this.f6959f = Boolean.TRUE;
                this.g = jA;
                return true;
            }
            this.g = jA;
            this.f6959f = Boolean.FALSE;
            return false;
        } catch (AuthenticatorException | OperationCanceledException | IOException e2) {
            this.f6902a.a().p().b("Exception checking account types", e2);
        }
    }
}
