package com.google.protobuf;

import com.google.protobuf.x;
import com.google.protobuf.x.a;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: GeneratedMessageLite.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class x<MessageType extends x<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends com.google.protobuf.a<MessageType, BuilderType> {
    private static Map<Object, x<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    protected m1 unknownFields = m1.c();
    protected int memoizedSerializedSize = -1;

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class a<MessageType extends x<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends com.google.protobuf.a.AbstractC0293a<MessageType, BuilderType> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final MessageType f9870f;
        protected MessageType g;
        protected boolean h = false;

        protected a(MessageType messagetype) {
            this.f9870f = messagetype;
            this.g = (MessageType) messagetype.y(f.NEW_MUTABLE_INSTANCE);
        }

        private void K(MessageType messagetype, MessageType messagetype2) {
            b1.a().e(messagetype).c(messagetype, messagetype2);
        }

        @Override // com.google.protobuf.q0.a
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public MessageType l0() {
            if (this.h) {
                return this.g;
            }
            this.g.H();
            this.h = true;
            return this.g;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public BuilderType clone() {
            com.google.firebase.perf.i.m.b bVar = (BuilderType) e().l();
            bVar.J(l0());
            return bVar;
        }

        protected final void C() {
            if (this.h) {
                F();
                this.h = false;
            }
        }

        protected void F() {
            MessageType messagetype = (MessageType) this.g.y(f.NEW_MUTABLE_INSTANCE);
            K(messagetype, this.g);
            this.g = messagetype;
        }

        @Override // com.google.protobuf.r0
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public MessageType e() {
            return this.f9870f;
        }

        protected BuilderType H(MessageType messagetype) {
            J(messagetype);
            return this;
        }

        public BuilderType J(MessageType messagetype) {
            C();
            K(this.g, messagetype);
            return this;
        }

        @Override // com.google.protobuf.a.AbstractC0293a
        protected /* bridge */ /* synthetic */ com.google.protobuf.a.AbstractC0293a v(com.google.protobuf.a aVar) {
            H((x) aVar);
            return this;
        }

        @Override // com.google.protobuf.q0.a
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final MessageType b() {
            MessageType messagetype = (MessageType) l0();
            if (messagetype.a()) {
                return messagetype;
            }
            throw com.google.protobuf.a.AbstractC0293a.y(messagetype);
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    protected static class b<T extends x<T, ?>> extends com.google.protobuf.b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final T f9871a;

        public b(T t) {
            this.f9871a = t;
        }

        @Override // com.google.protobuf.y0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public T b(i iVar, o oVar) throws InvalidProtocolBufferException {
            return (T) x.M(this.f9871a, iVar, oVar);
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType extends Object<MessageType, BuilderType>> extends x<MessageType, BuilderType> implements Object<MessageType, BuilderType> {
        protected t<d> extensions = t.h();

        t<d> P() {
            if (this.extensions.o()) {
                this.extensions = this.extensions.clone();
            }
            return this.extensions;
        }

        @Override // com.google.protobuf.x, com.google.protobuf.r0
        public /* bridge */ /* synthetic */ q0 e() {
            return super.e();
        }

        @Override // com.google.protobuf.x, com.google.protobuf.q0
        public /* bridge */ /* synthetic */ q0.a g() {
            return super.g();
        }

        @Override // com.google.protobuf.x, com.google.protobuf.q0
        public /* bridge */ /* synthetic */ q0.a l() {
            return super.l();
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    static final class d implements t.b<d> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final z.d<?> f9872f;
        final int g;
        final r1.b h;
        final boolean i;
        final boolean j;

        @Override // com.google.protobuf.t.b
        public r1.c D() {
            return this.h.a();
        }

        @Override // com.google.protobuf.t.b
        public boolean E() {
            return this.j;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return this.g - dVar.g;
        }

        @Override // com.google.protobuf.t.b
        public int c() {
            return this.g;
        }

        public z.d<?> g() {
            return this.f9872f;
        }

        @Override // com.google.protobuf.t.b
        public boolean o() {
            return this.i;
        }

        @Override // com.google.protobuf.t.b
        public r1.b r() {
            return this.h;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.t.b
        public q0.a z(q0.a aVar, q0 q0Var) {
            a aVar2 = (a) aVar;
            aVar2.J((x) q0Var);
            return aVar2;
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static class e<ContainingType extends q0, Type> extends m<ContainingType, Type> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final q0 f9873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final d f9874b;

        public r1.b a() {
            return this.f9874b.r();
        }

        public q0 b() {
            return this.f9873a;
        }

        public int c() {
            return this.f9874b.c();
        }

        public boolean d() {
            return this.f9874b.i;
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public enum f {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    protected static z.g B() {
        return y.f();
    }

    protected static <E> z.i<E> C() {
        return c1.d();
    }

    static <T extends x<?, ?>> T D(Class<T> cls) {
        x<?, ?> xVar = defaultInstanceMap.get(cls);
        if (xVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                xVar = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (xVar == null) {
            xVar = (T) ((x) p1.i(cls)).e();
            if (xVar == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, xVar);
        }
        return (T) xVar;
    }

    static Object F(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e2);
        } catch (InvocationTargetException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static final <T extends x<T, ?>> boolean G(T t, boolean z) {
        byte bByteValue = ((Byte) t.y(f.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zF = b1.a().e(t).f(t);
        if (z) {
            t.z(f.SET_MEMOIZED_IS_INITIALIZED, zF ? t : null);
        }
        return zF;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.protobuf.z$g] */
    protected static z.g I(z.g gVar) {
        int size = gVar.size();
        return gVar.p2(size == 0 ? 10 : size * 2);
    }

    protected static <E> z.i<E> J(z.i<E> iVar) {
        int size = iVar.size();
        return iVar.p2(size == 0 ? 10 : size * 2);
    }

    protected static Object L(q0 q0Var, String str, Object[] objArr) {
        return new d1(q0Var, str, objArr);
    }

    static <T extends x<T, ?>> T M(T t, i iVar, o oVar) throws InvalidProtocolBufferException {
        T t2 = (T) t.y(f.NEW_MUTABLE_INSTANCE);
        try {
            f1 f1VarE = b1.a().e(t2);
            f1VarE.h(t2, j.Q(iVar), oVar);
            f1VarE.e(t2);
            return t2;
        } catch (IOException e2) {
            if (e2.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e2.getCause());
            }
            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2.getMessage());
            invalidProtocolBufferException.i(t2);
            throw invalidProtocolBufferException;
        } catch (RuntimeException e3) {
            if (e3.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e3.getCause());
            }
            throw e3;
        }
    }

    protected static <T extends x<?, ?>> void N(Class<T> cls, T t) {
        defaultInstanceMap.put(cls, t);
    }

    protected abstract Object A(f fVar, Object obj, Object obj2);

    @Override // com.google.protobuf.r0
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public final MessageType e() {
        return (MessageType) y(f.GET_DEFAULT_INSTANCE);
    }

    protected void H() {
        b1.a().e(this).e(this);
    }

    @Override // com.google.protobuf.q0
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final BuilderType l() {
        return (BuilderType) y(f.NEW_BUILDER);
    }

    @Override // com.google.protobuf.q0
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public final BuilderType g() {
        BuilderType buildertype = (BuilderType) y(f.NEW_BUILDER);
        buildertype.J(this);
        return buildertype;
    }

    @Override // com.google.protobuf.r0
    public final boolean a() {
        return G(this, true);
    }

    @Override // com.google.protobuf.q0
    public int d() {
        if (this.memoizedSerializedSize == -1) {
            this.memoizedSerializedSize = b1.a().e(this).i(this);
        }
        return this.memoizedSerializedSize;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return b1.a().e(this).a(this, (x) obj);
        }
        return false;
    }

    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iB = b1.a().e(this).b(this);
        this.memoizedHashCode = iB;
        return iB;
    }

    @Override // com.google.protobuf.q0
    public void i(CodedOutputStream codedOutputStream) throws IOException {
        b1.a().e(this).d(this, k.P(codedOutputStream));
    }

    @Override // com.google.protobuf.a
    int j() {
        return this.memoizedSerializedSize;
    }

    @Override // com.google.protobuf.q0
    public final y0<MessageType> q() {
        return (y0) y(f.GET_PARSER);
    }

    public String toString() {
        return s0.e(this, super.toString());
    }

    @Override // com.google.protobuf.a
    void u(int i) {
        this.memoizedSerializedSize = i;
    }

    Object w() throws Exception {
        return y(f.BUILD_MESSAGE_INFO);
    }

    protected final <MessageType extends x<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType x() {
        return (BuilderType) y(f.NEW_BUILDER);
    }

    protected Object y(f fVar) {
        return A(fVar, null, null);
    }

    protected Object z(f fVar, Object obj) {
        return A(fVar, obj, null);
    }
}
