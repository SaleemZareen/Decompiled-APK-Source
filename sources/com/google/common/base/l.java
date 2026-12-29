package com.google.common.base;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Splitter.java */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.common.base.c f7834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f7835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f7836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f7837d;

    /* JADX INFO: compiled from: Splitter.java */
    static class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.common.base.c f7838a;

        /* JADX INFO: renamed from: com.google.common.base.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Splitter.java */
        class C0231a extends b {
            C0231a(l lVar, CharSequence charSequence) {
                super(lVar, charSequence);
            }

            @Override // com.google.common.base.l.b
            int i(int i) {
                return i + 1;
            }

            @Override // com.google.common.base.l.b
            int j(int i) {
                return a.this.f7838a.f(this.h, i);
            }
        }

        a(com.google.common.base.c cVar) {
            this.f7838a = cVar;
        }

        @Override // com.google.common.base.l.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a(l lVar, CharSequence charSequence) {
            return new C0231a(lVar, charSequence);
        }
    }

    /* JADX INFO: compiled from: Splitter.java */
    private static abstract class b extends com.google.common.base.a<String> {
        final CharSequence h;
        final com.google.common.base.c i;
        final boolean j;
        int k = 0;
        int l;

        protected b(l lVar, CharSequence charSequence) {
            this.i = lVar.f7834a;
            this.j = lVar.f7835b;
            this.l = lVar.f7837d;
            this.h = charSequence;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public String e() {
            int i = this.k;
            while (true) {
                int i2 = this.k;
                if (i2 == -1) {
                    return f();
                }
                int iJ = j(i2);
                if (iJ == -1) {
                    iJ = this.h.length();
                    this.k = -1;
                } else {
                    this.k = i(iJ);
                }
                int i3 = this.k;
                if (i3 == i) {
                    int i4 = i3 + 1;
                    this.k = i4;
                    if (i4 >= this.h.length()) {
                        this.k = -1;
                    }
                } else {
                    while (i < iJ && this.i.o(this.h.charAt(i))) {
                        i++;
                    }
                    while (iJ > i && this.i.o(this.h.charAt(iJ - 1))) {
                        iJ--;
                    }
                    if (!this.j || i != iJ) {
                        int i5 = this.l;
                        if (i5 == 1) {
                            iJ = this.h.length();
                            this.k = -1;
                            while (iJ > i && this.i.o(this.h.charAt(iJ - 1))) {
                                iJ--;
                            }
                        } else {
                            this.l = i5 - 1;
                        }
                        return this.h.subSequence(i, iJ).toString();
                    }
                    i = this.k;
                }
            }
        }

        abstract int i(int i);

        abstract int j(int i);
    }

    /* JADX INFO: compiled from: Splitter.java */
    private interface c {
        Iterator<String> a(l lVar, CharSequence charSequence);
    }

    private l(c cVar) {
        this(cVar, false, com.google.common.base.c.p(), Integer.MAX_VALUE);
    }

    public static l d(char c2) {
        return e(com.google.common.base.c.h(c2));
    }

    public static l e(com.google.common.base.c cVar) {
        k.i(cVar);
        return new l(new a(cVar));
    }

    private Iterator<String> g(CharSequence charSequence) {
        return this.f7836c.a(this, charSequence);
    }

    public List<String> f(CharSequence charSequence) {
        k.i(charSequence);
        Iterator<String> itG = g(charSequence);
        ArrayList arrayList = new ArrayList();
        while (itG.hasNext()) {
            arrayList.add(itG.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    private l(c cVar, boolean z, com.google.common.base.c cVar2, int i) {
        this.f7836c = cVar;
        this.f7835b = z;
        this.f7834a = cVar2;
        this.f7837d = i;
    }
}
