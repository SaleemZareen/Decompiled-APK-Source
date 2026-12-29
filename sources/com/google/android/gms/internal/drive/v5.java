package com.google.android.gms.internal.drive;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
/* JADX INFO: loaded from: classes.dex */
final class v5<FieldDescriptorType> extends u5<FieldDescriptorType, Object> {
    v5(int i) {
        super(i, null);
    }

    @Override // com.google.android.gms.internal.drive.u5
    public final void j() {
        if (!a()) {
            for (int i = 0; i < m(); i++) {
                Map.Entry<FieldDescriptorType, Object> entryG = g(i);
                if (((u3) entryG.getKey()).w()) {
                    entryG.setValue(Collections.unmodifiableList((List) entryG.getValue()));
                }
            }
            for (Map.Entry<FieldDescriptorType, Object> entry : n()) {
                if (((u3) entry.getKey()).w()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.j();
    }
}
