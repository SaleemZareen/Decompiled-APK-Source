package com.google.protobuf;

/* JADX INFO: compiled from: GeneratedMessageInfoFactory.java */
/* JADX INFO: loaded from: classes.dex */
class w implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final w f9869a = new w();

    private w() {
    }

    public static w c() {
        return f9869a;
    }

    @Override // com.google.protobuf.p0
    public o0 a(Class<?> cls) {
        if (!x.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (o0) x.D(cls.asSubclass(x.class)).w();
        } catch (Exception e2) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e2);
        }
    }

    @Override // com.google.protobuf.p0
    public boolean b(Class<?> cls) {
        return x.class.isAssignableFrom(cls);
    }
}
