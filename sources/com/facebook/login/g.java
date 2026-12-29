package com.facebook.login;

import com.facebook.AccessToken;
import java.util.Set;

/* JADX INFO: compiled from: LoginResult.java */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AccessToken f3949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<String> f3950b;

    public g(AccessToken accessToken, Set<String> set, Set<String> set2) {
        this.f3949a = accessToken;
        this.f3950b = set;
    }

    public AccessToken a() {
        return this.f3949a;
    }

    public Set<String> b() {
        return this.f3950b;
    }
}
