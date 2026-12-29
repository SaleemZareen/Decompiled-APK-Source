package b.d.b.a.b.e.d;

import b.d.b.a.c.c;
import b.d.b.a.c.e;
import com.google.api.client.http.r;
import com.google.api.client.http.v;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: AbstractGoogleJsonClient.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends b.d.b.a.b.e.a {

    /* JADX INFO: renamed from: b.d.b.a.b.e.d.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractGoogleJsonClient.java */
    public static abstract class AbstractC0095a extends b.d.b.a.b.e.a.AbstractC0093a {
        protected AbstractC0095a(v vVar, c cVar, String str, String str2, r rVar, boolean z) {
            e.a aVar = new e.a(cVar);
            aVar.b(z ? Arrays.asList("data", "error") : Collections.emptySet());
            super(vVar, str, str2, aVar.a(), rVar);
        }

        public AbstractC0095a e(String str) {
            super.a(str);
            return this;
        }

        @Override // b.d.b.a.b.e.a.AbstractC0093a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public AbstractC0095a c(String str) {
            super.c(str);
            return this;
        }

        @Override // b.d.b.a.b.e.a.AbstractC0093a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public AbstractC0095a d(String str) {
            super.d(str);
            return this;
        }
    }

    protected a(AbstractC0095a abstractC0095a) {
        super(abstractC0095a);
    }

    public final c j() {
        return d().b();
    }

    @Override // b.d.b.a.b.e.a
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public e d() {
        return (e) super.d();
    }
}
