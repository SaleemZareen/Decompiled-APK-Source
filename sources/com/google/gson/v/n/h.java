package com.google.gson.v.n;

import com.google.gson.s;
import com.google.gson.t;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: ObjectTypeAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public final class h extends s<Object> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f9683b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.gson.f f9684a;

    /* JADX INFO: compiled from: ObjectTypeAdapter.java */
    static class a implements t {
        a() {
        }

        @Override // com.google.gson.t
        public <T> s<T> a(com.google.gson.f fVar, com.google.gson.w.a<T> aVar) {
            if (aVar.c() == Object.class) {
                return new h(fVar);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: ObjectTypeAdapter.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9685a;

        static {
            int[] iArr = new int[com.google.gson.stream.b.values().length];
            f9685a = iArr;
            try {
                iArr[com.google.gson.stream.b.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9685a[com.google.gson.stream.b.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9685a[com.google.gson.stream.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9685a[com.google.gson.stream.b.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9685a[com.google.gson.stream.b.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9685a[com.google.gson.stream.b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    h(com.google.gson.f fVar) {
        this.f9684a = fVar;
    }

    @Override // com.google.gson.s
    public Object b(com.google.gson.stream.a aVar) throws IOException {
        switch (b.f9685a[aVar.M().ordinal()]) {
            case 1:
                ArrayList arrayList = new ArrayList();
                aVar.a();
                while (aVar.m()) {
                    arrayList.add(b(aVar));
                }
                aVar.h();
                return arrayList;
            case 2:
                com.google.gson.v.h hVar = new com.google.gson.v.h();
                aVar.b();
                while (aVar.m()) {
                    hVar.put(aVar.y(), b(aVar));
                }
                aVar.i();
                return hVar;
            case 3:
                return aVar.I();
            case 4:
                return Double.valueOf(aVar.u());
            case 5:
                return Boolean.valueOf(aVar.s());
            case 6:
                aVar.E();
                return null;
            default:
                throw new IllegalStateException();
        }
    }

    @Override // com.google.gson.s
    public void d(com.google.gson.stream.c cVar, Object obj) throws IOException {
        if (obj == null) {
            cVar.p();
            return;
        }
        s sVarL = this.f9684a.l(obj.getClass());
        if (!(sVarL instanceof h)) {
            sVarL.d(cVar, obj);
        } else {
            cVar.f();
            cVar.i();
        }
    }
}
