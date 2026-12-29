package com.google.firebase.database.s;

import com.google.firebase.database.DatabaseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: Path.java */
/* JADX INFO: loaded from: classes.dex */
public class l implements Iterable<com.google.firebase.database.u.b>, Comparable<l> {
    private static final l i = new l(BuildConfig.FLAVOR);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.firebase.database.u.b[] f8890f;
    private final int g;
    private final int h;

    /* JADX INFO: compiled from: Path.java */
    class a implements Iterator<com.google.firebase.database.u.b> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f8891f;

        a() {
            this.f8891f = l.this.g;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public com.google.firebase.database.u.b next() {
            if (!hasNext()) {
                throw new NoSuchElementException("No more elements.");
            }
            com.google.firebase.database.u.b[] bVarArr = l.this.f8890f;
            int i = this.f8891f;
            com.google.firebase.database.u.b bVar = bVarArr[i];
            this.f8891f = i + 1;
            return bVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f8891f < l.this.h;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Can't remove component from immutable Path!");
        }
    }

    public l(com.google.firebase.database.u.b... bVarArr) {
        this.f8890f = (com.google.firebase.database.u.b[]) Arrays.copyOf(bVarArr, bVarArr.length);
        this.g = 0;
        this.h = bVarArr.length;
        for (com.google.firebase.database.u.b bVar : bVarArr) {
            com.google.firebase.database.s.h0.l.g(bVar != null, "Can't construct a path with a null value!");
        }
    }

    public static l S() {
        return i;
    }

    public static l W(l lVar, l lVar2) {
        com.google.firebase.database.u.b bVarU = lVar.U();
        com.google.firebase.database.u.b bVarU2 = lVar2.U();
        if (bVarU == null) {
            return lVar2;
        }
        if (bVarU.equals(bVarU2)) {
            return W(lVar.X(), lVar2.X());
        }
        throw new DatabaseException("INTERNAL ERROR: " + lVar2 + " is not contained in " + lVar);
    }

    public List<String> L() {
        ArrayList arrayList = new ArrayList(size());
        Iterator<com.google.firebase.database.u.b> it = iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().g());
        }
        return arrayList;
    }

    public l M(l lVar) {
        int size = size() + lVar.size();
        com.google.firebase.database.u.b[] bVarArr = new com.google.firebase.database.u.b[size];
        System.arraycopy(this.f8890f, this.g, bVarArr, 0, size());
        System.arraycopy(lVar.f8890f, lVar.g, bVarArr, size(), lVar.size());
        return new l(bVarArr, 0, size);
    }

    public l N(com.google.firebase.database.u.b bVar) {
        int size = size();
        int i2 = size + 1;
        com.google.firebase.database.u.b[] bVarArr = new com.google.firebase.database.u.b[i2];
        System.arraycopy(this.f8890f, this.g, bVarArr, 0, size);
        bVarArr[size] = bVar;
        return new l(bVarArr, 0, i2);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public int compareTo(l lVar) {
        int i2;
        int i3 = this.g;
        int i4 = lVar.g;
        while (true) {
            i2 = this.h;
            if (i3 >= i2 || i4 >= lVar.h) {
                break;
            }
            int iCompareTo = this.f8890f[i3].compareTo(lVar.f8890f[i4]);
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            i3++;
            i4++;
        }
        if (i3 == i2 && i4 == lVar.h) {
            return 0;
        }
        return i3 == i2 ? -1 : 1;
    }

    public boolean Q(l lVar) {
        if (size() > lVar.size()) {
            return false;
        }
        int i2 = this.g;
        int i3 = lVar.g;
        while (i2 < this.h) {
            if (!this.f8890f[i2].equals(lVar.f8890f[i3])) {
                return false;
            }
            i2++;
            i3++;
        }
        return true;
    }

    public com.google.firebase.database.u.b R() {
        if (isEmpty()) {
            return null;
        }
        return this.f8890f[this.h - 1];
    }

    public com.google.firebase.database.u.b U() {
        if (isEmpty()) {
            return null;
        }
        return this.f8890f[this.g];
    }

    public l V() {
        if (isEmpty()) {
            return null;
        }
        return new l(this.f8890f, this.g, this.h - 1);
    }

    public l X() {
        int i2 = this.g;
        if (!isEmpty()) {
            i2++;
        }
        return new l(this.f8890f, i2, this.h);
    }

    public String Y() {
        if (isEmpty()) {
            return "/";
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = this.g; i2 < this.h; i2++) {
            if (i2 > this.g) {
                sb.append("/");
            }
            sb.append(this.f8890f[i2].g());
        }
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        l lVar = (l) obj;
        if (size() != lVar.size()) {
            return false;
        }
        int i2 = this.g;
        for (int i3 = lVar.g; i2 < this.h && i3 < lVar.h; i3++) {
            if (!this.f8890f[i2].equals(lVar.f8890f[i3])) {
                return false;
            }
            i2++;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = 0;
        for (int i2 = this.g; i2 < this.h; i2++) {
            iHashCode = (iHashCode * 37) + this.f8890f[i2].hashCode();
        }
        return iHashCode;
    }

    public boolean isEmpty() {
        return this.g >= this.h;
    }

    @Override // java.lang.Iterable
    public Iterator<com.google.firebase.database.u.b> iterator() {
        return new a();
    }

    public int size() {
        return this.h - this.g;
    }

    public String toString() {
        if (isEmpty()) {
            return "/";
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = this.g; i2 < this.h; i2++) {
            sb.append("/");
            sb.append(this.f8890f[i2].g());
        }
        return sb.toString();
    }

    public l(List<String> list) {
        this.f8890f = new com.google.firebase.database.u.b[list.size()];
        Iterator<String> it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            this.f8890f[i2] = com.google.firebase.database.u.b.i(it.next());
            i2++;
        }
        this.g = 0;
        this.h = list.size();
    }

    public l(String str) {
        String[] strArrSplit = str.split("/", -1);
        int i2 = 0;
        for (String str2 : strArrSplit) {
            if (str2.length() > 0) {
                i2++;
            }
        }
        this.f8890f = new com.google.firebase.database.u.b[i2];
        int i3 = 0;
        for (String str3 : strArrSplit) {
            if (str3.length() > 0) {
                this.f8890f[i3] = com.google.firebase.database.u.b.i(str3);
                i3++;
            }
        }
        this.g = 0;
        this.h = this.f8890f.length;
    }

    private l(com.google.firebase.database.u.b[] bVarArr, int i2, int i3) {
        this.f8890f = bVarArr;
        this.g = i2;
        this.h = i3;
    }
}
