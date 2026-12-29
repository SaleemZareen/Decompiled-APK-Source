package com.facebook.internal;

import java.util.Collection;

/* JADX INFO: compiled from: ServerProtocol.java */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Collection<String> f3866a = x.p0("service_disabled", "AndroidAuthKillSwitchException");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Collection<String> f3867b = x.p0("access_denied", "OAuthAccessDeniedException");

    public static final String a() {
        return "v5.0";
    }

    public static final String b() {
        return String.format("m.%s", com.facebook.h.n());
    }

    public static final String c() {
        return String.format("https://graph.%s", com.facebook.h.n());
    }

    public static final String d() {
        return String.format("https://graph-video.%s", com.facebook.h.n());
    }
}
