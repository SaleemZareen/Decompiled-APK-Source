package org.apache.http.impl.auth;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.f0.u;

/* JADX INFO: compiled from: RFC2617Scheme.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o extends a implements Serializable {
    private static final long serialVersionUID = -2845454858205884623L;
    private final Map<String, String> g;
    private transient Charset h;

    public o(Charset charset) {
        this.g = new HashMap();
        this.h = charset == null ? org.apache.http.b.f12437b : charset;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Charset charsetA = org.apache.http.j0.e.a(objectInputStream.readUTF());
        this.h = charsetA;
        if (charsetA == null) {
            this.h = org.apache.http.b.f12437b;
        }
        this.f12635f = (org.apache.http.auth.j) objectInputStream.readObject();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeUTF(this.h.name());
        objectOutputStream.writeObject(this.f12635f);
    }

    @Override // org.apache.http.auth.c
    public String e() {
        return l("realm");
    }

    @Override // org.apache.http.impl.auth.a
    protected void i(org.apache.http.j0.d dVar, int i, int i2) throws MalformedChallengeException {
        org.apache.http.e[] eVarArrA = org.apache.http.f0.f.f12599b.a(dVar, new u(i, dVar.length()));
        this.g.clear();
        for (org.apache.http.e eVar : eVarArrA) {
            this.g.put(eVar.getName().toLowerCase(Locale.ROOT), eVar.getValue());
        }
    }

    String j(org.apache.http.o oVar) {
        String str = (String) oVar.getParams().h("http.auth.credential-charset");
        return str == null ? k().name() : str;
    }

    public Charset k() {
        Charset charset = this.h;
        return charset != null ? charset : org.apache.http.b.f12437b;
    }

    public String l(String str) {
        if (str == null) {
            return null;
        }
        return this.g.get(str.toLowerCase(Locale.ROOT));
    }

    protected Map<String, String> m() {
        return this.g;
    }

    public o() {
        this(org.apache.http.b.f12437b);
    }
}
