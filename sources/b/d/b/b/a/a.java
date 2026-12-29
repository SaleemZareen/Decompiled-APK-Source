package b.d.b.b.a;

import b.d.b.a.c.c;
import b.d.b.a.d.x;
import com.google.api.client.http.r;
import com.google.api.client.http.v;
import java.io.IOException;

/* JADX INFO: compiled from: Drive.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends b.d.b.a.b.e.d.a {

    /* JADX INFO: renamed from: b.d.b.b.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Drive.java */
    public static final class C0099a extends b.d.b.a.b.e.d.a.AbstractC0095a {
        public C0099a(v vVar, c cVar, r rVar) {
            super(vVar, cVar, "https://www.googleapis.com/", "drive/v3/", rVar, false);
            j("batch/drive/v3");
        }

        public a h() {
            return new a(this);
        }

        public C0099a i(String str) {
            return (C0099a) super.e(str);
        }

        public C0099a j(String str) {
            super.b(str);
            return this;
        }

        @Override // b.d.b.a.b.e.d.a.AbstractC0095a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public C0099a c(String str) {
            return (C0099a) super.c(str);
        }

        @Override // b.d.b.a.b.e.d.a.AbstractC0095a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public C0099a d(String str) {
            return (C0099a) super.d(str);
        }
    }

    /* JADX INFO: compiled from: Drive.java */
    public class b {

        /* JADX INFO: renamed from: b.d.b.b.a.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Drive.java */
        public class C0100a extends b.d.b.b.a.b<b.d.b.b.a.c.a> {
            protected C0100a(b bVar, b.d.b.b.a.c.a aVar, com.google.api.client.http.b bVar2) {
                super(a.this, "POST", "/upload/" + a.this.f() + "files", aVar, b.d.b.b.a.c.a.class);
                p(bVar2);
            }

            @Override // b.d.b.b.a.b
            /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
            public C0100a e(String str, Object obj) {
                return (C0100a) super.e(str, obj);
            }
        }

        public b() {
        }

        public C0100a a(b.d.b.b.a.c.a aVar, com.google.api.client.http.b bVar) throws IOException {
            C0100a c0100a = new C0100a(this, aVar, bVar);
            a.this.g(c0100a);
            return c0100a;
        }
    }

    static {
        x.h(b.d.b.a.b.a.f2688a.intValue() == 1 && b.d.b.a.b.a.f2689b.intValue() >= 15, "You are currently running with version %s of google-api-client. You need at least version 1.15 of google-api-client to run version 1.25.0 of the Drive API library.", b.d.b.a.b.a.f2691d);
    }

    a(C0099a c0099a) {
        super(c0099a);
    }

    @Override // b.d.b.a.b.e.a
    protected void g(b.d.b.a.b.e.b<?> bVar) throws IOException {
        super.g(bVar);
    }

    public b l() {
        return new b();
    }
}
