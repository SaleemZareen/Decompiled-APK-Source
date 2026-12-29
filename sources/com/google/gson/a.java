package com.google.gson;

import java.io.IOException;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: DefaultDateTypeAdapter.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends s<Date> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<? extends Date> f9603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<DateFormat> f9604b;

    a(Class<? extends Date> cls, String str) {
        ArrayList arrayList = new ArrayList();
        this.f9604b = arrayList;
        g(cls);
        this.f9603a = cls;
        Locale locale = Locale.US;
        arrayList.add(new SimpleDateFormat(str, locale));
        if (Locale.getDefault().equals(locale)) {
            return;
        }
        arrayList.add(new SimpleDateFormat(str));
    }

    private Date e(String str) {
        synchronized (this.f9604b) {
            Iterator<DateFormat> it = this.f9604b.iterator();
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
    }

    private static Class<? extends Date> g(Class<? extends Date> cls) {
        if (cls == Date.class || cls == java.sql.Date.class || cls == Timestamp.class) {
            return cls;
        }
        throw new IllegalArgumentException("Date type must be one of " + Date.class + ", " + Timestamp.class + ", or " + java.sql.Date.class + " but was " + cls);
    }

    @Override // com.google.gson.s
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Date b(com.google.gson.stream.a aVar) throws IOException {
        if (aVar.M() == com.google.gson.stream.b.NULL) {
            aVar.E();
            return null;
        }
        Date dateE = e(aVar.I());
        Class<? extends Date> cls = this.f9603a;
        if (cls == Date.class) {
            return dateE;
        }
        if (cls == Timestamp.class) {
            return new Timestamp(dateE.getTime());
        }
        if (cls == java.sql.Date.class) {
            return new java.sql.Date(dateE.getTime());
        }
        throw new AssertionError();
    }

    @Override // com.google.gson.s
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void d(com.google.gson.stream.c cVar, Date date) throws IOException {
        if (date == null) {
            cVar.p();
            return;
        }
        synchronized (this.f9604b) {
            cVar.Q(this.f9604b.get(0).format(date));
        }
    }

    public String toString() {
        DateFormat dateFormat = this.f9604b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }

    public a(Class<? extends Date> cls, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        this.f9604b = arrayList;
        g(cls);
        this.f9603a = cls;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i, i2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i, i2));
        }
        if (com.google.gson.v.e.e()) {
            arrayList.add(com.google.gson.v.j.c(i, i2));
        }
    }
}
