package com.google.android.gms.internal.vision;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class e4<FieldDescriptorType> extends f4<FieldDescriptorType, Object> {
    e4(int i) {
        super(i, null);
    }

    @Override // com.google.android.gms.internal.vision.f4
    public final void e() {
        if (!i()) {
            for (int i = 0; i < j(); i++) {
                Map.Entry<FieldDescriptorType, Object> entryH = h(i);
                if (((x1) entryH.getKey()).zzd()) {
                    entryH.setValue(Collections.unmodifiableList((List) entryH.getValue()));
                }
            }
            for (Map.Entry<FieldDescriptorType, Object> entry : m()) {
                if (((x1) entry.getKey()).zzd()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.e();
    }
}
