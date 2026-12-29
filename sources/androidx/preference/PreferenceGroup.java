package androidx.preference;

import a.e.g;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class PreferenceGroup extends Preference {
    private List<Preference> x;
    final g<String, Long> y;

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.y = new g<>();
        new Handler();
        this.x = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.o0, i, i2);
        int i3 = e.q0;
        androidx.core.content.d.g.b(typedArrayObtainStyledAttributes, i3, i3, true);
        int i4 = e.p0;
        if (typedArrayObtainStyledAttributes.hasValue(i4)) {
            V(androidx.core.content.d.g.d(typedArrayObtainStyledAttributes, i4, i4, Integer.MAX_VALUE));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public void L(boolean z) {
        super.L(z);
        int iU = U();
        for (int i = 0; i < iU; i++) {
            T(i).O(this, z);
        }
    }

    public Preference T(int i) {
        return this.x.get(i);
    }

    public int U() {
        return this.x.size();
    }

    public void V(int i) {
        if (i == Integer.MAX_VALUE || v()) {
            return;
        }
        Log.e("PreferenceGroup", getClass().getSimpleName() + " should have a key defined if it contains an expandable preference");
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
