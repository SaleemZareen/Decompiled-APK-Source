package com.google.android.gms.internal.drive;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class a4 extends x2<Integer> implements d4<Integer>, o5, RandomAccess {
    private int[] g;
    private int h;

    static {
        new a4(new int[0], 0).n0();
    }

    a4() {
        this(new int[10], 0);
    }

    private final void c(int i, int i2) {
        int i3;
        b();
        if (i < 0 || i > (i3 = this.h)) {
            throw new IndexOutOfBoundsException(e(i));
        }
        int[] iArr = this.g;
        if (i3 < iArr.length) {
            System.arraycopy(iArr, i, iArr, i + 1, i3 - i);
        } else {
            int[] iArr2 = new int[((i3 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            System.arraycopy(this.g, i, iArr2, i + 1, this.h - i);
            this.g = iArr2;
        }
        this.g[i] = i2;
        this.h++;
        ((AbstractList) this).modCount++;
    }

    private final void d(int i) {
        if (i < 0 || i >= this.h) {
            throw new IndexOutOfBoundsException(e(i));
        }
    }

    private final String e(int i) {
        int i2 = this.h;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        c(i, ((Integer) obj).intValue());
    }

    @Override // com.google.android.gms.internal.drive.x2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Integer> collection) {
        b();
        b4.a(collection);
        if (!(collection instanceof a4)) {
            return super.addAll(collection);
        }
        a4 a4Var = (a4) collection;
        int i = a4Var.h;
        if (i == 0) {
            return false;
        }
        int i2 = this.h;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        int[] iArr = this.g;
        if (i3 > iArr.length) {
            this.g = Arrays.copyOf(iArr, i3);
        }
        System.arraycopy(a4Var.g, 0, this.g, this.h, a4Var.h);
        this.h = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.android.gms.internal.drive.d4
    public final /* synthetic */ d4<Integer> e0(int i) {
        if (i >= this.h) {
            return new a4(Arrays.copyOf(this.g, i), this.h);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.drive.x2, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a4)) {
            return super.equals(obj);
        }
        a4 a4Var = (a4) obj;
        if (this.h != a4Var.h) {
            return false;
        }
        int[] iArr = a4Var.g;
        for (int i = 0; i < this.h; i++) {
            if (this.g[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return Integer.valueOf(getInt(i));
    }

    public final int getInt(int i) {
        d(i);
        return this.g[i];
    }

    @Override // com.google.android.gms.internal.drive.x2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.h; i2++) {
            i = (i * 31) + this.g[i2];
        }
        return i;
    }

    @Override // com.google.android.gms.internal.drive.x2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        b();
        for (int i = 0; i < this.h; i++) {
            if (obj.equals(Integer.valueOf(this.g[i]))) {
                int[] iArr = this.g;
                System.arraycopy(iArr, i + 1, iArr, i, (this.h - i) - 1);
                this.h--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        b();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.g;
        System.arraycopy(iArr, i2, iArr, i, this.h - i2);
        this.h -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        b();
        d(i);
        int[] iArr = this.g;
        int i2 = iArr[i];
        iArr[i] = iIntValue;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.h;
    }

    private a4(int[] iArr, int i) {
        this.g = iArr;
        this.h = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        b();
        d(i);
        int[] iArr = this.g;
        int i2 = iArr[i];
        int i3 = this.h;
        if (i < i3 - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (i3 - i) - 1);
        }
        this.h--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i2);
    }
}
