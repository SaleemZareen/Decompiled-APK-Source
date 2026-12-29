package kotlin.n.c;

/* JADX INFO: compiled from: PropertyReference.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j extends a implements kotlin.o.e {
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            return e().equals(jVar.e()) && d().equals(jVar.d()) && f().equals(jVar.f()) && f.a(c(), jVar.c());
        }
        if (obj instanceof kotlin.o.e) {
            return obj.equals(a());
        }
        return false;
    }

    public int hashCode() {
        return (((e().hashCode() * 31) + d().hashCode()) * 31) + f().hashCode();
    }

    public String toString() {
        kotlin.o.a aVarA = a();
        if (aVarA != this) {
            return aVarA.toString();
        }
        return "property " + d() + " (Kotlin reflection is not available)";
    }
}
