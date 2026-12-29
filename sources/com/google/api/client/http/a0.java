package com.google.api.client.http;

import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: MultipartContent.java */
/* JADX INFO: loaded from: classes.dex */
public class a0 extends com.google.api.client.http.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<a> f7729c;

    /* JADX INFO: compiled from: MultipartContent.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        i f7730a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        m f7731b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        j f7732c;

        public a() {
            this(null);
        }

        public a a(i iVar) {
            this.f7730a = iVar;
            return this;
        }

        public a b(m mVar) {
            this.f7731b = mVar;
            return this;
        }

        public a(i iVar) {
            this(null, iVar);
        }

        public a(m mVar, i iVar) {
            b(mVar);
            a(iVar);
        }
    }

    public a0() {
        o oVar = new o("multipart/related");
        oVar.m("boundary", "__END_OF_PART__");
        super(oVar);
        this.f7729c = new ArrayList<>();
    }

    @Override // b.d.b.a.d.a0
    public void a(OutputStream outputStream) throws IOException {
        b.d.b.a.d.a0 a0Var;
        long jF;
        b.d.b.a.d.a0 a0Var2;
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream, g());
        String strJ = j();
        for (a aVar : this.f7729c) {
            m mVar = new m();
            mVar.A(null);
            m mVar2 = aVar.f7731b;
            if (mVar2 != null) {
                mVar.i(mVar2);
            }
            mVar.F(null);
            mVar.Q(null);
            mVar.J(null);
            mVar.G(null);
            mVar.e("Content-Transfer-Encoding", null);
            i iVar = aVar.f7730a;
            if (iVar != null) {
                mVar.e("Content-Transfer-Encoding", Arrays.asList("binary"));
                mVar.J(iVar.c());
                j jVar = aVar.f7732c;
                if (jVar == null) {
                    jF = iVar.d();
                    a0Var2 = iVar;
                } else {
                    mVar.F(jVar.getName());
                    k kVar = new k(iVar, jVar);
                    jF = com.google.api.client.http.a.f(iVar);
                    a0Var2 = kVar;
                }
                a0Var = a0Var2;
                if (jF != -1) {
                    mVar.G(Long.valueOf(jF));
                    a0Var = a0Var2;
                }
            } else {
                a0Var = null;
            }
            outputStreamWriter.write("--");
            outputStreamWriter.write(strJ);
            outputStreamWriter.write("\r\n");
            m.y(mVar, null, null, outputStreamWriter);
            if (a0Var != null) {
                outputStreamWriter.write("\r\n");
                outputStreamWriter.flush();
                a0Var.a(outputStream);
            }
            outputStreamWriter.write("\r\n");
        }
        outputStreamWriter.write("--");
        outputStreamWriter.write(strJ);
        outputStreamWriter.write("--");
        outputStreamWriter.write("\r\n");
        outputStreamWriter.flush();
    }

    @Override // com.google.api.client.http.a, com.google.api.client.http.i
    public boolean e() {
        Iterator<a> it = this.f7729c.iterator();
        while (it.hasNext()) {
            if (!it.next().f7730a.e()) {
                return false;
            }
        }
        return true;
    }

    public a0 i(a aVar) {
        ArrayList<a> arrayList = this.f7729c;
        b.d.b.a.d.x.d(aVar);
        arrayList.add(aVar);
        return this;
    }

    public final String j() {
        return h().f("boundary");
    }

    public a0 k(Collection<? extends i> collection) {
        this.f7729c = new ArrayList<>(collection.size());
        Iterator<? extends i> it = collection.iterator();
        while (it.hasNext()) {
            i(new a(it.next()));
        }
        return this;
    }
}
