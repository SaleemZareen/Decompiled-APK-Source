package com.google.android.gms.internal.auth;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfa extends IOException {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a3 f5375f;

    public zzfa(IOException iOException) {
        super(iOException.getMessage(), iOException);
    }

    static zzfa a() {
        return new zzfa("Protocol message contained an invalid tag (zero).");
    }

    static zzfa b() {
        return new zzfa("Protocol message had invalid UTF-8.");
    }

    static zzfa c() {
        return new zzfa("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    static zzfa d() {
        return new zzfa("Failed to parse the message.");
    }

    static zzfa f() {
        return new zzfa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public final zzfa e(a3 a3Var) {
        this.f5375f = a3Var;
        return this;
    }

    public zzfa(String str) {
        super(str);
    }
}
