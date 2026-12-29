package com.fasterxml.jackson.core.io;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.Serializable;

/* JADX INFO: compiled from: InputDecorator.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class d implements Serializable {
    private static final long serialVersionUID = 1;

    public abstract InputStream a(c cVar, InputStream inputStream) throws IOException;

    public abstract Reader b(c cVar, Reader reader) throws IOException;
}
