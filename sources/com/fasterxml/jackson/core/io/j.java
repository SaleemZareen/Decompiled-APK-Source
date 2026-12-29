package com.fasterxml.jackson.core.io;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* JADX INFO: compiled from: SerializedString.java */
/* JADX INFO: loaded from: classes.dex */
public class j implements com.fasterxml.jackson.core.j, Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final String f4273f;
    protected byte[] g;
    protected transient String h;

    public j(String str) {
        if (str == null) {
            throw new IllegalStateException("Null String illegal for SerializedString");
        }
        this.f4273f = str;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        this.h = objectInputStream.readUTF();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeUTF(this.f4273f);
    }

    @Override // com.fasterxml.jackson.core.j
    public final byte[] a() {
        byte[] bArr = this.g;
        if (bArr != null) {
            return bArr;
        }
        byte[] bArrA = com.fasterxml.jackson.core.o.b.a(this.f4273f);
        this.g = bArrA;
        return bArrA;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        return this.f4273f.equals(((j) obj).f4273f);
    }

    @Override // com.fasterxml.jackson.core.j
    public final String getValue() {
        return this.f4273f;
    }

    public final int hashCode() {
        return this.f4273f.hashCode();
    }

    protected Object readResolve() {
        return new j(this.h);
    }

    public final String toString() {
        return this.f4273f;
    }
}
