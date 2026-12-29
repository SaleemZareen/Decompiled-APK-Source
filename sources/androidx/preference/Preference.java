package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.core.content.d.g;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Preference implements Comparable<Preference> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Context f1790f;
    private androidx.preference.b g;
    private androidx.preference.a h;
    private b i;
    private int j;
    private CharSequence k;
    private CharSequence l;
    private String m;
    private String n;
    private boolean o;
    private boolean p;
    private boolean q;
    private Object r;
    private boolean s;
    private boolean t;
    private boolean u;
    private a v;
    private List<Preference> w;

    interface a {
        void a(Preference preference);
    }

    public interface b {
        boolean a(Preference preference, Object obj);
    }

    public Preference(Context context, AttributeSet attributeSet, int i, int i2) {
        this.j = Integer.MAX_VALUE;
        this.o = true;
        this.p = true;
        this.q = true;
        this.s = true;
        this.t = true;
        int i3 = d.f1799a;
        this.f1790f = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.E, i, i2);
        g.n(typedArrayObtainStyledAttributes, e.b0, e.F, 0);
        this.m = g.o(typedArrayObtainStyledAttributes, e.e0, e.L);
        this.k = g.p(typedArrayObtainStyledAttributes, e.m0, e.J);
        this.l = g.p(typedArrayObtainStyledAttributes, e.l0, e.M);
        this.j = g.d(typedArrayObtainStyledAttributes, e.g0, e.N, Integer.MAX_VALUE);
        this.n = g.o(typedArrayObtainStyledAttributes, e.a0, e.S);
        g.n(typedArrayObtainStyledAttributes, e.f0, e.I, i3);
        g.n(typedArrayObtainStyledAttributes, e.n0, e.O, 0);
        this.o = g.b(typedArrayObtainStyledAttributes, e.Z, e.H, true);
        this.p = g.b(typedArrayObtainStyledAttributes, e.i0, e.K, true);
        this.q = g.b(typedArrayObtainStyledAttributes, e.h0, e.G, true);
        g.o(typedArrayObtainStyledAttributes, e.Y, e.P);
        int i4 = e.V;
        g.b(typedArrayObtainStyledAttributes, i4, i4, this.p);
        int i5 = e.W;
        g.b(typedArrayObtainStyledAttributes, i5, i5, this.p);
        int i6 = e.X;
        if (typedArrayObtainStyledAttributes.hasValue(i6)) {
            this.r = N(typedArrayObtainStyledAttributes, i6);
        } else {
            int i7 = e.Q;
            if (typedArrayObtainStyledAttributes.hasValue(i7)) {
                this.r = N(typedArrayObtainStyledAttributes, i7);
            }
        }
        g.b(typedArrayObtainStyledAttributes, e.j0, e.R, true);
        int i8 = e.k0;
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i8);
        this.u = zHasValue;
        if (zHasValue) {
            g.b(typedArrayObtainStyledAttributes, i8, e.T, true);
        }
        g.b(typedArrayObtainStyledAttributes, e.c0, e.U, false);
        int i9 = e.d0;
        g.b(typedArrayObtainStyledAttributes, i9, i9, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    public boolean H() {
        return this.o && this.s && this.t;
    }

    public boolean I() {
        return this.q;
    }

    protected void J() {
        a aVar = this.v;
        if (aVar != null) {
            aVar.a(this);
        }
    }

    public void L(boolean z) {
        List<Preference> list = this.w;
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            list.get(i).M(this, z);
        }
    }

    public void M(Preference preference, boolean z) {
        if (this.s == z) {
            this.s = !z;
            L(R());
            J();
        }
    }

    protected Object N(TypedArray typedArray, int i) {
        return null;
    }

    public void O(Preference preference, boolean z) {
        if (this.t == z) {
            this.t = !z;
            L(R());
            J();
        }
    }

    protected boolean P(boolean z) {
        if (!S()) {
            return false;
        }
        if (z == k(!z)) {
            return true;
        }
        androidx.preference.a aVarM = m();
        if (aVarM != null) {
            aVarM.b(this.m, z);
            return true;
        }
        this.g.a();
        throw null;
    }

    public void Q(int i) {
    }

    public boolean R() {
        return !H();
    }

    protected boolean S() {
        return this.g != null && I() && v();
    }

    public boolean a(Object obj) {
        b bVar = this.i;
        return bVar == null || bVar.a(this, obj);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public int compareTo(Preference preference) {
        int i = this.j;
        int i2 = preference.j;
        if (i != i2) {
            return i - i2;
        }
        CharSequence charSequence = this.k;
        CharSequence charSequence2 = preference.k;
        if (charSequence == charSequence2) {
            return 0;
        }
        if (charSequence == null) {
            return 1;
        }
        if (charSequence2 == null) {
            return -1;
        }
        return charSequence.toString().compareToIgnoreCase(preference.k.toString());
    }

    public Context h() {
        return this.f1790f;
    }

    StringBuilder i() {
        StringBuilder sb = new StringBuilder();
        CharSequence charSequenceU = u();
        if (!TextUtils.isEmpty(charSequenceU)) {
            sb.append(charSequenceU);
            sb.append(' ');
        }
        CharSequence charSequenceP = p();
        if (!TextUtils.isEmpty(charSequenceP)) {
            sb.append(charSequenceP);
            sb.append(' ');
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb;
    }

    protected boolean k(boolean z) {
        if (!S()) {
            return z;
        }
        androidx.preference.a aVarM = m();
        if (aVarM != null) {
            return aVarM.a(this.m, z);
        }
        this.g.c();
        throw null;
    }

    public androidx.preference.a m() {
        androidx.preference.a aVar = this.h;
        if (aVar != null) {
            return aVar;
        }
        androidx.preference.b bVar = this.g;
        if (bVar != null) {
            return bVar.b();
        }
        return null;
    }

    public CharSequence p() {
        return this.l;
    }

    public String toString() {
        return i().toString();
    }

    public CharSequence u() {
        return this.k;
    }

    public boolean v() {
        return !TextUtils.isEmpty(this.m);
    }

    public Preference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g.a(context, c.g, R.attr.preferenceStyle));
    }
}
