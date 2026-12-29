package com.google.firebase.database;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Objects;

/* JADX INFO: compiled from: DatabaseReference.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends l {
    c(com.google.firebase.database.s.n nVar, com.google.firebase.database.s.l lVar) {
        super(nVar, lVar);
    }

    public c e(String str) {
        Objects.requireNonNull(str, "Can't pass null for argument 'pathString' in child()");
        if (c().isEmpty()) {
            com.google.firebase.database.s.h0.m.c(str);
        } else {
            com.google.firebase.database.s.h0.m.b(str);
        }
        return new c(this.f8576a, c().M(new com.google.firebase.database.s.l(str)));
    }

    public boolean equals(Object obj) {
        return (obj instanceof c) && toString().equals(obj.toString());
    }

    public String f() {
        if (c().isEmpty()) {
            return null;
        }
        return c().R().g();
    }

    public c g() {
        com.google.firebase.database.s.l lVarV = c().V();
        if (lVarV != null) {
            return new c(this.f8576a, lVarV);
        }
        return null;
    }

    public int hashCode() {
        return toString().hashCode();
    }

    public String toString() {
        c cVarG = g();
        if (cVarG == null) {
            return this.f8576a.toString();
        }
        try {
            return cVarG.toString() + "/" + URLEncoder.encode(f(), "UTF-8").replace("+", "%20");
        } catch (UnsupportedEncodingException e2) {
            throw new DatabaseException("Failed to URLEncode key: " + f(), e2);
        }
    }
}
