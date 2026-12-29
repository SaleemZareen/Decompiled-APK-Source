package com.fasterxml.jackson.core;

/* JADX INFO: loaded from: classes.dex */
public class JsonParseException extends JsonProcessingException {
    private static final long serialVersionUID = 2;
    protected com.fasterxml.jackson.core.o.g g;

    public JsonParseException(e eVar, String str) {
        super(str, eVar == null ? null : eVar.f());
    }

    public JsonParseException c(com.fasterxml.jackson.core.o.g gVar) {
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonProcessingException, java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        if (this.g == null) {
            return message;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(message);
        sb.append("\nRequest payload : ");
        this.g.toString();
        throw null;
    }

    public JsonParseException(e eVar, String str, Throwable th) {
        super(str, eVar == null ? null : eVar.f(), th);
    }
}
