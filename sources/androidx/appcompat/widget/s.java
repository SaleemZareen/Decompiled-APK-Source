package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;

/* JADX INFO: compiled from: AppCompatTextClassifierHelper.java */
/* JADX INFO: loaded from: classes.dex */
final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f1184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextClassifier f1185b;

    s(TextView textView) {
        a.h.k.h.c(textView);
        this.f1184a = textView;
    }

    public TextClassifier a() {
        TextClassifier textClassifier = this.f1185b;
        if (textClassifier != null) {
            return textClassifier;
        }
        TextClassificationManager textClassificationManager = (TextClassificationManager) this.f1184a.getContext().getSystemService(TextClassificationManager.class);
        return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
    }

    public void b(TextClassifier textClassifier) {
        this.f1185b = textClassifier;
    }
}
