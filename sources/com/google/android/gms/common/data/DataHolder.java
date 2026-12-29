package com.google.android.gms.common.data;

import android.database.CursorIndexOutOfBoundsException;
import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.android.volley.o.k;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
@KeepName
public final class DataHolder extends AbstractSafeParcelable implements Closeable {
    public static final Parcelable.Creator<DataHolder> CREATOR = new g();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f4973f;
    private final String[] g;
    Bundle h;
    private final CursorWindow[] i;
    private final int j;
    private final Bundle k;
    int[] l;
    int m;
    boolean n = false;
    private boolean o = true;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public static class a {
        /* synthetic */ a(String[] strArr, String str, f fVar) {
            p.k(strArr);
            new ArrayList();
            new HashMap();
        }
    }

    static {
        new e(new String[0], null);
    }

    DataHolder(int i, String[] strArr, CursorWindow[] cursorWindowArr, int i2, Bundle bundle) {
        this.f4973f = i;
        this.g = strArr;
        this.i = cursorWindowArr;
        this.j = i2;
        this.k = bundle;
    }

    private final void g2(String str, int i) {
        Bundle bundle = this.h;
        if (bundle == null || !bundle.containsKey(str)) {
            String strValueOf = String.valueOf(str);
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "No such column: ".concat(strValueOf) : new String("No such column: "));
        }
        if (isClosed()) {
            throw new IllegalArgumentException("Buffer is closed.");
        }
        if (i < 0 || i >= this.m) {
            throw new CursorIndexOutOfBoundsException(i, this.m);
        }
    }

    public boolean W1(String str, int i, int i2) {
        g2(str, i);
        return Long.valueOf(this.i[i2].getLong(i, this.h.getInt(str))).longValue() == 1;
    }

    public int X1(String str, int i, int i2) {
        g2(str, i);
        return this.i[i2].getInt(i, this.h.getInt(str));
    }

    public long Y1(String str, int i, int i2) {
        g2(str, i);
        return this.i[i2].getLong(i, this.h.getInt(str));
    }

    public Bundle Z1() {
        return this.k;
    }

    public int a2() {
        return this.j;
    }

    public String b2(String str, int i, int i2) {
        g2(str, i);
        return this.i[i2].getString(i, this.h.getInt(str));
    }

    public int c2(int i) {
        int length;
        int i2 = 0;
        p.n(i >= 0 && i < this.m);
        while (true) {
            int[] iArr = this.l;
            length = iArr.length;
            if (i2 >= length) {
                break;
            }
            if (i < iArr[i2]) {
                i2--;
                break;
            }
            i2++;
        }
        return i2 == length ? i2 - 1 : i2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            if (!this.n) {
                this.n = true;
                int i = 0;
                while (true) {
                    CursorWindow[] cursorWindowArr = this.i;
                    if (i >= cursorWindowArr.length) {
                        break;
                    }
                    cursorWindowArr[i].close();
                    i++;
                }
            }
        }
    }

    public boolean d2(String str) {
        return this.h.containsKey(str);
    }

    public boolean e2(String str, int i, int i2) {
        g2(str, i);
        return this.i[i2].isNull(i, this.h.getInt(str));
    }

    public final void f2() {
        this.h = new Bundle();
        int i = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = this.g;
            if (i2 >= strArr.length) {
                break;
            }
            this.h.putInt(strArr[i2], i2);
            i2++;
        }
        this.l = new int[this.i.length];
        int numRows = 0;
        while (true) {
            CursorWindow[] cursorWindowArr = this.i;
            if (i >= cursorWindowArr.length) {
                this.m = numRows;
                return;
            }
            this.l[i] = numRows;
            numRows += this.i[i].getNumRows() - (numRows - cursorWindowArr[i].getStartPosition());
            i++;
        }
    }

    protected final void finalize() throws Throwable {
        try {
            if (this.o && this.i.length > 0 && !isClosed()) {
                close();
                String string = toString();
                StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 178);
                sb.append("Internal data leak within a DataBuffer object detected!  Be sure to explicitly call release() on all DataBuffer extending objects when you are done with them. (internal object: ");
                sb.append(string);
                sb.append(")");
                Log.e("DataBuffer", sb.toString());
            }
        } finally {
            super.finalize();
        }
    }

    public int getCount() {
        return this.m;
    }

    public boolean isClosed() {
        boolean z;
        synchronized (this) {
            z = this.n;
        }
        return z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.u(parcel, 1, this.g, false);
        com.google.android.gms.common.internal.safeparcel.a.w(parcel, 2, this.i, i, false);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 3, a2());
        com.google.android.gms.common.internal.safeparcel.a.e(parcel, 4, Z1(), false);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, k.DEFAULT_IMAGE_TIMEOUT_MS, this.f4973f);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
        if ((i & 1) != 0) {
            close();
        }
    }
}
