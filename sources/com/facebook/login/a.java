package com.facebook.login;

/* JADX INFO: compiled from: DefaultAudience.java */
/* JADX INFO: loaded from: classes.dex */
public enum a {
    NONE(null),
    ONLY_ME("only_me"),
    FRIENDS("friends"),
    EVERYONE("everyone");


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f3929f;

    a(String str) {
        this.f3929f = str;
    }

    public String a() {
        return this.f3929f;
    }
}
