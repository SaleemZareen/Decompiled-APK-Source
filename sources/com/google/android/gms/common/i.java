package com.google.android.gms.common;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.l;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class i extends androidx.fragment.app.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Dialog f4991f;
    private DialogInterface.OnCancelListener g;
    private Dialog h;

    public static i A(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        i iVar = new i();
        com.google.android.gms.common.internal.p.l(dialog, "Cannot display null dialog");
        Dialog dialog2 = dialog;
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        iVar.f4991f = dialog2;
        if (onCancelListener != null) {
            iVar.g = onCancelListener;
        }
        return iVar;
    }

    @Override // androidx.fragment.app.b, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.g;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.b
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f4991f;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.h == null) {
            Context context = getContext();
            com.google.android.gms.common.internal.p.k(context);
            this.h = new AlertDialog.Builder(context).create();
        }
        return this.h;
    }

    @Override // androidx.fragment.app.b
    public void show(l lVar, String str) {
        super.show(lVar, str);
    }
}
