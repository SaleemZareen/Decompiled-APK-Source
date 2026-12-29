package org.apache.http.conn;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.SocketException;

/* JADX INFO: compiled from: BasicManagedEntity.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class a extends org.apache.http.c0.g implements g, j {
    protected m g;
    protected final boolean h;

    public a(org.apache.http.j jVar, m mVar, boolean z) {
        super(jVar);
        org.apache.http.j0.a.i(mVar, "Connection");
        this.g = mVar;
        this.h = z;
    }

    private void n() throws IOException {
        m mVar = this.g;
        if (mVar == null) {
            return;
        }
        try {
            if (this.h) {
                org.apache.http.j0.g.a(this.f12444f);
                this.g.b1();
            } else {
                mVar.J1();
            }
        } finally {
            o();
        }
    }

    @Override // org.apache.http.c0.g, org.apache.http.j
    public void a(OutputStream outputStream) throws IOException {
        super.a(outputStream);
        n();
    }

    @Override // org.apache.http.conn.j
    public boolean b(InputStream inputStream) throws IOException {
        try {
            m mVar = this.g;
            if (mVar != null) {
                if (this.h) {
                    boolean zIsOpen = mVar.isOpen();
                    try {
                        inputStream.close();
                        this.g.b1();
                    } catch (SocketException e2) {
                        if (zIsOpen) {
                            throw e2;
                        }
                    }
                } else {
                    mVar.J1();
                }
            }
            o();
            return false;
        } catch (Throwable th) {
            o();
            throw th;
        }
    }

    @Override // org.apache.http.conn.j
    public boolean e(InputStream inputStream) throws IOException {
        try {
            m mVar = this.g;
            if (mVar != null) {
                if (this.h) {
                    inputStream.close();
                    this.g.b1();
                } else {
                    mVar.J1();
                }
            }
            return false;
        } finally {
            o();
        }
    }

    @Override // org.apache.http.conn.g
    public void f() throws IOException {
        m mVar = this.g;
        if (mVar != null) {
            try {
                mVar.f();
            } finally {
                this.g = null;
            }
        }
    }

    @Override // org.apache.http.conn.j
    public boolean j(InputStream inputStream) throws IOException {
        m mVar = this.g;
        if (mVar == null) {
            return false;
        }
        mVar.f();
        return false;
    }

    @Override // org.apache.http.c0.g, org.apache.http.j
    public boolean l() {
        return false;
    }

    @Override // org.apache.http.c0.g, org.apache.http.j
    public InputStream m() throws IOException {
        return new i(this.f12444f.m(), this);
    }

    protected void o() throws IOException {
        m mVar = this.g;
        if (mVar != null) {
            try {
                mVar.h();
            } finally {
                this.g = null;
            }
        }
    }
}
