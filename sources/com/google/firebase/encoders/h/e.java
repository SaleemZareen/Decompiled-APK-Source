package com.google.firebase.encoders.h;

import android.util.Base64;
import android.util.JsonWriter;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.f;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: JsonValueObjectEncoderContext.java */
/* JADX INFO: loaded from: classes.dex */
final class e implements com.google.firebase.encoders.d, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f9077a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f9078b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final JsonWriter f9079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.encoders.c<?>> f9080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.encoders.e<?>> f9081e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.firebase.encoders.c<Object> f9082f;
    private final boolean g;

    e(Writer writer, Map<Class<?>, com.google.firebase.encoders.c<?>> map, Map<Class<?>, com.google.firebase.encoders.e<?>> map2, com.google.firebase.encoders.c<Object> cVar, boolean z) {
        this.f9079c = new JsonWriter(writer);
        this.f9080d = map;
        this.f9081e = map2;
        this.f9082f = cVar;
        this.g = z;
    }

    private boolean s(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    private e v(String str, Object obj) throws EncodingException, IOException {
        x();
        this.f9079c.name(str);
        if (obj != null) {
            return k(obj, false);
        }
        this.f9079c.nullValue();
        return this;
    }

    private e w(String str, Object obj) throws EncodingException, IOException {
        if (obj == null) {
            return this;
        }
        x();
        this.f9079c.name(str);
        return k(obj, false);
    }

    private void x() throws IOException {
        if (!this.f9078b) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
        e eVar = this.f9077a;
        if (eVar != null) {
            eVar.x();
            this.f9077a.f9078b = false;
            this.f9077a = null;
            this.f9079c.endObject();
        }
    }

    @Override // com.google.firebase.encoders.d
    public /* bridge */ /* synthetic */ com.google.firebase.encoders.d a(String str, int i) throws IOException {
        m(str, i);
        return this;
    }

    @Override // com.google.firebase.encoders.d
    public com.google.firebase.encoders.d b(com.google.firebase.encoders.b bVar, boolean z) throws IOException {
        p(bVar.a(), z);
        return this;
    }

    @Override // com.google.firebase.encoders.d
    public com.google.firebase.encoders.d c(com.google.firebase.encoders.b bVar, long j) throws IOException {
        n(bVar.a(), j);
        return this;
    }

    @Override // com.google.firebase.encoders.d
    public com.google.firebase.encoders.d d(com.google.firebase.encoders.b bVar, int i) throws IOException {
        m(bVar.a(), i);
        return this;
    }

    @Override // com.google.firebase.encoders.f
    public /* bridge */ /* synthetic */ f e(String str) throws IOException {
        l(str);
        return this;
    }

    @Override // com.google.firebase.encoders.f
    public /* bridge */ /* synthetic */ f f(boolean z) throws IOException {
        q(z);
        return this;
    }

    @Override // com.google.firebase.encoders.d
    public com.google.firebase.encoders.d h(com.google.firebase.encoders.b bVar, Object obj) throws IOException {
        return g(bVar.a(), obj);
    }

    public e i(int i) throws IOException {
        x();
        this.f9079c.value(i);
        return this;
    }

    public e j(long j) throws IOException {
        x();
        this.f9079c.value(j);
        return this;
    }

    e k(Object obj, boolean z) throws IOException {
        int i = 0;
        if (z && s(obj)) {
            Object[] objArr = new Object[1];
            objArr[0] = obj == null ? null : obj.getClass();
            throw new EncodingException(String.format("%s cannot be encoded inline", objArr));
        }
        if (obj == null) {
            this.f9079c.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            this.f9079c.value((Number) obj);
            return this;
        }
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                this.f9079c.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    k(it.next(), false);
                }
                this.f9079c.endArray();
                return this;
            }
            if (obj instanceof Map) {
                this.f9079c.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        g((String) key, entry.getValue());
                    } catch (ClassCastException e2) {
                        throw new EncodingException(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e2);
                    }
                }
                this.f9079c.endObject();
                return this;
            }
            com.google.firebase.encoders.c<?> cVar = this.f9080d.get(obj.getClass());
            if (cVar != null) {
                u(cVar, obj, z);
                return this;
            }
            com.google.firebase.encoders.e<?> eVar = this.f9081e.get(obj.getClass());
            if (eVar != null) {
                eVar.a(obj, this);
                return this;
            }
            if (obj instanceof Enum) {
                l(((Enum) obj).name());
                return this;
            }
            u(this.f9082f, obj, z);
            return this;
        }
        if (obj instanceof byte[]) {
            r((byte[]) obj);
            return this;
        }
        this.f9079c.beginArray();
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length = iArr.length;
            while (i < length) {
                this.f9079c.value(iArr[i]);
                i++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i < length2) {
                j(jArr[i]);
                i++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i < length3) {
                this.f9079c.value(dArr[i]);
                i++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i < length4) {
                this.f9079c.value(zArr[i]);
                i++;
            }
        } else if (obj instanceof Number[]) {
            for (Number number : (Number[]) obj) {
                k(number, false);
            }
        } else {
            for (Object obj2 : (Object[]) obj) {
                k(obj2, false);
            }
        }
        this.f9079c.endArray();
        return this;
    }

    public e l(String str) throws IOException {
        x();
        this.f9079c.value(str);
        return this;
    }

    public e m(String str, int i) throws IOException {
        x();
        this.f9079c.name(str);
        i(i);
        return this;
    }

    public e n(String str, long j) throws IOException {
        x();
        this.f9079c.name(str);
        j(j);
        return this;
    }

    @Override // com.google.firebase.encoders.d
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public e g(String str, Object obj) throws IOException {
        return this.g ? w(str, obj) : v(str, obj);
    }

    public e p(String str, boolean z) throws IOException {
        x();
        this.f9079c.name(str);
        q(z);
        return this;
    }

    public e q(boolean z) throws IOException {
        x();
        this.f9079c.value(z);
        return this;
    }

    public e r(byte[] bArr) throws IOException {
        x();
        if (bArr == null) {
            this.f9079c.nullValue();
        } else {
            this.f9079c.value(Base64.encodeToString(bArr, 2));
        }
        return this;
    }

    void t() throws IOException {
        x();
        this.f9079c.flush();
    }

    e u(com.google.firebase.encoders.c<Object> cVar, Object obj, boolean z) throws IOException {
        if (!z) {
            this.f9079c.beginObject();
        }
        cVar.a(obj, this);
        if (!z) {
            this.f9079c.endObject();
        }
        return this;
    }
}
