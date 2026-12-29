package com.google.firebase.database.s;

/* JADX INFO: compiled from: DatabaseConfig.java */
/* JADX INFO: loaded from: classes.dex */
public class h extends g {
    public void F(a aVar) {
        this.f8769c = aVar;
    }

    public synchronized void G(com.google.firebase.c cVar) {
        this.k = cVar;
    }

    public synchronized void H(String str) {
        a();
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Session identifier is not allowed to be empty or null!");
        }
        this.f8771e = str;
    }
}
