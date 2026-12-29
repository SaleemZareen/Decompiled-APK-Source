package androidx.preference;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ArrayAdapter;

/* JADX INFO: loaded from: classes.dex */
public class DropDownPreference extends ListPreference {
    private final Context C;
    private final ArrayAdapter D;

    public DropDownPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.f1795c);
    }

    private void Z() {
        this.D.clear();
        if (V() != null) {
            for (CharSequence charSequence : V()) {
                this.D.add(charSequence.toString());
            }
        }
    }

    @Override // androidx.preference.Preference
    protected void J() {
        super.J();
        this.D.notifyDataSetChanged();
    }

    protected ArrayAdapter Y() {
        return new ArrayAdapter(this.C, R.layout.simple_spinner_dropdown_item);
    }

    public DropDownPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public DropDownPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.C = context;
        this.D = Y();
        Z();
    }
}
