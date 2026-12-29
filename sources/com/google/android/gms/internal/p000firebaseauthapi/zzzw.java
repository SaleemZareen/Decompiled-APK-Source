package com.google.android.gms.internal.p000firebaseauthapi;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class zzzw extends IOException {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private t f6257f;

    public zzzw(String str) {
        super(str);
    }

    static zzzw b() {
        return new zzzw("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    static zzzw c() {
        return new zzzw("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    static zzzw d() {
        return new zzzw("CodedInputStream encountered a malformed varint.");
    }

    static zzzw e() {
        return new zzzw("Protocol message contained an invalid tag (zero).");
    }

    static zzzw f() {
        return new zzzw("Protocol message end-group tag did not match expected tag.");
    }

    static zzzv g() {
        return new zzzv("Protocol message tag had invalid wire type.");
    }

    static zzzw h() {
        return new zzzw("Failed to parse the message.");
    }

    static zzzw i() {
        return new zzzw("Protocol message had invalid UTF-8.");
    }

    public final zzzw a(t tVar) {
        this.f6257f = tVar;
        return this;
    }
}
