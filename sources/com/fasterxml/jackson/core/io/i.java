package com.fasterxml.jackson.core.io;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.Writer;

/* JADX INFO: compiled from: OutputDecorator.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class i implements Serializable {
    public abstract OutputStream a(c cVar, OutputStream outputStream) throws IOException;

    public abstract Writer b(c cVar, Writer writer) throws IOException;
}
