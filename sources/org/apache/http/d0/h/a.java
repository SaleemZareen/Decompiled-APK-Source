package org.apache.http.d0.h;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.http.HttpException;
import org.apache.http.MessageConstraintException;
import org.apache.http.ParseException;
import org.apache.http.ProtocolException;
import org.apache.http.f0.t;
import org.apache.http.n;

/* JADX INFO: compiled from: AbstractMessageParser.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a<T extends org.apache.http.n> implements org.apache.http.e0.c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.apache.http.e0.f f12565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final org.apache.http.b0.b f12566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<org.apache.http.j0.d> f12567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final t f12568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private T f12570f;

    @Deprecated
    public a(org.apache.http.e0.f fVar, t tVar, org.apache.http.g0.e eVar) {
        org.apache.http.j0.a.i(fVar, "Session input buffer");
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        this.f12565a = fVar;
        this.f12566b = org.apache.http.g0.d.a(eVar);
        this.f12568d = tVar == null ? org.apache.http.f0.j.f12604b : tVar;
        this.f12567c = new ArrayList();
        this.f12569e = 0;
    }

    public static org.apache.http.d[] c(org.apache.http.e0.f fVar, int i, int i2, t tVar) throws HttpException, IOException {
        ArrayList arrayList = new ArrayList();
        if (tVar == null) {
            tVar = org.apache.http.f0.j.f12604b;
        }
        return d(fVar, i, i2, tVar, arrayList);
    }

    public static org.apache.http.d[] d(org.apache.http.e0.f fVar, int i, int i2, t tVar, List<org.apache.http.j0.d> list) throws HttpException, IOException {
        int i3;
        char cCharAt;
        org.apache.http.j0.a.i(fVar, "Session input buffer");
        org.apache.http.j0.a.i(tVar, "Line parser");
        org.apache.http.j0.a.i(list, "Header line list");
        org.apache.http.j0.d dVar = null;
        org.apache.http.j0.d dVar2 = null;
        while (true) {
            if (dVar == null) {
                dVar = new org.apache.http.j0.d(64);
            } else {
                dVar.h();
            }
            i3 = 0;
            if (fVar.b(dVar) == -1 || dVar.length() < 1) {
                break;
            }
            if ((dVar.charAt(0) == ' ' || dVar.charAt(0) == '\t') && dVar2 != null) {
                while (i3 < dVar.length() && ((cCharAt = dVar.charAt(i3)) == ' ' || cCharAt == '\t')) {
                    i3++;
                }
                if (i2 > 0 && ((dVar2.length() + 1) + dVar.length()) - i3 > i2) {
                    throw new MessageConstraintException("Maximum line length limit exceeded");
                }
                dVar2.a(' ');
                dVar2.d(dVar, i3, dVar.length() - i3);
            } else {
                list.add(dVar);
                dVar2 = dVar;
                dVar = null;
            }
            if (i > 0 && list.size() >= i) {
                throw new MessageConstraintException("Maximum header count exceeded");
            }
        }
        org.apache.http.d[] dVarArr = new org.apache.http.d[list.size()];
        while (i3 < list.size()) {
            try {
                dVarArr[i3] = tVar.c(list.get(i3));
                i3++;
            } catch (ParseException e2) {
                throw new ProtocolException(e2.getMessage());
            }
        }
        return dVarArr;
    }

    @Override // org.apache.http.e0.c
    public T a() throws HttpException, IOException {
        int i = this.f12569e;
        if (i == 0) {
            try {
                this.f12570f = (T) b(this.f12565a);
                this.f12569e = 1;
            } catch (ParseException e2) {
                throw new ProtocolException(e2.getMessage(), e2);
            }
        } else if (i != 1) {
            throw new IllegalStateException("Inconsistent parser state");
        }
        this.f12570f.B(d(this.f12565a, this.f12566b.d(), this.f12566b.e(), this.f12568d, this.f12567c));
        T t = this.f12570f;
        this.f12570f = null;
        this.f12567c.clear();
        this.f12569e = 0;
        return t;
    }

    protected abstract T b(org.apache.http.e0.f fVar) throws HttpException, ParseException, IOException;
}
