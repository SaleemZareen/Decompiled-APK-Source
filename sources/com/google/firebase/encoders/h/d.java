package com.google.firebase.encoders.h;

import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.f;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: compiled from: JsonDataEncoderBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public final class d implements com.google.firebase.encoders.g.b<d> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.firebase.encoders.c<Object> f9069e = com.google.firebase.encoders.h.a.b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.firebase.encoders.e<String> f9070f = com.google.firebase.encoders.h.b.b();
    private static final com.google.firebase.encoders.e<Boolean> g = c.b();
    private static final b h = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.encoders.c<?>> f9071a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.encoders.e<?>> f9072b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.firebase.encoders.c<Object> f9073c = f9069e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f9074d = false;

    /* JADX INFO: compiled from: JsonDataEncoderBuilder.java */
    class a implements com.google.firebase.encoders.a {
        a() {
        }

        @Override // com.google.firebase.encoders.a
        public String a(Object obj) {
            StringWriter stringWriter = new StringWriter();
            try {
                b(obj, stringWriter);
            } catch (IOException unused) {
            }
            return stringWriter.toString();
        }

        @Override // com.google.firebase.encoders.a
        public void b(Object obj, Writer writer) throws IOException {
            e eVar = new e(writer, d.this.f9071a, d.this.f9072b, d.this.f9073c, d.this.f9074d);
            eVar.k(obj, false);
            eVar.t();
        }
    }

    /* JADX INFO: compiled from: JsonDataEncoderBuilder.java */
    private static final class b implements com.google.firebase.encoders.e<Date> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final DateFormat f9076a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f9076a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        private b() {
        }

        @Override // com.google.firebase.encoders.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Date date, f fVar) throws IOException {
            fVar.e(f9076a.format(date));
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    public d() {
        m(String.class, f9070f);
        m(Boolean.class, g);
        m(Date.class, h);
    }

    static /* synthetic */ void i(Object obj, com.google.firebase.encoders.d dVar) throws IOException {
        throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    @Override // com.google.firebase.encoders.g.b
    public /* bridge */ /* synthetic */ com.google.firebase.encoders.g.b a(Class cls, com.google.firebase.encoders.c cVar) {
        l(cls, cVar);
        return this;
    }

    public com.google.firebase.encoders.a f() {
        return new a();
    }

    public d g(com.google.firebase.encoders.g.a aVar) {
        aVar.a(this);
        return this;
    }

    public d h(boolean z) {
        this.f9074d = z;
        return this;
    }

    public <T> d l(Class<T> cls, com.google.firebase.encoders.c<? super T> cVar) {
        this.f9071a.put(cls, cVar);
        this.f9072b.remove(cls);
        return this;
    }

    public <T> d m(Class<T> cls, com.google.firebase.encoders.e<? super T> eVar) {
        this.f9072b.put(cls, eVar);
        this.f9071a.remove(cls);
        return this;
    }
}
