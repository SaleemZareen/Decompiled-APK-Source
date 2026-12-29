package com.google.gson.v.n;

import com.google.gson.JsonSyntaxException;
import com.google.gson.s;
import com.google.gson.t;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: DateTypeAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends s<Date> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f9675b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<DateFormat> f9676a;

    /* JADX INFO: compiled from: DateTypeAdapter.java */
    static class a implements t {
        a() {
        }

        @Override // com.google.gson.t
        public <T> s<T> a(com.google.gson.f fVar, com.google.gson.w.a<T> aVar) {
            if (aVar.c() == Date.class) {
                return new c();
            }
            return null;
        }
    }

    public c() {
        ArrayList arrayList = new ArrayList();
        this.f9676a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (com.google.gson.v.e.e()) {
            arrayList.add(com.google.gson.v.j.c(2, 2));
        }
    }

    private synchronized Date e(String str) {
        Iterator<DateFormat> it = this.f9676a.iterator();
        while (true) {
            if (!it.hasNext()) {
                try {
                    return com.google.gson.v.n.o.a.c(str, new ParsePosition(0));
                } catch (ParseException e2) {
                    throw new JsonSyntaxException(str, e2);
                }
            }
            try {
                return it.next().parse(str);
            } catch (ParseException unused) {
            }
        }
    }

    @Override // com.google.gson.s
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Date b(com.google.gson.stream.a aVar) throws IOException {
        if (aVar.M() != com.google.gson.stream.b.NULL) {
            return e(aVar.I());
        }
        aVar.E();
        return null;
    }

    @Override // com.google.gson.s
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public synchronized void d(com.google.gson.stream.c cVar, Date date) throws IOException {
        try {
            if (date == null) {
                cVar.p();
            } else {
                cVar.Q(this.f9676a.get(0).format(date));
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
