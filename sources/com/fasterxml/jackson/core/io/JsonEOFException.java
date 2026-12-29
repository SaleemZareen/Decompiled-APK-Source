package com.fasterxml.jackson.core.io;

import com.fasterxml.jackson.core.JsonParseException;

/* JADX INFO: loaded from: classes.dex */
public class JsonEOFException extends JsonParseException {
    private static final long serialVersionUID = 1;

    public JsonEOFException(com.fasterxml.jackson.core.e eVar, com.fasterxml.jackson.core.g gVar, String str) {
        super(eVar, str);
    }
}
