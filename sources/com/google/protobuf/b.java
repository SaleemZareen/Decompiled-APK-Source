package com.google.protobuf;

import com.google.protobuf.q0;

/* JADX INFO: compiled from: AbstractParser.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b<MessageType extends q0> implements y0<MessageType> {
    static {
        o.b();
    }

    private MessageType c(MessageType messagetype) throws InvalidProtocolBufferException {
        if (messagetype == null || messagetype.a()) {
            return messagetype;
        }
        InvalidProtocolBufferException invalidProtocolBufferExceptionA = d(messagetype).a();
        invalidProtocolBufferExceptionA.i(messagetype);
        throw invalidProtocolBufferExceptionA;
    }

    private UninitializedMessageException d(MessageType messagetype) {
        return messagetype instanceof a ? ((a) messagetype).t() : new UninitializedMessageException(messagetype);
    }

    @Override // com.google.protobuf.y0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public MessageType a(h hVar, o oVar) throws InvalidProtocolBufferException {
        MessageType messagetype = (MessageType) f(hVar, oVar);
        c(messagetype);
        return messagetype;
    }

    public MessageType f(h hVar, o oVar) throws InvalidProtocolBufferException {
        try {
            i iVarR = hVar.r();
            MessageType messagetypeB = b(iVarR, oVar);
            try {
                iVarR.a(0);
                return messagetypeB;
            } catch (InvalidProtocolBufferException e2) {
                e2.i(messagetypeB);
                throw e2;
            }
        } catch (InvalidProtocolBufferException e3) {
            throw e3;
        }
    }
}
