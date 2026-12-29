package com.google.android.gms.internal.clearcut;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
/* JADX INFO: loaded from: classes.dex */
final class e3<FieldDescriptorType> extends d3<FieldDescriptorType, Object> {
    e3(int i) {
        super(i, null);
    }

    @Override // com.google.android.gms.internal.clearcut.d3
    public final void q() {
        if (!a()) {
            for (int i = 0; i < l(); i++) {
                Map.Entry<FieldDescriptorType, Object> entryG = g(i);
                if (((y0) entryG.getKey()).f()) {
                    entryG.setValue(Collections.unmodifiableList((List) entryG.getValue()));
                }
            }
            for (Map.Entry<FieldDescriptorType, Object> entry : m()) {
                if (((y0) entry.getKey()).f()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.q();
    }
}
