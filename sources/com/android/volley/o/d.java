package com.android.volley.o;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: ByteArrayPool.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final Comparator<byte[]> f3073e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<byte[]> f3074a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<byte[]> f3075b = new ArrayList(64);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3076c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f3077d;

    /* JADX INFO: compiled from: ByteArrayPool.java */
    class a implements Comparator<byte[]> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(byte[] bArr, byte[] bArr2) {
            return bArr.length - bArr2.length;
        }
    }

    public d(int i) {
        this.f3077d = i;
    }

    private synchronized void c() {
        while (this.f3076c > this.f3077d) {
            byte[] bArrRemove = this.f3074a.remove(0);
            this.f3075b.remove(bArrRemove);
            this.f3076c -= bArrRemove.length;
        }
    }

    public synchronized byte[] a(int i) {
        int i2 = 0;
        while (true) {
            if (i2 >= this.f3075b.size()) {
                return new byte[i];
            }
            byte[] bArr = this.f3075b.get(i2);
            if (bArr.length >= i) {
                this.f3076c -= bArr.length;
                this.f3075b.remove(i2);
                this.f3074a.remove(bArr);
                return bArr;
            }
            i2++;
        }
    }

    public synchronized void b(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length <= this.f3077d) {
                this.f3074a.add(bArr);
                int iBinarySearch = Collections.binarySearch(this.f3075b, bArr, f3073e);
                if (iBinarySearch < 0) {
                    iBinarySearch = (-iBinarySearch) - 1;
                }
                this.f3075b.add(iBinarySearch, bArr);
                this.f3076c += bArr.length;
                c();
            }
        }
    }
}
