package b.d.b.a.c.k;

import b.d.b.a.c.d;
import b.d.b.a.c.f;
import b.d.b.a.c.i;
import b.d.b.a.d.x;
import com.fasterxml.jackson.core.g;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: JacksonFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends b.d.b.a.c.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.fasterxml.jackson.core.b f2737a;

    /* JADX INFO: renamed from: b.d.b.a.c.k.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: JacksonFactory.java */
    static /* synthetic */ class C0096a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2738a;

        static {
            int[] iArr = new int[g.values().length];
            f2738a = iArr;
            try {
                iArr[g.END_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2738a[g.START_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2738a[g.END_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2738a[g.START_OBJECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2738a[g.VALUE_FALSE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2738a[g.VALUE_TRUE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2738a[g.VALUE_NULL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f2738a[g.VALUE_STRING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f2738a[g.VALUE_NUMBER_FLOAT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f2738a[g.VALUE_NUMBER_INT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f2738a[g.FIELD_NAME.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    /* JADX INFO: compiled from: JacksonFactory.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final a f2739a = new a();
    }

    public a() {
        com.fasterxml.jackson.core.b bVar = new com.fasterxml.jackson.core.b();
        this.f2737a = bVar;
        bVar.n(com.fasterxml.jackson.core.c.a.AUTO_CLOSE_JSON_CONTENT, false);
    }

    static i i(g gVar) {
        if (gVar == null) {
            return null;
        }
        switch (C0096a.f2738a[gVar.ordinal()]) {
            case 1:
                return i.END_ARRAY;
            case 2:
                return i.START_ARRAY;
            case 3:
                return i.END_OBJECT;
            case 4:
                return i.START_OBJECT;
            case 5:
                return i.VALUE_FALSE;
            case 6:
                return i.VALUE_TRUE;
            case 7:
                return i.VALUE_NULL;
            case 8:
                return i.VALUE_STRING;
            case 9:
                return i.VALUE_NUMBER_FLOAT;
            case 10:
                return i.VALUE_NUMBER_INT;
            case 11:
                return i.FIELD_NAME;
            default:
                return i.NOT_AVAILABLE;
        }
    }

    public static a j() {
        return b.f2739a;
    }

    @Override // b.d.b.a.c.c
    public d a(OutputStream outputStream, Charset charset) throws IOException {
        return new b.d.b.a.c.k.b(this, this.f2737a.p(outputStream, com.fasterxml.jackson.core.a.UTF8));
    }

    @Override // b.d.b.a.c.c
    public f b(InputStream inputStream) throws IOException {
        x.d(inputStream);
        return new c(this, this.f2737a.q(inputStream));
    }

    @Override // b.d.b.a.c.c
    public f c(InputStream inputStream, Charset charset) throws IOException {
        x.d(inputStream);
        return new c(this, this.f2737a.q(inputStream));
    }

    @Override // b.d.b.a.c.c
    public f d(String str) throws IOException {
        x.d(str);
        return new c(this, this.f2737a.r(str));
    }
}
