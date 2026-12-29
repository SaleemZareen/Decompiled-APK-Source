package a.o.b;

import android.content.Context;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: Loader.java */
/* JADX INFO: loaded from: classes.dex */
public class b<D> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    InterfaceC0028b<D> f591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    a<D> f592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f593d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f594e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f595f = true;
    boolean g = false;
    boolean h = false;

    /* JADX INFO: compiled from: Loader.java */
    public interface a<D> {
        void a(b<D> bVar);
    }

    /* JADX INFO: renamed from: a.o.b.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Loader.java */
    public interface InterfaceC0028b<D> {
        void a(b<D> bVar, D d2);
    }

    public b(Context context) {
        context.getApplicationContext();
    }

    public void b() {
        this.f594e = true;
        m();
    }

    public boolean c() {
        return n();
    }

    public void d() {
        this.h = false;
    }

    public String e(D d2) {
        StringBuilder sb = new StringBuilder(64);
        a.h.k.a.a(d2, sb);
        sb.append("}");
        return sb.toString();
    }

    public void f() {
        a<D> aVar = this.f592c;
        if (aVar != null) {
            aVar.a(this);
        }
    }

    public void g(D d2) {
        InterfaceC0028b<D> interfaceC0028b = this.f591b;
        if (interfaceC0028b != null) {
            interfaceC0028b.a(this, d2);
        }
    }

    @Deprecated
    public void h(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(this.f590a);
        printWriter.print(" mListener=");
        printWriter.println(this.f591b);
        if (this.f593d || this.g || this.h) {
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.print(this.f593d);
            printWriter.print(" mContentChanged=");
            printWriter.print(this.g);
            printWriter.print(" mProcessingChange=");
            printWriter.println(this.h);
        }
        if (this.f594e || this.f595f) {
            printWriter.print(str);
            printWriter.print("mAbandoned=");
            printWriter.print(this.f594e);
            printWriter.print(" mReset=");
            printWriter.println(this.f595f);
        }
    }

    public void i() {
        p();
    }

    public boolean j() {
        return this.f594e;
    }

    public boolean k() {
        return this.f595f;
    }

    public boolean l() {
        return this.f593d;
    }

    protected void m() {
    }

    protected boolean n() {
        throw null;
    }

    public void o() {
        if (this.f593d) {
            i();
        } else {
            this.g = true;
        }
    }

    protected void p() {
    }

    protected void q() {
    }

    protected void r() {
        throw null;
    }

    protected void s() {
    }

    public void t(int i, InterfaceC0028b<D> interfaceC0028b) {
        if (this.f591b != null) {
            throw new IllegalStateException("There is already a listener registered");
        }
        this.f591b = interfaceC0028b;
        this.f590a = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        a.h.k.a.a(this, sb);
        sb.append(" id=");
        sb.append(this.f590a);
        sb.append("}");
        return sb.toString();
    }

    public void u() {
        q();
        this.f595f = true;
        this.f593d = false;
        this.f594e = false;
        this.g = false;
        this.h = false;
    }

    public void v() {
        if (this.h) {
            o();
        }
    }

    public final void w() {
        this.f593d = true;
        this.f595f = false;
        this.f594e = false;
        r();
    }

    public void x() {
        this.f593d = false;
        s();
    }

    public boolean y() {
        boolean z = this.g;
        this.g = false;
        this.h |= z;
        return z;
    }

    public void z(InterfaceC0028b<D> interfaceC0028b) {
        InterfaceC0028b<D> interfaceC0028b2 = this.f591b;
        if (interfaceC0028b2 == null) {
            throw new IllegalStateException("No listener register");
        }
        if (interfaceC0028b2 != interfaceC0028b) {
            throw new IllegalArgumentException("Attempting to unregister the wrong listener");
        }
        this.f591b = null;
    }
}
