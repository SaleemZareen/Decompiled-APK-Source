package org.apache.http.f0;

import java.util.NoSuchElementException;
import org.apache.http.ParseException;
import org.apache.http.z;

/* JADX INFO: compiled from: BasicTokenIterator.java */
/* JADX INFO: loaded from: classes2.dex */
public class o implements z {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final org.apache.http.g f12610f;
    protected String g;
    protected String h;
    protected int i;

    public o(org.apache.http.g gVar) {
        org.apache.http.j0.a.i(gVar, "Header iterator");
        this.f12610f = gVar;
        this.i = f(-1);
    }

    @Override // org.apache.http.z
    public String d() throws ParseException, NoSuchElementException {
        String str = this.h;
        if (str == null) {
            throw new NoSuchElementException("Iteration already finished.");
        }
        this.i = f(this.i);
        return str;
    }

    protected String e(String str, int i, int i2) {
        return str.substring(i, i2);
    }

    protected int f(int i) throws ParseException {
        int iH;
        if (i >= 0) {
            iH = h(i);
        } else {
            if (!this.f12610f.hasNext()) {
                return -1;
            }
            this.g = this.f12610f.c().getValue();
            iH = 0;
        }
        int i2 = i(iH);
        if (i2 < 0) {
            this.h = null;
            return -1;
        }
        int iG = g(i2);
        this.h = e(this.g, i2, iG);
        return iG;
    }

    protected int g(int i) {
        org.apache.http.j0.a.g(i, "Search position");
        int length = this.g.length();
        do {
            i++;
            if (i >= length) {
                break;
            }
        } while (k(this.g.charAt(i)));
        return i;
    }

    protected int h(int i) {
        org.apache.http.j0.a.g(i, "Search position");
        int length = this.g.length();
        boolean z = false;
        while (!z && i < length) {
            char cCharAt = this.g.charAt(i);
            if (l(cCharAt)) {
                z = true;
            } else {
                if (!m(cCharAt)) {
                    if (k(cCharAt)) {
                        throw new ParseException("Tokens without separator (pos " + i + "): " + this.g);
                    }
                    throw new ParseException("Invalid character after token (pos " + i + "): " + this.g);
                }
                i++;
            }
        }
        return i;
    }

    @Override // org.apache.http.z, java.util.Iterator
    public boolean hasNext() {
        return this.h != null;
    }

    protected int i(int i) {
        org.apache.http.j0.a.g(i, "Search position");
        boolean z = false;
        while (!z) {
            String str = this.g;
            if (str == null) {
                break;
            }
            int length = str.length();
            while (!z && i < length) {
                char cCharAt = this.g.charAt(i);
                if (l(cCharAt) || m(cCharAt)) {
                    i++;
                } else {
                    if (!k(this.g.charAt(i))) {
                        throw new ParseException("Invalid character before token (pos " + i + "): " + this.g);
                    }
                    z = true;
                }
            }
            if (!z) {
                if (this.f12610f.hasNext()) {
                    this.g = this.f12610f.c().getValue();
                    i = 0;
                } else {
                    this.g = null;
                }
            }
        }
        if (z) {
            return i;
        }
        return -1;
    }

    protected boolean j(char c2) {
        return " ,;=()<>@:\\\"/[]?{}\t".indexOf(c2) >= 0;
    }

    protected boolean k(char c2) {
        if (Character.isLetterOrDigit(c2)) {
            return true;
        }
        return (Character.isISOControl(c2) || j(c2)) ? false : true;
    }

    protected boolean l(char c2) {
        return c2 == ',';
    }

    protected boolean m(char c2) {
        return c2 == '\t' || Character.isSpaceChar(c2);
    }

    @Override // java.util.Iterator
    public final Object next() throws ParseException, NoSuchElementException {
        return d();
    }

    @Override // java.util.Iterator
    public final void remove() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Removing tokens is not supported.");
    }
}
