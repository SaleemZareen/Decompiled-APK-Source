package b.d.b.b.a.c;

import b.d.b.a.c.b;
import b.d.b.a.d.p;
import java.util.List;

/* JADX INFO: compiled from: File.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends b {

    @p
    private String i;

    @p
    private List<String> j;

    @Override // b.d.b.a.c.b
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public a clone() {
        return (a) super.clone();
    }

    public String m() {
        return this.i;
    }

    @Override // b.d.b.a.c.b
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public a e(String str, Object obj) {
        return (a) super.e(str, obj);
    }

    public a q(String str) {
        return this;
    }

    public a r(String str) {
        return this;
    }

    public a s(List<String> list) {
        this.j = list;
        return this;
    }
}
