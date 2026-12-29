package org.apache.http.auth;

import java.io.Serializable;
import java.security.Principal;
import org.ietf.jgss.GSSCredential;

/* JADX INFO: compiled from: KerberosCredentials.java */
/* JADX INFO: loaded from: classes2.dex */
public class m implements l, Serializable {
    private static final long serialVersionUID = 487421613855550713L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final GSSCredential f12433f;

    @Override // org.apache.http.auth.l
    public String a() {
        return null;
    }

    @Override // org.apache.http.auth.l
    public Principal b() {
        return null;
    }

    public GSSCredential c() {
        return this.f12433f;
    }
}
