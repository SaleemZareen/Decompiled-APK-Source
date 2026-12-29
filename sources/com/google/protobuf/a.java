package com.google.protobuf;

import com.google.protobuf.a;
import com.google.protobuf.a.AbstractC0293a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: AbstractMessageLite.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<MessageType extends a<MessageType, BuilderType>, BuilderType extends AbstractC0293a<MessageType, BuilderType>> implements q0 {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: com.google.protobuf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractMessageLite.java */
    public static abstract class AbstractC0293a<MessageType extends a<MessageType, BuilderType>, BuilderType extends AbstractC0293a<MessageType, BuilderType>> implements q0.a {
        protected static <T> void t(Iterable<T> iterable, List<? super T> list) {
            z.a(iterable);
            if (!(iterable instanceof f0)) {
                if (iterable instanceof z0) {
                    list.addAll((Collection) iterable);
                    return;
                } else {
                    u(iterable, list);
                    return;
                }
            }
            List<?> listS1 = ((f0) iterable).s1();
            f0 f0Var = (f0) list;
            int size = list.size();
            for (Object obj : listS1) {
                if (obj == null) {
                    String str = "Element at index " + (f0Var.size() - size) + " is null.";
                    for (int size2 = f0Var.size() - 1; size2 >= size; size2--) {
                        f0Var.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof h) {
                    f0Var.h0((h) obj);
                } else {
                    f0Var.add((String) obj);
                }
            }
        }

        private static <T> void u(Iterable<T> iterable, List<? super T> list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (T t : iterable) {
                if (t == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(t);
            }
        }

        protected static UninitializedMessageException y(q0 q0Var) {
            return new UninitializedMessageException(q0Var);
        }

        @Override // com.google.protobuf.q0.a
        public /* bridge */ /* synthetic */ q0.a R(q0 q0Var) {
            w(q0Var);
            return this;
        }

        protected abstract BuilderType v(MessageType messagetype);

        public BuilderType w(q0 q0Var) {
            if (!e().getClass().isInstance(q0Var)) {
                throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
            }
            v((a) q0Var);
            return this;
        }
    }

    protected static <T> void f(Iterable<T> iterable, List<? super T> list) {
        AbstractC0293a.t(iterable, list);
    }

    private String o(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    int j() {
        throw new UnsupportedOperationException();
    }

    int n(f1 f1Var) {
        int iJ = j();
        if (iJ != -1) {
            return iJ;
        }
        int i = f1Var.i(this);
        u(i);
        return i;
    }

    @Override // com.google.protobuf.q0
    public h p() {
        try {
            h.g gVarQ = h.q(d());
            i(gVarQ.b());
            return gVarQ.a();
        } catch (IOException e2) {
            throw new RuntimeException(o("ByteString"), e2);
        }
    }

    UninitializedMessageException t() {
        return new UninitializedMessageException(this);
    }

    void u(int i) {
        throw new UnsupportedOperationException();
    }

    public byte[] v() {
        try {
            byte[] bArr = new byte[d()];
            CodedOutputStream codedOutputStreamD0 = CodedOutputStream.d0(bArr);
            i(codedOutputStreamD0);
            codedOutputStreamD0.c();
            return bArr;
        } catch (IOException e2) {
            throw new RuntimeException(o("byte array"), e2);
        }
    }
}
