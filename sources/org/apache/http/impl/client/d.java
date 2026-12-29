package org.apache.http.impl.client;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.http.conn.UnsupportedSchemeException;

/* JADX INFO: compiled from: BasicAuthCache.java */
/* JADX INFO: loaded from: classes2.dex */
public class d implements org.apache.http.client.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.apache.commons.logging.a f12689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<org.apache.http.l, byte[]> f12690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final org.apache.http.conn.p f12691c;

    public d(org.apache.http.conn.p pVar) {
        this.f12689a = org.apache.commons.logging.h.n(d.class);
        this.f12690b = new ConcurrentHashMap();
        this.f12691c = pVar == null ? org.apache.http.impl.conn.i.f12732a : pVar;
    }

    @Override // org.apache.http.client.a
    public org.apache.http.auth.c a(org.apache.http.l lVar) {
        org.apache.http.j0.a.i(lVar, "HTTP host");
        byte[] bArr = this.f12690b.get(d(lVar));
        if (bArr != null) {
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(new ByteArrayInputStream(bArr));
                org.apache.http.auth.c cVar = (org.apache.http.auth.c) objectInputStream.readObject();
                objectInputStream.close();
                return cVar;
            } catch (IOException e2) {
                if (this.f12689a.c()) {
                    this.f12689a.j("Unexpected I/O error while de-serializing auth scheme", e2);
                }
            } catch (ClassNotFoundException e3) {
                if (this.f12689a.c()) {
                    this.f12689a.j("Unexpected error while de-serializing auth scheme", e3);
                }
                return null;
            }
        }
        return null;
    }

    @Override // org.apache.http.client.a
    public void b(org.apache.http.l lVar) {
        org.apache.http.j0.a.i(lVar, "HTTP host");
        this.f12690b.remove(d(lVar));
    }

    @Override // org.apache.http.client.a
    public void c(org.apache.http.l lVar, org.apache.http.auth.c cVar) {
        org.apache.http.j0.a.i(lVar, "HTTP host");
        if (cVar == null) {
            return;
        }
        if (!(cVar instanceof Serializable)) {
            if (this.f12689a.d()) {
                this.f12689a.a("Auth scheme " + cVar.getClass() + " is not serializable");
                return;
            }
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(cVar);
            objectOutputStream.close();
            this.f12690b.put(d(lVar), byteArrayOutputStream.toByteArray());
        } catch (IOException e2) {
            if (this.f12689a.c()) {
                this.f12689a.j("Unexpected I/O error while serializing auth scheme", e2);
            }
        }
    }

    protected org.apache.http.l d(org.apache.http.l lVar) {
        if (lVar.d() <= 0) {
            try {
                return new org.apache.http.l(lVar.c(), this.f12691c.a(lVar), lVar.e());
            } catch (UnsupportedSchemeException unused) {
            }
        }
        return lVar;
    }

    public String toString() {
        return this.f12690b.toString();
    }

    public d() {
        this(null);
    }
}
