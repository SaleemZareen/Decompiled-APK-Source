package com.google.android.gms.common.api;

import android.accounts.Account;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.a.d;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class a<O extends d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC0175a<?, O> f4768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g<?> f4769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4770c;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public static abstract class AbstractC0175a<T extends f, O> extends e<T, O> {
        @Deprecated
        public T c(Context context, Looper looper, com.google.android.gms.common.internal.d dVar, O o, com.google.android.gms.common.api.d.b bVar, com.google.android.gms.common.api.d.c cVar) {
            return (T) d(context, looper, dVar, o, bVar, cVar);
        }

        public T d(Context context, Looper looper, com.google.android.gms.common.internal.d dVar, O o, com.google.android.gms.common.api.internal.f fVar, com.google.android.gms.common.api.internal.m mVar) {
            throw new UnsupportedOperationException("buildClient must be implemented");
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public interface b {
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public static class c<C extends b> {
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public interface d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f4771c = new c(null);

        /* JADX INFO: renamed from: com.google.android.gms.common.api.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
        public interface InterfaceC0176a extends d {
            Account N();
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
        public interface b extends d {
            GoogleSignInAccount N1();
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
        public static final class c implements d {
            private c() {
            }

            /* synthetic */ c(m mVar) {
            }
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public static abstract class e<T extends b, O> {
        public List<Scope> a(O o) {
            return Collections.emptyList();
        }

        public int b() {
            return Integer.MAX_VALUE;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public interface f extends b {
        boolean a();

        void c(com.google.android.gms.common.internal.c.e eVar);

        boolean d();

        Set<Scope> e();

        void f(com.google.android.gms.common.internal.i iVar, Set<Scope> set);

        void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

        void h(String str);

        boolean i();

        int k();

        boolean l();

        Feature[] n();

        String o();

        String q();

        void r(com.google.android.gms.common.internal.c.InterfaceC0178c interfaceC0178c);

        void s();

        Intent t();

        boolean u();
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public static final class g<C extends f> extends c<C> {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <C extends f> a(String str, AbstractC0175a<C, O> abstractC0175a, g<C> gVar) {
        com.google.android.gms.common.internal.p.l(abstractC0175a, "Cannot construct an Api with a null ClientBuilder");
        com.google.android.gms.common.internal.p.l(gVar, "Cannot construct an Api with a null ClientKey");
        this.f4770c = str;
        this.f4768a = abstractC0175a;
        this.f4769b = gVar;
    }

    public final AbstractC0175a<?, O> a() {
        return this.f4768a;
    }

    public final c<?> b() {
        return this.f4769b;
    }

    public final e<?, O> c() {
        return this.f4768a;
    }

    public final String d() {
        return this.f4770c;
    }
}
