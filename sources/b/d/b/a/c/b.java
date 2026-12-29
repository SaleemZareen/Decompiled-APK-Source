package b.d.b.a.c;

import b.d.b.a.d.d0;
import b.d.b.a.d.m;
import java.io.IOException;

/* JADX INFO: compiled from: GenericJson.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends m implements Cloneable {
    private c h;

    @Override // b.d.b.a.d.m, java.util.AbstractMap
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public b clone() {
        return (b) super.clone();
    }

    @Override // b.d.b.a.d.m
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public b e(String str, Object obj) {
        super.e(str, obj);
        return this;
    }

    public final void i(c cVar) {
        this.h = cVar;
    }

    public String k() throws IOException {
        c cVar = this.h;
        return cVar != null ? cVar.f(this) : super.toString();
    }

    @Override // java.util.AbstractMap
    public String toString() {
        c cVar = this.h;
        if (cVar == null) {
            return super.toString();
        }
        try {
            return cVar.g(this);
        } catch (IOException e2) {
            d0.a(e2);
            throw null;
        }
    }
}
