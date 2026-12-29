package com.google.android.gms.internal.vision;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class b2 extends q0<Float> implements l2<Float>, v3, RandomAccess {
    private float[] g;
    private int h;

    static {
        new b2(new float[0], 0).zzb();
    }

    b2() {
        this(new float[10], 0);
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
        int i2;
        float fFloatValue = ((Float) obj).floatValue();
        b();
        if (i < 0 || i > (i2 = this.h)) {
            throw new IndexOutOfBoundsException(e(i));
        }
        float[] fArr = this.g;
        if (i2 < fArr.length) {
            System.arraycopy(fArr, i, fArr, i + 1, i2 - i);
        } else {
            float[] fArr2 = new float[((i2 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            System.arraycopy(this.g, i, fArr2, i + 1, this.h - i);
            this.g = fArr2;
        }
        this.g[i] = fFloatValue;
        this.h++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.vision.q0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> collection) {
        b();
        g2.d(collection);
        if (!(collection instanceof b2)) {
            return super.addAll(collection);
        }
        b2 b2Var = (b2) collection;
        int i = b2Var.h;
        if (i == 0) {
            return false;
        }
        int i2 = this.h;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        float[] fArr = this.g;
        if (i3 > fArr.length) {
            this.g = Arrays.copyOf(fArr, i3);
        }
        System.arraycopy(b2Var.g, 0, this.g, this.h, b2Var.h);
        this.h = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void c(float f2) {
        b();
        int i = this.h;
        float[] fArr = this.g;
        if (i == fArr.length) {
            float[] fArr2 = new float[((i * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            this.g = fArr2;
        }
        float[] fArr3 = this.g;
        int i2 = this.h;
        this.h = i2 + 1;
        fArr3[i2] = f2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.vision.q0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b2)) {
            return super.equals(obj);
        }
        b2 b2Var = (b2) obj;
        if (this.h != b2Var.h) {
            return false;
        }
        float[] fArr = b2Var.g;
        for (int i = 0; i < this.h; i++) {
            if (Float.floatToIntBits(this.g[i]) != Float.floatToIntBits(fArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        d(i);
        return Float.valueOf(this.g[i]);
    }

    @Override // com.google.android.gms.internal.vision.q0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i = 0; i < this.h; i++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.g[i]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.g[i] == fFloatValue) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.vision.q0, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        b();
        d(i);
        float[] fArr = this.g;
        float f2 = fArr[i];
        int i2 = this.h;
        if (i < i2 - 1) {
            System.arraycopy(fArr, i + 1, fArr, i, (i2 - i) - 1);
        }
        this.h--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f2);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        b();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.g;
        System.arraycopy(fArr, i2, fArr, i, this.h - i2);
        this.h -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        b();
        d(i);
        float[] fArr = this.g;
        float f2 = fArr[i];
        fArr[i] = fFloatValue;
        return Float.valueOf(f2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.h;
    }

    @Override // com.google.android.gms.internal.vision.l2
    public final /* synthetic */ l2<Float> zza(int i) {
        if (i >= this.h) {
            return new b2(Arrays.copyOf(this.g, i), this.h);
        }
        throw new IllegalArgumentException();
    }

    private b2(float[] fArr, int i) {
        this.g = fArr;
        this.h = i;
    }

    @Override // com.google.android.gms.internal.vision.q0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        c(((Float) obj).floatValue());
        return true;
    }
}
